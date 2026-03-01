import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

export const shortenUrl = (originalUrl) => {
  return api.post('/url/shorten', { originalUrl })
}

export const getHistory = () => {
  return api.get('/url/history')
}

export const getStats = (shortCode) => {
  return api.get(`/url/stats/${shortCode}`)
}
