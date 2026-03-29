# Mini Social Platform (Java)

This project is a lightweight backend-style model of a mini social media platform. It focuses on social graph entities and relationships rather than a web UI.

## Domain Model

- User: profile with interests, joined communities, and followed pages
- Community: group with members
- Interest: topic users can attach to their profile
- Page: public page owned by a user and followed by users

## Main Components

- `com.sample.data`:
	- `User`, `Community`, `Interest`, `Page`
	- `SocialGraphRepository` in-memory storage
- `com.sample.services`:
	- `SocialPlatformService` domain operations (register, join, follow, etc.)
	- `MetricsService`, `Pipeline`, `Scheduler`
- `com.sample.Application`:
	- application wiring and demo flow

## Build and Run

- Compile and package: `mvn clean package`
- Run the application demo: `mvn exec:java -Dexec.mainClass=com.sample.Application`
- Run smoke test: `mvn -DskipTests test-compile exec:java -Dexec.mainClass=com.sample.ApplicationSmokeTest -Dexec.classpathScope=test`
