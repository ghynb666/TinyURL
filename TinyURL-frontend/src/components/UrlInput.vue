<template>
  <div class="glass rounded-2xl p-6 md:p-8 glow-border">
    <div class="flex flex-col gap-4">
      <label class="text-sm text-muted font-mono uppercase tracking-wider">
        输入长链接
      </label>
      <div class="relative">
        <input
          v-model="url"
          type="url"
          placeholder="https://example.com/very/long/url/that/needs/shortening"
          class="w-full bg-elevated border border-border rounded-xl px-5 py-4 text-white placeholder-muted/50 focus:outline-none focus:border-accent/50 focus:ring-1 focus:ring-accent/20 transition-all font-mono text-sm"
          @keyup.enter="handleSubmit"
        />
        <div 
          v-if="url"
          class="absolute right-4 top-1/2 -translate-y-1/2 text-muted text-xs font-mono"
        >
          {{ url.length }} 字符
        </div>
      </div>
      <button
        @click="handleSubmit"
        :disabled="!url || loading"
        class="relative overflow-hidden bg-accent hover:bg-accent-dim disabled:bg-muted/20 disabled:cursor-not-allowed text-void font-semibold py-4 px-8 rounded-xl transition-all duration-300 group"
      >
        <span class="relative z-10 flex items-center justify-center gap-2">
          <svg 
            v-if="loading"
            class="animate-spin h-5 w-5" 
            xmlns="http://www.w3.org/2000/svg" 
            fill="none" 
            viewBox="0 0 24 24"
          >
            <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
            <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
          </svg>
          <svg 
            v-else
            class="w-5 h-5 transition-transform group-hover:rotate-12" 
            fill="none" 
            stroke="currentColor" 
            viewBox="0 0 24 24"
          >
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.828 10.172a4 4 0 00-5.656 0l-4 4a4 4 0 105.656 5.656l1.102-1.101m-.758-4.899a4 4 0 005.656 0l4-4a4 4 0 00-5.656-5.656l-1.1 1.1" />
          </svg>
          {{ loading ? '处理中...' : '生成短链接' }}
        </span>
        <div class="absolute inset-0 bg-gradient-to-r from-transparent via-white/10 to-transparent -translate-x-full group-hover:translate-x-full transition-transform duration-700"></div>
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  loading: Boolean
})

const emit = defineEmits(['shorten'])

const url = ref('')

const handleSubmit = () => {
  if (url.value && !props.loading) {
    emit('shorten', url.value)
    url.value = ''
  }
}
</script>
