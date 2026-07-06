const APP_URL = localStorage.getItem('DRIVEGO_APP_URL') || 'http://localhost:4200/escuelas';
document.getElementById('appLinkTop').href = APP_URL;
document.getElementById('appLinkHero').href = APP_URL;
