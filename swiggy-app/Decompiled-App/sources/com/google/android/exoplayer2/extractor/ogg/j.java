package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.h0;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.extractor.y;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends i {
    public androidx.camera.camera2.internal.concurrent.a n;
    public int o;
    public boolean p;
    public h0 q;
    public com.airbnb.lottie.network.d r;

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final void a(long j2) {
        this.f17514g = j2;
        this.p = j2 != 0;
        h0 h0Var = this.q;
        this.o = h0Var != null ? h0Var.f16981e : 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final long b(com.bumptech.glide.util.a aVar) {
        byte b = aVar.f15602a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        androidx.camera.camera2.internal.concurrent.a aVar2 = this.n;
        com.google.android.exoplayer2.util.c.j(aVar2);
        boolean z = ((androidx.camera.camera2.internal.compat.workaround.f[]) aVar2.f1044f)[(b >> 1) & (255 >>> (8 - aVar2.b))].f1037a;
        h0 h0Var = (h0) aVar2.f1041c;
        int i2 = !z ? h0Var.f16981e : h0Var.f16982f;
        long j2 = this.p ? (this.o + i2) / 4 : 0;
        byte[] bArr = aVar.f15602a;
        int length = bArr.length;
        int i3 = aVar.f15603c + 4;
        if (length < i3) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
            aVar.y(bArrCopyOf.length, bArrCopyOf);
        } else {
            aVar.z(i3);
        }
        byte[] bArr2 = aVar.f15602a;
        int i4 = aVar.f15603c;
        bArr2[i4 - 4] = (byte) (j2 & 255);
        bArr2[i4 - 3] = (byte) ((j2 >>> 8) & 255);
        bArr2[i4 - 2] = (byte) ((j2 >>> 16) & 255);
        bArr2[i4 - 1] = (byte) ((j2 >>> 24) & 255);
        this.p = true;
        this.o = i2;
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x040c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:175:0x040f  */
    /* JADX WARN: Type inference failed for: r1v43, types: [byte[], java.io.Serializable] */
    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final boolean c(com.bumptech.glide.util.a aVar, long j2, com.google.net.cronet.okhttptransport.b bVar) throws ParserException {
        androidx.camera.camera2.internal.concurrent.a aVar2;
        int i2;
        int i3;
        if (this.n != null) {
            ((o0) bVar.f23455a).getClass();
            return false;
        }
        h0 h0Var = this.q;
        int i4 = 1;
        if (h0Var != null) {
            com.airbnb.lottie.network.d dVar = this.r;
            if (dVar == null) {
                this.r = y.b(aVar, true, true);
            } else {
                int i5 = aVar.f15603c;
                byte[] bArr = new byte[i5];
                System.arraycopy(aVar.f15602a, 0, bArr, 0, i5);
                int i6 = h0Var.f16978a;
                int i7 = 5;
                y.c(5, aVar, false);
                int iQ = aVar.q() + 1;
                x xVar = new x(aVar.f15602a);
                int i8 = 8;
                xVar.r(aVar.b * 8);
                int i9 = 0;
                while (true) {
                    int i10 = 16;
                    if (i9 < iQ) {
                        int i11 = i8;
                        int i12 = i4;
                        if (xVar.i(24) != 5653314) {
                            int i13 = (xVar.f17810c * 8) + xVar.f17812e;
                            StringBuilder sb = new StringBuilder(66);
                            sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb.append(i13);
                            throw ParserException.a(sb.toString(), null);
                        }
                        int i14 = xVar.i(16);
                        int i15 = xVar.i(24);
                        long[] jArr = new long[i15];
                        long jFloor = 0;
                        if (xVar.h()) {
                            i2 = iQ;
                            int i16 = xVar.i(i7) + 1;
                            int i17 = 0;
                            while (i17 < i15) {
                                int i18 = 0;
                                for (int i19 = i15 - i17; i19 > 0; i19 >>>= 1) {
                                    i18++;
                                }
                                int i20 = xVar.i(i18);
                                int i21 = 0;
                                while (i21 < i20 && i17 < i15) {
                                    int i22 = i17;
                                    jArr[i22] = i16;
                                    i17 = i22 + 1;
                                    i21++;
                                    h0Var = h0Var;
                                }
                                i16++;
                                i17 = i17;
                                h0Var = h0Var;
                            }
                        } else {
                            boolean zH = xVar.h();
                            int i23 = 0;
                            while (i23 < i15) {
                                if (zH) {
                                    if (xVar.h()) {
                                        jArr[i23] = xVar.i(i7) + 1;
                                    } else {
                                        jArr[i23] = 0;
                                    }
                                    i3 = 5;
                                } else {
                                    i3 = i7;
                                    iQ = iQ;
                                    jArr[i23] = xVar.i(i3) + 1;
                                }
                                i23++;
                                i7 = i3;
                                iQ = iQ;
                            }
                            i2 = iQ;
                        }
                        h0 h0Var2 = h0Var;
                        int i24 = xVar.i(4);
                        if (i24 > 2) {
                            StringBuilder sb2 = new StringBuilder(53);
                            sb2.append("lookup type greater than 2 not decodable: ");
                            sb2.append(i24);
                            throw ParserException.a(sb2.toString(), null);
                        }
                        if (i24 == i12 || i24 == 2) {
                            xVar.r(32);
                            xVar.r(32);
                            int i25 = xVar.i(4) + i12;
                            xVar.r(i12);
                            if (i24 != i12) {
                                jFloor = ((long) i15) * ((long) i14);
                            } else if (i14 != 0) {
                                jFloor = (long) Math.floor(Math.pow(i15, 1.0d / ((double) i14)));
                            }
                            xVar.r((int) (((long) i25) * jFloor));
                        }
                        i9++;
                        i8 = i11;
                        iQ = i2;
                        h0Var = h0Var2;
                        i4 = 1;
                        i7 = 5;
                    } else {
                        h0 h0Var3 = h0Var;
                        int i26 = i8;
                        int i27 = 6;
                        int i28 = xVar.i(6) + 1;
                        for (int i29 = 0; i29 < i28; i29++) {
                            if (xVar.i(16) != 0) {
                                throw ParserException.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i30 = 1;
                        int i31 = xVar.i(6) + 1;
                        int i32 = 0;
                        while (true) {
                            int i33 = 3;
                            if (i32 >= i31) {
                                int i34 = xVar.i(i27) + 1;
                                int i35 = 0;
                                while (i35 < i34) {
                                    if (xVar.i(16) > 2) {
                                        throw ParserException.a("residueType greater than 2 is not decodable", null);
                                    }
                                    xVar.r(24);
                                    xVar.r(24);
                                    xVar.r(24);
                                    int i36 = xVar.i(i27) + 1;
                                    int i37 = 8;
                                    xVar.r(8);
                                    int[] iArr = new int[i36];
                                    for (int i38 = 0; i38 < i36; i38++) {
                                        iArr[i38] = ((xVar.h() ? xVar.i(5) : 0) * 8) + xVar.i(3);
                                    }
                                    int i39 = 0;
                                    while (i39 < i36) {
                                        int i40 = 0;
                                        while (i40 < i37) {
                                            if ((iArr[i39] & (1 << i40)) != 0) {
                                                xVar.r(i37);
                                            }
                                            i40++;
                                            i37 = 8;
                                        }
                                        i39++;
                                        i37 = 8;
                                    }
                                    i35++;
                                    i27 = 6;
                                }
                                int i41 = xVar.i(i27) + 1;
                                for (int i42 = 0; i42 < i41; i42++) {
                                    int i43 = xVar.i(16);
                                    if (i43 != 0) {
                                        StringBuilder sb3 = new StringBuilder(52);
                                        sb3.append("mapping type other than 0 not supported: ");
                                        sb3.append(i43);
                                        LogInstrumentation.e("VorbisUtil", sb3.toString());
                                    } else {
                                        int i44 = xVar.h() ? xVar.i(4) + 1 : 1;
                                        if (xVar.h()) {
                                            int i45 = xVar.i(8) + 1;
                                            for (int i46 = 0; i46 < i45; i46++) {
                                                int i47 = i6 - 1;
                                                int i48 = 0;
                                                for (int i49 = i47; i49 > 0; i49 >>>= 1) {
                                                    i48++;
                                                }
                                                xVar.r(i48);
                                                int i50 = 0;
                                                while (i47 > 0) {
                                                    i50++;
                                                    i47 >>>= 1;
                                                }
                                                xVar.r(i50);
                                            }
                                        }
                                        if (xVar.i(2) != 0) {
                                            throw ParserException.a("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (i44 > 1) {
                                            for (int i51 = 0; i51 < i6; i51++) {
                                                xVar.r(4);
                                            }
                                        }
                                        for (int i52 = 0; i52 < i44; i52++) {
                                            xVar.r(8);
                                            xVar.r(8);
                                            xVar.r(8);
                                        }
                                    }
                                }
                                int i53 = xVar.i(6);
                                int i54 = i53 + 1;
                                androidx.camera.camera2.internal.compat.workaround.f[] fVarArr = new androidx.camera.camera2.internal.compat.workaround.f[i54];
                                for (int i55 = 0; i55 < i54; i55++) {
                                    boolean zH2 = xVar.h();
                                    xVar.i(16);
                                    xVar.i(16);
                                    xVar.i(8);
                                    fVarArr[i55] = new androidx.camera.camera2.internal.compat.workaround.f(zH2, false);
                                }
                                if (!xVar.h()) {
                                    throw ParserException.a("framing bit after modes not set as expected", null);
                                }
                                int i56 = 0;
                                while (i53 > 0) {
                                    i56++;
                                    i53 >>>= 1;
                                }
                                aVar2 = new androidx.camera.camera2.internal.concurrent.a(h0Var3, dVar, bArr, fVarArr, i56);
                                break;
                            }
                            int i57 = xVar.i(i10);
                            if (i57 == 0) {
                                int i58 = i26;
                                xVar.r(i58);
                                xVar.r(16);
                                xVar.r(16);
                                xVar.r(6);
                                xVar.r(i58);
                                int i59 = xVar.i(4) + 1;
                                int i60 = 0;
                                while (i60 < i59) {
                                    xVar.r(i58);
                                    i60++;
                                    i58 = 8;
                                }
                            } else {
                                if (i57 != i30) {
                                    StringBuilder sb4 = new StringBuilder(52);
                                    sb4.append("floor type greater than 1 not decodable: ");
                                    sb4.append(i57);
                                    throw ParserException.a(sb4.toString(), null);
                                }
                                int i61 = xVar.i(5);
                                int[] iArr2 = new int[i61];
                                int i62 = -1;
                                for (int i63 = 0; i63 < i61; i63++) {
                                    int i64 = xVar.i(4);
                                    iArr2[i63] = i64;
                                    if (i64 > i62) {
                                        i62 = i64;
                                    }
                                }
                                int i65 = i62 + 1;
                                int[] iArr3 = new int[i65];
                                int i66 = 0;
                                while (i66 < i65) {
                                    iArr3[i66] = xVar.i(i33) + 1;
                                    int i67 = xVar.i(2);
                                    int i68 = i26;
                                    if (i67 > 0) {
                                        xVar.r(i68);
                                    }
                                    int i69 = 0;
                                    for (int i70 = 1; i69 < (i70 << i67); i70 = 1) {
                                        xVar.r(i68);
                                        i69++;
                                        i68 = 8;
                                    }
                                    i66++;
                                    i26 = 8;
                                    i33 = 3;
                                }
                                xVar.r(2);
                                int i71 = xVar.i(4);
                                int i72 = 0;
                                int i73 = 0;
                                for (int i74 = 0; i74 < i61; i74++) {
                                    i72 += iArr3[iArr2[i74]];
                                    while (i73 < i72) {
                                        xVar.r(i71);
                                        i73++;
                                    }
                                }
                            }
                            i32++;
                            i26 = 8;
                            i27 = 6;
                            i10 = 16;
                            i30 = 1;
                        }
                    }
                }
            }
            this.n = aVar2;
            if (aVar2 == null) {
                return true;
            }
            h0 h0Var4 = (h0) aVar2.f1041c;
            ArrayList arrayList = new ArrayList();
            arrayList.add((byte[]) h0Var4.f16983g);
            arrayList.add((byte[]) aVar2.f1043e);
            Metadata metadataA = y.a(ImmutableList.k((String[]) ((com.airbnb.lottie.network.d) aVar2.f1042d).b));
            n0 n0Var = new n0();
            n0Var.f18067k = "audio/vorbis";
            n0Var.f18062f = h0Var4.f16980d;
            n0Var.f18063g = h0Var4.f16979c;
            n0Var.x = h0Var4.f16978a;
            n0Var.y = h0Var4.b;
            n0Var.f18069m = arrayList;
            n0Var.f18065i = metadataA;
            bVar.f23455a = new o0(n0Var);
            return true;
        }
        y.c(1, aVar, false);
        aVar.i();
        int iQ2 = aVar.q();
        int i75 = aVar.i();
        int iF = aVar.f();
        if (iF <= 0) {
            iF = -1;
        }
        int iF2 = aVar.f();
        int i76 = iF2 > 0 ? iF2 : -1;
        aVar.f();
        int iQ3 = aVar.q();
        int iPow = (int) Math.pow(2.0d, iQ3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iQ3 & 240) >> 4);
        aVar.q();
        ?? CopyOf = Arrays.copyOf(aVar.f15602a, aVar.f15603c);
        h0 h0Var5 = new h0();
        h0Var5.f16978a = iQ2;
        h0Var5.b = i75;
        h0Var5.f16979c = iF;
        h0Var5.f16980d = i76;
        h0Var5.f16981e = iPow;
        h0Var5.f16982f = iPow2;
        h0Var5.f16983g = CopyOf;
        this.q = h0Var5;
        aVar2 = null;
        this.n = aVar2;
        if (aVar2 == null) {
            return true;
        }
        h0 h0Var6 = (h0) aVar2.f1041c;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((byte[]) h0Var6.f16983g);
        arrayList2.add((byte[]) aVar2.f1043e);
        Metadata metadataA2 = y.a(ImmutableList.k((String[]) ((com.airbnb.lottie.network.d) aVar2.f1042d).b));
        n0 n0Var2 = new n0();
        n0Var2.f18067k = "audio/vorbis";
        n0Var2.f18062f = h0Var6.f16980d;
        n0Var2.f18063g = h0Var6.f16979c;
        n0Var2.x = h0Var6.f16978a;
        n0Var2.y = h0Var6.b;
        n0Var2.f18069m = arrayList2;
        n0Var2.f18065i = metadataA2;
        bVar.f23455a = new o0(n0Var2);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
