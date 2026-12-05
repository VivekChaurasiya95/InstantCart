package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f5716a;
    public static final androidx.compose.runtime.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f5717c;

    static {
        new androidx.compose.runtime.internal.f(new e0(0), false, 866784315);
        new androidx.compose.runtime.internal.f(new e0(1), false, 1714259275);
        new androidx.compose.runtime.internal.f(new i5(1), false, -1836397928);
        new androidx.compose.runtime.internal.f(new e0(2), false, -1406416085);
        f5716a = new androidx.compose.runtime.internal.f(new e0(3), false, 566090785);
        b = new androidx.compose.runtime.internal.f(new e0(4), false, -1624772335);
        new androidx.compose.runtime.internal.f(new i5(2), false, 939725476);
        f5717c = new androidx.compose.runtime.internal.f(new e0(5), false, -1341284559);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0110  */
    /* JADX WARN: Code duplicated, block: B:103:0x011d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0135 A[PHI: r4 r5 r13 r18
  0x0135: PHI (r4v10 boolean) = (r4v5 boolean), (r4v2 boolean), (r4v2 boolean) binds: [B:122:0x0162, B:110:0x0131, B:111:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r5v21 androidx.compose.material.l0) = (r5v15 androidx.compose.material.l0), (r5v12 androidx.compose.material.l0), (r5v12 androidx.compose.material.l0) binds: [B:122:0x0162, B:110:0x0131, B:111:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r13v6 androidx.compose.ui.graphics.z0) = 
  (r13v3 androidx.compose.ui.graphics.z0)
  (r13v2 androidx.compose.ui.graphics.z0)
  (r13v2 androidx.compose.ui.graphics.z0)
 binds: [B:122:0x0162, B:110:0x0131, B:111:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r18v6 int) = (r18v2 int), (r18v7 int), (r18v8 int) binds: [B:122:0x0162, B:110:0x0131, B:111:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x013d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0142  */
    /* JADX WARN: Code duplicated, block: B:121:0x0153  */
    /* JADX WARN: Code duplicated, block: B:123:0x0164  */
    /* JADX WARN: Code duplicated, block: B:126:0x0179  */
    /* JADX WARN: Code duplicated, block: B:129:0x0190  */
    /* JADX WARN: Code duplicated, block: B:130:0x0193  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:136:0x01be  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:143:0x020a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0217  */
    /* JADX WARN: Code duplicated, block: B:146:0x024a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0259  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00df  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    public static final void a(Function0 function0, androidx.compose.ui.q qVar, boolean z, l0 l0Var, androidx.compose.ui.graphics.z0 z0Var, j0 j0Var, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        boolean z2;
        int i5;
        l0 l0VarB;
        androidx.compose.ui.graphics.z0 z0Var2;
        int i6;
        int i7;
        androidx.compose.foundation.layout.a2 a2Var2;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        l0 l0Var2;
        androidx.compose.ui.graphics.z0 z0Var3;
        androidx.compose.foundation.layout.a2 a2Var3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.foundation.layout.a2 a2Var4;
        androidx.compose.ui.graphics.z0 z0Var4;
        l0 l0Var3;
        boolean z5;
        Object objU;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.foundation.interaction.l lVar;
        int i10;
        long j2;
        int i11;
        Object objU2;
        long j3;
        androidx.compose.animation.core.j jVarA;
        float f2;
        int i12;
        int i13;
        int i14;
        l0 l0Var4;
        int i15;
        l0 l0Var5;
        l0 l0Var6;
        boolean zG;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1084573925);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.i(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(qVar) ? 32 : 16;
        }
        int i16 = i3 & 4;
        if (i16 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i4 |= i0Var2.h(z2) ? 256 : 128;
            }
            if ((i3 & 8) != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (i0Var2.g(null)) {
                    i5 = Barcode.FORMAT_PDF417;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    l0Var6 = l0Var;
                    zG = i0Var2.g(l0Var6);
                    l0Var4 = l0Var6;
                    if (zG) {
                        i15 = 16384;
                        l0Var5 = l0Var6;
                    }
                    i4 |= i15;
                    l0VarB = l0Var5;
                } else {
                    l0Var4 = l0Var;
                }
                i15 = 8192;
                l0Var5 = l0Var4;
                i4 |= i15;
                l0VarB = l0Var5;
            } else {
                l0VarB = l0Var;
            }
            if ((i2 & 196608) == 0) {
                if ((i3 & 32) == 0) {
                    z0Var2 = z0Var;
                    if (i0Var2.g(z0Var2)) {
                        i14 = 131072;
                    }
                    i4 |= i14;
                } else {
                    z0Var2 = z0Var;
                }
                i14 = Streams.DEFAULT_BUFFER_SIZE;
                i4 |= i14;
            } else {
                z0Var2 = z0Var;
            }
            if ((i3 & 64) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (i0Var2.g(null)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            if ((12582912 & i2) == 0) {
                if (i0Var2.g(j0Var)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i4 |= i13;
            }
            i7 = i3 & 256;
            if (i7 != 0) {
                if ((100663296 & i2) == 0) {
                    a2Var2 = a2Var;
                    if (i0Var2.g(a2Var2)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i4 |= i8;
                }
                if ((i2 & 805306368) == 0) {
                    if (i0Var2.i(fVar)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i9 = i4;
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0 || i0Var2.F()) {
                        if (i16 != 0) {
                            z2 = true;
                        }
                        l0VarB = l0VarB;
                        if ((i3 & 16) != 0) {
                            i9 &= -57345;
                            l0VarB = t.b(196608, i0Var2, 31);
                        }
                        if ((i3 & 32) != 0) {
                            z0Var2 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                            i9 &= -458753;
                        }
                        if (i7 != 0) {
                            a2Var4 = t.f5979a;
                            z0Var4 = z0Var2;
                            l0Var3 = l0VarB;
                        }
                        z5 = z2;
                        int i17 = i9;
                        i0Var2.t();
                        i0Var2.j0(497721888);
                        objU = i0Var2.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var2);
                        }
                        lVar = (androidx.compose.foundation.interaction.l) objU;
                        i0Var2.s(false);
                        i10 = i17 >> 6;
                        j0Var.getClass();
                        i0Var2.j0(-2133647540);
                        if (z5) {
                            j2 = j0Var.b;
                        } else {
                            j2 = j0Var.f5671d;
                        }
                        androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j2), i0Var2);
                        i11 = 0;
                        i0Var2.s(false);
                        objU2 = i0Var2.U();
                        if (objU2 == w0Var) {
                            objU2 = new u(i11);
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVar, false, (Function1) objU2);
                        i0Var2.j0(-655254499);
                        if (z5) {
                            j3 = j0Var.f5669a;
                        } else {
                            j3 = j0Var.f5670c;
                        }
                        androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var2);
                        i0Var2.s(false);
                        long j4 = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
                        long jC = androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a, 14);
                        if (l0Var3 == null) {
                            i0Var2.j0(498128545);
                            i0Var2.s(false);
                            jVarA = null;
                        } else {
                            i0Var2.j0(1401541984);
                            jVarA = l0Var3.a(z5, lVar, i0Var2, i10 & 910);
                            i0Var2.s(false);
                        }
                        if (jVarA != null) {
                            f2 = ((androidx.compose.ui.unit.g) ((androidx.compose.runtime.w2) jVarA.b).getValue()).f8729a;
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        androidx.compose.runtime.i0 i0Var3 = i0Var2;
                        kotlin.jvm.internal.u.c(function0, qVarB, z5, z0Var4, j4, jC, null, f2, lVar, androidx.compose.runtime.internal.g.d(-20345758, new a(h1VarW, a2Var4, fVar, 1), i0Var2), i0Var3, (i17 & 14) | 805306368 | (i17 & 896) | (i10 & 7168) | (3670016 & i17));
                        a2Var3 = a2Var4;
                        l0Var2 = l0Var3;
                        z4 = z5;
                        z0Var3 = z0Var4;
                        i0Var = i0Var3;
                    } else {
                        i0Var2.c0();
                        if ((i3 & 16) != 0) {
                            i9 &= -57345;
                        }
                        if ((i3 & 32) != 0) {
                            i9 &= -458753;
                        }
                    }
                    z0Var4 = z0Var2;
                    a2Var4 = a2Var2;
                    l0Var3 = l0VarB;
                    z5 = z2;
                    int i18 = i9;
                    i0Var2.t();
                    i0Var2.j0(497721888);
                    objU = i0Var2.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    lVar = (androidx.compose.foundation.interaction.l) objU;
                    i0Var2.s(false);
                    i10 = i18 >> 6;
                    j0Var.getClass();
                    i0Var2.j0(-2133647540);
                    if (z5) {
                        j2 = j0Var.b;
                    } else {
                        j2 = j0Var.f5671d;
                    }
                    androidx.compose.runtime.h1 h1VarW3 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j2), i0Var2);
                    i11 = 0;
                    i0Var2.s(false);
                    objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        objU2 = new u(i11);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVar, false, (Function1) objU2);
                    i0Var2.j0(-655254499);
                    if (z5) {
                        j3 = j0Var.f5669a;
                    } else {
                        j3 = j0Var.f5670c;
                    }
                    androidx.compose.runtime.h1 h1VarW4 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var2);
                    i0Var2.s(false);
                    long j5 = ((androidx.compose.ui.graphics.a0) h1VarW4.getValue()).f7017a;
                    long jC2 = androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.a0) h1VarW3.getValue()).f7017a, 14);
                    if (l0Var3 == null) {
                        i0Var2.j0(498128545);
                        i0Var2.s(false);
                        jVarA = null;
                    } else {
                        i0Var2.j0(1401541984);
                        jVarA = l0Var3.a(z5, lVar, i0Var2, i10 & 910);
                        i0Var2.s(false);
                    }
                    if (jVarA != null) {
                        f2 = ((androidx.compose.ui.unit.g) ((androidx.compose.runtime.w2) jVarA.b).getValue()).f8729a;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    androidx.compose.runtime.i0 i0Var4 = i0Var2;
                    kotlin.jvm.internal.u.c(function0, qVarB2, z5, z0Var4, j5, jC2, null, f2, lVar, androidx.compose.runtime.internal.g.d(-20345758, new a(h1VarW3, a2Var4, fVar, 1), i0Var2), i0Var4, (i18 & 14) | 805306368 | (i18 & 896) | (i10 & 7168) | (3670016 & i18));
                    a2Var3 = a2Var4;
                    l0Var2 = l0Var3;
                    z4 = z5;
                    z0Var3 = z0Var4;
                    i0Var = i0Var4;
                } else {
                    androidx.compose.runtime.i0 i0Var5 = i0Var2;
                    i0Var5.c0();
                    z4 = z2;
                    l0Var2 = l0VarB;
                    z0Var3 = z0Var2;
                    a2Var3 = a2Var2;
                    i0Var = i0Var5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.utils.res.a(function0, qVar, z4, l0Var2, z0Var3, j0Var, a2Var3, fVar, i2, i3);
                }
            }
            i4 |= 100663296;
            a2Var2 = a2Var;
            if ((i2 & 805306368) == 0) {
                if (i0Var2.i(fVar)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i9 = i4;
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        z2 = true;
                    }
                    l0VarB = l0VarB;
                    if ((i3 & 16) != 0) {
                        i9 &= -57345;
                        l0VarB = t.b(196608, i0Var2, 31);
                    }
                    if ((i3 & 32) != 0) {
                        z0Var2 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                        i9 &= -458753;
                    }
                    if (i7 != 0) {
                        a2Var4 = t.f5979a;
                        z0Var4 = z0Var2;
                        l0Var3 = l0VarB;
                    } else {
                        z0Var4 = z0Var2;
                        a2Var4 = a2Var2;
                        l0Var3 = l0VarB;
                    }
                } else {
                    if (i16 != 0) {
                        z2 = true;
                    }
                    l0VarB = l0VarB;
                    if ((i3 & 16) != 0) {
                        i9 &= -57345;
                        l0VarB = t.b(196608, i0Var2, 31);
                    }
                    if ((i3 & 32) != 0) {
                        z0Var2 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                        i9 &= -458753;
                    }
                    if (i7 != 0) {
                        a2Var4 = t.f5979a;
                        z0Var4 = z0Var2;
                        l0Var3 = l0VarB;
                    } else {
                        z0Var4 = z0Var2;
                        a2Var4 = a2Var2;
                        l0Var3 = l0VarB;
                    }
                }
                z5 = z2;
                int i19 = i9;
                i0Var2.t();
                i0Var2.j0(497721888);
                objU = i0Var2.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                lVar = (androidx.compose.foundation.interaction.l) objU;
                i0Var2.s(false);
                i10 = i19 >> 6;
                j0Var.getClass();
                i0Var2.j0(-2133647540);
                if (z5) {
                    j2 = j0Var.b;
                } else {
                    j2 = j0Var.f5671d;
                }
                androidx.compose.runtime.h1 h1VarW5 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j2), i0Var2);
                i11 = 0;
                i0Var2.s(false);
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = new u(i11);
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVar, false, (Function1) objU2);
                i0Var2.j0(-655254499);
                if (z5) {
                    j3 = j0Var.f5669a;
                } else {
                    j3 = j0Var.f5670c;
                }
                androidx.compose.runtime.h1 h1VarW6 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var2);
                i0Var2.s(false);
                long j6 = ((androidx.compose.ui.graphics.a0) h1VarW6.getValue()).f7017a;
                long jC3 = androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.a0) h1VarW5.getValue()).f7017a, 14);
                if (l0Var3 == null) {
                    i0Var2.j0(498128545);
                    i0Var2.s(false);
                    jVarA = null;
                } else {
                    i0Var2.j0(1401541984);
                    jVarA = l0Var3.a(z5, lVar, i0Var2, i10 & 910);
                    i0Var2.s(false);
                }
                if (jVarA != null) {
                    f2 = ((androidx.compose.ui.unit.g) ((androidx.compose.runtime.w2) jVarA.b).getValue()).f8729a;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                androidx.compose.runtime.i0 i0Var6 = i0Var2;
                kotlin.jvm.internal.u.c(function0, qVarB3, z5, z0Var4, j6, jC3, null, f2, lVar, androidx.compose.runtime.internal.g.d(-20345758, new a(h1VarW5, a2Var4, fVar, 1), i0Var2), i0Var6, (i19 & 14) | 805306368 | (i19 & 896) | (i10 & 7168) | (3670016 & i19));
                a2Var3 = a2Var4;
                l0Var2 = l0Var3;
                z4 = z5;
                z0Var3 = z0Var4;
                i0Var = i0Var6;
            } else {
                androidx.compose.runtime.i0 i0Var7 = i0Var2;
                i0Var7.c0();
                z4 = z2;
                l0Var2 = l0VarB;
                z0Var3 = z0Var2;
                a2Var3 = a2Var2;
                i0Var = i0Var7;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.utils.res.a(function0, qVar, z4, l0Var2, z0Var3, j0Var, a2Var3, fVar, i2, i3);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (i0Var2.g(null)) {
                i5 = Barcode.FORMAT_PDF417;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                l0Var6 = l0Var;
                zG = i0Var2.g(l0Var6);
                l0Var4 = l0Var6;
                if (zG) {
                    i15 = 16384;
                    l0Var5 = l0Var6;
                }
                i4 |= i15;
                l0VarB = l0Var5;
            } else {
                l0Var4 = l0Var;
            }
            i15 = 8192;
            l0Var5 = l0Var4;
            i4 |= i15;
            l0VarB = l0Var5;
        } else {
            l0VarB = l0Var;
        }
        if ((i2 & 196608) == 0) {
            if ((i3 & 32) == 0) {
                z0Var2 = z0Var;
                if (i0Var2.g(z0Var2)) {
                    i14 = 131072;
                }
                i4 |= i14;
            } else {
                z0Var2 = z0Var;
            }
            i14 = Streams.DEFAULT_BUFFER_SIZE;
            i4 |= i14;
        } else {
            z0Var2 = z0Var;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (i0Var2.g(null)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            i4 |= i6;
        }
        if ((12582912 & i2) == 0) {
            if (i0Var2.g(j0Var)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i4 |= i13;
        }
        i7 = i3 & 256;
        if (i7 != 0) {
            if ((100663296 & i2) == 0) {
                a2Var2 = a2Var;
                if (i0Var2.g(a2Var2)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            if ((i2 & 805306368) == 0) {
                if (i0Var2.i(fVar)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i9 = i4;
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        z2 = true;
                    }
                    l0VarB = l0VarB;
                    if ((i3 & 16) != 0) {
                        i9 &= -57345;
                        l0VarB = t.b(196608, i0Var2, 31);
                    }
                    if ((i3 & 32) != 0) {
                        z0Var2 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                        i9 &= -458753;
                    }
                    if (i7 != 0) {
                        a2Var4 = t.f5979a;
                        z0Var4 = z0Var2;
                        l0Var3 = l0VarB;
                    } else {
                        z0Var4 = z0Var2;
                        a2Var4 = a2Var2;
                        l0Var3 = l0VarB;
                    }
                } else {
                    if (i16 != 0) {
                        z2 = true;
                    }
                    l0VarB = l0VarB;
                    if ((i3 & 16) != 0) {
                        i9 &= -57345;
                        l0VarB = t.b(196608, i0Var2, 31);
                    }
                    if ((i3 & 32) != 0) {
                        z0Var2 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                        i9 &= -458753;
                    }
                    if (i7 != 0) {
                        a2Var4 = t.f5979a;
                        z0Var4 = z0Var2;
                        l0Var3 = l0VarB;
                    } else {
                        z0Var4 = z0Var2;
                        a2Var4 = a2Var2;
                        l0Var3 = l0VarB;
                    }
                }
                z5 = z2;
                int i110 = i9;
                i0Var2.t();
                i0Var2.j0(497721888);
                objU = i0Var2.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                lVar = (androidx.compose.foundation.interaction.l) objU;
                i0Var2.s(false);
                i10 = i110 >> 6;
                j0Var.getClass();
                i0Var2.j0(-2133647540);
                if (z5) {
                    j2 = j0Var.b;
                } else {
                    j2 = j0Var.f5671d;
                }
                androidx.compose.runtime.h1 h1VarW7 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j2), i0Var2);
                i11 = 0;
                i0Var2.s(false);
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = new u(i11);
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVar, false, (Function1) objU2);
                i0Var2.j0(-655254499);
                if (z5) {
                    j3 = j0Var.f5669a;
                } else {
                    j3 = j0Var.f5670c;
                }
                androidx.compose.runtime.h1 h1VarW8 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var2);
                i0Var2.s(false);
                long j7 = ((androidx.compose.ui.graphics.a0) h1VarW8.getValue()).f7017a;
                long jC4 = androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.a0) h1VarW7.getValue()).f7017a, 14);
                if (l0Var3 == null) {
                    i0Var2.j0(498128545);
                    i0Var2.s(false);
                    jVarA = null;
                } else {
                    i0Var2.j0(1401541984);
                    jVarA = l0Var3.a(z5, lVar, i0Var2, i10 & 910);
                    i0Var2.s(false);
                }
                if (jVarA != null) {
                    f2 = ((androidx.compose.ui.unit.g) ((androidx.compose.runtime.w2) jVarA.b).getValue()).f8729a;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                androidx.compose.runtime.i0 i0Var8 = i0Var2;
                kotlin.jvm.internal.u.c(function0, qVarB4, z5, z0Var4, j7, jC4, null, f2, lVar, androidx.compose.runtime.internal.g.d(-20345758, new a(h1VarW7, a2Var4, fVar, 1), i0Var2), i0Var8, (i110 & 14) | 805306368 | (i110 & 896) | (i10 & 7168) | (3670016 & i110));
                a2Var3 = a2Var4;
                l0Var2 = l0Var3;
                z4 = z5;
                z0Var3 = z0Var4;
                i0Var = i0Var8;
            } else {
                androidx.compose.runtime.i0 i0Var9 = i0Var2;
                i0Var9.c0();
                z4 = z2;
                l0Var2 = l0VarB;
                z0Var3 = z0Var2;
                a2Var3 = a2Var2;
                i0Var = i0Var9;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.utils.res.a(function0, qVar, z4, l0Var2, z0Var3, j0Var, a2Var3, fVar, i2, i3);
            }
        }
        i4 |= 100663296;
        a2Var2 = a2Var;
        if ((i2 & 805306368) == 0) {
            if (i0Var2.i(fVar)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i4 |= i12;
        }
        i9 = i4;
        if ((i4 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i9 & 1, z3)) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if (i16 != 0) {
                    z2 = true;
                }
                l0VarB = l0VarB;
                if ((i3 & 16) != 0) {
                    i9 &= -57345;
                    l0VarB = t.b(196608, i0Var2, 31);
                }
                if ((i3 & 32) != 0) {
                    z0Var2 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                    i9 &= -458753;
                }
                if (i7 != 0) {
                    a2Var4 = t.f5979a;
                    z0Var4 = z0Var2;
                    l0Var3 = l0VarB;
                } else {
                    z0Var4 = z0Var2;
                    a2Var4 = a2Var2;
                    l0Var3 = l0VarB;
                }
            } else {
                if (i16 != 0) {
                    z2 = true;
                }
                l0VarB = l0VarB;
                if ((i3 & 16) != 0) {
                    i9 &= -57345;
                    l0VarB = t.b(196608, i0Var2, 31);
                }
                if ((i3 & 32) != 0) {
                    z0Var2 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                    i9 &= -458753;
                }
                if (i7 != 0) {
                    a2Var4 = t.f5979a;
                    z0Var4 = z0Var2;
                    l0Var3 = l0VarB;
                } else {
                    z0Var4 = z0Var2;
                    a2Var4 = a2Var2;
                    l0Var3 = l0VarB;
                }
            }
            z5 = z2;
            int i111 = i9;
            i0Var2.t();
            i0Var2.j0(497721888);
            objU = i0Var2.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            lVar = (androidx.compose.foundation.interaction.l) objU;
            i0Var2.s(false);
            i10 = i111 >> 6;
            j0Var.getClass();
            i0Var2.j0(-2133647540);
            if (z5) {
                j2 = j0Var.b;
            } else {
                j2 = j0Var.f5671d;
            }
            androidx.compose.runtime.h1 h1VarW9 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j2), i0Var2);
            i11 = 0;
            i0Var2.s(false);
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new u(i11);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarB5 = androidx.compose.ui.semantics.r.b(qVar, false, (Function1) objU2);
            i0Var2.j0(-655254499);
            if (z5) {
                j3 = j0Var.f5669a;
            } else {
                j3 = j0Var.f5670c;
            }
            androidx.compose.runtime.h1 h1VarW10 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j3), i0Var2);
            i0Var2.s(false);
            long j8 = ((androidx.compose.ui.graphics.a0) h1VarW10.getValue()).f7017a;
            long jC5 = androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.a0) h1VarW9.getValue()).f7017a, 14);
            if (l0Var3 == null) {
                i0Var2.j0(498128545);
                i0Var2.s(false);
                jVarA = null;
            } else {
                i0Var2.j0(1401541984);
                jVarA = l0Var3.a(z5, lVar, i0Var2, i10 & 910);
                i0Var2.s(false);
            }
            if (jVarA != null) {
                f2 = ((androidx.compose.ui.unit.g) ((androidx.compose.runtime.w2) jVarA.b).getValue()).f8729a;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            androidx.compose.runtime.i0 i0Var10 = i0Var2;
            kotlin.jvm.internal.u.c(function0, qVarB5, z5, z0Var4, j8, jC5, null, f2, lVar, androidx.compose.runtime.internal.g.d(-20345758, new a(h1VarW9, a2Var4, fVar, 1), i0Var2), i0Var10, (i111 & 14) | 805306368 | (i111 & 896) | (i10 & 7168) | (3670016 & i111));
            a2Var3 = a2Var4;
            l0Var2 = l0Var3;
            z4 = z5;
            z0Var3 = z0Var4;
            i0Var = i0Var10;
        } else {
            androidx.compose.runtime.i0 i0Var11 = i0Var2;
            i0Var11.c0();
            z4 = z2;
            l0Var2 = l0VarB;
            z0Var3 = z0Var2;
            a2Var3 = a2Var2;
            i0Var = i0Var11;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.utils.res.a(function0, qVar, z4, l0Var2, z0Var3, j0Var, a2Var3, fVar, i2, i3);
        }
    }

    public static final void b(TextFieldType textFieldType, String str, Function2 function2, androidx.compose.ui.graphics.a aVar, Function2 function3, Function2 function4, boolean z, androidx.compose.foundation.interaction.l lVar, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.ui.graphics.z0 z0Var, r0 r0Var, Function2 function5, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        Function2 function6;
        androidx.compose.ui.graphics.a aVar2;
        int i5;
        androidx.compose.ui.graphics.z0 z0Var2;
        androidx.compose.runtime.i0 i0Var;
        InputPhase inputPhase;
        boolean z2;
        long j2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(418608794);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.e(textFieldType.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function6 = function2;
            i4 |= i0Var2.i(function6) ? 256 : 128;
        } else {
            function6 = function2;
        }
        if ((i2 & 3072) == 0) {
            aVar2 = aVar;
            i4 |= i0Var2.g(aVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            aVar2 = aVar;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var2.i(function3) ? 16384 : 8192;
        }
        int i6 = i2 & 196608;
        int i7 = Streams.DEFAULT_BUFFER_SIZE;
        if (i6 == 0) {
            i4 |= i0Var2.i(function4) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var2.i(null) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var2.i(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= i0Var2.h(false) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= i0Var2.h(z) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.h(false) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(lVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.g(a2Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            z0Var2 = z0Var;
            i5 |= i0Var2.g(z0Var2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            z0Var2 = z0Var;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.g(r0Var) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (i0Var2.i(function5)) {
                i7 = 131072;
            }
            i5 |= i7;
        }
        if (i0Var2.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (74899 & i5) == 74898) ? false : true)) {
            boolean z4 = ((i4 & 112) == 32) | ((i4 & 7168) == 2048);
            Object objU = i0Var2.U();
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                androidx.compose.ui.text.h hVar = new androidx.compose.ui.text.h(str);
                aVar2.getClass();
                objU = new androidx.compose.ui.text.input.g0(hVar, androidx.compose.ui.text.input.q.f8525a);
                i0Var2.t0(objU);
            }
            String str2 = ((androidx.compose.ui.text.input.g0) objU).f8511a.b;
            if (((Boolean) androidx.compose.foundation.interaction.h.a(lVar, i0Var2, (i5 >> 3) & 14).getValue()).booleanValue()) {
                inputPhase = InputPhase.Focused;
            } else {
                inputPhase = str2.length() == 0 ? InputPhase.UnfocusedEmpty : InputPhase.UnfocusedNotEmpty;
            }
            d5 d5Var = new d5(r0Var, z, lVar);
            androidx.compose.runtime.z2 z2Var = s5.b;
            r5 r5Var = (r5) i0Var2.k(z2Var);
            androidx.compose.ui.text.b1 b1Var = r5Var.f5930g;
            androidx.compose.ui.text.b1 b1Var2 = r5Var.f5935l;
            long jC = b1Var.c();
            long j3 = androidx.compose.ui.graphics.a0.f7015k;
            boolean z5 = (androidx.compose.ui.graphics.a0.d(jC, j3) && !androidx.compose.ui.graphics.a0.d(b1Var2.c(), j3)) || (!androidx.compose.ui.graphics.a0.d(b1Var.c(), j3) && androidx.compose.ui.graphics.a0.d(b1Var2.c(), j3));
            x4 x4Var = x4.b;
            i0Var2.j0(-1443813555);
            long jC2 = ((r5) i0Var2.k(z2Var)).f5935l.c();
            if (z5) {
                j2 = 16;
                i0Var2.j0(-887928539);
                if (jC2 == 16) {
                    jC2 = ((androidx.compose.ui.graphics.a0) d5Var.invoke(inputPhase, i0Var2, 0)).f7017a;
                }
                z2 = false;
                i0Var2.s(false);
            } else {
                z2 = false;
                j2 = 16;
                i0Var2.j0(1218284988);
                i0Var2.s(false);
            }
            long j4 = jC2;
            i0Var2.s(z2);
            i0Var2.j0(-1443806289);
            long jC3 = ((r5) i0Var2.k(z2Var)).f5930g.c();
            if (z5) {
                i0Var2.j0(-1026713946);
                if (jC3 == j2) {
                    jC3 = ((androidx.compose.ui.graphics.a0) d5Var.invoke(inputPhase, i0Var2, 0)).f7017a;
                }
                z3 = false;
                i0Var2.s(false);
            } else {
                z3 = false;
                i0Var2.j0(798166043);
                i0Var2.s(false);
            }
            long j5 = jC3;
            i0Var2.s(z3);
            i0Var = i0Var2;
            x4Var.d(inputPhase, j4, j5, d5Var, function3 == null ? z3 : true, androidx.compose.runtime.internal.g.d(33336375, new c5(function3, function4, str2, r0Var, z, lVar, z0Var2, textFieldType, function6, a2Var, z5, function5), i0Var), i0Var, 1769472);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u4(textFieldType, str, function2, aVar, function3, function4, z, lVar, a2Var, z0Var, r0Var, function5, i2, i3);
        }
    }

    public static final void c(long j2, androidx.compose.ui.text.b1 b1Var, Function2 function2, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2064632657);
        int i5 = (i0Var.f(j2) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (i0Var.g(b1Var) ? 32 : 16);
        }
        Float f2 = null;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(null) ? 256 : 128;
        }
        int i7 = i4 | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i7 & 1, (i7 & 1171) != 1170)) {
            if (i6 != 0) {
                b1Var = null;
            }
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-650790565, new y4(j2, f2, function2), i0Var);
            if (b1Var != null) {
                i0Var.j0(-162880673);
                q5.a(b1Var, fVarD, i0Var, ((i7 >> 3) & 14) | 48);
            } else {
                i0Var.j0(-162879037);
                fVarD.invoke(i0Var, 6);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        androidx.compose.ui.text.b1 b1Var2 = b1Var;
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.h0(j2, b1Var2, function2, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    public static final void d(androidx.compose.ui.q qVar, long j2, float f2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        final float f3;
        float fL0;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1249392198);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && i0Var.f(j2)) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.d(f2) ? 256 : 128;
        }
        int i7 = i4 | 3072;
        if (i0Var.Z(i7 & 1, (i7 & 1171) != 1170)) {
            i0Var.e0();
            int i8 = i2 & 1;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (i8 == 0 || i0Var.F()) {
                if (i5 != 0) {
                    qVar = nVar;
                }
                if ((i3 & 2) != 0) {
                    j2 = androidx.compose.ui.graphics.a0.c(0.12f, ((c0) i0Var.k(d0.f5512a)).c(), 14);
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                }
                i0Var.t();
                if (androidx.compose.ui.unit.g.c(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    i0Var.j0(-455979798);
                    fL0 = 1.0f / ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).l0();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-455913241);
                    i0Var.s(false);
                    fL0 = f3;
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(qVar.then(nVar), 1.0f), fL0), j2, androidx.compose.ui.graphics.i0.b), i0Var, 0);
            } else {
                i0Var.c0();
            }
            f3 = f2;
            i0Var.t();
            if (androidx.compose.ui.unit.g.c(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                i0Var.j0(-455979798);
                fL0 = 1.0f / ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).l0();
                i0Var.s(false);
            } else {
                i0Var.j0(-455913241);
                i0Var.s(false);
                fL0 = f3;
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(qVar.then(nVar), 1.0f), fL0), j2, androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
            f3 = f2;
        }
        final androidx.compose.ui.q qVar2 = qVar;
        final long j3 = j2;
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.d(qVar2, j3, f3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(androidx.compose.runtime.internal.f fVar, Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1302703572);
        int i3 = (i0Var.i(fVar) ? 4 : 2) | i2 | (i0Var.i(function2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            Object objU = i0Var.U();
            int i4 = 3;
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new f(i4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0Var, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function5);
            }
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 1, androidx.compose.ui.layout.f0.g(nVar, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iJ2 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                defpackage.w.A(iJ2, i0Var, iJ2, function5);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            defpackage.w.B(i3 & 14, fVar, i0Var, true);
            androidx.compose.ui.q qVarG = androidx.compose.ui.layout.f0.g(nVar, "action");
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iJ3 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ3))) {
                defpackage.w.A(iJ3, i0Var, iJ3, function5);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            function2.invoke(i0Var, Integer.valueOf((i3 >> 3) & 14));
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r3(fVar, function2, i2);
        }
    }

    public static final void f(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1677843913);
        int i3 = (i0Var.i(fVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            fVar.invoke(i0Var, Integer.valueOf(i3 & 14));
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.s0(fVar, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0132  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:111:0x0139  */
    /* JADX WARN: Code duplicated, block: B:112:0x0146  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0176  */
    /* JADX WARN: Code duplicated, block: B:119:0x017e  */
    /* JADX WARN: Code duplicated, block: B:121:0x018f  */
    /* JADX WARN: Code duplicated, block: B:123:0x019a  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    public static final void g(androidx.compose.ui.q qVar, Function2 function2, androidx.compose.ui.graphics.z0 z0Var, long j2, long j3, float f2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        Function2 function3;
        int i5;
        androidx.compose.ui.graphics.z0 z0Var2;
        long jF;
        long jG;
        int i6;
        float f3;
        int i7;
        boolean z;
        androidx.compose.runtime.i0 i0Var;
        final androidx.compose.ui.q qVar2;
        final Function2 function4;
        final androidx.compose.ui.graphics.z0 z0Var3;
        final float f4;
        final long j4;
        final long j5;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.q qVar3;
        Function2 function5;
        androidx.compose.ui.graphics.z0 z0Var4;
        float f5;
        long j6;
        int i8;
        long j7;
        androidx.compose.ui.q qVar4;
        androidx.compose.ui.graphics.z0 z0Var5;
        int i9;
        int i10;
        int i11;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-662779944);
        int i12 = i3 & 1;
        if (i12 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i13 = i3 & 2;
        if (i13 == 0) {
            if ((i2 & 48) == 0) {
                function3 = function2;
                i4 |= i0Var2.i(function3) ? 32 : 16;
            }
            if ((i3 & 4) != 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                if (i0Var2.h(false)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    z0Var2 = z0Var;
                    int i14 = i0Var2.g(z0Var2) ? Barcode.FORMAT_PDF417 : 1024;
                    i4 |= i14;
                } else {
                    z0Var2 = z0Var;
                }
                i4 |= i14;
            } else {
                z0Var2 = z0Var;
            }
            if ((i2 & 24576) == 0) {
                jF = j2;
                if ((i3 & 16) == 0 || !i0Var2.f(jF)) {
                    i11 = 8192;
                } else {
                    i11 = 16384;
                }
                i4 |= i11;
            } else {
                jF = j2;
            }
            if ((196608 & i2) == 0) {
                jG = j3;
                if ((i3 & 32) == 0 || !i0Var2.f(jG)) {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                } else {
                    i10 = 131072;
                }
                i4 |= i10;
            } else {
                jG = j3;
            }
            i6 = i3 & 64;
            if (i6 != 0) {
                i4 |= 1572864;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i2 & 1572864) == 0) {
                    if (i0Var2.d(f3)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i4 |= i7;
                }
            }
            if ((i2 & 12582912) == 0) {
                if (i0Var2.i(fVar)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            if ((i4 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i4 & 1, z)) {
                i0Var2.e0();
                if ((i2 & 1) != 0 || i0Var2.F()) {
                    if (i12 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if ((i3 & 8) != 0) {
                        z0Var4 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                        i4 &= -7169;
                    } else {
                        z0Var4 = z0Var2;
                    }
                    if ((i3 & 16) != 0) {
                        androidx.compose.runtime.z2 z2Var = d0.f5512a;
                        i4 &= -57345;
                        jF = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.8f, ((c0) i0Var2.k(z2Var)).c(), 14), ((c0) i0Var2.k(z2Var)).g());
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        jG = ((c0) i0Var2.k(d0.f5512a)).g();
                    }
                    if (i6 != 0) {
                        f5 = 6.0f;
                    } else {
                        f5 = f3;
                    }
                    j6 = jG;
                    i8 = 1;
                    j7 = jF;
                    qVar4 = qVar3;
                    z0Var5 = z0Var4;
                } else {
                    i0Var2.c0();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                    }
                    function5 = function3;
                    f5 = f3;
                    j6 = jG;
                    i8 = 1;
                    j7 = jF;
                    qVar4 = qVar;
                    z0Var5 = z0Var2;
                }
                i0Var2.t();
                int i15 = i4 >> 6;
                i0Var = i0Var2;
                kotlin.jvm.internal.u.b(qVar4, z0Var5, j7, j6, null, f5, androidx.compose.runtime.internal.g.d(-1429068516, new r3(function5, fVar, i8), i0Var2), i0Var, (i4 & 14) | 1572864 | (i15 & 112) | (i15 & 896) | (i15 & 7168) | ((i4 >> 3) & 458752), 16);
                function4 = function5;
                qVar2 = qVar4;
                z0Var3 = z0Var5;
                j4 = j7;
                j5 = j6;
                f4 = f5;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                function4 = function3;
                z0Var3 = z0Var2;
                f4 = f3;
                j4 = jF;
                j5 = jG;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.u3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l.g(qVar2, function4, z0Var3, j4, j5, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        function3 = function2;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            if (i0Var2.h(false)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                z0Var2 = z0Var;
                if (i0Var2.g(z0Var2)) {
                }
                i4 |= i14;
            } else {
                z0Var2 = z0Var;
            }
            i4 |= i14;
        } else {
            z0Var2 = z0Var;
        }
        if ((i2 & 24576) == 0) {
            jF = j2;
            if ((i3 & 16) == 0) {
                i11 = 8192;
            } else {
                i11 = 8192;
            }
            i4 |= i11;
        } else {
            jF = j2;
        }
        if ((196608 & i2) == 0) {
            jG = j3;
            if ((i3 & 32) == 0) {
                i10 = Streams.DEFAULT_BUFFER_SIZE;
            } else {
                i10 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 |= i10;
        } else {
            jG = j3;
        }
        i6 = i3 & 64;
        if (i6 != 0) {
            i4 |= 1572864;
            f3 = f2;
        } else {
            f3 = f2;
            if ((i2 & 1572864) == 0) {
                if (i0Var2.d(f3)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i4 |= i7;
            }
        }
        if ((i2 & 12582912) == 0) {
            if (i0Var2.i(fVar)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i4 |= i9;
        }
        if ((i4 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i4 & 1, z)) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if (i13 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if ((i3 & 8) != 0) {
                    z0Var4 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                    i4 &= -7169;
                } else {
                    z0Var4 = z0Var2;
                }
                if ((i3 & 16) != 0) {
                    androidx.compose.runtime.z2 z2Var2 = d0.f5512a;
                    i4 &= -57345;
                    jF = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.8f, ((c0) i0Var2.k(z2Var2)).c(), 14), ((c0) i0Var2.k(z2Var2)).g());
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    jG = ((c0) i0Var2.k(d0.f5512a)).g();
                }
                if (i6 != 0) {
                    f5 = 6.0f;
                } else {
                    f5 = f3;
                }
                j6 = jG;
                i8 = 1;
                j7 = jF;
                qVar4 = qVar3;
                z0Var5 = z0Var4;
            } else {
                if (i12 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if (i13 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if ((i3 & 8) != 0) {
                    z0Var4 = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                    i4 &= -7169;
                } else {
                    z0Var4 = z0Var2;
                }
                if ((i3 & 16) != 0) {
                    androidx.compose.runtime.z2 z2Var3 = d0.f5512a;
                    i4 &= -57345;
                    jF = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.8f, ((c0) i0Var2.k(z2Var3)).c(), 14), ((c0) i0Var2.k(z2Var3)).g());
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    jG = ((c0) i0Var2.k(d0.f5512a)).g();
                }
                if (i6 != 0) {
                    f5 = 6.0f;
                } else {
                    f5 = f3;
                }
                j6 = jG;
                i8 = 1;
                j7 = jF;
                qVar4 = qVar3;
                z0Var5 = z0Var4;
            }
            i0Var2.t();
            int i16 = i4 >> 6;
            i0Var = i0Var2;
            kotlin.jvm.internal.u.b(qVar4, z0Var5, j7, j6, null, f5, androidx.compose.runtime.internal.g.d(-1429068516, new r3(function5, fVar, i8), i0Var2), i0Var, (i4 & 14) | 1572864 | (i16 & 112) | (i16 & 896) | (i16 & 7168) | ((i4 >> 3) & 458752), 16);
            function4 = function5;
            qVar2 = qVar4;
            z0Var3 = z0Var5;
            j4 = j7;
            j5 = j6;
            f4 = f5;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
            function4 = function3;
            z0Var3 = z0Var2;
            f4 = f3;
            j4 = jF;
            j5 = jG;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.u3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.g(qVar2, function4, z0Var3, j4, j5, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(final p3 p3Var, androidx.compose.ui.q qVar, androidx.compose.ui.graphics.z0 z0Var, long j2, long j3, long j4, float f2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        final androidx.compose.ui.q qVar2;
        final androidx.compose.ui.graphics.z0 z0Var2;
        final long j5;
        final long j6;
        final long j7;
        final float f3;
        long jE;
        int i4;
        androidx.compose.ui.q qVar3;
        float f4;
        long j8;
        long j9;
        androidx.compose.ui.graphics.z0 z0Var3;
        androidx.compose.runtime.internal.f fVarD;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(258660814);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var2.g(p3Var) : i0Var2.i(p3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = i3 | 432;
        if ((i2 & 3072) == 0) {
            i5 = i3 | 1456;
        }
        if ((i2 & 24576) == 0) {
            i5 |= 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i5 |= 524288;
        }
        int i6 = 12582912;
        int i7 = i5 | 12582912;
        if (i0Var2.Z(i7 & 1, (4793491 & i7) != 4793490)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                androidx.compose.foundation.shape.f fVar = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                androidx.compose.runtime.z2 z2Var = d0.f5512a;
                long jF = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.8f, ((c0) i0Var2.k(z2Var)).c(), 14), ((c0) i0Var2.k(z2Var)).g());
                long jG = ((c0) i0Var2.k(z2Var)).g();
                c0 c0Var = (c0) i0Var2.k(z2Var);
                if (c0Var.h()) {
                    jE = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.6f, c0Var.g(), 14), c0Var.d());
                } else {
                    jE = c0Var.e();
                }
                i4 = i7 & (-4193281);
                qVar3 = androidx.compose.ui.n.b;
                f4 = 6.0f;
                j8 = jF;
                j9 = jG;
                z0Var3 = fVar;
            } else {
                i0Var2.c0();
                qVar3 = qVar;
                z0Var3 = z0Var;
                j8 = j2;
                j9 = j3;
                f4 = f2;
                i6 = 12582912;
                i4 = i7 & (-4193281);
                jE = j4;
            }
            int i8 = 0;
            i0Var2.t();
            String str = p3Var.b;
            if (str != null) {
                i0Var2.j0(593497188);
                fVarD = androidx.compose.runtime.internal.g.d(1843479216, new androidx.compose.foundation.text.b(jE, p3Var, str, 1), i0Var2);
                i0Var2.s(false);
            } else {
                i0Var2.j0(593796152);
                i0Var2.s(false);
                fVarD = null;
            }
            i0Var = i0Var2;
            g(androidx.compose.foundation.layout.k.k(qVar3, 12.0f), fVarD, z0Var3, j8, j9, f4, androidx.compose.runtime.internal.g.d(-261845785, new s3(p3Var, i8), i0Var2), i0Var, (i4 & 896) | i6 | ((i4 >> 3) & 3670016), 0);
            j7 = jE;
            qVar2 = qVar3;
            z0Var2 = z0Var3;
            j5 = j8;
            j6 = j9;
            f3 = f4;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
            z0Var2 = z0Var;
            j5 = j2;
            j6 = j3;
            j7 = j4;
            f3 = f2;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.t3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.h(p3Var, qVar2, z0Var2, j5, j6, j7, f3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void i(Function0 function0, androidx.compose.ui.q qVar, j0 j0Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.i0 i0Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            qVar = androidx.compose.ui.n.b;
        }
        androidx.compose.ui.q qVar2 = qVar;
        androidx.compose.foundation.shape.f fVar2 = ((k3) i0Var.k(l3.f5724a)).f5712a;
        if ((i3 & 128) != 0) {
            j0Var = t.c(0L, i0Var, 7);
        }
        a(function0, qVar2, true, null, fVar2, j0Var, t.f5981d, fVar, i0Var, i2 & 2147483646, 0);
    }

    public static final void j(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(343813818);
        int i3 = (i0Var.i(fVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = f.f5570c;
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0Var, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(nVar, 16.0f, 6.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iJ2 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                defpackage.w.A(iJ2, i0Var, iJ2, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            fVar.invoke(i0Var, Integer.valueOf(i3 & 14));
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.s0(fVar, i2, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object k(Function0 function0, Function2 function2, ContinuationImpl continuationImpl) {
        AnchoredDraggableKt$restartable$1 anchoredDraggableKt$restartable$1;
        if (continuationImpl instanceof AnchoredDraggableKt$restartable$1) {
            anchoredDraggableKt$restartable$1 = (AnchoredDraggableKt$restartable$1) continuationImpl;
            int i2 = anchoredDraggableKt$restartable$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableKt$restartable$1.b = i2 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableKt$restartable$1 = new AnchoredDraggableKt$restartable$1(continuationImpl);
            }
        } else {
            anchoredDraggableKt$restartable$1 = new AnchoredDraggableKt$restartable$1(continuationImpl);
        }
        Object obj = anchoredDraggableKt$restartable$1.f5346a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = anchoredDraggableKt$restartable$1.b;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                AnchoredDraggableKt$restartable$2 anchoredDraggableKt$restartable$2 = new AnchoredDraggableKt$restartable$2(function0, function2, null);
                anchoredDraggableKt$restartable$1.b = 1;
                if (kotlinx.coroutines.n.k(anchoredDraggableKt$restartable$2, anchoredDraggableKt$restartable$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return Unit.f87273a;
    }

    public static final Object l(q qVar, Object obj, float f2, ContinuationImpl continuationImpl) {
        Object objB = qVar.b(obj, MutatePriority.Default, new AnchoredDraggableKt$animateTo$2(qVar, f2, null), continuationImpl);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }

    public static final float m(long j2, float f2, long j3, long j4) {
        long jF = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(f2, j2, 14), j4);
        float fL = androidx.compose.ui.graphics.i0.l(androidx.compose.ui.graphics.i0.f(j3, jF)) + 0.05f;
        float fL2 = androidx.compose.ui.graphics.i0.l(jF) + 0.05f;
        return Math.max(fL, fL2) / Math.min(fL, fL2);
    }

    public static q0 n(long j2, long j3, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 1) != 0) {
            j2 = ((c0) ((androidx.compose.runtime.i0) mVar).k(d0.f5512a)).f();
        }
        long j4 = j2;
        if ((i3 & 2) != 0) {
            j3 = androidx.compose.ui.graphics.a0.c(0.6f, ((c0) ((androidx.compose.runtime.i0) mVar).k(d0.f5512a)).c(), 14);
        }
        long j5 = j3;
        androidx.compose.runtime.z2 z2Var = d0.f5512a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        long jC = ((c0) i0Var.k(z2Var)).c();
        long j6 = ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a;
        if (((c0) i0Var.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j6);
        } else {
            androidx.compose.ui.graphics.i0.l(j6);
        }
        long jC2 = androidx.compose.ui.graphics.a0.c(0.38f, jC, 14);
        boolean zF = ((androidx.compose.runtime.i0) mVar).f(j4) | ((androidx.compose.runtime.i0) mVar).f(j5) | ((androidx.compose.runtime.i0) mVar).f(jC2);
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var2.U();
        if (zF || objU == androidx.compose.runtime.l.f6605a) {
            q0 q0Var = new q0(j4, j5, jC2);
            i0Var2.t0(q0Var);
            objU = q0Var;
        }
        return (q0) objU;
    }

    public static final Object o(androidx.compose.ui.layout.y0 y0Var) {
        Object objM = y0Var.m();
        androidx.compose.ui.layout.h0 h0Var = objM instanceof androidx.compose.ui.layout.h0 ? (androidx.compose.ui.layout.h0) objM : null;
        if (h0Var != null) {
            return h0Var.a0();
        }
        return null;
    }
}
