package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f17215a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17219f;

    public a(c cVar, long j2, long j3, long j4, long j5, long j6) {
        this.f17215a = cVar;
        this.b = j2;
        this.f17216c = j3;
        this.f17217d = j4;
        this.f17218e = j5;
        this.f17219f = j6;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        t tVar = new t(j2, b.a(this.f17215a.c(j2), 0L, this.f17216c, this.f17217d, this.f17218e, this.f17219f));
        return new r(tVar, tVar);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.b;
    }
}
