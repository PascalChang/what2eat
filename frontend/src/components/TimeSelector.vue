<template>
  <div class="space-y-6">
    <!-- Time Range Slider -->
    <div class="px-4">
      <div class="flex items-center justify-between mb-4">
        <span class="text-sm text-gray-600">時間範圍</span>
        <span class="text-lg font-semibold text-primary-600">
          {{ modelValue }} 分鐘
        </span>
      </div>
      
      <div class="relative">
        <input
          type="range"
          :min="getMinTime()"
          :max="getMaxTime()"
          :step="5"
          :value="modelValue"
          @input="updateTime"
          class="w-full h-2 bg-gray-200 rounded-lg appearance-none cursor-pointer slider"
        />
        
        <!-- Time markers -->
        <div class="flex justify-between text-xs text-gray-500 mt-2">
          <span>{{ getMinTime() }}min</span>
          <span>{{ Math.floor((getMinTime() + getMaxTime()) / 2) }}min</span>
          <span>{{ getMaxTime() }}min</span>
        </div>
      </div>
    </div>

    <!-- Quick Time Options -->
    <div class="grid grid-cols-3 md:grid-cols-6 gap-3">
      <button
        v-for="option in getQuickTimeOptions()"
        :key="option"
        type="button"
        @click="selectTime(option)"
        :class="[
          'px-4 py-2 rounded-lg text-sm font-medium transition-colors duration-200',
          modelValue === option
            ? 'bg-primary-500 text-white'
            : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
        ]"
      >
        {{ option }}min
      </button>
    </div>

    <!-- Transport-specific info -->
    <div class="bg-blue-50 p-4 rounded-lg">
      <div class="flex items-start space-x-2">
        <span class="text-blue-500">ℹ️</span>
        <div class="text-sm text-blue-800">
          <p class="font-medium">{{ getTransportInfo() }}</p>
          <p class="text-blue-600 mt-1">{{ getDistanceEstimate() }}</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { TransportType } from '@/types'

interface Props {
  modelValue: number
  transportType: TransportType
}

interface Emits {
  (e: 'update:modelValue', value: number): void
}

const props = defineProps<Props>()
const emit = defineEmits<Emits>()

const getMinTime = (): number => {
  return 5 // 統一最小時間為5分鐘
}

const getMaxTime = (): number => {
  return 60 // 統一最大時間為60分鐘
}

const getQuickTimeOptions = (): number[] => {
  return [10, 15, 20, 30, 45] // 統一所有交通方式使用相同選項
}

const getTransportInfo = (): string => {
  const info = {
    walking: '步行時間包含等紅綠燈和休息時間',
    bike: '騎腳踏車時間，考量交通狀況',
    scooter: '機車行駛時間，包含找停車位',
    car: '開車時間，包含找停車位和步行',
    'public-transport': '搭乘大眾運輸工具總時間'
  }
  return info[props.transportType]
}

const getDistanceEstimate = (): string => {
  const speed = {
    walking: 5, // km/h
    bike: 15,
    scooter: 25,
    car: 30,
    'public-transport': 20
  }
  
  const distance = (props.modelValue / 60) * speed[props.transportType]
  return `預估距離: ${distance.toFixed(1)} 公里內`
}

const updateTime = (event: Event) => {
  const target = event.target as HTMLInputElement
  emit('update:modelValue', parseInt(target.value))
}

const selectTime = (time: number) => {
  emit('update:modelValue', time)
}
</script>

<style scoped>
.slider {
  background: linear-gradient(to right, #ef4444 0%, #f87171 50%, #fca5a5 100%);
}

.slider::-webkit-slider-thumb {
  appearance: none;
  width: 20px;
  height: 20px;
  border-radius: 50%;
  background: #dc2626;
  cursor: pointer;
  border: 2px solid white;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
}

.slider::-moz-range-thumb {
  width: 20px;
  height: 20px;
  border-radius: 50%;
  background: #dc2626;
  cursor: pointer;
  border: 2px solid white;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
}
</style>