package com.google.android.exoplayer2.source.dash;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.google.android.exoplayer2.source.chunk.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18301d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f18302e;

    public j(com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar, int i2) {
        super(i2, bVar.f18878k - 1);
        this.f18302e = bVar;
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public final long j() {
        int i2 = this.f18301d;
        Object obj = this.f18302e;
        switch (i2) {
            case 0:
                a();
                return ((i) obj).d(this.f18194c);
            default:
                a();
                return ((com.google.android.exoplayer2.source.smoothstreaming.manifest.b) obj).o[(int) this.f18194c];
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public final long l() {
        int i2 = this.f18301d;
        Object obj = this.f18302e;
        switch (i2) {
            case 0:
                a();
                return ((i) obj).c(this.f18194c);
            default:
                return ((com.google.android.exoplayer2.source.smoothstreaming.manifest.b) obj).b((int) this.f18194c) + j();
        }
    }

    public j(i iVar, long j2, long j3) {
        super(j2, j3);
        this.f18302e = iVar;
    }
}
