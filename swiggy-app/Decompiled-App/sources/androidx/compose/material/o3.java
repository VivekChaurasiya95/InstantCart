package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5802a;

    static {
        int[] iArr = new int[SnackbarDuration.values().length];
        try {
            iArr[SnackbarDuration.Indefinite.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SnackbarDuration.Long.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SnackbarDuration.Short.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f5802a = iArr;
    }
}
