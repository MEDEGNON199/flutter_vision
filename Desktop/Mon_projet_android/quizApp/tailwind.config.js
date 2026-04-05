/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./App.{js,jsx,ts,tsx}",
    "./src/**/*.{js,jsx,ts,tsx}",
    "./components/**/*.{js,jsx,ts,tsx}"
  ],
  theme: {
    extend: {
      colors: {
        'dark-blue': '#0D1B2A',
        'blue-night': '#1B263B',
        'gold': '#FFD700',
        'blue-light': '#2E86C1',
        'blue-dark': '#1B4F72',
        'green-success': '#27AE60',
        'green-dark': '#145A32',
        'red-error': '#C0392B',
        'red-dark': '#78281F',
        'purple': '#8E44AD',
        'purple-dark': '#5B2C6F',
      },
    },
  },
  plugins: [],
}

