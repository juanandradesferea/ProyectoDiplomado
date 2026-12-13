let iconMenu = document.getElementById('menu-toggle');
let layout = document.getElementById('layout');

iconMenu.addEventListener('click', function() {
    layout.classList.toggle('close-menu');
})