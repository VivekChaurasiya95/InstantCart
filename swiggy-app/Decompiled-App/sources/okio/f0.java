package okio;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedSource f88828a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f88829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f88830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f88831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f88832f;

    public f0(BufferedSource bufferedSource) {
        this.f88828a = bufferedSource;
        f fVarC = bufferedSource.c();
        this.b = fVarC;
        l0 l0Var = fVarC.f88827a;
        this.f88829c = l0Var;
        this.f88830d = l0Var != null ? l0Var.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f88831e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // okio.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long read(f fVar, long j2) {
        l0 l0Var;
        fVar.getClass();
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return 0L;
        }
        if (this.f88831e) {
            defpackage.e.f("closed");
            return 0L;
        }
        l0 l0Var2 = this.f88829c;
        f fVar2 = this.b;
        if (l0Var2 != null) {
            l0 l0Var3 = fVar2.f88827a;
            if (l0Var2 == l0Var3) {
                int i2 = this.f88830d;
                l0Var3.getClass();
            }
            defpackage.e.f("Peek source is invalid because upstream source was used");
            return 0L;
        }
        if (j2 == 0) {
            return 0L;
        }
        if (!this.f88828a.request(this.f88832f + 1)) {
            return -1L;
        }
        if (this.f88829c == null && (l0Var = fVar2.f88827a) != null) {
            this.f88829c = l0Var;
            this.f88830d = l0Var.b;
        }
        long jMin = Math.min(j2, fVar2.b - this.f88832f);
        this.b.k(fVar, this.f88832f, jMin);
        this.f88832f += jMin;
        return jMin;
    }

    @Override // okio.p0
    public final s0 timeout() {
        return this.f88828a.timeout();
    }
}
