package in.swiggy.android.widget.list.paging;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74664a;

    static {
        int[] iArr = new int[WidgetLoadType.values().length];
        try {
            iArr[WidgetLoadType.Refresh.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetLoadType.Append.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f74664a = iArr;
    }
}
