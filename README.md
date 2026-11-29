<p align="center">
  <img src="frontend/public/assets/img/brands/blue_logo.png" alt="CODED logo" width="88">
</p>

<h1 align="center">CODED · AI Lab Tutor</h1>

<p align="center">
  Helping students work through programming labs, from the first question to the final test.
</p>

<p align="center">
  <a href="https://coded-ai.github.io/coded.github.io/">Project website</a> ·
  <a href="https://coded-inc.gitbook.io/documentation-students">Student guide</a> ·
  <a href="https://coded-inc.gitbook.io/documentation-instructors">Instructor guide</a> ·
  <a href="https://coded-ai.github.io/coded.github.io/#reports">Academic reports</a>
</p>

**Innovation Award — Bilkent University CS Fair 2024.** [Project announcement](https://coded-ai.github.io/coded.github.io/#hero)

CODED is a web application for students, instructors, teaching assistants, and tutors in university programming labs. It brings AI tutoring, code quality feedback, automated testing, and similarity checking into the same course and assignment workflow.

Built as a **2023–2024 senior design project at Bilkent University** (CS 491/492, project T2322), CODED addresses a familiar lab problem: students need help debugging while a small number of tutors support an entire classroom. Its tutoring approach is designed to offer hints and explanations that help students reach their own solutions.

> **Project status:** archived. This repository preserves a sanitized snapshot of the React frontend and Spring Boot backend. The original deployment is retired; separate Python services from the complete application are not included here.

## Four tools, one lab workflow

| Tool | What it does | Integration |
| --- | --- | --- |
| **AI lab tutor** | Helps students reason through lab questions and debugging problems, with an emphasis on guidance rather than complete answers. | OpenAI; chatbot UI and separate Python service |
| **Clean code evaluator** | Presents static-analysis feedback on bugs, code smells, vulnerabilities, and opportunities to improve code quality. | SonarCloud and GitHub |
| **Automated test case runner** | Evaluates submissions against instructor-defined tests and supports AI-generated test functions, using `pytest` for Python labs. | OpenAI; separate execution service |
| **Similarity checker** | Compares uploaded code files and presents similarity results for instructor review. | MOSS |

Similarity results give instructors evidence to review alongside the submitted work.

<!-- Add real application screenshots here when available. See docs/SCREENSHOTS.md. -->

## From assignment to feedback

**Students** open a course and lab, consult the assignment, ask the tutor for help, inspect code quality feedback, and submit their work. They can review test results, grades, and instructor comments, with a grade-objection workflow where enabled.

**Instructors and TAs** organize courses and sections, publish labs, configure tests, review submissions and similarity reports, and provide grades and feedback. Dashboards bring lab activity and results together for review.

The team refined these workflows through lab observations and student interviews in **CS115, CTIS151, and CTIS152**. The reports document requirements, interface designs, functional tests, and user acceptance scenarios; they are available through the project's [academic reports page](https://coded-ai.github.io/coded.github.io/#reports).

## Architecture

The original system separates the user interface, application logic, external analysis tools, and data storage. The diagram summarizes that system; dashed paths identify Python services absent from this snapshot.

```mermaid
flowchart TD
    UI["React frontend<br/>Student and instructor views"]
    API["Spring Boot REST API<br/>Courses, labs, submissions, authentication"]
    PY["Python services — not included<br/>Chatbot, execution, email, 2FA"]
    DB[("PostgreSQL<br/>Originally hosted on AWS RDS")]
    S3["AWS S3<br/>Assignments and submitted files"]
    AI["OpenAI<br/>Tutoring and test generation"]
    QUALITY["GitHub + SonarCloud<br/>Code analysis"]
    MOSS["MOSS<br/>Code similarity"]

    UI --> API
    UI -.-> PY
    API --> DB
    API --> S3
    API --> AI
    API --> QUALITY
    API --> MOSS
    PY -.-> AI
```

| Layer | Technologies |
| --- | --- |
| Frontend | React, JavaScript, Material UI, Ant Design, Bootstrap |
| Backend | Java, Spring Boot, Spring Security, JWT, Spring Data JPA / Hibernate |
| Data and files | PostgreSQL, AWS RDS, AWS S3 |
| Analysis and AI | OpenAI, SonarCloud, GitHub API, MOSS, `pytest` |
| Original hosting | AWS EC2 |

## Explore this repository

```text
frontend/                    React application and static assets
backend/coded/               Spring Boot application and Maven build
  src/main/java/             Controllers, services, models, repositories
  src/main/resources/        Environment-based application configuration
  src/test/java/             Backend tests
docs/SCREENSHOTS.md          Suggested images for the project showcase
.env.example                 Blank template for private local settings
```

This snapshot includes the original application's screens and Java integrations. Chatbot, email, two-factor authentication, and code-execution screens also reference Python services that are absent from the selected source version. The complete lab workflow therefore requires more than the files in this repository.

## Local development

You need **Node.js/npm, a compatible JDK (Java 17+), Maven, and PostgreSQL**. The archived dependency versions remain in use apart from missing frontend dependency declarations added when preparing this snapshot.

<details>
<summary><strong>Backend setup</strong></summary>

From the repository root:

```sh
cp .env.example .env
```

Create your own local PostgreSQL database and fill in `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`. The defaults use database name and username `coded`. Generate fresh JWT signing material with `openssl rand -base64 48` and put that value in `JWT_SECRET`.

Export the settings in the shell that starts the backend; Spring Boot does not automatically load the root `.env` file:

```sh
set -a
source .env
set +a
cd backend/coded
mvn spring-boot:run
```

These commands use Bash/Zsh. Quote values containing spaces or shell metacharacters in `.env`, since the shell reads it as code. The backend uses port `8080`.

</details>

<details>
<summary><strong>Frontend setup</strong></summary>

In a separate terminal:

```sh
cd frontend
npm ci
npm start
```

Open `http://localhost:3000`. Former deployment addresses now point to localhost using the original service ports. Features that depend on absent Python services will not work end to end.

</details>

<details>
<summary><strong>Optional external integrations</strong></summary>

Supply your own accounts and private backend settings only for the features you want to configure:

| Feature | Settings |
| --- | --- |
| AI test generation | `OPENAI_API_KEY`, `S3_BUCKET`, AWS credentials |
| SonarCloud results | `SONAR_TOKEN`, `SONAR_ORGANIZATION`, `SONAR_COMPONENT` |
| GitHub code upload | `CODED_GITHUB_TOKEN`, `CODED_GITHUB_ORGANIZATION` |
| File storage | `S3_BUCKET`, `AWS_REGION`, credentials through the AWS SDK default chain |
| Similarity checking | `MOSS_USER_ID`; optionally `MOSS_EXAMPLES_DIRECTORY` |

OpenAI, SonarCloud, GitHub code upload, and MOSS calls report an unconfigured feature when their required settings are absent. S3 operations require a configured bucket and AWS access.

Keep `.env` private. Never put API keys in React source or `REACT_APP_*` variables; browser bundles expose those values. No service credentials are needed to browse this project on GitHub.

</details>

### Checks on this snapshot

- Frontend production build completed with existing lint warnings.
- Java backend compiled successfully.
- Five focused tests passed, checking that missing integration settings prevent external calls.
- Gitleaks found no secrets in the prepared files or initial Git history.

These checks cover the sanitized snapshot. They do not constitute an end-to-end test of the retired deployment.

## Team

CODED was developed by five Bilkent University students:

| Team member | GitHub |
| --- | --- |
| Zeynep Hanife Akgül | [@zeynephakgul](https://github.com/zeynephakgul) |
| Beyza Çağlar | [@beyzacaglar](https://github.com/beyzacaglar) |
| Selin Bahar Gündoğar | [@SelinBaharGundogar](https://github.com/SelinBaharGundogar) |
| Emre Karataş | [@emre-karatas](https://github.com/emre-karatas) |
| Zeynep Selcen Öztunç | [@zeynepoztunc](https://github.com/zeynepoztunc) |

**Project advisor:** Prof. Halil Altay Güvenir

**Innovation expert:** Bora Güngören

This is a team project. The fresh Git history preserves the portfolio snapshot, not the original distribution of contributions.

## Reports and documentation

The project was documented across three stages:

- **Analysis and Requirements Report — December 2023:** problem definition, user roles, use cases, and early interface designs.
- **Detailed Design Report — March 2024:** subsystem decomposition, deployment and data design, and planned tests.
- **Final Report — May 2024:** implementation, final architecture, test cases and results, and future work.

Find these alongside the specification and demo presentations on the [project website](https://coded-ai.github.io/coded.github.io/#reports). Report access is managed there; the reports are not redistributed in this repository.

Original user documentation: [students](https://coded-inc.gitbook.io/documentation-students) · [instructors](https://coded-inc.gitbook.io/documentation-instructors).

## About this archive

This repository starts with fresh history and excludes the original credentials, deployment configuration, logs, and committed dependency trees. The example cost data is synthetic. It is maintained here as a portfolio record of the team's work.

No new license has been applied to the team's code. Third-party notices remain with their files.
