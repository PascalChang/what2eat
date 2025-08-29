<template>
  <div class="space-y-3">
    <!-- Primary navigation button -->
    <button
      @click="openDefaultMap"
      class="w-full btn-primary py-3 text-lg font-semibold flex items-center justify-center space-x-2"
    >
      <span>🧭</span>
      <span>開始導航</span>
    </button>

    <!-- Alternative options -->
    <div class="grid grid-cols-1 sm:grid-cols-3 gap-2">
      <button
        @click="openGoogleMaps"
        class="flex items-center justify-center space-x-2 py-2 px-3 text-sm font-medium text-gray-700 bg-white border border-gray-300 rounded-md hover:bg-gray-50 transition-colors duration-200"
      >
        <span>🗺️</span>
        <span>Google Maps</span>
      </button>

      <button
        v-if="isAppleDevice"
        @click="openAppleMaps"
        class="flex items-center justify-center space-x-2 py-2 px-3 text-sm font-medium text-gray-700 bg-white border border-gray-300 rounded-md hover:bg-gray-50 transition-colors duration-200"
      >
        <span>🍎</span>
        <span>Apple Maps</span>
      </button>

      <button
        @click="copyAddress"
        class="flex items-center justify-center space-x-2 py-2 px-3 text-sm font-medium text-gray-700 bg-white border border-gray-300 rounded-md hover:bg-gray-50 transition-colors duration-200"
        :class="{ 'bg-green-50 border-green-300 text-green-700': addressCopied }"
      >
        <span>{{ addressCopied ? '✅' : '📋' }}</span>
        <span>{{ addressCopied ? '已複製' : '複製地址' }}</span>
      </button>
    </div>

    <!-- Additional info -->
    <div class="text-center text-sm text-gray-500">
      <p>點擊導航按鈕將開啟您的預設地圖應用程式</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import type { Restaurant } from '@/types'

interface Props {
  restaurant: Restaurant
}

const props = defineProps<Props>()

const addressCopied = ref(false)

const isAppleDevice = computed(() => {
  return /iPad|iPhone|iPod/.test(navigator.userAgent)
})

const isAndroidDevice = computed(() => {
  return /Android/.test(navigator.userAgent)
})

const openDefaultMap = () => {
  if (isAppleDevice.value) {
    openAppleMaps()
  } else if (isAndroidDevice.value) {
    openGoogleMapsApp()
  } else {
    openGoogleMaps()
  }
}

const openGoogleMaps = () => {
  const address = encodeURIComponent(props.restaurant.address)
  const name = encodeURIComponent(props.restaurant.name)
  const url = `https://www.google.com/maps/search/${name}+${address}`
  
  window.open(url, '_blank')
}

const openGoogleMapsApp = () => {
  const address = encodeURIComponent(props.restaurant.address)
  const name = encodeURIComponent(props.restaurant.name)
  
  const appUrl = `geo:0,0?q=${address}(${name})`
  const webUrl = `https://www.google.com/maps/search/${name}+${address}`
  
  try {
    window.location.href = appUrl
    setTimeout(() => {
      window.open(webUrl, '_blank')
    }, 1500)
  } catch (error) {
    window.open(webUrl, '_blank')
  }
}

const openAppleMaps = () => {
  const address = encodeURIComponent(props.restaurant.address)
  const name = encodeURIComponent(props.restaurant.name)
  const url = `http://maps.apple.com/?q=${name}&address=${address}`
  
  window.open(url, '_blank')
}

const copyAddress = async () => {
  try {
    await navigator.clipboard.writeText(props.restaurant.address)
    addressCopied.value = true
    
    setTimeout(() => {
      addressCopied.value = false
    }, 2000)
  } catch (error) {
    const textArea = document.createElement('textarea')
    textArea.value = props.restaurant.address
    document.body.appendChild(textArea)
    textArea.select()
    document.execCommand('copy')
    document.body.removeChild(textArea)
    
    addressCopied.value = true
    setTimeout(() => {
      addressCopied.value = false
    }, 2000)
  }
}
</script>