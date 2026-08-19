const express = require("express");
const app = express();

app.get("/", (req, res) => {
  res.send("Food Delivery App Running");
});

app.listen(3000, () => console.log("Server started"));
