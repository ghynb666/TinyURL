<template>
  <div class="min-h-screen bg-void relative overflow-hidden">
    <div class="absolute inset-0 overflow-hidden pointer-events-none">
      <div class="absolute top-0 left-1/4 w-96 h-96 bg-accent/5 rounded-full blur-3xl"></div>
      <div class="absolute bottom-0 right-1/4 w-96 h-96 bg-accent/3 rounded-full blur-3xl"></div>
      <div class="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[800px] h-[800px] bg-accent/2 rounded-full blur-3xl"></div>
    </div>
    
    <div class="relative z-10 container mx-auto px-4 py-8 md:py-16">
      <header class="text-center mb-12 md:mb-20 animate-fade-in">
        <div class="inline-flex items-center gap-2 px-4 py-2 rounded-full glass mb-6">
          <span class="w-2 h-2 bg-accent rounded-full animate-pulse"></span>
          <span class="text-sm text-muted font-mono">v1.0.0</span>
        </div>
        <h1 class="text-5xl md:text-7xl font-display font-bold mb-4">
          <span class="text-gradient">TinyURL</span>
        </h1>
        <p class="text-lg md:text-xl text-muted max-w-md mx-auto">
          将长链接转化为简洁的短链接，让分享更简单
        </p>
      </header>

      <main class="max-w-2xl mx-auto">
        <UrlInput @shorten="handleShorten" :loading="loading" />
        
        <UrlResult 
          v-if="result" 
          :result="result" 
          class="animate-slide-up"
        />
        
        <HistoryTable 
          :history="history" 
          :loading="historyLoading"
          @refresh="fetchHistory"
          class="mt-8"
        />
      </main>

      <footer class="text-center mt-16 text-muted text-sm">
        <p>Built with Vue 3 + Spring Boot</p>
      </footer>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import UrlInput from './components/UrlInput.vue'
import UrlResult from './components/UrlResult.vue'
import HistoryTable from './components/HistoryTable.vue'
import { shortenUrl, getHistory } from './api/urlApi'

const loading = ref(false)
const historyLoading = ref(false)
const result = ref(null)
const history = ref([])

const handleShorten = async (url) => {
  loading.value = true
  try {
    const res = await shortenUrl(url)
    result.value = res.data
    await fetchHistory()
  } catch (error) {
    console.error('Failed to shorten URL:', error)
  } finally {
    loading.value = false
  }
}

const fetchHistory = async () => {
  historyLoading.value = true
  try {
    const res = await getHistory()
    history.value = res.data
  } catch (error) {
    console.error('Failed to fetch history:', error)
  } finally {
    historyLoading.value = false
  }
}

onMounted(() => {
  fetchHistory()
})
</script>
