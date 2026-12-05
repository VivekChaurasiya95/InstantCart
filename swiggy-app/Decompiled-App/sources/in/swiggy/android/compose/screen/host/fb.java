package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34925a;

    static {
        int[] iArr = new int[MenuFilterResultsAnimation.values().length];
        try {
            iArr[MenuFilterResultsAnimation.HOLD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuFilterResultsAnimation.RESULTS_READY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuFilterResultsAnimation.RELEASE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f34925a = iArr;
    }
}
