<template>
  <div class="container-responsive py-8">
    <!-- Header with filters -->
    <div class="mb-8">
      <div class="flex flex-col lg:flex-row lg:items-center lg:justify-between gap-4 mb-6">
        <div>
          <h1 class="text-3xl font-bold text-gray-900 mb-2">餐廳推薦</h1>
          <p class="text-gray-600">
            找到 {{ restaurants.length }} 間符合條件的餐廳
          </p>
        </div>
        
        <!-- Sort Options -->
        <div class="flex items-center space-x-4">
          <label class="text-sm font-medium text-gray-700">排序方式：</label>
          <select 
            v-model="currentSort" 
            @change="handleSortChange"
            class="border border-gray-300 rounded-md px-3 py-2 text-sm focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
          >
            <option value="distance">距離</option>
            <option value="rating">評分</option>
            <option value="popular">熱門程度</option>
          </select>
        </div>
      </div>

      <!-- Active Filters Display -->
      <div class="flex flex-wrap gap-2 mb-6">
        <span class="inline-flex items-center px-3 py-1 rounded-full text-xs font-medium bg-primary-100 text-primary-800">
          {{ getTransportLabel(searchStore.filters.transportType) }}
        </span>
        <span class="inline-flex items-center px-3 py-1 rounded-full text-xs font-medium bg-primary-100 text-primary-800">
          {{ searchStore.filters.timeLimit }} 分鐘內
        </span>
        <span 
          v-for="foodType in searchStore.filters.foodTypes" 
          :key="foodType"
          class="inline-flex items-center px-3 py-1 rounded-full text-xs font-medium bg-primary-100 text-primary-800"
        >
          {{ getFoodTypeLabel(foodType) }}
        </span>
      </div>
    </div>

    <!-- Loading State -->
    <div v-if="isLoading" class="text-center py-12">
      <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-primary-500"></div>
      <p class="mt-4 text-gray-600">搜尋美食中...</p>
    </div>

    <!-- Restaurant List -->
    <RestaurantList 
      v-else
      :restaurants="restaurants"
      :loading="isLoading"
      class="mb-8"
    />

    <!-- Back to Home -->
    <div class="text-center">
      <router-link 
        to="/" 
        class="btn-secondary inline-flex items-center space-x-2"
      >
        <span>←</span>
        <span>重新搜尋</span>
      </router-link>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'
import { useRouter } from 'vue-router'
import { useSearchStore } from '@/stores/search'
import { useRestaurantStore } from '@/stores/restaurant'
import RestaurantList from '@/components/RestaurantList.vue'
import type { SortOption, TransportType, FoodType } from '@/types'

const router = useRouter()
const searchStore = useSearchStore()
const restaurantStore = useRestaurantStore()

const currentSort = ref<SortOption>('distance')
const isLoading = ref(false)

const restaurants = computed(() => restaurantStore.sortedRestaurants)

const getTransportLabel = (transport: TransportType): string => {
  const labels = {
    walking: '步行',
    bike: '腳踏車', 
    scooter: '機車',
    car: '汽車',
    'public-transport': '大眾運輸'
  }
  return labels[transport]
}

const getFoodTypeLabel = (foodType: FoodType): string => {
  const labels = {
    chinese: '中式',
    japanese: '日式',
    korean: '韓式', 
    western: '西式',
    taiwanese: '台式',
    thai: '泰式',
    vietnamese: '越式',
    indian: '印度',
    breakfast: '早餐',
    dessert: '甜點',
    drink: '飲品'
  }
  return labels[foodType]
}

const handleSortChange = () => {
  restaurantStore.setSortBy(currentSort.value)
}

const loadRestaurants = async () => {
  if (!searchStore.hasFilters) {
    router.push('/')
    return
  }
  
  isLoading.value = true
  try {
    // 獲取使用者位置
    const userLocation = await getCurrentLocation()
    await restaurantStore.fetchRestaurants(searchStore.filters, userLocation)
  } catch (error) {
    console.error('Failed to load restaurants:', error)
  } finally {
    isLoading.value = false
  }
}

const getCurrentLocation = (): Promise<{ latitude: number; longitude: number }> => {
  return new Promise((resolve, reject) => {
    if (!navigator.geolocation) {
      // 預設台北101位置
      resolve({ latitude: 25.0330, longitude: 121.5654 })
      return
    }
    
    navigator.geolocation.getCurrentPosition(
      (position) => {
        resolve({
          latitude: position.coords.latitude,
          longitude: position.coords.longitude
        })
      },
      (error) => {
        console.warn('無法獲取位置:', error)
        // 預設台北101位置
        resolve({ latitude: 25.0330, longitude: 121.5654 })
      },
      {
        enableHighAccuracy: true,
        timeout: 10000,
        maximumAge: 300000
      }
    )
  })
}

onMounted(() => {
  loadRestaurants()
})

watch(() => searchStore.filters, () => {
  loadRestaurants()
}, { deep: true })
</script>