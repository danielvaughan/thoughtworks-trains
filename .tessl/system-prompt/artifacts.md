# Artifacts

Each AIND tile is a collection of files that are linked together.
The spec is the main artifact that describes the requirements of the tile. Tests and code will be linked from the spec.

## Specs

Specs are markdown files with some annotations for parsing. They can contain the following sections, which are added in piece by piece by different steps or by the user directly:

- Name.
  - Followed by a short overview to explain overall purpose.
- Targets.
  - Relative link to the code file this spec targets.
  - There can be more multiple target code files, but it is best practice to have one.
- Capabilities.
  - Headings for each capability with an optional description.
    - List of test definitions for each capability, with relative links to the test files where they will be implemented.
- API.
  - Description of the module's API that code and tests will be written to conform to.
- Dependencies.
  - List of requirements the spec has on other modules, and which modules satisfy them.

A further explanation of each is provided below.

### Spec - Targets

Should contain at least one relative link to the code file that will contain the code this spec targets. This can be one of two flavors:

- [@generates](./relative/path/to/code/file) or
- [@describes](./relative/path/to/code/file)

@generates is used for true AI Native projects, where the code linked is generated from the spec, and we should expect that it can be updated at any time. This is the default.
@describes is used to provide a wrapper to an existing code file. This is provided to enable incremental development, where the spec can be refined to match the existing code so it can be used as a reference material and stepping stone to generated code.

A spec may contain multiple links if multiple code files are generated from or described by the spec, but it is best practice to have one spec for one code file.

### Spec - Capabilities

Capabilities:

- Should be precise and concise.
- Should explicitly describe the _intent_ of the capability, rather than describing the approach.
- Can optionally have a short description under the title to explain the capability in more detail.

Example:
"Reverses any string. Preserves capitalisation and whitespaces during reversal."

Test definitions:

- should be precise and testable
- Should describe exact inputs and outputs, which can be converted directly into test code.
- Each should be in a single list item under the capability, and have an [@test](./relative/path/to/test/file) annotation.

Example:
- "hello" becomes "olleh" [@test](./relative/path/to/test/file)

### Spec - API

- Describe the external interface for the module, including function signatures and parameters with types.
- Must be wrapped in code block with a language identifier, with an { .api } tag on the block.
- Should follow the format specified in the project configuration.

### Spec - Dependencies

List of dependencies on other tiles, files or external libraries that the tile is expected to have. No other dependencies should be assumed, unless explicitly specified in the project configuration or in a user goal. Links can either be to the spec for the module if available, or directly to the code itself if the spec is not available.

- Each lists whats expected from the dependency and has a link to the dependency.
- To understand the API of a dependency, the spec for that dependency should be referenced. The provided spec will be up to date with the version of the dependency that is expected to be used.
- New dependencies should only be added when explicitly requested by the user.

- Dependency requirements will be nested under a header with a { .dependencies } tag. The whole section can be skipped if there are no requirements
- Each requirement should have a { .dependency } tag and be followed by a link.
- For local dependencies, the link will be a relative path, for example [@satisfied-by](./relative/path/to/dependency-spec)
- For external dependencies a package name will be used, for example [@satisfied-by](package-name)
- For code dependencies, the link will be a relative path, for example [@satisfied-by](./relative/path/to/code-file). The correct import should be inferred from the path and the code file's contents.

Example:

## Dependencies { .dependencies }

### Code Dependency Example { .dependency }

Description of the requirements for the module.
[@satisfied-by](./relative/path/to/code-file)

### Spec Dependency Example { .dependency }

Description of the requirements for the module.
[@satisfied-by](./relative/path/to/dependency-spec)

### External Dependency Example { .dependency }

Description of the requirements for the module.
[@satisfied-by](package-name)

### Spec - Implementation details

Implementation details provide additional details that are incidental implementation by-products rather than user-specified capability.

- Implementation details are marked with a { .impl } tag.
- Any part of the spec may have this tag: an entire section, just one capability, just one test, etc.
  - Implementation details don't have to be in one section, they should be added to the most relevant point in the spec.
- [@test] links under the { .impl } tag should have `_impl` as a suffix to the test file name.
- When asked to edit specs, prefer to change implementation details first (over other specification elements).

  Example of an implementation detail capability and enclosed implementation detail test:

  ```
  Preserves capitalisation and whitespaces during reversal. { .impl }

  - "Hello" becomes "olleH" [@test](./relative/path/to/test/file_impl)
  ```

  Example of a normal capability, where one of the tests is an implementation detail:

  ```
  "Reverses any string."

  - "hello" becomes "olleh" [@test](./relative/path/to/test/file)
  - "Hello, world!" becomes "!dlrow ,olleH" [@test](./relative/path/to/test/file_impl) { .impl }
  ```

## Tests

The project configuration will specify the test runner that will be used, so the tests should be written to work within that framework.

Implement tests that encode exactly what the spec described:

- Every test must directly correspond to a test definition, and every definition must be tested.
- Tests must assume that the code under test will comply exactly with the API provided.
- Tests must be fully implemented, with no placeholders or "to be implemented" comments.
- Tests should not be unnecessarily strict and test for assumptions that are not explicit in the test definition.

## Code

Implemented in the correct language and ecosystem according to the project configuration.
Follows the API exactly. Makes good use of dependencies specified in the dependencies section, making sure not to re-implement functionality.

