import { theme } from "../theme.js";

/**
 * Swiggy-parity DLS style presets mapped to React Native StyleSheet-compatible objects.
 */
export const dlsStyles = {
  screenContainer: {
    flex: 1,
    backgroundColor: theme.colors.bgSecondary
  },
  headerBar: {
    backgroundColor: theme.colors.bgPrimary,
    paddingHorizontal: theme.spacing.md,
    paddingVertical: theme.spacing.sm,
    borderBottomWidth: 1,
    borderBottomColor: theme.colors.borderTertiary
  },
  searchBar: {
    height: theme.componentDimensions.searchBarHeight,
    borderRadius: theme.radii.searchBar,
    backgroundColor: theme.colors.bgPrimary,
    borderWidth: 1,
    borderColor: theme.colors.borderSecondary,
    paddingHorizontal: theme.spacing.md
  },
  restaurantCard: {
    backgroundColor: theme.colors.bgPrimary,
    borderRadius: theme.radii.md,
    padding: theme.spacing.md,
    marginBottom: theme.spacing.sm
  },
  addButton: {
    height: theme.componentDimensions.addButtonHeight,
    borderRadius: theme.radii.xs,
    backgroundColor: theme.colors.bgPrimary,
    borderWidth: 1,
    borderColor: theme.colors.borderSecondary,
    paddingHorizontal: theme.spacing.md
  },
  addButtonText: {
    ...theme.typography.button4,
    color: theme.colors.positive
  },
  floatingCartCrouton: {
    backgroundColor: theme.colors.positive,
    borderRadius: theme.radii.sm,
    paddingHorizontal: theme.spacing.md,
    paddingVertical: theme.spacing.sm
  },
  primaryCtaButton: {
    backgroundColor: theme.colors.primary,
    borderRadius: theme.radii.sm,
    paddingVertical: theme.spacing.sm,
    paddingHorizontal: theme.spacing.md
  }
} as const;

