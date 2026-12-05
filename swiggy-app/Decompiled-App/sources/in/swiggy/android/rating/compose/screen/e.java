package in.swiggy.android.rating.compose.screen;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.composer.feature.referral.ui.m0;
import in.swiggy.android.dls.compose.theme.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f62378a = i0.b(422063167);
    public static final long b = i0.c(4293980405L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f62379c = 800.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f62380d = 16.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f62381e = 20.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f62382f = 152.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f62383g = 20.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f62384h = 1.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f62385i = 20.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f62386j = 16.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f62387k = 20.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f62388l = 30.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f62389m = 20.0f;
    public static final float n = 8.0f;
    public static final float o = 158.0f;
    public static final float p = 18.0f;
    public static final float q = 236.0f;
    public static final float r = 40.0f;
    public static final float s = 12.0f;
    public static final float t = 180.0f;
    public static final float u = 25.0f;
    public static final float v = 20.0f;

    public static final void a(q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-65805220);
        int i3 = i2 | 6;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            k0 k0Var = n2.f3607c;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(k0Var, wVar.Q1(), i0.b);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.perfkit.jankstats.i(24);
                i0Var.t0(objU);
            }
            z2.a(r.a(qVarD, (Function1) objU), null, false, a.f62375a, i0Var, 3072, 6);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 7);
        }
    }

    public static final void b(float f2, float f3, q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(313225900);
        int i3 = i2 | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            qVar = androidx.compose.ui.n.b;
            q qVarG = n2.g(n2.s(qVar, f2), f3);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.l1(), androidx.compose.foundation.shape.g.b(n)), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m0(f2, f3, i2, qVar);
        }
    }

    public static final void c(float f2, int i2, androidx.compose.runtime.m mVar, q qVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1869535393);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(f62383g);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar, 1.0f), f62382f), fVarB);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(qVarA, wVar.Q1(), i0.b), f62384h, b, fVarB), f2, f62385i);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            b(o, p, null, i0Var, 54);
            n1.a(i0Var, n2.g(nVar, s));
            b(q, r, null, i0Var, 54);
            n1.a(i0Var, n2.g(nVar, v));
            b(t, u, null, i0Var, 54);
            i0Var.s(true);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.i(f2, qVar, i2, 1);
        }
    }
}
