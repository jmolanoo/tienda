document.addEventListener("DOMContentLoaded", function () {
  const overlay = document.getElementById("loading-overlay");

  function showLoading() {
    overlay.style.visibility = "visible";
  }

  function hideLoading() {
    overlay.style.visibility = "hidden";
  }

  document.querySelectorAll("form").forEach(form => {
    form.addEventListener("submit", () => {
      showLoading();
    });
  });

  document.querySelectorAll("a[href]").forEach(link => {
    link.addEventListener("click", (e) => {
      const href = link.getAttribute("href");
      if (href && !href.startsWith("#") && !href.startsWith("javascript:")) {
        showLoading();
      }
    });
  });

  window.addEventListener("beforeunload", () => {
    showLoading();
  });

  window.addEventListener("load", () => {
    hideLoading();
  });
});
