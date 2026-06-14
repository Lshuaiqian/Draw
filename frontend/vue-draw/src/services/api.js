/**
 * API 服务层
 * 使用 Vite proxy，开发环境下 /ai 开头的请求自动转发到 Spring Boot 后端
 */
const API_BASE = '/ai'

/**
 * 发送聊天消息
 */
export async function sendChatMessage(conversationId, message) {
  const url = `${API_BASE}/chat?conversationId=${encodeURIComponent(conversationId)}&message=${encodeURIComponent(message)}`
  const response = await fetch(url)
  if (!response.ok) {
    const errText = await response.text()
    throw new Error(`HTTP ${response.status}: ${errText}`)
  }
  return await response.text()
}

/**
 * 生成图片
 */
export async function generateImage(prompt, model, size) {
  let url = `${API_BASE}/image/generate?prompt=${encodeURIComponent(prompt)}&size=${encodeURIComponent(size || '1024x1024')}`
  if (model) {
    url += `&model=${encodeURIComponent(model)}`
  }
  const response = await fetch(url, { method: 'POST' })
  if (!response.ok) {
    const errText = await response.text()
    throw new Error(`HTTP ${response.status}: ${errText}`)
  }
  return await response.json()
}

/**
 * 获取可用模型列表
 */
export async function fetchModels() {
  const response = await fetch(`${API_BASE}/image/models`)
  if (!response.ok) {
    const errText = await response.text()
    throw new Error(`HTTP ${response.status}: ${errText}`)
  }
  return await response.json()
}
