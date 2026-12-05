package androidx.work.impl.utils.futures;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12736c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f12737a;

    static {
        if (g.f12749d) {
            f12736c = null;
            b = null;
        } else {
            f12736c = new a(false, null);
            b = new a(true, null);
        }
    }

    public a(boolean z, Throwable th) {
        this.f12737a = th;
    }
}
