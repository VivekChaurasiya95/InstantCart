declare module "react-native" {
  import type * as React from "react";
  export interface StyleProp<T> {}
  export type ViewStyle = Record<string, unknown>;
  export type TextStyle = Record<string, unknown>;
  export const View: React.ComponentType<Record<string, unknown>>;
  export const Text: React.ComponentType<Record<string, unknown>>;
  export const ScrollView: React.ComponentType<Record<string, unknown>>;
  export const TextInput: React.ComponentType<Record<string, unknown>>;
  export const TouchableOpacity: React.ComponentType<Record<string, unknown>>;
  export const SafeAreaView: React.ComponentType<Record<string, unknown>>;
  export const StyleSheet: {
    create<T extends Record<string, Record<string, unknown>>>(styles: T): T;
  };
}

