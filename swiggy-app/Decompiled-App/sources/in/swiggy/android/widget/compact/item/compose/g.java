package in.swiggy.android.widget.compact.item.compose;

import in.swiggy.android.widget.compact.item.compose.kit.CompactItemDietaryClassification;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemRatingGradientDirection;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69696a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[CompactItemDietaryClassification.values().length];
        try {
            iArr[CompactItemDietaryClassification.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CompactItemDietaryClassification.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f69696a = iArr;
        int[] iArr2 = new int[CompactItemRatingGradientDirection.values().length];
        try {
            iArr2[CompactItemRatingGradientDirection.TOP_TO_BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[CompactItemRatingGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[CompactItemRatingGradientDirection.RIGHT_TO_LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[CompactItemRatingGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[CompactItemRatingGradientDirection.BOTTOM_TO_TOP.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[CompactItemRatingGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[CompactItemRatingGradientDirection.LEFT_TO_RIGHT.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[CompactItemRatingGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT.ordinal()] = 8;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
    }
}
