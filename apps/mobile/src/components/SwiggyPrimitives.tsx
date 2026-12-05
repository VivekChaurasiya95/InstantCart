import React from "react";
import { Text, TouchableOpacity, View } from "react-native";
import { dlsStyles } from "../styles/dlsStyles.js";
import { theme } from "../theme.js";
import { BillLine } from "../api/client.js";

export function VegBadge({ isVeg }: { isVeg: boolean }) {
  const color = isVeg ? theme.colors.veg : theme.colors.nonVeg;
  return (
    <View
      style={{
        width: 14,
        height: 14,
        borderWidth: 1.5,
        borderColor: color,
        borderRadius: 3,
        alignItems: "center",
        justifyContent: "center"
      }}
    >
      <View style={{ width: 6, height: 6, borderRadius: 3, backgroundColor: color }} />
    </View>
  );
}

export function RatingPill({ rating, count }: { rating: number; count: string }) {
  return (
    <View style={{ flexDirection: "row", alignItems: "center", gap: 4 }}>
      <View
        style={{
          backgroundColor: theme.colors.positive,
          borderRadius: theme.radii.xxs,
          paddingHorizontal: 6,
          paddingVertical: 2
        }}
      >
        <Text style={{ ...theme.typography.tag, color: "#FFFFFF" }}>★ {rating.toFixed(1)}</Text>
      </View>
      <Text style={{ ...theme.typography.caption, color: theme.colors.textMed }}>({count})</Text>
    </View>
  );
}

export function AddItemButton({
  quantity,
  onAdd,
  onIncrement,
  onDecrement
}: {
  quantity: number;
  onAdd: () => void;
  onIncrement: () => void;
  onDecrement: () => void;
}) {
  if (quantity <= 0) {
    return (
      <TouchableOpacity style={dlsStyles.addButton} onPress={onAdd}>
        <Text style={dlsStyles.addButtonText}>ADD</Text>
      </TouchableOpacity>
    );
  }
  return (
    <View style={{ ...dlsStyles.addButton, flexDirection: "row", alignItems: "center", gap: 12 }}>
      <TouchableOpacity onPress={onDecrement}>
        <Text style={dlsStyles.addButtonText}>−</Text>
      </TouchableOpacity>
      <Text style={dlsStyles.addButtonText}>{quantity}</Text>
      <TouchableOpacity onPress={onIncrement}>
        <Text style={dlsStyles.addButtonText}>+</Text>
      </TouchableOpacity>
    </View>
  );
}

export function FloatingCartCrouton({
  itemCount,
  merchantCount,
  totalFormatted,
  onViewCart
}: {
  itemCount: number;
  merchantCount: number;
  totalFormatted: string;
  onViewCart: () => void;
}) {
  if (itemCount === 0) return null;
  return (
    <TouchableOpacity style={dlsStyles.floatingCartCrouton} onPress={onViewCart}>
      <View style={{ flexDirection: "row", justifyContent: "space-between", alignItems: "center" }}>
        <Text style={{ ...theme.typography.button4, color: "#FFFFFF" }}>
          {itemCount} item{itemCount > 1 ? "s" : ""} · {merchantCount > 1 ? `${merchantCount} stores (Instant Cart)` : totalFormatted}
        </Text>
        <Text style={{ ...theme.typography.button4, color: "#FFFFFF" }}>View Cart →</Text>
      </View>
    </TouchableOpacity>
  );
}

export function BillBreakdownCard({ lines }: { lines: readonly BillLine[] }) {
  return (
    <View style={dlsStyles.restaurantCard}>
      <Text style={{ ...theme.typography.header5, color: theme.colors.textHighest, marginBottom: 8 }}>
        Bill Details
      </Text>
      {lines.map((line) => (
        <View
          key={line.key}
          style={{ flexDirection: "row", justifyContent: "space-between", paddingVertical: 4 }}
        >
          <Text
            style={{
              ...theme.typography.body2,
              color: line.key === "grand_total" ? theme.colors.textHighest : theme.colors.textMed
            }}
          >
            {line.displayText}
          </Text>
          <Text
            style={{
              ...theme.typography.body2,
              color: line.isNegative ? theme.colors.positive : theme.colors.textHighest
            }}
          >
            {line.formattedValue}
          </Text>
        </View>
      ))}
    </View>
  );
}

