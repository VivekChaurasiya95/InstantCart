package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.v f17631a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17637h;

    public l(com.google.android.exoplayer2.extractor.v vVar) {
        this.f17631a = vVar;
    }

    public final void a(int i2, byte[] bArr, int i3) {
        if (this.f17632c) {
            int i4 = this.f17635f;
            int i5 = (i2 + 1) - i4;
            if (i5 >= i3) {
                this.f17635f = (i3 - i2) + i4;
            } else {
                this.f17633d = ((bArr[i5] & 192) >> 6) == 0;
                this.f17632c = false;
            }
        }
    }
}
