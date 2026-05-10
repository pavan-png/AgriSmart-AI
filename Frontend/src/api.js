import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api'
})

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('iams-token')
  if (token) {
    config.headers['X-Auth-Token'] = token
  }
  return config
})

const withLanguage = (language) => ({
  headers: {
    'X-Language': language || 'english'
  }
})

export const registerUser = async (payload) =>
  (await api.post('/auth/register', payload)).data

export const loginUser = async (payload) =>
  (await api.post('/auth/login', payload)).data

export const fetchDashboard = async () =>
  (await api.get('/dashboard')).data

export const suggestCrop = async (payload, language) =>
  (await api.post('/crop/suggest', payload, withLanguage(language))).data

export const planIrrigation = async (payload, language) =>
  (await api.post('/irrigation/plan', payload, withLanguage(language))).data

export const predictDisease = async (payload, language) => {
  const formData = new FormData()
  formData.append('cropName', payload.cropName)
  formData.append('symptoms', payload.symptoms)
  formData.append('temperature', payload.temperature)
  formData.append('humidity', payload.humidity)
  payload.images.forEach((file) => formData.append('images', file))

  return (
    await api.post('/disease/predict', formData, {
      ...withLanguage(language),
      headers: {
        ...withLanguage(language).headers,
        'Content-Type': 'multipart/form-data'
      }
    })
  ).data
}

export const detectPest = async (payload, language) => {
  const formData = new FormData()
  formData.append('cropName', payload.cropName)
  formData.append('fieldObservation', payload.fieldObservation)
  payload.images.forEach((file) => formData.append('images', file))

  return (
    await api.post('/pest/detect', formData, {
      ...withLanguage(language),
      headers: {
        ...withLanguage(language).headers,
        'Content-Type': 'multipart/form-data'
      }
    })
  ).data
}
