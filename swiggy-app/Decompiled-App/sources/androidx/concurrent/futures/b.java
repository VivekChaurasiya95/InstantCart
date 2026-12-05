package androidx.concurrent.futures;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f8866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f8867d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8868a;
    public final Throwable b;

    static {
        if (i.GENERATE_CANCELLATION_CAUSES) {
            f8867d = null;
            f8866c = null;
        } else {
            f8867d = new b(false, null);
            f8866c = new b(true, null);
        }
    }

    public b(boolean z, Throwable th) {
        this.f8868a = z;
        this.b = th;
    }
}
