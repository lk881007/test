<template>
  <main class="container">
    <section class="card">
      <h1>问卷填写</h1>
      <form @submit.prevent="submitQuestionnaire" class="form">
        <label>
          姓名
          <input v-model.trim="form.respondentName" placeholder="请输入姓名" />
        </label>

        <label>
          公司
          <select v-model="form.companyId">
            <option disabled value="">请选择公司</option>
            <option v-for="company in companies" :key="company.id" :value="company.id">
              {{ company.name }}
            </option>
          </select>
        </label>

        <button :disabled="submitting" type="submit">
          {{ submitting ? '提交中...' : '提交问卷' }}
        </button>
      </form>

      <p v-if="message" :class="['message', success ? 'success' : 'error']">{{ message }}</p>
    </section>
  </main>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api'
})

const companies = ref([])
const submitting = ref(false)
const message = ref('')
const success = ref(false)

const form = reactive({
  respondentName: '',
  companyId: ''
})

const loadCompanies = async () => {
  const { data } = await api.get('/companies')
  companies.value = data
}

const submitQuestionnaire = async () => {
  message.value = ''

  if (!form.respondentName || !form.companyId) {
    success.value = false
    message.value = '请先填写姓名并选择公司'
    return
  }

  submitting.value = true
  try {
    const { data } = await api.post('/questionnaires/submit', {
      respondentName: form.respondentName,
      companyId: Number(form.companyId)
    })
    success.value = true
    message.value = `${data.message}，编号：${data.submissionId}`
    form.respondentName = ''
    form.companyId = ''
  } catch (error) {
    success.value = false
    message.value = error?.response?.data?.message ?? '提交失败，请稍后重试'
  } finally {
    submitting.value = false
  }
}

onMounted(async () => {
  try {
    await loadCompanies()
  } catch (error) {
    success.value = false
    message.value = '公司列表加载失败，请确认后端服务已启动'
  }
})
</script>

<style scoped>
.container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
}

.card {
  width: 100%;
  max-width: 460px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.08);
  padding: 24px;
}

h1 {
  margin-top: 0;
  margin-bottom: 16px;
}

.form {
  display: grid;
  gap: 14px;
}

label {
  display: grid;
  gap: 8px;
  font-size: 14px;
}

input,
select,
button {
  border: 1px solid #d1d5db;
  border-radius: 8px;
  font-size: 14px;
  padding: 10px 12px;
}

button {
  cursor: pointer;
  background: #2563eb;
  color: #fff;
  border: none;
  font-weight: 600;
}

button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.message {
  margin-top: 16px;
}

.success {
  color: #15803d;
}

.error {
  color: #b91c1c;
}
</style>
