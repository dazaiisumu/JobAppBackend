# JobApp Backend

A simple **Spring Boot backend application** demonstrating **RESTful CRUD operations** for job postings using an in-memory repository.

## Project Structure

- **Controller Layer:** Handles HTTP requests (GET, POST, PUT, DELETE) for job postings.  
- **Service Layer:** Implements business logic for managing job posts.  
- **Repository Layer:** `JobRepo` class uses a `List<JobPost>` to store job data in memory.  
- **Model Layer:** `JobPost` represents the job entity with fields like `postID`, `postProfile`, `postDesc`, `reqExperience`, and `postTechStack`.  

## Features

- Retrieve all job posts (`GET /jobs`)  
- Retrieve a single job post by ID (`GET /jobs/{id}`)  
- Add a new job post (`POST /jobs`)  
- Update an existing job post (`PUT /jobs/{id}`)  
- Delete a job post (`DELETE /jobs/{id}`)  

## Tech Stack

- Java 21  
- Spring Boot  
- RESTful APIs  
- In-memory repository (no database)  



