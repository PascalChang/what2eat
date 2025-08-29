<template>
  <div class="space-y-6">
    <!-- Select All / Clear All -->
    <div class="flex items-center justify-between">
      <span class="text-sm text-gray-600">
        已選擇 {{ modelValue.length }} 種類型
      </span>
      <div class="space-x-2">
        <button
          type="button"
          @click="selectAll"
          class="text-sm text-primary-600 hover:text-primary-700 font-medium"
        >
          全選
        </button>
        <span class="text-gray-400">|</span>
        <button
          type="button"
          @click="clearAll"
          class="text-sm text-gray-500 hover:text-gray-700 font-medium"
        >
          清除
        </button>
      </div>
    </div>

    <!-- Food Type Grid -->
    <div class="grid grid-cols-2 md:grid-cols-4 lg:grid-cols-6 gap-3">
      <button
        v-for="option in foodTypeOptions"
        :key="option.value"
        type="button"
        @click="toggleFoodType(option.value)"
        :class="[
          'flex flex-col items-center justify-center p-4 rounded-lg border-2 transition-all duration-200',
          isSelected(option.value)
            ? 'border-primary-500 bg-primary-50 text-primary-700 ring-2 ring-primary-200'
            : 'border-gray-300 bg-white text-gray-700 hover:border-gray-400 hover:bg-gray-50'
        ]"
      >
        <div class="text-2xl mb-2">{{ option.icon }}</div>
        <span class="text-sm font-medium text-center">{{ option.label }}</span>
      </button>
    </div>

    <!-- Popular combinations -->
    <div class="bg-gray-50 p-4 rounded-lg">
      <h4 class="text-sm font-medium text-gray-900 mb-3">熱門組合</h4>
      <div class="grid grid-cols-1 md:grid-cols-2 gap-2">
        <button
          v-for="combo in popularCombos"
          :key="combo.name"
          type="button"
          @click="selectCombo(combo.types)"
          class="flex items-center justify-between p-3 bg-white rounded-lg border border-gray-200 hover:border-gray-300 transition-colors duration-200 text-left"
        >
          <div>
            <span class="text-sm font-medium text-gray-900">{{ combo.name }}</span>
            <p class="text-xs text-gray-500 mt-1">{{ combo.description }}</p>
          </div>
          <span class="text-lg">{{ combo.icon }}</span>
        </button>
      </div>
    </div>

    <!-- Selection validation -->
    <div v-if="modelValue.length === 0" class="bg-yellow-50 p-4 rounded-lg">
      <div class="flex items-start space-x-2">
        <span class="text-yellow-500">⚠️</span>
        <p class="text-sm text-yellow-800">
          請至少選擇一種餐飲類型才能開始搜尋
        </p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { FoodType } from '@/types'

interface Props {
  modelValue: FoodType[]
}

interface Emits {
  (e: 'update:modelValue', value: FoodType[]): void
}

const props = defineProps<Props>()
const emit = defineEmits<Emits>()

const foodTypeOptions = [
  { value: 'taiwanese' as FoodType, icon: '🍜', label: '台式' },
  { value: 'chinese' as FoodType, icon: '🥢', label: '中式' },
  { value: 'japanese' as FoodType, icon: '🍣', label: '日式' },
  { value: 'korean' as FoodType, icon: '🍲', label: '韓式' },
  { value: 'western' as FoodType, icon: '🍔', label: '西式' },
  { value: 'thai' as FoodType, icon: '🌶️', label: '泰式' },
  { value: 'vietnamese' as FoodType, icon: '🍲', label: '越式' },
  { value: 'indian' as FoodType, icon: '🍛', label: '印度' },
  { value: 'breakfast' as FoodType, icon: '🥐', label: '早餐' },
  { value: 'dessert' as FoodType, icon: '🧁', label: '甜點' },
  { value: 'drink' as FoodType, icon: '🧋', label: '飲品' }
]

const popularCombos = [
  {
    name: '台式經典',
    description: '台式 + 中式',
    types: ['taiwanese', 'chinese'] as FoodType[],
    icon: '🇹🇼'
  },
  {
    name: '亞洲風味',
    description: '日式 + 韓式 + 泰式',
    types: ['japanese', 'korean', 'thai'] as FoodType[],
    icon: '🌏'
  },
  {
    name: '輕食組合',
    description: '早餐 + 甜點 + 飲品',
    types: ['breakfast', 'dessert', 'drink'] as FoodType[],
    icon: '☕'
  },
  {
    name: '國際料理',
    description: '西式 + 印度 + 越式',
    types: ['western', 'indian', 'vietnamese'] as FoodType[],
    icon: '🌍'
  }
]

const isSelected = (foodType: FoodType): boolean => {
  return props.modelValue.includes(foodType)
}

const toggleFoodType = (foodType: FoodType) => {
  const currentSelection = [...props.modelValue]
  const index = currentSelection.indexOf(foodType)
  
  if (index > -1) {
    currentSelection.splice(index, 1)
  } else {
    currentSelection.push(foodType)
  }
  
  emit('update:modelValue', currentSelection)
}

const selectAll = () => {
  const allTypes = foodTypeOptions.map(option => option.value)
  emit('update:modelValue', allTypes)
}

const clearAll = () => {
  emit('update:modelValue', [])
}

const selectCombo = (types: FoodType[]) => {
  emit('update:modelValue', types)
}
</script>