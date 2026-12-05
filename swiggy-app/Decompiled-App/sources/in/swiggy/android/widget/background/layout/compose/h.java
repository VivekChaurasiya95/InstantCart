package in.swiggy.android.widget.background.layout.compose;

import in.swiggy.android.widget.background.layout.compose.kit.BackgroundLayoutGradientOrientation;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69011a;

    static {
        int[] iArr = new int[BackgroundLayoutGradientOrientation.values().length];
        try {
            iArr[BackgroundLayoutGradientOrientation.LeftToRight.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BackgroundLayoutGradientOrientation.RightToLeft.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BackgroundLayoutGradientOrientation.TopToBottom.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BackgroundLayoutGradientOrientation.BottomToTop.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[BackgroundLayoutGradientOrientation.BottomLeftToTopRight.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[BackgroundLayoutGradientOrientation.TopRightToBottomLeft.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[BackgroundLayoutGradientOrientation.TopLeftToBottomRight.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[BackgroundLayoutGradientOrientation.BottomRightToTopLeft.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f69011a = iArr;
    }
}
