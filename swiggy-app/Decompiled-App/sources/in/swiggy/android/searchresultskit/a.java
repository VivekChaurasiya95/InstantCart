package in.swiggy.android.searchresultskit;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64142a;

    static {
        int[] iArr = new int[BackSource.values().length];
        try {
            iArr[BackSource.HardwareBack.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BackSource.ButtonClick.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BackSource.Overlay.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f64142a = iArr;
    }
}
