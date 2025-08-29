export interface Restaurant {
  id: number
  name: string
  type: string
  address: string
  latitude: number
  longitude: number
  rating: number
  phone?: string
  website?: string
  priceLevel?: number
  distance?: number
  travelTime?: number
  photoUrl?: string | null
  isOpen?: boolean
  openingHours?: { [key: string]: string }
  photos?: string[]
  reviews?: ReviewResponse[]
}

export interface SearchFilters {
  transportType: TransportType
  timeLimit: number
  foodTypes: FoodType[]
  sortBy: SortOption
}

export type TransportType = 'walking' | 'bike' | 'scooter' | 'car' | 'public-transport'

export type FoodType = 
  | 'chinese' 
  | 'japanese' 
  | 'korean' 
  | 'western' 
  | 'taiwanese' 
  | 'thai' 
  | 'vietnamese' 
  | 'indian' 
  | 'breakfast' 
  | 'dessert' 
  | 'drink'

export type SortOption = 'distance' | 'rating' | 'popular'

export interface ApiResponse<T> {
  success: boolean
  data: T
  message?: string
  error?: ErrorDetails
  timestamp?: string
}

export interface ErrorDetails {
  code: string
  message: string
  details?: Details
}

export interface Details {
  field: string
  reason: string
}

export interface ReviewResponse {
  rating: number
  text: string
  author: string
  time: string
}

export interface RestaurantSearchResponse {
  restaurants: Restaurant[]
  total?: number
  page?: number
  pageSize?: number
}

export interface RestaurantDetailResponse {
  id: number
  name: string
  type: string
  address: string
  latitude: number
  longitude: number
  rating: number
  phone?: string
  website?: string
  priceLevel?: number
  distance?: number
  travelTime?: number
  openingHours?: { [key: string]: string }
  photos?: string[]
  reviews?: ReviewResponse[]
}