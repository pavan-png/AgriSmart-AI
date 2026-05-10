<div align="center">

<br/>

```
 █████╗  ██████╗ ██████╗ ██╗    ███████╗███╗   ███╗ █████╗ ██████╗ ████████╗     █████╗ ██╗
██╔══██╗██╔════╝ ██╔══██╗██║    ██╔════╝████╗ ████║██╔══██╗██╔══██╗╚══██╔══╝    ██╔══██╗██║
███████║██║  ███╗██████╔╝██║    ███████╗██╔████╔██║███████║██████╔╝   ██║       ███████║██║
██╔══██║██║   ██║██╔══██╗██║    ╚════██║██║╚██╔╝██║██╔══██║██╔══██╗   ██║       ██╔══██║██║
██║  ██║╚██████╔╝██║  ██║██║    ███████║██║ ╚═╝ ██║██║  ██║██║  ██║   ██║       ██║  ██║██║
╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═╝╚═╝    ╚══════╝╚═╝     ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝       ╚═╝  ╚═╝╚═╝
```

### AI-Powered Agriculture Management Platform

*Crop intelligence · Disease detection · Pest analysis · Smart irrigation — all running on pure Java ML/DL*

<br/>

![Java](https://img.shields.io/badge/Java_17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![React](https://img.shields.io/badge/React_18-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)
![Deeplearning4j](https://img.shields.io/badge/Deeplearning4j-FF6F00?style=for-the-badge&logo=apache&logoColor=white)
![Weka](https://img.shields.io/badge/Weka_3.8-4CAF50?style=for-the-badge&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

<br/>

</div>

---

## 🌾 What is AgriSmart AI?

**AgriSmart AI** is a full-stack intelligent agriculture platform that puts four powerful ML/DL models directly in the hands of farmers — no cloud AI APIs, no black boxes. Every prediction runs on **Java-native machine learning**, keeping the system fast, private, and fully self-contained.

Built as a complete product: a secure Spring Boot backend serving a React dashboard, with JWT authentication, persistent farm records, and a real-time analytics overview.

<br/>

## ✨ Feature Modules

### 🦠 Disease Detection `(Deep Learning)`
Upload **4–5 field images** of your crop. A custom-trained **Deeplearning4j CNN** (96×96px, 3-channel) classifies the disease, returns a risk level, and provides actionable treatment recommendations. The model is serialized and persisted — no retraining on every restart.

### 🐛 Pest Detection `(Deep Learning)`
Same CNN architecture, separately trained on pest imagery. Identifies likely pest presence from photos and outputs severity rating with control measures.

### 🌱 Crop Suggestion `(Machine Learning)`
Input your soil profile — **N, P, K levels, pH, rainfall, and temperature**. A **Weka Random Forest classifier** predicts the optimal crop for your conditions, with reasoning returned to the dashboard.

### 💧 Smart Irrigation `(Machine Learning)`
Provide **soil moisture percentage, forecast rainfall, crop type, and temperature**. A **Weka Random Forest + Linear Regression** pipeline determines whether irrigation is needed and calculates exact **water volume in liters per acre**.

<br/>

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        React Frontend                        │
│              (Vite · React 18 · Axios · CSS)                 │
│                                                             │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐      │
│  │ Disease  │ │  Pest    │ │   Crop   │ │Irrigation│      │
│  │ Module   │ │ Module   │ │ Module   │ │  Module  │      │
│  └──────────┘ └──────────┘ └──────────┘ └──────────┘      │
│               ┌────────────────────┐                        │
│               │  Analytics Dashboard│                        │
│               └────────────────────┘                        │
└──────────────────────┬──────────────────────────────────────┘
                       │  REST API (Axios · Multipart)
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                  Spring Boot 4 Backend                       │
│                                                             │
│  AuthController  ─── JWT Token Auth (Spring Security)       │
│  DiseaseController ─ /api/disease/predict  (multipart)      │
│  PestController ──── /api/pest/detect      (multipart)      │
│  CropController ───── /api/crop/suggest                     │
│  IrrigationController /api/irrigation/plan                  │
│  DashboardController  /api/dashboard                        │
│  FarmController ───── /api/farms                            │
│                                                             │
│  ┌──────────────────────────────────────┐                   │
│  │           ML / DL Layer              │                   │
│  │                                      │                   │
│  │  Deeplearning4j CNN  ← Disease/Pest  │                   │
│  │  Weka RandomForest   ← Crop          │                   │
│  │  Weka RF + LinReg    ← Irrigation    │                   │
│  └──────────────────────────────────────┘                   │
│                                                             │
│  JPA Entities: Farm · FarmRecord · DiseaseAssessment        │
│                PestDetection · CropRecommendation           │
│                IrrigationPlan · AppUser                     │
└──────────────────────┬──────────────────────────────────────┘
                       │
              ┌────────┴────────┐
              │  MySQL / H2 DB  │
              └─────────────────┘
```

<br/>

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| **Frontend** | React 18, Vite 5, Axios, CSS3 |
| **Backend** | Java 17, Spring Boot 4, Spring Security |
| **Deep Learning** | Deeplearning4j (DL4J) 1.0.0-beta7, ND4J, DataVec |
| **Machine Learning** | Weka 3.8.6 (RandomForest, LinearRegression) |
| **Persistence** | Spring Data JPA, MySQL, H2 (dev/test) |
| **Auth** | JWT Token-based authentication |
| **Build** | Maven (backend), npm / Vite (frontend) |

<br/>

## 📁 Project Structure

```
agrismart-ai/
├── frontend/                   # React + Vite application
│   ├── src/
│   │   ├── App.jsx             # Main application with all four modules
│   │   ├── api.js              # Axios API client
│   │   ├── components/
│   │   │   ├── Card.jsx        # Reusable card component
│   │   │   └── MetricCard.jsx  # Dashboard metric display
│   │   └── styles.css
│   ├── index.html
│   └── package.json
│
└── backend/                    # Spring Boot application
    └── src/main/java/com/iams/
        ├── controller/         # REST endpoints
        ├── service/
        │   ├── model/
        │   │   ├── Dl4jImageClassifierService.java  # CNN inference
        │   │   ├── WekaCropModelService.java        # RF crop model
        │   │   └── WekaIrrigationModelService.java  # RF+LR irrigation
        │   ├── DiseasePredictionService.java
        │   ├── PestDetectionService.java
        │   ├── CropSuggestionService.java
        │   ├── IrrigationService.java
        │   ├── AnalyticsService.java
        │   └── AuthService.java
        ├── entity/             # JPA domain models
        ├── repository/         # Spring Data repositories
        ├── dto/                # Request/Response DTOs
        └── config/             # CORS, seeding, security config
```

<br/>

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Node.js 18+
- MySQL 8+ (or use H2 for local dev)
- Maven 3.9+

---

### 1. Clone the repository

```bash
git clone https://github.com/your-username/agrismart-ai.git
cd agrismart-ai
```

---

### 2. Backend Setup

```bash
cd backend
```

Configure your database in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/agrismart
spring.datasource.username=your_username
spring.datasource.password=your_password

# ML model paths
app.ml.disease-model-file=models/disease_model.zip
app.ml.pest-model-file=models/pest_model.zip
app.ml.disease-dataset-dir=datasets/disease
app.ml.pest-dataset-dir=datasets/pest
```

Run the backend:

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`

---

### 3. Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

The app will be available at `http://localhost:5173`

<br/>

## 🔌 API Reference

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/auth/register` | Register a new farmer account |
| `POST` | `/api/auth/login` | Login and receive JWT token |
| `GET` | `/api/dashboard` | Fetch analytics + sustainability tips |
| `POST` | `/api/disease/predict` | Predict crop disease (multipart images) |
| `POST` | `/api/pest/detect` | Detect pest from images (multipart) |
| `POST` | `/api/crop/suggest` | Recommend crop from soil parameters |
| `POST` | `/api/irrigation/plan` | Generate irrigation plan |
| `GET` | `/api/farms` | List farms for the logged-in user |

> **Authentication**: All endpoints except `/api/auth/*` require the header `Authorization: Bearer <token>`

<br/>

### Disease Detection — Example Request

```bash
curl -X POST http://localhost:8080/api/disease/predict \
  -H "Authorization: Bearer <your_token>" \
  -F "cropName=Tomato" \
  -F "symptoms=Yellow spots on leaves" \
  -F "temperature=32.5" \
  -F "humidity=78" \
  -F "images=@field1.jpg" \
  -F "images=@field2.jpg" \
  -F "images=@field3.jpg" \
  -F "images=@field4.jpg"
```

```json
{
  "diseaseName": "Early Blight",
  "riskLevel": "HIGH",
  "recommendation": "Apply copper-based fungicide. Remove infected leaves immediately..."
}
```

### Crop Suggestion — Example Request

```bash
curl -X POST http://localhost:8080/api/crop/suggest \
  -H "Authorization: Bearer <your_token>" \
  -H "Content-Type: application/json" \
  -d '{
    "soilPh": 6.5,
    "nitrogen": 80,
    "phosphorus": 40,
    "potassium": 35,
    "rainfall": 200,
    "temperature": 28,
    "waterAvailability": "medium"
  }'
```

```json
{
  "recommendedCrop": "Rice",
  "reasoning": "Soil pH and NPK levels are well-suited for rice cultivation..."
}
```

<br/>

## 📊 Dashboard Metrics

The analytics dashboard tracks these live metrics per user session:

| Metric | Description |
|---|---|
| **Total Farms** | Number of registered farms |
| **Disease Assessments** | Total disease predictions run |
| **Crop Recommendations** | Total crop suggestions generated |
| **Irrigation Plans** | Total irrigation plans created |
| **Pest Detections** | Total pest analyses performed |
| **Avg Health Score** | Computed across all farm records |

Sustainability tips are also dynamically served on the dashboard.

<br/>

## 🧠 ML/DL Model Details

### CNN — Disease & Pest Detection (Deeplearning4j)

```
Input:    96 × 96 × 3 (RGB image, normalized 0–1)
Layers:   Conv(32) → Pool → Conv(64) → Pool → Dense(128) → Output(softmax)
Optimizer: Adam
Loss:      Negative Log Likelihood
Epochs:    5 per training session
Batch:     8
Serialization: ModelSerializer → .zip file (persisted on disk)
```

The model trains on first launch if no saved model is found, then reuses the persisted file on subsequent startups.

### Random Forest — Crop Suggestion (Weka)

```
Classifier: weka.classifiers.trees.RandomForest
Features:   soilPh, nitrogen, phosphorus, potassium, rainfall,
            temperature, waterAvailability
Target:     crop label (multi-class)
```

### Random Forest + Linear Regression — Irrigation (Weka)

```
Stage 1 (RandomForest):  irrigationStatus (irrigate / skip)
Stage 2 (LinearRegression): waterLitersPerAcre (continuous)
Features: cropName, soilMoisture, forecastRainfall, temperature
```

<br/>

## 🔐 Security

- Passwords are hashed using **BCrypt** via Spring Security Crypto
- All protected routes require a **JWT Bearer token** in the `Authorization` header
- Token is stored client-side in `localStorage` and validated on every API call
- Sessions expire and prompt re-login automatically

<br/>

## 🌱 Sustainability

AgriSmart AI is built with sustainable agriculture in mind. Every dashboard response includes dynamically generated **sustainability tips** tailored to encourage water conservation, soil health, and responsible pesticide use.

<br/>


## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m 'Add some feature'`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request

<br/>

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

<br/>

---

<div align="center">

Built with ☕ Java · 🌿 Spring Boot · ⚛️ React · 🧠 Deeplearning4j · 📊 Weka

*AgriSmart AI — Empowering farmers with the power of AI, no cloud required.*

</div>
