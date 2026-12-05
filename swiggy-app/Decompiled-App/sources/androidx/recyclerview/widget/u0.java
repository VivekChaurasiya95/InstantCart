package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11565a;

    static {
        int[] iArr = new int[RecyclerView$Adapter$StateRestorationPolicy.values().length];
        f11565a = iArr;
        try {
            iArr[RecyclerView$Adapter$StateRestorationPolicy.PREVENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f11565a[RecyclerView$Adapter$StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
