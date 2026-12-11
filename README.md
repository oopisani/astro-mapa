<p align="center">
  <img src="assets/logo.png" alt="Céu Tropical" width="320">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-161b22?style=flat&logo=openjdk&logoColor=facc15" alt="Java">
  <img src="https://img.shields.io/badge/Spring%20Boot-161b22?style=flat&logo=springboot&logoColor=7ef9b4" alt="Spring Boot">
  <img src="https://img.shields.io/badge/PostgreSQL-161b22?style=flat&logo=postgresql&logoColor=9db8ff" alt="PostgreSQL">
  <img src="https://img.shields.io/badge/JavaScript-161b22?style=flat&logo=javascript&logoColor=facc15" alt="JavaScript">
  <img src="https://img.shields.io/badge/Leaflet-161b22?style=flat&logo=leaflet&logoColor=7ef9b4" alt="Leaflet">
  <img src="https://img.shields.io/badge/HTML5-161b22?style=flat&logo=html5&logoColor=ffbd94" alt="HTML5">
  <img src="https://img.shields.io/badge/CSS3-161b22?style=flat&logo=css&logoColor=8efdfe" alt="CSS3">
  <img src="https://img.shields.io/badge/Netlify-161b22?style=flat&logo=netlify&logoColor=8efdfe" alt="Netlify">
  <img src="https://img.shields.io/badge/Zenifra-161b22?style=flat&logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAyNCAyNCIgZmlsbD0iIzhlZmRmZSI%2BPHBhdGggZD0iTTQgNGgxNnYzLjVMOS41IDE2LjVIMjBWMjBINHYtMy41TDE0LjUgNy41SDRWNHoiLz48L3N2Zz4=" alt="Zenifra">
</p>

---

**Céu Tropical** is a full-stack platform and **RESTful API** dedicated to Brazil's night skies, where people can explore and mark locations with low light pollution across the country. Built to celebrate and value our own skies, it combines a Spring Boot backend and an interactive map to encourage knowledge sharing, help people find stargazing spots away from urban chaos, and spark a discussion about the impact of artificial light on sky quality.

<details>
  <summary>Ler em Português (BR)</summary>
  <br>
  O <strong>Céu Tropical</strong> é uma plataforma full-stack e <strong>API RESTful</strong> dedicada aos céus noturnos do Brasil, onde as pessoas podem descobrir e registrar locais com baixa poluição luminosa pelo país. Criado para valorizar o que é nosso, o projeto une um backend em Spring Boot a um mapa interativo para incentivar a troca de conhecimento, ajudar a encontrar pontos de observação astronômica longe do excesso de luzes urbanas e promover o debate sobre o impacto da poluição luminosa na qualidade do céu.
</details>

## Architecture & API

- **RESTful & HATEOAS Backend:** Built with Java & Spring Boot (Richardson Maturity Level 3 via Spring HATEOAS), persisting geospatial observations in PostgreSQL with Flyway migrations.
- **Validation & Security:** Brazil bounding-box coordinate validation, payload size limits, honeypot bot protection, input sanitization, and Bucket4j rate limiting.
- **API Documentation:** Interactive endpoints documented via OpenAPI / Swagger UI.
