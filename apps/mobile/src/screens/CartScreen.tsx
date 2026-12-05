import React from "react";
import { ScrollView, Text, TouchableOpacity, View } from "react-native";
import { CartResponse } from "../api/client.js";
import { BillBreakdownCard } from "../components/SwiggyPrimitives.js";
import { dlsStyles } from "../styles/dlsStyles.js";
import { theme } from "../theme.js";

export interface CartScreenProps {
  cart: CartResponse;
  fallbackPreference: "PROCEED_WITH_REMAINING" | "CANCEL_ALL";
  paymentMethod: "UPI" | "CARD" | "WALLET" | "COD";
  onToggleFallback: (pref: "PROCEED_WITH_REMAINING" | "CANCEL_ALL") => void;
  onSelectPayment: (method: "UPI" | "CARD" | "WALLET" | "COD") => void;
  onPlaceOrder: () => void;
}

export function CartScreen({
  cart,
  fallbackPreference,
  paymentMethod,
  onToggleFallback,
  onSelectPayment,
  onPlaceOrder
}: CartScreenProps) {
  const isMultiMerchant = cart.merchantGroups.length > 1;

  return (
    <ScrollView style={dlsStyles.screenContainer}>
      <View style={{ padding: theme.spacing.md }}>
        {cart.merchantGroups.map((group) => (
          <View key={group.merchantId} style={dlsStyles.restaurantCard}>
            <Text style={{ ...theme.typography.header5, color: theme.colors.textHighest }}>
              {group.merchantName}
            </Text>
            {group.items.map((item) => (
              <View
                key={item.id}
                style={{ flexDirection: "row", justifyContent: "space-between", paddingVertical: 6 }}
              >
                <Text style={{ ...theme.typography.body2, color: theme.colors.textHigh }}>
                  {item.name} × {item.quantity}
                </Text>
                <Text style={{ ...theme.typography.body2, color: theme.colors.textHighest }}>
                  ₹{((item.unitPriceMinor * item.quantity) / 100).toFixed(2)}
                </Text>
              </View>
            ))}
          </View>
        ))}

        {isMultiMerchant && (
          <View style={dlsStyles.restaurantCard}>
            <Text style={{ ...theme.typography.body2, color: theme.colors.textHighest }}>
              If one store cannot fulfill:
            </Text>
            <TouchableOpacity
              onPress={() =>
                onToggleFallback(
                  fallbackPreference === "PROCEED_WITH_REMAINING" ? "CANCEL_ALL" : "PROCEED_WITH_REMAINING"
                )
              }
            >
              <Text style={{ ...theme.typography.tag, color: theme.colors.primary, marginTop: 4 }}>
                {fallbackPreference === "PROCEED_WITH_REMAINING"
                  ? "Proceed with remaining & refund unavailable"
                  : "Cancel entire order"}
              </Text>
            </TouchableOpacity>
          </View>
        )}

        <BillBreakdownCard lines={cart.renderingDetails} />

        <View style={dlsStyles.restaurantCard}>
          <Text style={{ ...theme.typography.body2, color: theme.colors.textHighest }}>
            Payment Method {isMultiMerchant ? "(COD disabled for Instant Cart)" : ""}
          </Text>
          <View style={{ flexDirection: "row", gap: 8, marginTop: 8 }}>
            {(["UPI", "CARD", "WALLET", "COD"] as const).map((method) => {
              const disabled = isMultiMerchant && method === "COD";
              return (
                <TouchableOpacity
                  key={method}
                  disabled={disabled}
                  onPress={() => onSelectPayment(method)}
                  style={{
                    paddingHorizontal: 10,
                    paddingVertical: 6,
                    borderRadius: theme.radii.xs,
                    backgroundColor: paymentMethod === method ? theme.colors.primarySub : theme.colors.bgSecondary,
                    opacity: disabled ? 0.4 : 1
                  }}
                >
                  <Text style={{ ...theme.typography.tag, color: theme.colors.textHighest }}>{method}</Text>
                </TouchableOpacity>
              );
            })}
          </View>
        </View>

        <TouchableOpacity style={dlsStyles.primaryCtaButton} onPress={onPlaceOrder}>
          <Text style={{ ...theme.typography.button4, color: "#FFFFFF", textAlign: "center" }}>
            Place Order · ₹{(cart.grandTotalMinor / 100).toFixed(2)}
          </Text>
        </TouchableOpacity>
      </View>
    </ScrollView>
  );
}

