import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { Restaurant, SearchFilters, SortOption, ApiResponse, RestaurantSearchResponse } from '@/types'
import { restaurantApi } from '@/services/api'

export const useRestaurantStore = defineStore('restaurant', () => {
  const restaurants = ref<Restaurant[]>([])
  const currentRestaurant = ref<Restaurant | null>(null)
  const loading = ref(false)
  const error = ref<string | null>(null)
  const sortBy = ref<SortOption>('distance')

  const sortedRestaurants = computed(() => {
    const sorted = [...restaurants.value]
    
    switch (sortBy.value) {
      case 'distance':
        return sorted.sort((a, b) => (a.distance || 0) - (b.distance || 0))
      case 'rating':
        return sorted.sort((a, b) => b.rating - a.rating)
      case 'popular':
        return sorted.sort((a, b) => b.rating * 10 - a.rating * 10)
      default:
        return sorted
    }
  })

  const getRestaurantById = computed(() => {
    return (id: number | string) => restaurants.value.find(r => r.id.toString() === id.toString()) || currentRestaurant.value
  })

  const fetchRestaurants = async (
    filters: SearchFilters,
    userLocation: { latitude: number; longitude: number }
  ) => {
    loading.value = true
    error.value = null
    
    try {
      const response = await restaurantApi.getRestaurants(filters, userLocation)
      restaurants.value = response.restaurants || []
      sortBy.value = filters.sortBy
    } catch (err) {
      error.value = err instanceof Error ? err.message : 'Failed to fetch restaurants'
      console.error('Error fetching restaurants:', err)
      
      // 作為備案，使用模擬資料
      restaurants.value = generateMockData(filters)
    } finally {
      loading.value = false
    }
  }

  const fetchRestaurantDetail = async (
    id: number | string,
    userLocation?: { latitude: number; longitude: number }
  ) => {
    loading.value = true
    error.value = null
    
    try {
      const restaurant = await restaurantApi.getRestaurantById(Number(id), userLocation)
      currentRestaurant.value = restaurant
      
      const existingIndex = restaurants.value.findIndex(r => r.id.toString() === id.toString())
      if (existingIndex !== -1) {
        restaurants.value[existingIndex] = restaurant
      } else {
        restaurants.value.push(restaurant)
      }
    } catch (err) {
      error.value = err instanceof Error ? err.message : 'Failed to fetch restaurant details'
      console.error('Error fetching restaurant details:', err)
      
      currentRestaurant.value = generateMockRestaurant(id.toString())
    } finally {
      loading.value = false
    }
  }

  const setSortBy = (newSortBy: SortOption) => {
    sortBy.value = newSortBy
  }

  const clearRestaurants = () => {
    restaurants.value = []
    currentRestaurant.value = null
    error.value = null
  }

  const generateMockData = (filters: SearchFilters): Restaurant[] => {
    const mockRestaurants: Restaurant[] = [
      {
        id: 1,
        name: '小籠包天堂',
        type: 'taiwanese',
        address: '台北市中正區中山南路1號',
        latitude: 25.0330,
        longitude: 121.5654,
        rating: 4.5,
        phone: '02-2123-4567',
        distance: 150,
        travelTime: 5,
        priceLevel: 2
      },
      {
        id: 2,
        name: '拉麵職人',
        type: 'japanese',
        address: '台北市大安區忠孝東路四段1號',
        latitude: 25.0418,
        longitude: 121.5436,
        rating: 4.2,
        phone: '02-2234-5678',
        distance: 300,
        travelTime: 8,
        priceLevel: 3
      },
      {
        id: 3,
        name: '韓式烤肉館',
        type: 'korean',
        address: '台北市信義區市府路1號',
        latitude: 25.0377,
        longitude: 121.5645,
        rating: 4.7,
        phone: '02-2345-6789',
        distance: 450,
        travelTime: 12,
        priceLevel: 4
      },
      {
        id: 4,
        name: '西式早午餐',
        type: 'western',
        address: '台北市松山區南京東路五段1號',
        latitude: 25.0518,
        longitude: 121.5654,
        rating: 4.0,
        phone: '02-2456-7890',
        distance: 600,
        travelTime: 15,
        priceLevel: 2
      },
      {
        id: 5,
        name: '泰式料理屋',
        type: 'thai',
        address: '台北市中山區中山北路二段1號',
        latitude: 25.0581,
        longitude: 121.5200,
        rating: 4.3,
        phone: '02-2567-8901',
        distance: 800,
        travelTime: 18,
        priceLevel: 2
      }
    ]

    return mockRestaurants.filter(restaurant => 
      filters.foodTypes.length === 0 || 
      filters.foodTypes.includes(restaurant.type as any)
    )
  }

  const generateMockRestaurant = (id: string): Restaurant => {
    const existingRestaurant = restaurants.value.find(r => r.id === id)
    if (existingRestaurant) {
      return existingRestaurant
    }

    return {
      id: Number(id),
      name: '測試餐廳',
      type: 'taiwanese',
      address: '台北市中正區測試路1號',
      latitude: 25.0330,
      longitude: 121.5654,
      rating: 4.0,
      phone: '02-1234-5678',
      distance: 200,
      travelTime: 8,
      priceLevel: 2
    }
  }

  return {
    restaurants,
    currentRestaurant,
    loading,
    error,
    sortBy,
    sortedRestaurants,
    getRestaurantById,
    fetchRestaurants,
    fetchRestaurantDetail,
    setSortBy,
    clearRestaurants
  }
})