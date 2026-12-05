package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17774a = new byte[10];
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17779g;

    public final void a(v vVar, u uVar) {
        if (this.f17775c > 0) {
            vVar.e(this.f17776d, this.f17777e, this.f17778f, this.f17779g, uVar);
            this.f17775c = 0;
        }
    }

    public final void b(v vVar, long j2, int i2, int i3, int i4, u uVar) {
        if (!(this.f17779g <= i3 + i4)) {
            defpackage.e.f("TrueHD chunk samples must be contiguous in the sample queue.");
            return;
        }
        if (this.b) {
            int i5 = this.f17775c;
            int i6 = i5 + 1;
            this.f17775c = i6;
            if (i5 == 0) {
                this.f17776d = j2;
                this.f17777e = i2;
                this.f17778f = 0;
            }
            this.f17778f += i3;
            this.f17779g = i4;
            if (i6 >= 16) {
                a(vVar, uVar);
            }
        }
    }

    public final void c(k kVar) {
        if (this.b) {
            return;
        }
        int i2 = 0;
        byte[] bArr = this.f17774a;
        kVar.n(0, bArr, 10);
        kVar.l();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i2 = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i2 == 0) {
            return;
        }
        this.b = true;
    }
}
