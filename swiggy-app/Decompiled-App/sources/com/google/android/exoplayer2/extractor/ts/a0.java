package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f17538a;
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17542f;

    public a0(z zVar) {
        this.f17538a = zVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.e0
    public final void a(com.google.android.exoplayer2.util.w wVar, com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        this.f17538a.a(wVar, lVar, d0Var);
        this.f17542f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.e0
    public final void b() {
        this.f17542f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.e0
    public final void c(int i2, com.bumptech.glide.util.a aVar) {
        boolean z = (i2 & 1) != 0;
        int iQ = z ? aVar.b + aVar.q() : -1;
        if (this.f17542f) {
            if (!z) {
                return;
            }
            this.f17542f = false;
            aVar.A(iQ);
            this.f17540d = 0;
        }
        while (aVar.a() > 0) {
            int i3 = this.f17540d;
            com.bumptech.glide.util.a aVar2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int iQ2 = aVar.q();
                    aVar.A(aVar.b - 1);
                    if (iQ2 == 255) {
                        this.f17542f = true;
                        return;
                    }
                }
                int iMin = Math.min(aVar.a(), 3 - this.f17540d);
                aVar.c(this.f17540d, aVar2.f15602a, iMin);
                int i4 = this.f17540d + iMin;
                this.f17540d = i4;
                if (i4 == 3) {
                    aVar2.A(0);
                    aVar2.z(3);
                    aVar2.B(1);
                    int iQ3 = aVar2.q();
                    int iQ4 = aVar2.q();
                    this.f17541e = (iQ3 & 128) != 0;
                    int i5 = (((iQ3 & 15) << 8) | iQ4) + 3;
                    this.f17539c = i5;
                    byte[] bArr = aVar2.f15602a;
                    if (bArr.length < i5) {
                        aVar2.b(Math.min(4098, Math.max(i5, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(aVar.a(), this.f17539c - this.f17540d);
                aVar.c(this.f17540d, aVar2.f15602a, iMin2);
                int i6 = this.f17540d + iMin2;
                this.f17540d = i6;
                int i7 = this.f17539c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.f17541e) {
                        byte[] bArr2 = aVar2.f15602a;
                        int i8 = -1;
                        for (int i9 = 0; i9 < i7; i9++) {
                            i8 = com.google.android.exoplayer2.util.x.n[((i8 >>> 24) ^ (bArr2[i9] & 255)) & 255] ^ (i8 << 8);
                        }
                        int i10 = com.google.android.exoplayer2.util.x.f19759a;
                        if (i8 != 0) {
                            this.f17542f = true;
                            return;
                        }
                        aVar2.z(this.f17539c - 4);
                    } else {
                        aVar2.z(i7);
                    }
                    aVar2.A(0);
                    this.f17538a.d(aVar2);
                    this.f17540d = 0;
                }
            }
        }
    }
}
