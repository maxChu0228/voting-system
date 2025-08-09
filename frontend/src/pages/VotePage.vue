<template>
  <div class="max-w-xl mx-auto mt-10 p-6 bg-white shadow-md rounded-xl">
    <h2 class="text-2xl font-bold mb-4 text-center">線上投票系統</h2>

    <div v-if="voteItems.length === 0" class="text-center text-gray-500">
      載入中...
    </div>

    <form @submit.prevent="openModal" v-else class="space-y-3">
      <div
        v-for="item in voteItems"
        :key="item.itemId"
        @click="toggleItem(item.itemId)"
        class="flex items-center justify-between border p-3 rounded cursor-pointer transition
              hover:bg-blue-50"
        :class="{ 'bg-blue-100/60': selected.includes(item.itemId) }"
      >
        <div class="flex items-center gap-2">
          <input
            type="checkbox"
            class="accent-blue-500 pointer-events-none"
            :checked="selected.includes(item.itemId)"
            readonly
          />
          <span class="text-lg">{{ item.itemName }}</span>
        </div>
        <span class="text-sm text-gray-600">票數：{{ item.voteCount }}</span>
      </div>

      <button
        type="submit"
        class="w-full bg-blue-600 text-white py-2 rounded hover:bg-blue-700 transition"
      >
        提交投票
      </button>
    </form>

    <div
      v-if="showModal"
      class="fixed inset-0 bg-black bg-opacity-40 flex items-center justify-center z-50"
    >
      <div class="bg-white rounded-lg p-6 w-[90%] max-w-md shadow-xl">
        <h3 class="text-xl font-semibold mb-4">請輸入您的名字</h3>
        <input
          v-model="voterName"
          type="text"
          placeholder="輸入 voter name"
          class="w-full border border-gray-300 rounded px-3 py-2 mb-4"
        />
        <div class="flex justify-end gap-2">
          <button
            @click="cancelVote"
            class="px-4 py-2 bg-gray-300 rounded hover:bg-gray-400"
          >
            取消
          </button>
          <button
            @click="submitVote"
            class="px-4 py-2 bg-blue-600 text-white rounded hover:bg-blue-700"
          >
            確認送出
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const voteItems = ref([])
const selected = ref([])
const showModal = ref(false)
const voterName = ref("")

const fetchVotes = async () => {
  const res = await axios.get('/api/vote-results')
  voteItems.value = res.data
}

const openModal = () => {
  if (selected.value.length === 0) {
    alert("請至少選擇一個投票項目")
    return
  }
  voterName.value = ""
  showModal.value = true
}

const cancelVote = () => {
  showModal.value = false
}

const toggleItem = (itemId) => {
  const index = selected.value.indexOf(itemId)
  if (index === -1) {
    selected.value.push(itemId)
  } else {
    selected.value.splice(index, 1)
  }
}

const NAME_RE = /^[\p{L}\p{N}\s-]{1,50}$/u;

const submitVote = async () => {
  const name = voterName.value.trim();

  if (!name) {
    alert("請輸入名字");
    return;
  }
  if (!NAME_RE.test(name)) {
    alert("投票人名稱不合法");
    return;
  }

  try {
    await axios.post('/api/vote-records/batch', {
      voterName: name,
      itemIds: selected.value,
    });

    alert("投票成功！");
    selected.value = [];
    showModal.value = false;
    await fetchVotes();
  } catch (err) {
    alert(err.response?.data?.message || "投票失敗");
  }
};


onMounted(fetchVotes)
</script>
