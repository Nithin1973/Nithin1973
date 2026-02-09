const form = document.getElementById("chatbot-form");
const responseBox = document.getElementById("chatbot-response");

if (form) {
  form.addEventListener("submit", async (event) => {
    event.preventDefault();
    responseBox.textContent = "Thinking...";

    const formData = new FormData(form);
    const response = await fetch(`${form.getAttribute("action") || "chatbot"}`, {
      method: "POST",
      body: formData,
    });

    if (!response.ok) {
      responseBox.textContent = "The assistant is unavailable right now.";
      return;
    }

    const data = await response.json();
    responseBox.textContent = data.response || "Try again with another question.";
  });
}
