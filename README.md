# Spring Security: Basic Form Login (In-Memory Users)

A small Spring Boot app that demonstrates form-based login with Spring Security, using two in-memory users and BCrypt-hashed passwords.

## What this project demonstrates
- Securing URLs with a `SecurityFilterChain`
- Default form login (`formLogin`)
- In-memory users via `UserDetailsService`
- Password hashing with `BCryptPasswordEncoder`
- Public vs. authenticated endpoints

## Tech stack
- Java [your version]
- Spring Boot [your version]
- Spring Web, Spring Security
- Maven

## Endpoints

| URL | Access |
|---|---|
| `/public/hello` | Anyone |
| `/private/hello` | Logged-in users only |

## Test users

| Username | Password | Role |
|---|---|---|
| alice | alice123 | USER |
| adam | adam123 | ADMIN |

*These are demo credentials for learning only.*

## How to run
1. Clone the repo: `git clone [your repo URL]`
2. Open the project in your IDE, or run `mvn spring-boot:run`
3. Visit `http://localhost:8080/public/hello` (opens without login)
4. Visit `http://localhost:8080/private/hello` (redirects to the login page)
5. Log in as `alice` / `alice123`

## How it works
1. A request hits the Spring Security filter chain before any controller.
2. `UsernamePasswordAuthenticationFilter` reads the submitted login form.
3. `AuthenticationManager` and `DaoAuthenticationProvider` load the user and check the password using `PasswordEncoder`.
4. On success, the user is stored in the `SecurityContext` and the session. The `JSESSIONID` cookie identifies the session on later requests.

## What I learned
- The difference between authentication and authorization
- Why passwords are hashed, not stored as plain text
- How the session cookie keeps a user logged in
