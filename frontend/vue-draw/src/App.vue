<template>
  <div class="container">
    <!-- 头部 -->
    <header class="header">
      <h1>🎨 Draw 调试面板</h1>
      <p>AI 对话 & 图片生成 | Spring AI + DeepSeek + SiliconFlow</p>
    </header>

    <!-- Tab 切换 -->
    <nav class="tabs">
      <button
        v-for="tab in tabs"
        :key="tab.id"
        :class="['tab', { active: activeTab === tab.id }]"
        @click="activeTab = tab.id"
      >
        {{ tab.icon }} {{ tab.label }}
      </button>
    </nav>

    <!-- Tab 内容 -->
    <main class="tab-content">
      <ChatPanel v-if="activeTab === 'chat'" />
      <ImagePanel v-if="activeTab === 'image'" />
      <ModelsPanel v-if="activeTab === 'models'" />
    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import ChatPanel from './components/ChatPanel.vue'
import ImagePanel from './components/ImagePanel.vue'
import ModelsPanel from './components/ModelsPanel.vue'

const activeTab = ref('chat')

const tabs = [
  { id: 'chat', label: 'AI 对话', icon: '💬' },
  { id: 'image', label: 'AI 绘画', icon: '🖼️' },
  { id: 'models', label: '模型列表', icon: '📋' },
]
</script>

<style>
/* ========================================
   CSS 变量 & 全局样式
   ======================================== */
:root {
  --bg: #0f172a;
  --bg-card: #1e293b;
  --bg-input: #334155;
  --border: #475569;
  --text: #e2e8f0;
  --text-muted: #94a3b8;
  --accent: #38bdf8;
  --accent-hover: #7dd3fc;
  --success: #34d399;
  --error: #f87171;
  --tab-active: #38bdf8;
  --tab-inactive: #64748b;
  --radius: 12px;
  --shadow: 0 4px 24px rgba(0,0,0,0.3);
}

* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background: var(--bg);
  color: var(--text);
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
}

.container {
  width: 100%;
  max-width: 900px;
  background: var(--bg-card);
  border-radius: 16px;
  box-shadow: var(--shadow);
  overflow: hidden;
}

/* 头部 */
.header {
  background: linear-gradient(135deg, #1e3a5f 0%, #0ea5e9 100%);
  padding: 24px 32px;
  text-align: center;
}
.header h1 {
  font-size: 28px;
  font-weight: 700;
  letter-spacing: 1px;
}
.header p {
  font-size: 14px;
  color: #bae6fd;
  margin-top: 6px;
}

/* Tab 切换栏 */
.tabs {
  display: flex;
  border-bottom: 2px solid var(--border);
}
.tab {
  flex: 1;
  padding: 16px;
  text-align: center;
  cursor: pointer;
  font-size: 16px;
  font-weight: 600;
  color: var(--tab-inactive);
  background: none;
  border: none;
  border-bottom: 3px solid transparent;
  transition: all 0.2s;
  user-select: none;
}
.tab:hover {
  color: var(--text);
  background: rgba(255,255,255,0.03);
}
.tab.active {
  color: var(--tab-active);
  border-bottom-color: var(--tab-active);
}

/* Tab 内容区 */
.tab-content {
  padding: 24px 32px;
}

/* 通用表单 */
.form-group {
  margin-bottom: 20px;
}
.form-group label {
  display: block;
  font-size: 14px;
  font-weight: 600;
  color: var(--text-muted);
  margin-bottom: 8px;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}
.form-group input,
.form-group textarea,
.form-group select {
  width: 100%;
  padding: 12px 16px;
  border: 1px solid var(--border);
  border-radius: var(--radius);
  background: var(--bg-input);
  color: var(--text);
  font-size: 15px;
  transition: border-color 0.2s, box-shadow 0.2s;
  resize: vertical;
  font-family: inherit;
}
.form-group input:focus,
.form-group textarea:focus,
.form-group select:focus {
  outline: none;
  border-color: var(--accent);
  box-shadow: 0 0 0 3px rgba(56, 189, 248, 0.15);
}
.form-group textarea {
  min-height: 100px;
}
.form-row {
  display: flex;
  gap: 16px;
}
.form-row .form-group {
  flex: 1;
}

/* 按钮 */
.btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px 28px;
  border: none;
  border-radius: var(--radius);
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s;
  color: #fff;
}
.btn-primary {
  background: linear-gradient(135deg, #0ea5e9, #38bdf8);
}
.btn-primary:hover {
  background: linear-gradient(135deg, #0284c7, #0ea5e9);
  transform: translateY(-1px);
}
.btn-primary:disabled {
  opacity: 0.5;
  cursor: not-allowed;
  transform: none;
}
.btn-secondary {
  background: var(--bg-input);
  border: 1px solid var(--border);
}
.btn-secondary:hover {
  background: var(--border);
}
.btn-group {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
}

/* 结果展示区 */
.result-area {
  margin-top: 24px;
  padding: 20px;
  background: var(--bg);
  border-radius: var(--radius);
  border: 1px solid var(--border);
  min-height: 60px;
}
.result-area h3 {
  font-size: 13px;
  color: var(--text-muted);
  text-transform: uppercase;
  letter-spacing: 1px;
  margin-bottom: 16px;
}

/* 聊天消息 */
.chat-message {
  padding: 14px 18px;
  border-radius: var(--radius);
  margin-bottom: 12px;
  font-size: 15px;
  line-height: 1.7;
  white-space: pre-wrap;
  word-break: break-word;
}
.chat-message.user {
  background: rgba(56, 189, 248, 0.1);
  border-left: 3px solid var(--accent);
}
.chat-message.assistant {
  background: rgba(52, 211, 153, 0.08);
  border-left: 3px solid var(--success);
}
.chat-message .role {
  font-size: 11px;
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 1px;
  margin-bottom: 6px;
  color: var(--text-muted);
}

/* 图片结果 */
.image-result img {
  max-width: 100%;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.4);
}
.image-result .image-info {
  margin-top: 12px;
  font-size: 13px;
  color: var(--text-muted);
}
.image-result .image-info a {
  color: var(--accent);
  word-break: break-all;
}

/* Loading */
.spinner {
  display: inline-block;
  width: 18px;
  height: 18px;
  border: 2px solid rgba(255,255,255,0.3);
  border-top-color: #fff;
  border-radius: 50%;
  animation: spin 0.6s linear infinite;
}
@keyframes spin {
  to { transform: rotate(360deg); }
}
.loading-text {
  text-align: center;
  color: var(--text-muted);
  padding: 20px;
}

/* 错误消息 */
.error-msg {
  padding: 14px 18px;
  background: rgba(248, 113, 113, 0.1);
  border-left: 3px solid var(--error);
  border-radius: var(--radius);
  color: var(--error);
  font-size: 14px;
}

/* 提示词快捷按钮 */
.prompt-chips {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
}
.prompt-chip {
  padding: 6px 14px;
  border: 1px solid var(--border);
  border-radius: 20px;
  background: var(--bg-input);
  color: var(--text-muted);
  font-size: 13px;
  cursor: pointer;
  transition: all 0.2s;
  user-select: none;
}
.prompt-chip:hover {
  border-color: var(--accent);
  color: var(--accent);
}

/* 模型卡片 */
.model-card {
  padding: 14px 18px;
  background: var(--bg-input);
  border-radius: var(--radius);
  border: 1px solid var(--border);
  display: flex;
  flex-direction: column;
  gap: 4px;
}

/* 响应式 */
@media (max-width: 768px) {
  .container {
    margin: 0;
    border-radius: 0;
  }
  .tab-content {
    padding: 20px 16px;
  }
  .form-row {
    flex-direction: column;
    gap: 0;
  }
  .header {
    padding: 18px 16px;
  }
  .header h1 {
    font-size: 22px;
  }
}
</style>
