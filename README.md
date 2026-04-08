# Online Quiz System - Evaluation Engine

This project contains the backend core logic for an Online Quiz System, built with Java and Maven. It focuses strictly on evaluating quiz submissions correctly and accurately calculating scores, which is crucial for EdTech platforms before publishing results.

## Key Features

1. **Robust Quiz Evaluation Logic:** The core system (`QuizEvaluator.java`) safely parses answers, handles incorrect matches efficiently, and totals accurate user scores.
2. **Comprehensive Unit Tests:** Utilizing the JUnit 5 framework, business logic is verified across edge-case scenarios including:
   - Correct answer validation 
   - Perfect score calculations 
   - Partial score handling
   - Error prevention on null or empty responses
3. **CI/CD Pipeline Preparedness:** Includes a `.github/workflows/ci-cd.yml` configured to parse code additions, run all test cases dynamically, build Docker images automatically, and run simulated deployments. 
4. **Cloud Native Ready (Kubernetes):** Features a hardened Dockerfile and a set of structural `yaml` definitions making it completely ready to be deployed as scalable pods behind a load balancer on any Kubernetes cluster.

## Running Tests Locally

To verify the core evaluation logic on your own machine:

1. Open your terminal in the directory of this project.
2. Execute the following maven command:
```bash
mvn test
```
This will compile the Java logic and assert all unit test metrics.

## File Navigation

- **Core Logic:** `src/main/java/com/quiz`
- **Unit Tests:** `src/test/java/com/quiz`
- **DevOps/Docker:** `Dockerfile` & `.github/workflows`
- **Kubernetes Resources:** `k8s/`

© sooriyamoorthy0107.
