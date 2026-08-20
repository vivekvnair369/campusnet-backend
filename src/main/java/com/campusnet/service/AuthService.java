package com.campusnet.service;

import com.campusnet.dto.auth.AuthResponse;
import com.campusnet.dto.auth.LoginRequest;
import com.campusnet.dto.auth.RegisterRequest;
import com.campusnet.dto.user.UserResponse;
import com.campusnet.entity.Profile;
import com.campusnet.entity.Skill;
import com.campusnet.entity.User;
import com.campusnet.enums.Role;
import com.campusnet.exception.BadRequestException;
import com.campusnet.exception.DuplicateResourceException;
import com.campusnet.exception.UnauthorizedException;
import com.campusnet.mapper.UserMapper;
import com.campusnet.repository.SkillRepository;
import com.campusnet.repository.UserRepository;
import com.campusnet.security.CustomUserDetailsService;
import com.campusnet.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;

    public AuthService(UserRepository userRepository, SkillRepository skillRepository,
                       PasswordEncoder passwordEncoder, JwtService jwtService,
                       CustomUserDetailsService userDetailsService, AuthenticationManager authenticationManager,
                       UserMapper userMapper) {
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
        this.userMapper = userMapper;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already registered: " + request.getEmail());
        }

        Role userRole;
        try {
            String roleStr = request.getRole() != null ? request.getRole().toUpperCase() : "STUDENT";
            if (roleStr.equals("USER")) {
                userRole = Role.USER;
            } else if (roleStr.equals("ADMIN")) {
                userRole = Role.ADMIN;
            } else {
                userRole = Role.valueOf(roleStr);
            }
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid role specified: " + request.getRole());
        }

        List<Skill> skillList = new ArrayList<>();
        if (request.getSkills() != null) {
            for (String skillName : request.getSkills()) {
                Skill skill = skillRepository.findByName(skillName)
                        .orElseGet(() -> skillRepository.save(Skill.builder().name(skillName).build()));
                skillList.add(skill);
            }
        }

        User user = User.builder()
                .id("usr-" + (request.getRole() != null ? request.getRole().toLowerCase() : "std") + "-" + UUID.randomUUID().toString().substring(0, 8))
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .mobile(request.getMobile())
                .studentId(request.getStudentId())
                .institution(request.getInstitution())
                .university(request.getUniversity())
                .department(request.getDepartment())
                .course(request.getCourse())
                .year(request.getYear())
                .state(request.getState())
                .city(request.getCity())
                .verifiedStudent(request.getRole() == null || request.getRole().equalsIgnoreCase("student"))
                .avatar("https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150")
                .innovationScore(500)
                .role(userRole)
                .status("active")
                .skills(skillList)
                .build();

        Profile profile = Profile.builder()
                .user(user)
                .bio("Hello, I am " + user.getName())
                .interests(new ArrayList<>())
                .build();
        user.setProfile(profile);

        User savedUser = userRepository.save(user);
        UserDetails userDetails = userDetailsService.loadUserByUsername(savedUser.getEmail());
        String token = jwtService.generateToken(userDetails, savedUser.getId(), savedUser.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .user(userMapper.toResponse(savedUser))
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (Exception e) {
            throw new UnauthorizedException("Invalid email or password");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        String token = jwtService.generateToken(userDetails, user.getId(), user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .user(userMapper.toResponse(user))
                .build();
    }
}
