/**
 * Categories data - Available quiz categories
 */

import { Category } from '../types';

export const CATEGORIES: Category[] = [
  {
    id: 'science',
    name: 'Science',
    icon: '🔬',
    color: '#5856D6'
  },
  {
    id: 'histoire',
    name: 'Histoire',
    icon: '📚',
    color: '#FF9500'
  },
  {
    id: 'geographie',
    name: 'Géographie',
    icon: '🌍',
    color: '#34C759'
  },
  {
    id: 'culture',
    name: 'Culture Générale',
    icon: '🎭',
    color: '#FF2D55'
  },
  {
    id: 'sport',
    name: 'Sport',
    icon: '⚽',
    color: '#007AFF'
  },
  {
    id: 'technologie',
    name: 'Technologie',
    icon: '💻',
    color: '#5AC8FA'
  }
];
