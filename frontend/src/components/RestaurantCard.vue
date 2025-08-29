<template>
  <div class="card hover:shadow-lg transition-shadow duration-300 cursor-pointer">
    <router-link :to="`/restaurant/${restaurant.id}`" class="block">
      <!-- Image -->
      <div class="relative">
        <img 
          :src="restaurant.photoUrl || '/placeholder-restaurant.jpg'" 
          :alt="restaurant.name"
          class="w-full h-48 object-cover"
        />
        
        <!-- Distance badge -->
        <div class="absolute top-3 right-3">
          <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-white bg-opacity-90 text-gray-800">
            <span class="mr-1">📍</span>
            {{ formatDistance(restaurant.distance) }}
          </span>
        </div>

        <!-- Category badge -->
        <div class="absolute top-3 left-3">
          <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-primary-500 text-white">
            {{ getCategoryLabel(restaurant.type) }}
          </span>
        </div>
      </div>

      <!-- Content -->
      <div class="p-6">
        <!-- Header -->
        <div class="flex items-start justify-between mb-3">
          <div class="flex-1 min-w-0">
            <h3 class="text-lg font-semibold text-gray-900 truncate">
              {{ restaurant.name }}
            </h3>
            <p class="text-sm text-gray-600 mt-1 line-clamp-2">
              {{ restaurant.address }}
            </p>
          </div>
          
          <!-- Rating -->
          <div class="flex items-center ml-3">
            <span class="text-yellow-400 text-sm mr-1">⭐</span>
            <span class="text-sm font-medium text-gray-900">
              {{ restaurant.rating }}
            </span>
          </div>
        </div>

        <!-- Additional info -->
        <div class="flex items-center justify-between">
          <div class="flex items-center space-x-4 text-sm text-gray-500">
            <!-- Price level -->
            <span v-if="restaurant.priceLevel" class="flex items-center">
              <span class="mr-1">💰</span>
              {{ '$'.repeat(restaurant.priceLevel) }}
            </span>
            
            <!-- Opening status -->
            <span v-if="restaurant.isOpen !== undefined" class="flex items-center">
              <span class="mr-1">🕒</span>
              <span :class="restaurant.isOpen ? 'text-green-600' : 'text-red-600'" class="font-medium">
                {{ restaurant.isOpen ? '營業中' : '休息中' }}
              </span>
            </span>
          </div>
        </div>

        <!-- Quick actions -->
        <div class="flex items-center space-x-2 mt-4">
          <button
            @click.prevent="callRestaurant"
            v-if="restaurant.phone"
            class="flex-1 bg-gray-100 hover:bg-gray-200 text-gray-700 text-sm font-medium py-2 px-3 rounded-md transition-colors duration-200 flex items-center justify-center"
          >
            <span class="mr-1">📞</span>
            電話
          </button>
          
          <button
            @click.prevent="openMap"
            class="flex-1 bg-primary-500 hover:bg-primary-600 text-white text-sm font-medium py-2 px-3 rounded-md transition-colors duration-200 flex items-center justify-center"
          >
            <span class="mr-1">🗺️</span>
            導航
          </button>
        </div>
      </div>
    </router-link>
  </div>
</template>

<script setup lang="ts">
import type { Restaurant } from '@/types'

interface Props {
  restaurant: Restaurant
}

const props = defineProps<Props>()

const formatDistance = (distance: number): string => {
  if (distance >= 1000) {
    return `${(distance / 1000).toFixed(1)}km`
  }
  return `${distance}m`
}

const getCategoryLabel = (type: string): string => {
  const labels: { [key: string]: string } = {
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
  return labels[type] || type
}

const callRestaurant = () => {
  if (props.restaurant.phone) {
    window.open(`tel:${props.restaurant.phone}`)
  }
}

const openMap = () => {
  const lat = props.restaurant.latitude
  const lng = props.restaurant.longitude
  const name = encodeURIComponent(props.restaurant.name)
  
  // 獲取使用者當前位置進行路線導航
  if (navigator.geolocation) {
    navigator.geolocation.getCurrentPosition(
      (position) => {
        const userLat = position.coords.latitude
        const userLng = position.coords.longitude
        
        if (navigator.userAgent.match(/iPhone|iPad|iPod/)) {
          // Apple Maps 路線導航
          window.open(`http://maps.apple.com/?saddr=${userLat},${userLng}&daddr=${lat},${lng}&dirflg=w`)
        } else if (navigator.userAgent.match(/Android/)) {
          // Google Maps Android 路線導航
          window.open(`https://www.google.com/maps/dir/${userLat},${userLng}/${lat},${lng}`)
        } else {
          // 桌面版 Google Maps 路線導航
          window.open(`https://www.google.com/maps/dir/${userLat},${userLng}/${lat},${lng}`)
        }
      },
      () => {
        // 無法取得位置時，直接開啟目標位置
        if (navigator.userAgent.match(/iPhone|iPad|iPod/)) {
          window.open(`http://maps.apple.com/?q=${lat},${lng}`)
        } else {
          window.open(`https://www.google.com/maps/place/${name}/@${lat},${lng},17z`)
        }
      },
      {
        enableHighAccuracy: true,
        timeout: 5000,
        maximumAge: 300000
      }
    )
  } else {
    // 不支援定位時，直接開啟目標位置
    if (navigator.userAgent.match(/iPhone|iPad|iPod/)) {
      window.open(`http://maps.apple.com/?q=${lat},${lng}`)
    } else {
      window.open(`https://www.google.com/maps/place/${name}/@${lat},${lng},17z`)
    }
  }
}
</script>

<style scoped>
.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>