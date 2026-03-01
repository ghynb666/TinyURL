<template>
  <div class="glass rounded-2xl p-6 md:p-8">
    <div class="flex items-center justify-between mb-6">
      <h2 class="text-lg font-display font-semibold flex items-center gap-2">
        <svg class="w-5 h-5 text-accent" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
        </svg>
        历史记录
      </h2>
      <button 
        @click="$emit('refresh')"
        class="p-2 rounded-lg hover:bg-border transition-colors"
        :disabled="loading"
      >
        <svg 
          class="w-4 h-4 text-muted hover:text-white transition-colors"
          :class="{ 'animate-spin': loading }"
          fill="none" 
          stroke="currentColor" 
          viewBox="0 0 24 24"
        >
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
        </svg>
      </button>
    </div>
    
    <div v-if="loading" class="flex justify-center py-8">
      <div class="w-8 h-8 border-2 border-accent/30 border-t-accent rounded-full animate-spin"></div>
    </div>
    
    <div v-else-if="!history || history.length === 0" class="text-center py-8 text-muted">
      <svg class="w-12 h-12 mx-auto mb-3 opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4" />
      </svg>
      <p>暂无历史记录</p>
    </div>
    
    <div v-else class="overflow-x-auto">
      <table class="w-full">
        <thead>
          <tr class="text-left text-xs text-muted font-mono uppercase tracking-wider border-b border-border">
            <th class="pb-3 pr-4">短链接</th>
            <th class="pb-3 pr-4">原始链接</th>
            <th class="pb-3 pr-4 text-center">访问次数</th>
            <th class="pb-3 text-right">创建时间</th>
          </tr>
        </thead>
        <tbody class="divide-y divide-border/50">
          <tr 
            v-for="item in history" 
            :key="item.id"
            class="group hover:bg-elevated/50 transition-colors"
          >
            <td class="py-4 pr-4">
              <a 
                :href="`/${item.shortCode}`" 
                target="_blank"
                class="text-accent font-mono text-sm hover:underline"
              >
                {{ item.shortCode }}
              </a>
            </td>
            <td class="py-4 pr-4">
              <p class="text-sm text-white/70 truncate max-w-xs">
                {{ item.originalUrl }}
              </p>
            </td>
            <td class="py-4 pr-4 text-center">
              <span class="inline-flex items-center gap-1 px-2 py-1 rounded-full bg-accent/10 text-accent text-xs font-mono">
                {{ item.visitCount || 0 }}
              </span>
            </td>
            <td class="py-4 text-right text-sm text-muted font-mono">
              {{ formatDate(item.createTime) }}
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
defineProps({
  history: Array,
  loading: Boolean
})

defineEmits(['refresh'])

const formatDate = (dateStr) => {
  if (!dateStr) return '-'
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN', {
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}
</script>
