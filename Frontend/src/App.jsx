import { useEffect, useMemo, useState } from 'react'
import {
  detectPest,
  fetchDashboard,
  loginUser,
  planIrrigation,
  predictDisease,
  registerUser,
  suggestCrop
} from './api'
import Card from './components/Card'
import MetricCard from './components/MetricCard'
import './styles.css'

const TEXT = {
  english: {
    appTitle: 'Innovative Agriculture Management System',
    appSubTitle: 'Java-Only ML/DL Agriculture Suite',
    appDescription: 'Random Forest models are used for crop and irrigation modules, while Java CNN models classify disease and pest images.',
    login: 'Login',
    register: 'Register',
    logout: 'Logout',
    name: 'Full Name',
    email: 'Email Address',
    password: 'Password',
    welcome: 'Welcome',
    totalFarms: 'Total Farms',
    diseaseAssessments: 'Disease Assessments',
    cropRecommendations: 'Crop Recommendations',
    irrigationPlans: 'Irrigation Plans',
    pestDetections: 'Pest Detections',
    avgHealthScore: 'Avg Health Score',
    sustainabilityTips: 'Sustainability Tips',
    diseaseTitle: 'Disease Detection (DL)',
    cropTitle: 'Crop Suggestion (ML)',
    irrigationTitle: 'Smart Irrigation (ML)',
    pestTitle: 'Pest Detection (DL)',
    dashboardTitle: 'Model Modules',
    dashboardHint: 'This version removes Groq and uses only Java ML and DL models.',
    openModule: 'Open Module',
    backToDashboard: 'Back to Dashboard',
    crop: 'Crop',
    symptoms: 'Symptoms',
    temperature: 'Temperature',
    humidity: 'Humidity',
    cropSuggestionPh: 'Soil pH',
    nitrogen: 'Nitrogen',
    phosphorus: 'Phosphorus',
    potassium: 'Potassium',
    rainfall: 'Rainfall',
    waterAvailability: 'Water Availability (low/medium/high)',
    soilMoisture: 'Soil Moisture %',
    forecastRainfall: 'Forecast Rainfall (mm)',
    fieldObservation: 'Field Observation',
    predictDisease: 'Run Disease Model',
    suggestCrop: 'Run Crop Model',
    generatePlan: 'Run Irrigation Model',
    detectPest: 'Run Pest Model',
    requestFailed: 'Request failed',
    risk: 'Risk',
    waterPerAcre: 'Water/Acre',
    severity: 'Severity',
    liters: 'liters',
    authHeading: 'Farmer Access',
    authDescription: 'Register once and use the ML/DL dashboard. Disease and pest modules require 4 or 5 images.',
    sessionExpired: 'Session expired. Please login again.',
    loading: 'Loading...',
    diseaseIntro: 'Upload 4 or 5 field images along with symptoms. The Deeplearning4j model will classify the disease.',
    pestIntro: 'Upload 4 or 5 pest or crop images. The Deeplearning4j model will classify likely pest presence.',
    cropIntro: 'Enter soil and weather values. The Java Random Forest model predicts the best crop.',
    irrigationIntro: 'Enter field moisture and weather values. Java ML models predict irrigation status and water volume.',
    imageUpload: 'Upload 4 or 5 images',
    modelSummary: 'Model Summary',
    diseaseModelInfo: 'Backend: Deeplearning4j CNN + multipart image upload',
    cropModelInfo: 'Backend: Weka RandomForest classifier',
    irrigationModelInfo: 'Backend: Weka RandomForest + LinearRegression',
    pestModelInfo: 'Backend: Deeplearning4j CNN + multipart image upload'
  }
}

const initialDisease = { cropName: '', symptoms: '', temperature: '', humidity: '', images: [] }
const initialCrop = { soilPh: '', nitrogen: '', phosphorus: '', potassium: '', rainfall: '', temperature: '', waterAvailability: '' }
const initialIrrigation = { cropName: '', soilMoisture: '', forecastRainfall: '', temperature: '' }
const initialPest = { cropName: '', fieldObservation: '', images: [] }
const initialAuth = { name: '', email: '', password: '' }
const MODULES = ['disease', 'crop', 'irrigation', 'pest']

function getText() {
  return TEXT.english
}

export default function App() {
  const [authMode, setAuthMode] = useState('login')
  const [authForm, setAuthForm] = useState(initialAuth)
  const [user, setUser] = useState(() => {
    const raw = localStorage.getItem('iams-user')
    return raw ? JSON.parse(raw) : null
  })
  const [isAuthenticated, setIsAuthenticated] = useState(false)
  const [checkingAuth, setCheckingAuth] = useState(true)
  const [dashboard, setDashboard] = useState(null)
  const [activeModule, setActiveModule] = useState('')
  const [diseaseForm, setDiseaseForm] = useState(initialDisease)
  const [cropForm, setCropForm] = useState(initialCrop)
  const [irrigationForm, setIrrigationForm] = useState(initialIrrigation)
  const [pestForm, setPestForm] = useState(initialPest)
  const [diseaseResult, setDiseaseResult] = useState(null)
  const [cropResult, setCropResult] = useState(null)
  const [irrigationResult, setIrrigationResult] = useState(null)
  const [pestResult, setPestResult] = useState(null)
  const [activeAction, setActiveAction] = useState('')
  const [error, setError] = useState('')
  const t = useMemo(() => getText(), [])

  useEffect(() => {
    verifySession()
  }, [])

  async function verifySession() {
    const token = localStorage.getItem('iams-token')
    if (!token) {
      setIsAuthenticated(false)
      setCheckingAuth(false)
      return
    }
    try {
      setCheckingAuth(true)
      const dashboardData = await fetchDashboard()
      setDashboard(dashboardData)
      setIsAuthenticated(true)
    } catch {
      clearSession()
      setError(t.sessionExpired)
    } finally {
      setCheckingAuth(false)
    }
  }

  function clearSession() {
    localStorage.removeItem('iams-token')
    localStorage.removeItem('iams-user')
    setUser(null)
    setIsAuthenticated(false)
    setDashboard(null)
    setActiveModule('')
  }

  async function loadDashboard() {
    try {
      const dashboardData = await fetchDashboard()
      setDashboard(dashboardData)
      setIsAuthenticated(true)
    } catch (err) {
      if (err?.response?.status === 401) {
        clearSession()
        setError(t.sessionExpired)
        return
      }
      setError(err?.response?.data?.message || t.requestFailed)
    }
  }

  function persistAuth(authResponse) {
    localStorage.setItem('iams-token', authResponse.token)
    localStorage.setItem('iams-user', JSON.stringify({ name: authResponse.name, email: authResponse.email }))
    setUser({ name: authResponse.name, email: authResponse.email })
    setIsAuthenticated(true)
  }

  async function handleAuthSubmit() {
    try {
      setError('')
      const response = authMode === 'register'
        ? await registerUser(authForm)
        : await loginUser({ email: authForm.email, password: authForm.password })
      persistAuth(response)
      setAuthForm(initialAuth)
      await loadDashboard()
    } catch (err) {
      setError(err?.response?.data?.message || t.requestFailed)
    }
  }

  async function handleAction(action, setter, actionKey) {
    try {
      setActiveAction(actionKey)
      setError('')
      const result = await action()
      setter(result)
      await loadDashboard()
    } catch (err) {
      if (err?.response?.status === 401) {
        clearSession()
        setError(t.sessionExpired)
        return
      }
      setError(err?.response?.data?.message || t.requestFailed)
    } finally {
      setActiveAction('')
    }
  }

  async function submitDisease() {
    if (diseaseForm.images.length < 4 || diseaseForm.images.length > 5) {
      setError('Please upload exactly 4 or 5 images for disease detection.')
      return
    }
    await handleAction(() => predictDisease({
      cropName: diseaseForm.cropName,
      symptoms: diseaseForm.symptoms,
      temperature: Number(diseaseForm.temperature),
      humidity: Number(diseaseForm.humidity),
      images: diseaseForm.images
    }), setDiseaseResult, 'disease')
  }

  async function submitCrop() {
    await handleAction(() => suggestCrop({
      soilPh: Number(cropForm.soilPh),
      nitrogen: Number(cropForm.nitrogen),
      phosphorus: Number(cropForm.phosphorus),
      potassium: Number(cropForm.potassium),
      rainfall: Number(cropForm.rainfall),
      temperature: Number(cropForm.temperature),
      waterAvailability: cropForm.waterAvailability
    }), setCropResult, 'crop')
  }

  async function submitIrrigation() {
    await handleAction(() => planIrrigation({
      cropName: irrigationForm.cropName,
      soilMoisture: Number(irrigationForm.soilMoisture),
      forecastRainfall: Number(irrigationForm.forecastRainfall),
      temperature: Number(irrigationForm.temperature)
    }), setIrrigationResult, 'irrigation')
  }

  async function submitPest() {
    if (pestForm.images.length < 4 || pestForm.images.length > 5) {
      setError('Please upload exactly 4 or 5 images for pest detection.')
      return
    }
    await handleAction(() => detectPest({
      cropName: pestForm.cropName,
      fieldObservation: pestForm.fieldObservation,
      images: pestForm.images
    }), setPestResult, 'pest')
  }

  function handleLogout() {
    clearSession()
    setDiseaseResult(null)
    setCropResult(null)
    setIrrigationResult(null)
    setPestResult(null)
    setError('')
  }

  if (checkingAuth) {
    return <div className="page"><header className="hero"><h1>{t.appSubTitle}</h1><p>{t.loading}</p></header></div>
  }

  if (!isAuthenticated || !user) {
    return (
      <div className="page">
        <header className="hero">
          <p className="eyebrow">{t.appTitle}</p>
          <h1>{t.appSubTitle}</h1>
          <p className="subtext">{t.appDescription}</p>
        </header>
        {error && <div className="error-banner">{error}</div>}
        <div className="auth-shell">
          <div className="auth-card">
            <div className="auth-switch">
              <button className={authMode === 'login' ? 'tab-button active' : 'tab-button'} type="button" onClick={() => setAuthMode('login')}>{t.login}</button>
              <button className={authMode === 'register' ? 'tab-button active' : 'tab-button'} type="button" onClick={() => setAuthMode('register')}>{t.register}</button>
            </div>
            <h2>{t.authHeading}</h2>
            <p className="auth-text">{t.authDescription}</p>
            {authMode === 'register' && <FormInput label={t.name} value={authForm.name} onChange={(value) => setAuthForm((prev) => ({ ...prev, name: value }))} />}
            <FormInput label={t.email} value={authForm.email} onChange={(value) => setAuthForm((prev) => ({ ...prev, email: value }))} />
            <FormInput label={t.password} type="password" value={authForm.password} onChange={(value) => setAuthForm((prev) => ({ ...prev, password: value }))} />
            <button className="action-button" type="button" onClick={handleAuthSubmit}>{authMode === 'register' ? t.register : t.login}</button>
          </div>
        </div>
      </div>
    )
  }

  return (
    <div className="page">
      <header className="hero">
        <div className="hero-top">
          <div />
          <button className="logout-button" type="button" onClick={handleLogout}>{t.logout}</button>
        </div>
        <p className="eyebrow">{t.appTitle}</p>
        <h1>{activeModule ? moduleTitle(activeModule, t) : t.appSubTitle}</h1>
        <p className="subtext">{t.welcome}, {user.name}</p>
      </header>

      {error && <div className="error-banner">{error}</div>}

      <section className="metrics-grid">
        <MetricCard label={t.totalFarms} value={dashboard?.totalFarms ?? 0} />
        <MetricCard label={t.diseaseAssessments} value={dashboard?.totalDiseaseAssessments ?? 0} />
        <MetricCard label={t.cropRecommendations} value={dashboard?.totalCropRecommendations ?? 0} />
        <MetricCard label={t.irrigationPlans} value={dashboard?.totalIrrigationPlans ?? 0} />
        <MetricCard label={t.pestDetections} value={dashboard?.totalPestDetections ?? 0} />
        <MetricCard label={t.avgHealthScore} value={dashboard ? dashboard.averageHealthScore.toFixed(1) : '0.0'} />
      </section>

      {!activeModule ? (
        <>
          <section className="single-col">
            <Card title={t.sustainabilityTips}>
              <ul className="tips">
                {(dashboard?.sustainabilityTips || []).map((tip, index) => <li key={index}>{tip}</li>)}
              </ul>
            </Card>
          </section>
          <section className="single-col">
            <Card title={t.modelSummary}>
              <div className="summary-grid">
                <div className="summary-item">{t.cropModelInfo}</div>
                <div className="summary-item">{t.irrigationModelInfo}</div>
                <div className="summary-item">{t.diseaseModelInfo}</div>
                <div className="summary-item">{t.pestModelInfo}</div>
              </div>
            </Card>
          </section>
          <section className="single-col">
            <Card title={t.dashboardTitle}>
              <p className="section-intro">{t.dashboardHint}</p>
              <div className="module-grid">
                {MODULES.map((moduleKey) => (
                  <button key={moduleKey} className="module-button" type="button" onClick={() => setActiveModule(moduleKey)}>
                    <span>{moduleTitle(moduleKey, t)}</span>
                    <small>{t.openModule}</small>
                  </button>
                ))}
              </div>
            </Card>
          </section>
        </>
      ) : (
        <section className="single-col">
          <div className="module-back-row">
            <button className="secondary-button" type="button" onClick={() => setActiveModule('')}>{t.backToDashboard}</button>
          </div>

          {activeModule === 'disease' && (
            <Card title={t.diseaseTitle}>
              <p className="section-intro">{t.diseaseIntro}</p>
              <FormInput label={t.crop} value={diseaseForm.cropName} onChange={(value) => setDiseaseForm((prev) => ({ ...prev, cropName: value }))} />
              <FormInput label={t.symptoms} value={diseaseForm.symptoms} onChange={(value) => setDiseaseForm((prev) => ({ ...prev, symptoms: value }))} />
              <FormInput label={t.temperature} type="number" value={diseaseForm.temperature} onChange={(value) => setDiseaseForm((prev) => ({ ...prev, temperature: value }))} />
              <FormInput label={t.humidity} type="number" value={diseaseForm.humidity} onChange={(value) => setDiseaseForm((prev) => ({ ...prev, humidity: value }))} />
              <ImageInput label={t.imageUpload} onChange={(files) => setDiseaseForm((prev) => ({ ...prev, images: files }))} />
              <button className="action-button" type="button" disabled={activeAction === 'disease'} onClick={submitDisease}>{activeAction === 'disease' ? '...' : t.predictDisease}</button>
              {diseaseResult && <ResultBlock title={diseaseResult.diseaseName} body={`${t.risk}: ${diseaseResult.riskLevel}\n\n${diseaseResult.recommendation}`} />}
            </Card>
          )}

          {activeModule === 'crop' && (
            <Card title={t.cropTitle}>
              <p className="section-intro">{t.cropIntro}</p>
              <FormInput label={t.cropSuggestionPh} type="number" value={cropForm.soilPh} onChange={(value) => setCropForm((prev) => ({ ...prev, soilPh: value }))} />
              <FormInput label={t.nitrogen} type="number" value={cropForm.nitrogen} onChange={(value) => setCropForm((prev) => ({ ...prev, nitrogen: value }))} />
              <FormInput label={t.phosphorus} type="number" value={cropForm.phosphorus} onChange={(value) => setCropForm((prev) => ({ ...prev, phosphorus: value }))} />
              <FormInput label={t.potassium} type="number" value={cropForm.potassium} onChange={(value) => setCropForm((prev) => ({ ...prev, potassium: value }))} />
              <FormInput label={t.rainfall} type="number" value={cropForm.rainfall} onChange={(value) => setCropForm((prev) => ({ ...prev, rainfall: value }))} />
              <FormInput label={t.temperature} type="number" value={cropForm.temperature} onChange={(value) => setCropForm((prev) => ({ ...prev, temperature: value }))} />
              <FormInput label={t.waterAvailability} value={cropForm.waterAvailability} onChange={(value) => setCropForm((prev) => ({ ...prev, waterAvailability: value }))} />
              <button className="action-button" type="button" disabled={activeAction === 'crop'} onClick={submitCrop}>{activeAction === 'crop' ? '...' : t.suggestCrop}</button>
              {cropResult && <ResultBlock title={cropResult.recommendedCrop} body={cropResult.reasoning} />}
            </Card>
          )}

          {activeModule === 'irrigation' && (
            <Card title={t.irrigationTitle}>
              <p className="section-intro">{t.irrigationIntro}</p>
              <FormInput label={t.crop} value={irrigationForm.cropName} onChange={(value) => setIrrigationForm((prev) => ({ ...prev, cropName: value }))} />
              <FormInput label={t.soilMoisture} type="number" value={irrigationForm.soilMoisture} onChange={(value) => setIrrigationForm((prev) => ({ ...prev, soilMoisture: value }))} />
              <FormInput label={t.forecastRainfall} type="number" value={irrigationForm.forecastRainfall} onChange={(value) => setIrrigationForm((prev) => ({ ...prev, forecastRainfall: value }))} />
              <FormInput label={t.temperature} type="number" value={irrigationForm.temperature} onChange={(value) => setIrrigationForm((prev) => ({ ...prev, temperature: value }))} />
              <button className="action-button" type="button" disabled={activeAction === 'irrigation'} onClick={submitIrrigation}>{activeAction === 'irrigation' ? '...' : t.generatePlan}</button>
              {irrigationResult && <ResultBlock title={irrigationResult.irrigationStatus} body={`${t.waterPerAcre}: ${irrigationResult.waterLitersPerAcre} ${t.liters}\n\n${irrigationResult.scheduleNote}`} />}
            </Card>
          )}

          {activeModule === 'pest' && (
            <Card title={t.pestTitle}>
              <p className="section-intro">{t.pestIntro}</p>
              <FormInput label={t.crop} value={pestForm.cropName} onChange={(value) => setPestForm((prev) => ({ ...prev, cropName: value }))} />
              <FormInput label={t.fieldObservation} value={pestForm.fieldObservation} onChange={(value) => setPestForm((prev) => ({ ...prev, fieldObservation: value }))} />
              <ImageInput label={t.imageUpload} onChange={(files) => setPestForm((prev) => ({ ...prev, images: files }))} />
              <button className="action-button" type="button" disabled={activeAction === 'pest'} onClick={submitPest}>{activeAction === 'pest' ? '...' : t.detectPest}</button>
              {pestResult && <ResultBlock title={pestResult.likelyPest} body={`${t.severity}: ${pestResult.severity}\n\n${pestResult.controlMeasures}`} />}
            </Card>
          )}
        </section>
      )}
    </div>
  )
}

function moduleTitle(moduleKey, t) {
  const map = {
    disease: t.diseaseTitle,
    crop: t.cropTitle,
    irrigation: t.irrigationTitle,
    pest: t.pestTitle
  }
  return map[moduleKey] || t.dashboardTitle
}

function FormInput({ label, value, onChange, type = 'text' }) {
  const isNumber = type === 'number'
  return (
    <label className="field">
      <span>{label}</span>
      <input type={type} value={value} inputMode={isNumber ? 'decimal' : undefined} step={isNumber ? 'any' : undefined} onChange={(e) => onChange(e.target.value)} />
    </label>
  )
}

function ImageInput({ label, onChange }) {
  return (
    <label className="field">
      <span>{label}</span>
      <input type="file" accept="image/*" multiple onChange={(e) => onChange(Array.from(e.target.files || []))} />
    </label>
  )
}

function ResultBlock({ title, body }) {
  return (
    <div className="result-wrapper">
      <strong>{title}</strong>
      <pre className="result-block">{body}</pre>
    </div>
  )
}