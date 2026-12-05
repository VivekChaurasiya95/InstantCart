package androidx.compose.ui.node;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.collection.h0 f7815a;

    static {
        androidx.collection.h0 h0Var = androidx.collection.t0.f2197a;
        f7815a = new androidx.collection.h0();
    }

    public static final void a(androidx.compose.ui.p pVar, int i2, int i3) {
        if (!(pVar instanceof j)) {
            b(pVar, i2 & pVar.f7912c, i3);
            return;
        }
        j jVar = (j) pVar;
        int i4 = jVar.o;
        b(pVar, i4 & i2, i3);
        int i5 = (~i4) & i2;
        for (androidx.compose.ui.p pVar2 = jVar.p; pVar2 != null; pVar2 = pVar2.f7915f) {
            a(pVar2, i5, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(androidx.compose.ui.p pVar, int i2, int i3) {
        if (i3 != 0 || pVar.P0()) {
            if ((i2 & 2) != 0 && (pVar instanceof w)) {
                c0.d((w) pVar);
                if (i3 == 2) {
                    k.g(pVar, 2).t1();
                }
            }
            if ((i2 & 128) != 0 && i3 != 2) {
                k.j(pVar).E();
            }
            if ((4194304 & i2) != 0 && i3 != 2) {
                f0 f0VarJ = k.j(pVar);
                b0 b0Var = f0.S;
                f0VarJ.V(false);
            }
            if ((i2 & 256) != 0 && (pVar instanceof p)) {
                if (i3 == 1) {
                    f0 f0VarJ2 = k.j(pVar);
                    f0VarJ2.d0(f0VarJ2.Q + 1);
                } else if (i3 == 2) {
                    f0 f0VarJ3 = k.j(pVar);
                    f0VarJ3.d0(f0VarJ3.Q - 1);
                }
                if (i3 != 2) {
                    f0 f0VarJ4 = k.j(pVar);
                    if (f0VarJ4.Q != 0 && !f0VarJ4.p() && !f0VarJ4.q() && !f0VarJ4.P) {
                        androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) i0.a(f0VarJ4);
                        androidx.work.impl.model.e eVar = uVar.W.f7880e;
                        eVar.getClass();
                        if (f0VarJ4.Q > 0) {
                            ((androidx.compose.runtime.collection.c) eVar.b).b(f0VarJ4);
                            f0VarJ4.P = true;
                        }
                        uVar.F(null);
                    }
                }
            }
            if ((i2 & 4) != 0 && (pVar instanceof o)) {
                k.f((o) pVar);
            }
            if ((i2 & 8) != 0 && (pVar instanceof x1)) {
                k.j(pVar).s = true;
            }
            if ((i2 & 64) != 0 && (pVar instanceof r1)) {
                j0 j0Var = k.j((r1) pVar).H;
                j0Var.p.r = true;
                q0 q0Var = j0Var.q;
                if (q0Var != null) {
                    q0Var.O0();
                }
            }
            if ((i2 & Barcode.FORMAT_PDF417) != 0 && (pVar instanceof androidx.compose.ui.focus.q)) {
                androidx.compose.ui.focus.q qVar = (androidx.compose.ui.focus.q) pVar;
                e.g();
                qVar.e0(e.f7790a);
                if (e.f()) {
                    androidx.compose.ui.focus.e0.d(qVar);
                }
            }
            if ((i2 & 4096) != 0 && (pVar instanceof androidx.compose.ui.focus.f)) {
                androidx.compose.ui.focus.f fVar = (androidx.compose.ui.focus.f) pVar;
                androidx.compose.ui.focus.h hVar = ((androidx.compose.ui.focus.m) k.k(fVar).getFocusOwner()).f6965d;
                if (hVar.f6960d.a(fVar)) {
                    hVar.a();
                }
            }
            if ((i2 & 2097152) != 0 && (pVar instanceof androidx.compose.ui.input.indirect.c) && i3 == 2) {
                ((androidx.compose.ui.input.indirect.c) pVar).w0();
            }
        }
    }

    public static final void c(androidx.compose.ui.p pVar) {
        if (!pVar.n) {
            androidx.compose.ui.internal.a.c("autoInvalidateUpdatedNode called on unattached node");
        }
        a(pVar, -1, 0);
    }

    public static final int d(androidx.compose.ui.o oVar) {
        int i2 = oVar instanceof androidx.compose.ui.layout.j0 ? 3 : 1;
        if (oVar instanceof androidx.compose.ui.draw.g) {
            i2 |= 4;
        }
        if (oVar instanceof androidx.compose.ui.semantics.q) {
            i2 |= 8;
        }
        if (oVar instanceof androidx.compose.ui.input.pointer.u) {
            i2 |= 16;
        }
        if (oVar instanceof androidx.compose.ui.layout.p1) {
            i2 |= 64;
        }
        return oVar instanceof androidx.compose.ui.relocation.a ? 524288 | i2 : i2;
    }

    public static final int e(androidx.compose.ui.p pVar) {
        int i2 = pVar.f7912c;
        if (i2 != 0) {
            return i2;
        }
        Class<?> cls = pVar.getClass();
        androidx.collection.h0 h0Var = f7815a;
        int iD = h0Var.d(cls);
        if (iD >= 0) {
            return h0Var.f2141c[iD];
        }
        int i3 = pVar instanceof w ? 3 : 1;
        if (pVar instanceof o) {
            i3 |= 4;
        }
        if (pVar instanceof x1) {
            i3 |= 8;
        }
        if (pVar instanceof t1) {
            i3 |= 16;
        }
        if (pVar instanceof androidx.compose.ui.modifier.d) {
            i3 |= 32;
        }
        if (pVar instanceof r1) {
            i3 |= 64;
        }
        if (pVar instanceof v) {
            i3 |= 4194432;
        } else if (pVar instanceof x0) {
            i3 |= 128;
        }
        if (pVar instanceof p) {
            i3 |= 256;
        }
        if (pVar instanceof androidx.compose.ui.layout.f) {
            i3 |= 512;
        }
        if (pVar instanceof androidx.compose.ui.focus.z) {
            i3 |= 1024;
        }
        if (pVar instanceof androidx.compose.ui.focus.q) {
            i3 |= Barcode.FORMAT_PDF417;
        }
        if (pVar instanceof androidx.compose.ui.focus.f) {
            i3 |= 4096;
        }
        if (pVar instanceof androidx.compose.ui.input.key.e) {
            i3 |= 8192;
        }
        if (pVar instanceof androidx.compose.ui.platform.o) {
            i3 |= 16384;
        }
        if (pVar instanceof h) {
            i3 |= MessageValidator.MAX_MESSAGE_LEN;
        }
        if (pVar instanceof b2) {
            i3 |= 262144;
        }
        if (pVar instanceof androidx.compose.ui.relocation.a) {
            i3 |= 524288;
        }
        if (pVar instanceof d2) {
            i3 |= 1048576;
        }
        if (pVar instanceof androidx.compose.ui.input.indirect.c) {
            i3 |= 2097152;
        }
        if (pVar instanceof androidx.compose.ui.layout.l) {
            i3 |= 8388608;
        }
        h0Var.h(i3, cls);
        return i3;
    }

    public static final int f(androidx.compose.ui.p pVar) {
        if (!(pVar instanceof j)) {
            return e(pVar);
        }
        j jVar = (j) pVar;
        int iF = jVar.o;
        for (androidx.compose.ui.p pVar2 = jVar.p; pVar2 != null; pVar2 = pVar2.f7915f) {
            iF |= f(pVar2);
        }
        return iF;
    }

    public static final boolean g(int i2) {
        return ((i2 & 128) != 0) | ((i2 & 4194304) != 0);
    }
}
