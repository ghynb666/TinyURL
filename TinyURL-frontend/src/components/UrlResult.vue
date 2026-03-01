<template>
  <div class="glass rounded-2xl p-6 md:p-8 mt-6 glow-border animate-glow">
    <div class="flex items-center justify-between mb-4">
      <span class="text-sm text-muted font-mono uppercase tracking-wider">
        短链接已生成
      </span>
      <span class="flex items-center gap-1 text-accent text-sm">
        <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
        </svg>
        成功
      </span>
    </div>
    
    <div class="bg-elevated rounded-xl p-4 mb-4">
      <div class="flex items-center justify-between gap-4">
        <a 
          :href="result.shortUrl" 
          target="_blank"
          class="text-accent font-mono text-lg hover:underline truncate"
        >
          {{ result.shortUrl }}
        </a>
        <button
          @click="copyToClipboard"
          class="flex-shrink-0 p-2 rounded-lg bg-surface hover:bg-border transition-colors group"
          :class="{ 'bg-accent/20': copied }"
        >
          <svg 
            v-if="!copied"
            class="w-5 h-5 text-muted group-hover:text-white transition-colors" 
            fill="none" 
            stroke="currentColor" 
            viewBox="0 0 24 24"
          >
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z" />
          </svg>
          <svg 
            v-else
            class="w-5 h-5 text-accent" 
            fill="none" 
            stroke="currentColor" 
            viewBox="0 0 24 24"
          >
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
          </svg>
        </button>
      </div>
    </div>
    
    <div class="text-xs text-muted">
      <span class="font-mono">原始链接:</span>
      <p class="truncate mt-1 text-white/70">{{ result.originalUrl }}</p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  result: Object
})

const copied = ref(false)

const copyToClipboard = async () => {
  try {
    await navigator.clipboard.writeText(props.result.shortUrl)
    copied.value = true
    setTimeout(() => {
      copied.value = false
    }, 2000)
  } catch (err) {
    console.error('Failed to copy:', err)
  }
}
</script>
