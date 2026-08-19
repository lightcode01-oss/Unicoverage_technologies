# Food Delivery Application — Node.js Prototype (Week 1)

## Overview

This module contains the initial **Node.js & Express.js Backend Server Prototype** engineered during **Week 1** of the internship by **Abhinav Dash**.

It served as the preliminary research phase to analyze backend environment configuration, HTTP routing, and npm package management before transitioning into the primary Java/JDBC architecture.

## Structure

```text
backend-node/
├── server.js          # Express.js HTTP server entry point
├── package.json       # Node package configuration (Express v5.2.1)
└── package-lock.json  # Dependency lockfile
```

## Running the Node Server

### 1. Install Dependencies
```bash
npm install
```

### 2. Start Server
```bash
npm start
# Output: Server started
```

### 3. Verify Endpoint
Open browser or run curl:
```bash
curl http://localhost:3000/
# Output: Food Delivery App Running
```
