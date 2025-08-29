<template>
  <div class="container-responsive py-8">
    <!-- Hero Section -->
    <div class="text-center mb-12">
      <div class="mb-6">
        <div class="w-24 h-24 bg-primary-500 rounded-full flex items-center justify-center mx-auto mb-4">
          <span class="text-4xl text-white">🐰</span>
        </div>
      </div>
      <h1 class="text-4xl font-bold text-gray-900 mb-4">你要吃什麼？</h1>
      <p class="text-xl text-gray-600 max-w-2xl mx-auto">
        告訴我們你的交通方式、時間和喜好，讓我們幫你找到完美的餐廳！
      </p>
    </div>

    <!-- Search Form -->
    <div class="max-w-4xl mx-auto">
      <div class="card p-8">
        <form @submit.prevent="handleSearch" class="space-y-8">
          <!-- Transport Selector -->
          <div>
            <label class="block text-lg font-medium text-gray-900 mb-4">
              選擇交通方式
            </label>
            <TransportSelector 
              v-model="searchFilters.transportType"
              class="mb-6"
            />
          </div>

          <!-- Time Selector -->
          <div>
            <label class="block text-lg font-medium text-gray-900 mb-4">
              可接受的時間範圍
            </label>
            <TimeSelector 
              v-model="searchFilters.timeLimit"
              :transport-type="searchFilters.transportType"
              class="mb-6"
            />
          </div>

          <!-- Food Type Selector -->
          <div>
            <label class="block text-lg font-medium text-gray-900 mb-4">
              想吃什麼類型的食物？
            </label>
            <FoodTypeSelector 
              v-model="searchFilters.foodTypes"
              class="mb-8"
            />
          </div>

          <!-- Search Button -->
          <div class="text-center space-y-4">
            <button 
              type="submit" 
              class="btn-primary px-12 py-4 text-lg font-semibold"
              :disabled="!canSearch"
            >
              {{ searchButtonText }}
            </button>
            
            <!-- Clear filters button (only show if there are saved filters) -->
            <div v-if="searchStore.hasFilters">
              <button
                type="button"
                @click="clearFilters"
                class="text-sm text-gray-500 hover:text-gray-700 underline"
              >
                清除搜尋條件
              </button>
            </div>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useSearchStore } from '@/stores/search'
import TransportSelector from '@/components/TransportSelector.vue'
import TimeSelector from '@/components/TimeSelector.vue'
import FoodTypeSelector from '@/components/FoodTypeSelector.vue'
import type { SearchFilters } from '@/types'

const router = useRouter()
const searchStore = useSearchStore()

const searchFilters = ref<SearchFilters>({
  transportType: 'walking',
  timeLimit: 15,
  foodTypes: [],
  sortBy: 'distance'
})

const canSearch = computed(() => {
  return searchFilters.value.foodTypes.length > 0
})

const searchButtonText = computed(() => {
  return searchStore.hasFilters ? '🔄 重新搜尋美食！' : '🔍 開始尋找美食！'
})

const handleSearch = () => {
  if (!canSearch.value) return
  
  searchStore.setFilters(searchFilters.value)
  router.push('/restaurants')
}

const clearFilters = () => {
  searchStore.resetFilters()
  searchFilters.value = {
    transportType: 'walking',
    timeLimit: 15,
    foodTypes: [],
    sortBy: 'distance'
  }
}

// 組件掛載時載入上次的搜尋條件
onMounted(() => {
  if (searchStore.hasFilters) {
    searchFilters.value = { ...searchStore.filters }
  }
})
</script>