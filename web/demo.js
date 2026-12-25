const status = document.querySelector("#status");
const app = document.querySelector("#app");

// The site can live in a subfolder, so find the JAR next to this page.
const folder = "/app" + new URL(".", location.href).pathname;

// Hide the loading message when the first Java window opens.
new MutationObserver((_, observer) => {
  if (!app.querySelector(".cjTitleBar")?.checkVisibility({ visibilityProperty: true })) return;
  status.textContent = "Java is running. Try adding a deposit or a cost.";
  observer.disconnect();
}).observe(app, { attributes: true, childList: true, subtree: true });

try {
  await cheerpjInit({ version: 17, status: "none" });
  cheerpjCreateDisplay(820, 870, app);
  await cheerpjRunJar(folder + "wallet.jar");
} catch (error) {
  status.textContent = "The demo could not start. Please reload the page.";
  console.error(error);
}
