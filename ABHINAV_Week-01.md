# Weekly Internship Report (Week-01)

**Student Name:** Abhinav Dash  
**Project Title:** Food Delivery Application  
**Week:** 01  
**Date:** April 09, 2026

## 1. Overview
The primary objective of this initial week was to establish a solid foundation for the Food Delivery Application. This phase focused heavily on understanding the core project requirements, evaluating appropriate technology stacks, and configuring the physical development environment to ensure a streamlined workflow for the upcoming development cycles. 

## 2. Activities / Work Done
During this week, I successfully completed the following activities:
* **Project Understanding & Blueprinting:** Analyzed the core features required for a scalable food delivery platform, framing out the flow for customers, restaurant owners, and delivery personnel.
* **Technology Research:** Evaluated and finalized the tech stack. Selected MongoDB, Node.js, and Express.js for a robust backend, and HTML, CSS, and JavaScript for an interactive frontend. 
* **Environment Setup:** Configured essential development tools including Visual Studio Code (VS Code), Node.js runtime, and Git/GitHub for version control.
* **Backend Initialization:** Bootstrapped the Node.js project and engineered a foundational backend server utilizing the Express.js framework to handle initial HTTP routing.

## 3. Achievements
* Created a functional local development environment with all necessary dependencies and tools installed.
* Successfully established the introductory backend architecture. The basic Express.js server is now completely operational, routing default endpoints without failure.
* Initialized local version control with Git to track incoming project changes.

## 4. Challenges Faced
* **Environment Conflicts:** Encountered minor dependency routing issues when configuring npm packages globally versus locally for the Express environment.
* **Architectural Decisions:** Faced initial ambiguity forming the optimal folder structure to ensure backend scalability (i.e. properly separating routes from logic for a future MVC implementation).

## 5. Solutions Implemented
* **Dependency Management:** Resolved the npm issues by adhering strictly to localized package installations and meticulously managing `package.json` to lock dependency versions.
* **Structural Planning:** Researched industry standard Express setups and initialized a modular directory approach, preparing the project to easily accommodate future database schemas and API controllers.

## 6. Key Learnings
* Acquired a deeper, concrete understanding of Node.js ecosystem configurations and local server spin-up processing.
* Learned how the core HTTP module works behind the scenes in Express.js to streamline request parsing and response handling.
* Recognized the critical importance of extensive project planning and architectural mapping before writing substantial code.

## 7. Next Week Goals
* Integrate the application with a MongoDB database utilizing Mongoose.
* Design and implement the primary database schemas (e.g., User, Restaurant, Menu Items).
* Develop the initial layer of RESTful API endpoints (CRUD operations) for user authentication and fetching restaurant data.

## 8. Conclusion
Week 01 served as a highly productive initiation into the Food Delivery Application codebase. By successfully establishing the local environment, defining the technical direction, and coding the preliminary server boilerplate, the project is now stable and well-positioned to advance into the database execution and API implementation phases.

---

### Appendix A: Backend Server Implementation
```javascript
const express = require("express");
const app = express();

app.get("/", (req, res) => {
  res.send("Food Delivery App Running");
});

app.listen(3000, () => console.log("Server started"));
```

### Appendix B: Project Architecture Diagram
*(High-Level Data Flow)*

```text
User → Frontend → Backend → Database
```
