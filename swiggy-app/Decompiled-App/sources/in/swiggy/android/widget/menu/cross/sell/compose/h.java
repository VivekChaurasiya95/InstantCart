package in.swiggy.android.widget.menu.cross.sell.compose;

import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellDietaryType;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellDishBadge;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellGradientOrientation;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75095a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f75096c;

    static {
        int[] iArr = new int[MenuCrossSellDietaryType.values().length];
        try {
            iArr[MenuCrossSellDietaryType.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuCrossSellDietaryType.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuCrossSellDietaryType.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MenuCrossSellDietaryType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f75095a = iArr;
        int[] iArr2 = new int[MenuCrossSellDishBadge.values().length];
        try {
            iArr2[MenuCrossSellDishBadge.BESTSELLER.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[MenuCrossSellDishBadge.B1G1.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[MenuCrossSellDishBadge.B2G1.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
        int[] iArr3 = new int[MenuCrossSellGradientOrientation.values().length];
        try {
            iArr3[MenuCrossSellGradientOrientation.LEFT_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[MenuCrossSellGradientOrientation.RIGHT_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[MenuCrossSellGradientOrientation.TOP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[MenuCrossSellGradientOrientation.BOTTOM_TOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[MenuCrossSellGradientOrientation.TOP_LEFT_BOTTOM_RIGHT.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[MenuCrossSellGradientOrientation.TOP_RIGHT_BOTTOM_LEFT.ordinal()] = 6;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[MenuCrossSellGradientOrientation.BOTTOM_RIGHT_TOP_LEFT.ordinal()] = 7;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[MenuCrossSellGradientOrientation.BOTTOM_LEFT_TOP_RIGHT.ordinal()] = 8;
        } catch (NoSuchFieldError unused15) {
        }
        f75096c = iArr3;
    }
}
