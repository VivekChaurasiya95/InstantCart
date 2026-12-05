package in.swiggy.android.widget.grid.dish.first.compose;

import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstGradientOrientation;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72105a;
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
        f72105a = iArr;
        int[] iArr2 = new int[GridDishFirstGradientOrientation.values().length];
        try {
            iArr2[GridDishFirstGradientOrientation.LEFT_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[GridDishFirstGradientOrientation.RIGHT_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[GridDishFirstGradientOrientation.TOP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[GridDishFirstGradientOrientation.BOTTOM_TOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
    }
}
