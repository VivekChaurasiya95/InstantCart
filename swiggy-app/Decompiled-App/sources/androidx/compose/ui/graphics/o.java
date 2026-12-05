package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7198a;

    static {
        int[] iArr = new int[Path$Direction.values().length];
        try {
            iArr[Path$Direction.CounterClockwise.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Path$Direction.Clockwise.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f7198a = iArr;
    }
}
