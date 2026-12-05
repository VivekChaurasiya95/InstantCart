package in.swiggy.android.widget.grid.dish.first.compose;

import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72338a;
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
        f72338a = iArr;
        int[] iArr2 = new int[GradientDrawable.Orientation.values().length];
        try {
            iArr2[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[GradientDrawable.Orientation.TL_BR.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[GradientDrawable.Orientation.BR_TL.ordinal()] = 6;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[GradientDrawable.Orientation.BL_TR.ordinal()] = 7;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[GradientDrawable.Orientation.TR_BL.ordinal()] = 8;
        } catch (NoSuchFieldError unused12) {
        }
        b = iArr2;
    }
}
