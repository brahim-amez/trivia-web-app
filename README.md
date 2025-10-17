# Trivia Application

### Gemaakt met

- **Java 21** (Spring Boot)
- **Maven 3.6+**
- **Node.js 22.20.0** and **npm**
- **Angular CLI** (`npm install -g @angular/cli`)

---

## 📦 Backend Setup

De backend zit in de `trivia` folder en is gemaakt in **Spring Boot** en **Maven**.

### Stappen om de applicatie op te starten:

1. Navigeer naar de backend folder:
   ```bash
   cd trivia
   ```

2. Clean en build de project:
   ```bash
   mvn clean install
   ```

3. Run de applicatie:
   ```bash
   mvn spring-boot:run
   (of via IDE)
   ```

De backend zal starten op `http://localhost:8080` (default port).

---

## 🎨 Frontend Setup

De frontend zit in de `trivia-frontend` folder en is gemaakt in **Angular 20.3.5**.

### Stappen om de applicatie op te starten:

1. Navigeer naar de frontend folder:
   ```bash
   cd trivia-frontend
   ```

2. Installeer de dependencies:
   ```bash
   npm install
   ```

3. Start de development server:
   ```bash
   ng serve
   ```

De frontend zal starten op `http://localhost:4200`.
