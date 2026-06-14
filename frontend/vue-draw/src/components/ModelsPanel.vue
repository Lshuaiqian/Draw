<template>
  <div>
    <div class="btn-group" style="margin-bottom: 20px;">
      <button class="btn btn-primary" :disabled="loading" @click="load">
        <span v-if="loading" class="spinner"></span>
        {{ loading ? '加载中...' : '🔄 加载可用模型' }}
      </button>
    </div>

    <div class="result-area">
      <h3>📋 可用模型</h3>
      <div v-if="!models.length && !loading && !error" class="loading-text">
        点击"加载可用模型"查看硅基流动支持的图片生成模型
      </div>
      <div v-if="loading" class="loading-text">
        <span class="spinner"></span> 加载中...
      </div>
      <div v-if="error" class="error-msg">❌ 加载失败：{{ error }}</div>
      <div v-if="models.length" class="models-list">
        <div v-for="(m, idx) in models" :key="m.name" class="model-card">
          <div style="font-weight:600;font-size:15px;">{{ idx + 1 }}. {{ m.name }}</div>
          <div style="font-size:13px;color:var(--text-muted);margin-top:4px;">
            💰 {{ m.price }} &nbsp;|&nbsp; 📝 {{ m.desc }}
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { fetchModels } from '../services/api.js'

const models = ref([])
const loading = ref(false)
const error = ref('')

async function load() {
  loading.value = true
  error.value = ''
  try {
    const data = await fetchModels()
    models.value = data.models || []
  } catch (e) {
    error.value = e.message
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.models-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}
</style>
