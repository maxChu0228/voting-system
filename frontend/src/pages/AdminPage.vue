<template>
  <div class="max-w-2xl mx-auto mt-10 p-6 bg-white shadow-md rounded-xl">
    <h2 class="text-2xl font-bold mb-4 text-center">投票項目管理</h2>

    <div class="flex gap-2 mb-4">
      <input v-model="newItem" placeholder="輸入新項目名稱"
            class="flex-1 border rounded px-3 py-2" />
      <button @click="addItem"
              class="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700">
        新增
      </button>
    </div>

    <div v-if="voteItems.length === 0" class="text-center text-gray-500">
      尚無投票項目
    </div>

    <ul class="space-y-2">
      <li v-for="item in voteItems" :key="item.itemId"
          class="flex justify-between items-center border p-3 rounded gap-2">

        <div class="flex-1">
          <input v-if="editingId === item.itemId"
                v-model="editName"
                class="w-full border rounded px-2 py-1" />
          <span v-else>{{ item.itemName }}</span>
        </div>

        <button
          @click="toggleStatus(item)"
          class="text-sm px-2 py-1 rounded"
          :class="item.available ? 'bg-green-100 text-green-800' : 'bg-gray-200 text-gray-700'"
        >
          {{ item.available ? '按下停用' : '按下啟用' }}
        </button>

        <div class="flex gap-2">
          <template v-if="editingId === item.itemId">
            <button @click="updateItem(item.itemId)"
                    class="text-blue-600 hover:underline">儲存</button>
            <button @click="cancelEdit"
                    class="text-gray-600 hover:underline">取消</button>
          </template>
          <template v-else>
            <button @click="startEdit(item)"
                    class="text-blue-600 hover:underline">編輯</button>
            <button @click="deleteItem(item.itemId)"
                    class="text-red-600 hover:underline">刪除</button>
          </template>
        </div>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const voteItems = ref([])
const newItem = ref("")
const editingId = ref(null)
const editName = ref("")

const fetchItems = async () => {
  const res = await axios.get('/api/vote-items')
  voteItems.value = res.data
}

const addItem = async () => {
  if (!newItem.value.trim()) return alert("請輸入項目名稱")
  try {
    await axios.post('/api/vote-items', { itemName: newItem.value })
    newItem.value = ""
    await fetchItems()
  } catch (err) {
    alert(err.response?.data?.message || "新增失敗")
  }
}
const toggleStatus = async (item) => {
  const newStatus = item.available === 1 ? 0 : 1
  try {
    await axios.put(`/api/vote-items/${item.itemId}/status`, {
      available: newStatus
    })
    await fetchItems()
  } catch (err) {
    alert(err.response?.data?.message || "狀態更新失敗")
  }
}

const deleteItem = async (id) => {
  if (!confirm("確定要刪除此項目？")) return
  try {
    await axios.delete(`/api/vote-items/${id}`)
    await fetchItems()
  } catch (err) {
    alert(err.response?.data?.message || "刪除失敗")
  }
}

const startEdit = (item) => {
  editingId.value = item.itemId
  editName.value = item.itemName
}

const cancelEdit = () => {
  editingId.value = null
  editName.value = ""
}

const updateItem = async (id) => {
  if (!editName.value.trim()) return alert("請輸入有效名稱")
  try {
    await axios.put(`/api/vote-items/${id}`, { itemName: editName.value })
    cancelEdit()
    await fetchItems()
  } catch (err) {
    alert(err.response?.data?.message || "更新失敗")
  }
}

onMounted(fetchItems)
</script>
