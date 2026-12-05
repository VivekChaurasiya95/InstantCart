package in.swiggy.android.widget.grid.dish.first.compose;

import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstMenuTagLocalAsset;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72079a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f72080c;

    static {
        int[] iArr = new int[GridDishFirstMenuTagLocalAsset.values().length];
        try {
            iArr[GridDishFirstMenuTagLocalAsset.BESTSELLER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GridDishFirstMenuTagLocalAsset.B1G1.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GridDishFirstMenuTagLocalAsset.B2G1.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f72079a = iArr;
        int[] iArr2 = new int[GridDishFirstDietaryType.values().length];
        try {
            iArr2[GridDishFirstDietaryType.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[GridDishFirstDietaryType.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[GridDishFirstDietaryType.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[GridDishFirstDietaryType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
        int[] iArr3 = new int[GradientDrawable.Orientation.values().length];
        try {
            iArr3[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[GradientDrawable.Orientation.TL_BR.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[GradientDrawable.Orientation.BR_TL.ordinal()] = 6;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[GradientDrawable.Orientation.BL_TR.ordinal()] = 7;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[GradientDrawable.Orientation.TR_BL.ordinal()] = 8;
        } catch (NoSuchFieldError unused15) {
        }
        f72080c = iArr3;
    }
}
