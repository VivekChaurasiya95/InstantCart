package org.mobilenativefoundation.store.store5;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f90509h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f90510a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f90511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f90512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f90513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f90514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f90515g;

    static {
        kotlin.time.f.b.getClass();
        f90509h = kotlin.time.f.f87576c;
    }

    public e(long j2, long j3, long j4) {
        this.f90510a = j2;
        this.b = j3;
        this.f90511c = j4;
        kotlin.time.e eVar = kotlin.time.f.b;
        long j5 = f90509h;
        this.f90512d = !kotlin.time.f.d(j2, j5);
        this.f90513e = !kotlin.time.f.d(j3, j5);
        this.f90514f = j4 != -1;
        this.f90515g = false;
    }
}
