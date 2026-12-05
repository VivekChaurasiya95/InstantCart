package org.bouncycastle.math.ec.custom.djb;

import com.google.mlkit.genai.common.GenAiException;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.custom.sec.a0;
import org.bouncycastle.math.ec.custom.sec.c0;
import org.bouncycastle.math.ec.custom.sec.d0;
import org.bouncycastle.math.ec.custom.sec.e;
import org.bouncycastle.math.ec.custom.sec.e0;
import org.bouncycastle.math.ec.custom.sec.f0;
import org.bouncycastle.math.ec.custom.sec.g;
import org.bouncycastle.math.ec.custom.sec.g0;
import org.bouncycastle.math.ec.custom.sec.h0;
import org.bouncycastle.math.ec.custom.sec.i;
import org.bouncycastle.math.ec.custom.sec.i0;
import org.bouncycastle.math.ec.custom.sec.j;
import org.bouncycastle.math.ec.custom.sec.j0;
import org.bouncycastle.math.ec.custom.sec.k;
import org.bouncycastle.math.ec.custom.sec.k0;
import org.bouncycastle.math.ec.custom.sec.l;
import org.bouncycastle.math.ec.custom.sec.l0;
import org.bouncycastle.math.ec.custom.sec.m;
import org.bouncycastle.math.ec.custom.sec.m0;
import org.bouncycastle.math.ec.custom.sec.n;
import org.bouncycastle.math.ec.custom.sec.n0;
import org.bouncycastle.math.ec.custom.sec.o;
import org.bouncycastle.math.ec.custom.sec.o0;
import org.bouncycastle.math.ec.custom.sec.p0;
import org.bouncycastle.math.ec.custom.sec.q0;
import org.bouncycastle.math.ec.custom.sec.r;
import org.bouncycastle.math.ec.custom.sec.r0;
import org.bouncycastle.math.ec.custom.sec.s;
import org.bouncycastle.math.ec.custom.sec.s0;
import org.bouncycastle.math.ec.custom.sec.t;
import org.bouncycastle.math.ec.custom.sec.t0;
import org.bouncycastle.math.ec.custom.sec.u;
import org.bouncycastle.math.ec.custom.sec.u0;
import org.bouncycastle.math.ec.custom.sec.v;
import org.bouncycastle.math.ec.custom.sec.v0;
import org.bouncycastle.math.ec.custom.sec.w;
import org.bouncycastle.math.ec.custom.sec.w0;
import org.bouncycastle.math.ec.custom.sec.x;
import org.bouncycastle.math.ec.custom.sec.y;
import org.bouncycastle.math.ec.custom.sec.z;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.p;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f89565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f89566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f89567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f89568h;

    public /* synthetic */ a(h hVar, int i2, Object obj, int i3) {
        this.f89565e = i3;
        this.f89568h = hVar;
        this.f89566f = i2;
        this.f89567g = obj;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final int e() {
        switch (this.f89565e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                break;
            case 28:
                break;
        }
        return this.f89566f;
    }

    @Override // org.bouncycastle.math.ec.b0
    public final q i(int i2) {
        int i3 = this.f89565e;
        h hVar = this.f89568h;
        Object obj = this.f89567g;
        int i4 = this.f89566f;
        switch (i3) {
            case 0:
                int[] iArr = new int[8];
                int[] iArr2 = new int[8];
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    int i7 = ((i6 ^ i2) - 1) >> 31;
                    for (int i8 = 0; i8 < 8; i8++) {
                        int[] iArr3 = (int[]) obj;
                        iArr[i8] = iArr[i8] ^ (iArr3[i5 + i8] & i7);
                        iArr2[i8] = iArr2[i8] ^ (iArr3[(i5 + 8) + i8] & i7);
                    }
                    i5 += 16;
                }
                return new p((b) hVar, new d(iArr), new d(iArr2), b.f89572m, 1);
            case 1:
                int[] iArr4 = new int[8];
                int[] iArr5 = new int[8];
                int i9 = 0;
                for (int i10 = 0; i10 < i4; i10++) {
                    int i11 = ((i10 ^ i2) - 1) >> 31;
                    for (int i12 = 0; i12 < 8; i12++) {
                        int[] iArr6 = (int[]) obj;
                        iArr4[i12] = iArr4[i12] ^ (iArr6[i9 + i12] & i11);
                        iArr5[i12] = iArr5[i12] ^ (iArr6[(i9 + 8) + i12] & i11);
                    }
                    i9 += 16;
                }
                return new p((org.bouncycastle.math.ec.custom.gm.a) hVar, new org.bouncycastle.math.ec.custom.gm.c(iArr4), new org.bouncycastle.math.ec.custom.gm.c(iArr5), org.bouncycastle.math.ec.custom.gm.a.f89579k, 2);
            case 2:
                int[] iArr7 = new int[4];
                int[] iArr8 = new int[4];
                int i13 = 0;
                for (int i14 = 0; i14 < i4; i14++) {
                    int i15 = ((i14 ^ i2) - 1) >> 31;
                    for (int i16 = 0; i16 < 4; i16++) {
                        int[] iArr9 = (int[]) obj;
                        iArr7[i16] = iArr7[i16] ^ (iArr9[i13 + i16] & i15);
                        iArr8[i16] = iArr8[i16] ^ (iArr9[(i13 + 4) + i16] & i15);
                    }
                    i13 += 8;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.a) hVar, new org.bouncycastle.math.ec.custom.sec.c(iArr7), new org.bouncycastle.math.ec.custom.sec.c(iArr8), org.bouncycastle.math.ec.custom.sec.a.f89585k, 3);
            case 3:
                int[] iArr10 = new int[5];
                int[] iArr11 = new int[5];
                int i17 = 0;
                for (int i18 = 0; i18 < i4; i18++) {
                    int i19 = ((i18 ^ i2) - 1) >> 31;
                    for (int i20 = 0; i20 < 5; i20++) {
                        int[] iArr12 = (int[]) obj;
                        iArr10[i20] = iArr10[i20] ^ (iArr12[i17 + i20] & i19);
                        iArr11[i20] = iArr11[i20] ^ (iArr12[(i17 + 5) + i20] & i19);
                    }
                    i17 += 10;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.d) hVar, new i(iArr10), new i(iArr11), org.bouncycastle.math.ec.custom.sec.d.f89611k, 4);
            case 4:
                int[] iArr13 = new int[5];
                int[] iArr14 = new int[5];
                int i21 = 0;
                for (int i22 = 0; i22 < i4; i22++) {
                    int i23 = ((i22 ^ i2) - 1) >> 31;
                    for (int i24 = 0; i24 < 5; i24++) {
                        int[] iArr15 = (int[]) obj;
                        iArr13[i24] = iArr13[i24] ^ (iArr15[i21 + i24] & i23);
                        iArr14[i24] = iArr14[i24] ^ (iArr15[(i21 + 5) + i24] & i23);
                    }
                    i21 += 10;
                }
                return new p((e) hVar, new g(iArr13), new g(iArr14), e.f89616k, 5);
            case 5:
                int[] iArr16 = new int[5];
                int[] iArr17 = new int[5];
                int i25 = 0;
                for (int i26 = 0; i26 < i4; i26++) {
                    int i27 = ((i26 ^ i2) - 1) >> 31;
                    for (int i28 = 0; i28 < 5; i28++) {
                        int[] iArr18 = (int[]) obj;
                        iArr16[i28] = iArr16[i28] ^ (iArr18[i25 + i28] & i27);
                        iArr17[i28] = iArr17[i28] ^ (iArr18[(i25 + 5) + i28] & i27);
                    }
                    i25 += 10;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.h) hVar, new i(iArr16), new i(iArr17), org.bouncycastle.math.ec.custom.sec.h.f89638k, 6);
            case 6:
                int[] iArr19 = new int[6];
                int[] iArr20 = new int[6];
                int i29 = 0;
                for (int i30 = 0; i30 < i4; i30++) {
                    int i31 = ((i30 ^ i2) - 1) >> 31;
                    for (int i32 = 0; i32 < 6; i32++) {
                        int[] iArr21 = (int[]) obj;
                        iArr19[i32] = iArr19[i32] ^ (iArr21[i29 + i32] & i31);
                        iArr20[i32] = iArr20[i32] ^ (iArr21[(i29 + 6) + i32] & i31);
                    }
                    i29 += 12;
                }
                return new p((j) hVar, new k(iArr19), new k(iArr20), j.f89647k, 7);
            case 7:
                int[] iArr22 = new int[6];
                int[] iArr23 = new int[6];
                int i33 = 0;
                for (int i34 = 0; i34 < i4; i34++) {
                    int i35 = ((i34 ^ i2) - 1) >> 31;
                    for (int i36 = 0; i36 < 6; i36++) {
                        int[] iArr24 = (int[]) obj;
                        iArr22[i36] = iArr22[i36] ^ (iArr24[i33 + i36] & i35);
                        iArr23[i36] = iArr23[i36] ^ (iArr24[(i33 + 6) + i36] & i35);
                    }
                    i33 += 12;
                }
                return new p((l) hVar, new m(iArr22), new m(iArr23), l.f89655k, 8);
            case 8:
                int[] iArr25 = new int[7];
                int[] iArr26 = new int[7];
                int i37 = 0;
                for (int i38 = 0; i38 < i4; i38++) {
                    int i39 = ((i38 ^ i2) - 1) >> 31;
                    for (int i40 = 0; i40 < 7; i40++) {
                        int[] iArr27 = (int[]) obj;
                        iArr25[i40] = iArr25[i40] ^ (iArr27[i37 + i40] & i39);
                        iArr26[i40] = iArr26[i40] ^ (iArr27[(i37 + 7) + i40] & i39);
                    }
                    i37 += 14;
                }
                return new p((n) hVar, new o(iArr25), new o(iArr26), n.f89663k, 9);
            case 9:
                int[] iArr28 = new int[7];
                int[] iArr29 = new int[7];
                int i41 = 0;
                for (int i42 = 0; i42 < i4; i42++) {
                    int i43 = ((i42 ^ i2) - 1) >> 31;
                    for (int i44 = 0; i44 < 7; i44++) {
                        int[] iArr30 = (int[]) obj;
                        iArr28[i44] = iArr28[i44] ^ (iArr30[i41 + i44] & i43);
                        iArr29[i44] = iArr29[i44] ^ (iArr30[(i41 + 7) + i44] & i43);
                    }
                    i41 += 14;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.p) hVar, new org.bouncycastle.math.ec.custom.sec.q(iArr28), new org.bouncycastle.math.ec.custom.sec.q(iArr29), org.bouncycastle.math.ec.custom.sec.p.f89673k, 10);
            case 10:
                int[] iArr31 = new int[8];
                int[] iArr32 = new int[8];
                int i45 = 0;
                for (int i46 = 0; i46 < i4; i46++) {
                    int i47 = ((i46 ^ i2) - 1) >> 31;
                    for (int i48 = 0; i48 < 8; i48++) {
                        int[] iArr33 = (int[]) obj;
                        iArr31[i48] = iArr31[i48] ^ (iArr33[i45 + i48] & i47);
                        iArr32[i48] = iArr32[i48] ^ (iArr33[(i45 + 8) + i48] & i47);
                    }
                    i45 += 16;
                }
                return new p((r) hVar, new s(iArr31), new s(iArr32), r.f89681k, 11);
            case 11:
                int[] iArr34 = new int[8];
                int[] iArr35 = new int[8];
                int i49 = 0;
                for (int i50 = 0; i50 < i4; i50++) {
                    int i51 = ((i50 ^ i2) - 1) >> 31;
                    for (int i52 = 0; i52 < 8; i52++) {
                        int[] iArr36 = (int[]) obj;
                        iArr34[i52] = iArr34[i52] ^ (iArr36[i49 + i52] & i51);
                        iArr35[i52] = iArr35[i52] ^ (iArr36[(i49 + 8) + i52] & i51);
                    }
                    i49 += 16;
                }
                return new p((t) hVar, new u(iArr34), new u(iArr35), t.f89689k, 12);
            case 12:
                int[] iArr37 = new int[12];
                int[] iArr38 = new int[12];
                int i53 = 0;
                for (int i54 = 0; i54 < i4; i54++) {
                    int i55 = ((i54 ^ i2) - 1) >> 31;
                    for (int i56 = 0; i56 < 12; i56++) {
                        int[] iArr39 = (int[]) obj;
                        iArr37[i56] = iArr37[i56] ^ (iArr39[i53 + i56] & i55);
                        iArr38[i56] = iArr38[i56] ^ (iArr39[(i53 + 12) + i56] & i55);
                    }
                    i53 += 24;
                }
                return new p((v) hVar, new w(iArr37), new w(iArr38), v.f89697k, 13);
            case 13:
                int[] iArr40 = new int[17];
                int[] iArr41 = new int[17];
                int i57 = 0;
                for (int i58 = 0; i58 < i4; i58++) {
                    int i59 = ((i58 ^ i2) - 1) >> 31;
                    for (int i60 = 0; i60 < 17; i60++) {
                        int[] iArr42 = (int[]) obj;
                        iArr40[i60] = iArr40[i60] ^ (iArr42[i57 + i60] & i59);
                        iArr41[i60] = iArr41[i60] ^ (iArr42[(i57 + 17) + i60] & i59);
                    }
                    i57 += 34;
                }
                return new p((x) hVar, new y(iArr40), new y(iArr41), x.f89706k, 14);
            case 14:
                long[] jArr = new long[2];
                long[] jArr2 = new long[2];
                int i61 = 0;
                for (int i62 = 0; i62 < i4; i62++) {
                    long j2 = ((i62 ^ i2) - 1) >> 31;
                    for (int i63 = 0; i63 < 2; i63++) {
                        long[] jArr3 = (long[]) obj;
                        jArr[i63] = jArr[i63] ^ (jArr3[i61 + i63] & j2);
                        jArr2[i63] = jArr2[i63] ^ (jArr3[(i61 + 2) + i63] & j2);
                    }
                    i61 += 4;
                }
                return new org.bouncycastle.math.ec.o((a0) hVar, new z(jArr), new z(jArr2), a0.f89587k, 1);
            case 15:
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[2];
                int i64 = 0;
                for (int i65 = 0; i65 < i4; i65++) {
                    long j3 = ((i65 ^ i2) - 1) >> 31;
                    for (int i66 = 0; i66 < 2; i66++) {
                        long[] jArr6 = (long[]) obj;
                        jArr4[i66] = jArr4[i66] ^ (jArr6[i64 + i66] & j3);
                        jArr5[i66] = jArr5[i66] ^ (jArr6[(i64 + 2) + i66] & j3);
                    }
                    i64 += 4;
                }
                return new org.bouncycastle.math.ec.o((org.bouncycastle.math.ec.custom.sec.b0) hVar, new z(jArr4), new z(jArr5), org.bouncycastle.math.ec.custom.sec.b0.f89605k, 2);
            case 16:
                long[] jArr7 = new long[3];
                long[] jArr8 = new long[3];
                int i67 = 0;
                for (int i68 = 0; i68 < i4; i68++) {
                    long j4 = ((i68 ^ i2) - 1) >> 31;
                    for (int i69 = 0; i69 < 3; i69++) {
                        long[] jArr9 = (long[]) obj;
                        jArr7[i69] = jArr7[i69] ^ (jArr9[i67 + i69] & j4);
                        jArr8[i69] = jArr8[i69] ^ (jArr9[(i67 + 3) + i69] & j4);
                    }
                    i67 += 6;
                }
                return new org.bouncycastle.math.ec.o((d0) hVar, new c0(jArr7), new c0(jArr8), d0.f89613k, 3);
            case 17:
                long[] jArr10 = new long[3];
                long[] jArr11 = new long[3];
                int i70 = 0;
                for (int i71 = 0; i71 < i4; i71++) {
                    long j5 = ((i71 ^ i2) - 1) >> 31;
                    for (int i72 = 0; i72 < 3; i72++) {
                        long[] jArr12 = (long[]) obj;
                        jArr10[i72] = jArr10[i72] ^ (jArr12[i70 + i72] & j5);
                        jArr11[i72] = jArr11[i72] ^ (jArr12[(i70 + 3) + i72] & j5);
                    }
                    i70 += 6;
                }
                return new org.bouncycastle.math.ec.o((e0) hVar, new c0(jArr10), new c0(jArr11), e0.f89618k, 4);
            case 18:
                long[] jArr13 = new long[3];
                long[] jArr14 = new long[3];
                int i73 = 0;
                for (int i74 = 0; i74 < i4; i74++) {
                    long j6 = ((i74 ^ i2) - 1) >> 31;
                    for (int i75 = 0; i75 < 3; i75++) {
                        long[] jArr15 = (long[]) obj;
                        jArr13[i75] = jArr13[i75] ^ (jArr15[i73 + i75] & j6);
                        jArr14[i75] = jArr14[i75] ^ (jArr15[(i73 + 3) + i75] & j6);
                    }
                    i73 += 6;
                }
                return new org.bouncycastle.math.ec.o((g0) hVar, new f0(jArr13), new f0(jArr14), g0.f89635k, 5);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                long[] jArr16 = new long[3];
                long[] jArr17 = new long[3];
                int i76 = 0;
                for (int i77 = 0; i77 < i4; i77++) {
                    long j7 = ((i77 ^ i2) - 1) >> 31;
                    for (int i78 = 0; i78 < 3; i78++) {
                        long[] jArr18 = (long[]) obj;
                        jArr16[i78] = jArr16[i78] ^ (jArr18[i76 + i78] & j7);
                        jArr17[i78] = jArr17[i78] ^ (jArr18[(i76 + 3) + i78] & j7);
                    }
                    i76 += 6;
                }
                return new org.bouncycastle.math.ec.o((h0) hVar, new f0(jArr16), new f0(jArr17), h0.f89640k, 6);
            case 20:
                long[] jArr19 = new long[3];
                long[] jArr20 = new long[3];
                int i79 = 0;
                for (int i80 = 0; i80 < i4; i80++) {
                    long j8 = ((i80 ^ i2) - 1) >> 31;
                    for (int i81 = 0; i81 < 3; i81++) {
                        long[] jArr21 = (long[]) obj;
                        jArr19[i81] = jArr19[i81] ^ (jArr21[i79 + i81] & j8);
                        jArr20[i81] = jArr20[i81] ^ (jArr21[(i79 + 3) + i81] & j8);
                    }
                    i79 += 6;
                }
                return new org.bouncycastle.math.ec.o((i0) hVar, new f0(jArr19), new f0(jArr20), i0.f89644k, 7);
            case 21:
                long[] jArr22 = new long[4];
                long[] jArr23 = new long[4];
                int i82 = 0;
                for (int i83 = 0; i83 < i4; i83++) {
                    long j9 = ((i83 ^ i2) - 1) >> 31;
                    for (int i84 = 0; i84 < 4; i84++) {
                        long[] jArr24 = (long[]) obj;
                        jArr22[i84] = jArr22[i84] ^ (jArr24[i82 + i84] & j9);
                        jArr23[i84] = jArr23[i84] ^ (jArr24[(i82 + 4) + i84] & j9);
                    }
                    i82 += 8;
                }
                return new org.bouncycastle.math.ec.o((k0) hVar, new j0(jArr22), new j0(jArr23), k0.f89652k, 8);
            case 22:
                long[] jArr25 = new long[4];
                long[] jArr26 = new long[4];
                int i85 = 0;
                for (int i86 = 0; i86 < i4; i86++) {
                    long j10 = ((i86 ^ i2) - 1) >> 31;
                    for (int i87 = 0; i87 < 4; i87++) {
                        long[] jArr27 = (long[]) obj;
                        jArr25[i87] = jArr25[i87] ^ (jArr27[i85 + i87] & j10);
                        jArr26[i87] = jArr26[i87] ^ (jArr27[(i85 + 4) + i87] & j10);
                    }
                    i85 += 8;
                }
                return new org.bouncycastle.math.ec.o((l0) hVar, new j0(jArr25), new j0(jArr26), l0.f89657k, 9);
            case 23:
                long[] jArr28 = new long[4];
                long[] jArr29 = new long[4];
                int i88 = 0;
                for (int i89 = 0; i89 < i4; i89++) {
                    long j11 = ((i89 ^ i2) - 1) >> 31;
                    for (int i90 = 0; i90 < 4; i90++) {
                        long[] jArr30 = (long[]) obj;
                        jArr28[i90] = jArr28[i90] ^ (jArr30[i88 + i90] & j11);
                        jArr29[i90] = jArr29[i90] ^ (jArr30[(i88 + 4) + i90] & j11);
                    }
                    i88 += 8;
                }
                return new org.bouncycastle.math.ec.o((n0) hVar, new m0(jArr28), new m0(jArr29), n0.f89665k, 10);
            case 24:
                long[] jArr31 = new long[4];
                long[] jArr32 = new long[4];
                int i91 = 0;
                for (int i92 = 0; i92 < i4; i92++) {
                    long j12 = ((i92 ^ i2) - 1) >> 31;
                    for (int i93 = 0; i93 < 4; i93++) {
                        long[] jArr33 = (long[]) obj;
                        jArr31[i93] = jArr31[i93] ^ (jArr33[i91 + i93] & j12);
                        jArr32[i93] = jArr32[i93] ^ (jArr33[(i91 + 4) + i93] & j12);
                    }
                    i91 += 8;
                }
                return new org.bouncycastle.math.ec.o((o0) hVar, new m0(jArr31), new m0(jArr32), o0.f89670k, 11);
            case 25:
                long[] jArr34 = new long[4];
                long[] jArr35 = new long[4];
                int i94 = 0;
                for (int i95 = 0; i95 < i4; i95++) {
                    long j13 = ((i95 ^ i2) - 1) >> 31;
                    for (int i96 = 0; i96 < 4; i96++) {
                        long[] jArr36 = (long[]) obj;
                        jArr34[i96] = jArr34[i96] ^ (jArr36[i94 + i96] & j13);
                        jArr35[i96] = jArr35[i96] ^ (jArr36[(i94 + 4) + i96] & j13);
                    }
                    i94 += 8;
                }
                return new org.bouncycastle.math.ec.o((q0) hVar, new p0(jArr34), new p0(jArr35), q0.f89678k, 12);
            case 26:
                long[] jArr37 = new long[5];
                long[] jArr38 = new long[5];
                int i97 = 0;
                for (int i98 = 0; i98 < i4; i98++) {
                    long j14 = ((i98 ^ i2) - 1) >> 31;
                    for (int i99 = 0; i99 < 5; i99++) {
                        long[] jArr39 = (long[]) obj;
                        jArr37[i99] = jArr37[i99] ^ (jArr39[i97 + i99] & j14);
                        jArr38[i99] = jArr38[i99] ^ (jArr39[(i97 + 5) + i99] & j14);
                    }
                    i97 += 10;
                }
                return new org.bouncycastle.math.ec.o((s0) hVar, new r0(jArr37), new r0(jArr38), s0.f89686k, 13);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                long[] jArr40 = new long[5];
                long[] jArr41 = new long[5];
                int i100 = 0;
                for (int i101 = 0; i101 < i4; i101++) {
                    long j15 = ((i101 ^ i2) - 1) >> 31;
                    for (int i102 = 0; i102 < 5; i102++) {
                        long[] jArr42 = (long[]) obj;
                        jArr40[i102] = jArr40[i102] ^ (jArr42[i100 + i102] & j15);
                        jArr41[i102] = jArr41[i102] ^ (jArr42[(i100 + 5) + i102] & j15);
                    }
                    i100 += 10;
                }
                return new org.bouncycastle.math.ec.o((t0) hVar, new r0(jArr40), new r0(jArr41), t0.f89691k, 14);
            case 28:
                long[] jArr43 = new long[7];
                long[] jArr44 = new long[7];
                int i103 = 0;
                for (int i104 = 0; i104 < i4; i104++) {
                    long j16 = ((i104 ^ i2) - 1) >> 31;
                    for (int i105 = 0; i105 < 7; i105++) {
                        long[] jArr45 = (long[]) obj;
                        jArr43[i105] = jArr43[i105] ^ (jArr45[i103 + i105] & j16);
                        jArr44[i105] = jArr44[i105] ^ (jArr45[(i103 + 7) + i105] & j16);
                    }
                    i103 += 14;
                }
                return new org.bouncycastle.math.ec.o((v0) hVar, new u0(jArr43), new u0(jArr44), v0.f89699k, 15);
            default:
                long[] jArr46 = new long[7];
                long[] jArr47 = new long[7];
                int i106 = 0;
                for (int i107 = 0; i107 < i4; i107++) {
                    long j17 = ((i107 ^ i2) - 1) >> 31;
                    for (int i108 = 0; i108 < 7; i108++) {
                        long[] jArr48 = (long[]) obj;
                        jArr46[i108] = jArr46[i108] ^ (jArr48[i106 + i108] & j17);
                        jArr47[i108] = jArr47[i108] ^ (jArr48[(i106 + 7) + i108] & j17);
                    }
                    i106 += 14;
                }
                return new org.bouncycastle.math.ec.o((w0) hVar, new u0(jArr46), new u0(jArr47), w0.f89703k, 16);
        }
    }

    @Override // org.bouncycastle.math.ec.b0
    public final q j(int i2) {
        int i3 = this.f89565e;
        h hVar = this.f89568h;
        Object obj = this.f89567g;
        int i4 = 0;
        switch (i3) {
            case 0:
                int[] iArr = new int[8];
                int[] iArr2 = new int[8];
                int i5 = i2 * 16;
                while (i4 < 8) {
                    int[] iArr3 = (int[]) obj;
                    iArr[i4] = iArr3[i5 + i4];
                    iArr2[i4] = iArr3[i5 + 8 + i4];
                    i4++;
                }
                return new p((b) hVar, new d(iArr), new d(iArr2), b.f89572m, 1);
            case 1:
                int[] iArr4 = new int[8];
                int[] iArr5 = new int[8];
                int i6 = i2 * 16;
                while (i4 < 8) {
                    int[] iArr6 = (int[]) obj;
                    iArr4[i4] = iArr6[i6 + i4];
                    iArr5[i4] = iArr6[i6 + 8 + i4];
                    i4++;
                }
                return new p((org.bouncycastle.math.ec.custom.gm.a) hVar, new org.bouncycastle.math.ec.custom.gm.c(iArr4), new org.bouncycastle.math.ec.custom.gm.c(iArr5), org.bouncycastle.math.ec.custom.gm.a.f89579k, 2);
            case 2:
                int[] iArr7 = new int[4];
                int[] iArr8 = new int[4];
                int i7 = i2 * 8;
                while (i4 < 4) {
                    int[] iArr9 = (int[]) obj;
                    iArr7[i4] = iArr9[i7 + i4];
                    iArr8[i4] = iArr9[i7 + 4 + i4];
                    i4++;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.a) hVar, new org.bouncycastle.math.ec.custom.sec.c(iArr7), new org.bouncycastle.math.ec.custom.sec.c(iArr8), org.bouncycastle.math.ec.custom.sec.a.f89585k, 3);
            case 3:
                int[] iArr10 = new int[5];
                int[] iArr11 = new int[5];
                int i8 = i2 * 10;
                while (i4 < 5) {
                    int[] iArr12 = (int[]) obj;
                    iArr10[i4] = iArr12[i8 + i4];
                    iArr11[i4] = iArr12[i8 + 5 + i4];
                    i4++;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.d) hVar, new i(iArr10), new i(iArr11), org.bouncycastle.math.ec.custom.sec.d.f89611k, 4);
            case 4:
                int[] iArr13 = new int[5];
                int[] iArr14 = new int[5];
                int i9 = i2 * 10;
                while (i4 < 5) {
                    int[] iArr15 = (int[]) obj;
                    iArr13[i4] = iArr15[i9 + i4];
                    iArr14[i4] = iArr15[i9 + 5 + i4];
                    i4++;
                }
                return new p((e) hVar, new g(iArr13), new g(iArr14), e.f89616k, 5);
            case 5:
                int[] iArr16 = new int[5];
                int[] iArr17 = new int[5];
                int i10 = i2 * 10;
                while (i4 < 5) {
                    int[] iArr18 = (int[]) obj;
                    iArr16[i4] = iArr18[i10 + i4];
                    iArr17[i4] = iArr18[i10 + 5 + i4];
                    i4++;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.h) hVar, new i(iArr16), new i(iArr17), org.bouncycastle.math.ec.custom.sec.h.f89638k, 6);
            case 6:
                int[] iArr19 = new int[6];
                int[] iArr20 = new int[6];
                int i11 = i2 * 12;
                while (i4 < 6) {
                    int[] iArr21 = (int[]) obj;
                    iArr19[i4] = iArr21[i11 + i4];
                    iArr20[i4] = iArr21[i11 + 6 + i4];
                    i4++;
                }
                return new p((j) hVar, new k(iArr19), new k(iArr20), j.f89647k, 7);
            case 7:
                int[] iArr22 = new int[6];
                int[] iArr23 = new int[6];
                int i12 = i2 * 12;
                while (i4 < 6) {
                    int[] iArr24 = (int[]) obj;
                    iArr22[i4] = iArr24[i12 + i4];
                    iArr23[i4] = iArr24[i12 + 6 + i4];
                    i4++;
                }
                return new p((l) hVar, new m(iArr22), new m(iArr23), l.f89655k, 8);
            case 8:
                int[] iArr25 = new int[7];
                int[] iArr26 = new int[7];
                int i13 = 0;
                for (int i14 = 0; i14 < this.f89566f; i14++) {
                    int i15 = ((i14 ^ i2) - 1) >> 31;
                    for (int i16 = 0; i16 < 7; i16++) {
                        int[] iArr27 = (int[]) obj;
                        iArr25[i16] = iArr25[i16] ^ (iArr27[i13 + i16] & i15);
                        iArr26[i16] = iArr26[i16] ^ (iArr27[(i13 + 7) + i16] & i15);
                    }
                    i13 += 14;
                }
                return new p((n) hVar, new o(iArr25), new o(iArr26), n.f89663k, 9);
            case 9:
                int[] iArr28 = new int[7];
                int[] iArr29 = new int[7];
                int i17 = i2 * 14;
                while (i4 < 7) {
                    int[] iArr30 = (int[]) obj;
                    iArr28[i4] = iArr30[i17 + i4];
                    iArr29[i4] = iArr30[i17 + 7 + i4];
                    i4++;
                }
                return new p((org.bouncycastle.math.ec.custom.sec.p) hVar, new org.bouncycastle.math.ec.custom.sec.q(iArr28), new org.bouncycastle.math.ec.custom.sec.q(iArr29), org.bouncycastle.math.ec.custom.sec.p.f89673k, 10);
            case 10:
                int[] iArr31 = new int[8];
                int[] iArr32 = new int[8];
                int i18 = i2 * 16;
                while (i4 < 8) {
                    int[] iArr33 = (int[]) obj;
                    iArr31[i4] = iArr33[i18 + i4];
                    iArr32[i4] = iArr33[i18 + 8 + i4];
                    i4++;
                }
                return new p((r) hVar, new s(iArr31), new s(iArr32), r.f89681k, 11);
            case 11:
                int[] iArr34 = new int[8];
                int[] iArr35 = new int[8];
                int i19 = i2 * 16;
                while (i4 < 8) {
                    int[] iArr36 = (int[]) obj;
                    iArr34[i4] = iArr36[i19 + i4];
                    iArr35[i4] = iArr36[i19 + 8 + i4];
                    i4++;
                }
                return new p((t) hVar, new u(iArr34), new u(iArr35), t.f89689k, 12);
            case 12:
                int[] iArr37 = new int[12];
                int[] iArr38 = new int[12];
                int i20 = i2 * 24;
                while (i4 < 12) {
                    int[] iArr39 = (int[]) obj;
                    iArr37[i4] = iArr39[i20 + i4];
                    iArr38[i4] = iArr39[i20 + 12 + i4];
                    i4++;
                }
                return new p((v) hVar, new w(iArr37), new w(iArr38), v.f89697k, 13);
            case 13:
                int[] iArr40 = new int[17];
                int[] iArr41 = new int[17];
                int i21 = i2 * 34;
                while (i4 < 17) {
                    int[] iArr42 = (int[]) obj;
                    iArr40[i4] = iArr40[i4] ^ iArr42[i21 + i4];
                    iArr41[i4] = iArr41[i4] ^ iArr42[(i21 + 17) + i4];
                    i4++;
                }
                return new p((x) hVar, new y(iArr40), new y(iArr41), x.f89706k, 14);
            case 14:
                long[] jArr = new long[2];
                long[] jArr2 = new long[2];
                int i22 = i2 * 4;
                while (i4 < 2) {
                    long[] jArr3 = (long[]) obj;
                    jArr[i4] = jArr3[i22 + i4];
                    jArr2[i4] = jArr3[i22 + 2 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((a0) hVar, new z(jArr), new z(jArr2), a0.f89587k, 1);
            case 15:
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[2];
                int i23 = i2 * 4;
                while (i4 < 2) {
                    long[] jArr6 = (long[]) obj;
                    jArr4[i4] = jArr6[i23 + i4];
                    jArr5[i4] = jArr6[i23 + 2 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((org.bouncycastle.math.ec.custom.sec.b0) hVar, new z(jArr4), new z(jArr5), org.bouncycastle.math.ec.custom.sec.b0.f89605k, 2);
            case 16:
                long[] jArr7 = new long[3];
                long[] jArr8 = new long[3];
                int i24 = i2 * 6;
                while (i4 < 3) {
                    long[] jArr9 = (long[]) obj;
                    jArr7[i4] = jArr9[i24 + i4];
                    jArr8[i4] = jArr9[i24 + 3 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((d0) hVar, new c0(jArr7), new c0(jArr8), d0.f89613k, 3);
            case 17:
                long[] jArr10 = new long[3];
                long[] jArr11 = new long[3];
                int i25 = i2 * 6;
                while (i4 < 3) {
                    long[] jArr12 = (long[]) obj;
                    jArr10[i4] = jArr12[i25 + i4];
                    jArr11[i4] = jArr12[i25 + 3 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((e0) hVar, new c0(jArr10), new c0(jArr11), e0.f89618k, 4);
            case 18:
                long[] jArr13 = new long[3];
                long[] jArr14 = new long[3];
                int i26 = i2 * 6;
                while (i4 < 3) {
                    long[] jArr15 = (long[]) obj;
                    jArr13[i4] = jArr15[i26 + i4];
                    jArr14[i4] = jArr15[i26 + 3 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((g0) hVar, new f0(jArr13), new f0(jArr14), g0.f89635k, 5);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                long[] jArr16 = new long[3];
                long[] jArr17 = new long[3];
                int i27 = i2 * 6;
                while (i4 < 3) {
                    long[] jArr18 = (long[]) obj;
                    jArr16[i4] = jArr18[i27 + i4];
                    jArr17[i4] = jArr18[i27 + 3 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((h0) hVar, new f0(jArr16), new f0(jArr17), h0.f89640k, 6);
            case 20:
                long[] jArr19 = new long[3];
                long[] jArr20 = new long[3];
                int i28 = i2 * 6;
                while (i4 < 3) {
                    long[] jArr21 = (long[]) obj;
                    jArr19[i4] = jArr21[i28 + i4];
                    jArr20[i4] = jArr21[i28 + 3 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((i0) hVar, new f0(jArr19), new f0(jArr20), i0.f89644k, 7);
            case 21:
                long[] jArr22 = new long[4];
                long[] jArr23 = new long[4];
                int i29 = i2 * 8;
                while (i4 < 4) {
                    long[] jArr24 = (long[]) obj;
                    jArr22[i4] = jArr24[i29 + i4];
                    jArr23[i4] = jArr24[i29 + 4 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((k0) hVar, new j0(jArr22), new j0(jArr23), k0.f89652k, 8);
            case 22:
                long[] jArr25 = new long[4];
                long[] jArr26 = new long[4];
                int i30 = i2 * 8;
                while (i4 < 4) {
                    long[] jArr27 = (long[]) obj;
                    jArr25[i4] = jArr25[i4] ^ jArr27[i30 + i4];
                    jArr26[i4] = jArr26[i4] ^ jArr27[(i30 + 4) + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((l0) hVar, new j0(jArr25), new j0(jArr26), l0.f89657k, 9);
            case 23:
                long[] jArr28 = new long[4];
                long[] jArr29 = new long[4];
                int i31 = i2 * 8;
                while (i4 < 4) {
                    long[] jArr30 = (long[]) obj;
                    jArr28[i4] = jArr30[i31 + i4];
                    jArr29[i4] = jArr30[i31 + 4 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((n0) hVar, new m0(jArr28), new m0(jArr29), n0.f89665k, 10);
            case 24:
                long[] jArr31 = new long[4];
                long[] jArr32 = new long[4];
                int i32 = i2 * 8;
                while (i4 < 4) {
                    long[] jArr33 = (long[]) obj;
                    jArr31[i4] = jArr33[i32 + i4];
                    jArr32[i4] = jArr33[i32 + 4 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((o0) hVar, new m0(jArr31), new m0(jArr32), o0.f89670k, 11);
            case 25:
                long[] jArr34 = new long[4];
                long[] jArr35 = new long[4];
                int i33 = i2 * 8;
                while (i4 < 4) {
                    long[] jArr36 = (long[]) obj;
                    jArr34[i4] = jArr36[i33 + i4];
                    jArr35[i4] = jArr36[i33 + 4 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((q0) hVar, new p0(jArr34), new p0(jArr35), q0.f89678k, 12);
            case 26:
                long[] jArr37 = new long[5];
                long[] jArr38 = new long[5];
                int i34 = i2 * 10;
                while (i4 < 5) {
                    long[] jArr39 = (long[]) obj;
                    jArr37[i4] = jArr39[i34 + i4];
                    jArr38[i4] = jArr39[i34 + 5 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((s0) hVar, new r0(jArr37), new r0(jArr38), s0.f89686k, 13);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                long[] jArr40 = new long[5];
                long[] jArr41 = new long[5];
                int i35 = i2 * 10;
                while (i4 < 5) {
                    long[] jArr42 = (long[]) obj;
                    jArr40[i4] = jArr42[i35 + i4];
                    jArr41[i4] = jArr42[i35 + 5 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((t0) hVar, new r0(jArr40), new r0(jArr41), t0.f89691k, 14);
            case 28:
                long[] jArr43 = new long[7];
                long[] jArr44 = new long[7];
                int i36 = i2 * 14;
                while (i4 < 7) {
                    long[] jArr45 = (long[]) obj;
                    jArr43[i4] = jArr45[i36 + i4];
                    jArr44[i4] = jArr45[i36 + 7 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((v0) hVar, new u0(jArr43), new u0(jArr44), v0.f89699k, 15);
            default:
                long[] jArr46 = new long[7];
                long[] jArr47 = new long[7];
                int i37 = i2 * 14;
                while (i4 < 7) {
                    long[] jArr48 = (long[]) obj;
                    jArr46[i4] = jArr48[i37 + i4];
                    jArr47[i4] = jArr48[i37 + 7 + i4];
                    i4++;
                }
                return new org.bouncycastle.math.ec.o((w0) hVar, new u0(jArr46), new u0(jArr47), w0.f89703k, 16);
        }
    }
}
