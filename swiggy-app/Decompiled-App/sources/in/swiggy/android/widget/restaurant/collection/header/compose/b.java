package in.swiggy.android.widget.restaurant.collection.header.compose;

import in.swiggy.android.widget.restaurant.collection.header.compose.kit.RestaurantCollectionHeaderBackground;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.RestaurantCollectionHeaderTitleTypography;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77160a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[RestaurantCollectionHeaderBackground.values().length];
        try {
            iArr[RestaurantCollectionHeaderBackground.PRIMARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RestaurantCollectionHeaderBackground.SECONDARY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f77160a = iArr;
        int[] iArr2 = new int[RestaurantCollectionHeaderTitleTypography.values().length];
        try {
            iArr2[RestaurantCollectionHeaderTitleTypography.COLLECTION_19_EXTRA_BOLD.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[RestaurantCollectionHeaderTitleTypography.SEARCH_17_BOLD.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
