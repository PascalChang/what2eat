<template>
  <div>
    <!-- Loading state -->
    <div v-if="loading" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
      <div 
        v-for="n in 6" 
        :key="n"
        class="card animate-pulse"
      >
        <div class="bg-gray-300 h-48"></div>
        <div class="p-6 space-y-3">
          <div class="h-4 bg-gray-300 rounded w-3/4"></div>
          <div class="h-3 bg-gray-300 rounded w-1/2"></div>
          <div class="h-3 bg-gray-300 rounded w-2/3"></div>
        </div>
      </div>
    </div>

    <!-- Empty state -->
    <div v-else-if="restaurants.length === 0" class="text-center py-12">
      <div class="text-6xl mb-4">🍽️</div>
      <h3 class="text-xl font-semibold text-gray-900 mb-2">找不到符合條件的餐廳</h3>
      <p class="text-gray-600 mb-6">
        試試調整搜尋條件，或擴大搜尋範圍看看
      </p>
      <router-link to="/" class="btn-primary">
        調整搜尋條件
      </router-link>
    </div>

    <!-- Restaurant grid -->
    <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
      <RestaurantCard
        v-for="restaurant in restaurants"
        :key="restaurant.id"
        :restaurant="restaurant"
      />
    </div>

    <!-- Load more button (for future pagination) -->
    <div v-if="restaurants.length > 0 && showLoadMore" class="text-center mt-8">
      <button 
        @click="$emit('load-more')"
        :disabled="loadingMore"
        class="btn-secondary px-8 py-3"
      >
        <span v-if="loadingMore" class="inline-block animate-spin rounded-full h-4 w-4 border-b-2 border-gray-600 mr-2"></span>
        {{ loadingMore ? '載入中...' : '載入更多餐廳' }}
      </button>
    </div>
  </div>
</template>

<script setup lang="ts">
import RestaurantCard from './RestaurantCard.vue'
import type { Restaurant } from '@/types'

interface Props {
  restaurants: Restaurant[]
  loading?: boolean
  showLoadMore?: boolean
  loadingMore?: boolean
}

interface Emits {
  (e: 'load-more'): void
}

defineProps<Props>()
defineEmits<Emits>()
</script>