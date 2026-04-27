# CV Evaluator API

CV Evaluator is a Spring Boot application that leverages Google's Gemini AI (via Spring AI) to analyze and evaluate resumes/CVs. It provides detailed scores, identifies strengths and weaknesses, and offers actionable suggestions for improvement.

## Preview

![CV Evaluation Result](src/main/resources/static/Screenshot%20from%202026-04-27%2020-49-48.png)

```json
{
    "formatting_score": 8.0,
    "content_score": 6.0,
    "skills_score": 7.0,
    "experience_score": 5.0,
    "professionalism_score": 7.0,
    "total_score": 33.0,
    "percentage": 66.0,
    "strengths": [
        "Clean, modern layout that is easy to navigate",
        "Clear separation of sections with consistent visual hierarchy",
        "Effective use of professional icons for contact information"
    ],
    "weaknesses": [
        "Lack of quantifiable metrics (e.g., performance improvements, user growth, or specific project outcomes)",
        "Some responsibilities are described in generic terms rather than demonstrating impact",
        "Inclusion of full street address is unnecessary and potentially a privacy risk"
    ],
    "suggestions": [
        "Replace 'Responsibilities' with 'Key Achievements' and use data-driven bullets (e.g., 'improved page load speed by 20%' or 'handled X daily requests')",
        "Add a brief professional summary or profile objective at the top to highlight unique value propositions",
        "Remove full physical address to maintain privacy; keep only City and Country"
    ]
}
```

## Features

- **AI-Powered Analysis**: Uses Google Gemini to perform deep analysis of CV content.
- **Scoring System**: Provides scores for formatting, content, skills, experience, and professionalism.
- **Actionable Feedback**: Lists specific strengths, weaknesses, and suggestions for improvement.
- **Multipart File Support**: Easily upload PDF or image-based resumes.

## Tech Stack

- **Java 21**
- **Spring Boot 3.5.14**
- **Spring AI (Google GenAI)**
- **Lombok**
- **Maven**

## Getting Started

### Prerequisites

- JDK 21 or higher
- Maven 3.x
- Google Gemini API Key

### Configuration

Update your `src/main/resources/application.yaml` with your Google GenAI API Key:

```yaml
spring:
  ai:
    google:
      genai:
        api-key: YOUR_API_KEY_HERE
```

### Running the Application

```bash
./mvnw spring-boot:run
```

## API Documentation

### Evaluate CV

**Endpoint:** `POST /api/v1/evaluate-cv`

**Content-Type:** `multipart/form-data`

**Request Body:**
- `file`: The CV file (PDF or Image).

**Example Response:**

```json
{
    "formatting_score": 8.0,
    "content_score": 6.0,
    "skills_score": 7.0,
    "experience_score": 5.0,
    "professionalism_score": 7.0,
    "total_score": 33.0,
    "percentage": 66.0,
    "strengths": [
        "Clean, modern layout that is easy to navigate",
        "Clear separation of sections with consistent visual hierarchy",
        "Effective use of professional icons for contact information"
    ],
    "weaknesses": [
        "Lack of quantifiable metrics (e.g., performance improvements, user growth, or specific project outcomes)",
        "Some responsibilities are described in generic terms rather than demonstrating impact",
        "Inclusion of full street address is unnecessary and potentially a privacy risk"
    ],
    "suggestions": [
        "Replace 'Responsibilities' with 'Key Achievements' and use data-driven bullets (e.g., 'improved page load speed by 20%' or 'handled X daily requests')",
        "Add a brief professional summary or profile objective at the top to highlight unique value propositions",
        "Remove full physical address to maintain privacy; keep only City and Country"
    ]
}
```

## License

This project is licensed under the MIT License.
