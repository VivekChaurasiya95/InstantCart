package in.swiggy.android.dls.titleBar.delegate;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45291a;

    static {
        int[] iArr = new int[ReverseScrollSignal.values().length];
        try {
            iArr[ReverseScrollSignal.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ReverseScrollSignal.DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ReverseScrollSignal.UP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f45291a = iArr;
    }
}
