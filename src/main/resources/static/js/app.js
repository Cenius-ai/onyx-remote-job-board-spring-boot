(function() {
  'use strict';

  function getTheme() {
    return document.documentElement.getAttribute('data-bs-theme') || 'dark';
  }

  function setTheme(t) {
    document.documentElement.setAttribute('data-bs-theme', t);
    localStorage.setItem('onyx-theme', t);
  }

  function toggleTheme() {
    setTheme(getTheme() === 'dark' ? 'light' : 'dark');
  }

  var toggle = document.getElementById('themeToggle');
  if (toggle) toggle.addEventListener('click', toggleTheme);

  var toggleMobile = document.getElementById('themeToggleMobile');
  if (toggleMobile) toggleMobile.addEventListener('click', toggleTheme);

  var menuBtn = document.getElementById('mobileMenuBtn');
  var sidebar = document.getElementById('sidebar');
  if (menuBtn && sidebar) {
    menuBtn.addEventListener('click', function() {
      sidebar.classList.toggle('open');
    });
  }

  document.addEventListener('click', function(e) {
    if (sidebar && sidebar.classList.contains('open')) {
      if (!sidebar.contains(e.target) && e.target !== menuBtn) {
        sidebar.classList.remove('open');
      }
    }
  });
})();
