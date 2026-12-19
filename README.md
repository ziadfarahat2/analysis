# CSEN 703 — Assignment Milestones
**The Pharaoh’s Causeway**

- **Deadline:** Thursday, 17 December 2026, at 23:59
- **Weight:** 15% of your course grade
- **Type:** Individual assignment
- **Submission:** [Answer form](https://docs.google.com/forms/d/e/1FAIpQLSd5YrW2c9kyUd-GLp5bJ0W5nvLfKufVzQHl-YYumMmQL9pbjw/viewform)

I recommend splitting the assignment into **7 milestones**, with an estimated total workload of **10–15 hours**.

---

## Milestone 1 — Problem Understanding & Setup
**Estimated time:** 30 minutes

- [ ] Understand the problem and cost function.
- [ ] Calculate your personal `F` using your student ID.
- [ ] Set up the Java project.
- [ ] Create `Causeway.java`.
- [ ] Verify your understanding using the provided example.

**Deliverable:** A working Java environment and a clear understanding of the problem.

## Milestone 2 — AI-Generated Solutions
**Part 1 · Estimated time:** 1–2 hours

- [ ] Explain the problem to an AI tool in your own words.
- [ ] Request the three required implementations.
  - `solveDC` — Divide and conquer without memoization.
  - `solveDP` — Dynamic programming.
  - `solveGreedy` — Greedy algorithm.
- [ ] Request time complexity and correctness claims for each.
- [ ] Review the implementations and ask follow-up questions.
- [ ] Compile the code and fix compilation errors only.
- [ ] Save the complete AI conversation.

**Deliverable:** Three compiling Java methods and a conversation file.

## Milestone 3 — Correctness Verification
**Part 2 · Estimated time:** 2–3 hours

- [ ] Create an independent brute-force checker to establish the true minimum.
- [ ] Generate random test cases using your personal `F`.
- [ ] Compare all three methods against the checker.
- [ ] Determine which methods are always correct.
- [ ] Find a valid counterexample for each incorrect method.
- [ ] Identify the correct justification for DP, if applicable.

For every incorrect method, record:

| Required evidence | Constraint |
|---|---|
| Input array | At most 8 segments |
| Segment values | Between 1 and 9 |
| Feast cost | Your personal `F` |
| Returned cost | Actual method output |
| True minimum | Independently verified |
| Optimal crew plan | Crew lengths |
| Greedy crew plan | If greedy is incorrect |

**Deliverable:** Verified correctness verdicts and suitable counterexamples.

## Milestone 4 — Theoretical Complexity Analysis
**Part 3a, 3b, 3d · Estimated time:** 1–2 hours

- [ ] Analyze the actual implementation of each method.
- [ ] Identify the appropriate recurrence form from the five provided.
- [ ] Determine the recurrence parameters.
- [ ] Derive the tight Θ-bound.
- [ ] Compare your findings with the AI's original claims.

Complete a table like this:

| Method | Recurrence form | Parameters | Actual Θ | AI claim | AI correct? |
|---|---|---|---|---|---|
| solveDC | | | | | |
| solveDP | | | | | |
| solveGreedy | | | | | |

**Deliverable:** Completed theoretical complexity analysis.

## Milestone 5 — Experimental Performance Testing
**Part 3c · Estimated time:** 1–2 hours

- [ ] Create a separate benchmarking program.
- [ ] Generate random inputs of increasing sizes.
- [ ] Use at least 6 sizes per method.
- [ ] Perform JVM warm-up runs.
- [ ] Measure execution using `System.nanoTime()`.
- [ ] Repeat each measurement several times.
- [ ] Record the minimum execution time in milliseconds.
- [ ] Compare observed growth against theoretical complexity.

**Deliverable:** A timing table containing at least **18 measurements** and an interpretation of the results.

Use different input-size ranges for each algorithm where necessary, particularly if one has exponential runtime.

## Milestone 6 — Divisive Divide and Conquer
**Part 4 · Estimated time:** 3–4 hours  
**Difficulty:** Highest

- [ ] Classify the original `solveDC` as divisive or subtractive.
- [ ] Ensure the classification agrees with its recurrence.
- [ ] Implement `solveDCSplit`.
- [ ] Split the input at the midpoint.
- [ ] Correctly handle crews crossing the midpoint.
- [ ] Ensure no memoization or shared answer tables are used.
- [ ] Verify correctness against the brute-force checker.
- [ ] Determine its recurrence and Θ-bound.
- [ ] Choose your preferred algorithm among DP, DCSplit and Greedy.

If your original `solveDC` already satisfies the midpoint requirements, the assignment allows you to submit a copy.

**Deliverable:** A fourth working method and completed Part 4 analysis.

## Milestone 7 — Final Review & Submission
**Estimated time:** 1 hour

- [ ] Verify all four method signatures.
- [ ] Compile using only the Java standard library.
- [ ] Ensure the original three AI-generated methods remain unchanged except for compilation fixes.
- [ ] Remove unnecessary debugging output.
- [ ] Verify that all answers match the submitted code.
- [ ] Complete Parts 2–4 in the answer form.
- [ ] Package the required files.
- [ ] Upload and submit before the deadline.

### Required ZIP structure

```text
FirstName_XX_XXXXX.zip
├── Causeway.java
└── AI_Conversation.txt
```

The conversation can also be a `.md` file. Testing and benchmarking programs should remain outside the submission ZIP.

**Deliverable:** Successfully submitted assignment.

---

## Recommended Schedule

| Date | Milestones | Estimated workload |
|---|---|---:|
| **Dec 13 — Sunday** | M1 — Setup, M2 — AI solutions | 1.5–2.5 hrs |
| **Dec 14 — Monday** | M3 — Correctness verification | 2–3 hrs |
| **Dec 15 — Tuesday** | M4 — Complexity, M5 — Benchmarking | 2–4 hrs |
| **Dec 16 — Wednesday** | M6 — Divisive divide and conquer | 3–4 hrs |
| **Dec 17 — Thursday** | M7 — Review and submission | 1 hr |

## Milestone Dependencies

```text
M1  Problem Understanding
         │
         ▼
M2  AI-Generated Solutions
         │
    ┌────┴────┐
    ▼         ▼
M3 Testing   M4 Complexity
    │         │
    │         ▼
    │        M5 Benchmarking
    │         │
    └────┬────┘
         ▼
M6  Divisive Divide and Conquer
         │
         ▼
M7  Final Submission
```

## Important Grading Considerations

- **Preserve the AI-generated code.** An incorrect algorithm can still earn marks through a correct analysis and valid counterexample.
- **Keep the entire AI conversation.** A missing or empty conversation file costs marks.
- **Run your own benchmarks.** Every submitted timing must come from your own execution.
- **Make your own correctness judgments.** The assignment explicitly requires independent verification.
- **No written report is required.** Analysis and results go directly into the answer form.

**My recommendation:** Start Milestone 6 early if possible. Handling crews that cross the midpoint is likely the most technically challenging part of the assignment, and having a working brute-force checker from Milestone 3 will make it significantly easier to validate.
