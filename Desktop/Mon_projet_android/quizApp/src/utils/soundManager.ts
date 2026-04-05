/**
 * Sound Manager - Generate simple beep sounds using Expo Audio
 */

import { Audio } from 'expo-av';

/**
 * Initialize sounds
 */
export async function initializeSounds() {
  try {
    await Audio.setAudioModeAsync({
      playsInSilentModeIOS: true,
      staysActiveInBackground: false,
      shouldDuckAndroid: true,
      playThroughEarpieceAndroid: false,
    });
  } catch (error) {
    console.error('Failed to initialize audio:', error);
  }
}

/**
 * Play correct answer sound - High pitch beep
 */
export async function playCorrectSound() {
  try {
    const { sound } = await Audio.Sound.createAsync(
      require('../../assets/sounds/531509__cogfirestudios__soft-dreamy-beep-alternative-version.wav'),
      { shouldPlay: true, volume: 1.0 }
    );
    
    // Cleanup after 2 seconds
    setTimeout(() => {
      sound.unloadAsync();
    }, 2000);
  } catch (error) {
    console.log('✅ Correct!');
  }
}

/**
 * Play incorrect answer sound - Low buzz
 */
export async function playIncorrectSound() {
  try {
    const { sound } = await Audio.Sound.createAsync(
      require('../../assets/sounds/361260__japanyoshithegamer__8-bit-wrong-sound.wav'),
      { shouldPlay: true, volume: 1.0 }
    );
    
    // Cleanup after 2 seconds
    setTimeout(() => {
      sound.unloadAsync();
    }, 2000);
  } catch (error) {
    console.log('❌ Incorrect!');
  }
}

/**
 * Cleanup sounds
 */
export async function cleanupSounds() {
  // Sounds are cleaned up automatically
}
