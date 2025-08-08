# Plan Format

A plan is a markdown document that outlines tasks to be completed. Plans use a specific format to enable both human and AI collaboration.

Examples can be found [here](./example-plan.md).

## Structure

### Title
Plans start with a markdown heading (#) that describes the overall objective.

### Description (Optional)
After the title, you can include a description providing context about what the plan aims to achieve.

### Task Lists
Tasks are represented using markdown checkboxes:
- `- [ ]` for pending tasks
- `- [x]` for completed tasks

**Important**: Tasks must be completed in order. You cannot mark a task as complete if there are uncompleted tasks before it in the list.

Tasks can be nested to show relationships and sub-tasks:
```markdown
- [ ] Main task
  - [ ] Sub-task 1
  - [ ] Sub-task 2
    - [ ] Sub-sub-task
```

### Special Markers

#### User Assignment
Tasks that require user intervention are marked with `{ @user }`:
```markdown
- [ ] Review and approve the design { @user }
```

This indicates the task cannot be completed without user action.

## Task Completion Rules

1. **Sequential Completion**: Tasks must be completed in the order they appear. You cannot skip ahead.
2. **Nested Task Order**: Complete all sub-tasks of a parent before marking the parent as complete.
3. **No Gaps**: There should never be uncompleted tasks before completed ones at the same nesting level.

Example of correct progression:
```markdown
# Initial state
- [ ] Task 1
- [ ] Task 2
- [ ] Task 3

# After completing Task 1
- [x] Task 1
- [ ] Task 2
- [ ] Task 3

# Invalid - cannot skip Task 2
- [x] Task 1
- [ ] Task 2  ❌ Cannot be uncompleted
- [x] Task 3  ❌ When earlier task is pending
```

## Best Practices

1. **Be Specific**: Each task should be actionable and have a clear completion criteria
2. **Logical Ordering**: Arrange tasks in the order they should be completed
3. **Appropriate Granularity**: Break down complex tasks into manageable sub-tasks
4. **Clear Dependencies**: Use nesting to show which tasks depend on others
5. **User Tasks**: Clearly mark tasks requiring user intervention

## Example Usage

```markdown
# Implement Authentication System

Add user authentication to the application with secure login and session management.

- [ ] Design authentication flow
  - [ ] Create flow diagrams
  - [ ] Define API endpoints
- [ ] Implement backend authentication
  - [ ] Set up user model
  - [ ] Create authentication endpoints
  - [ ] Add JWT token generation
- [ ] Review security implementation { @user }
- [ ] Add frontend login UI
  - [ ] Create login component
  - [ ] Integrate with backend API
- [ ] Write tests
  - [ ] Unit tests for auth logic
  - [ ] Integration tests for API
- [ ] Deploy to staging { @user }
```
