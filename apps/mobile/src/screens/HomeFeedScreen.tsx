import React from "react";
import { ScrollView, Text, TextInput, TouchableOpacity, View } from "react-native";
import { RestaurantCard } from "../api/client.js";
import { RatingPill } from "../components/SwiggyPrimitives.js";
import { dlsStyles } from "../styles/dlsStyles.js";
import { theme } from "../theme.js";

export interface HomeFeedScreenProps {
  addressLabel: string;
  query: string;
  vegOnly: boolean;
  restaurants: readonly RestaurantCard[];
  compatibleStores?: ReadonlyArray<RestaurantCard & { compatibilityBadge: string }>;
  onChangeQuery: (q: string) => void;
  onToggleVeg: () => void;
  onSelectRestaurant: (merchantId: string) => void;
}

export function HomeFeedScreen({
  addressLabel,
  query,
  vegOnly,
  restaurants,
  compatibleStores = [],
  onChangeQuery,
  onToggleVeg,
  onSelectRestaurant
}: HomeFeedScreenProps) {
  return (
    <ScrollView style={dlsStyles.screenContainer}>
      <View style={dlsStyles.headerBar}>
        <Text style={{ ...theme.typography.header5, color: theme.colors.textHighest }}>
          Delivering to {addressLabel}
        </Text>
        <View style={{ marginTop: theme.spacing.sm }}>
          <TextInput
            style={dlsStyles.searchBar}
            value={query}
            onChangeText={onChangeQuery}
            placeholder="Search for biryani, desserts, restaurants..."
          />
        </View>
        <TouchableOpacity onPress={onToggleVeg} style={{ marginTop: theme.spacing.xs }}>
          <Text style={{ ...theme.typography.tag, color: vegOnly ? theme.colors.veg : theme.colors.textMed }}>
            {vegOnly ? "● PURE VEG ON" : "○ PURE VEG"}
          </Text>
        </TouchableOpacity>
      </View>

      {compatibleStores.length > 0 && (
        <View style={{ padding: theme.spacing.md, backgroundColor: theme.colors.primarySub }}>
          <Text style={{ ...theme.typography.header5, color: theme.colors.primary }}>
            Instant Cart · Compatible Nearby Stores
          </Text>
          {compatibleStores.map((store) => (
            <TouchableOpacity
              key={store.id}
              style={{ ...dlsStyles.restaurantCard, marginTop: theme.spacing.xs }}
              onPress={() => onSelectRestaurant(store.id)}
            >
              <Text style={{ ...theme.typography.body1, color: theme.colors.textHighest }}>{store.name}</Text>
              <Text style={{ ...theme.typography.caption, color: theme.colors.primary }}>
                {store.compatibilityBadge} · {store.slaString}
              </Text>
            </TouchableOpacity>
          ))}
        </View>
      )}

      <View style={{ padding: theme.spacing.md }}>
        {restaurants.map((r) => (
          <TouchableOpacity
            key={r.id}
            style={dlsStyles.restaurantCard}
            onPress={() => onSelectRestaurant(r.id)}
          >
            <Text style={{ ...theme.typography.header5, color: theme.colors.textHighest }}>{r.name}</Text>
            <RatingPill rating={r.avgRating} count={r.totalRatingsString} />
            <Text style={{ ...theme.typography.body3, color: theme.colors.textMed, marginTop: 4 }}>
              {r.slaString} · {r.costForTwoMessage} · {r.area}
            </Text>
            {r.offerBadgeText && (
              <Text style={{ ...theme.typography.tag, color: theme.colors.primary, marginTop: 4 }}>
                {r.offerBadgeText}
              </Text>
            )}
          </TouchableOpacity>
        ))}
      </View>
    </ScrollView>
  );
}

