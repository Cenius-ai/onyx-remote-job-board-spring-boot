(function() {
  'use strict';
  var stored = localStorage.getItem('onyx-theme');
  var prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches;
  var theme = stored || (prefersDark ? 'dark' : 'dark');
  document.documentElement.setAttribute('data-bs-theme', theme);
})();
