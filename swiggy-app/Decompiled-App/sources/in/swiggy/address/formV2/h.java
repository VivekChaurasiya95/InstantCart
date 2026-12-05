package in.swiggy.address.formV2;

import in.swiggy.address.formV2.data.ImageSourceType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27855a;

    static {
        int[] iArr = new int[ImageSourceType.values().length];
        try {
            iArr[ImageSourceType.CAMERA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ImageSourceType.GALLERY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f27855a = iArr;
    }
}
