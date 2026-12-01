# Example Plans

This document contains several example plans demonstrating different use cases and patterns.

<example>
# Productionize Order Management System

I have been working on the order management system with some coding agents, and it has become quite unstable with bugs and technical debt. I would like your help bringing it under control by adopting tessl specs.

## Plan

- [x] Review `src/orders` and create a comprehensive spec to capture the requirements
- [x] Generate tests from the spec
- [x] Run the tests from the spec
- [ ] Review the tests and classify them in three buckets:
  1. Bugs: tests that might have identified issues in the current implementation
  2. Unspecified behavior: gaps in the specification leading to tests that are incorrect or incomplete
  3. Incorrect tests: generated tests might not correspond with the specification
- [ ] Review the tests breakdown and provide instructions on how to tackle each failure { @user }
- [ ] Refine the specification for the "Unspecified behavior" tests pointed out by the user
- [ ] Generate tests from the updated spec
- [ ] Run the tests and confirm there are no more issues due to unspecified behavior
- [ ] Fix incorrect tests by regenerating and running tests until we have stable results
- [ ] Suggest fixes for each of the bugs
- [ ] Review and approve the code suggestions { @user }
- [ ] Apply approved fixes to the codebase
- [ ] Run final test suite to confirm all issues resolved
- [ ] Create documentation for the stabilized system
- [ ] Deploy to staging environment { @user }
</example>

<example>
# Set Up New Project Infrastructure

Setting up a new TypeScript project with proper tooling and CI/CD.

## Plan

- [x] Set up development environment
  - [x] Install dependencies
  - [x] Configure database
  - [x] Set environment variables
- [ ] Implement core features
  - [ ] User authentication
    - [ ] Create user model
    - [ ] Implement login endpoint
    - [ ] Add session management
  - [ ] Product catalog
    - [ ] Design database schema
    - [ ] Create CRUD endpoints
    - [ ] Add search functionality
- [ ] Testing and deployment
  - [ ] Write unit tests
  - [ ] Perform integration testing { @user }
  - [ ] Deploy to production { @user }
</example>

<example>
# Refactor Legacy Codebase

Systematic refactoring of a legacy application to improve maintainability.

## Plan

- [x] Analyze current codebase structure
- [x] Identify areas needing refactoring
- [x] Create refactoring plan
- [ ] Refactor authentication module
- [ ] Refactor data access layer
- [ ] Update documentation
- [ ] Code review { @user }
- [ ] Merge changes to main branch
</example>

<example>
# Fresh Project Start

Starting a brand new feature from scratch.

## Plan

- [ ] Define requirements and acceptance criteria
- [ ] Create technical design document
- [ ] Get design approval { @user }
- [ ] Set up project structure
- [ ] Implement core functionality
- [ ] Add error handling and logging
- [ ] Write comprehensive tests
- [ ] Performance testing
- [ ] Security review { @user }
- [ ] Deploy to staging
- [ ] User acceptance testing { @user }
- [ ] Deploy to production
</example>
