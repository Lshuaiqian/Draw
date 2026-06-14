<template>
  <div>
    <div class="form-group">
      <label>图片描述（Prompt）</label>
      <div class="prompt-chips">
        <span
          v-for="(chip, idx) in promptChips"
          :key="idx"
          class="prompt-chip"
          @click="prompt = chip"
        >{{ chip }}</span>
      </div>
      <textarea
        v-model="prompt"
        placeholder="描述你想要生成的图片，支持中文。例如：一只可爱的柴犬穿着和服在樱花树下"
      ></textarea>
    </div>

    <div class="form-row">
      <div class="form-group">
        <label>模型选择</label>
        <select v-model="model">
          <option value="">默认模型（application.yaml 配置）</option>
          <option value="black-forest-labs/FLUX.1-schnell">FLUX.1 schnell - 快速版</option>
          <option value="black-forest-labs/FLUX.1-pro">FLUX.1 pro - 旗舰版</option>
          <option value="black-forest-labs/FLUX.1-dev">FLUX.1 dev - 开发版（最便宜）</option>
          <option value="Tongyi-MAI/Z-Image-Turbo">Z-Image-Turbo - 中文文字渲染强</option>
          <option value="Qwen/Qwen-Image">Qwen-Image - 千问图像</option>
        </select>
      </div>
      <div class="form-group">
        <label>图片尺寸</label>
        <select v-model="size">
          <option value="1024x1024">1024 × 1024（正方形）</option>
          <option value="1024x768">1024 × 768（横版）</option>
          <option value="768x1024">768 × 1024（竖版）</option>
          <option value="512x512">512 × 512（小图）</option>
        </select>
      </div>
    </div>

    <div class="btn-group">
      <button class="btn btn-primary" :disabled="loading" @click="generate">
        <span v-if="loading" class="spinner"></span>
        {{ loading ? '生成中（约 3-10 秒）...' : '🎨 生成图片' }}
      </button>
      <button class="btn btn-secondary" @click="clearResult">
        🗑️ 清空结果
      </button>
    </div>

    <div class="result-area">
      <h3>🖼️ 生成结果</h3>
      <div v-if="!result && !loading && !error" class="loading-text">
        🎨 输入描述，点击"生成图片"开始创作！
      </div>
      <div v-if="loading" class="loading-text">
        <span class="spinner"></span> AI 正在绘制中，请稍候...
      </div>
      <div v-if="error" class="error-msg">❌ 生成失败：{{ error }}</div>
      <div v-if="result" class="image-result">
        <img
          v-if="result.url"
          :src="result.url"
          :alt="result.prompt"
          @error="onImageError"
        />
        <div class="image-info">
          <div v-if="result.url">
            📎 <a :href="result.url" target="_blank">{{ result.url }}</a>
          </div>
          <div>📝 Prompt: {{ result.prompt }}</div>
          <div>🧠 模型: {{ result.model }}</div>
          <div v-if="result.size">📐 尺寸: {{ result.size }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { generateImage } from '../services/api.js'

const prompt = ref('')
const model = ref('')
const size = ref('1024x1024')
const result = ref(null)
const loading = ref(false)
const error = ref('')

const promptChips = [
  '一只戴墨镜的橘猫在冲浪，日落海滩，写实风格',
  '赛博朋克风格的未来城市，霓虹灯，雨天夜晚',
  '一个卡通宇航员在月球上种花，可爱风格',
  '中国水墨画风格，竹林中两只熊猫',
]

async function generate() {
  const p = prompt.value.trim()
  if (!p) {
    alert('请输入图片描述')
    return
  }

  loading.value = true
  error.value = ''
  result.value = null

  try {
    result.value = await generateImage(p, model.value, size.value)
  } catch (e) {
    error.value = e.message
  } finally {
    loading.value = false
  }
}

function clearResult() {
  result.value = null
  error.value = ''
}

function onImageError(e) {
  e.target.src =
    'data:image/svg+xml,' +
    encodeURIComponent(
      '<svg xmlns="http://www.w3.org/2000/svg" width="400" height="400"><rect fill="#334155" width="400" height="400"/><text fill="#94a3b8" x="200" y="200" text-anchor="middle" dy=".3em" font-size="16">图片加载失败</text></svg>'
    )
}
</script>
