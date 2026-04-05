/**
 * Game Context - Global state management for game sessions
 */

import React, { createContext, useContext, useReducer, ReactNode } from 'react';
import { GameSession, Difficulty } from '../types';
import * as GameEngine from '../logic/GameEngine';

// State interface
interface GameState {
  currentGame: GameSession | null;
  isGameActive: boolean;
}

// Action types
type GameAction =
  | { type: 'START_GAME'; payload: { category: string; difficulty: Difficulty } }
  | { type: 'SUBMIT_ANSWER'; payload: { questionId: string; selectedAnswer: string } }
  | { type: 'NEXT_QUESTION' }
  | { type: 'END_GAME' }
  | { type: 'RESET_GAME' };

// Initial state
const initialState: GameState = {
  currentGame: null,
  isGameActive: false
};

// Reducer
function gameReducer(state: GameState, action: GameAction): GameState {
  switch (action.type) {
    case 'START_GAME': {
      const { category, difficulty } = action.payload;
      try {
        const newGame = GameEngine.startGame(category, difficulty);
        return {
          currentGame: newGame,
          isGameActive: true
        };
      } catch (error) {
        console.error('Failed to start game:', error);
        throw error;
      }
    }

    case 'SUBMIT_ANSWER': {
      if (!state.currentGame) {
        throw new Error('No active game session');
      }

      const { questionId, selectedAnswer } = action.payload;
      try {
        const updatedGame = GameEngine.submitAnswer(
          state.currentGame,
          questionId,
          selectedAnswer
        );
        return {
          currentGame: updatedGame,
          isGameActive: updatedGame.isActive
        };
      } catch (error) {
        console.error('Failed to submit answer:', error);
        throw error;
      }
    }

    case 'NEXT_QUESTION': {
      // This action is handled by SUBMIT_ANSWER
      // Kept for compatibility
      return state;
    }

    case 'END_GAME': {
      if (!state.currentGame) {
        return state;
      }

      return {
        currentGame: {
          ...state.currentGame,
          isActive: false
        },
        isGameActive: false
      };
    }

    case 'RESET_GAME': {
      return initialState;
    }

    default:
      return state;
  }
}

// Context
interface GameContextType {
  state: GameState;
  dispatch: React.Dispatch<GameAction>;
  startGame: (category: string, difficulty: Difficulty) => void;
  submitAnswer: (questionId: string, selectedAnswer: string) => void;
  endGame: () => void;
  resetGame: () => void;
}

const GameContext = createContext<GameContextType | undefined>(undefined);

// Provider component
interface GameProviderProps {
  children: ReactNode;
}

export function GameProvider({ children }: GameProviderProps) {
  const [state, dispatch] = useReducer(gameReducer, initialState);

  const startGame = (category: string, difficulty: Difficulty) => {
    dispatch({ type: 'START_GAME', payload: { category, difficulty } });
  };

  const submitAnswer = (questionId: string, selectedAnswer: string) => {
    dispatch({ type: 'SUBMIT_ANSWER', payload: { questionId, selectedAnswer } });
  };

  const endGame = () => {
    dispatch({ type: 'END_GAME' });
  };

  const resetGame = () => {
    dispatch({ type: 'RESET_GAME' });
  };

  const value: GameContextType = {
    state,
    dispatch,
    startGame,
    submitAnswer,
    endGame,
    resetGame
  };

  return <GameContext.Provider value={value}>{children}</GameContext.Provider>;
}

// Custom hook
export function useGame(): GameContextType {
  const context = useContext(GameContext);
  if (context === undefined) {
    throw new Error('useGame must be used within a GameProvider');
  }
  return context;
}
