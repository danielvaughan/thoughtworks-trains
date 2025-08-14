# Tessl

Tessl is a command-line tool for specification-driven software development. It helps you create, edit, and manage specifications, and then use them to generate code and tests.

## What is Tessl?

Tessl streamlines the development process by using a specification as the single source of truth. With Tessl, you can:

-   **Create specifications**: Define the behavior of your application in a clear and concise way.
-   **Edit specifications with AI**: Use natural language goals to have an AI modify your specifications.
-   **Generate code**: Automatically generate source code from your specifications.
-   **Generate tests**: Automatically generate a test suite to verify your code's correctness.
-   **Run tests**: Execute the generated tests.
-   **Fix code**: Automatically fix issues in your code based on test results.

## Installation

*(This section is a placeholder. Instructions on how to install Tessl will be added here.)*

## Usage

The main workflow of Tessl revolves around the specification file. Here are the main commands:

### 1. Create a specification

To start, you need to create a specification file. The `create-spec` command creates a new spec file at the given path.

```shell
tessl create-spec --spec specs/trains.md
```

### 2. Edit the specification

Once you have a specification, you can edit it. The `edit-spec` command allows you to modify the spec using a natural language goal. This is useful for making changes without having to manually edit the spec file.

```shell
tessl edit-spec --spec specs/trains.md --goal "add test cases"
```

### 3. Generate code and tests

After your specification is ready, you can generate code and tests from it.

To generate code, use the `generate-code` command:

```shell
tessl generate-code --spec specs/trains.md
```

To generate tests, use the `generate-tests` command:

```shell
tessl generate-tests --spec specs/trains.md
```

### 4. Run tests

To run the generated tests and verify your code, use the `run-tests` command:

```shell
tessl run-tests --spec specs/trains.md
```

### 5. Fix issues

If your tests fail, you can use the `fix` command to automatically attempt to fix the issues in your code.

```shell
tessl fix --spec specs/trains.md
```

## Example

Here's an example of a full workflow for a fictional `trains` application:

1.  **Create the spec**:
    ```shell
    tessl create-spec --spec specs/trains.md
    ```

2.  **Add test cases to the spec**:
    ```shell
    tessl edit-spec --spec specs/trains.md --goal "add test cases for express trains"
    ```

3.  **Generate code and tests**:
    ```shell
    tessl generate-code --spec specs/trains.md
    tessl generate-tests --spec specs/trains.md
    ```

4.  **Run the tests**:
    ```shell
    tessl run-tests --spec specs/trains.md
    ```

5.  **Fix any issues**:
    ```shell
    tessl fix --spec specs/trains.md
    ```

## Contributing

*(This section is a placeholder. Contribution guidelines will be added here.)*

## License

*(This section is a placeholder. License information will be added here.)*
