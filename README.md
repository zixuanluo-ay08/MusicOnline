\# MusicOnline



A full-stack web application for browsing, searching and managing vinyl records.



\## Project Overview



MusicOnline is a vinyl record catalogue and management website originally developed in 2025 with guidance from an instructor.



The project was restored, tested and improved in December 2026 as part of my personal software development portfolio.



\## Features



\- Dynamic vinyl record catalogue

\- Keyword-based record search

\- Detailed record information

\- User registration and login

\- User profile management interface

\- JWT-based authentication

\- User and administrator roles

\- Vinyl record CRUD operations

\- Dynamic homepage banners

\- Dark-themed user interface



\## Technology Stack



\*\*Frontend\*\*

\- HTML5

\- CSS3

\- JavaScript



\*\*Backend\*\*

\- Java 17

\- Spring Boot 3.4.3

\- MyBatis-Plus 3.5.10.1

\- Maven

\- JJWT 0.12.3

\- Hutool 5.8.36



\*\*Database\*\*

\- MySQL 8.0



\## Project Structure



```

MusicOnline/

├── frontend/

├── backend/

├── database/

│   └── schema.sql

├── screenshots/

├── .gitignore

└── README.md

```



\## Application Architecture



The backend follows a layered architecture:



```

Frontend

&#x20;   ↓

Controller

&#x20;   ↓

Service

&#x20;   ↓

Mapper

&#x20;   ↓

MySQL Database

```



\## Getting Started



\### Prerequisites



\- Java 17

\- MySQL 8.0

\- Windows PowerShell or a compatible terminal

\- Internet connection for external resources



\### Database Setup



Import `database/schema.sql` into MySQL to create the required database and tables.



The schema contains table definitions only. Private user accounts and original database records are not included.



\### Backend Setup



Configure the following environment variables:



\- `DB\_URL` (optional)

\- `DB\_USERNAME`

\- `DB\_PASSWORD`

\- `JWT\_SECRET` (at least 32 bytes; use a securely generated random value)



Navigate to the backend directory and run:



```

.\\mvnw.cmd spring-boot:run

```



The backend runs on port 8000.



\### Frontend Setup



Open `frontend/index.html` in a web browser after starting the backend.



\## Project Restoration and Improvements



\- Restored the original frontend, backend and database environment.

\- Verified core website functionality.

\- Replaced hardcoded database credentials with environment variables.

\- Removed the hardcoded JWT signing secret.

\- Fixed an integer overflow issue in JWT expiration calculation.

\- Performed manual regression testing after configuration changes.

\- Organised the project for Git-based version control.



\## Future Improvements



\- Upgrade legacy MD5 password hashing to BCrypt.

\- Improve server-side role and resource ownership checks.

\- Prevent sensitive user fields from being returned in API responses.

\- Improve authentication error handling.

\- Add demonstration data and automated tests.

\- Add English language support.



\## Project Status



This is an educational project intended for learning and portfolio demonstration. It is not designed for production deployment.



Purchase and payment processing are not implemented.

