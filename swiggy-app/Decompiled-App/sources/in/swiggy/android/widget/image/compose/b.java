package in.swiggy.android.widget.image.compose;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73531a;

    static {
        int[] iArr = new int[ImageScaleType.values().length];
        try {
            iArr[ImageScaleType.Fill.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ImageScaleType.Fit.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ImageScaleType.CenterCrop.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ImageScaleType.CenterInside.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f73531a = iArr;
    }
}
