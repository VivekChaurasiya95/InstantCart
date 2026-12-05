package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.e1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38485a = 0;
    public final /* synthetic */ in.swiggy.android.composer.feature.referral.data.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f38487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f38488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f38489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f38490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f38491h;

    public /* synthetic */ p(in.swiggy.android.composer.feature.referral.data.d0 d0Var, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Function2 function4, Function1 function5) {
        this.b = d0Var;
        this.f38486c = function1;
        this.f38489f = function0;
        this.f38490g = function2;
        this.f38487d = function3;
        this.f38488e = function4;
        this.f38491h = function5;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x018d  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38485a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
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
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.composer.feature.referral.data.d0 d0Var = this.b;
                    ArrayList arrayList = d0Var.f38180a;
                    e1 e1Var = d0Var.f38183e;
                    e1 e1Var2 = d0Var.f38182d;
                    String str = d0Var.b;
                    a1 a1Var = d0Var.f38181c;
                    if (a1Var == null) {
                        a1Var = new a1(new ArrayList(), null, null, null, null, null, null, null, null, 126);
                    }
                    Function1 function1 = this.f38486c;
                    c.c(arrayList, str, a1Var, function1, i0Var, 0);
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var2.getClass();
                    androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 1.0f);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    e.d(qVarE, false, wVar.m1(), i0Var, 48, 0);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    q0 q0Var = q0.f38580a;
                    if (objU == w0Var) {
                        objU = androidx.compose.runtime.t.p(q0Var);
                        i0Var.t0(objU);
                    }
                    h1 h1Var = (h1) objU;
                    e.J(h1Var, e1Var2 != null ? e1Var2.b : null, e1Var != null ? e1Var.b : null, e1Var2 != null ? e1Var2.o : null, e1Var != null ? e1Var.q : null, "referral-landing", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 196614, 192);
                    androidx.compose.runtime.i0 i0Var2 = i0Var;
                    h1 h1Var2 = e1Var2 != null ? e1Var2.f38208k : null;
                    boolean zE = Intrinsics.e(h1Var.getValue(), q0Var);
                    Function0 function2 = this.f38489f;
                    if (zE) {
                        if (Intrinsics.e(h1Var2 != null ? (in.swiggy.android.composer.feature.referral.data.j) h1Var2.getValue() : null, in.swiggy.android.composer.feature.referral.data.h.f38225a)) {
                            i0Var2.j0(-734020345);
                            c.o(null, e1Var2.f38200c.b, function2, d0Var.f38184f, d0Var.f38185g, i0Var2, 0);
                            i0Var2 = i0Var2;
                        } else {
                            i0Var2.j0(-738692417);
                        }
                    } else {
                        i0Var2.j0(-738692417);
                    }
                    i0Var2.s(false);
                    s0 s0Var = (s0) h1Var.getValue();
                    if (s0Var instanceof q0) {
                        i0Var2.j0(-733522082);
                        if (e1Var2 == null) {
                            i0Var2.j0(-733522083);
                        } else {
                            i0Var2.j0(-733522082);
                            e.c(e1Var2.f38208k, e1Var2, this.f38490g, this.f38487d, function1, function2, i0Var2, 0);
                        }
                        i0Var2.s(false);
                        i0Var2.s(false);
                    } else {
                        if (!(s0Var instanceof r0)) {
                            throw defpackage.w.y(-1409138140, i0Var2, false);
                        }
                        i0Var2.j0(-732944397);
                        if (e1Var == null) {
                            i0Var2.j0(-732944398);
                        } else {
                            i0Var2.j0(-732944397);
                            e.u(d0Var.f38183e, this.f38488e, this.f38491h, "referral-landing", false, e1Var.f38210m, i0Var2, 3072, 16);
                        }
                        i0Var2.s(false);
                        i0Var2.s(false);
                    }
                    i0Var2.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                e.j(this.b, this.f38486c, this.f38487d, this.f38488e, this.f38489f, this.f38490g, this.f38491h, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ p(in.swiggy.android.composer.feature.referral.data.d0 d0Var, Function1 function1, Function2 function2, Function2 function3, Function0 function0, Function0 function4, Function1 function5, int i2) {
        this.b = d0Var;
        this.f38486c = function1;
        this.f38487d = function2;
        this.f38488e = function3;
        this.f38489f = function0;
        this.f38490g = function4;
        this.f38491h = function5;
    }
}
