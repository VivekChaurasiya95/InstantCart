package androidx.compose.animation.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2758a;

    static {
        int[] iArr = new int[Ordering.values().length];
        try {
            iArr[Ordering.Together.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Ordering.Sequentially.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f2758a = iArr;
    }
}
