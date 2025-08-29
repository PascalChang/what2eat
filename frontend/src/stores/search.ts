import { defineStore } from 'pinia'
import { ref, computed, watch } from 'vue'
import type { SearchFilters, TransportType, FoodType, SortOption } from '@/types'

const STORAGE_KEY = 'what2eat_search_filters'

// 從 localStorage 讀取搜尋條件
const loadFiltersFromStorage = (): SearchFilters => {
  try {
    const stored = localStorage.getItem(STORAGE_KEY)
    if (stored) {
      const parsed = JSON.parse(stored)
      // 確保資料結構完整
      return {
        transportType: parsed.transportType || 'walking',
        timeLimit: parsed.timeLimit || 15,
        foodTypes: Array.isArray(parsed.foodTypes) ? parsed.foodTypes : [],
        sortBy: parsed.sortBy || 'distance'
      }
    }
  } catch (error) {
    console.warn('Failed to load search filters from storage:', error)
  }
  
  return {
    transportType: 'walking',
    timeLimit: 15,
    foodTypes: [],
    sortBy: 'distance'
  }
}

// 儲存搜尋條件到 localStorage
const saveFiltersToStorage = (filters: SearchFilters) => {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(filters))
  } catch (error) {
    console.warn('Failed to save search filters to storage:', error)
  }
}

export const useSearchStore = defineStore('search', () => {
  const filters = ref<SearchFilters>(loadFiltersFromStorage())

  const hasFilters = computed(() => {
    return filters.value.foodTypes.length > 0
  })

  const setFilters = (newFilters: SearchFilters) => {
    filters.value = { ...newFilters }
  }

  const updateTransportType = (transportType: TransportType) => {
    filters.value.transportType = transportType
  }

  const updateTimeLimit = (timeLimit: number) => {
    filters.value.timeLimit = timeLimit
  }

  const updateFoodTypes = (foodTypes: FoodType[]) => {
    filters.value.foodTypes = [...foodTypes]
  }

  const updateSortBy = (sortBy: SortOption) => {
    filters.value.sortBy = sortBy
  }

  const resetFilters = () => {
    filters.value = {
      transportType: 'walking',
      timeLimit: 15,
      foodTypes: [],
      sortBy: 'distance'
    }
  }

  // 監聽 filters 變更並自動儲存到 localStorage
  watch(filters, (newFilters) => {
    saveFiltersToStorage(newFilters)
  }, { deep: true })

  return {
    filters,
    hasFilters,
    setFilters,
    updateTransportType,
    updateTimeLimit,
    updateFoodTypes,
    updateSortBy,
    resetFilters
  }
})