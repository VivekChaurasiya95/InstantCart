package in.swiggy.android.widget.horizontal.menu.item.compose;

import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.HorizontalMenuItemDietaryClassification;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73119a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f73120c;

    static {
        int[] iArr = new int[HorizontalMenuItemDietaryClassification.values().length];
        try {
            iArr[HorizontalMenuItemDietaryClassification.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HorizontalMenuItemDietaryClassification.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f73119a = iArr;
        int[] iArr2 = new int[LegacyRatingStarState.values().length];
        try {
            iArr2[LegacyRatingStarState.FILLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[LegacyRatingStarState.HALF.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[LegacyRatingStarState.EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[GradientDrawable.Orientation.values().length];
        try {
            iArr3[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[GradientDrawable.Orientation.TL_BR.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[GradientDrawable.Orientation.BR_TL.ordinal()] = 6;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[GradientDrawable.Orientation.BL_TR.ordinal()] = 7;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[GradientDrawable.Orientation.TR_BL.ordinal()] = 8;
        } catch (NoSuchFieldError unused13) {
        }
        f73120c = iArr3;
    }
}
