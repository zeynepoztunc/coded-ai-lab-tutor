# coded — AI Lab Tutor

An archived team project for programming labs, combining course and assignment management, student submissions, AI-assisted feedback and test generation, code analysis, similarity checking, and instructor dashboards.

This repository is a sanitized portfolio snapshot of the React frontend and Spring Boot backend. It starts with fresh Git history. The original development repository remains private, and the original deployment is retired.

## What is included

- **React frontend** in `frontend/`: student and instructor views, lab workflows, chatbot interfaces, and analytics screens.
- **Spring Boot backend** in `backend/coded/`: PostgreSQL persistence, JWT authentication, course/lab APIs, S3 file handling, OpenAI test-generation integration, SonarCloud issue retrieval, GitHub code upload, and MOSS similarity integration.

The frontend also references separate Python services for chatbot, email, two-factor authentication, and code execution. Those services are **not included in this snapshot**, so those workflows are not runnable end to end from this repository alone. External integrations require your own accounts and configuration. This is archived source code, not a maintained deployment or a self-contained live demo.

## Local setup

You need Node.js/npm, a JDK compatible with the original Maven project (Java 17+), Maven, and a local PostgreSQL instance. Dependencies retain the original project versions.

From the repository root:

```sh
cp .env.example .env
```

Edit `.env` locally. Supply a password for your own PostgreSQL database and generate a new JWT signing key with `openssl rand -base64 48`. Put that generated value in `JWT_SECRET`. The file is ignored by Git. Never reuse credentials from the original project.

Export these variables in the shell that launches the backend. Spring Boot does not automatically load a root `.env` file. For Bash or Zsh:

```sh
set -a
source .env
set +a
cd backend/coded
mvn spring-boot:run
```

Quote values containing spaces or shell metacharacters when editing `.env`, because the shell reads it as code. The database must already exist; the default database name and username are `coded`.

In a separate terminal:

```sh
cd frontend
npm ci
npm start
```

The frontend uses localhost service addresses with the original service ports; the main Java backend is on port 8080. Missing Python services and external accounts limit which screens can perform actions.

## Optional integrations

| Feature | Private backend configuration |
| --- | --- |
| AI test generation | `OPENAI_API_KEY`, `S3_BUCKET`, AWS credentials |
| SonarCloud analysis results | `SONAR_TOKEN`, `SONAR_ORGANIZATION`, `SONAR_COMPONENT` for your own project |
| GitHub code upload | `CODED_GITHUB_TOKEN`, `CODED_GITHUB_ORGANIZATION` for your own organization |
| File storage | `S3_BUCKET`, `AWS_REGION`, credentials supplied through the AWS SDK default chain |
| Similarity checking | `MOSS_USER_ID`; optional `MOSS_EXAMPLES_DIRECTORY` |

OpenAI, SonarCloud, GitHub code upload, and MOSS calls report an unconfigured feature when the required settings are absent. S3 operations require a configured bucket and AWS access. No external credentials are needed to browse this source on GitHub.

Never put private keys into React source or `REACT_APP_*` variables: frontend configuration is visible to browser users. Commit only blank example configuration.

## Validation

The frontend production build completes with existing lint warnings. Four imported libraries missing from the frontend manifest are now declared explicitly. The sanitized Java backend compiles, and five focused tests verify that missing OpenAI, SonarCloud, GitHub, and MOSS settings prevent external calls. Full application startup requires a local database and fresh JWT signing material; the original database and deployed services are not used.

## Team attribution

This was a team project. Original contributor names recorded in the development history include:

- Zeynep Selcen Öztunç (also recorded as Zeynep)
- Emre Karatas
- beyzacaglar
- SelinBaharGundogar

Automated dependency updates also came from Dependabot. The fresh history in this portfolio snapshot does not represent individual authorship of the original code.

## Publication notes

The snapshot excludes the original Git history, committed dependency trees, IDE files, logs, historical configuration, and the original profile photograph. The bundled cost CSV contains synthetic values. Former server addresses point to localhost, and service credentials are read from the environment.

This snapshot does not add a new license to the team's work. Confirm the team's publication rights and choose a license together before granting reuse rights. Existing third-party notices remain with their files.
