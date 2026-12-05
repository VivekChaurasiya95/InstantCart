package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.q f5701a = androidx.compose.foundation.layout.n2.o(androidx.compose.ui.n.b, 24.0f);

    public static final void a(androidx.compose.ui.graphics.i iVar, androidx.compose.ui.q qVar, long j2, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 4) != 0) {
            qVar = androidx.compose.ui.n.b;
        }
        androidx.compose.ui.q qVar2 = qVar;
        if ((i3 & 8) != 0) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            j2 = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a, 14);
        }
        long j3 = j2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        boolean zG = i0Var2.g(iVar);
        Object objU = i0Var2.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new androidx.compose.ui.graphics.painter.a(iVar);
            i0Var2.t0(objU);
        }
        b((androidx.compose.ui.graphics.painter.a) objU, null, qVar2, j3, i0Var2, i2 & 8176, 0);
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104  */
    /* JADX WARN: Code duplicated, block: B:86:0x0117  */
    /* JADX WARN: Code duplicated, block: B:89:0x0135  */
    /* JADX WARN: Code duplicated, block: B:93:0x0157  */
    /* JADX WARN: Code duplicated, block: B:95:0x0176  */
    /* JADX WARN: Code duplicated, block: B:98:0x0181  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final androidx.compose.ui.graphics.painter.c cVar, final String str, androidx.compose.ui.q qVar, long j2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        long jC;
        boolean z;
        final androidx.compose.ui.q qVar3;
        final long j3;
        androidx.compose.runtime.y1 y1VarW;
        int i5;
        androidx.compose.ui.q qVar4;
        boolean z2;
        Object objU;
        androidx.compose.ui.q qVarB;
        long jI;
        boolean z3;
        Object objU2;
        boolean z4;
        int i6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1142959010);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(cVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                jC = j2;
                if ((i3 & 8) == 0 || !i0Var.f(jC)) {
                    i6 = 1024;
                } else {
                    i6 = 2048;
                }
                i4 |= i6;
            } else {
                jC = j2;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                i5 = i2 & 1;
                qVar4 = androidx.compose.ui.n.b;
                if (i5 != 0 || i0Var.F()) {
                    if (i7 != 0) {
                        qVar2 = qVar4;
                    }
                    if ((i3 & 8) != 0) {
                        jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a, 14);
                        i4 &= -7169;
                    }
                } else {
                    i0Var.c0();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                }
                i0Var.t();
                z2 = (((i4 & 7168) ^ 3072) <= 2048 && i0Var.f(jC)) || (i4 & 3072) == 2048;
                objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z2 || objU == w0Var) {
                    if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                        objU = null;
                    } else {
                        objU = new androidx.compose.ui.graphics.q(jC, 5);
                    }
                    i0Var.t0(objU);
                }
                androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) objU;
                if (str != null) {
                    i0Var.j0(609219782);
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objU2 = i0Var.U();
                    if (!z3 || objU2 == w0Var) {
                        z4 = false;
                        objU2 = new i1(str, 0 == true ? 1 : 0);
                        i0Var.t0(objU2);
                    } else {
                        z4 = false;
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(qVar4, z4, (Function1) objU2);
                    i0Var.s(z4);
                } else {
                    i0Var.j0(609378564);
                    i0Var.s(false);
                    qVarB = qVar4;
                }
                Function1 function1 = androidx.compose.ui.platform.t1.f8133a;
                if (androidx.compose.ui.geometry.e.a(cVar.i(), 9205357640488583168L)) {
                    qVar4 = f5701a;
                } else {
                    jI = cVar.i();
                    if (Float.isInfinite(Float.intBitsToFloat((int) (jI >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jI & 4294967295L)))) {
                        qVar4 = f5701a;
                    }
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.n.c(qVar2.then(qVar4), cVar, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, 22).then(qVarB), i0Var, 0);
                qVar3 = qVar2;
                j3 = jC;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                j3 = jC;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.j1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        k1.b(cVar, str, qVar3, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 384;
        qVar2 = qVar;
        if ((i2 & 3072) == 0) {
            jC = j2;
            if ((i3 & 8) == 0) {
                i6 = 1024;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        } else {
            jC = j2;
        }
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            i0Var.e0();
            i5 = i2 & 1;
            qVar4 = androidx.compose.ui.n.b;
            if (i5 != 0) {
                if (i7 != 0) {
                    qVar2 = qVar4;
                }
                if ((i3 & 8) != 0) {
                    jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a, 14);
                    i4 &= -7169;
                }
            } else {
                if (i7 != 0) {
                    qVar2 = qVar4;
                }
                if ((i3 & 8) != 0) {
                    jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a, 14);
                    i4 &= -7169;
                }
            }
            i0Var.t();
            if (((i4 & 7168) ^ 3072) <= 2048) {
            }
            objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (z2) {
                if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                    objU = null;
                } else {
                    objU = new androidx.compose.ui.graphics.q(jC, 5);
                }
                i0Var.t0(objU);
            } else {
                if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                    objU = null;
                } else {
                    objU = new androidx.compose.ui.graphics.q(jC, 5);
                }
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.b0 b0Var2 = (androidx.compose.ui.graphics.b0) objU;
            if (str != null) {
                i0Var.j0(609219782);
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU2 = i0Var.U();
                if (z3) {
                    z4 = false;
                    objU2 = new i1(str, 0 == true ? 1 : 0);
                    i0Var.t0(objU2);
                } else {
                    z4 = false;
                    objU2 = new i1(str, 0 == true ? 1 : 0);
                    i0Var.t0(objU2);
                }
                qVarB = androidx.compose.ui.semantics.r.b(qVar4, z4, (Function1) objU2);
                i0Var.s(z4);
            } else {
                i0Var.j0(609378564);
                i0Var.s(false);
                qVarB = qVar4;
            }
            Function1 function2 = androidx.compose.ui.platform.t1.f8133a;
            if (androidx.compose.ui.geometry.e.a(cVar.i(), 9205357640488583168L)) {
                jI = cVar.i();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jI >> 32)))) {
                    qVar4 = f5701a;
                }
            } else {
                qVar4 = f5701a;
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.n.c(qVar2.then(qVar4), cVar, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var2, 22).then(qVarB), i0Var, 0);
            qVar3 = qVar2;
            j3 = jC;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            j3 = jC;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k1.b(cVar, str, qVar3, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }
}
