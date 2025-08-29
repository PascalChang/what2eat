<template>
  <div id="app" class="min-h-screen bg-gray-50">
    <header class="bg-white shadow-sm border-b border-gray-200">
      <div class="container-responsive">
        <div class="flex items-center justify-between h-16">
          <router-link to="/" class="flex items-center space-x-3">
            <div class="w-8 h-8 bg-primary-500 rounded-full flex items-center justify-center">
              <span class="text-white text-lg">🐰</span>
            </div>
            <h1 class="text-xl font-semibold text-gray-900">你要吃什麼</h1>
          </router-link>
        </div>
      </div>
    </header>

    <main class="flex-1">
      <router-view />
    </main>

    <footer class="bg-white border-t border-gray-200 mt-auto">
      <div class="container-responsive py-4">
        <p class="text-center text-sm text-gray-600">
          © 2024 What2Eat. Made with 🐰 love
        </p>
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
// Main app component - handles layout and navigation
</script>

<style scoped>
#app {
  display: flex;
  flex-direction: column;
}
</style>