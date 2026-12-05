package in.swiggy.android.widget.horizontal.menu.item.v2.compose;

import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2DietaryClassification;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.HorizontalMenuItemV2ExtraOfferStyle;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73251a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f73252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f73253d;

    static {
        int[] iArr = new int[HorizontalMenuItemV2DietaryClassification.values().length];
        try {
            iArr[HorizontalMenuItemV2DietaryClassification.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HorizontalMenuItemV2DietaryClassification.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f73251a = iArr;
        int[] iArr2 = new int[HorizontalMenuItemV2ExtraOfferStyle.values().length];
        try {
            iArr2[HorizontalMenuItemV2ExtraOfferStyle.STANDARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[HorizontalMenuItemV2ExtraOfferStyle.ONE_BLACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[LegacyRatingStarState.values().length];
        try {
            iArr3[LegacyRatingStarState.FILLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[LegacyRatingStarState.HALF.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[LegacyRatingStarState.EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        f73252c = iArr3;
        int[] iArr4 = new int[GradientDrawable.Orientation.values().length];
        try {
            iArr4[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr4[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr4[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr4[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[GradientDrawable.Orientation.TL_BR.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[GradientDrawable.Orientation.BR_TL.ordinal()] = 6;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[GradientDrawable.Orientation.BL_TR.ordinal()] = 7;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr4[GradientDrawable.Orientation.TR_BL.ordinal()] = 8;
        } catch (NoSuchFieldError unused15) {
        }
        f73253d = iArr4;
    }
}
