# Discussion: Learning Programming in the Age of AI

## 1. The Shift in Learning Philosophy
In the era of generative AI, the definition of "learning to process" is shifting from **syntax memorization** to **system architecture and verification**. 

We should view AI not as an oracle that solves problems, but as a **Junior Developer** paired with us. Our job is no longer just to type code, but to:
1.  **Architect the solution:** Define *what* needs to be built (e.g., deciding to use a Producer-Consumer pattern).
2.  **Verify the output:** rigorously review the AI-generated code for race conditions, logic errors, or security flaws.
3.  **Debug complex integrations:** AI often fails at connecting distinct components; this is where human logic is required.

## 2. Balancing Assistance vs. Dependency
To balance the use of AI, there is a technique known as the **"Clean Room" Technique**:
* **Brainstorming Phase (AI Allowed):** Use AI to discuss high-level concepts, ask for examples of specific libraries (e.g., "How does `BlockingQueue` work in Java?"), or generate boilerplate code.
* **Implementation Phase (AI Restricted):** When writing the core logic, turn the AI off. Write the actual implementation yourself to ensure the neural pathways for logic are formed in your brain.
* **Review Phase (AI Allowed):** Paste your code back into the AI and ask, "Can this be optimized?" or "Are there edge cases I missed?"

## 3. Proposal for Evaluation: The "5-Minute Oral Defense"
Traditional assignments that only grade the final code are no longer sufficient, as AI can generate a working solution in seconds.

**The Proposal:**
I suggest shifting the evaluation metric from "Does the code run?" to "Does the student understand the code?" by implementing a mandatory **5-minute fast questioning session** for every submission.

**Mechanism:**
This method, which I have seen successfully implemented in our Computer Vision course by Eng. Marah Hasan, involves a brief interview where the instructor asks:
1.  **Random Logic Checks:** Pointing to a random line (e.g., `queue.take()`) and asking, "What happens here if the queue is empty?"
2.  **Architectural Justification:** asking "Why did you choose `ArrayBlockingQueue` instead of `LinkedList`?"
3.  **Error Handling Scenarios:** "Where in this code is the deadlock prevention logic?"

**Why this works:**
* **It validates comprehension:** A student who copied an AI solution blindly will fail to answer *why* specific choices were made.
* **It encourages "Smart" AI usage:** Students can still use AI to learn, but they are forced to study the output deeply to prepare for the defense.
* **It mimics industry standards:** In the real world, code reviews require engineers to defend their implementation decisions to their team.

**The problem with this proposal:**
While successfully and brilliantly implemented by Eng. Marah Hasan in our computer vision course, we are only 10 students there. We have also more time (one class weakly) while in this course we are 17 and we have 1 class every 2 weeks. so a method like this is so time consuming.

## 4. Proposal for Evaluation: The "Round-Robin Integrity Audit"

### The Challenge: Scalability
While a **"5-Minute Oral Defense"** has been successfully and brilliantly implemented by **Eng. Marah Hasan** in our Computer Vision course, that course has fewer students (10) and meets weekly. Given that this course has a larger cohort (17 students) and meets bi-weekly, interviewing every student for every assignment would consume too much lecture time.

### The Solution: A Stochastic Approach
To adapt this method for scalability while maintaining fairness, I propose the **Round-Robin Integrity Audit**:

#### The Mechanism
1.  **Baseline Grading:** All students submit their code, which is graded normally for functionality and structure. This establishes a "Provisional Grade."
2.  **The Integrity Audit:** During the lecture, the instructor selects **3-5 random students** for a strict 5-minute defense.
    * **Pass:** If the student successfully explains their code (e.g., answering *"What happens here if the queue is empty?"*), their Provisional Grade is finalized.
    * **Fail:** If the student cannot explain basic logic (indicating blind AI copy-pasting), the grade for that assignment drops to **Zero**.
3.  **The Round-Robin System:** The instructor tracks who has been audited. Over the course of the semester, **every student** is guaranteed to be audited at least 2-3 times.

### Why this is Fair & Scalable
* **Time Management:** It requires only ~15 minutes of class time per session.
* **Equality:** By the end of the semester, everyone has faced the same scrutiny.
* **Deterrence:** Because students do not know *which* week they will be picked, they must be prepared to defend their code **every single time**. This forces them to actually study the material, even if they used AI assistance.
