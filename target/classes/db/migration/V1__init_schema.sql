CREATE TABLE users (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    mobile VARCHAR(50),
    student_id VARCHAR(50),
    institution VARCHAR(255),
    university VARCHAR(255),
    department VARCHAR(255),
    course VARCHAR(255),
    year VARCHAR(50),
    state VARCHAR(100),
    city VARCHAR(100),
    verified_student BOOLEAN DEFAULT FALSE,
    avatar VARCHAR(500),
    innovation_score INT,
    role VARCHAR(50) NOT NULL,
    status VARCHAR(50)
);

CREATE TABLE profiles (
    user_id VARCHAR(50) PRIMARY KEY,
    bio TEXT,
    github VARCHAR(255),
    linkedin VARCHAR(255),
    twitter VARCHAR(255),
    leetcode VARCHAR(255),
    instagram VARCHAR(255),
    portfolio VARCHAR(255),
    experience VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE profile_interests (
    profile_id VARCHAR(50) NOT NULL,
    interest VARCHAR(255),
    FOREIGN KEY (profile_id) REFERENCES profiles(user_id) ON DELETE CASCADE
);

CREATE TABLE skills (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE user_skills (
    user_id VARCHAR(50) NOT NULL,
    skill_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, skill_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE
);

CREATE TABLE events (
    id VARCHAR(50) PRIMARY KEY,
    code VARCHAR(50),
    title VARCHAR(255) NOT NULL,
    organizer VARCHAR(255),
    event_type VARCHAR(100),
    max_team_size INT,
    min_team_size INT,
    description TEXT,
    venue VARCHAR(255),
    state VARCHAR(100),
    city VARCHAR(100),
    mode VARCHAR(50),
    status VARCHAR(50),
    deadline VARCHAR(50),
    start_date TIMESTAMP,
    end_date TIMESTAMP,
    registration_open_date TIMESTAMP,
    registration_close_date TIMESTAMP
);

CREATE TABLE teams (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    project_id VARCHAR(50),
    project_name VARCHAR(255),
    domain VARCHAR(255),
    leader_id VARCHAR(50) NOT NULL,
    max_members INT DEFAULT 6,
    status VARCHAR(50),
    created_at TIMESTAMP,
    event_id VARCHAR(50),
    FOREIGN KEY (leader_id) REFERENCES users(id),
    FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE SET NULL
);

CREATE TABLE team_required_roles (
    team_id VARCHAR(50) NOT NULL,
    role VARCHAR(255),
    department_hint VARCHAR(255),
    filled BOOLEAN DEFAULT FALSE,
    filled_by VARCHAR(255),
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE
);

CREATE TABLE team_members (
    id BIGSERIAL PRIMARY KEY,
    team_id VARCHAR(50) NOT NULL,
    user_id VARCHAR(50) NOT NULL,
    role VARCHAR(255),
    joined_at TIMESTAMP,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT unique_team_member UNIQUE (team_id, user_id)
);

CREATE TABLE join_requests (
    id VARCHAR(50) PRIMARY KEY,
    team_id VARCHAR(50) NOT NULL,
    applicant_id VARCHAR(50) NOT NULL,
    message TEXT,
    status VARCHAR(50) NOT NULL,
    requested_role VARCHAR(255),
    requested_role_index INT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
    FOREIGN KEY (applicant_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE join_request_skills (
    join_request_id VARCHAR(50) NOT NULL,
    skill_id BIGINT NOT NULL,
    PRIMARY KEY (join_request_id, skill_id),
    FOREIGN KEY (join_request_id) REFERENCES join_requests(id) ON DELETE CASCADE,
    FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE
);
