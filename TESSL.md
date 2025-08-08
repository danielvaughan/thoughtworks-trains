# AI Code Generation Process
This project uses [AI-native development techniques](./.tessl/system-prompt/AIND.md). AI-generated code is controlled by [specs](./.tessl/system-prompt/artifacts.md) according to the linked [project structure](./.tessl/system-prompt/project-structure.md).

To assist you in using the AIND process, you can use [plans](./.tessl/system-prompt/example-plan.md).

# Project Configuration

## Ecosystem
This is a Java 21 project.
- Uses Maven as the build automation tool.

## Dependencies
- May only use Java SE 21 standard library modules.
- No other external libraries or frameworks are permitted unless added to a spec.

## API
- Within spec files, APIs are described in Java interface files or class definitions.

## Testing
- Uses JUnit 5 (JUnit Jupiter) for testing, with only basic JUnit configurations available.
- Tests may use JUnit 5 artifacts (e.g., org.junit.jupiter.api.*).
