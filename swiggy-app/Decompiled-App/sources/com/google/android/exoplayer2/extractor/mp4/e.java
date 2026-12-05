package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f17388a;

    static {
        int i2 = x.f19759a;
        f17388a = "OpusHead".getBytes(com.google.common.base.i.f22913c);
    }

    public static Pair a(int i2, com.bumptech.glide.util.a aVar) {
        aVar.A(i2 + 12);
        aVar.B(1);
        b(aVar);
        aVar.B(2);
        int iQ = aVar.q();
        if ((iQ & 128) != 0) {
            aVar.B(2);
        }
        if ((iQ & 64) != 0) {
            aVar.B(aVar.v());
        }
        if ((iQ & 32) != 0) {
            aVar.B(2);
        }
        aVar.B(1);
        b(aVar);
        String strE = com.google.android.exoplayer2.util.m.e(aVar.q());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return Pair.create(strE, null);
        }
        aVar.B(12);
        aVar.B(1);
        int iB = b(aVar);
        byte[] bArr = new byte[iB];
        aVar.c(0, bArr, iB);
        return Pair.create(strE, bArr);
    }

    public static int b(com.bumptech.glide.util.a aVar) {
        int iQ = aVar.q();
        int i2 = iQ & 127;
        while ((iQ & 128) == 128) {
            iQ = aVar.q();
            i2 = (i2 << 7) | (iQ & 127);
        }
        return i2;
    }

    public static Pair c(com.bumptech.glide.util.a aVar, int i2, int i3) throws ParserException {
        q qVar;
        Pair pairCreate;
        int i4;
        int i5;
        int i6 = aVar.b;
        while (i6 - i2 < i3) {
            aVar.A(i6);
            int iD = aVar.d();
            com.facebook.appevents.ml.g.q("childAtomSize must be positive", iD > 0);
            if (aVar.d() == 1936289382) {
                int i7 = i6 + 8;
                int i8 = 0;
                int i9 = -1;
                Integer numValueOf = null;
                String strO = null;
                while (i7 - i6 < iD) {
                    aVar.A(i7);
                    int iD2 = aVar.d();
                    int iD3 = aVar.d();
                    if (iD3 == 1718775137) {
                        numValueOf = Integer.valueOf(aVar.d());
                    } else if (iD3 == 1935894637) {
                        aVar.B(4);
                        strO = aVar.o(4, com.google.common.base.i.f22913c);
                    } else if (iD3 == 1935894633) {
                        i9 = i7;
                        i8 = iD2;
                    }
                    i7 += iD2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strO) || "cbc1".equals(strO) || "cens".equals(strO) || "cbcs".equals(strO)) {
                    com.facebook.appevents.ml.g.q("frma atom is mandatory", numValueOf != null);
                    com.facebook.appevents.ml.g.q("schi atom is mandatory", i9 != -1);
                    int i10 = i9 + 8;
                    while (true) {
                        if (i10 - i9 >= i8) {
                            qVar = null;
                            break;
                        }
                        aVar.A(i10);
                        int iD4 = aVar.d();
                        if (aVar.d() == 1952804451) {
                            int iD5 = com.google.android.exoplayer2.decoder.a.d(aVar.d());
                            aVar.B(1);
                            if (iD5 == 0) {
                                aVar.B(1);
                                i5 = 0;
                                i4 = 0;
                            } else {
                                int iQ = aVar.q();
                                i4 = iQ & 15;
                                i5 = (iQ & 240) >> 4;
                            }
                            boolean z = aVar.q() == 1;
                            int iQ2 = aVar.q();
                            byte[] bArr2 = new byte[16];
                            aVar.c(0, bArr2, 16);
                            if (z && iQ2 == 0) {
                                int iQ3 = aVar.q();
                                byte[] bArr3 = new byte[iQ3];
                                aVar.c(0, bArr3, iQ3);
                                bArr = bArr3;
                            }
                            qVar = new q(z, strO, iQ2, bArr2, i5, i4, bArr);
                            break;
                        }
                        i10 += iD4;
                    }
                    com.facebook.appevents.ml.g.q("tenc atom is mandatory", qVar != null);
                    int i11 = x.f19759a;
                    pairCreate = Pair.create(numValueOf, qVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i6 += iD;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02cd A[LOOP:12: B:98:0x02c2->B:102:0x02cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x02d3 A[EDGE_INSN: B:103:0x02d3->B:104:0x02d5 BREAK  A[LOOP:12: B:98:0x02c2->B:102:0x02cd]] */
    /* JADX WARN: Code duplicated, block: B:105:0x02d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:113:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:118:0x0331  */
    /* JADX WARN: Code duplicated, block: B:120:0x033f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0351  */
    /* JADX WARN: Code duplicated, block: B:149:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:150:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:153:0x0407  */
    /* JADX WARN: Code duplicated, block: B:155:0x040d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0417 A[LOOP:4: B:156:0x0414->B:158:0x0417, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x043c  */
    /* JADX WARN: Code duplicated, block: B:163:0x043f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0441  */
    /* JADX WARN: Code duplicated, block: B:168:0x0454  */
    /* JADX WARN: Code duplicated, block: B:170:0x045f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0497  */
    /* JADX WARN: Code duplicated, block: B:179:0x0499  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:185:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:186:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:189:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:190:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:193:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:195:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:196:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:198:0x04db  */
    /* JADX WARN: Code duplicated, block: B:199:0x04de  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:205:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:206:0x0508  */
    /* JADX WARN: Code duplicated, block: B:208:0x0510  */
    /* JADX WARN: Code duplicated, block: B:235:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x021b A[EDGE_INSN: B:240:0x021b->B:68:0x021b BREAK  A[LOOP:10: B:64:0x01fe->B:67:0x0206], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0200  */
    /* JADX WARN: Code duplicated, block: B:67:0x0206 A[LOOP:10: B:64:0x01fe->B:67:0x0206, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x0240  */
    /* JADX WARN: Code duplicated, block: B:73:0x0244 A[ADDED_TO_REGION, LOOP:11: B:73:0x0244->B:75:0x0248, LOOP_START, PHI: r0 r6 r16
  0x0244: PHI (r0v20 int) = (r0v9 int), (r0v21 int) binds: [B:72:0x0242, B:75:0x0248] A[DONT_GENERATE, DONT_INLINE]
  0x0244: PHI (r6v4 int) = (r6v2 int), (r6v6 int) binds: [B:72:0x0242, B:75:0x0248] A[DONT_GENERATE, DONT_INLINE]
  0x0244: PHI (r16v6 int) = (r16v2 int), (r16v7 int) binds: [B:72:0x0242, B:75:0x0248] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0246 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x025f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0267  */
    /* JADX WARN: Code duplicated, block: B:83:0x026a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0270  */
    /* JADX WARN: Code duplicated, block: B:88:0x0276  */
    /* JADX WARN: Code duplicated, block: B:91:0x0286 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0295  */
    /* JADX WARN: Code duplicated, block: B:98:0x02c2 A[DONT_INVERT, LOOP:12: B:98:0x02c2->B:102:0x02cd, LOOP_START, PHI: r16
  0x02c2: PHI (r16v3 int) = (r16v2 int), (r16v4 int) binds: [B:97:0x02c0, B:102:0x02cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x02c4  */
    public static s d(p pVar, a aVar, com.google.android.exoplayer2.extractor.p pVar2) throws ParserException {
        d iVar;
        boolean z;
        int iT;
        int iT2;
        int i2;
        int iT3;
        int iK;
        int i3;
        d dVar;
        long j2;
        com.bumptech.glide.util.a aVar2;
        long[] jArr;
        long[] jArr2;
        int i4;
        com.bumptech.glide.util.a aVar3;
        long j3;
        long[] jArr3;
        int[] iArr;
        long[] jArrCopyOf;
        int[] iArr2;
        int iD;
        int i5;
        int iD2;
        int i6;
        int i7;
        long j4;
        long j5;
        int iT4;
        int i8;
        int i9;
        int iT5;
        int i10;
        int i11;
        int i12;
        int[] iArrCopyOf;
        int[] iArrCopyOf2;
        int i13;
        long[] jArr4;
        int i14;
        String str;
        int i15;
        long[] jArr5;
        long j6;
        long j7;
        int i16;
        boolean zA;
        int i17;
        int iT6;
        int iG;
        int i18;
        long J;
        int i19;
        long j8;
        long[] jArr6;
        int[] iArr3;
        int i20;
        long[] jArr7;
        long j9;
        int i21;
        long[] jArr8;
        int[] iArr4;
        int i22;
        boolean z2;
        int[] iArr5;
        int[] iArr6;
        int i23;
        boolean z3;
        int i24;
        int i25;
        int[] iArr7;
        int i26;
        int[] iArr8;
        int[] iArr9;
        boolean z4;
        boolean z5;
        long[] jArr9;
        int[] iArr10;
        int i27;
        int[] iArr11;
        long[] jArr10;
        int i28;
        int i29;
        long j10;
        long j11;
        int i30;
        long[] jArr11;
        int i31;
        int[] iArr12;
        int[] iArr13;
        int[] iArr14;
        long j12;
        int i32;
        int i33;
        boolean z6;
        long j13;
        int i34;
        o0 o0Var = pVar.f17443f;
        b bVarF = aVar.f(1937011578);
        if (bVarF != null) {
            iVar = new in.swiggy.android.mxn.grid.helpers.i(bVarF, o0Var);
        } else {
            b bVarF2 = aVar.f(1937013298);
            if (bVarF2 == null) {
                throw ParserException.a("Track has no sample table size information", null);
            }
            com.google.android.exoplayer2.audio.b bVar = new com.google.android.exoplayer2.audio.b();
            com.bumptech.glide.util.a aVar4 = bVarF2.f17379c;
            bVar.f16940e = aVar4;
            aVar4.A(12);
            bVar.b = aVar4.t() & 255;
            bVar.f16937a = aVar4.t();
            iVar = bVar;
        }
        int iM = iVar.m();
        if (iM == 0) {
            return new s(pVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        b bVarF3 = aVar.f(1937007471);
        if (bVarF3 == null) {
            bVarF3 = aVar.f(1668232756);
            bVarF3.getClass();
            z = true;
        } else {
            z = false;
        }
        com.bumptech.glide.util.a aVar5 = bVarF3.f17379c;
        b bVarF4 = aVar.f(1937011555);
        bVarF4.getClass();
        com.bumptech.glide.util.a aVar6 = bVarF4.f17379c;
        b bVarF5 = aVar.f(1937011827);
        bVarF5.getClass();
        com.bumptech.glide.util.a aVar7 = bVarF5.f17379c;
        b bVarF6 = aVar.f(1937011571);
        com.bumptech.glide.util.a aVar8 = bVarF6 != null ? bVarF6.f17379c : null;
        b bVarF7 = aVar.f(1668576371);
        com.bumptech.glide.util.a aVar9 = bVarF7 != null ? bVarF7.f17379c : null;
        c cVar = new c(aVar6, aVar5, z);
        aVar7.A(12);
        int iT7 = aVar7.t() - 1;
        int iT8 = aVar7.t();
        int iT9 = aVar7.t();
        if (aVar9 != null) {
            aVar9.A(12);
            iT = aVar9.t();
        } else {
            iT = 0;
        }
        if (aVar8 != null) {
            aVar8.A(12);
            iT2 = aVar8.t();
            if (iT2 > 0) {
                iT3 = aVar8.t() - 1;
                i2 = 0;
            } else {
                i2 = 0;
                aVar8 = null;
            }
            iK = iVar.k();
            i3 = pVar.b;
            dVar = iVar;
            j2 = pVar.f17440c;
            aVar2 = aVar9;
            jArr = pVar.f17446i;
            jArr2 = pVar.f17445h;
            i4 = iT2;
            String str2 = o0Var.f18089l;
            aVar3 = aVar8;
            j3 = 0;
            if (iK == -1 && (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iT7 == 0 && iT == 0 && i4 == 0)) {
                int i35 = cVar.f17380a;
                long[] jArr12 = new long[i35];
                int[] iArr15 = new int[i35];
                while (cVar.a()) {
                    int i36 = cVar.b;
                    long[] jArr13 = jArr12;
                    jArr13[i36] = cVar.f17382d;
                    iArr15[i36] = cVar.f17381c;
                    iK = iK;
                    jArr12 = jArr13;
                }
                int i37 = iK;
                long[] jArr14 = jArr12;
                long j14 = iT9;
                int i38 = 8192 / i37;
                int i39 = i2;
                int iF = i39;
                while (i39 < i35) {
                    iF += x.f(iArr15[i39], i38);
                    i39++;
                    j14 = j14;
                }
                long j15 = j14;
                long[] jArr15 = new long[iF];
                int[] iArr16 = new int[iF];
                jArrCopyOf = new long[iF];
                iArrCopyOf2 = new int[iF];
                int i40 = i2;
                int i41 = i40;
                int i42 = i41;
                int i43 = i42;
                while (i40 < i35) {
                    int i44 = iArr15[i40];
                    long j16 = jArr14[i40];
                    int i45 = i43;
                    int i46 = i35;
                    int iMax = i42;
                    int i47 = i45;
                    int i48 = i40;
                    int i49 = i44;
                    while (i49 > 0) {
                        int iMin = Math.min(i38, i49);
                        jArr15[i47] = j16;
                        int i50 = i49;
                        int i51 = i37 * iMin;
                        iArr16[i47] = i51;
                        iMax = Math.max(iMax, i51);
                        jArrCopyOf[i47] = ((long) i41) * j15;
                        iArrCopyOf2[i47] = 1;
                        j16 += (long) iArr16[i47];
                        i41 += iMin;
                        i47++;
                        iArr15 = iArr15;
                        i49 = i50 - iMin;
                        i38 = i38;
                    }
                    int i52 = i38;
                    int i53 = i47;
                    i42 = iMax;
                    i35 = i46;
                    i43 = i53;
                    iArr15 = iArr15;
                    i40 = i48 + 1;
                    i38 = i52;
                }
                j6 = ((long) i41) * j15;
                jArr5 = jArr15;
                i15 = i42;
                iArrCopyOf = iArr16;
            } else {
                jArr3 = new long[iM];
                iArr = new int[iM];
                jArrCopyOf = new long[iM];
                iArr2 = new int[iM];
                iD = iT9;
                i5 = i2;
                iD2 = i5;
                i6 = iD2;
                i7 = i6;
                j4 = 0;
                j5 = 0;
                iT4 = iT8;
                i8 = iT7;
                i9 = i4;
                iT5 = iT3;
                i10 = i7;
                while (true) {
                    if (i10 >= iM) {
                        i11 = i8;
                        i12 = iT4;
                        iArrCopyOf = iArr;
                        iArrCopyOf2 = iArr2;
                        i13 = i7;
                        jArr4 = jArr3;
                        break;
                    }
                    j7 = j5;
                    i16 = i7;
                    zA = true;
                    while (i16 == 0) {
                        zA = cVar.a();
                        if (!zA) {
                            break;
                        }
                        int i54 = i8;
                        long j17 = cVar.f17382d;
                        i16 = cVar.f17381c;
                        j7 = j17;
                        i8 = i54;
                        iT4 = iT4;
                        iM = iM;
                    }
                    i17 = iM;
                    i11 = i8;
                    i12 = iT4;
                    if (!zA) {
                        LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr3, i10);
                        iArrCopyOf = Arrays.copyOf(iArr, i10);
                        jArr4 = jArrCopyOf2;
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                        iArrCopyOf2 = Arrays.copyOf(iArr2, i10);
                        iM = i10;
                        i13 = i16;
                        break;
                    }
                    iT6 = i5;
                    if (aVar2 != null) {
                        while (iT6 == 0 && iT > 0) {
                            iT6 = aVar2.t();
                            iD2 = aVar2.d();
                            iT--;
                        }
                        iT6--;
                    }
                    jArr3[i10] = j7;
                    iG = dVar.g();
                    iArr[i10] = iG;
                    if (iG > i6) {
                        i6 = iG;
                    }
                    jArrCopyOf[i10] = j4 + ((long) iD2);
                    if (aVar3 == null) {
                        i18 = 1;
                    } else {
                        i18 = i2;
                    }
                    iArr2[i10] = i18;
                    if (i10 == iT5) {
                        iArr2[i10] = 1;
                        i9--;
                        if (i9 > 0) {
                            aVar3.getClass();
                            iT5 = aVar3.t() - 1;
                        }
                    }
                    j4 += (long) iD;
                    iT4 = i12 - 1;
                    if (iT4 == 0 || i11 <= 0) {
                        i8 = i11;
                    } else {
                        i8 = i11 - 1;
                        iT4 = aVar7.t();
                        iD = aVar7.d();
                    }
                    int i55 = iD;
                    long j18 = j7 + ((long) iArr[i10]);
                    int i56 = i16 - 1;
                    i10++;
                    j5 = j18;
                    iD = i55;
                    iT5 = iT5;
                    i7 = i56;
                    i5 = iT6;
                    iM = i17;
                }
                long j19 = j4 + ((long) iD2);
                if (aVar2 == null) {
                    i14 = 1;
                    break;
                }
                while (true) {
                    if (iT <= 0) {
                        i14 = 1;
                        break;
                    }
                    if (aVar2.t() != 0) {
                        i14 = i2;
                        break;
                    }
                    aVar2.d();
                    iT--;
                }
                if (i9 == 0 || i12 != 0 || i13 != 0 || i11 != 0 || i5 != 0 || i14 == 0) {
                    int i57 = pVar.f17439a;
                    if (i14 == 0) {
                        str = ", ctts invalid";
                    } else {
                        str = "";
                    }
                    StringBuilder sb = new StringBuilder(str.length() + 262);
                    sb.append("Inconsistent stbl box for track ");
                    sb.append(i57);
                    sb.append(": remainingSynchronizationSamples ");
                    sb.append(i9);
                    androidx.compose.ui.unit.a.r(i12, i13, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb);
                    androidx.compose.ui.unit.a.r(i11, i5, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb);
                    sb.append(str);
                    LogInstrumentation.w("AtomParsers", sb.toString());
                }
                i15 = i6;
                jArr5 = jArr4;
                j6 = j19;
            }
            J = x.J(j6, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c);
            if (jArr2 == 0) {
                x.K(jArrCopyOf, j2);
                return new s(pVar, jArr5, iArrCopyOf, i15, jArrCopyOf, iArrCopyOf2, J);
            }
            long[] jArr16 = jArr5;
            int[] iArr17 = iArrCopyOf;
            i19 = iM;
            j8 = j6;
            jArr6 = jArrCopyOf;
            iArr3 = iArrCopyOf2;
            i20 = i15;
            jArr7 = jArr2;
            if (jArr7.length == 1) {
                i21 = i3;
                if (i21 == 1 || jArr6.length < 2) {
                    j9 = j8;
                } else {
                    jArr.getClass();
                    long j20 = jArr[i2];
                    j9 = j8;
                    long J2 = x.J(jArr7[i2], pVar.f17440c, pVar.f17441d) + j20;
                    int length = jArr6.length - 1;
                    int i58 = i2;
                    int i59 = x.i(4, i58, length);
                    int i60 = x.i(jArr6.length - 4, i58, length);
                    long j21 = jArr6[i58];
                    if (j21 <= j20 && j20 < jArr6[i59] && jArr6[i60] < J2 && J2 <= j9) {
                        long J3 = x.J(j20 - j21, o0Var.z, pVar.f17440c);
                        long J4 = x.J(j9 - J2, o0Var.z, pVar.f17440c);
                        if ((J3 != 0 || J4 != 0) && J3 <= 2147483647L && J4 <= 2147483647L) {
                            pVar2.f17522a = (int) J3;
                            pVar2.b = (int) J4;
                            x.K(jArr6, j2);
                            return new s(pVar, jArr16, iArr17, i20, jArr6, iArr3, x.J(jArr7[0], Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17441d));
                        }
                    }
                }
            } else {
                j9 = j8;
                i21 = i3;
            }
            jArr8 = jArr16;
            iArr4 = iArr17;
            i22 = 1;
            if (jArr7.length == 1) {
                if (jArr7[0] == 0) {
                    jArr.getClass();
                    j13 = jArr[0];
                    for (i34 = 0; i34 < jArr6.length; i34++) {
                        jArr6[i34] = x.J(jArr6[i34] - j13, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c);
                    }
                    return new s(pVar, jArr8, iArr4, i20, jArr6, iArr3, x.J(j9 - j13, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c));
                }
                i22 = 1;
            }
            if (i21 == i22) {
                z2 = true;
            } else {
                z2 = false;
            }
            iArr5 = new int[jArr7.length];
            iArr6 = new int[jArr7.length];
            jArr.getClass();
            i23 = 0;
            z3 = false;
            i24 = 0;
            i25 = 0;
            while (i23 < jArr7.length) {
                iArr13 = iArr5;
                iArr14 = iArr6;
                j12 = jArr[i23];
                if (j12 != -1) {
                    long J5 = x.J(jArr7[i23], pVar.f17440c, pVar.f17441d);
                    iArr13[i23] = x.e(jArr6, j12, true);
                    iArr14[i23] = x.b(jArr6, j12 + J5, z2);
                    while (true) {
                        i32 = iArr13[i23];
                        i33 = iArr14[i23];
                        if (i32 >= i33 || (iArr3[i32] & 1) != 0) {
                            break;
                        }
                        iArr13[i23] = i32 + 1;
                    }
                    int i61 = (i33 - i32) + i24;
                    if (i25 != i32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6 | z3;
                    i25 = i33;
                    i24 = i61;
                }
                i23++;
                i20 = i20;
                iArr5 = iArr13;
                iArr6 = iArr14;
                iArr4 = iArr4;
            }
            iArr7 = iArr4;
            i26 = i20;
            iArr8 = iArr5;
            iArr9 = iArr6;
            if (i24 != i19) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z3 | z4;
            if (z5) {
                jArr9 = new long[i24];
            } else {
                jArr9 = jArr8;
            }
            if (z5) {
                iArr10 = new int[i24];
            } else {
                iArr10 = iArr7;
            }
            if (z5 != 0) {
                i27 = 0;
            } else {
                i27 = i26;
            }
            if (z5 != 0) {
                iArr11 = new int[i24];
            } else {
                iArr11 = iArr3;
            }
            jArr10 = new long[i24];
            int i62 = i27;
            i28 = 0;
            i29 = 0;
            j10 = 0;
            while (i28 < jArr7.length) {
                j11 = jArr[i28];
                long[] jArr17 = jArr7;
                i30 = iArr8[i28];
                jArr11 = jArr6;
                i31 = iArr9[i28];
                if (z5) {
                    int i63 = i31 - i30;
                    System.arraycopy(jArr8, i30, jArr9, i29, i63);
                    iArr12 = iArr7;
                    System.arraycopy(iArr12, i30, iArr10, i29, i63);
                    System.arraycopy(iArr3, i30, iArr11, i29, i63);
                } else {
                    iArr12 = iArr7;
                }
                while (i30 < i31) {
                    int[] iArr18 = iArr12;
                    int[] iArr19 = iArr10;
                    long[] jArr18 = jArr9;
                    int i64 = i31;
                    long j22 = j3;
                    jArr10[i29] = x.J(j10, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17441d) + x.J(Math.max(j22, jArr11[i30] - j11), Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c);
                    if (!z5 && iArr19[i29] > i62) {
                        i62 = iArr18[i30];
                    }
                    i29++;
                    i30++;
                    j3 = j22;
                    iArr10 = iArr19;
                    jArr9 = jArr18;
                    iArr12 = iArr18;
                    i31 = i64;
                }
                iArr7 = iArr12;
                j10 += jArr17[i28];
                i28++;
                iArr10 = iArr10;
                jArr7 = jArr17;
                jArr6 = jArr11;
                jArr9 = jArr9;
                jArr8 = jArr8;
                z5 = z5;
            }
            return new s(pVar, jArr9, iArr10, i62, jArr10, iArr11, x.J(j10, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17441d));
        }
        iT2 = 0;
        i2 = 0;
        iT3 = -1;
        iK = iVar.k();
        i3 = pVar.b;
        dVar = iVar;
        j2 = pVar.f17440c;
        aVar2 = aVar9;
        jArr = pVar.f17446i;
        jArr2 = pVar.f17445h;
        i4 = iT2;
        String str3 = o0Var.f18089l;
        aVar3 = aVar8;
        j3 = 0;
        if (iK == -1) {
            jArr3 = new long[iM];
            iArr = new int[iM];
            jArrCopyOf = new long[iM];
            iArr2 = new int[iM];
            iD = iT9;
            i5 = i2;
            iD2 = i5;
            i6 = iD2;
            i7 = i6;
            j4 = 0;
            j5 = 0;
            iT4 = iT8;
            i8 = iT7;
            i9 = i4;
            iT5 = iT3;
            i10 = i7;
            while (true) {
                if (i10 >= iM) {
                    i11 = i8;
                    i12 = iT4;
                    iArrCopyOf = iArr;
                    iArrCopyOf2 = iArr2;
                    i13 = i7;
                    jArr4 = jArr3;
                    break;
                }
                j7 = j5;
                i16 = i7;
                zA = true;
                while (i16 == 0) {
                    zA = cVar.a();
                    if (!zA) {
                        break;
                        break;
                    }
                    int i510 = i8;
                    long j110 = cVar.f17382d;
                    i16 = cVar.f17381c;
                    j7 = j110;
                    i8 = i510;
                    iT4 = iT4;
                    iM = iM;
                }
                i17 = iM;
                i11 = i8;
                i12 = iT4;
                if (!zA) {
                    LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i10);
                    iArrCopyOf = Arrays.copyOf(iArr, i10);
                    jArr4 = jArrCopyOf3;
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                    iArrCopyOf2 = Arrays.copyOf(iArr2, i10);
                    iM = i10;
                    i13 = i16;
                    break;
                }
                iT6 = i5;
                if (aVar2 != null) {
                    while (iT6 == 0) {
                        iT6 = aVar2.t();
                        iD2 = aVar2.d();
                        iT--;
                    }
                    iT6--;
                }
                jArr3[i10] = j7;
                iG = dVar.g();
                iArr[i10] = iG;
                if (iG > i6) {
                    i6 = iG;
                }
                jArrCopyOf[i10] = j4 + ((long) iD2);
                if (aVar3 == null) {
                    i18 = 1;
                } else {
                    i18 = i2;
                }
                iArr2[i10] = i18;
                if (i10 == iT5) {
                    iArr2[i10] = 1;
                    i9--;
                    if (i9 > 0) {
                        aVar3.getClass();
                        iT5 = aVar3.t() - 1;
                    }
                }
                j4 += (long) iD;
                iT4 = i12 - 1;
                if (iT4 == 0) {
                    i8 = i11;
                } else {
                    i8 = i11;
                }
                int i511 = iD;
                long j111 = j7 + ((long) iArr[i10]);
                int i512 = i16 - 1;
                i10++;
                j5 = j111;
                iD = i511;
                iT5 = iT5;
                i7 = i512;
                i5 = iT6;
                iM = i17;
            }
            long j112 = j4 + ((long) iD2);
            if (aVar2 == null) {
                i14 = 1;
                break;
            }
            while (true) {
                if (iT <= 0) {
                    i14 = 1;
                    break;
                }
                if (aVar2.t() != 0) {
                    i14 = i2;
                    break;
                }
                aVar2.d();
                iT--;
            }
            if (i9 == 0) {
                int i513 = pVar.f17439a;
                if (i14 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb2 = new StringBuilder(str.length() + 262);
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(i513);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i9);
                androidx.compose.ui.unit.a.r(i12, i13, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb2);
                androidx.compose.ui.unit.a.r(i11, i5, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb2);
                sb2.append(str);
                LogInstrumentation.w("AtomParsers", sb2.toString());
            } else {
                int i514 = pVar.f17439a;
                if (i14 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb3 = new StringBuilder(str.length() + 262);
                sb3.append("Inconsistent stbl box for track ");
                sb3.append(i514);
                sb3.append(": remainingSynchronizationSamples ");
                sb3.append(i9);
                androidx.compose.ui.unit.a.r(i12, i13, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb3);
                androidx.compose.ui.unit.a.r(i11, i5, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb3);
                sb3.append(str);
                LogInstrumentation.w("AtomParsers", sb3.toString());
            }
            i15 = i6;
            jArr5 = jArr4;
            j6 = j112;
        } else {
            jArr3 = new long[iM];
            iArr = new int[iM];
            jArrCopyOf = new long[iM];
            iArr2 = new int[iM];
            iD = iT9;
            i5 = i2;
            iD2 = i5;
            i6 = iD2;
            i7 = i6;
            j4 = 0;
            j5 = 0;
            iT4 = iT8;
            i8 = iT7;
            i9 = i4;
            iT5 = iT3;
            i10 = i7;
            while (true) {
                if (i10 >= iM) {
                    i11 = i8;
                    i12 = iT4;
                    iArrCopyOf = iArr;
                    iArrCopyOf2 = iArr2;
                    i13 = i7;
                    jArr4 = jArr3;
                    break;
                }
                j7 = j5;
                i16 = i7;
                zA = true;
                while (i16 == 0) {
                    zA = cVar.a();
                    if (!zA) {
                        break;
                        break;
                    }
                    int i515 = i8;
                    long j113 = cVar.f17382d;
                    i16 = cVar.f17381c;
                    j7 = j113;
                    i8 = i515;
                    iT4 = iT4;
                    iM = iM;
                }
                i17 = iM;
                i11 = i8;
                i12 = iT4;
                if (!zA) {
                    LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf4 = Arrays.copyOf(jArr3, i10);
                    iArrCopyOf = Arrays.copyOf(iArr, i10);
                    jArr4 = jArrCopyOf4;
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                    iArrCopyOf2 = Arrays.copyOf(iArr2, i10);
                    iM = i10;
                    i13 = i16;
                    break;
                }
                iT6 = i5;
                if (aVar2 != null) {
                    while (iT6 == 0) {
                        iT6 = aVar2.t();
                        iD2 = aVar2.d();
                        iT--;
                    }
                    iT6--;
                }
                jArr3[i10] = j7;
                iG = dVar.g();
                iArr[i10] = iG;
                if (iG > i6) {
                    i6 = iG;
                }
                jArrCopyOf[i10] = j4 + ((long) iD2);
                if (aVar3 == null) {
                    i18 = 1;
                } else {
                    i18 = i2;
                }
                iArr2[i10] = i18;
                if (i10 == iT5) {
                    iArr2[i10] = 1;
                    i9--;
                    if (i9 > 0) {
                        aVar3.getClass();
                        iT5 = aVar3.t() - 1;
                    }
                }
                j4 += (long) iD;
                iT4 = i12 - 1;
                if (iT4 == 0) {
                    i8 = i11;
                } else {
                    i8 = i11;
                }
                int i516 = iD;
                long j114 = j7 + ((long) iArr[i10]);
                int i517 = i16 - 1;
                i10++;
                j5 = j114;
                iD = i516;
                iT5 = iT5;
                i7 = i517;
                i5 = iT6;
                iM = i17;
            }
            long j115 = j4 + ((long) iD2);
            if (aVar2 == null) {
                i14 = 1;
                break;
            }
            while (true) {
                if (iT <= 0) {
                    i14 = 1;
                    break;
                }
                if (aVar2.t() != 0) {
                    i14 = i2;
                    break;
                }
                aVar2.d();
                iT--;
            }
            if (i9 == 0) {
                int i518 = pVar.f17439a;
                if (i14 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb4 = new StringBuilder(str.length() + 262);
                sb4.append("Inconsistent stbl box for track ");
                sb4.append(i518);
                sb4.append(": remainingSynchronizationSamples ");
                sb4.append(i9);
                androidx.compose.ui.unit.a.r(i12, i13, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb4);
                androidx.compose.ui.unit.a.r(i11, i5, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb4);
                sb4.append(str);
                LogInstrumentation.w("AtomParsers", sb4.toString());
            } else {
                int i519 = pVar.f17439a;
                if (i14 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb5 = new StringBuilder(str.length() + 262);
                sb5.append("Inconsistent stbl box for track ");
                sb5.append(i519);
                sb5.append(": remainingSynchronizationSamples ");
                sb5.append(i9);
                androidx.compose.ui.unit.a.r(i12, i13, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb5);
                androidx.compose.ui.unit.a.r(i11, i5, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb5);
                sb5.append(str);
                LogInstrumentation.w("AtomParsers", sb5.toString());
            }
            i15 = i6;
            jArr5 = jArr4;
            j6 = j115;
        }
        J = x.J(j6, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c);
        if (jArr2 == 0) {
            x.K(jArrCopyOf, j2);
            return new s(pVar, jArr5, iArrCopyOf, i15, jArrCopyOf, iArrCopyOf2, J);
        }
        long[] jArr19 = jArr5;
        int[] iArr110 = iArrCopyOf;
        i19 = iM;
        j8 = j6;
        jArr6 = jArrCopyOf;
        iArr3 = iArrCopyOf2;
        i20 = i15;
        jArr7 = jArr2;
        if (jArr7.length == 1) {
            i21 = i3;
            if (i21 == 1) {
                j9 = j8;
            } else {
                j9 = j8;
            }
        } else {
            j9 = j8;
            i21 = i3;
        }
        jArr8 = jArr19;
        iArr4 = iArr110;
        i22 = 1;
        if (jArr7.length == 1) {
            if (jArr7[0] == 0) {
                jArr.getClass();
                j13 = jArr[0];
                while (i34 < jArr6.length) {
                    jArr6[i34] = x.J(jArr6[i34] - j13, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c);
                }
                return new s(pVar, jArr8, iArr4, i20, jArr6, iArr3, x.J(j9 - j13, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c));
            }
            i22 = 1;
        }
        if (i21 == i22) {
            z2 = true;
        } else {
            z2 = false;
        }
        iArr5 = new int[jArr7.length];
        iArr6 = new int[jArr7.length];
        jArr.getClass();
        i23 = 0;
        z3 = false;
        i24 = 0;
        i25 = 0;
        while (i23 < jArr7.length) {
            iArr13 = iArr5;
            iArr14 = iArr6;
            j12 = jArr[i23];
            if (j12 != -1) {
                long J6 = x.J(jArr7[i23], pVar.f17440c, pVar.f17441d);
                iArr13[i23] = x.e(jArr6, j12, true);
                iArr14[i23] = x.b(jArr6, j12 + J6, z2);
                while (true) {
                    i32 = iArr13[i23];
                    i33 = iArr14[i23];
                    if (i32 >= i33) {
                        break;
                    }
                    break;
                    break;
                    iArr13[i23] = i32 + 1;
                }
                int i65 = (i33 - i32) + i24;
                if (i25 != i32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z3 = z6 | z3;
                i25 = i33;
                i24 = i65;
            }
            i23++;
            i20 = i20;
            iArr5 = iArr13;
            iArr6 = iArr14;
            iArr4 = iArr4;
        }
        iArr7 = iArr4;
        i26 = i20;
        iArr8 = iArr5;
        iArr9 = iArr6;
        if (i24 != i19) {
            z4 = true;
        } else {
            z4 = false;
        }
        z5 = z3 | z4;
        if (z5) {
            jArr9 = new long[i24];
        } else {
            jArr9 = jArr8;
        }
        if (z5) {
            iArr10 = new int[i24];
        } else {
            iArr10 = iArr7;
        }
        if (z5 != 0) {
            i27 = 0;
        } else {
            i27 = i26;
        }
        if (z5 != 0) {
            iArr11 = new int[i24];
        } else {
            iArr11 = iArr3;
        }
        jArr10 = new long[i24];
        int i66 = i27;
        i28 = 0;
        i29 = 0;
        j10 = 0;
        while (i28 < jArr7.length) {
            j11 = jArr[i28];
            long[] jArr110 = jArr7;
            i30 = iArr8[i28];
            jArr11 = jArr6;
            i31 = iArr9[i28];
            if (z5) {
                int i67 = i31 - i30;
                System.arraycopy(jArr8, i30, jArr9, i29, i67);
                iArr12 = iArr7;
                System.arraycopy(iArr12, i30, iArr10, i29, i67);
                System.arraycopy(iArr3, i30, iArr11, i29, i67);
            } else {
                iArr12 = iArr7;
            }
            while (i30 < i31) {
                int[] iArr111 = iArr12;
                int[] iArr112 = iArr10;
                long[] jArr111 = jArr9;
                int i68 = i31;
                long j23 = j3;
                jArr10[i29] = x.J(j10, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17441d) + x.J(Math.max(j23, jArr11[i30] - j11), Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17440c);
                if (!z5) {
                }
                i29++;
                i30++;
                j3 = j23;
                iArr10 = iArr112;
                jArr9 = jArr111;
                iArr12 = iArr111;
                i31 = i68;
            }
            iArr7 = iArr12;
            j10 += jArr110[i28];
            i28++;
            iArr10 = iArr10;
            jArr7 = jArr110;
            jArr6 = jArr11;
            jArr9 = jArr9;
            jArr8 = jArr8;
            z5 = z5;
        }
        return new s(pVar, jArr9, iArr10, i66, jArr10, iArr11, x.J(j10, Constants.Network.MAX_PAYLOAD_SIZE, pVar.f17441d));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0213  */
    /* JADX WARN: Code duplicated, block: B:133:0x0270  */
    /* JADX WARN: Code duplicated, block: B:328:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:330:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:331:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:334:0x05de  */
    /* JADX WARN: Code duplicated, block: B:336:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:338:0x0602  */
    /* JADX WARN: Code duplicated, block: B:342:0x060c A[PHI: r0
  0x060c: PHI (r0v35 int) = (r0v34 int), (r0v86 int) binds: [B:337:0x0600, B:341:0x0609] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:345:0x061d  */
    /* JADX WARN: Code duplicated, block: B:347:0x0644  */
    /* JADX WARN: Code duplicated, block: B:350:0x066c  */
    /* JADX WARN: Code duplicated, block: B:352:0x0673  */
    /* JADX WARN: Code duplicated, block: B:354:0x069c  */
    /* JADX WARN: Code duplicated, block: B:366:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:369:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:371:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:373:0x0704  */
    /* JADX WARN: Code duplicated, block: B:374:0x0708  */
    /* JADX WARN: Code duplicated, block: B:376:0x0723  */
    /* JADX WARN: Code duplicated, block: B:378:0x0728 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x072a  */
    /* JADX WARN: Code duplicated, block: B:382:0x074a  */
    /* JADX WARN: Code duplicated, block: B:384:0x074f  */
    /* JADX WARN: Code duplicated, block: B:385:0x076d  */
    /* JADX WARN: Code duplicated, block: B:387:0x0772  */
    /* JADX WARN: Code duplicated, block: B:388:0x078b  */
    /* JADX WARN: Code duplicated, block: B:390:0x0790  */
    /* JADX WARN: Code duplicated, block: B:391:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:393:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:395:0x080d  */
    /* JADX WARN: Code duplicated, block: B:398:0x0814  */
    /* JADX WARN: Code duplicated, block: B:400:0x0817  */
    /* JADX WARN: Code duplicated, block: B:402:0x081b  */
    /* JADX WARN: Code duplicated, block: B:404:0x081e  */
    /* JADX WARN: Code duplicated, block: B:408:0x0827  */
    /* JADX WARN: Code duplicated, block: B:410:0x0830  */
    /* JADX WARN: Code duplicated, block: B:411:0x0832  */
    /* JADX WARN: Code duplicated, block: B:415:0x0840 A[LOOP:4: B:406:0x0823->B:415:0x0840, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:418:0x0847  */
    /* JADX WARN: Code duplicated, block: B:420:0x0855  */
    /* JADX WARN: Code duplicated, block: B:422:0x085d  */
    /* JADX WARN: Code duplicated, block: B:423:0x0874  */
    /* JADX WARN: Code duplicated, block: B:425:0x087a A[PHI: r2
  0x087a: PHI (r2v82 ??) = (r2v139 ??), (r2v140 ??) binds: [B:417:0x0845, B:419:0x0853] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:434:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:436:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:438:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:439:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:441:0x0910  */
    /* JADX WARN: Code duplicated, block: B:443:0x0917  */
    /* JADX WARN: Code duplicated, block: B:446:0x0925  */
    /* JADX WARN: Code duplicated, block: B:447:0x0928  */
    /* JADX WARN: Code duplicated, block: B:449:0x092d  */
    /* JADX WARN: Code duplicated, block: B:450:0x092f  */
    /* JADX WARN: Code duplicated, block: B:454:0x094e  */
    /* JADX WARN: Code duplicated, block: B:456:0x095d  */
    /* JADX WARN: Code duplicated, block: B:460:0x0976  */
    /* JADX WARN: Code duplicated, block: B:461:0x0978  */
    /* JADX WARN: Code duplicated, block: B:464:0x0987 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:465:0x0989  */
    /* JADX WARN: Code duplicated, block: B:467:0x098c  */
    /* JADX WARN: Code duplicated, block: B:470:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:475:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:477:0x09c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:478:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:480:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:483:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:485:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:487:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:489:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:612:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:616:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:617:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:619:0x0c99  */
    /* JADX WARN: Code duplicated, block: B:621:0x0c9f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:624:0x0ca4  */
    /* JADX WARN: Code duplicated, block: B:627:0x0cac  */
    /* JADX WARN: Code duplicated, block: B:628:0x0cb1  */
    /* JADX WARN: Code duplicated, block: B:635:0x0cf3  */
    /* JADX WARN: Code duplicated, block: B:637:0x0cfe  */
    /* JADX WARN: Code duplicated, block: B:639:0x0d07  */
    /* JADX WARN: Code duplicated, block: B:640:0x0d0b  */
    /* JADX WARN: Code duplicated, block: B:642:0x0d25  */
    /* JADX WARN: Code duplicated, block: B:644:0x0d28  */
    /* JADX WARN: Code duplicated, block: B:645:0x0d2d  */
    /* JADX WARN: Code duplicated, block: B:648:0x0d35  */
    /* JADX WARN: Code duplicated, block: B:649:0x0d3a  */
    /* JADX WARN: Code duplicated, block: B:652:0x0d47 A[LOOP:7: B:641:0x0d23->B:652:0x0d47, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:657:0x0d5e  */
    /* JADX WARN: Code duplicated, block: B:659:0x0d6e  */
    /* JADX WARN: Code duplicated, block: B:663:0x0d7b  */
    /* JADX WARN: Code duplicated, block: B:673:0x0730 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x0d4e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x0815 A[EDGE_INSN: B:689:0x0815->B:399:0x0815 BREAK  A[LOOP:4: B:406:0x0823->B:415:0x0840], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0c5f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0133  */
    /* JADX WARN: Code duplicated, block: B:76:0x0138  */
    /* JADX WARN: Code duplicated, block: B:77:0x013b  */
    /* JADX WARN: Code duplicated, block: B:80:0x014e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0151  */
    /* JADX WARN: Code duplicated, block: B:85:0x0162  */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    /* JADX WARN: Code duplicated, block: B:89:0x0199  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0205  */
    /* JADX WARN: Code duplicated, block: B:98:0x020f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r2v137 */
    /* JADX WARN: Type inference failed for: r2v138 */
    /* JADX WARN: Type inference failed for: r2v139 */
    /* JADX WARN: Type inference failed for: r2v140 */
    /* JADX WARN: Type inference failed for: r2v79, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v84, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r30v2, types: [long[]] */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [long[]] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r42v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57, types: [com.google.android.exoplayer2.drm.DrmInitData] */
    /* JADX WARN: Type inference failed for: r9v76 */
    public static ArrayList e(a aVar, com.google.android.exoplayer2.extractor.p pVar, long j2, DrmInitData drmInitData, boolean z, boolean z2, com.google.common.base.j jVar) {
        int i2;
        long jR;
        int i3;
        int i4;
        long j3;
        com.bumptech.glide.util.a aVar2;
        int i5;
        long jR2;
        int iD;
        int i6;
        int i7;
        Pair pairCreate;
        com.bumptech.glide.util.a aVar3;
        String str;
        int iD2;
        q[] qVarArr;
        long j4;
        int i8;
        int i9;
        int i10;
        o0 o0Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pair;
        int i11;
        a aVar4;
        int i12;
        q[] qVarArr2;
        int i13;
        ?? r31;
        ?? r30;
        a aVarE;
        b bVarF;
        com.bumptech.glide.util.a aVar5;
        int iD3;
        int iT;
        long[] jArr;
        long[] jArr2;
        int i14;
        Pair pairCreate2;
        long jR3;
        long jD;
        int i15;
        int iD4;
        boolean z3;
        String str2;
        int iD5;
        int i16;
        int i17;
        int iV;
        int iV2;
        int i18;
        int i19;
        int i20;
        DrmInitData drmInitDataA;
        String str3;
        int i21;
        String str4;
        float f2;
        int i22;
        int i23;
        int i24;
        String str5;
        byte[] bArr;
        ByteBuffer byteBuffer;
        int i25;
        int i26;
        boolean z4;
        int i27;
        List listO;
        List list;
        int i28;
        int i29;
        DrmInitData drmInitData2;
        float f3;
        byte[] bArr2;
        int i30;
        int i31;
        int i32;
        byte[] bArrArray;
        int i33;
        int iD6;
        boolean z5;
        int iD7;
        DrmInitData drmInitData3;
        float fT;
        byte[] bArr3;
        com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a aVarC;
        int i34;
        byte[] bArrCopyOfRange;
        boolean z6;
        com.google.android.exoplayer2.video.f fVarA;
        List list2;
        int i35;
        String str6;
        String str7;
        boolean z7;
        com.google.android.exoplayer2.video.a aVarA;
        Pair pairC;
        int iV3;
        int i36;
        int i37;
        int iRound;
        int i38;
        int i39;
        ?? r9;
        Object obj;
        int i40;
        Object obj2;
        List listO2;
        Object obj3;
        int iIntValue;
        int i41;
        int i42;
        ?? r2;
        List list3;
        ?? r42;
        int i43;
        int iD8;
        boolean z8;
        int iD9;
        List list4;
        int i44;
        int i45;
        Object obj4;
        String str8;
        int i46;
        boolean z9;
        int iD10;
        boolean z10;
        byte[] bArr4;
        Object obj5;
        int i47;
        o0 o0Var2;
        int iQ;
        int i48;
        String str9;
        Object obj6;
        Object obj7;
        int iQ2;
        int i49;
        Object obj8;
        List listO3;
        long j5;
        ArrayList arrayList3;
        a aVar6 = aVar;
        ArrayList arrayList4 = aVar6.f17378e;
        ArrayList arrayList5 = new ArrayList();
        int i50 = 0;
        while (i50 < arrayList4.size()) {
            a aVar7 = (a) arrayList4.get(i50);
            if (aVar7.b != 1953653099) {
                arrayList = arrayList4;
                arrayList3 = arrayList5;
                i11 = i50;
            } else {
                b bVarF2 = aVar6.f(1836476516);
                bVarF2.getClass();
                a aVarE2 = aVar7.e(1835297121);
                aVarE2.getClass();
                b bVarF3 = aVarE2.f(1751411826);
                bVarF3.getClass();
                com.bumptech.glide.util.a aVar8 = bVarF3.f17379c;
                aVar8.A(16);
                int iD11 = aVar8.d();
                if (iD11 == 1936684398) {
                    i2 = 1;
                } else if (iD11 == 1986618469) {
                    i2 = 2;
                } else if (iD11 == 1952807028 || iD11 == 1935832172 || iD11 == 1937072756 || iD11 == 1668047728) {
                    i2 = 3;
                } else {
                    i2 = iD11 == 1835365473 ? 5 : -1;
                }
                ArrayList arrayList6 = null;
                p pVar2 = null;
                if (i2 == -1) {
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    i11 = i50;
                } else {
                    b bVarF4 = aVar7.f(1953196132);
                    bVarF4.getClass();
                    com.bumptech.glide.util.a aVar9 = bVarF4.f17379c;
                    aVar9.A(8);
                    int iD12 = com.google.android.exoplayer2.decoder.a.d(aVar9.d());
                    aVar9.B(iD12 == 0 ? 8 : 16);
                    int iD13 = aVar9.d();
                    aVar9.B(4);
                    int i51 = aVar9.b;
                    int i52 = iD12 == 0 ? 4 : 8;
                    int i53 = 0;
                    while (true) {
                        if (i53 >= i52) {
                            aVar9.B(i52);
                        } else {
                            if (aVar9.f15602a[i51 + i53] != -1) {
                                jR = iD12 == 0 ? aVar9.r() : aVar9.u();
                                if (jR != 0) {
                                    break;
                                }
                                break;
                            }
                            i53++;
                        }
                        jR = -9223372036854775807L;
                        break;
                    }
                    aVar9.B(16);
                    int iD14 = aVar9.d();
                    int iD15 = aVar9.d();
                    aVar9.B(4);
                    int iD16 = aVar9.d();
                    int iD17 = aVar9.d();
                    if (iD14 == 0 && iD15 == 65536) {
                        i3 = -65536;
                        if (iD16 == -65536 && iD17 == 0) {
                            i4 = 90;
                        }
                        if (j2 == -9223372036854775807L) {
                            j3 = jR;
                        } else {
                            j3 = j2;
                        }
                        aVar2 = bVarF2.f17379c;
                        aVar2.A(8);
                        if (com.google.android.exoplayer2.decoder.a.d(aVar2.d()) == 0) {
                            i5 = 8;
                        } else {
                            i5 = 16;
                        }
                        aVar2.B(i5);
                        jR2 = aVar2.r();
                        long J = j3 != -9223372036854775807L ? x.J(j3, Constants.Network.MAX_PAYLOAD_SIZE, jR2) : -9223372036854775807L;
                        a aVarE3 = aVarE2.e(1835626086);
                        aVarE3.getClass();
                        a aVarE4 = aVarE3.e(1937007212);
                        aVarE4.getClass();
                        b bVarF5 = aVarE2.f(1835296868);
                        bVarF5.getClass();
                        com.bumptech.glide.util.a aVar10 = bVarF5.f17379c;
                        aVar10.A(8);
                        iD = com.google.android.exoplayer2.decoder.a.d(aVar10.d());
                        if (iD == 0) {
                            i6 = 8;
                        } else {
                            i6 = 16;
                        }
                        aVar10.B(i6);
                        long jR4 = aVar10.r();
                        if (iD == 0) {
                            i7 = 4;
                        } else {
                            i7 = 8;
                        }
                        aVar10.B(i7);
                        int iV4 = aVar10.v();
                        StringBuilder sb = new StringBuilder(3);
                        sb.append((char) (((iV4 >> 10) & 31) + 96));
                        sb.append((char) (((iV4 >> 5) & 31) + 96));
                        sb.append((char) ((iV4 & 31) + 96));
                        pairCreate = Pair.create(Long.valueOf(jR4), sb.toString());
                        b bVarF6 = aVarE4.f(1937011556);
                        bVarF6.getClass();
                        aVar3 = bVarF6.f17379c;
                        str = (String) pairCreate.second;
                        aVar3.A(12);
                        iD2 = aVar3.d();
                        qVarArr = new q[iD2];
                        j4 = J;
                        i8 = 0;
                        i9 = 0;
                        i10 = 0;
                        o0Var = null;
                        while (i8 < iD2) {
                            i15 = aVar3.b;
                            iD4 = aVar3.d();
                            ArrayList arrayList7 = arrayList4;
                            if (iD4 > 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            int i54 = i50;
                            str2 = "childAtomSize must be positive";
                            com.facebook.appevents.ml.g.q("childAtomSize must be positive", z3);
                            iD5 = aVar3.d();
                            int i55 = iD2;
                            if (iD5 != 1635148593 || iD5 == 1635148595 || iD5 == 1701733238 || iD5 == 1831958048 || iD5 == 1836070006 || iD5 == 1752589105 || iD5 == 1751479857 || iD5 == 1932670515 || iD5 == 1211250227 || iD5 == 1987063864 || iD5 == 1987063865 || iD5 == 1635135537 || iD5 == 1685479798 || iD5 == 1685479729 || iD5 == 1685481573 || iD5 == 1685481521) {
                                i16 = i4;
                                arrayList5 = arrayList5;
                                pairCreate = pairCreate;
                                aVar7 = aVar7;
                                qVarArr = qVarArr;
                                i8 = i8;
                                i17 = iD13;
                                aVar3.A(i15 + 16);
                                aVar3.B(16);
                                iV = aVar3.v();
                                iV2 = aVar3.v();
                                aVar3.B(50);
                                i18 = aVar3.b;
                                if (iD5 == 1701733238) {
                                    i19 = i15;
                                    i20 = iD4;
                                    pairC = c(aVar3, i19, i20);
                                    if (pairC != null) {
                                        iD5 = ((Integer) pairC.first).intValue();
                                        if (drmInitData == null) {
                                            drmInitDataA = null;
                                        } else {
                                            drmInitDataA = drmInitData.a(((q) pairC.second).b);
                                        }
                                        qVarArr[i8] = (q) pairC.second;
                                    } else {
                                        drmInitDataA = drmInitData;
                                    }
                                    aVar3.A(i18);
                                } else {
                                    i19 = i15;
                                    i20 = iD4;
                                    drmInitDataA = drmInitData;
                                }
                                if (iD5 == 1831958048) {
                                    str3 = "video/mpeg";
                                } else if (iD5 == 1211250227) {
                                    str3 = "video/3gpp";
                                } else {
                                    str3 = null;
                                }
                                i21 = i19;
                                str = str;
                                str4 = str3;
                                f2 = 1.0f;
                                i22 = i10;
                                i23 = -1;
                                i24 = -1;
                                str5 = null;
                                bArr = null;
                                byteBuffer = null;
                                i25 = -1;
                                i26 = -1;
                                z4 = false;
                                i27 = i18;
                                listO = null;
                                while (true) {
                                    if (i27 - i21 >= i20) {
                                        i24 = i24;
                                        break;
                                    }
                                    aVar3.A(i27);
                                    i33 = aVar3.b;
                                    int i56 = i27;
                                    iD6 = aVar3.d();
                                    i24 = i24;
                                    if (iD6 != 0 && aVar3.b - i21 == i20) {
                                        break;
                                    }
                                    if (iD6 > 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    com.facebook.appevents.ml.g.q(str2, z5);
                                    iD7 = aVar3.d();
                                    String str10 = str2;
                                    if (iD7 == 1635148611) {
                                        if (str4 == null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        com.facebook.appevents.ml.g.q(null, z7);
                                        aVar3.A(i33 + 8);
                                        aVarA = com.google.android.exoplayer2.video.a.a(aVar3);
                                        list2 = aVarA.f19783a;
                                        i35 = aVarA.b;
                                        if (!z4) {
                                            f2 = aVarA.f19786e;
                                        }
                                        str6 = aVarA.f19787f;
                                        str7 = "video/avc";
                                    } else {
                                        if (iD7 == 1752589123) {
                                            if (str4 == null) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            com.facebook.appevents.ml.g.q(null, z6);
                                            aVar3.A(i33 + 8);
                                            fVarA = com.google.android.exoplayer2.video.f.a(aVar3);
                                            list2 = fVarA.f19807a;
                                            i35 = fVarA.b;
                                            if (!z4) {
                                                f2 = fVarA.f19808c;
                                            }
                                            str6 = fVarA.f19809d;
                                            str7 = "video/hevc";
                                        } else {
                                            if (iD7 != 1685480259 || iD7 == 1685485123) {
                                                iD5 = iD5;
                                                listO = listO;
                                                i23 = i23;
                                                i20 = i20;
                                                drmInitData3 = drmInitDataA;
                                                fT = f2;
                                                bArr3 = bArr;
                                                aVarC = com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a.c(aVar3);
                                                if (aVarC != null) {
                                                    str5 = aVarC.f14652a;
                                                    str4 = "video/dolby-vision";
                                                }
                                            } else {
                                                if (iD7 == 1987076931) {
                                                    com.facebook.appevents.ml.g.q(null, str4 == null);
                                                    str4 = iD5 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                } else if (iD7 == 1635135811) {
                                                    com.facebook.appevents.ml.g.q(null, str4 == null);
                                                    str4 = "video/av01";
                                                } else if (iD7 == 1668050025) {
                                                    ByteBuffer byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    byteBufferOrder.position(21);
                                                    byteBufferOrder.putShort(aVar3.n());
                                                    byteBufferOrder.putShort(aVar3.n());
                                                    byteBuffer = byteBufferOrder;
                                                } else {
                                                    if (iD7 == 1835295606) {
                                                        ByteBuffer byteBufferOrder2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                        short sN = aVar3.n();
                                                        short sN2 = aVar3.n();
                                                        iD5 = iD5;
                                                        short sN3 = aVar3.n();
                                                        i20 = i20;
                                                        short sN4 = aVar3.n();
                                                        drmInitData3 = drmInitDataA;
                                                        short sN5 = aVar3.n();
                                                        listO = listO;
                                                        short sN6 = aVar3.n();
                                                        i23 = i23;
                                                        short sN7 = aVar3.n();
                                                        bArr3 = bArr;
                                                        short sN8 = aVar3.n();
                                                        long jR5 = aVar3.r();
                                                        long jR6 = aVar3.r();
                                                        fT = f2;
                                                        byteBufferOrder2.position(1);
                                                        byteBufferOrder2.putShort(sN5);
                                                        byteBufferOrder2.putShort(sN6);
                                                        byteBufferOrder2.putShort(sN);
                                                        byteBufferOrder2.putShort(sN2);
                                                        byteBufferOrder2.putShort(sN3);
                                                        byteBufferOrder2.putShort(sN4);
                                                        byteBufferOrder2.putShort(sN7);
                                                        byteBufferOrder2.putShort(sN8);
                                                        byteBufferOrder2.putShort((short) (jR5 / 10000));
                                                        byteBufferOrder2.putShort((short) (jR6 / 10000));
                                                        byteBuffer = byteBufferOrder2;
                                                    } else {
                                                        iD5 = iD5;
                                                        listO = listO;
                                                        i23 = i23;
                                                        i20 = i20;
                                                        drmInitData3 = drmInitDataA;
                                                        fT = f2;
                                                        bArr3 = bArr;
                                                        if (iD7 == 1681012275) {
                                                            com.facebook.appevents.ml.g.q(null, str4 == null);
                                                            str4 = "video/3gpp";
                                                        } else if (iD7 == 1702061171) {
                                                            com.facebook.appevents.ml.g.q(null, str4 == null);
                                                            Pair pairA = a(i33, aVar3);
                                                            String str11 = (String) pairA.first;
                                                            byte[] bArr5 = (byte[]) pairA.second;
                                                            if (bArr5 != null) {
                                                                listO = ImmutableList.o(bArr5);
                                                            }
                                                            str4 = str11;
                                                            bArr = bArr3;
                                                        } else if (iD7 == 1885434736) {
                                                            aVar3.A(i33 + 8);
                                                            fT = aVar3.t() / aVar3.t();
                                                            i24 = i24;
                                                            i23 = i23;
                                                            bArr = bArr3;
                                                            z4 = true;
                                                        } else if (iD7 == 1937126244) {
                                                            int i57 = i33 + 8;
                                                            while (true) {
                                                                if (i57 - i33 >= iD6) {
                                                                    bArrCopyOfRange = null;
                                                                    break;
                                                                }
                                                                aVar3.A(i57);
                                                                int iD18 = aVar3.d();
                                                                if (aVar3.d() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(aVar3.f15602a, i57, iD18 + i57);
                                                                    break;
                                                                }
                                                                i57 += iD18;
                                                            }
                                                            bArr = bArrCopyOfRange;
                                                        } else if (iD7 == 1936995172) {
                                                            int iQ3 = aVar3.q();
                                                            aVar3.B(3);
                                                            if (iQ3 == 0) {
                                                                int iQ4 = aVar3.q();
                                                                if (iQ4 == 0) {
                                                                    i23 = 0;
                                                                } else if (iQ4 == 1) {
                                                                    i23 = 1;
                                                                } else if (iQ4 == 2) {
                                                                    i23 = 2;
                                                                } else if (iQ4 == 3) {
                                                                    i23 = 3;
                                                                }
                                                            }
                                                            i24 = i24;
                                                            i23 = i23;
                                                            bArr = bArr3;
                                                        } else if (iD7 == 1668246642) {
                                                            int iD19 = aVar3.d();
                                                            if (iD19 == 1852009592 || iD19 == 1852009571) {
                                                                int iV5 = aVar3.v();
                                                                int iV6 = aVar3.v();
                                                                aVar3.B(2);
                                                                boolean z11 = iD6 == 19 && (aVar3.q() & 128) != 0;
                                                                int iA = com.google.android.exoplayer2.video.b.a(iV5);
                                                                int i58 = z11 ? 1 : 2;
                                                                if (iV6 != 1) {
                                                                    if (iV6 != 16) {
                                                                        i34 = 7;
                                                                        if (iV6 != 18) {
                                                                            if (iV6 != 6 && iV6 != 7) {
                                                                                i34 = -1;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        i34 = 6;
                                                                    }
                                                                    i25 = i34;
                                                                    i26 = i58;
                                                                    i23 = i23;
                                                                    bArr = bArr3;
                                                                    i24 = iA;
                                                                }
                                                                i34 = 3;
                                                                i25 = i34;
                                                                i26 = i58;
                                                                i23 = i23;
                                                                bArr = bArr3;
                                                                i24 = iA;
                                                            } else {
                                                                String strB = com.google.android.exoplayer2.decoder.a.b(iD19);
                                                                LogInstrumentation.w("AtomParsers", strB.length() != 0 ? "Unsupported color type: ".concat(strB) : new String("Unsupported color type: "));
                                                            }
                                                        }
                                                    }
                                                    i23 = i23;
                                                    bArr = bArr3;
                                                }
                                                drmInitData3 = drmInitDataA;
                                                fT = f2;
                                            }
                                            i24 = i24;
                                            i23 = i23;
                                            bArr = bArr3;
                                        }
                                        i27 = i56 + iD6;
                                        str2 = str10;
                                        iD5 = iD5;
                                        i20 = i20;
                                        drmInitDataA = drmInitData3;
                                        listO = listO;
                                        f2 = fT;
                                    }
                                    iD5 = iD5;
                                    str5 = str6;
                                    listO = list2;
                                    i22 = i35;
                                    str4 = str7;
                                    drmInitData3 = drmInitDataA;
                                    fT = f2;
                                    i27 = i56 + iD6;
                                    str2 = str10;
                                    iD5 = iD5;
                                    i20 = i20;
                                    drmInitDataA = drmInitData3;
                                    listO = listO;
                                    f2 = fT;
                                }
                                list = listO;
                                i28 = i23;
                                i29 = i20;
                                drmInitData2 = drmInitDataA;
                                f3 = f2;
                                bArr2 = bArr;
                                if (str4 == null) {
                                    i4 = i16;
                                } else {
                                    n0 n0Var = new n0();
                                    n0Var.f18058a = Integer.toString(i17);
                                    n0Var.f18067k = str4;
                                    n0Var.f18064h = str5;
                                    n0Var.p = iV;
                                    n0Var.q = iV2;
                                    n0Var.t = f3;
                                    i4 = i16;
                                    n0Var.s = i4;
                                    n0Var.u = bArr2;
                                    n0Var.v = i28;
                                    n0Var.f18069m = list;
                                    n0Var.n = drmInitData2;
                                    i30 = i24;
                                    if (i30 == -1) {
                                        i32 = i26;
                                        i31 = i25;
                                        if (i32 == -1 || i31 != -1 || byteBuffer != null) {
                                        }
                                        o0Var = new o0(n0Var);
                                    } else {
                                        i31 = i25;
                                        i32 = i26;
                                    }
                                    if (byteBuffer != null) {
                                        bArrArray = byteBuffer.array();
                                    } else {
                                        bArrArray = null;
                                    }
                                    n0Var.w = new com.google.android.exoplayer2.video.b(i30, bArrArray, i32, i31);
                                    o0Var = new o0(n0Var);
                                }
                                i10 = i22;
                            } else if (iD5 == 1836069985 || iD5 == 1701733217 || iD5 == 1633889587 || iD5 == 1700998451 || iD5 == 1633889588 || iD5 == 1835823201 || iD5 == 1685353315 || iD5 == 1685353317 || iD5 == 1685353320 || iD5 == 1685353324 || iD5 == 1685353336 || iD5 == 1935764850 || iD5 == 1935767394 || iD5 == 1819304813 || iD5 == 1936684916 || iD5 == 1953984371 || iD5 == 778924082 || iD5 == 778924083 || iD5 == 1835557169 || iD5 == 1835560241 || iD5 == 1634492771 || iD5 == 1634492791 || iD5 == 1970037111 || iD5 == 1332770163 || iD5 == 1716281667) {
                                qVarArr = qVarArr;
                                i8 = i8;
                                int[] iArr = com.google.android.exoplayer2.audio.c.f16944d;
                                int[] iArr2 = com.google.android.exoplayer2.audio.c.b;
                                aVar3.A(i15 + 16);
                                if (z2) {
                                    iV3 = aVar3.v();
                                    aVar3.B(6);
                                } else {
                                    aVar3.B(8);
                                    iV3 = 0;
                                }
                                if (iV3 == 0 || iV3 == 1) {
                                    int iV7 = aVar3.v();
                                    aVar3.B(6);
                                    byte[] bArr6 = aVar3.f15602a;
                                    int i59 = aVar3.b;
                                    i36 = iV7;
                                    int i60 = i59 + 1;
                                    aVar3.b = i60;
                                    int i61 = (bArr6[i59] & 255) << 8;
                                    aVar3.b = i59 + 2;
                                    int i62 = i61 | (bArr6[i60] & 255);
                                    aVar3.b = i59 + 4;
                                    aVar3.A(i59);
                                    int iD20 = aVar3.d();
                                    if (iV3 == 1) {
                                        aVar3.B(16);
                                    }
                                    i37 = iD20;
                                    iRound = i62;
                                } else {
                                    if (iV3 == 2) {
                                        aVar3.B(16);
                                        iRound = (int) Math.round(Double.longBitsToDouble(aVar3.k()));
                                        int iT2 = aVar3.t();
                                        aVar3.B(20);
                                        i36 = iT2;
                                        i37 = 0;
                                    } else {
                                        i39 = i4;
                                        arrayList5 = arrayList5;
                                        pairCreate = pairCreate;
                                        aVar7 = aVar7;
                                        i21 = i15;
                                        i17 = iD13;
                                        i38 = iD4;
                                    }
                                    str = str;
                                    i4 = i39;
                                    i29 = i38;
                                }
                                int i63 = aVar3.b;
                                int i64 = iRound;
                                if (iD5 == 1701733217) {
                                    Pair pairC2 = c(aVar3, i15, iD4);
                                    if (pairC2 != null) {
                                        int iIntValue2 = ((Integer) pairC2.first).intValue();
                                        Object objA = drmInitData == null ? arrayList6 : drmInitData.a(((q) pairC2.second).b);
                                        qVarArr[i8] = (q) pairC2.second;
                                        obj8 = objA;
                                        iD5 = iIntValue2;
                                    } else {
                                        obj8 = drmInitData;
                                    }
                                    aVar3.A(i63);
                                    r9 = obj8;
                                } else {
                                    r9 = drmInitData;
                                }
                                String str12 = "audio/ac3";
                                i17 = iD13;
                                if (iD5 == 1633889587) {
                                    obj2 = "audio/ac3";
                                } else if (iD5 == 1700998451) {
                                    obj2 = "audio/eac3";
                                } else if (iD5 == 1633889588) {
                                    obj2 = "audio/ac4";
                                } else if (iD5 == 1685353315) {
                                    obj2 = "audio/vnd.dts";
                                } else if (iD5 == 1685353320 || iD5 == 1685353324) {
                                    obj2 = "audio/vnd.dts.hd";
                                } else if (iD5 == 1685353317) {
                                    obj2 = "audio/vnd.dts.hd;profile=lbr";
                                } else if (iD5 == 1685353336) {
                                    obj2 = "audio/vnd.dts.uhd;profile=p2";
                                } else if (iD5 == 1935764850) {
                                    obj2 = "audio/3gpp";
                                } else if (iD5 == 1935767394) {
                                    obj2 = "audio/amr-wb";
                                } else {
                                    if (iD5 == 1819304813 || iD5 == 1936684916) {
                                        obj = "audio/raw";
                                        i40 = 2;
                                    } else if (iD5 == 1953984371) {
                                        i40 = 268435456;
                                        obj = "audio/raw";
                                    } else if (iD5 == 778924082 || iD5 == 778924083) {
                                        obj2 = "audio/mpeg";
                                    } else if (iD5 == 1835557169) {
                                        obj2 = "audio/mha1";
                                    } else if (iD5 == 1835560241) {
                                        obj2 = "audio/mhm1";
                                    } else if (iD5 == 1634492771) {
                                        obj2 = "audio/alac";
                                    } else if (iD5 == 1634492791) {
                                        obj2 = "audio/g711-alaw";
                                    } else if (iD5 == 1970037111) {
                                        obj2 = "audio/g711-mlaw";
                                    } else if (iD5 == 1332770163) {
                                        obj2 = "audio/opus";
                                    } else if (iD5 == 1716281667) {
                                        obj2 = "audio/flac";
                                    } else {
                                        obj2 = iD5 == 1835823201 ? "audio/true-hd" : arrayList6;
                                    }
                                    i39 = i4;
                                    arrayList5 = arrayList5;
                                    pairCreate = pairCreate;
                                    aVar7 = aVar7;
                                    i21 = i15;
                                    listO2 = arrayList6;
                                    obj3 = listO2;
                                    iIntValue = i64;
                                    i41 = i36;
                                    i42 = i63;
                                    r2 = obj;
                                    while (i42 - i21 < iD4) {
                                        aVar3.A(i42);
                                        iD8 = aVar3.d();
                                        int i65 = iD4;
                                        if (iD8 > 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        com.facebook.appevents.ml.g.q("childAtomSize must be positive", z8);
                                        iD9 = aVar3.d();
                                        list4 = listO2;
                                        if (iD9 == 1835557187) {
                                            int i66 = iD8 - 13;
                                            byte[] bArr7 = new byte[i66];
                                            i44 = i40;
                                            aVar3.A(i42 + 13);
                                            aVar3.c(0, bArr7, i66);
                                            listO2 = ImmutableList.o(bArr7);
                                            obj4 = obj3;
                                            str8 = str12;
                                        } else {
                                            i44 = i40;
                                            i45 = 1702061171;
                                            if (iD9 == 1702061171) {
                                                obj4 = obj3;
                                                str8 = str12;
                                                if (iD9 != i45) {
                                                    i46 = aVar3.b;
                                                    if (i46 >= i42) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    com.facebook.appevents.ml.g.q(null, z9);
                                                    while (true) {
                                                        if (i46 - i42 >= iD8) {
                                                            i46 = -1;
                                                            break;
                                                        }
                                                        aVar3.A(i46);
                                                        iD10 = aVar3.d();
                                                        if (iD10 > 0) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        com.facebook.appevents.ml.g.q("childAtomSize must be positive", z10);
                                                        if (aVar3.d() == 1702061171) {
                                                            break;
                                                        }
                                                        i46 += iD10;
                                                    }
                                                } else {
                                                    i46 = i42;
                                                }
                                                r2 = r2;
                                                if (i46 != -1) {
                                                    Pair pairA2 = a(i46, aVar3);
                                                    r2 = (String) pairA2.first;
                                                    bArr4 = (byte[]) pairA2.second;
                                                    r2 = r2;
                                                    if (bArr4 != null) {
                                                        if ("audio/mp4a-latm".equals(r2)) {
                                                            in.swiggy.android.mxn.grid.helpers.i iVarF = com.google.android.exoplayer2.audio.a.f(new com.google.android.exoplayer2.extractor.x(bArr4, bArr4.length), false);
                                                            iIntValue = iVarF.f59418a;
                                                            int i67 = iVarF.b;
                                                            obj4 = (String) iVarF.f59419c;
                                                            i41 = i67;
                                                        } else {
                                                            obj4 = obj4;
                                                        }
                                                        listO2 = ImmutableList.o(bArr4);
                                                    } else {
                                                        listO2 = list4;
                                                    }
                                                } else {
                                                    listO2 = list4;
                                                }
                                            } else if (z2 || iD9 != 2002876005) {
                                                if (iD9 == 1684103987) {
                                                    aVar3.A(i42 + 8);
                                                    String string = Integer.toString(i17);
                                                    int i68 = iArr2[(aVar3.q() & 192) >> 6];
                                                    iQ2 = aVar3.q();
                                                    i49 = iArr[(iQ2 & 56) >> 3];
                                                    if ((iQ2 & 4) != 0) {
                                                        i49++;
                                                    }
                                                    obj7 = obj3;
                                                    n0 n0Var2 = new n0();
                                                    n0Var2.f18058a = string;
                                                    n0Var2.f18067k = str12;
                                                    n0Var2.x = i49;
                                                    n0Var2.y = i68;
                                                    n0Var2.n = r9;
                                                    n0Var2.f18059c = str;
                                                    o0Var = new o0(n0Var2);
                                                    str8 = str12;
                                                } else {
                                                    obj5 = obj3;
                                                    if (iD9 == 1684366131) {
                                                        aVar3.A(i42 + 8);
                                                        String string2 = Integer.toString(i17);
                                                        aVar3.B(2);
                                                        int i69 = iArr2[(aVar3.q() & 192) >> 6];
                                                        iQ = aVar3.q();
                                                        i48 = iArr[(iQ & 14) >> 1];
                                                        if ((iQ & 1) != 0) {
                                                            i48++;
                                                        }
                                                        if (((aVar3.q() & 30) >> 1) > 0 && (aVar3.q() & 2) != 0) {
                                                            i48 += 2;
                                                        }
                                                        if (aVar3.a() > 0 || (aVar3.q() & 1) == 0) {
                                                            str9 = "audio/eac3";
                                                        } else {
                                                            str9 = "audio/eac3-joc";
                                                        }
                                                        str8 = str12;
                                                        n0 n0Var3 = new n0();
                                                        n0Var3.f18058a = string2;
                                                        n0Var3.f18067k = str9;
                                                        n0Var3.x = i48;
                                                        n0Var3.y = i69;
                                                        n0Var3.n = r9;
                                                        n0Var3.f18059c = str;
                                                        o0Var2 = new o0(n0Var3);
                                                    } else {
                                                        str8 = str12;
                                                        if (iD9 == 1684103988) {
                                                            aVar3.A(i42 + 8);
                                                            String string3 = Integer.toString(i17);
                                                            aVar3.B(1);
                                                            if (((aVar3.q() & 32) >> 5) == 1) {
                                                                i47 = 48000;
                                                            } else {
                                                                i47 = 44100;
                                                            }
                                                            n0 n0Var4 = new n0();
                                                            n0Var4.f18058a = string3;
                                                            n0Var4.f18067k = "audio/ac4";
                                                            n0Var4.x = 2;
                                                            n0Var4.y = i47;
                                                            n0Var4.n = r9;
                                                            n0Var4.f18059c = str;
                                                            o0Var2 = new o0(n0Var4);
                                                        } else if (iD9 == 1684892784) {
                                                            if (i37 > 0) {
                                                                StringBuilder sb2 = new StringBuilder(60);
                                                                sb2.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                                                sb2.append(i37);
                                                                throw ParserException.a(sb2.toString(), arrayList6);
                                                            }
                                                            iIntValue = i37;
                                                            listO2 = list4;
                                                            i41 = 2;
                                                            obj4 = obj5;
                                                        } else if (iD9 == 1684305011) {
                                                            n0 n0Var5 = new n0();
                                                            n0Var5.f18058a = Integer.toString(i17);
                                                            n0Var5.f18067k = r2;
                                                            n0Var5.x = i41;
                                                            n0Var5.y = iIntValue;
                                                            n0Var5.n = r9;
                                                            n0Var5.f18059c = str;
                                                            o0Var = new o0(n0Var5);
                                                            obj7 = obj5;
                                                        } else if (iD9 == 1682927731) {
                                                            int i70 = iD8 - 8;
                                                            byte[] bArr8 = f17388a;
                                                            byte[] bArrCopyOf = Arrays.copyOf(bArr8, bArr8.length + i70);
                                                            aVar3.A(i42 + 8);
                                                            aVar3.c(bArr8.length, bArrCopyOf, i70);
                                                            listO2 = com.google.android.exoplayer2.audio.a.c(bArrCopyOf);
                                                            obj4 = obj5;
                                                        } else if (iD9 == 1684425825) {
                                                            byte[] bArr9 = new byte[iD8 - 8];
                                                            bArr9[0] = 102;
                                                            bArr9[1] = 76;
                                                            bArr9[2] = 97;
                                                            bArr9[3] = 67;
                                                            aVar3.A(i42 + 12);
                                                            aVar3.c(4, bArr9, iD8 - 12);
                                                            listO2 = ImmutableList.o(bArr9);
                                                            obj4 = obj5;
                                                        } else if (iD9 == 1634492771) {
                                                            int i71 = iD8 - 12;
                                                            byte[] bArr10 = new byte[i71];
                                                            aVar3.A(i42 + 12);
                                                            aVar3.c(0, bArr10, i71);
                                                            com.bumptech.glide.util.a aVar11 = new com.bumptech.glide.util.a(bArr10);
                                                            aVar11.A(9);
                                                            int iQ5 = aVar11.q();
                                                            aVar11.A(20);
                                                            Pair pairCreate3 = Pair.create(Integer.valueOf(aVar11.t()), Integer.valueOf(iQ5));
                                                            iIntValue = ((Integer) pairCreate3.first).intValue();
                                                            int iIntValue3 = ((Integer) pairCreate3.second).intValue();
                                                            ImmutableList immutableListO = ImmutableList.o(bArr10);
                                                            i41 = iIntValue3;
                                                            listO2 = immutableListO;
                                                            obj4 = obj5;
                                                        } else {
                                                            obj6 = obj5;
                                                            listO2 = list4;
                                                            obj4 = obj6;
                                                        }
                                                    }
                                                    o0Var = o0Var2;
                                                    obj7 = obj5;
                                                }
                                                obj6 = obj7;
                                                listO2 = list4;
                                                obj4 = obj6;
                                            } else {
                                                i45 = 1702061171;
                                                obj4 = obj3;
                                                str8 = str12;
                                                if (iD9 != i45) {
                                                    i46 = aVar3.b;
                                                    if (i46 >= i42) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    com.facebook.appevents.ml.g.q(null, z9);
                                                    while (true) {
                                                        if (i46 - i42 >= iD8) {
                                                            i46 = -1;
                                                            break;
                                                        }
                                                        aVar3.A(i46);
                                                        iD10 = aVar3.d();
                                                        if (iD10 > 0) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        com.facebook.appevents.ml.g.q("childAtomSize must be positive", z10);
                                                        if (aVar3.d() == 1702061171) {
                                                            break;
                                                            break;
                                                        }
                                                        i46 += iD10;
                                                    }
                                                } else {
                                                    i46 = i42;
                                                }
                                                r2 = r2;
                                                if (i46 != -1) {
                                                    Pair pairA3 = a(i46, aVar3);
                                                    r2 = (String) pairA3.first;
                                                    bArr4 = (byte[]) pairA3.second;
                                                    r2 = r2;
                                                    if (bArr4 != null) {
                                                        if ("audio/mp4a-latm".equals(r2)) {
                                                            in.swiggy.android.mxn.grid.helpers.i iVarF2 = com.google.android.exoplayer2.audio.a.f(new com.google.android.exoplayer2.extractor.x(bArr4, bArr4.length), false);
                                                            iIntValue = iVarF2.f59418a;
                                                            int i610 = iVarF2.b;
                                                            obj4 = (String) iVarF2.f59419c;
                                                            i41 = i610;
                                                        } else {
                                                            obj4 = obj4;
                                                        }
                                                        listO2 = ImmutableList.o(bArr4);
                                                    } else {
                                                        listO2 = list4;
                                                    }
                                                } else {
                                                    listO2 = list4;
                                                }
                                            }
                                            i42 += iD8;
                                            i40 = i44;
                                            obj3 = obj4;
                                            str12 = str8;
                                            iD4 = i65;
                                            arrayList6 = null;
                                            r2 = r2;
                                        }
                                        i42 += iD8;
                                        i40 = i44;
                                        obj3 = obj4;
                                        str12 = str8;
                                        iD4 = i65;
                                        arrayList6 = null;
                                        r2 = r2;
                                    }
                                    list3 = listO2;
                                    r42 = obj3;
                                    i43 = i40;
                                    i38 = iD4;
                                    if (o0Var == null && r2 != 0) {
                                        n0 n0Var6 = new n0();
                                        n0Var6.f18058a = Integer.toString(i17);
                                        n0Var6.f18067k = r2;
                                        n0Var6.f18064h = r42;
                                        n0Var6.x = i41;
                                        n0Var6.y = iIntValue;
                                        n0Var6.z = i43;
                                        n0Var6.f18069m = list3;
                                        n0Var6.n = r9;
                                        n0Var6.f18059c = str;
                                        o0Var = new o0(n0Var6);
                                    }
                                    str = str;
                                    i4 = i39;
                                    i29 = i38;
                                }
                                i40 = -1;
                                obj = obj2;
                                i39 = i4;
                                arrayList5 = arrayList5;
                                pairCreate = pairCreate;
                                aVar7 = aVar7;
                                i21 = i15;
                                listO2 = arrayList6;
                                obj3 = listO2;
                                iIntValue = i64;
                                i41 = i36;
                                i42 = i63;
                                r2 = obj;
                                while (i42 - i21 < iD4) {
                                    aVar3.A(i42);
                                    iD8 = aVar3.d();
                                    int i611 = iD4;
                                    if (iD8 > 0) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    com.facebook.appevents.ml.g.q("childAtomSize must be positive", z8);
                                    iD9 = aVar3.d();
                                    list4 = listO2;
                                    if (iD9 == 1835557187) {
                                        int i612 = iD8 - 13;
                                        byte[] bArr11 = new byte[i612];
                                        i44 = i40;
                                        aVar3.A(i42 + 13);
                                        aVar3.c(0, bArr11, i612);
                                        listO2 = ImmutableList.o(bArr11);
                                        obj4 = obj3;
                                        str8 = str12;
                                    } else {
                                        i44 = i40;
                                        i45 = 1702061171;
                                        if (iD9 == 1702061171) {
                                            obj4 = obj3;
                                            str8 = str12;
                                            if (iD9 != i45) {
                                                i46 = aVar3.b;
                                                if (i46 >= i42) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                com.facebook.appevents.ml.g.q(null, z9);
                                                while (true) {
                                                    if (i46 - i42 >= iD8) {
                                                        i46 = -1;
                                                        break;
                                                    }
                                                    aVar3.A(i46);
                                                    iD10 = aVar3.d();
                                                    if (iD10 > 0) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    com.facebook.appevents.ml.g.q("childAtomSize must be positive", z10);
                                                    if (aVar3.d() == 1702061171) {
                                                        break;
                                                        break;
                                                    }
                                                    i46 += iD10;
                                                }
                                            } else {
                                                i46 = i42;
                                            }
                                            r2 = r2;
                                            if (i46 != -1) {
                                                Pair pairA4 = a(i46, aVar3);
                                                r2 = (String) pairA4.first;
                                                bArr4 = (byte[]) pairA4.second;
                                                r2 = r2;
                                                if (bArr4 != null) {
                                                    if ("audio/mp4a-latm".equals(r2)) {
                                                        in.swiggy.android.mxn.grid.helpers.i iVarF3 = com.google.android.exoplayer2.audio.a.f(new com.google.android.exoplayer2.extractor.x(bArr4, bArr4.length), false);
                                                        iIntValue = iVarF3.f59418a;
                                                        int i613 = iVarF3.b;
                                                        obj4 = (String) iVarF3.f59419c;
                                                        i41 = i613;
                                                    } else {
                                                        obj4 = obj4;
                                                    }
                                                    listO2 = ImmutableList.o(bArr4);
                                                } else {
                                                    listO2 = list4;
                                                }
                                            } else {
                                                listO2 = list4;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (iD9 == 1684103987) {
                                                aVar3.A(i42 + 8);
                                                String string4 = Integer.toString(i17);
                                                int i614 = iArr2[(aVar3.q() & 192) >> 6];
                                                iQ2 = aVar3.q();
                                                i49 = iArr[(iQ2 & 56) >> 3];
                                                if ((iQ2 & 4) != 0) {
                                                    i49++;
                                                }
                                                obj7 = obj3;
                                                n0 n0Var7 = new n0();
                                                n0Var7.f18058a = string4;
                                                n0Var7.f18067k = str12;
                                                n0Var7.x = i49;
                                                n0Var7.y = i614;
                                                n0Var7.n = r9;
                                                n0Var7.f18059c = str;
                                                o0Var = new o0(n0Var7);
                                                str8 = str12;
                                            } else {
                                                obj5 = obj3;
                                                if (iD9 == 1684366131) {
                                                    aVar3.A(i42 + 8);
                                                    String string5 = Integer.toString(i17);
                                                    aVar3.B(2);
                                                    int i615 = iArr2[(aVar3.q() & 192) >> 6];
                                                    iQ = aVar3.q();
                                                    i48 = iArr[(iQ & 14) >> 1];
                                                    if ((iQ & 1) != 0) {
                                                        i48++;
                                                    }
                                                    if (((aVar3.q() & 30) >> 1) > 0) {
                                                        i48 += 2;
                                                    }
                                                    if (aVar3.a() > 0) {
                                                        str9 = "audio/eac3";
                                                    } else {
                                                        str9 = "audio/eac3";
                                                    }
                                                    str8 = str12;
                                                    n0 n0Var8 = new n0();
                                                    n0Var8.f18058a = string5;
                                                    n0Var8.f18067k = str9;
                                                    n0Var8.x = i48;
                                                    n0Var8.y = i615;
                                                    n0Var8.n = r9;
                                                    n0Var8.f18059c = str;
                                                    o0Var2 = new o0(n0Var8);
                                                } else {
                                                    str8 = str12;
                                                    if (iD9 == 1684103988) {
                                                        aVar3.A(i42 + 8);
                                                        String string6 = Integer.toString(i17);
                                                        aVar3.B(1);
                                                        if (((aVar3.q() & 32) >> 5) == 1) {
                                                            i47 = 48000;
                                                        } else {
                                                            i47 = 44100;
                                                        }
                                                        n0 n0Var9 = new n0();
                                                        n0Var9.f18058a = string6;
                                                        n0Var9.f18067k = "audio/ac4";
                                                        n0Var9.x = 2;
                                                        n0Var9.y = i47;
                                                        n0Var9.n = r9;
                                                        n0Var9.f18059c = str;
                                                        o0Var2 = new o0(n0Var9);
                                                    } else if (iD9 == 1684892784) {
                                                        if (i37 > 0) {
                                                            StringBuilder sb3 = new StringBuilder(60);
                                                            sb3.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                                            sb3.append(i37);
                                                            throw ParserException.a(sb3.toString(), arrayList6);
                                                        }
                                                        iIntValue = i37;
                                                        listO2 = list4;
                                                        i41 = 2;
                                                        obj4 = obj5;
                                                    } else if (iD9 == 1684305011) {
                                                        n0 n0Var10 = new n0();
                                                        n0Var10.f18058a = Integer.toString(i17);
                                                        n0Var10.f18067k = r2;
                                                        n0Var10.x = i41;
                                                        n0Var10.y = iIntValue;
                                                        n0Var10.n = r9;
                                                        n0Var10.f18059c = str;
                                                        o0Var = new o0(n0Var10);
                                                        obj7 = obj5;
                                                    } else if (iD9 == 1682927731) {
                                                        int i72 = iD8 - 8;
                                                        byte[] bArr12 = f17388a;
                                                        byte[] bArrCopyOf2 = Arrays.copyOf(bArr12, bArr12.length + i72);
                                                        aVar3.A(i42 + 8);
                                                        aVar3.c(bArr12.length, bArrCopyOf2, i72);
                                                        listO2 = com.google.android.exoplayer2.audio.a.c(bArrCopyOf2);
                                                        obj4 = obj5;
                                                    } else if (iD9 == 1684425825) {
                                                        byte[] bArr13 = new byte[iD8 - 8];
                                                        bArr13[0] = 102;
                                                        bArr13[1] = 76;
                                                        bArr13[2] = 97;
                                                        bArr13[3] = 67;
                                                        aVar3.A(i42 + 12);
                                                        aVar3.c(4, bArr13, iD8 - 12);
                                                        listO2 = ImmutableList.o(bArr13);
                                                        obj4 = obj5;
                                                    } else if (iD9 == 1634492771) {
                                                        int i73 = iD8 - 12;
                                                        byte[] bArr14 = new byte[i73];
                                                        aVar3.A(i42 + 12);
                                                        aVar3.c(0, bArr14, i73);
                                                        com.bumptech.glide.util.a aVar12 = new com.bumptech.glide.util.a(bArr14);
                                                        aVar12.A(9);
                                                        int iQ6 = aVar12.q();
                                                        aVar12.A(20);
                                                        Pair pairCreate4 = Pair.create(Integer.valueOf(aVar12.t()), Integer.valueOf(iQ6));
                                                        iIntValue = ((Integer) pairCreate4.first).intValue();
                                                        int iIntValue4 = ((Integer) pairCreate4.second).intValue();
                                                        ImmutableList immutableListO2 = ImmutableList.o(bArr14);
                                                        i41 = iIntValue4;
                                                        listO2 = immutableListO2;
                                                        obj4 = obj5;
                                                    } else {
                                                        obj6 = obj5;
                                                        listO2 = list4;
                                                        obj4 = obj6;
                                                    }
                                                }
                                                o0Var = o0Var2;
                                                obj7 = obj5;
                                            }
                                            obj6 = obj7;
                                            listO2 = list4;
                                            obj4 = obj6;
                                        }
                                        i42 += iD8;
                                        i40 = i44;
                                        obj3 = obj4;
                                        str12 = str8;
                                        iD4 = i611;
                                        arrayList6 = null;
                                        r2 = r2;
                                    }
                                    i42 += iD8;
                                    i40 = i44;
                                    obj3 = obj4;
                                    str12 = str8;
                                    iD4 = i611;
                                    arrayList6 = null;
                                    r2 = r2;
                                }
                                list3 = listO2;
                                r42 = obj3;
                                i43 = i40;
                                i38 = iD4;
                                if (o0Var == null) {
                                    n0 n0Var11 = new n0();
                                    n0Var11.f18058a = Integer.toString(i17);
                                    n0Var11.f18067k = r2;
                                    n0Var11.f18064h = r42;
                                    n0Var11.x = i41;
                                    n0Var11.y = iIntValue;
                                    n0Var11.z = i43;
                                    n0Var11.f18069m = list3;
                                    n0Var11.n = r9;
                                    n0Var11.f18059c = str;
                                    o0Var = new o0(n0Var11);
                                }
                                str = str;
                                i4 = i39;
                                i29 = i38;
                            } else {
                                if (iD5 == 1414810956 || iD5 == 1954034535 || iD5 == 2004251764 || iD5 == 1937010800 || iD5 == 1664495672) {
                                    aVar3.A(i15 + 16);
                                    String str13 = "application/ttml+xml";
                                    if (iD5 == 1414810956) {
                                        listO3 = arrayList6;
                                        j5 = Long.MAX_VALUE;
                                    } else if (iD5 == 1954034535) {
                                        int i74 = iD4 - 16;
                                        byte[] bArr15 = new byte[i74];
                                        aVar3.c(0, bArr15, i74);
                                        listO3 = ImmutableList.o(bArr15);
                                        str13 = "application/x-quicktime-tx3g";
                                        j5 = Long.MAX_VALUE;
                                    } else if (iD5 == 2004251764) {
                                        str13 = "application/x-mp4-vtt";
                                        listO3 = arrayList6;
                                        j5 = Long.MAX_VALUE;
                                    } else if (iD5 == 1937010800) {
                                        qVarArr = qVarArr;
                                        i8 = i8;
                                        listO3 = arrayList6;
                                        j5 = 0;
                                    } else {
                                        if (iD5 != 1664495672) {
                                            kotlinx.io.a.z();
                                            return arrayList6;
                                        }
                                        str13 = "application/x-mp4-cea-608";
                                        qVarArr = qVarArr;
                                        i8 = i8;
                                        listO3 = arrayList6;
                                        j5 = Long.MAX_VALUE;
                                        i9 = 1;
                                    }
                                    n0 n0Var12 = new n0();
                                    n0Var12.f18058a = Integer.toString(iD13);
                                    n0Var12.f18067k = str13;
                                    n0Var12.f18059c = str;
                                    n0Var12.o = j5;
                                    n0Var12.f18069m = listO3;
                                    o0Var = new o0(n0Var12);
                                    arrayList5 = arrayList5;
                                    pairCreate = pairCreate;
                                } else {
                                    if (iD5 == 1835365492) {
                                        aVar3.A(i15 + 16);
                                        if (iD5 == 1835365492) {
                                            aVar3.l();
                                            String strL = aVar3.l();
                                            if (strL != null) {
                                                n0 n0Var13 = new n0();
                                                n0Var13.f18058a = Integer.toString(iD13);
                                                n0Var13.f18067k = strL;
                                                o0Var = new o0(n0Var13);
                                            }
                                        }
                                    } else {
                                        if (iD5 == 1667329389) {
                                            n0 n0Var14 = new n0();
                                            n0Var14.f18058a = Integer.toString(iD13);
                                            n0Var14.f18067k = "application/x-camera-motion";
                                            o0Var = new o0(n0Var14);
                                        }
                                        qVarArr = qVarArr;
                                        i8 = i8;
                                    }
                                    qVarArr = qVarArr;
                                    i8 = i8;
                                }
                                i21 = i15;
                                i17 = iD13;
                                i29 = iD4;
                            }
                            aVar3.A(i21 + i29);
                            i8++;
                            drmInitData = drmInitData;
                            arrayList4 = arrayList7;
                            i50 = i54;
                            iD2 = i55;
                            qVarArr = qVarArr;
                            str = str;
                            arrayList5 = arrayList5;
                            pairCreate = pairCreate;
                            aVar7 = aVar7;
                            i2 = i2;
                            iD13 = i17;
                            arrayList6 = null;
                        }
                        arrayList = arrayList4;
                        arrayList2 = arrayList5;
                        pair = pairCreate;
                        i11 = i50;
                        aVar4 = aVar7;
                        i12 = i2;
                        qVarArr2 = qVarArr;
                        i13 = iD13;
                        if (z) {
                            aVar7 = aVar4;
                        } else {
                            aVar7 = aVar4;
                            aVarE = aVar7.e(1701082227);
                            if (aVarE != null) {
                                bVarF = aVarE.f(1701606260);
                                if (bVarF == null) {
                                    pairCreate2 = null;
                                    pVar2 = null;
                                } else {
                                    aVar5 = bVarF.f17379c;
                                    aVar5.A(8);
                                    iD3 = com.google.android.exoplayer2.decoder.a.d(aVar5.d());
                                    iT = aVar5.t();
                                    jArr = new long[iT];
                                    jArr2 = new long[iT];
                                    for (i14 = 0; i14 < iT; i14++) {
                                        if (iD3 == 1) {
                                            jR3 = aVar5.u();
                                        } else {
                                            jR3 = aVar5.r();
                                        }
                                        jArr[i14] = jR3;
                                        if (iD3 == 1) {
                                            jD = aVar5.k();
                                        } else {
                                            jD = aVar5.d();
                                        }
                                        jArr2[i14] = jD;
                                        if (aVar5.n() == 1) {
                                            com.google.gson.internal.c.t("Unsupported media rate.");
                                            return null;
                                        }
                                        aVar5.B(2);
                                    }
                                    pVar2 = null;
                                    pairCreate2 = Pair.create(jArr, jArr2);
                                }
                                if (pairCreate2 != null) {
                                    r30 = (long[]) pairCreate2.first;
                                    r31 = (long[]) pairCreate2.second;
                                }
                                if (o0Var != null) {
                                    pVar2 = new p(i13, i12, ((Long) pair.first).longValue(), jR2, j4, o0Var, i9, qVarArr2, i10, r30, r31);
                                }
                            }
                            p pVar3 = pVar2;
                            r31 = pVar3;
                            r30 = pVar3;
                            if (o0Var != null) {
                                pVar2 = new p(i13, i12, ((Long) pair.first).longValue(), jR2, j4, o0Var, i9, qVarArr2, i10, r30, r31);
                            }
                        }
                        pVar2 = null;
                        p pVar4 = pVar2;
                        r31 = pVar4;
                        r30 = pVar4;
                        if (o0Var != null) {
                            pVar2 = new p(i13, i12, ((Long) pair.first).longValue(), jR2, j4, o0Var, i9, qVarArr2, i10, r30, r31);
                        }
                    } else {
                        i3 = -65536;
                    }
                    if (iD14 == 0 && iD15 == i3) {
                        if (iD16 == 65536 && iD17 == 0) {
                            i4 = 270;
                        } else {
                            i3 = -65536;
                            if (iD14 != i3) {
                                i4 = 0;
                            } else {
                                i4 = 0;
                            }
                        }
                    } else if (iD14 != i3 && iD15 == 0 && iD16 == 0 && iD17 == i3) {
                        i4 = 180;
                    } else {
                        i4 = 0;
                    }
                    if (j2 == -9223372036854775807L) {
                        j3 = jR;
                    } else {
                        j3 = j2;
                    }
                    aVar2 = bVarF2.f17379c;
                    aVar2.A(8);
                    if (com.google.android.exoplayer2.decoder.a.d(aVar2.d()) == 0) {
                        i5 = 8;
                    } else {
                        i5 = 16;
                    }
                    aVar2.B(i5);
                    jR2 = aVar2.r();
                    if (j3 != -9223372036854775807L) {
                    }
                    a aVarE5 = aVarE2.e(1835626086);
                    aVarE5.getClass();
                    a aVarE6 = aVarE5.e(1937007212);
                    aVarE6.getClass();
                    b bVarF7 = aVarE2.f(1835296868);
                    bVarF7.getClass();
                    com.bumptech.glide.util.a aVar13 = bVarF7.f17379c;
                    aVar13.A(8);
                    iD = com.google.android.exoplayer2.decoder.a.d(aVar13.d());
                    if (iD == 0) {
                        i6 = 8;
                    } else {
                        i6 = 16;
                    }
                    aVar13.B(i6);
                    long jR7 = aVar13.r();
                    if (iD == 0) {
                        i7 = 4;
                    } else {
                        i7 = 8;
                    }
                    aVar13.B(i7);
                    int iV8 = aVar13.v();
                    StringBuilder sb4 = new StringBuilder(3);
                    sb4.append((char) (((iV8 >> 10) & 31) + 96));
                    sb4.append((char) (((iV8 >> 5) & 31) + 96));
                    sb4.append((char) ((iV8 & 31) + 96));
                    pairCreate = Pair.create(Long.valueOf(jR7), sb4.toString());
                    b bVarF8 = aVarE6.f(1937011556);
                    bVarF8.getClass();
                    aVar3 = bVarF8.f17379c;
                    str = (String) pairCreate.second;
                    aVar3.A(12);
                    iD2 = aVar3.d();
                    qVarArr = new q[iD2];
                    j4 = J;
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    o0Var = null;
                    while (i8 < iD2) {
                        i15 = aVar3.b;
                        iD4 = aVar3.d();
                        ArrayList arrayList8 = arrayList4;
                        if (iD4 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int i510 = i50;
                        str2 = "childAtomSize must be positive";
                        com.facebook.appevents.ml.g.q("childAtomSize must be positive", z3);
                        iD5 = aVar3.d();
                        int i511 = iD2;
                        if (iD5 != 1635148593) {
                            i16 = i4;
                            arrayList5 = arrayList5;
                            pairCreate = pairCreate;
                            aVar7 = aVar7;
                            qVarArr = qVarArr;
                            i8 = i8;
                            i17 = iD13;
                            aVar3.A(i15 + 16);
                            aVar3.B(16);
                            iV = aVar3.v();
                            iV2 = aVar3.v();
                            aVar3.B(50);
                            i18 = aVar3.b;
                            if (iD5 == 1701733238) {
                                i19 = i15;
                                i20 = iD4;
                                pairC = c(aVar3, i19, i20);
                                if (pairC != null) {
                                    iD5 = ((Integer) pairC.first).intValue();
                                    if (drmInitData == null) {
                                        drmInitDataA = null;
                                    } else {
                                        drmInitDataA = drmInitData.a(((q) pairC.second).b);
                                    }
                                    qVarArr[i8] = (q) pairC.second;
                                } else {
                                    drmInitDataA = drmInitData;
                                }
                                aVar3.A(i18);
                            } else {
                                i19 = i15;
                                i20 = iD4;
                                drmInitDataA = drmInitData;
                            }
                            if (iD5 == 1831958048) {
                                str3 = "video/mpeg";
                            } else if (iD5 == 1211250227) {
                                str3 = "video/3gpp";
                            } else {
                                str3 = null;
                            }
                            i21 = i19;
                            str = str;
                            str4 = str3;
                            f2 = 1.0f;
                            i22 = i10;
                            i23 = -1;
                            i24 = -1;
                            str5 = null;
                            bArr = null;
                            byteBuffer = null;
                            i25 = -1;
                            i26 = -1;
                            z4 = false;
                            i27 = i18;
                            listO = null;
                            while (true) {
                                if (i27 - i21 >= i20) {
                                    i24 = i24;
                                    break;
                                }
                                aVar3.A(i27);
                                i33 = aVar3.b;
                                int i512 = i27;
                                iD6 = aVar3.d();
                                i24 = i24;
                                if (iD6 != 0) {
                                }
                                if (iD6 > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                com.facebook.appevents.ml.g.q(str2, z5);
                                iD7 = aVar3.d();
                                String str14 = str2;
                                if (iD7 == 1635148611) {
                                    if (str4 == null) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    com.facebook.appevents.ml.g.q(null, z7);
                                    aVar3.A(i33 + 8);
                                    aVarA = com.google.android.exoplayer2.video.a.a(aVar3);
                                    list2 = aVarA.f19783a;
                                    i35 = aVarA.b;
                                    if (!z4) {
                                        f2 = aVarA.f19786e;
                                    }
                                    str6 = aVarA.f19787f;
                                    str7 = "video/avc";
                                } else {
                                    if (iD7 == 1752589123) {
                                        if (str4 == null) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        com.facebook.appevents.ml.g.q(null, z6);
                                        aVar3.A(i33 + 8);
                                        fVarA = com.google.android.exoplayer2.video.f.a(aVar3);
                                        list2 = fVarA.f19807a;
                                        i35 = fVarA.b;
                                        if (!z4) {
                                            f2 = fVarA.f19808c;
                                        }
                                        str6 = fVarA.f19809d;
                                        str7 = "video/hevc";
                                    } else if (iD7 != 1685480259) {
                                        iD5 = iD5;
                                        listO = listO;
                                        i23 = i23;
                                        i20 = i20;
                                        drmInitData3 = drmInitDataA;
                                        fT = f2;
                                        bArr3 = bArr;
                                        aVarC = com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a.c(aVar3);
                                        if (aVarC != null) {
                                            str5 = aVarC.f14652a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i24 = i24;
                                        i23 = i23;
                                        bArr = bArr3;
                                    } else {
                                        iD5 = iD5;
                                        listO = listO;
                                        i23 = i23;
                                        i20 = i20;
                                        drmInitData3 = drmInitDataA;
                                        fT = f2;
                                        bArr3 = bArr;
                                        aVarC = com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a.c(aVar3);
                                        if (aVarC != null) {
                                            str5 = aVarC.f14652a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i24 = i24;
                                        i23 = i23;
                                        bArr = bArr3;
                                    }
                                    i27 = i512 + iD6;
                                    str2 = str14;
                                    iD5 = iD5;
                                    i20 = i20;
                                    drmInitDataA = drmInitData3;
                                    listO = listO;
                                    f2 = fT;
                                }
                                iD5 = iD5;
                                str5 = str6;
                                listO = list2;
                                i22 = i35;
                                str4 = str7;
                                drmInitData3 = drmInitDataA;
                                fT = f2;
                                i27 = i512 + iD6;
                                str2 = str14;
                                iD5 = iD5;
                                i20 = i20;
                                drmInitDataA = drmInitData3;
                                listO = listO;
                                f2 = fT;
                            }
                            list = listO;
                            i28 = i23;
                            i29 = i20;
                            drmInitData2 = drmInitDataA;
                            f3 = f2;
                            bArr2 = bArr;
                            if (str4 == null) {
                                i4 = i16;
                            } else {
                                n0 n0Var15 = new n0();
                                n0Var15.f18058a = Integer.toString(i17);
                                n0Var15.f18067k = str4;
                                n0Var15.f18064h = str5;
                                n0Var15.p = iV;
                                n0Var15.q = iV2;
                                n0Var15.t = f3;
                                i4 = i16;
                                n0Var15.s = i4;
                                n0Var15.u = bArr2;
                                n0Var15.v = i28;
                                n0Var15.f18069m = list;
                                n0Var15.n = drmInitData2;
                                i30 = i24;
                                if (i30 == -1) {
                                    i32 = i26;
                                    i31 = i25;
                                    if (i32 == -1) {
                                    }
                                    o0Var = new o0(n0Var15);
                                } else {
                                    i31 = i25;
                                    i32 = i26;
                                }
                                if (byteBuffer != null) {
                                    bArrArray = byteBuffer.array();
                                } else {
                                    bArrArray = null;
                                }
                                n0Var15.w = new com.google.android.exoplayer2.video.b(i30, bArrArray, i32, i31);
                                o0Var = new o0(n0Var15);
                            }
                            i10 = i22;
                        } else {
                            i16 = i4;
                            arrayList5 = arrayList5;
                            pairCreate = pairCreate;
                            aVar7 = aVar7;
                            qVarArr = qVarArr;
                            i8 = i8;
                            i17 = iD13;
                            aVar3.A(i15 + 16);
                            aVar3.B(16);
                            iV = aVar3.v();
                            iV2 = aVar3.v();
                            aVar3.B(50);
                            i18 = aVar3.b;
                            if (iD5 == 1701733238) {
                                i19 = i15;
                                i20 = iD4;
                                pairC = c(aVar3, i19, i20);
                                if (pairC != null) {
                                    iD5 = ((Integer) pairC.first).intValue();
                                    if (drmInitData == null) {
                                        drmInitDataA = null;
                                    } else {
                                        drmInitDataA = drmInitData.a(((q) pairC.second).b);
                                    }
                                    qVarArr[i8] = (q) pairC.second;
                                } else {
                                    drmInitDataA = drmInitData;
                                }
                                aVar3.A(i18);
                            } else {
                                i19 = i15;
                                i20 = iD4;
                                drmInitDataA = drmInitData;
                            }
                            if (iD5 == 1831958048) {
                                str3 = "video/mpeg";
                            } else if (iD5 == 1211250227) {
                                str3 = "video/3gpp";
                            } else {
                                str3 = null;
                            }
                            i21 = i19;
                            str = str;
                            str4 = str3;
                            f2 = 1.0f;
                            i22 = i10;
                            i23 = -1;
                            i24 = -1;
                            str5 = null;
                            bArr = null;
                            byteBuffer = null;
                            i25 = -1;
                            i26 = -1;
                            z4 = false;
                            i27 = i18;
                            listO = null;
                            while (true) {
                                if (i27 - i21 >= i20) {
                                    i24 = i24;
                                    break;
                                }
                                aVar3.A(i27);
                                i33 = aVar3.b;
                                int i513 = i27;
                                iD6 = aVar3.d();
                                i24 = i24;
                                if (iD6 != 0) {
                                }
                                if (iD6 > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                com.facebook.appevents.ml.g.q(str2, z5);
                                iD7 = aVar3.d();
                                String str15 = str2;
                                if (iD7 == 1635148611) {
                                    if (str4 == null) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    com.facebook.appevents.ml.g.q(null, z7);
                                    aVar3.A(i33 + 8);
                                    aVarA = com.google.android.exoplayer2.video.a.a(aVar3);
                                    list2 = aVarA.f19783a;
                                    i35 = aVarA.b;
                                    if (!z4) {
                                        f2 = aVarA.f19786e;
                                    }
                                    str6 = aVarA.f19787f;
                                    str7 = "video/avc";
                                } else {
                                    if (iD7 == 1752589123) {
                                        if (str4 == null) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        com.facebook.appevents.ml.g.q(null, z6);
                                        aVar3.A(i33 + 8);
                                        fVarA = com.google.android.exoplayer2.video.f.a(aVar3);
                                        list2 = fVarA.f19807a;
                                        i35 = fVarA.b;
                                        if (!z4) {
                                            f2 = fVarA.f19808c;
                                        }
                                        str6 = fVarA.f19809d;
                                        str7 = "video/hevc";
                                    } else if (iD7 != 1685480259) {
                                        iD5 = iD5;
                                        listO = listO;
                                        i23 = i23;
                                        i20 = i20;
                                        drmInitData3 = drmInitDataA;
                                        fT = f2;
                                        bArr3 = bArr;
                                        aVarC = com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a.c(aVar3);
                                        if (aVarC != null) {
                                            str5 = aVarC.f14652a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i24 = i24;
                                        i23 = i23;
                                        bArr = bArr3;
                                    } else {
                                        iD5 = iD5;
                                        listO = listO;
                                        i23 = i23;
                                        i20 = i20;
                                        drmInitData3 = drmInitDataA;
                                        fT = f2;
                                        bArr3 = bArr;
                                        aVarC = com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a.c(aVar3);
                                        if (aVarC != null) {
                                            str5 = aVarC.f14652a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i24 = i24;
                                        i23 = i23;
                                        bArr = bArr3;
                                    }
                                    i27 = i513 + iD6;
                                    str2 = str15;
                                    iD5 = iD5;
                                    i20 = i20;
                                    drmInitDataA = drmInitData3;
                                    listO = listO;
                                    f2 = fT;
                                }
                                iD5 = iD5;
                                str5 = str6;
                                listO = list2;
                                i22 = i35;
                                str4 = str7;
                                drmInitData3 = drmInitDataA;
                                fT = f2;
                                i27 = i513 + iD6;
                                str2 = str15;
                                iD5 = iD5;
                                i20 = i20;
                                drmInitDataA = drmInitData3;
                                listO = listO;
                                f2 = fT;
                            }
                            list = listO;
                            i28 = i23;
                            i29 = i20;
                            drmInitData2 = drmInitDataA;
                            f3 = f2;
                            bArr2 = bArr;
                            if (str4 == null) {
                                i4 = i16;
                            } else {
                                n0 n0Var16 = new n0();
                                n0Var16.f18058a = Integer.toString(i17);
                                n0Var16.f18067k = str4;
                                n0Var16.f18064h = str5;
                                n0Var16.p = iV;
                                n0Var16.q = iV2;
                                n0Var16.t = f3;
                                i4 = i16;
                                n0Var16.s = i4;
                                n0Var16.u = bArr2;
                                n0Var16.v = i28;
                                n0Var16.f18069m = list;
                                n0Var16.n = drmInitData2;
                                i30 = i24;
                                if (i30 == -1) {
                                    i32 = i26;
                                    i31 = i25;
                                    if (i32 == -1) {
                                    }
                                    o0Var = new o0(n0Var16);
                                } else {
                                    i31 = i25;
                                    i32 = i26;
                                }
                                if (byteBuffer != null) {
                                    bArrArray = byteBuffer.array();
                                } else {
                                    bArrArray = null;
                                }
                                n0Var16.w = new com.google.android.exoplayer2.video.b(i30, bArrArray, i32, i31);
                                o0Var = new o0(n0Var16);
                            }
                            i10 = i22;
                        }
                        aVar3.A(i21 + i29);
                        i8++;
                        drmInitData = drmInitData;
                        arrayList4 = arrayList8;
                        i50 = i510;
                        iD2 = i511;
                        qVarArr = qVarArr;
                        str = str;
                        arrayList5 = arrayList5;
                        pairCreate = pairCreate;
                        aVar7 = aVar7;
                        i2 = i2;
                        iD13 = i17;
                        arrayList6 = null;
                    }
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    pair = pairCreate;
                    i11 = i50;
                    aVar4 = aVar7;
                    i12 = i2;
                    qVarArr2 = qVarArr;
                    i13 = iD13;
                    if (z) {
                        aVar7 = aVar4;
                        aVarE = aVar7.e(1701082227);
                        if (aVarE != null) {
                            bVarF = aVarE.f(1701606260);
                            if (bVarF == null) {
                                pairCreate2 = null;
                                pVar2 = null;
                            } else {
                                aVar5 = bVarF.f17379c;
                                aVar5.A(8);
                                iD3 = com.google.android.exoplayer2.decoder.a.d(aVar5.d());
                                iT = aVar5.t();
                                jArr = new long[iT];
                                jArr2 = new long[iT];
                                while (i14 < iT) {
                                    if (iD3 == 1) {
                                        jR3 = aVar5.u();
                                    } else {
                                        jR3 = aVar5.r();
                                    }
                                    jArr[i14] = jR3;
                                    if (iD3 == 1) {
                                        jD = aVar5.k();
                                    } else {
                                        jD = aVar5.d();
                                    }
                                    jArr2[i14] = jD;
                                    if (aVar5.n() == 1) {
                                        com.google.gson.internal.c.t("Unsupported media rate.");
                                        return null;
                                    }
                                    aVar5.B(2);
                                }
                                pVar2 = null;
                                pairCreate2 = Pair.create(jArr, jArr2);
                            }
                            if (pairCreate2 != null) {
                                r30 = (long[]) pairCreate2.first;
                                r31 = (long[]) pairCreate2.second;
                            }
                            if (o0Var != null) {
                                pVar2 = new p(i13, i12, ((Long) pair.first).longValue(), jR2, j4, o0Var, i9, qVarArr2, i10, r30, r31);
                            }
                        }
                        p pVar5 = pVar2;
                        r31 = pVar5;
                        r30 = pVar5;
                        if (o0Var != null) {
                            pVar2 = new p(i13, i12, ((Long) pair.first).longValue(), jR2, j4, o0Var, i9, qVarArr2, i10, r30, r31);
                        }
                    } else {
                        aVar7 = aVar4;
                    }
                    pVar2 = null;
                    p pVar6 = pVar2;
                    r31 = pVar6;
                    r30 = pVar6;
                    if (o0Var != null) {
                        pVar2 = new p(i13, i12, ((Long) pair.first).longValue(), jR2, j4, o0Var, i9, qVarArr2, i10, r30, r31);
                    }
                }
                p pVar7 = (p) jVar.apply(pVar2);
                if (pVar7 == null) {
                    arrayList3 = arrayList2;
                } else {
                    a aVarE7 = aVar7.e(1835297121);
                    aVarE7.getClass();
                    a aVarE8 = aVarE7.e(1835626086);
                    aVarE8.getClass();
                    a aVarE9 = aVarE8.e(1937007212);
                    aVarE9.getClass();
                    s sVarD = d(pVar7, aVarE9, pVar);
                    arrayList3 = arrayList2;
                    arrayList3.add(sVarD);
                }
            }
            i50 = i11 + 1;
            aVar6 = aVar;
            arrayList5 = arrayList3;
            arrayList4 = arrayList;
        }
        return arrayList5;
    }
}
