package in.swiggy.android.widget.dish.compose;

import in.swiggy.android.widget.dish.compose.kit.DishBuyMoreSaveMoreBadge;
import in.swiggy.android.widget.dish.compose.kit.DishDietaryType;
import in.swiggy.android.widget.dish.compose.kit.DishGradientOrientation;
import in.swiggy.android.widget.dish.compose.kit.DishPresentation;
import in.swiggy.android.widget.dish.compose.kit.DishRatingPresentation;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71037a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f71038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f71039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int[] f71040e;

    static {
        int[] iArr = new int[DishPresentation.values().length];
        try {
            iArr[DishPresentation.COMPACT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DishPresentation.ENLARGED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DishPresentation.TAB.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DishPresentation.TAB_SMALL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f71037a = iArr;
        int[] iArr2 = new int[DishRatingPresentation.values().length];
        try {
            iArr2[DishRatingPresentation.STARS.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[DishRatingPresentation.FILLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[DishRatingPresentation.UNFILLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[DishRatingPresentation.PRESENTATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[DishGradientOrientation.values().length];
        try {
            iArr3[DishGradientOrientation.LEFT_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[DishGradientOrientation.RIGHT_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[DishGradientOrientation.TOP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[DishGradientOrientation.BOTTOM_TOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        f71038c = iArr3;
        int[] iArr4 = new int[DishBuyMoreSaveMoreBadge.values().length];
        try {
            iArr4[DishBuyMoreSaveMoreBadge.B1G1.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[DishBuyMoreSaveMoreBadge.B2G1.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr4[DishBuyMoreSaveMoreBadge.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused15) {
        }
        f71039d = iArr4;
        int[] iArr5 = new int[DishDietaryType.values().length];
        try {
            iArr5[DishDietaryType.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr5[DishDietaryType.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr5[DishDietaryType.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr5[DishDietaryType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused19) {
        }
        f71040e = iArr5;
    }
}
