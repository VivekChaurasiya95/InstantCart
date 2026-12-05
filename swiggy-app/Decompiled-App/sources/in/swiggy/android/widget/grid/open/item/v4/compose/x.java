package in.swiggy.android.widget.grid.open.item.v4.compose;

import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4Classifier;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4GradientDirection;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72820a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[OpenItemV4GradientDirection.values().length];
        try {
            iArr[OpenItemV4GradientDirection.TOP_BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OpenItemV4GradientDirection.BOTTOM_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OpenItemV4GradientDirection.LEFT_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[OpenItemV4GradientDirection.RIGHT_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[OpenItemV4GradientDirection.TOP_LEFT_BOTTOM_RIGHT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[OpenItemV4GradientDirection.BOTTOM_RIGHT_TOP_LEFT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[OpenItemV4GradientDirection.BOTTOM_LEFT_TOP_RIGHT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[OpenItemV4GradientDirection.TOP_RIGHT_BOTTOM_LEFT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f72820a = iArr;
        int[] iArr2 = new int[OpenItemV4Classifier.values().length];
        try {
            iArr2[OpenItemV4Classifier.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[OpenItemV4Classifier.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[OpenItemV4Classifier.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
    }
}
