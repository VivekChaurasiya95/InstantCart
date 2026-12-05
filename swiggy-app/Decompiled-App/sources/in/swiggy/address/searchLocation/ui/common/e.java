package in.swiggy.address.searchLocation.ui.common;

import androidx.compose.animation.core.d1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.n;
import in.swiggy.android.compose.search.core.z0;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.compose.search.screen.g0;
import in.swiggy.android.search.query.compose.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28722a = 1;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f28724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f28725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f28727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f28728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f28729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f28730j;

    public /* synthetic */ e(z0 z0Var, q qVar, in.swiggy.android.compose.search.screen.g gVar, Function1 function1, r rVar, Function1 function2, boolean z, boolean z2, boolean z3) {
        this.f28726f = z0Var;
        this.f28727g = qVar;
        this.f28728h = gVar;
        this.b = function1;
        this.f28729i = rVar;
        this.f28730j = function2;
        this.f28723c = z;
        this.f28724d = z2;
        this.f28725e = z3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28722a;
        Object obj3 = this.f28730j;
        Object obj4 = this.f28729i;
        Object obj5 = this.f28728h;
        Object obj6 = this.f28727g;
        Object obj7 = this.f28726f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                h.b((String) obj7, (Function0) obj5, this.b, (androidx.compose.ui.q) obj4, (String) obj6, this.f28723c, (d0) obj3, this.f28724d, this.f28725e, (m) obj, j.t(1));
                break;
            default:
                z0 z0Var = (z0) obj7;
                q qVar = (q) obj6;
                in.swiggy.android.compose.search.screen.g gVar = (in.swiggy.android.compose.search.screen.g) obj5;
                r rVar = (r) obj4;
                Function1 function1 = (Function1) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    n nVar = n.b;
                    androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    z0Var.getClass();
                    String str = z0Var.f36156a;
                    in.swiggy.android.search.query.compose.r rVar2 = new in.swiggy.android.search.query.compose.r(str, z0Var.f36158d, z0Var.f36159e, z0Var.f36160f, q.a(qVar, null, qVar.f63473d || str.length() > 0, z0Var.f36161g, 7));
                    androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
                    boolean zI = i0Var.i(gVar);
                    Function1 function2 = this.b;
                    boolean zG = zI | i0Var.g(function2);
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new l0(13, gVar, function2);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarB = j1.b(qVarE2, (Function1) objU);
                    boolean zG2 = i0Var.g(function1);
                    Object objU2 = i0Var.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new d1(23, function1);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.search.query.compose.a.b(rVar2, rVar, (Function1) objU2, qVarB, this.f28723c, i0Var, 0);
                    if (this.f28724d || this.f28725e) {
                        i0Var.j0(849669440);
                        g0.a(androidx.compose.ui.draw.n.a(w.f3660a.b(nVar), androidx.compose.foundation.shape.g.b(12.0f)), i0Var, 0);
                    } else {
                        i0Var.j0(839883360);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(String str, Function0 function0, Function1 function1, androidx.compose.ui.q qVar, String str2, boolean z, d0 d0Var, boolean z2, boolean z3, int i2) {
        this.f28726f = str;
        this.f28728h = function0;
        this.b = function1;
        this.f28729i = qVar;
        this.f28727g = str2;
        this.f28723c = z;
        this.f28730j = d0Var;
        this.f28724d = z2;
        this.f28725e = z3;
    }
}
