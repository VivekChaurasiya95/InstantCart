import React from "react";
import { ScrollView, Text, TouchableOpacity, View } from "react-native";
import { dlsStyles } from "../styles/dlsStyles.js";
import { theme } from "../theme.js";

export interface TrackingScreenProps {
  orderStatus: string;
  merchantOrders: ReadonlyArray<{
    readonly id: string;
    readonly merchantName: string;
    readonly status: string;
  }>;
  stops: ReadonlyArray<{
    readonly id: string;
    readonly stopType: "PICKUP" | "DROP";
    readonly label: string;
    readonly status: string;
  }>;
  onMaskedCall: () => void;
}

export function TrackingScreen({ orderStatus, merchantOrders, stops, onMaskedCall }: TrackingScreenProps) {
  return (
    <ScrollView style={dlsStyles.screenContainer}>
      <View style={dlsStyles.headerBar}>
        <Text style={{ ...theme.typography.header4, color: theme.colors.textHighest }}>
          Order Status: {orderStatus}
        </Text>
      </View>

      <View style={{ padding: theme.spacing.md }}>
        <View style={dlsStyles.restaurantCard}>
          <Text style={{ ...theme.typography.header5, color: theme.colors.textHighest, marginBottom: 8 }}>
            Kitchen Progress
          </Text>
          {merchantOrders.map((mo) => (
            <View key={mo.id} style={{ flexDirection: "row", justifyContent: "space-between", paddingVertical: 6 }}>
              <Text style={{ ...theme.typography.body2, color: theme.colors.textHigh }}>{mo.merchantName}</Text>
              <Text style={{ ...theme.typography.tag, color: theme.colors.primary }}>{mo.status}</Text>
            </View>
          ))}
        </View>

        <View style={dlsStyles.restaurantCard}>
          <Text style={{ ...theme.typography.header5, color: theme.colors.textHighest, marginBottom: 8 }}>
            Delivery Route ({stops.length} stops)
          </Text>
          {stops.map((stop, idx) => (
            <View key={stop.id} style={{ paddingVertical: 4 }}>
              <Text style={{ ...theme.typography.body3, color: theme.colors.textHighest }}>
                {idx + 1}. [{stop.stopType}] {stop.label} — {stop.status}
              </Text>
            </View>
          ))}
          <TouchableOpacity
            style={{ ...dlsStyles.primaryCtaButton, marginTop: theme.spacing.sm }}
            onPress={onMaskedCall}
          >
            <Text style={{ ...theme.typography.button5, color: "#FFFFFF", textAlign: "center" }}>
              Call Delivery Partner (Masked)
            </Text>
          </TouchableOpacity>
        </View>
      </View>
    </ScrollView>
  );
}

