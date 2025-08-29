import type { Restaurant, SearchFilters, ApiResponse, RestaurantSearchResponse, RestaurantDetailResponse } from '@/types'

// API Base URL - 待後續 API 文件提供後修改
const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080'

class ApiService {
  private async request<T>(
    endpoint: string, 
    options: RequestInit = {}
  ): Promise<T> {
    const url = `${API_BASE_URL}${endpoint}`
    
    const config: RequestInit = {
      headers: {
        'Content-Type': 'application/json',
        ...options.headers,
      },
      ...options,
    }

    try {
      const response = await fetch(url, config)
      
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`)
      }
      
      const data = await response.json()
      return data
    } catch (error) {
      console.error('API request failed:', error)
      throw error
    }
  }

  // 映射前端交通方式到後端 API 參數
  private mapTransportType(frontendType: string): string {
    const transportMap: { [key: string]: string } = {
      'walking': 'walking',
      'bike': 'walking', // 腳踏車當作步行處理
      'scooter': 'driving', // 機車當作開車處理
      'car': 'driving',
      'public-transport': 'transit'
    }
    return transportMap[frontendType] || 'walking'
  }

  // 映射前端排序方式到後端 API 參數
  private mapSortType(frontendSort: string): string {
    const sortMap: { [key: string]: string } = {
      'distance': 'distance',
      'rating': 'rating',
      'popular': 'popularity' // 前端的 'popular' 對應後端的 'popularity'
    }
    return sortMap[frontendSort] || 'distance'
  }

  // GET /api/restaurants
  async getRestaurants(
    filters: SearchFilters, 
    userLocation: { latitude: number; longitude: number }
  ): Promise<RestaurantSearchResponse> {
    const queryParams = new URLSearchParams({
      latitude: userLocation.latitude.toString(),
      longitude: userLocation.longitude.toString(),
      types: filters.foodTypes.join(','),
      transport: this.mapTransportType(filters.transportType),
      time: filters.timeLimit.toString(),
      sort: this.mapSortType(filters.sortBy),
      radius: '5000',
      limit: '20'
    })

    return this.request<any>(`/api/restaurants?${queryParams}`)
      .then(response => {
        // 處理你的 API 回應格式: { success: true, data: { restaurants: [...], totalCount: 33 } }
        if (response.success && response.data && response.data.restaurants) {
          return {
            restaurants: Array.isArray(response.data.restaurants) ? response.data.restaurants : [],
            total: response.data.totalCount || response.data.restaurants.length
          }
        }
        // 處理包裝在 ApiResponse 中的資料（備案）
        else if (response.success && response.data && Array.isArray(response.data)) {
          return {
            restaurants: response.data,
            total: response.data.length
          }
        }
        // 處理直接返回餐廳陣列的情況（備案）
        else if (Array.isArray(response)) {
          return {
            restaurants: response,
            total: response.length
          }
        }
        
        throw new Error(response?.message || 'Failed to fetch restaurants')
      })
  }

  // GET /api/restaurant/{id}
  async getRestaurantById(
    id: number, 
    userLocation?: { latitude: number; longitude: number }
  ): Promise<RestaurantDetailResponse> {
    let endpoint = `/api/restaurant/${id}`
    
    if (userLocation) {
      const params = new URLSearchParams({
        userLatitude: userLocation.latitude.toString(),
        userLongitude: userLocation.longitude.toString()
      })
      endpoint += `?${params}`
    }

    return this.request<ApiResponse<RestaurantDetailResponse>>(endpoint)
      .then(response => {
        if (response.success && response.data) {
          return response.data
        }
        throw new Error(response.message || 'Failed to fetch restaurant details')
      })
  }
}

export const restaurantApi = new ApiService()

// 導出 API 相關的工具函數
export const apiUtils = {
  // 處理 API 錯誤
  handleApiError: (error: unknown): string => {
    if (error instanceof Error) {
      return error.message
    }
    return 'Unknown error occurred'
  },

  // 檢查網路連接
  checkNetworkConnection: (): boolean => {
    return navigator.onLine
  },

  // 重試機制
  retry: async <T>(
    fn: () => Promise<T>,
    retries: number = 3,
    delay: number = 1000
  ): Promise<T> => {
    try {
      return await fn()
    } catch (error) {
      if (retries > 0) {
        await new Promise(resolve => setTimeout(resolve, delay))
        return apiUtils.retry(fn, retries - 1, delay * 2)
      }
      throw error
    }
  }
}