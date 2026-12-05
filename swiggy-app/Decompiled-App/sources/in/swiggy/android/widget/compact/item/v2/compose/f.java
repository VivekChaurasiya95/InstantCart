package in.swiggy.android.widget.compact.item.v2.compose;

import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2DietaryClassification;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2RatingGradientDirection;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69747a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[CompactItemV2DietaryClassification.values().length];
        try {
            iArr[CompactItemV2DietaryClassification.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CompactItemV2DietaryClassification.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f69747a = iArr;
        int[] iArr2 = new int[CompactItemV2RatingGradientDirection.values().length];
        try {
            iArr2[CompactItemV2RatingGradientDirection.TOP_TO_BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[CompactItemV2RatingGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[CompactItemV2RatingGradientDirection.RIGHT_TO_LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[CompactItemV2RatingGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[CompactItemV2RatingGradientDirection.BOTTOM_TO_TOP.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[CompactItemV2RatingGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[CompactItemV2RatingGradientDirection.LEFT_TO_RIGHT.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[CompactItemV2RatingGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT.ordinal()] = 8;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
    }
}
