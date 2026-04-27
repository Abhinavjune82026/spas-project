document.addEventListener("DOMContentLoaded", () => {
  const pwd = document.getElementById("password");
  const bar = document.getElementById("strength-bar");

  if (pwd && bar) {
    pwd.addEventListener("input", () => {
      let score = 0;
      if (/[a-z]/.test(pwd.value)) score++;
      if (/[A-Z]/.test(pwd.value)) score++;
      if (/[0-9]/.test(pwd.value)) score++;
      if (/[^a-zA-Z0-9]/.test(pwd.value)) score++;

      bar.style.width = (score * 25) + "%";
      bar.style.background = ["red", "orange", "yellow", "lightgreen", "green"][score];
    });
  }
});
