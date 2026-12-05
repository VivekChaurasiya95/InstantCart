package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17747a;
    public final com.google.android.exoplayer2.util.w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17754i;

    public w(int i2) {
        this.f17747a = i2;
        switch (i2) {
            case 1:
                this.b = new com.google.android.exoplayer2.util.w(0L);
                this.f17752g = -9223372036854775807L;
                this.f17753h = -9223372036854775807L;
                this.f17754i = -9223372036854775807L;
                this.f17748c = new com.bumptech.glide.util.a();
                break;
            default:
                this.b = new com.google.android.exoplayer2.util.w(0L);
                this.f17752g = -9223372036854775807L;
                this.f17753h = -9223372036854775807L;
                this.f17754i = -9223372036854775807L;
                this.f17748c = new com.bumptech.glide.util.a();
                break;
        }
    }

    public static int b(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static long c(com.bumptech.glide.util.a aVar) {
        int i2 = aVar.b;
        if (aVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        aVar.c(0, bArr, 9);
        aVar.A(i2);
        byte b = bArr[0];
        if ((b & 196) == 68) {
            byte b2 = bArr[2];
            if ((b2 & 4) == 4) {
                byte b3 = bArr[4];
                if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j2 = b;
                    long j3 = b2;
                    return ((j3 & 3) << 13) | ((j2 & 3) << 28) | (((56 & j2) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j3 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(com.google.android.exoplayer2.extractor.k kVar) {
        int i2 = this.f17747a;
        com.bumptech.glide.util.a aVar = this.f17748c;
        switch (i2) {
            case 0:
                byte[] bArr = com.google.android.exoplayer2.util.x.f19763f;
                aVar.getClass();
                aVar.y(bArr.length, bArr);
                this.f17749d = true;
                kVar.l();
                break;
            default:
                byte[] bArr2 = com.google.android.exoplayer2.util.x.f19763f;
                aVar.getClass();
                aVar.y(bArr2.length, bArr2);
                this.f17749d = true;
                kVar.l();
                break;
        }
    }
}
