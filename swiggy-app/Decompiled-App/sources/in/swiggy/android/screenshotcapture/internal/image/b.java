package in.swiggy.android.screenshotcapture.internal.image;

import in.swiggy.android.screenshotcapture.kit.ImageFormat;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63104a;

    static {
        int[] iArr = new int[ImageFormat.values().length];
        try {
            iArr[ImageFormat.JPEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ImageFormat.WEBP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f63104a = iArr;
    }
}
