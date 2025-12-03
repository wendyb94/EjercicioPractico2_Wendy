document.addEventListener("DOMContentLoaded", function() {
  // Confirmación al eliminar
  const deleteForms = document.querySelectorAll("form[action*='/delete']");
  deleteForms.forEach(form => {
    form.addEventListener("submit", function(e) {
      if (!confirm("¿Seguro que quieres eliminar este registro?")) {
        e.preventDefault();
      }
    });
  });

  // Animación chic en botones
  const buttons = document.querySelectorAll("button");
  buttons.forEach(btn => {
    btn.addEventListener("mouseover", () => {
      btn.style.transform = "scale(1.05)";
    });
    btn.addEventListener("mouseout", () => {
      btn.style.transform = "scale(1)";
    });
  });
});
