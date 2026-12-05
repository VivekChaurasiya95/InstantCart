package androidx.compose.material;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.x f5887a = new androidx.compose.runtime.x(new defpackage.h(12));

    public static final void a(androidx.compose.ui.text.b1 b1Var, Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-13499697);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(b1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function2) ? 32 : 16;
        }
        int i4 = 8;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.runtime.x xVar = f5887a;
            androidx.compose.runtime.j.a(xVar.a(((androidx.compose.ui.text.b1) i0Var.k(xVar)).e(b1Var)), function2, i0Var, (i3 & 112) | 8);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(b1Var, function2, i2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0134  */
    /* JADX WARN: Code duplicated, block: B:104:0x013c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:109:0x014d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:112:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0164  */
    /* JADX WARN: Code duplicated, block: B:119:0x0168  */
    /* JADX WARN: Code duplicated, block: B:121:0x0172  */
    /* JADX WARN: Code duplicated, block: B:122:0x0175  */
    /* JADX WARN: Code duplicated, block: B:124:0x017a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:129:0x0188  */
    /* JADX WARN: Code duplicated, block: B:131:0x018c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0194  */
    /* JADX WARN: Code duplicated, block: B:134:0x0197  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:164:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:168:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:170:0x0203  */
    /* JADX WARN: Code duplicated, block: B:174:0x020e  */
    /* JADX WARN: Code duplicated, block: B:177:0x021e  */
    /* JADX WARN: Code duplicated, block: B:181:0x022c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0236  */
    /* JADX WARN: Code duplicated, block: B:186:0x0240  */
    /* JADX WARN: Code duplicated, block: B:193:0x0264 A[PHI: r0 r5 r6 r8 r9 r10 r12 r14 r15 r17 r18 r22 r23 r25 r27
  0x0264: PHI (r0v46 androidx.compose.ui.q) = (r0v31 androidx.compose.ui.q), (r0v49 androidx.compose.ui.q) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r5v10 boolean) = (r5v6 boolean), (r5v3 boolean) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r6v9 androidx.compose.ui.text.style.k) = (r6v6 androidx.compose.ui.text.style.k), (r6v10 androidx.compose.ui.text.style.k) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r8v8 androidx.compose.ui.text.style.j) = (r8v4 androidx.compose.ui.text.style.j), (r8v9 androidx.compose.ui.text.style.j) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r9v10 androidx.compose.ui.text.font.t) = (r9v6 androidx.compose.ui.text.font.t), (r9v3 androidx.compose.ui.text.font.t) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r10v5 long) = (r10v2 long), (r10v1 long) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r12v12 long) = (r12v8 long), (r12v13 long) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r14v5 androidx.compose.ui.text.font.i) = (r14v2 androidx.compose.ui.text.font.i), (r14v1 androidx.compose.ui.text.font.i) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r15v9 long) = (r15v5 long), (r15v10 long) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r17v11 int) = (r17v8 int), (r17v12 int) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r18v12 int) = (r18v6 int), (r18v13 int) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r22v8 int) = (r22v5 int), (r22v9 int) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r23v6 long) = (r23v3 long), (r23v7 long) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r25v5 int) = (r25v2 int), (r25v6 int) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]
  0x0264: PHI (r27v5 kotlin.jvm.functions.Function1) = (r27v2 kotlin.jvm.functions.Function1), (r27v6 kotlin.jvm.functions.Function1) binds: [B:233:0x02bb, B:192:0x0250] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:194:0x0268 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x026a  */
    /* JADX WARN: Code duplicated, block: B:196:0x026d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0271  */
    /* JADX WARN: Code duplicated, block: B:199:0x0274  */
    /* JADX WARN: Code duplicated, block: B:201:0x0278  */
    /* JADX WARN: Code duplicated, block: B:203:0x027c  */
    /* JADX WARN: Code duplicated, block: B:205:0x027f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0282  */
    /* JADX WARN: Code duplicated, block: B:208:0x0285  */
    /* JADX WARN: Code duplicated, block: B:210:0x0289  */
    /* JADX WARN: Code duplicated, block: B:211:0x028b  */
    /* JADX WARN: Code duplicated, block: B:213:0x028f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0291  */
    /* JADX WARN: Code duplicated, block: B:216:0x0295  */
    /* JADX WARN: Code duplicated, block: B:217:0x0298  */
    /* JADX WARN: Code duplicated, block: B:219:0x029c  */
    /* JADX WARN: Code duplicated, block: B:220:0x029f  */
    /* JADX WARN: Code duplicated, block: B:222:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:224:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:225:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:228:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:230:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:231:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:234:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:237:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:238:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:240:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:241:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:243:0x0306  */
    /* JADX WARN: Code duplicated, block: B:246:0x0335  */
    /* JADX WARN: Code duplicated, block: B:248:0x0339  */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:250:0x0397  */
    /* JADX WARN: Code duplicated, block: B:253:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:88:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x011c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Code duplicated, block: B:97:0x0127  */
    /* JADX WARN: Code duplicated, block: B:99:0x0131  */
    public static final void b(final String str, androidx.compose.ui.q qVar, long j2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.i iVar, long j4, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.text.style.j jVar, long j5, int i2, boolean z, int i3, int i4, Function1 function1, androidx.compose.ui.text.b1 b1Var, androidx.compose.runtime.m mVar, final int i5, final int i6, final int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        long j6;
        int i12;
        int i13;
        int i14;
        androidx.compose.ui.text.font.t tVar2;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.text.font.i iVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z2;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        boolean z3;
        androidx.compose.runtime.i0 i0Var;
        final androidx.compose.ui.q qVar2;
        final long j7;
        final androidx.compose.ui.text.style.j jVar2;
        final int i39;
        final int i40;
        final int i41;
        final Function1 function2;
        final androidx.compose.ui.text.b1 b1Var2;
        final boolean z4;
        final androidx.compose.ui.text.font.t tVar3;
        final long j8;
        final androidx.compose.ui.text.font.i iVar3;
        final long j9;
        final androidx.compose.ui.text.style.k kVar2;
        final long j10;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.q qVar3;
        long j11;
        long j12;
        androidx.compose.ui.text.style.k kVar3;
        androidx.compose.ui.text.style.j jVar3;
        long j13;
        int i42;
        int i43;
        Function1 function3;
        androidx.compose.ui.text.b1 b1Var3;
        long j14;
        float fFloatValue;
        long jC;
        boolean zF;
        Object objU;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1028090691);
        if ((i5 & 6) == 0) {
            i8 = (i0Var2.g(str) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        int i44 = i7 & 2;
        if (i44 == 0) {
            if ((i5 & 48) == 0) {
                i8 |= i0Var2.g(qVar) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                i8 |= 384;
            } else if ((i5 & 384) == 0) {
                if (i0Var2.f(j2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                i8 |= 3072;
                j6 = j3;
            } else {
                j6 = j3;
                if ((i5 & 3072) == 0) {
                    if (i0Var2.f(j6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
            }
            if ((i7 & 16) != 0) {
                i8 |= 24576;
            } else if ((i5 & 24576) == 0) {
                if (i0Var2.g(null)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            i14 = i7 & 32;
            if (i14 != 0) {
                i8 |= 196608;
                tVar2 = tVar;
            } else {
                tVar2 = tVar;
                if ((i5 & 196608) == 0) {
                    if (i0Var2.g(tVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            i16 = i7 & 64;
            i17 = 524288;
            if (i16 != 0) {
                i8 |= 1572864;
                iVar2 = iVar;
            } else {
                iVar2 = iVar;
                if ((i5 & 1572864) == 0) {
                    if (i0Var2.g(iVar2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var2.f(j4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            i21 = i7 & 256;
            if (i21 != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (i0Var2.g(kVar)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i8 |= i22;
            }
            i23 = i7 & 512;
            if (i23 != 0) {
                if ((i5 & 805306368) == 0) {
                    if (i0Var2.g(jVar)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i8 |= i24;
                }
                i25 = i7 & 1024;
                if (i25 != 0) {
                    i26 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (i0Var2.f(j5)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i6 | i27;
                } else {
                    i26 = i6;
                }
                i28 = i7 & Barcode.FORMAT_PDF417;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i6 & 48) != 0) {
                    if (i0Var2.e(i2)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i7 & 4096;
                if (i31 != 0) {
                    if ((i6 & 384) == 0) {
                        z2 = z;
                        if (i0Var2.h(z2)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        i35 = i30 | 3072;
                    } else {
                        i34 = i30;
                        if ((i6 & 3072) == 0) {
                            i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i7 & 16384;
                    if (i36 != 0) {
                        i37 = i35;
                        if ((i6 & 24576) == 0) {
                            i37 |= i0Var2.e(i4) ? 16384 : 8192;
                        }
                        i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            i37 |= i0Var2.i(function1) ? 131072 : 65536;
                        }
                        if ((i6 & 1572864) != 0) {
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0 && i0Var2.g(b1Var)) {
                                i17 = 1048576;
                            }
                            i37 |= i17;
                        }
                        if ((i8 & 306783379) == 306783378 || (i37 & 599187) != 599186) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i0Var2.Z(i8 & 1, z3)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0 || i0Var2.F()) {
                                if (i44 != 0) {
                                    qVar3 = androidx.compose.ui.n.b;
                                } else {
                                    qVar3 = qVar;
                                }
                                if (i9 != 0) {
                                    j11 = androidx.compose.ui.graphics.a0.f7015k;
                                } else {
                                    j11 = j2;
                                }
                                if (i11 != 0) {
                                    j6 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i14 != 0) {
                                    tVar2 = null;
                                }
                                if (i16 != 0) {
                                    iVar2 = null;
                                }
                                if (i19 != 0) {
                                    j12 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j12 = j4;
                                }
                                if (i21 != 0) {
                                    kVar3 = null;
                                } else {
                                    kVar3 = kVar;
                                }
                                if (i23 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                }
                                if (i25 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j5;
                                }
                                if (i28 != 0) {
                                    i42 = 1;
                                } else {
                                    i42 = i2;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i3;
                                }
                                i43 = i36 == 0 ? i4 : 1;
                                if (i38 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                    i37 &= -3670017;
                                }
                                i0Var2.t();
                                androidx.compose.ui.q qVar4 = qVar3;
                                j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                                if (j11 != 16) {
                                    jC = j11;
                                } else if (b1Var3.c() != 16) {
                                    jC = b1Var3.c();
                                } else {
                                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                                }
                                androidx.compose.ui.text.b1 b1VarF = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                                androidx.compose.ui.text.b1 b1Var4 = b1Var3;
                                zF = i0Var2.f(jC);
                                objU = i0Var2.U();
                                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new o5(jC);
                                    i0Var2.t0(objU);
                                }
                                int i45 = i37 << 9;
                                androidx.compose.foundation.text.t0.b(str, qVar4, b1VarF, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i45) | (458752 & i45) | (3670016 & i45) | (i45 & 29360128), 512);
                                i0Var = i0Var2;
                                b1Var2 = b1Var4;
                                qVar2 = qVar4;
                                tVar3 = tVar2;
                                i41 = i43;
                                j7 = j11;
                                function2 = function3;
                                long j15 = j13;
                                z4 = z2;
                                i39 = i42;
                                kVar2 = kVar3;
                                j8 = j6;
                                j9 = j12;
                                jVar2 = jVar3;
                                iVar3 = iVar2;
                                j10 = j15;
                            } else {
                                i0Var2.c0();
                                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                    i37 &= -3670017;
                                }
                                qVar3 = qVar;
                                j11 = j2;
                                j12 = j4;
                                kVar3 = kVar;
                                jVar3 = jVar;
                                j13 = j5;
                                i42 = i2;
                                i40 = i3;
                                i43 = i4;
                                function3 = function1;
                            }
                            b1Var3 = b1Var;
                            i0Var2.t();
                            androidx.compose.ui.q qVar5 = qVar3;
                            j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                            fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                            if (j11 != 16) {
                                jC = j11;
                            } else if (b1Var3.c() != 16) {
                                jC = b1Var3.c();
                            } else {
                                jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                            }
                            androidx.compose.ui.text.b1 b1VarF2 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                            androidx.compose.ui.text.b1 b1Var5 = b1Var3;
                            zF = i0Var2.f(jC);
                            objU = i0Var2.U();
                            if (zF) {
                                objU = new o5(jC);
                                i0Var2.t0(objU);
                            } else {
                                objU = new o5(jC);
                                i0Var2.t0(objU);
                            }
                            int i46 = i37 << 9;
                            androidx.compose.foundation.text.t0.b(str, qVar5, b1VarF2, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i46) | (458752 & i46) | (3670016 & i46) | (i46 & 29360128), 512);
                            i0Var = i0Var2;
                            b1Var2 = b1Var5;
                            qVar2 = qVar5;
                            tVar3 = tVar2;
                            i41 = i43;
                            j7 = j11;
                            function2 = function3;
                            long j16 = j13;
                            z4 = z2;
                            i39 = i42;
                            kVar2 = kVar3;
                            j8 = j6;
                            j9 = j12;
                            jVar2 = jVar3;
                            iVar3 = iVar2;
                            j10 = j16;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            qVar2 = qVar;
                            j7 = j2;
                            jVar2 = jVar;
                            i39 = i2;
                            i40 = i3;
                            i41 = i4;
                            function2 = function1;
                            b1Var2 = b1Var;
                            z4 = z2;
                            tVar3 = tVar2;
                            j8 = j6;
                            iVar3 = iVar2;
                            j9 = j4;
                            kVar2 = kVar;
                            j10 = j5;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                                    int iT2 = androidx.compose.runtime.j.t(i6);
                                    q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i37 = i35 | 24576;
                    i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i37 |= i0Var2.i(function1) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i8 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i8 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        } else {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        }
                        i0Var2.t();
                        androidx.compose.ui.q qVar6 = qVar3;
                        j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j11 != 16) {
                            jC = j11;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                        }
                        androidx.compose.ui.text.b1 b1VarF3 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                        androidx.compose.ui.text.b1 b1Var6 = b1Var3;
                        zF = i0Var2.f(jC);
                        objU = i0Var2.U();
                        if (zF) {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        } else {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        }
                        int i47 = i37 << 9;
                        androidx.compose.foundation.text.t0.b(str, qVar6, b1VarF3, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i47) | (458752 & i47) | (3670016 & i47) | (i47 & 29360128), 512);
                        i0Var = i0Var2;
                        b1Var2 = b1Var6;
                        qVar2 = qVar6;
                        tVar3 = tVar2;
                        i41 = i43;
                        j7 = j11;
                        function2 = function3;
                        long j17 = j13;
                        z4 = z2;
                        i39 = i42;
                        kVar2 = kVar3;
                        j8 = j6;
                        j9 = j12;
                        jVar2 = jVar3;
                        iVar3 = iVar2;
                        j10 = j17;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        qVar2 = qVar;
                        j7 = j2;
                        jVar2 = jVar;
                        i39 = i2;
                        i40 = i3;
                        i41 = i4;
                        function2 = function1;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        iVar3 = iVar2;
                        j9 = j4;
                        kVar2 = kVar;
                        j10 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i30 |= 384;
                z2 = z;
                i33 = i7 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i6 & 3072) == 0) {
                        i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i7 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i6 & 24576) == 0) {
                        i37 |= i0Var2.e(i4) ? 16384 : 8192;
                    }
                    i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i37 |= i0Var2.i(function1) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i8 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i8 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        } else {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        }
                        i0Var2.t();
                        androidx.compose.ui.q qVar7 = qVar3;
                        j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j11 != 16) {
                            jC = j11;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                        }
                        androidx.compose.ui.text.b1 b1VarF4 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                        androidx.compose.ui.text.b1 b1Var7 = b1Var3;
                        zF = i0Var2.f(jC);
                        objU = i0Var2.U();
                        if (zF) {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        } else {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        }
                        int i48 = i37 << 9;
                        androidx.compose.foundation.text.t0.b(str, qVar7, b1VarF4, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i48) | (458752 & i48) | (3670016 & i48) | (i48 & 29360128), 512);
                        i0Var = i0Var2;
                        b1Var2 = b1Var7;
                        qVar2 = qVar7;
                        tVar3 = tVar2;
                        i41 = i43;
                        j7 = j11;
                        function2 = function3;
                        long j18 = j13;
                        z4 = z2;
                        i39 = i42;
                        kVar2 = kVar3;
                        j8 = j6;
                        j9 = j12;
                        jVar2 = jVar3;
                        iVar3 = iVar2;
                        j10 = j18;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        qVar2 = qVar;
                        j7 = j2;
                        jVar2 = jVar;
                        i39 = i2;
                        i40 = i3;
                        i41 = i4;
                        function2 = function1;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        iVar3 = iVar2;
                        j9 = j4;
                        kVar2 = kVar;
                        j10 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i37 |= i0Var2.i(function1) ? 131072 : 65536;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i8 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i8 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    } else {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    }
                    i0Var2.t();
                    androidx.compose.ui.q qVar8 = qVar3;
                    j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j11 != 16) {
                        jC = j11;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                    }
                    androidx.compose.ui.text.b1 b1VarF5 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                    androidx.compose.ui.text.b1 b1Var8 = b1Var3;
                    zF = i0Var2.f(jC);
                    objU = i0Var2.U();
                    if (zF) {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    } else {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    }
                    int i49 = i37 << 9;
                    androidx.compose.foundation.text.t0.b(str, qVar8, b1VarF5, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i49) | (458752 & i49) | (3670016 & i49) | (i49 & 29360128), 512);
                    i0Var = i0Var2;
                    b1Var2 = b1Var8;
                    qVar2 = qVar8;
                    tVar3 = tVar2;
                    i41 = i43;
                    j7 = j11;
                    function2 = function3;
                    long j19 = j13;
                    z4 = z2;
                    i39 = i42;
                    kVar2 = kVar3;
                    j8 = j6;
                    j9 = j12;
                    jVar2 = jVar3;
                    iVar3 = iVar2;
                    j10 = j19;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    j7 = j2;
                    jVar2 = jVar;
                    i39 = i2;
                    i40 = i3;
                    i41 = i4;
                    function2 = function1;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    iVar3 = iVar2;
                    j9 = j4;
                    kVar2 = kVar;
                    j10 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i8 |= 805306368;
            i25 = i7 & 1024;
            if (i25 != 0) {
                i26 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (i0Var2.f(j5)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i6 | i27;
            } else {
                i26 = i6;
            }
            i28 = i7 & Barcode.FORMAT_PDF417;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i6 & 48) != 0) {
                if (i0Var2.e(i2)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i7 & 4096;
            if (i31 != 0) {
                if ((i6 & 384) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i7 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i6 & 3072) == 0) {
                        i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i7 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i6 & 24576) == 0) {
                        i37 |= i0Var2.e(i4) ? 16384 : 8192;
                    }
                    i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i37 |= i0Var2.i(function1) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i8 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i8 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        } else {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        }
                        i0Var2.t();
                        androidx.compose.ui.q qVar9 = qVar3;
                        j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j11 != 16) {
                            jC = j11;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                        }
                        androidx.compose.ui.text.b1 b1VarF6 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                        androidx.compose.ui.text.b1 b1Var9 = b1Var3;
                        zF = i0Var2.f(jC);
                        objU = i0Var2.U();
                        if (zF) {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        } else {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        }
                        int i410 = i37 << 9;
                        androidx.compose.foundation.text.t0.b(str, qVar9, b1VarF6, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i410) | (458752 & i410) | (3670016 & i410) | (i410 & 29360128), 512);
                        i0Var = i0Var2;
                        b1Var2 = b1Var9;
                        qVar2 = qVar9;
                        tVar3 = tVar2;
                        i41 = i43;
                        j7 = j11;
                        function2 = function3;
                        long j110 = j13;
                        z4 = z2;
                        i39 = i42;
                        kVar2 = kVar3;
                        j8 = j6;
                        j9 = j12;
                        jVar2 = jVar3;
                        iVar3 = iVar2;
                        j10 = j110;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        qVar2 = qVar;
                        j7 = j2;
                        jVar2 = jVar;
                        i39 = i2;
                        i40 = i3;
                        i41 = i4;
                        function2 = function1;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        iVar3 = iVar2;
                        j9 = j4;
                        kVar2 = kVar;
                        j10 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i37 |= i0Var2.i(function1) ? 131072 : 65536;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i8 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i8 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    } else {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    }
                    i0Var2.t();
                    androidx.compose.ui.q qVar10 = qVar3;
                    j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j11 != 16) {
                        jC = j11;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                    }
                    androidx.compose.ui.text.b1 b1VarF7 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                    androidx.compose.ui.text.b1 b1Var10 = b1Var3;
                    zF = i0Var2.f(jC);
                    objU = i0Var2.U();
                    if (zF) {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    } else {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    }
                    int i411 = i37 << 9;
                    androidx.compose.foundation.text.t0.b(str, qVar10, b1VarF7, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i411) | (458752 & i411) | (3670016 & i411) | (i411 & 29360128), 512);
                    i0Var = i0Var2;
                    b1Var2 = b1Var10;
                    qVar2 = qVar10;
                    tVar3 = tVar2;
                    i41 = i43;
                    j7 = j11;
                    function2 = function3;
                    long j111 = j13;
                    z4 = z2;
                    i39 = i42;
                    kVar2 = kVar3;
                    j8 = j6;
                    j9 = j12;
                    jVar2 = jVar3;
                    iVar3 = iVar2;
                    j10 = j111;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    j7 = j2;
                    jVar2 = jVar;
                    i39 = i2;
                    i40 = i3;
                    i41 = i4;
                    function2 = function1;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    iVar3 = iVar2;
                    j9 = j4;
                    kVar2 = kVar;
                    j10 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i30 |= 384;
            z2 = z;
            i33 = i7 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i6 & 3072) == 0) {
                    i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i7 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i6 & 24576) == 0) {
                    i37 |= i0Var2.e(i4) ? 16384 : 8192;
                }
                i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i37 |= i0Var2.i(function1) ? 131072 : 65536;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i8 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i8 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    } else {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    }
                    i0Var2.t();
                    androidx.compose.ui.q qVar11 = qVar3;
                    j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j11 != 16) {
                        jC = j11;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                    }
                    androidx.compose.ui.text.b1 b1VarF8 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                    androidx.compose.ui.text.b1 b1Var11 = b1Var3;
                    zF = i0Var2.f(jC);
                    objU = i0Var2.U();
                    if (zF) {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    } else {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    }
                    int i412 = i37 << 9;
                    androidx.compose.foundation.text.t0.b(str, qVar11, b1VarF8, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i412) | (458752 & i412) | (3670016 & i412) | (i412 & 29360128), 512);
                    i0Var = i0Var2;
                    b1Var2 = b1Var11;
                    qVar2 = qVar11;
                    tVar3 = tVar2;
                    i41 = i43;
                    j7 = j11;
                    function2 = function3;
                    long j112 = j13;
                    z4 = z2;
                    i39 = i42;
                    kVar2 = kVar3;
                    j8 = j6;
                    j9 = j12;
                    jVar2 = jVar3;
                    iVar3 = iVar2;
                    j10 = j112;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    j7 = j2;
                    jVar2 = jVar;
                    i39 = i2;
                    i40 = i3;
                    i41 = i4;
                    function2 = function1;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    iVar3 = iVar2;
                    j9 = j4;
                    kVar2 = kVar;
                    j10 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i37 = i35 | 24576;
            i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i37 |= i0Var2.i(function1) ? 131072 : 65536;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i8 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i8 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                } else {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                }
                i0Var2.t();
                androidx.compose.ui.q qVar12 = qVar3;
                j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j11 != 16) {
                    jC = j11;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                }
                androidx.compose.ui.text.b1 b1VarF9 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                androidx.compose.ui.text.b1 b1Var12 = b1Var3;
                zF = i0Var2.f(jC);
                objU = i0Var2.U();
                if (zF) {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                } else {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                }
                int i413 = i37 << 9;
                androidx.compose.foundation.text.t0.b(str, qVar12, b1VarF9, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i413) | (458752 & i413) | (3670016 & i413) | (i413 & 29360128), 512);
                i0Var = i0Var2;
                b1Var2 = b1Var12;
                qVar2 = qVar12;
                tVar3 = tVar2;
                i41 = i43;
                j7 = j11;
                function2 = function3;
                long j113 = j13;
                z4 = z2;
                i39 = i42;
                kVar2 = kVar3;
                j8 = j6;
                j9 = j12;
                jVar2 = jVar3;
                iVar3 = iVar2;
                j10 = j113;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                j7 = j2;
                jVar2 = jVar;
                i39 = i2;
                i40 = i3;
                i41 = i4;
                function2 = function1;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                iVar3 = iVar2;
                j9 = j4;
                kVar2 = kVar;
                j10 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            i8 |= 384;
        } else if ((i5 & 384) == 0) {
            if (i0Var2.f(j2)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i8 |= i10;
        }
        i11 = i7 & 8;
        if (i11 != 0) {
            i8 |= 3072;
            j6 = j3;
        } else {
            j6 = j3;
            if ((i5 & 3072) == 0) {
                if (i0Var2.f(j6)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i5 & 24576) == 0) {
            if (i0Var2.g(null)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i8 |= i13;
        }
        i14 = i7 & 32;
        if (i14 != 0) {
            i8 |= 196608;
            tVar2 = tVar;
        } else {
            tVar2 = tVar;
            if ((i5 & 196608) == 0) {
                if (i0Var2.g(tVar2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
        }
        i16 = i7 & 64;
        i17 = 524288;
        if (i16 != 0) {
            i8 |= 1572864;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            if ((i5 & 1572864) == 0) {
                if (i0Var2.g(iVar2)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
        }
        i19 = i7 & 128;
        if (i19 != 0) {
            i8 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (i0Var2.f(j4)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i8 |= i20;
        }
        i21 = i7 & 256;
        if (i21 != 0) {
            i8 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            if (i0Var2.g(kVar)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i8 |= i22;
        }
        i23 = i7 & 512;
        if (i23 != 0) {
            if ((i5 & 805306368) == 0) {
                if (i0Var2.g(jVar)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i8 |= i24;
            }
            i25 = i7 & 1024;
            if (i25 != 0) {
                i26 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (i0Var2.f(j5)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i6 | i27;
            } else {
                i26 = i6;
            }
            i28 = i7 & Barcode.FORMAT_PDF417;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i6 & 48) != 0) {
                if (i0Var2.e(i2)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i7 & 4096;
            if (i31 != 0) {
                if ((i6 & 384) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i7 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i6 & 3072) == 0) {
                        i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i7 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i6 & 24576) == 0) {
                        i37 |= i0Var2.e(i4) ? 16384 : 8192;
                    }
                    i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        i37 |= i0Var2.i(function1) ? 131072 : 65536;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i8 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i8 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        } else {
                            if (i44 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i9 != 0) {
                                j11 = androidx.compose.ui.graphics.a0.f7015k;
                            } else {
                                j11 = j2;
                            }
                            if (i11 != 0) {
                                j6 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i14 != 0) {
                                tVar2 = null;
                            }
                            if (i16 != 0) {
                                iVar2 = null;
                            }
                            if (i19 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i21 != 0) {
                                kVar3 = null;
                            } else {
                                kVar3 = kVar;
                            }
                            if (i23 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                            }
                            if (i25 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i28 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i2;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i3;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                i37 &= -3670017;
                            } else {
                                b1Var3 = b1Var;
                            }
                        }
                        i0Var2.t();
                        androidx.compose.ui.q qVar13 = qVar3;
                        j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j11 != 16) {
                            jC = j11;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                        }
                        androidx.compose.ui.text.b1 b1VarF10 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                        androidx.compose.ui.text.b1 b1Var13 = b1Var3;
                        zF = i0Var2.f(jC);
                        objU = i0Var2.U();
                        if (zF) {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        } else {
                            objU = new o5(jC);
                            i0Var2.t0(objU);
                        }
                        int i414 = i37 << 9;
                        androidx.compose.foundation.text.t0.b(str, qVar13, b1VarF10, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i414) | (458752 & i414) | (3670016 & i414) | (i414 & 29360128), 512);
                        i0Var = i0Var2;
                        b1Var2 = b1Var13;
                        qVar2 = qVar13;
                        tVar3 = tVar2;
                        i41 = i43;
                        j7 = j11;
                        function2 = function3;
                        long j114 = j13;
                        z4 = z2;
                        i39 = i42;
                        kVar2 = kVar3;
                        j8 = j6;
                        j9 = j12;
                        jVar2 = jVar3;
                        iVar3 = iVar2;
                        j10 = j114;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        qVar2 = qVar;
                        j7 = j2;
                        jVar2 = jVar;
                        i39 = i2;
                        i40 = i3;
                        i41 = i4;
                        function2 = function1;
                        b1Var2 = b1Var;
                        z4 = z2;
                        tVar3 = tVar2;
                        j8 = j6;
                        iVar3 = iVar2;
                        j9 = j4;
                        kVar2 = kVar;
                        j10 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i37 |= i0Var2.i(function1) ? 131072 : 65536;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i8 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i8 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    } else {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    }
                    i0Var2.t();
                    androidx.compose.ui.q qVar14 = qVar3;
                    j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j11 != 16) {
                        jC = j11;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                    }
                    androidx.compose.ui.text.b1 b1VarF11 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                    androidx.compose.ui.text.b1 b1Var14 = b1Var3;
                    zF = i0Var2.f(jC);
                    objU = i0Var2.U();
                    if (zF) {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    } else {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    }
                    int i415 = i37 << 9;
                    androidx.compose.foundation.text.t0.b(str, qVar14, b1VarF11, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i415) | (458752 & i415) | (3670016 & i415) | (i415 & 29360128), 512);
                    i0Var = i0Var2;
                    b1Var2 = b1Var14;
                    qVar2 = qVar14;
                    tVar3 = tVar2;
                    i41 = i43;
                    j7 = j11;
                    function2 = function3;
                    long j115 = j13;
                    z4 = z2;
                    i39 = i42;
                    kVar2 = kVar3;
                    j8 = j6;
                    j9 = j12;
                    jVar2 = jVar3;
                    iVar3 = iVar2;
                    j10 = j115;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    j7 = j2;
                    jVar2 = jVar;
                    i39 = i2;
                    i40 = i3;
                    i41 = i4;
                    function2 = function1;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    iVar3 = iVar2;
                    j9 = j4;
                    kVar2 = kVar;
                    j10 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i30 |= 384;
            z2 = z;
            i33 = i7 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i6 & 3072) == 0) {
                    i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i7 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i6 & 24576) == 0) {
                    i37 |= i0Var2.e(i4) ? 16384 : 8192;
                }
                i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i37 |= i0Var2.i(function1) ? 131072 : 65536;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i8 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i8 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    } else {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    }
                    i0Var2.t();
                    androidx.compose.ui.q qVar15 = qVar3;
                    j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j11 != 16) {
                        jC = j11;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                    }
                    androidx.compose.ui.text.b1 b1VarF12 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                    androidx.compose.ui.text.b1 b1Var15 = b1Var3;
                    zF = i0Var2.f(jC);
                    objU = i0Var2.U();
                    if (zF) {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    } else {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    }
                    int i416 = i37 << 9;
                    androidx.compose.foundation.text.t0.b(str, qVar15, b1VarF12, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i416) | (458752 & i416) | (3670016 & i416) | (i416 & 29360128), 512);
                    i0Var = i0Var2;
                    b1Var2 = b1Var15;
                    qVar2 = qVar15;
                    tVar3 = tVar2;
                    i41 = i43;
                    j7 = j11;
                    function2 = function3;
                    long j116 = j13;
                    z4 = z2;
                    i39 = i42;
                    kVar2 = kVar3;
                    j8 = j6;
                    j9 = j12;
                    jVar2 = jVar3;
                    iVar3 = iVar2;
                    j10 = j116;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    j7 = j2;
                    jVar2 = jVar;
                    i39 = i2;
                    i40 = i3;
                    i41 = i4;
                    function2 = function1;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    iVar3 = iVar2;
                    j9 = j4;
                    kVar2 = kVar;
                    j10 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i37 = i35 | 24576;
            i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i37 |= i0Var2.i(function1) ? 131072 : 65536;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i8 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i8 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                } else {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                }
                i0Var2.t();
                androidx.compose.ui.q qVar16 = qVar3;
                j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j11 != 16) {
                    jC = j11;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                }
                androidx.compose.ui.text.b1 b1VarF13 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                androidx.compose.ui.text.b1 b1Var16 = b1Var3;
                zF = i0Var2.f(jC);
                objU = i0Var2.U();
                if (zF) {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                } else {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                }
                int i417 = i37 << 9;
                androidx.compose.foundation.text.t0.b(str, qVar16, b1VarF13, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i417) | (458752 & i417) | (3670016 & i417) | (i417 & 29360128), 512);
                i0Var = i0Var2;
                b1Var2 = b1Var16;
                qVar2 = qVar16;
                tVar3 = tVar2;
                i41 = i43;
                j7 = j11;
                function2 = function3;
                long j117 = j13;
                z4 = z2;
                i39 = i42;
                kVar2 = kVar3;
                j8 = j6;
                j9 = j12;
                jVar2 = jVar3;
                iVar3 = iVar2;
                j10 = j117;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                j7 = j2;
                jVar2 = jVar;
                i39 = i2;
                i40 = i3;
                i41 = i4;
                function2 = function1;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                iVar3 = iVar2;
                j9 = j4;
                kVar2 = kVar;
                j10 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 805306368;
        i25 = i7 & 1024;
        if (i25 != 0) {
            i26 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            if (i0Var2.f(j5)) {
                i27 = 4;
            } else {
                i27 = 2;
            }
            i26 = i6 | i27;
        } else {
            i26 = i6;
        }
        i28 = i7 & Barcode.FORMAT_PDF417;
        if (i28 != 0) {
            i26 |= 48;
        } else if ((i6 & 48) != 0) {
            if (i0Var2.e(i2)) {
                i29 = 32;
            } else {
                i29 = 16;
            }
            i26 |= i29;
        }
        i30 = i26;
        i31 = i7 & 4096;
        if (i31 != 0) {
            if ((i6 & 384) == 0) {
                z2 = z;
                if (i0Var2.h(z2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i30 |= i32;
            }
            i33 = i7 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i6 & 3072) == 0) {
                    i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i7 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i6 & 24576) == 0) {
                    i37 |= i0Var2.e(i4) ? 16384 : 8192;
                }
                i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    i37 |= i0Var2.i(function1) ? 131072 : 65536;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i8 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i8 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    } else {
                        if (i44 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i9 != 0) {
                            j11 = androidx.compose.ui.graphics.a0.f7015k;
                        } else {
                            j11 = j2;
                        }
                        if (i11 != 0) {
                            j6 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i14 != 0) {
                            tVar2 = null;
                        }
                        if (i16 != 0) {
                            iVar2 = null;
                        }
                        if (i19 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i21 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i23 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                        }
                        if (i25 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i28 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i2;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i3;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            i37 &= -3670017;
                        } else {
                            b1Var3 = b1Var;
                        }
                    }
                    i0Var2.t();
                    androidx.compose.ui.q qVar17 = qVar3;
                    j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j11 != 16) {
                        jC = j11;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                    }
                    androidx.compose.ui.text.b1 b1VarF14 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                    androidx.compose.ui.text.b1 b1Var17 = b1Var3;
                    zF = i0Var2.f(jC);
                    objU = i0Var2.U();
                    if (zF) {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    } else {
                        objU = new o5(jC);
                        i0Var2.t0(objU);
                    }
                    int i418 = i37 << 9;
                    androidx.compose.foundation.text.t0.b(str, qVar17, b1VarF14, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i418) | (458752 & i418) | (3670016 & i418) | (i418 & 29360128), 512);
                    i0Var = i0Var2;
                    b1Var2 = b1Var17;
                    qVar2 = qVar17;
                    tVar3 = tVar2;
                    i41 = i43;
                    j7 = j11;
                    function2 = function3;
                    long j118 = j13;
                    z4 = z2;
                    i39 = i42;
                    kVar2 = kVar3;
                    j8 = j6;
                    j9 = j12;
                    jVar2 = jVar3;
                    iVar3 = iVar2;
                    j10 = j118;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    j7 = j2;
                    jVar2 = jVar;
                    i39 = i2;
                    i40 = i3;
                    i41 = i4;
                    function2 = function1;
                    b1Var2 = b1Var;
                    z4 = z2;
                    tVar3 = tVar2;
                    j8 = j6;
                    iVar3 = iVar2;
                    j9 = j4;
                    kVar2 = kVar;
                    j10 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i37 = i35 | 24576;
            i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i37 |= i0Var2.i(function1) ? 131072 : 65536;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i8 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i8 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                } else {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                }
                i0Var2.t();
                androidx.compose.ui.q qVar18 = qVar3;
                j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j11 != 16) {
                    jC = j11;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                }
                androidx.compose.ui.text.b1 b1VarF15 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                androidx.compose.ui.text.b1 b1Var18 = b1Var3;
                zF = i0Var2.f(jC);
                objU = i0Var2.U();
                if (zF) {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                } else {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                }
                int i419 = i37 << 9;
                androidx.compose.foundation.text.t0.b(str, qVar18, b1VarF15, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i419) | (458752 & i419) | (3670016 & i419) | (i419 & 29360128), 512);
                i0Var = i0Var2;
                b1Var2 = b1Var18;
                qVar2 = qVar18;
                tVar3 = tVar2;
                i41 = i43;
                j7 = j11;
                function2 = function3;
                long j119 = j13;
                z4 = z2;
                i39 = i42;
                kVar2 = kVar3;
                j8 = j6;
                j9 = j12;
                jVar2 = jVar3;
                iVar3 = iVar2;
                j10 = j119;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                j7 = j2;
                jVar2 = jVar;
                i39 = i2;
                i40 = i3;
                i41 = i4;
                function2 = function1;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                iVar3 = iVar2;
                j9 = j4;
                kVar2 = kVar;
                j10 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i30 |= 384;
        z2 = z;
        i33 = i7 & 8192;
        if (i33 != 0) {
            i35 = i30 | 3072;
        } else {
            i34 = i30;
            if ((i6 & 3072) == 0) {
                i35 = i34 | (i0Var2.e(i3) ? 2048 : 1024);
            } else {
                i35 = i34;
            }
        }
        i36 = i7 & 16384;
        if (i36 != 0) {
            i37 = i35;
            if ((i6 & 24576) == 0) {
                i37 |= i0Var2.e(i4) ? 16384 : 8192;
            }
            i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i6 & 196608) == 0) {
                i37 |= i0Var2.i(function1) ? 131072 : 65536;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i8 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i8 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                } else {
                    if (i44 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i9 != 0) {
                        j11 = androidx.compose.ui.graphics.a0.f7015k;
                    } else {
                        j11 = j2;
                    }
                    if (i11 != 0) {
                        j6 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i14 != 0) {
                        tVar2 = null;
                    }
                    if (i16 != 0) {
                        iVar2 = null;
                    }
                    if (i19 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i21 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i23 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i25 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i28 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i2;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i3;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        i37 &= -3670017;
                    } else {
                        b1Var3 = b1Var;
                    }
                }
                i0Var2.t();
                androidx.compose.ui.q qVar19 = qVar3;
                j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j11 != 16) {
                    jC = j11;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
                }
                androidx.compose.ui.text.b1 b1VarF16 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
                androidx.compose.ui.text.b1 b1Var19 = b1Var3;
                zF = i0Var2.f(jC);
                objU = i0Var2.U();
                if (zF) {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                } else {
                    objU = new o5(jC);
                    i0Var2.t0(objU);
                }
                int i4110 = i37 << 9;
                androidx.compose.foundation.text.t0.b(str, qVar19, b1VarF16, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i4110) | (458752 & i4110) | (3670016 & i4110) | (i4110 & 29360128), 512);
                i0Var = i0Var2;
                b1Var2 = b1Var19;
                qVar2 = qVar19;
                tVar3 = tVar2;
                i41 = i43;
                j7 = j11;
                function2 = function3;
                long j1110 = j13;
                z4 = z2;
                i39 = i42;
                kVar2 = kVar3;
                j8 = j6;
                j9 = j12;
                jVar2 = jVar3;
                iVar3 = iVar2;
                j10 = j1110;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                j7 = j2;
                jVar2 = jVar;
                i39 = i2;
                i40 = i3;
                i41 = i4;
                function2 = function1;
                b1Var2 = b1Var;
                z4 = z2;
                tVar3 = tVar2;
                j8 = j6;
                iVar3 = iVar2;
                j9 = j4;
                kVar2 = kVar;
                j10 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i37 = i35 | 24576;
        i38 = i7 & MessageValidator.MAX_MESSAGE_LEN;
        if (i38 != 0) {
            i37 |= 196608;
        } else if ((i6 & 196608) == 0) {
            i37 |= i0Var2.i(function1) ? 131072 : 65536;
        }
        if ((i6 & 1572864) != 0) {
            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
                i17 = 1048576;
            }
            i37 |= i17;
        }
        if ((i8 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var2.Z(i8 & 1, z3)) {
            i0Var2.e0();
            if ((i5 & 1) != 0) {
                if (i44 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if (i9 != 0) {
                    j11 = androidx.compose.ui.graphics.a0.f7015k;
                } else {
                    j11 = j2;
                }
                if (i11 != 0) {
                    j6 = androidx.compose.ui.unit.o.f8739c;
                }
                if (i14 != 0) {
                    tVar2 = null;
                }
                if (i16 != 0) {
                    iVar2 = null;
                }
                if (i19 != 0) {
                    j12 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j12 = j4;
                }
                if (i21 != 0) {
                    kVar3 = null;
                } else {
                    kVar3 = kVar;
                }
                if (i23 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar;
                }
                if (i25 != 0) {
                    j13 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j13 = j5;
                }
                if (i28 != 0) {
                    i42 = 1;
                } else {
                    i42 = i2;
                }
                if (i31 != 0) {
                    z2 = true;
                }
                if (i33 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i36 == 0) {
                }
                if (i38 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                    b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    i37 &= -3670017;
                } else {
                    b1Var3 = b1Var;
                }
            } else {
                if (i44 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if (i9 != 0) {
                    j11 = androidx.compose.ui.graphics.a0.f7015k;
                } else {
                    j11 = j2;
                }
                if (i11 != 0) {
                    j6 = androidx.compose.ui.unit.o.f8739c;
                }
                if (i14 != 0) {
                    tVar2 = null;
                }
                if (i16 != 0) {
                    iVar2 = null;
                }
                if (i19 != 0) {
                    j12 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j12 = j4;
                }
                if (i21 != 0) {
                    kVar3 = null;
                } else {
                    kVar3 = kVar;
                }
                if (i23 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar;
                }
                if (i25 != 0) {
                    j13 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j13 = j5;
                }
                if (i28 != 0) {
                    i42 = 1;
                } else {
                    i42 = i2;
                }
                if (i31 != 0) {
                    z2 = true;
                }
                if (i33 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i3;
                }
                if (i36 == 0) {
                }
                if (i38 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                    b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    i37 &= -3670017;
                } else {
                    b1Var3 = b1Var;
                }
            }
            i0Var2.t();
            androidx.compose.ui.q qVar110 = qVar3;
            j14 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
            fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
            if (j11 != 16) {
                jC = j11;
            } else if (b1Var3.c() != 16) {
                jC = b1Var3.c();
            } else {
                jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j14, 14);
            }
            androidx.compose.ui.text.b1 b1VarF17 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j6, tVar2, iVar2, j12, kVar3, jVar3 != null ? jVar3.f8659a : 0, j13, 16609105);
            androidx.compose.ui.text.b1 b1Var110 = b1Var3;
            zF = i0Var2.f(jC);
            objU = i0Var2.U();
            if (zF) {
                objU = new o5(jC);
                i0Var2.t0(objU);
            } else {
                objU = new o5(jC);
                i0Var2.t0(objU);
            }
            int i4111 = i37 << 9;
            androidx.compose.foundation.text.t0.b(str, qVar110, b1VarF17, function3, i42, z2, i40, i43, (androidx.compose.ui.graphics.d0) objU, i0Var2, (i8 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111) | (458752 & i4111) | (3670016 & i4111) | (i4111 & 29360128), 512);
            i0Var = i0Var2;
            b1Var2 = b1Var110;
            qVar2 = qVar110;
            tVar3 = tVar2;
            i41 = i43;
            j7 = j11;
            function2 = function3;
            long j1111 = j13;
            z4 = z2;
            i39 = i42;
            kVar2 = kVar3;
            j8 = j6;
            j9 = j12;
            jVar2 = jVar3;
            iVar3 = iVar2;
            j10 = j1111;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
            j7 = j2;
            jVar2 = jVar;
            i39 = i2;
            i40 = i3;
            i41 = i4;
            function2 = function1;
            b1Var2 = b1Var;
            z4 = z2;
            tVar3 = tVar2;
            j8 = j6;
            iVar3 = iVar2;
            j9 = j4;
            kVar2 = kVar;
            j10 = j5;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.l5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i6);
                    q5.b(str, qVar2, j7, j8, tVar3, iVar3, j9, kVar2, jVar2, j10, i39, z4, i40, i41, function2, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0135  */
    /* JADX WARN: Code duplicated, block: B:103:0x013b  */
    /* JADX WARN: Code duplicated, block: B:104:0x013e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0143  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:112:0x0156  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0166  */
    /* JADX WARN: Code duplicated, block: B:120:0x016b  */
    /* JADX WARN: Code duplicated, block: B:122:0x016f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0177  */
    /* JADX WARN: Code duplicated, block: B:125:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0184  */
    /* JADX WARN: Code duplicated, block: B:131:0x018c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0193  */
    /* JADX WARN: Code duplicated, block: B:136:0x019d  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01de  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:170:0x0206  */
    /* JADX WARN: Code duplicated, block: B:174:0x0213  */
    /* JADX WARN: Code duplicated, block: B:177:0x021d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0227  */
    /* JADX WARN: Code duplicated, block: B:186:0x024c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x024e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0252  */
    /* JADX WARN: Code duplicated, block: B:191:0x0256  */
    /* JADX WARN: Code duplicated, block: B:192:0x0259  */
    /* JADX WARN: Code duplicated, block: B:194:0x025d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0260  */
    /* JADX WARN: Code duplicated, block: B:197:0x0264  */
    /* JADX WARN: Code duplicated, block: B:198:0x0267  */
    /* JADX WARN: Code duplicated, block: B:200:0x026b  */
    /* JADX WARN: Code duplicated, block: B:202:0x026f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0272  */
    /* JADX WARN: Code duplicated, block: B:205:0x0276  */
    /* JADX WARN: Code duplicated, block: B:206:0x027b  */
    /* JADX WARN: Code duplicated, block: B:209:0x0281  */
    /* JADX WARN: Code duplicated, block: B:211:0x029f  */
    /* JADX WARN: Code duplicated, block: B:214:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:215:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:217:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:218:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:221:0x02f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:226:0x032c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0338 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x033a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0356  */
    /* JADX WARN: Code duplicated, block: B:236:0x0371 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x0373  */
    /* JADX WARN: Code duplicated, block: B:239:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:242:0x03db  */
    /* JADX WARN: Code duplicated, block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x0101  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:86:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0119  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:98:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x012f  */
    public static final void c(final androidx.compose.ui.text.h hVar, final androidx.compose.ui.q qVar, long j2, long j3, androidx.compose.ui.text.font.t tVar, long j4, final androidx.compose.ui.text.style.j jVar, long j5, final int i2, boolean z, final int i3, int i4, Map map, final Function1 function1, androidx.compose.ui.text.b1 b1Var, androidx.compose.runtime.m mVar, final int i5, final int i6, final int i7) {
        int i8;
        long j6;
        long j7;
        final androidx.compose.ui.text.font.t tVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z3;
        androidx.compose.runtime.i0 i0Var;
        final boolean z4;
        final long j8;
        final long j9;
        final int i22;
        final Map map2;
        final androidx.compose.ui.text.b1 b1Var2;
        final long j10;
        final long j11;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.text.font.t tVar3;
        long j12;
        long j13;
        int i23;
        Map mapC;
        androidx.compose.ui.text.b1 b1Var3;
        long j14;
        long j15;
        androidx.compose.ui.text.font.t tVar4;
        Map map3;
        long j16;
        long j17;
        float fFloatValue;
        long jC;
        long jD;
        boolean zF;
        Object objU;
        androidx.compose.ui.text.y0 y0Var;
        boolean zG;
        Object objU2;
        boolean zF2;
        Object objU3;
        int i24;
        int i25;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(744129681);
        if ((i5 & 6) == 0) {
            i8 = (i0Var2.g(hVar) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            i8 |= i0Var2.g(qVar) ? 32 : 16;
        }
        int i26 = i7 & 4;
        if (i26 != 0) {
            i8 |= 384;
            j6 = j2;
        } else {
            j6 = j2;
            if ((i5 & 384) == 0) {
                i8 |= i0Var2.f(j6) ? 256 : 128;
            }
        }
        int i27 = i7 & 8;
        if (i27 != 0) {
            i8 |= 3072;
            j7 = j3;
        } else {
            j7 = j3;
            if ((i5 & 3072) == 0) {
                i8 |= i0Var2.f(j7) ? 2048 : 1024;
            }
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i5 & 24576) == 0) {
            i8 |= i0Var2.g(null) ? 16384 : 8192;
        }
        int i28 = i7 & 32;
        int i29 = Streams.DEFAULT_BUFFER_SIZE;
        if (i28 != 0) {
            i8 |= 196608;
            tVar2 = tVar;
        } else {
            tVar2 = tVar;
            if ((i5 & 196608) == 0) {
                i8 |= i0Var2.g(tVar2) ? 131072 : 65536;
            }
        }
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            i8 |= i0Var2.g(null) ? 1048576 : 524288;
        }
        int i30 = i7 & 128;
        int i31 = 4194304;
        if (i30 == 0) {
            i9 = i8;
            if ((i5 & 12582912) == 0) {
                i9 |= i0Var2.f(j4) ? 8388608 : 4194304;
            }
            if ((i7 & 256) != 0) {
                if ((i5 & 100663296) == 0) {
                    if (i0Var2.g(null)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i9 |= i10;
                }
                if ((i5 & 805306368) == 0) {
                    if (i0Var2.g(jVar)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                    i9 |= i25;
                }
                i11 = i7 & 1024;
                if (i11 != 0) {
                    i12 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (i0Var2.f(j5)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i12 = i6 | i13;
                } else {
                    i12 = i6;
                }
                if ((i6 & 48) != 0) {
                    if (i0Var2.e(i2)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i12 |= i24;
                }
                i14 = i12;
                i15 = i7 & 4096;
                if (i15 != 0) {
                    if ((i6 & 384) == 0) {
                        z2 = z;
                        if (i0Var2.h(z2)) {
                            i16 = 256;
                        } else {
                            i16 = 128;
                        }
                        i14 |= i16;
                    }
                    i17 = i14;
                    if ((i6 & 3072) == 0) {
                        i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
                    } else {
                        i18 = i17;
                    }
                    i19 = i7 & 16384;
                    if (i19 != 0) {
                        i20 = i18;
                        if ((i6 & 24576) == 0) {
                            i20 |= i0Var2.e(i4) ? 16384 : 8192;
                        }
                        i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                        if (i21 != 0) {
                            i20 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            if (i0Var2.i(map)) {
                                i29 = 131072;
                            }
                            i20 |= i29;
                        }
                        if ((i6 & 1572864) == 0) {
                            i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                        }
                        if ((i6 & 12582912) != 0) {
                            if ((i7 & 131072) == 0 && i0Var2.g(b1Var)) {
                                i31 = 8388608;
                            }
                            i20 |= i31;
                        }
                        if ((i9 & 306783379) == 306783378 || (i20 & 4793491) != 4793490) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i0Var2.Z(i9 & 1, z3)) {
                            i0Var2.e0();
                            if ((i5 & 1) != 0 || i0Var2.F()) {
                                if (i26 != 0) {
                                    j6 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                if (i27 != 0) {
                                    j7 = androidx.compose.ui.unit.o.f8739c;
                                }
                                if (i28 != 0) {
                                    tVar3 = null;
                                } else {
                                    tVar3 = tVar2;
                                }
                                if (i30 != 0) {
                                    j12 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j12 = j4;
                                }
                                if (i11 != 0) {
                                    j13 = androidx.compose.ui.unit.o.f8739c;
                                } else {
                                    j13 = j5;
                                }
                                if (i15 != 0) {
                                    z2 = true;
                                }
                                if (i19 != 0) {
                                    i23 = 1;
                                } else {
                                    i23 = i4;
                                }
                                if (i21 != 0) {
                                    mapC = kotlin.collections.p0.c();
                                } else {
                                    mapC = map;
                                }
                                if ((i7 & 131072) != 0) {
                                    i20 &= -29360129;
                                    b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                                } else {
                                    b1Var3 = b1Var;
                                }
                                j14 = j7;
                                j15 = j13;
                                tVar4 = tVar3;
                                map3 = mapC;
                                j16 = j6;
                            } else {
                                i0Var2.c0();
                                if ((i7 & 131072) != 0) {
                                    i20 &= -29360129;
                                }
                                j12 = j4;
                                j15 = j5;
                                i23 = i4;
                                b1Var3 = b1Var;
                                z2 = z2;
                                tVar4 = tVar2;
                                j16 = j6;
                                j14 = j7;
                                map3 = map;
                            }
                            i0Var2.t();
                            j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                            fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                            if (j16 != 16) {
                                jC = j16;
                            } else if (b1Var3.c() != 16) {
                                jC = b1Var3.c();
                            } else {
                                jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                            }
                            jD = ((c0) i0Var2.k(d0.f5512a)).d();
                            zF = i0Var2.f(jD);
                            objU = i0Var2.U();
                            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (zF || objU == w0Var) {
                                objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                                i0Var2.t0(objU);
                            }
                            y0Var = (androidx.compose.ui.text.y0) objU;
                            zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                            objU2 = i0Var2.U();
                            if (zG || objU2 == w0Var) {
                                n5 n5Var = new n5(y0Var, 0);
                                hVar.getClass();
                                androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d(hVar);
                                dVar.d(n5Var);
                                objU2 = dVar.j();
                                i0Var2.t0(objU2);
                            }
                            androidx.compose.ui.text.h hVar2 = (androidx.compose.ui.text.h) objU2;
                            androidx.compose.ui.text.b1 b1VarF = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                            zF2 = i0Var2.f(jC);
                            objU3 = i0Var2.U();
                            if (zF2 || objU3 == w0Var) {
                                objU3 = new p5(jC);
                                i0Var2.t0(objU3);
                            }
                            int i32 = i20 << 9;
                            i0Var = i0Var2;
                            androidx.compose.foundation.text.t0.a(hVar2, qVar, b1VarF, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i32) | (458752 & i32) | (3670016 & i32) | (29360128 & i32) | (i32 & 234881024), 0, 1024);
                            j10 = j16;
                            z4 = z2;
                            i22 = i23;
                            map2 = map3;
                            b1Var2 = b1Var3;
                            j8 = j14;
                            tVar2 = tVar4;
                            j9 = j12;
                            j11 = j15;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            z4 = z2;
                            j8 = j7;
                            j9 = j4;
                            i22 = i4;
                            map2 = map;
                            b1Var2 = b1Var;
                            j10 = j6;
                            j11 = j5;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                                    int iT2 = androidx.compose.runtime.j.t(i6);
                                    q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i20 = i18 | 24576;
                    i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i21 != 0) {
                        i20 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (i0Var2.i(map)) {
                            i29 = 131072;
                        }
                        i20 |= i29;
                    }
                    if ((i6 & 1572864) == 0) {
                        i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 131072) == 0) {
                            i31 = 8388608;
                        }
                        i20 |= i31;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i9 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        } else {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        }
                        i0Var2.t();
                        j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j16 != 16) {
                            jC = j16;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                        }
                        jD = ((c0) i0Var2.k(d0.f5512a)).d();
                        zF = i0Var2.f(jD);
                        objU = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zF) {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        }
                        y0Var = (androidx.compose.ui.text.y0) objU;
                        zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                        objU2 = i0Var2.U();
                        if (zG) {
                            n5 n5Var2 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d(hVar);
                            dVar2.d(n5Var2);
                            objU2 = dVar2.j();
                            i0Var2.t0(objU2);
                        } else {
                            n5 n5Var3 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar3 = new androidx.compose.ui.text.d(hVar);
                            dVar3.d(n5Var3);
                            objU2 = dVar3.j();
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.text.h hVar3 = (androidx.compose.ui.text.h) objU2;
                        androidx.compose.ui.text.b1 b1VarF2 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                        zF2 = i0Var2.f(jC);
                        objU3 = i0Var2.U();
                        if (zF2) {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        } else {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        }
                        int i33 = i20 << 9;
                        i0Var = i0Var2;
                        androidx.compose.foundation.text.t0.a(hVar3, qVar, b1VarF2, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i33) | (458752 & i33) | (3670016 & i33) | (29360128 & i33) | (i33 & 234881024), 0, 1024);
                        j10 = j16;
                        z4 = z2;
                        i22 = i23;
                        map2 = map3;
                        b1Var2 = b1Var3;
                        j8 = j14;
                        tVar2 = tVar4;
                        j9 = j12;
                        j11 = j15;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        z4 = z2;
                        j8 = j7;
                        j9 = j4;
                        i22 = i4;
                        map2 = map;
                        b1Var2 = b1Var;
                        j10 = j6;
                        j11 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i14 |= 384;
                z2 = z;
                i17 = i14;
                if ((i6 & 3072) == 0) {
                    i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
                } else {
                    i18 = i17;
                }
                i19 = i7 & 16384;
                if (i19 != 0) {
                    i20 = i18;
                    if ((i6 & 24576) == 0) {
                        i20 |= i0Var2.e(i4) ? 16384 : 8192;
                    }
                    i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i21 != 0) {
                        i20 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (i0Var2.i(map)) {
                            i29 = 131072;
                        }
                        i20 |= i29;
                    }
                    if ((i6 & 1572864) == 0) {
                        i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 131072) == 0) {
                            i31 = 8388608;
                        }
                        i20 |= i31;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i9 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        } else {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        }
                        i0Var2.t();
                        j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j16 != 16) {
                            jC = j16;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                        }
                        jD = ((c0) i0Var2.k(d0.f5512a)).d();
                        zF = i0Var2.f(jD);
                        objU = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (zF) {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        }
                        y0Var = (androidx.compose.ui.text.y0) objU;
                        zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                        objU2 = i0Var2.U();
                        if (zG) {
                            n5 n5Var4 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar4 = new androidx.compose.ui.text.d(hVar);
                            dVar4.d(n5Var4);
                            objU2 = dVar4.j();
                            i0Var2.t0(objU2);
                        } else {
                            n5 n5Var5 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar5 = new androidx.compose.ui.text.d(hVar);
                            dVar5.d(n5Var5);
                            objU2 = dVar5.j();
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.text.h hVar4 = (androidx.compose.ui.text.h) objU2;
                        androidx.compose.ui.text.b1 b1VarF3 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                        zF2 = i0Var2.f(jC);
                        objU3 = i0Var2.U();
                        if (zF2) {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        } else {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        }
                        int i34 = i20 << 9;
                        i0Var = i0Var2;
                        androidx.compose.foundation.text.t0.a(hVar4, qVar, b1VarF3, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i34) | (458752 & i34) | (3670016 & i34) | (29360128 & i34) | (i34 & 234881024), 0, 1024);
                        j10 = j16;
                        z4 = z2;
                        i22 = i23;
                        map2 = map3;
                        b1Var2 = b1Var3;
                        j8 = j14;
                        tVar2 = tVar4;
                        j9 = j12;
                        j11 = j15;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        z4 = z2;
                        j8 = j7;
                        j9 = j4;
                        i22 = i4;
                        map2 = map;
                        b1Var2 = b1Var;
                        j10 = j6;
                        j11 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i20 = i18 | 24576;
                i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i21 != 0) {
                    i20 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (i0Var2.i(map)) {
                        i29 = 131072;
                    }
                    i20 |= i29;
                }
                if ((i6 & 1572864) == 0) {
                    i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 131072) == 0) {
                        i31 = 8388608;
                    }
                    i20 |= i31;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    } else {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    }
                    i0Var2.t();
                    j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j16 != 16) {
                        jC = j16;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                    }
                    jD = ((c0) i0Var2.k(d0.f5512a)).d();
                    zF = i0Var2.f(jD);
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var4 = androidx.compose.runtime.l.f6605a;
                    if (zF) {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    }
                    y0Var = (androidx.compose.ui.text.y0) objU;
                    zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        n5 n5Var6 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar6 = new androidx.compose.ui.text.d(hVar);
                        dVar6.d(n5Var6);
                        objU2 = dVar6.j();
                        i0Var2.t0(objU2);
                    } else {
                        n5 n5Var7 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar7 = new androidx.compose.ui.text.d(hVar);
                        dVar7.d(n5Var7);
                        objU2 = dVar7.j();
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.text.h hVar5 = (androidx.compose.ui.text.h) objU2;
                    androidx.compose.ui.text.b1 b1VarF4 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                    zF2 = i0Var2.f(jC);
                    objU3 = i0Var2.U();
                    if (zF2) {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    }
                    int i35 = i20 << 9;
                    i0Var = i0Var2;
                    androidx.compose.foundation.text.t0.a(hVar5, qVar, b1VarF4, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i35) | (458752 & i35) | (3670016 & i35) | (29360128 & i35) | (i35 & 234881024), 0, 1024);
                    j10 = j16;
                    z4 = z2;
                    i22 = i23;
                    map2 = map3;
                    b1Var2 = b1Var3;
                    j8 = j14;
                    tVar2 = tVar4;
                    j9 = j12;
                    j11 = j15;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z4 = z2;
                    j8 = j7;
                    j9 = j4;
                    i22 = i4;
                    map2 = map;
                    b1Var2 = b1Var;
                    j10 = j6;
                    j11 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i9 |= 100663296;
            if ((i5 & 805306368) == 0) {
                if (i0Var2.g(jVar)) {
                    i25 = 536870912;
                } else {
                    i25 = 268435456;
                }
                i9 |= i25;
            }
            i11 = i7 & 1024;
            if (i11 != 0) {
                i12 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (i0Var2.f(j5)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i12 = i6 | i13;
            } else {
                i12 = i6;
            }
            if ((i6 & 48) != 0) {
                if (i0Var2.e(i2)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i12 |= i24;
            }
            i14 = i12;
            i15 = i7 & 4096;
            if (i15 != 0) {
                if ((i6 & 384) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i16 = 256;
                    } else {
                        i16 = 128;
                    }
                    i14 |= i16;
                }
                i17 = i14;
                if ((i6 & 3072) == 0) {
                    i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
                } else {
                    i18 = i17;
                }
                i19 = i7 & 16384;
                if (i19 != 0) {
                    i20 = i18;
                    if ((i6 & 24576) == 0) {
                        i20 |= i0Var2.e(i4) ? 16384 : 8192;
                    }
                    i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i21 != 0) {
                        i20 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (i0Var2.i(map)) {
                            i29 = 131072;
                        }
                        i20 |= i29;
                    }
                    if ((i6 & 1572864) == 0) {
                        i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 131072) == 0) {
                            i31 = 8388608;
                        }
                        i20 |= i31;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i9 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        } else {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        }
                        i0Var2.t();
                        j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j16 != 16) {
                            jC = j16;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                        }
                        jD = ((c0) i0Var2.k(d0.f5512a)).d();
                        zF = i0Var2.f(jD);
                        objU = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var5 = androidx.compose.runtime.l.f6605a;
                        if (zF) {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        }
                        y0Var = (androidx.compose.ui.text.y0) objU;
                        zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                        objU2 = i0Var2.U();
                        if (zG) {
                            n5 n5Var8 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar8 = new androidx.compose.ui.text.d(hVar);
                            dVar8.d(n5Var8);
                            objU2 = dVar8.j();
                            i0Var2.t0(objU2);
                        } else {
                            n5 n5Var9 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar9 = new androidx.compose.ui.text.d(hVar);
                            dVar9.d(n5Var9);
                            objU2 = dVar9.j();
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.text.h hVar6 = (androidx.compose.ui.text.h) objU2;
                        androidx.compose.ui.text.b1 b1VarF5 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                        zF2 = i0Var2.f(jC);
                        objU3 = i0Var2.U();
                        if (zF2) {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        } else {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        }
                        int i36 = i20 << 9;
                        i0Var = i0Var2;
                        androidx.compose.foundation.text.t0.a(hVar6, qVar, b1VarF5, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i36) | (458752 & i36) | (3670016 & i36) | (29360128 & i36) | (i36 & 234881024), 0, 1024);
                        j10 = j16;
                        z4 = z2;
                        i22 = i23;
                        map2 = map3;
                        b1Var2 = b1Var3;
                        j8 = j14;
                        tVar2 = tVar4;
                        j9 = j12;
                        j11 = j15;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        z4 = z2;
                        j8 = j7;
                        j9 = j4;
                        i22 = i4;
                        map2 = map;
                        b1Var2 = b1Var;
                        j10 = j6;
                        j11 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i20 = i18 | 24576;
                i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i21 != 0) {
                    i20 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (i0Var2.i(map)) {
                        i29 = 131072;
                    }
                    i20 |= i29;
                }
                if ((i6 & 1572864) == 0) {
                    i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 131072) == 0) {
                        i31 = 8388608;
                    }
                    i20 |= i31;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    } else {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    }
                    i0Var2.t();
                    j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j16 != 16) {
                        jC = j16;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                    }
                    jD = ((c0) i0Var2.k(d0.f5512a)).d();
                    zF = i0Var2.f(jD);
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var6 = androidx.compose.runtime.l.f6605a;
                    if (zF) {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    }
                    y0Var = (androidx.compose.ui.text.y0) objU;
                    zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        n5 n5Var10 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar10 = new androidx.compose.ui.text.d(hVar);
                        dVar10.d(n5Var10);
                        objU2 = dVar10.j();
                        i0Var2.t0(objU2);
                    } else {
                        n5 n5Var11 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar11 = new androidx.compose.ui.text.d(hVar);
                        dVar11.d(n5Var11);
                        objU2 = dVar11.j();
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.text.h hVar7 = (androidx.compose.ui.text.h) objU2;
                    androidx.compose.ui.text.b1 b1VarF6 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                    zF2 = i0Var2.f(jC);
                    objU3 = i0Var2.U();
                    if (zF2) {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    }
                    int i37 = i20 << 9;
                    i0Var = i0Var2;
                    androidx.compose.foundation.text.t0.a(hVar7, qVar, b1VarF6, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i37) | (458752 & i37) | (3670016 & i37) | (29360128 & i37) | (i37 & 234881024), 0, 1024);
                    j10 = j16;
                    z4 = z2;
                    i22 = i23;
                    map2 = map3;
                    b1Var2 = b1Var3;
                    j8 = j14;
                    tVar2 = tVar4;
                    j9 = j12;
                    j11 = j15;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z4 = z2;
                    j8 = j7;
                    j9 = j4;
                    i22 = i4;
                    map2 = map;
                    b1Var2 = b1Var;
                    j10 = j6;
                    j11 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i14 |= 384;
            z2 = z;
            i17 = i14;
            if ((i6 & 3072) == 0) {
                i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
            } else {
                i18 = i17;
            }
            i19 = i7 & 16384;
            if (i19 != 0) {
                i20 = i18;
                if ((i6 & 24576) == 0) {
                    i20 |= i0Var2.e(i4) ? 16384 : 8192;
                }
                i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i21 != 0) {
                    i20 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (i0Var2.i(map)) {
                        i29 = 131072;
                    }
                    i20 |= i29;
                }
                if ((i6 & 1572864) == 0) {
                    i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 131072) == 0) {
                        i31 = 8388608;
                    }
                    i20 |= i31;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    } else {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    }
                    i0Var2.t();
                    j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j16 != 16) {
                        jC = j16;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                    }
                    jD = ((c0) i0Var2.k(d0.f5512a)).d();
                    zF = i0Var2.f(jD);
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var7 = androidx.compose.runtime.l.f6605a;
                    if (zF) {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    }
                    y0Var = (androidx.compose.ui.text.y0) objU;
                    zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        n5 n5Var12 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar12 = new androidx.compose.ui.text.d(hVar);
                        dVar12.d(n5Var12);
                        objU2 = dVar12.j();
                        i0Var2.t0(objU2);
                    } else {
                        n5 n5Var13 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar13 = new androidx.compose.ui.text.d(hVar);
                        dVar13.d(n5Var13);
                        objU2 = dVar13.j();
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.text.h hVar8 = (androidx.compose.ui.text.h) objU2;
                    androidx.compose.ui.text.b1 b1VarF7 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                    zF2 = i0Var2.f(jC);
                    objU3 = i0Var2.U();
                    if (zF2) {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    }
                    int i38 = i20 << 9;
                    i0Var = i0Var2;
                    androidx.compose.foundation.text.t0.a(hVar8, qVar, b1VarF7, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i38) | (458752 & i38) | (3670016 & i38) | (29360128 & i38) | (i38 & 234881024), 0, 1024);
                    j10 = j16;
                    z4 = z2;
                    i22 = i23;
                    map2 = map3;
                    b1Var2 = b1Var3;
                    j8 = j14;
                    tVar2 = tVar4;
                    j9 = j12;
                    j11 = j15;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z4 = z2;
                    j8 = j7;
                    j9 = j4;
                    i22 = i4;
                    map2 = map;
                    b1Var2 = b1Var;
                    j10 = j6;
                    j11 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i20 = i18 | 24576;
            i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i21 != 0) {
                i20 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (i0Var2.i(map)) {
                    i29 = 131072;
                }
                i20 |= i29;
            }
            if ((i6 & 1572864) == 0) {
                i20 |= i0Var2.i(function1) ? 1048576 : 524288;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 131072) == 0) {
                    i31 = 8388608;
                }
                i20 |= i31;
            }
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                } else {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                }
                i0Var2.t();
                j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j16 != 16) {
                    jC = j16;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                }
                jD = ((c0) i0Var2.k(d0.f5512a)).d();
                zF = i0Var2.f(jD);
                objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var8 = androidx.compose.runtime.l.f6605a;
                if (zF) {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                } else {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                }
                y0Var = (androidx.compose.ui.text.y0) objU;
                zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                objU2 = i0Var2.U();
                if (zG) {
                    n5 n5Var14 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar14 = new androidx.compose.ui.text.d(hVar);
                    dVar14.d(n5Var14);
                    objU2 = dVar14.j();
                    i0Var2.t0(objU2);
                } else {
                    n5 n5Var15 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar15 = new androidx.compose.ui.text.d(hVar);
                    dVar15.d(n5Var15);
                    objU2 = dVar15.j();
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.text.h hVar9 = (androidx.compose.ui.text.h) objU2;
                androidx.compose.ui.text.b1 b1VarF8 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                zF2 = i0Var2.f(jC);
                objU3 = i0Var2.U();
                if (zF2) {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                }
                int i39 = i20 << 9;
                i0Var = i0Var2;
                androidx.compose.foundation.text.t0.a(hVar9, qVar, b1VarF8, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i39) | (458752 & i39) | (3670016 & i39) | (29360128 & i39) | (i39 & 234881024), 0, 1024);
                j10 = j16;
                z4 = z2;
                i22 = i23;
                map2 = map3;
                b1Var2 = b1Var3;
                j8 = j14;
                tVar2 = tVar4;
                j9 = j12;
                j11 = j15;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
                j8 = j7;
                j9 = j4;
                i22 = i4;
                map2 = map;
                b1Var2 = b1Var;
                j10 = j6;
                j11 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i9 = i8 | 12582912;
        if ((i7 & 256) != 0) {
            if ((i5 & 100663296) == 0) {
                if (i0Var2.g(null)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i9 |= i10;
            }
            if ((i5 & 805306368) == 0) {
                if (i0Var2.g(jVar)) {
                    i25 = 536870912;
                } else {
                    i25 = 268435456;
                }
                i9 |= i25;
            }
            i11 = i7 & 1024;
            if (i11 != 0) {
                i12 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (i0Var2.f(j5)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i12 = i6 | i13;
            } else {
                i12 = i6;
            }
            if ((i6 & 48) != 0) {
                if (i0Var2.e(i2)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i12 |= i24;
            }
            i14 = i12;
            i15 = i7 & 4096;
            if (i15 != 0) {
                if ((i6 & 384) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i16 = 256;
                    } else {
                        i16 = 128;
                    }
                    i14 |= i16;
                }
                i17 = i14;
                if ((i6 & 3072) == 0) {
                    i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
                } else {
                    i18 = i17;
                }
                i19 = i7 & 16384;
                if (i19 != 0) {
                    i20 = i18;
                    if ((i6 & 24576) == 0) {
                        i20 |= i0Var2.e(i4) ? 16384 : 8192;
                    }
                    i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                    if (i21 != 0) {
                        i20 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (i0Var2.i(map)) {
                            i29 = 131072;
                        }
                        i20 |= i29;
                    }
                    if ((i6 & 1572864) == 0) {
                        i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 131072) == 0) {
                            i31 = 8388608;
                        }
                        i20 |= i31;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var2.Z(i9 & 1, z3)) {
                        i0Var2.e0();
                        if ((i5 & 1) != 0) {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        } else {
                            if (i26 != 0) {
                                j6 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            if (i27 != 0) {
                                j7 = androidx.compose.ui.unit.o.f8739c;
                            }
                            if (i28 != 0) {
                                tVar3 = null;
                            } else {
                                tVar3 = tVar2;
                            }
                            if (i30 != 0) {
                                j12 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j12 = j4;
                            }
                            if (i11 != 0) {
                                j13 = androidx.compose.ui.unit.o.f8739c;
                            } else {
                                j13 = j5;
                            }
                            if (i15 != 0) {
                                z2 = true;
                            }
                            if (i19 != 0) {
                                i23 = 1;
                            } else {
                                i23 = i4;
                            }
                            if (i21 != 0) {
                                mapC = kotlin.collections.p0.c();
                            } else {
                                mapC = map;
                            }
                            if ((i7 & 131072) != 0) {
                                i20 &= -29360129;
                                b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                            } else {
                                b1Var3 = b1Var;
                            }
                            j14 = j7;
                            j15 = j13;
                            tVar4 = tVar3;
                            map3 = mapC;
                            j16 = j6;
                        }
                        i0Var2.t();
                        j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                        fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                        if (j16 != 16) {
                            jC = j16;
                        } else if (b1Var3.c() != 16) {
                            jC = b1Var3.c();
                        } else {
                            jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                        }
                        jD = ((c0) i0Var2.k(d0.f5512a)).d();
                        zF = i0Var2.f(jD);
                        objU = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var9 = androidx.compose.runtime.l.f6605a;
                        if (zF) {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                            i0Var2.t0(objU);
                        }
                        y0Var = (androidx.compose.ui.text.y0) objU;
                        zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                        objU2 = i0Var2.U();
                        if (zG) {
                            n5 n5Var16 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar16 = new androidx.compose.ui.text.d(hVar);
                            dVar16.d(n5Var16);
                            objU2 = dVar16.j();
                            i0Var2.t0(objU2);
                        } else {
                            n5 n5Var17 = new n5(y0Var, 0);
                            hVar.getClass();
                            androidx.compose.ui.text.d dVar17 = new androidx.compose.ui.text.d(hVar);
                            dVar17.d(n5Var17);
                            objU2 = dVar17.j();
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.text.h hVar10 = (androidx.compose.ui.text.h) objU2;
                        androidx.compose.ui.text.b1 b1VarF9 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                        zF2 = i0Var2.f(jC);
                        objU3 = i0Var2.U();
                        if (zF2) {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        } else {
                            objU3 = new p5(jC);
                            i0Var2.t0(objU3);
                        }
                        int i310 = i20 << 9;
                        i0Var = i0Var2;
                        androidx.compose.foundation.text.t0.a(hVar10, qVar, b1VarF9, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i310) | (458752 & i310) | (3670016 & i310) | (29360128 & i310) | (i310 & 234881024), 0, 1024);
                        j10 = j16;
                        z4 = z2;
                        i22 = i23;
                        map2 = map3;
                        b1Var2 = b1Var3;
                        j8 = j14;
                        tVar2 = tVar4;
                        j9 = j12;
                        j11 = j15;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        z4 = z2;
                        j8 = j7;
                        j9 = j4;
                        i22 = i4;
                        map2 = map;
                        b1Var2 = b1Var;
                        j10 = j6;
                        j11 = j5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i5 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i6);
                                q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i20 = i18 | 24576;
                i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i21 != 0) {
                    i20 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (i0Var2.i(map)) {
                        i29 = 131072;
                    }
                    i20 |= i29;
                }
                if ((i6 & 1572864) == 0) {
                    i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 131072) == 0) {
                        i31 = 8388608;
                    }
                    i20 |= i31;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    } else {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    }
                    i0Var2.t();
                    j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j16 != 16) {
                        jC = j16;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                    }
                    jD = ((c0) i0Var2.k(d0.f5512a)).d();
                    zF = i0Var2.f(jD);
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var10 = androidx.compose.runtime.l.f6605a;
                    if (zF) {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    }
                    y0Var = (androidx.compose.ui.text.y0) objU;
                    zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        n5 n5Var18 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar18 = new androidx.compose.ui.text.d(hVar);
                        dVar18.d(n5Var18);
                        objU2 = dVar18.j();
                        i0Var2.t0(objU2);
                    } else {
                        n5 n5Var19 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar19 = new androidx.compose.ui.text.d(hVar);
                        dVar19.d(n5Var19);
                        objU2 = dVar19.j();
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.text.h hVar11 = (androidx.compose.ui.text.h) objU2;
                    androidx.compose.ui.text.b1 b1VarF10 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                    zF2 = i0Var2.f(jC);
                    objU3 = i0Var2.U();
                    if (zF2) {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    }
                    int i311 = i20 << 9;
                    i0Var = i0Var2;
                    androidx.compose.foundation.text.t0.a(hVar11, qVar, b1VarF10, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i311) | (458752 & i311) | (3670016 & i311) | (29360128 & i311) | (i311 & 234881024), 0, 1024);
                    j10 = j16;
                    z4 = z2;
                    i22 = i23;
                    map2 = map3;
                    b1Var2 = b1Var3;
                    j8 = j14;
                    tVar2 = tVar4;
                    j9 = j12;
                    j11 = j15;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z4 = z2;
                    j8 = j7;
                    j9 = j4;
                    i22 = i4;
                    map2 = map;
                    b1Var2 = b1Var;
                    j10 = j6;
                    j11 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i14 |= 384;
            z2 = z;
            i17 = i14;
            if ((i6 & 3072) == 0) {
                i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
            } else {
                i18 = i17;
            }
            i19 = i7 & 16384;
            if (i19 != 0) {
                i20 = i18;
                if ((i6 & 24576) == 0) {
                    i20 |= i0Var2.e(i4) ? 16384 : 8192;
                }
                i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i21 != 0) {
                    i20 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (i0Var2.i(map)) {
                        i29 = 131072;
                    }
                    i20 |= i29;
                }
                if ((i6 & 1572864) == 0) {
                    i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 131072) == 0) {
                        i31 = 8388608;
                    }
                    i20 |= i31;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    } else {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    }
                    i0Var2.t();
                    j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j16 != 16) {
                        jC = j16;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                    }
                    jD = ((c0) i0Var2.k(d0.f5512a)).d();
                    zF = i0Var2.f(jD);
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var11 = androidx.compose.runtime.l.f6605a;
                    if (zF) {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    }
                    y0Var = (androidx.compose.ui.text.y0) objU;
                    zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        n5 n5Var110 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar110 = new androidx.compose.ui.text.d(hVar);
                        dVar110.d(n5Var110);
                        objU2 = dVar110.j();
                        i0Var2.t0(objU2);
                    } else {
                        n5 n5Var111 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar111 = new androidx.compose.ui.text.d(hVar);
                        dVar111.d(n5Var111);
                        objU2 = dVar111.j();
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.text.h hVar12 = (androidx.compose.ui.text.h) objU2;
                    androidx.compose.ui.text.b1 b1VarF11 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                    zF2 = i0Var2.f(jC);
                    objU3 = i0Var2.U();
                    if (zF2) {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    }
                    int i312 = i20 << 9;
                    i0Var = i0Var2;
                    androidx.compose.foundation.text.t0.a(hVar12, qVar, b1VarF11, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i312) | (458752 & i312) | (3670016 & i312) | (29360128 & i312) | (i312 & 234881024), 0, 1024);
                    j10 = j16;
                    z4 = z2;
                    i22 = i23;
                    map2 = map3;
                    b1Var2 = b1Var3;
                    j8 = j14;
                    tVar2 = tVar4;
                    j9 = j12;
                    j11 = j15;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z4 = z2;
                    j8 = j7;
                    j9 = j4;
                    i22 = i4;
                    map2 = map;
                    b1Var2 = b1Var;
                    j10 = j6;
                    j11 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i20 = i18 | 24576;
            i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i21 != 0) {
                i20 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (i0Var2.i(map)) {
                    i29 = 131072;
                }
                i20 |= i29;
            }
            if ((i6 & 1572864) == 0) {
                i20 |= i0Var2.i(function1) ? 1048576 : 524288;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 131072) == 0) {
                    i31 = 8388608;
                }
                i20 |= i31;
            }
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                } else {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                }
                i0Var2.t();
                j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j16 != 16) {
                    jC = j16;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                }
                jD = ((c0) i0Var2.k(d0.f5512a)).d();
                zF = i0Var2.f(jD);
                objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var12 = androidx.compose.runtime.l.f6605a;
                if (zF) {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                } else {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                }
                y0Var = (androidx.compose.ui.text.y0) objU;
                zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                objU2 = i0Var2.U();
                if (zG) {
                    n5 n5Var112 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar112 = new androidx.compose.ui.text.d(hVar);
                    dVar112.d(n5Var112);
                    objU2 = dVar112.j();
                    i0Var2.t0(objU2);
                } else {
                    n5 n5Var113 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar113 = new androidx.compose.ui.text.d(hVar);
                    dVar113.d(n5Var113);
                    objU2 = dVar113.j();
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.text.h hVar13 = (androidx.compose.ui.text.h) objU2;
                androidx.compose.ui.text.b1 b1VarF12 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                zF2 = i0Var2.f(jC);
                objU3 = i0Var2.U();
                if (zF2) {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                }
                int i313 = i20 << 9;
                i0Var = i0Var2;
                androidx.compose.foundation.text.t0.a(hVar13, qVar, b1VarF12, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i313) | (458752 & i313) | (3670016 & i313) | (29360128 & i313) | (i313 & 234881024), 0, 1024);
                j10 = j16;
                z4 = z2;
                i22 = i23;
                map2 = map3;
                b1Var2 = b1Var3;
                j8 = j14;
                tVar2 = tVar4;
                j9 = j12;
                j11 = j15;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
                j8 = j7;
                j9 = j4;
                i22 = i4;
                map2 = map;
                b1Var2 = b1Var;
                j10 = j6;
                j11 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i9 |= 100663296;
        if ((i5 & 805306368) == 0) {
            if (i0Var2.g(jVar)) {
                i25 = 536870912;
            } else {
                i25 = 268435456;
            }
            i9 |= i25;
        }
        i11 = i7 & 1024;
        if (i11 != 0) {
            i12 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            if (i0Var2.f(j5)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i6 | i13;
        } else {
            i12 = i6;
        }
        if ((i6 & 48) != 0) {
            if (i0Var2.e(i2)) {
                i24 = 32;
            } else {
                i24 = 16;
            }
            i12 |= i24;
        }
        i14 = i12;
        i15 = i7 & 4096;
        if (i15 != 0) {
            if ((i6 & 384) == 0) {
                z2 = z;
                if (i0Var2.h(z2)) {
                    i16 = 256;
                } else {
                    i16 = 128;
                }
                i14 |= i16;
            }
            i17 = i14;
            if ((i6 & 3072) == 0) {
                i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
            } else {
                i18 = i17;
            }
            i19 = i7 & 16384;
            if (i19 != 0) {
                i20 = i18;
                if ((i6 & 24576) == 0) {
                    i20 |= i0Var2.e(i4) ? 16384 : 8192;
                }
                i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i21 != 0) {
                    i20 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (i0Var2.i(map)) {
                        i29 = 131072;
                    }
                    i20 |= i29;
                }
                if ((i6 & 1572864) == 0) {
                    i20 |= i0Var2.i(function1) ? 1048576 : 524288;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 131072) == 0) {
                        i31 = 8388608;
                    }
                    i20 |= i31;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0) {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    } else {
                        if (i26 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        if (i27 != 0) {
                            j7 = androidx.compose.ui.unit.o.f8739c;
                        }
                        if (i28 != 0) {
                            tVar3 = null;
                        } else {
                            tVar3 = tVar2;
                        }
                        if (i30 != 0) {
                            j12 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j12 = j4;
                        }
                        if (i11 != 0) {
                            j13 = androidx.compose.ui.unit.o.f8739c;
                        } else {
                            j13 = j5;
                        }
                        if (i15 != 0) {
                            z2 = true;
                        }
                        if (i19 != 0) {
                            i23 = 1;
                        } else {
                            i23 = i4;
                        }
                        if (i21 != 0) {
                            mapC = kotlin.collections.p0.c();
                        } else {
                            mapC = map;
                        }
                        if ((i7 & 131072) != 0) {
                            i20 &= -29360129;
                            b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        j14 = j7;
                        j15 = j13;
                        tVar4 = tVar3;
                        map3 = mapC;
                        j16 = j6;
                    }
                    i0Var2.t();
                    j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                    fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                    if (j16 != 16) {
                        jC = j16;
                    } else if (b1Var3.c() != 16) {
                        jC = b1Var3.c();
                    } else {
                        jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                    }
                    jD = ((c0) i0Var2.k(d0.f5512a)).d();
                    zF = i0Var2.f(jD);
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var13 = androidx.compose.runtime.l.f6605a;
                    if (zF) {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                        i0Var2.t0(objU);
                    }
                    y0Var = (androidx.compose.ui.text.y0) objU;
                    zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        n5 n5Var114 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar114 = new androidx.compose.ui.text.d(hVar);
                        dVar114.d(n5Var114);
                        objU2 = dVar114.j();
                        i0Var2.t0(objU2);
                    } else {
                        n5 n5Var115 = new n5(y0Var, 0);
                        hVar.getClass();
                        androidx.compose.ui.text.d dVar115 = new androidx.compose.ui.text.d(hVar);
                        dVar115.d(n5Var115);
                        objU2 = dVar115.j();
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.text.h hVar14 = (androidx.compose.ui.text.h) objU2;
                    androidx.compose.ui.text.b1 b1VarF13 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                    zF2 = i0Var2.f(jC);
                    objU3 = i0Var2.U();
                    if (zF2) {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new p5(jC);
                        i0Var2.t0(objU3);
                    }
                    int i314 = i20 << 9;
                    i0Var = i0Var2;
                    androidx.compose.foundation.text.t0.a(hVar14, qVar, b1VarF13, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i314) | (458752 & i314) | (3670016 & i314) | (29360128 & i314) | (i314 & 234881024), 0, 1024);
                    j10 = j16;
                    z4 = z2;
                    i22 = i23;
                    map2 = map3;
                    b1Var2 = b1Var3;
                    j8 = j14;
                    tVar2 = tVar4;
                    j9 = j12;
                    j11 = j15;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z4 = z2;
                    j8 = j7;
                    j9 = j4;
                    i22 = i4;
                    map2 = map;
                    b1Var2 = b1Var;
                    j10 = j6;
                    j11 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i20 = i18 | 24576;
            i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i21 != 0) {
                i20 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (i0Var2.i(map)) {
                    i29 = 131072;
                }
                i20 |= i29;
            }
            if ((i6 & 1572864) == 0) {
                i20 |= i0Var2.i(function1) ? 1048576 : 524288;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 131072) == 0) {
                    i31 = 8388608;
                }
                i20 |= i31;
            }
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                } else {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                }
                i0Var2.t();
                j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j16 != 16) {
                    jC = j16;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                }
                jD = ((c0) i0Var2.k(d0.f5512a)).d();
                zF = i0Var2.f(jD);
                objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var14 = androidx.compose.runtime.l.f6605a;
                if (zF) {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                } else {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                }
                y0Var = (androidx.compose.ui.text.y0) objU;
                zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                objU2 = i0Var2.U();
                if (zG) {
                    n5 n5Var116 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar116 = new androidx.compose.ui.text.d(hVar);
                    dVar116.d(n5Var116);
                    objU2 = dVar116.j();
                    i0Var2.t0(objU2);
                } else {
                    n5 n5Var117 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar117 = new androidx.compose.ui.text.d(hVar);
                    dVar117.d(n5Var117);
                    objU2 = dVar117.j();
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.text.h hVar15 = (androidx.compose.ui.text.h) objU2;
                androidx.compose.ui.text.b1 b1VarF14 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                zF2 = i0Var2.f(jC);
                objU3 = i0Var2.U();
                if (zF2) {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                }
                int i315 = i20 << 9;
                i0Var = i0Var2;
                androidx.compose.foundation.text.t0.a(hVar15, qVar, b1VarF14, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i315) | (458752 & i315) | (3670016 & i315) | (29360128 & i315) | (i315 & 234881024), 0, 1024);
                j10 = j16;
                z4 = z2;
                i22 = i23;
                map2 = map3;
                b1Var2 = b1Var3;
                j8 = j14;
                tVar2 = tVar4;
                j9 = j12;
                j11 = j15;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
                j8 = j7;
                j9 = j4;
                i22 = i4;
                map2 = map;
                b1Var2 = b1Var;
                j10 = j6;
                j11 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i14 |= 384;
        z2 = z;
        i17 = i14;
        if ((i6 & 3072) == 0) {
            i18 = i17 | (i0Var2.e(i3) ? 2048 : 1024);
        } else {
            i18 = i17;
        }
        i19 = i7 & 16384;
        if (i19 != 0) {
            i20 = i18;
            if ((i6 & 24576) == 0) {
                i20 |= i0Var2.e(i4) ? 16384 : 8192;
            }
            i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i21 != 0) {
                i20 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (i0Var2.i(map)) {
                    i29 = 131072;
                }
                i20 |= i29;
            }
            if ((i6 & 1572864) == 0) {
                i20 |= i0Var2.i(function1) ? 1048576 : 524288;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 131072) == 0) {
                    i31 = 8388608;
                }
                i20 |= i31;
            }
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                } else {
                    if (i26 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    if (i27 != 0) {
                        j7 = androidx.compose.ui.unit.o.f8739c;
                    }
                    if (i28 != 0) {
                        tVar3 = null;
                    } else {
                        tVar3 = tVar2;
                    }
                    if (i30 != 0) {
                        j12 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j12 = j4;
                    }
                    if (i11 != 0) {
                        j13 = androidx.compose.ui.unit.o.f8739c;
                    } else {
                        j13 = j5;
                    }
                    if (i15 != 0) {
                        z2 = true;
                    }
                    if (i19 != 0) {
                        i23 = 1;
                    } else {
                        i23 = i4;
                    }
                    if (i21 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if ((i7 & 131072) != 0) {
                        i20 &= -29360129;
                        b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    j14 = j7;
                    j15 = j13;
                    tVar4 = tVar3;
                    map3 = mapC;
                    j16 = j6;
                }
                i0Var2.t();
                j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
                fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
                if (j16 != 16) {
                    jC = j16;
                } else if (b1Var3.c() != 16) {
                    jC = b1Var3.c();
                } else {
                    jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
                }
                jD = ((c0) i0Var2.k(d0.f5512a)).d();
                zF = i0Var2.f(jD);
                objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var15 = androidx.compose.runtime.l.f6605a;
                if (zF) {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                } else {
                    objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                    i0Var2.t0(objU);
                }
                y0Var = (androidx.compose.ui.text.y0) objU;
                zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
                objU2 = i0Var2.U();
                if (zG) {
                    n5 n5Var118 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar118 = new androidx.compose.ui.text.d(hVar);
                    dVar118.d(n5Var118);
                    objU2 = dVar118.j();
                    i0Var2.t0(objU2);
                } else {
                    n5 n5Var119 = new n5(y0Var, 0);
                    hVar.getClass();
                    androidx.compose.ui.text.d dVar119 = new androidx.compose.ui.text.d(hVar);
                    dVar119.d(n5Var119);
                    objU2 = dVar119.j();
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.text.h hVar16 = (androidx.compose.ui.text.h) objU2;
                androidx.compose.ui.text.b1 b1VarF15 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
                zF2 = i0Var2.f(jC);
                objU3 = i0Var2.U();
                if (zF2) {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new p5(jC);
                    i0Var2.t0(objU3);
                }
                int i316 = i20 << 9;
                i0Var = i0Var2;
                androidx.compose.foundation.text.t0.a(hVar16, qVar, b1VarF15, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i316) | (458752 & i316) | (3670016 & i316) | (29360128 & i316) | (i316 & 234881024), 0, 1024);
                j10 = j16;
                z4 = z2;
                i22 = i23;
                map2 = map3;
                b1Var2 = b1Var3;
                j8 = j14;
                tVar2 = tVar4;
                j9 = j12;
                j11 = j15;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
                j8 = j7;
                j9 = j4;
                i22 = i4;
                map2 = map;
                b1Var2 = b1Var;
                j10 = j6;
                j11 = j5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i20 = i18 | 24576;
        i21 = i7 & MessageValidator.MAX_MESSAGE_LEN;
        if (i21 != 0) {
            i20 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (i0Var2.i(map)) {
                i29 = 131072;
            }
            i20 |= i29;
        }
        if ((i6 & 1572864) == 0) {
            i20 |= i0Var2.i(function1) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) != 0) {
            if ((i7 & 131072) == 0) {
                i31 = 8388608;
            }
            i20 |= i31;
        }
        if ((i9 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var2.Z(i9 & 1, z3)) {
            i0Var2.e0();
            if ((i5 & 1) != 0) {
                if (i26 != 0) {
                    j6 = androidx.compose.ui.graphics.a0.f7015k;
                }
                if (i27 != 0) {
                    j7 = androidx.compose.ui.unit.o.f8739c;
                }
                if (i28 != 0) {
                    tVar3 = null;
                } else {
                    tVar3 = tVar2;
                }
                if (i30 != 0) {
                    j12 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j12 = j4;
                }
                if (i11 != 0) {
                    j13 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j13 = j5;
                }
                if (i15 != 0) {
                    z2 = true;
                }
                if (i19 != 0) {
                    i23 = 1;
                } else {
                    i23 = i4;
                }
                if (i21 != 0) {
                    mapC = kotlin.collections.p0.c();
                } else {
                    mapC = map;
                }
                if ((i7 & 131072) != 0) {
                    i20 &= -29360129;
                    b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                } else {
                    b1Var3 = b1Var;
                }
                j14 = j7;
                j15 = j13;
                tVar4 = tVar3;
                map3 = mapC;
                j16 = j6;
            } else {
                if (i26 != 0) {
                    j6 = androidx.compose.ui.graphics.a0.f7015k;
                }
                if (i27 != 0) {
                    j7 = androidx.compose.ui.unit.o.f8739c;
                }
                if (i28 != 0) {
                    tVar3 = null;
                } else {
                    tVar3 = tVar2;
                }
                if (i30 != 0) {
                    j12 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j12 = j4;
                }
                if (i11 != 0) {
                    j13 = androidx.compose.ui.unit.o.f8739c;
                } else {
                    j13 = j5;
                }
                if (i15 != 0) {
                    z2 = true;
                }
                if (i19 != 0) {
                    i23 = 1;
                } else {
                    i23 = i4;
                }
                if (i21 != 0) {
                    mapC = kotlin.collections.p0.c();
                } else {
                    mapC = map;
                }
                if ((i7 & 131072) != 0) {
                    i20 &= -29360129;
                    b1Var3 = (androidx.compose.ui.text.b1) i0Var2.k(f5887a);
                } else {
                    b1Var3 = b1Var;
                }
                j14 = j7;
                j15 = j13;
                tVar4 = tVar3;
                map3 = mapC;
                j16 = j6;
            }
            i0Var2.t();
            j17 = ((androidx.compose.ui.graphics.a0) i0Var2.k(i0.f5646a)).f7017a;
            fFloatValue = ((Number) i0Var2.k(g0.f5606a)).floatValue();
            if (j16 != 16) {
                jC = j16;
            } else if (b1Var3.c() != 16) {
                jC = b1Var3.c();
            } else {
                jC = androidx.compose.ui.graphics.a0.c(fFloatValue, j17, 14);
            }
            jD = ((c0) i0Var2.k(d0.f5512a)).d();
            zF = i0Var2.f(jD);
            objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var16 = androidx.compose.runtime.l.f6605a;
            if (zF) {
                objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                i0Var2.t0(objU);
            } else {
                objU = new androidx.compose.ui.text.y0(new androidx.compose.ui.text.s0(jD, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438));
                i0Var2.t0(objU);
            }
            y0Var = (androidx.compose.ui.text.y0) objU;
            zG = ((i9 & 14) == 4) | i0Var2.g(y0Var);
            objU2 = i0Var2.U();
            if (zG) {
                n5 n5Var1110 = new n5(y0Var, 0);
                hVar.getClass();
                androidx.compose.ui.text.d dVar1110 = new androidx.compose.ui.text.d(hVar);
                dVar1110.d(n5Var1110);
                objU2 = dVar1110.j();
                i0Var2.t0(objU2);
            } else {
                n5 n5Var1111 = new n5(y0Var, 0);
                hVar.getClass();
                androidx.compose.ui.text.d dVar1111 = new androidx.compose.ui.text.d(hVar);
                dVar1111.d(n5Var1111);
                objU2 = dVar1111.j();
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.text.h hVar17 = (androidx.compose.ui.text.h) objU2;
            androidx.compose.ui.text.b1 b1VarF16 = androidx.compose.ui.text.b1.f(b1Var3, 0L, j14, tVar4, null, j12, null, jVar != null ? jVar.f8659a : 0, j15, 16609105);
            zF2 = i0Var2.f(jC);
            objU3 = i0Var2.U();
            if (zF2) {
                objU3 = new p5(jC);
                i0Var2.t0(objU3);
            } else {
                objU3 = new p5(jC);
                i0Var2.t0(objU3);
            }
            int i317 = i20 << 9;
            i0Var = i0Var2;
            androidx.compose.foundation.text.t0.a(hVar17, qVar, b1VarF16, function1, i2, z2, i3, i23, map3, (androidx.compose.ui.graphics.d0) objU3, i0Var, (i9 & 112) | ((i20 >> 9) & 7168) | (57344 & i317) | (458752 & i317) | (3670016 & i317) | (29360128 & i317) | (i317 & 234881024), 0, 1024);
            j10 = j16;
            z4 = z2;
            i22 = i23;
            map2 = map3;
            b1Var2 = b1Var3;
            j8 = j14;
            tVar2 = tVar4;
            j9 = j12;
            j11 = j15;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z4 = z2;
            j8 = j7;
            j9 = j4;
            i22 = i4;
            map2 = map;
            b1Var2 = b1Var;
            j10 = j6;
            j11 = j5;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.m5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i6);
                    q5.c(hVar, qVar, j10, j8, tVar2, j9, jVar, j11, i2, z4, i3, i22, map2, function1, b1Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                    return Unit.f87273a;
                }
            };
        }
    }
}
