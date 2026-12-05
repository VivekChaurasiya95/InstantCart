package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71556a;

    static {
        int[] iArr = new int[DotState.values().length];
        try {
            iArr[DotState.ACTIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DotState.INACTIVE_MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DotState.INACTIVE_SMALL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f71556a = iArr;
    }
}
