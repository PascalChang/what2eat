<template>
  <div class="grid grid-cols-2 md:grid-cols-5 gap-4">
    <button
      v-for="option in transportOptions"
      :key="option.value"
      type="button"
      @click="selectTransport(option.value)"
      :class="[
        'flex flex-col items-center justify-center p-4 rounded-lg border-2 transition-all duration-200',
        modelValue === option.value
          ? 'border-primary-500 bg-primary-50 text-primary-700'
          : 'border-gray-300 bg-white text-gray-700 hover:border-gray-400 hover:bg-gray-50'
      ]"
    >
      <div class="text-2xl mb-2">{{ option.icon }}</div>
      <span class="text-sm font-medium">{{ option.label }}</span>
      <span class="text-xs text-gray-500 mt-1">{{ option.description }}</span>
    </button>
  </div>
</template>

<script setup lang="ts">
import type { TransportType } from '@/types'

interface Props {
  modelValue: TransportType
}

interface Emits {
  (e: 'update:modelValue', value: TransportType): void
}

const props = defineProps<Props>()
const emit = defineEmits<Emits>()

const transportOptions = [
  {
    value: 'walking' as TransportType,
    icon: '🚶',
    label: '步行',
    description: '慢慢走'
  },
  {
    value: 'bike' as TransportType,
    icon: '🚴',
    label: '腳踏車',
    description: '環保出行'
  },
  {
    value: 'scooter' as TransportType,
    icon: '🛵',
    label: '機車',
    description: '快速便利'
  },
  {
    value: 'car' as TransportType,
    icon: '🚗',
    label: '汽車',
    description: '舒適出行'
  },
  {
    value: 'public-transport' as TransportType,
    icon: '🚌',
    label: '大眾運輸',
    description: '省錢選擇'
  }
]

const selectTransport = (value: TransportType) => {
  emit('update:modelValue', value)
}
</script>