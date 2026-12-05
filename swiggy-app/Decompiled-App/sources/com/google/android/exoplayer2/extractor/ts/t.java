package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.audio.h0;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17721a;
    public final h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17725f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17731l;

    public t(String str) {
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(4);
        this.f17721a = aVar;
        aVar.f15602a[0] = -1;
        this.b = new h0();
        this.f17731l = -9223372036854775807L;
        this.f17722c = str;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        this.f17725f = 0;
        this.f17726g = 0;
        this.f17728i = false;
        this.f17731l = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) {
        com.google.android.exoplayer2.util.c.j(this.f17723d);
        while (aVar.a() > 0) {
            int i2 = this.f17725f;
            com.bumptech.glide.util.a aVar2 = this.f17721a;
            if (i2 == 0) {
                byte[] bArr = aVar.f15602a;
                int i3 = aVar.b;
                int i4 = aVar.f15603c;
                while (true) {
                    if (i3 >= i4) {
                        aVar.A(i4);
                        break;
                    }
                    byte b = bArr[i3];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.f17728i && (b & 224) == 224;
                    this.f17728i = z;
                    if (z2) {
                        aVar.A(i3 + 1);
                        this.f17728i = false;
                        aVar2.f15602a[1] = bArr[i3];
                        this.f17726g = 2;
                        this.f17725f = 1;
                        break;
                    }
                    i3++;
                }
            } else if (i2 == 1) {
                int iMin = Math.min(aVar.a(), 4 - this.f17726g);
                aVar.c(this.f17726g, aVar2.f15602a, iMin);
                int i5 = this.f17726g + iMin;
                this.f17726g = i5;
                if (i5 >= 4) {
                    aVar2.A(0);
                    int iD = aVar2.d();
                    h0 h0Var = this.b;
                    if (h0Var.a(iD)) {
                        this.f17730k = h0Var.b;
                        if (!this.f17727h) {
                            long j2 = ((long) h0Var.f16982f) * Constants.Network.MAX_PAYLOAD_SIZE;
                            int i6 = h0Var.f16979c;
                            this.f17729j = j2 / ((long) i6);
                            n0 n0Var = new n0();
                            n0Var.f18058a = this.f17724e;
                            n0Var.f18067k = (String) h0Var.f16983g;
                            n0Var.f18068l = 4096;
                            n0Var.x = h0Var.f16980d;
                            n0Var.y = i6;
                            n0Var.f18059c = this.f17722c;
                            this.f17723d.b(new o0(n0Var));
                            this.f17727h = true;
                        }
                        aVar2.A(0);
                        this.f17723d.c(4, aVar2);
                        this.f17725f = 2;
                    } else {
                        this.f17726g = 0;
                        this.f17725f = 1;
                    }
                }
            } else {
                if (i2 != 2) {
                    kotlinx.io.a.z();
                    return;
                }
                int iMin2 = Math.min(aVar.a(), this.f17730k - this.f17726g);
                this.f17723d.c(iMin2, aVar);
                int i7 = this.f17726g + iMin2;
                this.f17726g = i7;
                int i8 = this.f17730k;
                if (i7 >= i8) {
                    long j3 = this.f17731l;
                    if (j3 != -9223372036854775807L) {
                        this.f17723d.e(j3, 1, i8, 0, null);
                        this.f17731l += this.f17729j;
                    }
                    this.f17726g = 0;
                    this.f17725f = 0;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        d0Var.a();
        d0Var.b();
        this.f17724e = (String) d0Var.f17581e;
        d0Var.b();
        this.f17723d = lVar.y(d0Var.f17579c, 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        if (j2 != -9223372036854775807L) {
            this.f17731l = j2;
        }
    }
}
