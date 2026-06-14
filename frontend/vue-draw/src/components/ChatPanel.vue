<template>
  <div>
    <div class="form-group">
      <label>会话 ID</label>
      <input
        v-model="conversationId"
        type="text"
        placeholder="用于区分不同用户/会话，保持对话记忆"
      />
    </div>

    <div class="form-group">
      <label>消息内容</label>
      <textarea
        v-model="message"
        placeholder="输入你想说的话，例如：请帮我解答一道化学题..."
        @keydown.ctrl.enter="send"
      ></textarea>
    </div>

    <div class="btn-group">
      <button class="btn btn-primary" :disabled="loading" @click="send">
        <span v-if="loading" class="spinner"></span>
        {{ loading ? '思考中...' : '📨 发送消息' }}
      </button>
      <button class="btn btn-secondary" @click="clearChat">
        🗑️ 清空对话
      </button>
    </div>

    <div class="result-area">
      <h3>💬 对话记录</h3>
      <div class="chat-scroll" ref="chatScroll">
        <p v-if="messages.length === 0" class="loading-text">
          👋 开始和章鱼哥对话吧！
        </p>
        <div
          v-for="(msg, idx) in messages"
          :key="idx"
          :class="['chat-message', msg.role]"
        >
          <div class="role">{{ msg.role === 'user' ? '🧑 你' : '🤖 章鱼哥' }}</div>
          {{ msg.content }}
        </div>
        <div v-if="error" class="error-msg">❌ {{ error }}</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick } from 'vue'
import { sendChatMessage } from '../services/api.js'

const conversationId = ref('test-user-001')
const message = ref('')
const messages = ref([])
const loading = ref(false)
const error = ref('')
const chatScroll = ref(null)

async function send() {
  const cid = conversationId.value.trim()
  const msg = message.value.trim()

  if (!cid || !msg) {
    alert('请填写会话 ID 和消息内容')
    return
  }

  messages.value.push({ role: 'user', content: msg })
  message.value = ''
  error.value = ''
  loading.value = true

  try {
    const reply = await sendChatMessage(cid, msg)
    messages.value.push({ role: 'assistant', content: reply })
  } catch (e) {
    error.value = '请求失败：' + e.message
  } finally {
    loading.value = false
    await nextTick()
    if (chatScroll.value) {
      chatScroll.value.scrollTop = chatScroll.value.scrollHeight
    }
  }
}

function clearChat() {
  messages.value = []
  error.value = ''
}
</script>

<style scoped>
.chat-scroll {
  max-height: 500px;
  overflow-y: auto;
}
</style>
