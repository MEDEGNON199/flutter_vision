/**
 * Category Selection Screen - Display available categories
 * Premium dark theme inspired by Who Wants to Be a Millionaire
 */

import React from 'react';
import { View, Text, StyleSheet, SafeAreaView, FlatList, TouchableOpacity, useWindowDimensions } from 'react-native';
import { StackNavigationProp } from '@react-navigation/stack';
import { RootStackParamList } from '../navigation/AppNavigator';
import CategoryCard from '../components/CategoryCard';
import { CATEGORIES } from '../data/categories';
import { LinearGradient } from 'expo-linear-gradient';

type CategorySelectionScreenNavigationProp = StackNavigationProp<
  RootStackParamList,
  'CategorySelection'
>;

interface CategorySelectionScreenProps {
  navigation: CategorySelectionScreenNavigationProp;
}

export default function CategorySelectionScreen({ navigation }: CategorySelectionScreenProps) {
  const { width } = useWindowDimensions();
  const numColumns = width >= 980 ? 3 : width >= 640 ? 2 : 1;

  const handleCategorySelect = (categoryName: string) => {
    navigation.navigate('LevelSelection', { category: categoryName });
  };

  return (
    <View style={styles.container}>
      <LinearGradient
        colors={['#0D1B2A', '#1B263B', '#0D1B2A']}
        style={styles.gradient}
      >
        <SafeAreaView style={styles.safeArea}>
          <View style={styles.content}>
            <View style={styles.header}>
              <TouchableOpacity
                style={styles.backButton}
                onPress={() => navigation.goBack()}
                accessibilityRole="button"
                accessibilityLabel="Retour"
                accessibilityHint="Revient à l'écran d'accueil"
                hitSlop={{ top: 8, bottom: 8, left: 8, right: 8 }}
              >
                <Text style={styles.backIcon} allowFontScaling={false}>←</Text>
              </TouchableOpacity>
              <Text style={styles.title} maxFontSizeMultiplier={1.25}>Choisissez une catégorie</Text>
              <Text style={styles.subtitle} maxFontSizeMultiplier={1.3}>Sélectionnez votre thème préféré</Text>
            </View>

            <FlatList
              data={CATEGORIES}
              renderItem={({ item }) => (
                <CategoryCard
                  category={item}
                  onPress={() => handleCategorySelect(item.name)}
                />
              )}
              keyExtractor={(item) => item.id}
              numColumns={numColumns}
              key={`category-grid-${numColumns}`}
              contentContainerStyle={styles.grid}
              showsVerticalScrollIndicator={false}
              columnWrapperStyle={numColumns > 1 ? styles.column : undefined}
            />
          </View>
        </SafeAreaView>
      </LinearGradient>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#0D1B2A',
  },
  gradient: {
    flex: 1,
  },
  safeArea: {
    flex: 1,
  },
  content: {
    flex: 1,
    paddingHorizontal: 16,
    width: '100%',
    maxWidth: 1080,
    alignSelf: 'center',
  },
  header: {
    paddingTop: 20,
    paddingBottom: 24,
    alignItems: 'center',
  },
  backButton: {
    position: 'absolute',
    left: 0,
    top: 20,
    width: 44,
    height: 44,
    borderRadius: 22,
    backgroundColor: 'rgba(255, 215, 0, 0.2)',
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 1,
    borderColor: 'rgba(255, 215, 0, 0.3)',
  },
  backIcon: {
    fontSize: 24,
    color: '#FFD700',
    fontWeight: 'bold',
  },
  title: {
    fontSize: 28,
    fontWeight: 'bold',
    color: '#FFD700',
    textAlign: 'center',
    marginBottom: 8,
    textShadowColor: 'rgba(255, 215, 0, 0.5)',
    textShadowOffset: { width: 0, height: 2 },
    textShadowRadius: 8,
  },
  subtitle: {
    fontSize: 16,
    color: 'rgba(255, 255, 255, 0.8)',
    textAlign: 'center',
  },
  grid: {
    paddingBottom: 24,
  },
  column: {
    gap: 6,
  },
});
