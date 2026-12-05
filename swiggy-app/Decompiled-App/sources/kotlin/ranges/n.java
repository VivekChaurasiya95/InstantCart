package kotlin.ranges;

import kotlin.collections.l0;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87495a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f87496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f87497d;

    public n(long j2, long j3, long j4) {
        this.f87495a = j4;
        this.b = j3;
        boolean z = false;
        if (j4 <= 0 ? j2 >= j3 : j2 <= j3) {
            z = true;
        }
        this.f87496c = z;
        this.f87497d = z ? j2 : j3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87496c;
    }

    @Override // kotlin.collections.l0
    public final long nextLong() {
        long j2 = this.f87497d;
        if (j2 != this.b) {
            this.f87497d = this.f87495a + j2;
            return j2;
        }
        if (this.f87496c) {
            this.f87496c = false;
            return j2;
        }
        retrofit2.b.a();
        return 0L;
    }
}
