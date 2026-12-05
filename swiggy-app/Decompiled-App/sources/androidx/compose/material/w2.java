package androidx.compose.material;

import com.newrelic.agent.android.util.Streams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f6046a = 20.0f / 2.0f;

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x012b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0166  */
    /* JADX WARN: Code duplicated, block: B:76:0x0175  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public static final void a(boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, q0 q0Var, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        boolean z3;
        boolean z4;
        androidx.compose.ui.q qVar3;
        androidx.compose.runtime.y1 y1VarW;
        int i6;
        androidx.compose.ui.n nVar;
        boolean z5;
        float f2;
        androidx.compose.runtime.y2 y2VarA;
        long j2;
        boolean z6;
        Object objW;
        Object obj;
        ?? r14;
        androidx.compose.ui.q qVar4;
        int i7;
        androidx.compose.ui.q qVarA;
        boolean zG;
        Object objU;
        int i8;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1314435585);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function0) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 256 : 128;
            }
            i5 = i4 | 27648;
            if ((196608 & i2) == 0) {
                if (i0Var.g(q0Var)) {
                    i8 = 131072;
                } else {
                    i8 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i8;
            }
            if ((74899 & i5) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i5 & 1, z3)) {
                i0Var.e0();
                i6 = i2 & 1;
                nVar = androidx.compose.ui.n.b;
                if (i6 != 0 || i0Var.F()) {
                    if (i9 != 0) {
                        qVar2 = nVar;
                    }
                    z5 = true;
                } else {
                    i0Var.c0();
                    z5 = z2;
                }
                i0Var.t();
                if (z) {
                    f2 = 6.0f;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                y2VarA = androidx.compose.animation.core.e.a(f2, androidx.compose.animation.core.c.i(100, 0, null, 6), null, i0Var, 48, 12);
                q0Var.getClass();
                i0Var.j0(1243421834);
                if (!z5) {
                    j2 = q0Var.f5869c;
                } else if (z) {
                    j2 = q0Var.f5868a;
                } else {
                    j2 = q0Var.b;
                }
                if (z5) {
                    i0Var.j0(-1312667467);
                    z6 = false;
                    objW = androidx.compose.animation.o1.a(j2, androidx.compose.animation.core.c.i(100, 0, null, 6), null, i0Var, 48, 12);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else {
                    z6 = false;
                    i0Var.j0(-1312564764);
                    objW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j2), i0Var);
                    i0Var.s(false);
                }
                obj = objW;
                i0Var.s(z6);
                if (function0 != null) {
                    z4 = z5;
                    r14 = z6;
                    qVar4 = nVar;
                    i7 = 2;
                    qVarA = androidx.compose.foundation.selection.c.a(qVar4, z, null, y2.a(24.0f, 4, 0L, z6), z4, new androidx.compose.ui.semantics.k(3), function0);
                } else {
                    r14 = z6;
                    z4 = z5;
                    qVar4 = nVar;
                    i7 = 2;
                    qVarA = qVar4;
                }
                if (function0 != null) {
                    androidx.compose.runtime.z2 z2Var = m1.f5744a;
                    qVar4 = r1.b;
                }
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.n2.k(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.layout.n2.y(qVar2.then(qVar4).then(qVarA), androidx.compose.ui.b.f6882e, i7), 2.0f), 20.0f);
                zG = i0Var.g(obj) | i0Var.g(y2VarA);
                objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new w1(i7, obj, y2VarA);
                    i0Var.t0(objU);
                }
                androidx.compose.foundation.f2.c(qVarK, (Function1) objU, i0Var, r14);
                qVar3 = qVar2;
            } else {
                i0Var.c0();
                z4 = z2;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new v2(z, function0, qVar3, z4, q0Var, i2, i3);
            }
        }
        i4 |= 384;
        qVar2 = qVar;
        i5 = i4 | 27648;
        if ((196608 & i2) == 0) {
            if (i0Var.g(q0Var)) {
                i8 = 131072;
            } else {
                i8 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 |= i8;
        }
        if ((74899 & i5) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var.Z(i5 & 1, z3)) {
            i0Var.e0();
            i6 = i2 & 1;
            nVar = androidx.compose.ui.n.b;
            if (i6 != 0) {
                if (i9 != 0) {
                    qVar2 = nVar;
                }
                z5 = true;
            } else {
                if (i9 != 0) {
                    qVar2 = nVar;
                }
                z5 = true;
            }
            i0Var.t();
            if (z) {
                f2 = 6.0f;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            y2VarA = androidx.compose.animation.core.e.a(f2, androidx.compose.animation.core.c.i(100, 0, null, 6), null, i0Var, 48, 12);
            q0Var.getClass();
            i0Var.j0(1243421834);
            if (!z5) {
                j2 = q0Var.f5869c;
            } else if (z) {
                j2 = q0Var.b;
            } else {
                j2 = q0Var.f5868a;
            }
            if (z5) {
                i0Var.j0(-1312667467);
                z6 = false;
                objW = androidx.compose.animation.o1.a(j2, androidx.compose.animation.core.c.i(100, 0, null, 6), null, i0Var, 48, 12);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                z6 = false;
                i0Var.j0(-1312564764);
                objW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j2), i0Var);
                i0Var.s(false);
            }
            obj = objW;
            i0Var.s(z6);
            if (function0 != null) {
                z4 = z5;
                r14 = z6;
                qVar4 = nVar;
                i7 = 2;
                qVarA = androidx.compose.foundation.selection.c.a(qVar4, z, null, y2.a(24.0f, 4, 0L, z6), z4, new androidx.compose.ui.semantics.k(3), function0);
            } else {
                r14 = z6;
                z4 = z5;
                qVar4 = nVar;
                i7 = 2;
                qVarA = qVar4;
            }
            if (function0 != null) {
                androidx.compose.runtime.z2 z2Var2 = m1.f5744a;
                qVar4 = r1.b;
            }
            androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.n2.k(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.layout.n2.y(qVar2.then(qVar4).then(qVarA), androidx.compose.ui.b.f6882e, i7), 2.0f), 20.0f);
            zG = i0Var.g(obj) | i0Var.g(y2VarA);
            objU = i0Var.U();
            if (zG) {
                objU = new w1(i7, obj, y2VarA);
                i0Var.t0(objU);
            } else {
                objU = new w1(i7, obj, y2VarA);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.f2.c(qVarK2, (Function1) objU, i0Var, r14);
            qVar3 = qVar2;
        } else {
            i0Var.c0();
            z4 = z2;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v2(z, function0, qVar3, z4, q0Var, i2, i3);
        }
    }
}
