# Spring AI with OpenAI

This is a Spring Boot application that integrates Spring AI with OpenAI for chat functionality.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- OpenAI API Key

## Configuration

1. Obtain an OpenAI API key from [OpenAI](https://platform.openai.com/api-keys).
2. Set the environment variable `OPENAI_API_KEY` with your API key.

   ```bash
   export OPENAI_API_KEY=your-api-key-here
   ```

## Running the Application

1. Clone the repository.
2. Navigate to the project directory.
3. Run the application:

   ```bash
   mvn spring-boot:run
   ```

The application will start on port 8080.

## Usage

Once the application is running, you can interact with the AI chat endpoint:

- GET `http://localhost:8080/ai/chat?message=Hello`

Replace "Hello" with your desired message. The endpoint will return a response from the OpenAI model.

## Project Structure

- `src/main/java/com/example/springai/SpringAiApplication.java` - Main application class
- `src/main/java/com/example/springai/controller/ChatController.java` - REST controller for chat functionality
- `src/main/resources/application.properties` - Configuration properties
