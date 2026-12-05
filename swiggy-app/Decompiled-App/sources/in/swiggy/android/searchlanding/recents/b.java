package in.swiggy.android.searchlanding.recents;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63733a;

    static {
        int[] iArr = new int[RecentsHeaderViewModel$HeaderType.values().length];
        try {
            iArr[RecentsHeaderViewModel$HeaderType.SHOW_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RecentsHeaderViewModel$HeaderType.SHOW_LESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RecentsHeaderViewModel$HeaderType.EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f63733a = iArr;
    }
}
