package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17543a;
    public final com.google.android.exoplayer2.extractor.x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o0 f17552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17554m;

    public b(String str, int i2) {
        this.f17543a = i2;
        switch (i2) {
            case 1:
                byte[] bArr = new byte[16];
                this.b = new com.google.android.exoplayer2.extractor.x(bArr, 16);
                this.f17544c = new com.bumptech.glide.util.a(bArr);
                this.f17548g = 0;
                this.f17549h = 0;
                this.f17550i = false;
                this.f17554m = -9223372036854775807L;
                this.f17545d = str;
                break;
            default:
                byte[] bArr2 = new byte[128];
                this.b = new com.google.android.exoplayer2.extractor.x(bArr2, 128);
                this.f17544c = new com.bumptech.glide.util.a(bArr2);
                this.f17548g = 0;
                this.f17554m = -9223372036854775807L;
                this.f17545d = str;
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        switch (this.f17543a) {
            case 0:
                this.f17548g = 0;
                this.f17549h = 0;
                this.f17550i = false;
                this.f17554m = -9223372036854775807L;
                break;
            default:
                this.f17548g = 0;
                this.f17549h = 0;
                this.f17550i = false;
                this.f17554m = -9223372036854775807L;
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) {
        long j2;
        int i2 = this.f17543a;
        String str = this.f17545d;
        com.google.android.exoplayer2.extractor.x xVar = this.b;
        long j3 = -9223372036854775807L;
        com.bumptech.glide.util.a aVar2 = this.f17544c;
        switch (i2) {
            case 0:
                com.google.android.exoplayer2.util.c.j(this.f17547f);
                while (aVar.a() > 0) {
                    int i3 = this.f17548g;
                    if (i3 == 0) {
                        while (aVar.a() > 0) {
                            if (this.f17550i) {
                                int iQ = aVar.q();
                                if (iQ == 119) {
                                    this.f17550i = false;
                                    this.f17548g = 1;
                                    byte[] bArr = aVar2.f15602a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f17549h = 2;
                                }
                                this.f17550i = iQ == 11;
                            } else {
                                this.f17550i = aVar.q() == 11;
                            }
                            break;
                        }
                    } else if (i3 == 1) {
                        byte[] bArr2 = aVar2.f15602a;
                        int iMin = Math.min(aVar.a(), 128 - this.f17549h);
                        aVar.c(this.f17549h, bArr2, iMin);
                        int i4 = this.f17549h + iMin;
                        this.f17549h = i4;
                        if (i4 == 128) {
                            xVar.o(0);
                            com.google.android.exoplayer2.audio.b bVarC = com.google.android.exoplayer2.audio.c.c(xVar);
                            String str2 = (String) bVarC.f16940e;
                            int i5 = bVarC.f16937a;
                            int i6 = bVarC.b;
                            o0 o0Var = this.f17552k;
                            if (o0Var == null || i6 != o0Var.y || i5 != o0Var.z || !com.google.android.exoplayer2.util.x.a(str2, o0Var.f18089l)) {
                                n0 n0Var = new n0();
                                n0Var.f18058a = this.f17546e;
                                n0Var.f18067k = str2;
                                n0Var.x = i6;
                                n0Var.y = i5;
                                n0Var.f18059c = str;
                                o0 o0Var2 = new o0(n0Var);
                                this.f17552k = o0Var2;
                                this.f17547f.b(o0Var2);
                            }
                            this.f17553l = bVarC.f16938c;
                            this.f17551j = (((long) bVarC.f16939d) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.f17552k.z);
                            aVar2.A(0);
                            this.f17547f.c(128, aVar2);
                            this.f17548g = 2;
                        }
                    } else if (i3 == 2) {
                        int iMin2 = Math.min(aVar.a(), this.f17553l - this.f17549h);
                        this.f17547f.c(iMin2, aVar);
                        int i7 = this.f17549h + iMin2;
                        this.f17549h = i7;
                        int i8 = this.f17553l;
                        if (i7 == i8) {
                            long j4 = this.f17554m;
                            if (j4 != -9223372036854775807L) {
                                this.f17547f.e(j4, 1, i8, 0, null);
                                this.f17554m += this.f17551j;
                            }
                            this.f17548g = 0;
                        }
                    }
                }
                break;
            default:
                com.google.android.exoplayer2.util.c.j(this.f17547f);
                while (aVar.a() > 0) {
                    int i9 = this.f17548g;
                    if (i9 == 0) {
                        j2 = j3;
                        while (aVar.a() > 0) {
                            if (this.f17550i) {
                                int iQ2 = aVar.q();
                                this.f17550i = iQ2 == 172;
                                if (iQ2 == 64 || iQ2 == 65) {
                                    boolean z = iQ2 == 65;
                                    this.f17548g = 1;
                                    byte[] bArr3 = aVar2.f15602a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (z ? 65 : 64);
                                    this.f17549h = 2;
                                }
                            } else {
                                this.f17550i = aVar.q() == 172;
                            }
                        }
                    } else if (i9 == 1) {
                        byte[] bArr4 = aVar2.f15602a;
                        int iMin3 = Math.min(aVar.a(), 16 - this.f17549h);
                        aVar.c(this.f17549h, bArr4, iMin3);
                        int i10 = this.f17549h + iMin3;
                        this.f17549h = i10;
                        if (i10 == 16) {
                            xVar.o(0);
                            com.google.android.exoplayer2.audio.d dVarE = com.google.android.exoplayer2.audio.a.e(xVar);
                            int i11 = dVarE.f16956a;
                            o0 o0Var3 = this.f17552k;
                            j2 = j3;
                            if (o0Var3 == null || 2 != o0Var3.y || i11 != o0Var3.z || !"audio/ac4".equals(o0Var3.f18089l)) {
                                n0 n0Var2 = new n0();
                                n0Var2.f18058a = this.f17546e;
                                n0Var2.f18067k = "audio/ac4";
                                n0Var2.x = 2;
                                n0Var2.y = i11;
                                n0Var2.f18059c = str;
                                o0 o0Var4 = new o0(n0Var2);
                                this.f17552k = o0Var4;
                                this.f17547f.b(o0Var4);
                            }
                            this.f17553l = dVarE.b;
                            this.f17551j = (((long) dVarE.f16957c) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.f17552k.z);
                            aVar2.A(0);
                            this.f17547f.c(16, aVar2);
                            this.f17548g = 2;
                        }
                    } else if (i9 == 2) {
                        int iMin4 = Math.min(aVar.a(), this.f17553l - this.f17549h);
                        this.f17547f.c(iMin4, aVar);
                        int i12 = this.f17549h + iMin4;
                        this.f17549h = i12;
                        int i13 = this.f17553l;
                        if (i12 == i13) {
                            long j5 = this.f17554m;
                            if (j5 != j3) {
                                this.f17547f.e(j5, 1, i13, 0, null);
                                this.f17554m += this.f17551j;
                            }
                            this.f17548g = 0;
                        }
                    }
                    j3 = j2;
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        switch (this.f17543a) {
            case 0:
                d0Var.a();
                d0Var.b();
                this.f17546e = (String) d0Var.f17581e;
                d0Var.b();
                this.f17547f = lVar.y(d0Var.f17579c, 1);
                break;
            default:
                d0Var.a();
                d0Var.b();
                this.f17546e = (String) d0Var.f17581e;
                d0Var.b();
                this.f17547f = lVar.y(d0Var.f17579c, 1);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
        int i2 = this.f17543a;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        switch (this.f17543a) {
            case 0:
                if (j2 != -9223372036854775807L) {
                    this.f17554m = j2;
                }
                break;
            default:
                if (j2 != -9223372036854775807L) {
                    this.f17554m = j2;
                }
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }
}
