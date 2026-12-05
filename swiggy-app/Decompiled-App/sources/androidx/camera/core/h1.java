package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h1 f1331d = new h1(0, false, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h1 f1332e = new h1(500, true, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h1 f1333f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1334a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1335c;

    static {
        new h1(100L, true, false);
        f1333f = new h1(0L, false, true);
    }

    public h1(long j2, boolean z, boolean z2) {
        this.b = z;
        this.f1334a = j2;
        if (z2) {
            in.swiggy.android.feature.logout.a.j(!z, "shouldRetry must be false when completeWithoutFailure is set to true");
        }
        this.f1335c = z2;
    }
}
