package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.util.Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements h {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17596d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o0 f17601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17602j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17594a = new com.bumptech.glide.util.a(new byte[18]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17597e = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17603k = -9223372036854775807L;

    public f(String str) {
        this.b = str;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        this.f17597e = 0;
        this.f17598f = 0;
        this.f17599g = 0;
        this.f17603k = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x022f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0237  */
    /* JADX WARN: Code duplicated, block: B:70:0x023a  */
    /* JADX WARN: Code duplicated, block: B:72:0x023e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0254  */
    /* JADX WARN: Code duplicated, block: B:76:0x0265  */
    /* JADX WARN: Code duplicated, block: B:77:0x0271  */
    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) {
        int i2;
        int i3;
        int i4;
        byte b;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2;
        int i9;
        byte b3;
        int i10;
        com.google.android.exoplayer2.extractor.x xVar;
        byte[] bArr;
        com.google.android.exoplayer2.util.c.j(this.f17596d);
        while (aVar.a() > 0) {
            int i11 = this.f17597e;
            int i12 = 8;
            int i13 = 2;
            com.bumptech.glide.util.a aVar2 = this.f17594a;
            if (i11 == 0) {
                while (aVar.a() > 0) {
                    int i14 = this.f17599g << 8;
                    this.f17599g = i14;
                    int iQ = i14 | aVar.q();
                    this.f17599g = iQ;
                    if (iQ == 2147385345 || iQ == -25230976 || iQ == 536864768 || iQ == -14745368) {
                        byte[] bArr2 = aVar2.f15602a;
                        bArr2[0] = (byte) ((iQ >> 24) & 255);
                        bArr2[1] = (byte) ((iQ >> 16) & 255);
                        bArr2[2] = (byte) ((iQ >> 8) & 255);
                        bArr2[3] = (byte) (iQ & 255);
                        this.f17598f = 4;
                        this.f17599g = 0;
                        this.f17597e = 1;
                        break;
                    }
                }
            } else if (i11 == 1) {
                byte[] bArr3 = aVar2.f15602a;
                int iMin = Math.min(aVar.a(), 18 - this.f17598f);
                aVar.c(this.f17598f, bArr3, iMin);
                int i15 = this.f17598f + iMin;
                this.f17598f = i15;
                if (i15 == 18) {
                    byte[] bArr4 = aVar2.f15602a;
                    if (this.f17601i == null) {
                        String str = this.f17595c;
                        i3 = 0;
                        if (bArr4[0] == 127) {
                            xVar = new com.google.android.exoplayer2.extractor.x(bArr4, bArr4.length);
                            i2 = 8;
                            i10 = 2;
                        } else {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length);
                            byte b4 = bArrCopyOf[0];
                            if (b4 == -2 || b4 == -1) {
                                for (int i16 = 0; i16 < bArrCopyOf.length - 1; i16 += 2) {
                                    byte b5 = bArrCopyOf[i16];
                                    int i17 = i16 + 1;
                                    bArrCopyOf[i16] = bArrCopyOf[i17];
                                    bArrCopyOf[i17] = b5;
                                }
                            }
                            com.google.android.exoplayer2.extractor.x xVar2 = new com.google.android.exoplayer2.extractor.x(bArrCopyOf, bArrCopyOf.length);
                            if (bArrCopyOf[0] == 31) {
                                com.google.android.exoplayer2.extractor.x xVar3 = new com.google.android.exoplayer2.extractor.x(bArrCopyOf, bArrCopyOf.length);
                                while (xVar3.b() >= 16) {
                                    xVar3.r(i13);
                                    int i18 = xVar3.i(14) & 16383;
                                    int iMin2 = Math.min(8 - xVar2.f17810c, 14);
                                    int i19 = i13;
                                    int i20 = xVar2.f17810c;
                                    int i21 = (8 - i20) - iMin2;
                                    byte[] bArr5 = xVar2.f17811d;
                                    int i22 = xVar2.b;
                                    byte b6 = (byte) (bArr5[i22] & ((65280 >> i20) | ((1 << i21) - 1)));
                                    bArr5[i22] = b6;
                                    int i23 = 14 - iMin2;
                                    bArr5[i22] = (byte) (b6 | ((i18 >>> i23) << i21));
                                    int i24 = i22 + 1;
                                    while (true) {
                                        bArr = xVar2.f17811d;
                                        if (i23 > i12) {
                                            bArr[i24] = (byte) (i18 >>> (i23 - 8));
                                            i23 -= 8;
                                            i24++;
                                            i12 = i12;
                                        }
                                    }
                                    int i25 = i12;
                                    int i26 = 8 - i23;
                                    byte b7 = (byte) (bArr[i24] & ((1 << i26) - 1));
                                    bArr[i24] = b7;
                                    bArr[i24] = (byte) (((i18 & ((1 << i23) - 1)) << i26) | b7);
                                    xVar2.r(14);
                                    xVar2.a();
                                    i13 = i19;
                                    i12 = i25;
                                }
                            }
                            i2 = i12;
                            i10 = i13;
                            xVar2.n(bArrCopyOf.length, bArrCopyOf);
                            xVar = xVar2;
                        }
                        xVar.r(60);
                        int i27 = com.google.android.exoplayer2.audio.a.f16933d[xVar.i(6)];
                        int i28 = com.google.android.exoplayer2.audio.a.f16934e[xVar.i(4)];
                        int i29 = xVar.i(5);
                        int i30 = i29 >= 29 ? -1 : (com.google.android.exoplayer2.audio.a.f16935f[i29] * 1000) / 2;
                        xVar.r(10);
                        int i31 = i27 + (xVar.i(i10) > 0 ? 1 : 0);
                        n0 n0Var = new n0();
                        n0Var.f18058a = str;
                        n0Var.f18067k = "audio/vnd.dts";
                        n0Var.f18062f = i30;
                        n0Var.x = i31;
                        n0Var.y = i28;
                        n0Var.n = null;
                        n0Var.f18059c = this.b;
                        o0 o0Var = new o0(n0Var);
                        this.f17601i = o0Var;
                        this.f17596d.b(o0Var);
                    } else {
                        i2 = 8;
                        i3 = 0;
                    }
                    byte b8 = bArr4[i3];
                    if (b8 != -2) {
                        if (b8 == -1) {
                            i9 = ((bArr4[7] & 3) << 12) | ((bArr4[6] & 255) << 4);
                            b3 = bArr4[9];
                        } else if (b8 != 31) {
                            i4 = ((bArr4[5] & 3) << 12) | ((bArr4[6] & 255) << 4);
                            b = bArr4[7];
                        } else {
                            i9 = ((bArr4[6] & 3) << 12) | ((bArr4[7] & 255) << 4);
                            b3 = bArr4[i2];
                        }
                        i6 = (i9 | ((b3 & 60) >> 2)) + 1;
                        i5 = 1;
                        if (i5 != 0) {
                            i6 = (i6 * 16) / 14;
                        }
                        this.f17602j = i6;
                        if (b8 != -2) {
                            if (b8 != -1) {
                                i7 = (bArr4[4] & 7) << 4;
                                b2 = bArr4[7];
                            } else if (b8 != 31) {
                                i7 = (bArr4[4] & 1) << 6;
                                i8 = bArr4[5] & 252;
                            } else {
                                i7 = (bArr4[5] & 7) << 4;
                                b2 = bArr4[6];
                            }
                            i8 = b2 & 60;
                        } else {
                            i7 = (bArr4[5] & 1) << 6;
                            i8 = bArr4[4] & 252;
                        }
                        this.f17600h = (int) ((((long) ((((i8 >> 2) | i7) + 1) * 32)) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.f17601i.z));
                        aVar2.A(i3);
                        this.f17596d.c(18, aVar2);
                        this.f17597e = 2;
                    } else {
                        i4 = ((bArr4[4] & 3) << 12) | ((bArr4[7] & 255) << 4);
                        b = bArr4[6];
                    }
                    i6 = (i4 | ((b & 240) >> 4)) + 1;
                    i5 = i3;
                    if (i5 != 0) {
                        i6 = (i6 * 16) / 14;
                    }
                    this.f17602j = i6;
                    if (b8 != -2) {
                        if (b8 != -1) {
                            i7 = (bArr4[4] & 7) << 4;
                            b2 = bArr4[7];
                        } else if (b8 != 31) {
                            i7 = (bArr4[4] & 1) << 6;
                            i8 = bArr4[5] & 252;
                        } else {
                            i7 = (bArr4[5] & 7) << 4;
                            b2 = bArr4[6];
                        }
                        i8 = b2 & 60;
                    } else {
                        i7 = (bArr4[5] & 1) << 6;
                        i8 = bArr4[4] & 252;
                    }
                    this.f17600h = (int) ((((long) ((((i8 >> 2) | i7) + 1) * 32)) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.f17601i.z));
                    aVar2.A(i3);
                    this.f17596d.c(18, aVar2);
                    this.f17597e = 2;
                }
            } else {
                if (i11 != 2) {
                    kotlinx.io.a.z();
                    return;
                }
                int iMin3 = Math.min(aVar.a(), this.f17602j - this.f17598f);
                this.f17596d.c(iMin3, aVar);
                int i32 = this.f17598f + iMin3;
                this.f17598f = i32;
                int i33 = this.f17602j;
                if (i32 == i33) {
                    long j2 = this.f17603k;
                    if (j2 != -9223372036854775807L) {
                        this.f17596d.e(j2, 1, i33, 0, null);
                        this.f17603k += this.f17600h;
                    }
                    this.f17597e = 0;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        d0Var.a();
        d0Var.b();
        this.f17595c = (String) d0Var.f17581e;
        d0Var.b();
        this.f17596d = lVar.y(d0Var.f17579c, 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        if (j2 != -9223372036854775807L) {
            this.f17603k = j2;
        }
    }
}
