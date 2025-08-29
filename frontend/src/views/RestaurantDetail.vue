<template>
  <div class="container-responsive py-8">
    <!-- Loading State -->
    <div v-if="isLoading" class="text-center py-12">
      <div class="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-primary-500"></div>
      <p class="mt-4 text-gray-600">載入餐廳資訊中...</p>
    </div>

    <!-- Restaurant Not Found -->
    <div v-else-if="!restaurant" class="text-center py-12">
      <div class="text-6xl mb-4">😕</div>
      <h2 class="text-2xl font-bold text-gray-900 mb-4">找不到這間餐廳</h2>
      <p class="text-gray-600 mb-8">可能是餐廳不存在或已經關閉</p>
      <router-link to="/restaurants" class="btn-primary">
        返回餐廳列表
      </router-link>
    </div>

    <!-- Restaurant Details -->
    <div v-else>
      <!-- Restaurant Header -->
      <div class="card mb-8">
        <div class="lg:flex">
          <!-- Image -->
          <div class="lg:w-1/2">
            <img 
              :src="restaurant.imageUrl || '/placeholder-restaurant.jpg'" 
              :alt="restaurant.name"
              class="w-full h-64 lg:h-80 object-cover"
            />
          </div>
          
          <!-- Info -->
          <div class="p-6 lg:w-1/2">
            <div class="flex items-start justify-between mb-4">
              <div>
                <h1 class="text-3xl font-bold text-gray-900 mb-2">
                  {{ restaurant.name }}
                </h1>
                <p class="text-gray-600 mb-2">{{ restaurant.category }}</p>
              </div>
              
              <!-- Rating -->
              <div class="flex items-center bg-yellow-50 px-3 py-1 rounded-full">
                <span class="text-yellow-500 mr-1">⭐</span>
                <span class="font-semibold">{{ restaurant.rating }}</span>
              </div>
            </div>

            <!-- Address -->
            <div class="flex items-start mb-4">
              <span class="text-gray-500 mr-2">📍</span>
              <p class="text-gray-700">{{ restaurant.address }}</p>
            </div>

            <!-- Distance -->
            <div class="flex items-center mb-4">
              <span class="text-gray-500 mr-2">🚶</span>
              <p class="text-gray-700">距離 {{ restaurant.distance }} 公尺</p>
            </div>

            <!-- Phone -->
            <div v-if="restaurant.phone" class="flex items-center mb-4">
              <span class="text-gray-500 mr-2">📞</span>
              <a 
                :href="`tel:${restaurant.phone}`"
                class="text-primary-600 hover:text-primary-700"
              >
                {{ restaurant.phone }}
              </a>
            </div>

            <!-- Opening Hours -->
            <div v-if="restaurant.openingHours" class="flex items-start mb-6">
              <span class="text-gray-500 mr-2">🕒</span>
              <p class="text-gray-700">{{ restaurant.openingHours }}</p>
            </div>

            <!-- Price Level -->
            <div v-if="restaurant.priceLevel" class="flex items-center mb-6">
              <span class="text-gray-500 mr-2">💰</span>
              <p class="text-gray-700">
                {{ '$'.repeat(restaurant.priceLevel) }} ({{ restaurant.priceLevel }}/4)
              </p>
            </div>

            <!-- Navigation Button -->
            <MapNavigatorButton 
              :restaurant="restaurant"
              class="w-full"
            />
          </div>
        </div>
      </div>

      <!-- Action Buttons -->
      <div class="flex flex-col sm:flex-row gap-4 justify-center">
        <router-link 
          to="/restaurants" 
          class="btn-secondary text-center"
        >
          ← 返回餐廳列表
        </router-link>
        
        <router-link 
          to="/" 
          class="btn-secondary text-center"
        >
          🔍 重新搜尋
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useRestaurantStore } from '@/stores/restaurant'
import MapNavigatorButton from '@/components/MapNavigatorButton.vue'

interface Props {
  id: string
}

const props = defineProps<Props>()
const route = useRoute()
const router = useRouter()
const restaurantStore = useRestaurantStore()

const isLoading = ref(false)

const restaurant = computed(() => 
  restaurantStore.getRestaurantById(props.id)
)

const loadRestaurant = async () => {
  isLoading.value = true
  try {
    // 獲取使用者位置
    const userLocation = await getCurrentLocation()
    await restaurantStore.fetchRestaurantDetail(props.id, userLocation)
  } catch (error) {
    console.error('Failed to load restaurant:', error)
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
  loadRestaurant()
})
</script>