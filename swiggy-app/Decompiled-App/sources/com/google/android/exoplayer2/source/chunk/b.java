package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18193a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f18194c;

    public b(long j2, long j3) {
        this.f18193a = j2;
        this.b = j3;
        this.f18194c = j2 - 1;
    }

    public final void a() {
        long j2 = this.f18194c;
        if (j2 < this.f18193a || j2 > this.b) {
            retrofit2.b.a();
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public final boolean next() {
        long j2 = this.f18194c + 1;
        this.f18194c = j2;
        return !(j2 > this.b);
    }
}
