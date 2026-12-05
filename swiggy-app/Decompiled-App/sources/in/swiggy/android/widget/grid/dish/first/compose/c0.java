package in.swiggy.android.widget.grid.dish.first.compose;

import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstMenuTagLocalAsset;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstOneBannerUi;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstRatingBand;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71874a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[GridDishFirstDietaryType.values().length];
        try {
            iArr[GridDishFirstDietaryType.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GridDishFirstDietaryType.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GridDishFirstDietaryType.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[GridDishFirstDietaryType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f71874a = iArr;
        int[] iArr2 = new int[GridDishFirstMenuTagLocalAsset.values().length];
        try {
            iArr2[GridDishFirstMenuTagLocalAsset.BESTSELLER.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[GridDishFirstMenuTagLocalAsset.B1G1.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[GridDishFirstMenuTagLocalAsset.B2G1.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr3 = new int[GridDishFirstRatingBand.values().length];
        try {
            iArr3[GridDishFirstRatingBand.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[GridDishFirstRatingBand.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[GridDishFirstRatingBand.VERY_GOOD.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr3;
        int[] iArr4 = new int[GridDishFirstOneBannerUi.values().length];
        try {
            iArr4[GridDishFirstOneBannerUi.PLUS.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[GridDishFirstOneBannerUi.LITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[GridDishFirstOneBannerUi.BLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
    }
}
