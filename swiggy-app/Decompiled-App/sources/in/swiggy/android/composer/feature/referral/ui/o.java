package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.layout.n2;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.e1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38478a = 0;
    public final /* synthetic */ in.swiggy.android.composer.feature.referral.data.c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f38480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f38481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f38482f;

    public /* synthetic */ o(in.swiggy.android.composer.feature.referral.data.c0 c0Var, Function1 function1, Function0 function0, Function0 function2, Function2 function3) {
        this.b = c0Var;
        this.f38479c = function1;
        this.f38481e = function0;
        this.f38482f = function2;
        this.f38480d = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38478a) {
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
                    in.swiggy.android.composer.feature.referral.data.c0 c0Var = this.b;
                    ArrayList arrayList = c0Var.f38161a;
                    String str = c0Var.b;
                    a1 a1Var = c0Var.f38162c;
                    a1 a1Var2 = a1Var == null ? new a1(new ArrayList(), null, null, null, null, null, null, null, null, 126) : a1Var;
                    Function1 function1 = this.f38479c;
                    c.c(arrayList, str, a1Var2, function1, i0Var, 0);
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var.getClass();
                    androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 1.0f);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    e.d(qVarE, false, wVar.m1(), i0Var, 48, 0);
                    e1 e1Var = c0Var.f38163d;
                    if (e1Var == null) {
                        i0Var.j0(-1109940856);
                    } else {
                        i0Var.j0(-1109940855);
                        boolean zE = Intrinsics.e(e1Var.f38208k.getValue(), in.swiggy.android.composer.feature.referral.data.h.f38225a);
                        Function0 function2 = this.f38481e;
                        if (zE) {
                            i0Var.j0(-2025747705);
                            c.o(null, e1Var.f38200c.b, function2, c0Var.f38164e, c0Var.f38165f, i0Var, 0);
                            i0Var = i0Var;
                        } else {
                            i0Var.j0(-2029404558);
                        }
                        i0Var.s(false);
                        androidx.compose.runtime.i0 i0Var2 = i0Var;
                        e.c(e1Var.f38208k, e1Var, this.f38482f, this.f38480d, function1, function2, i0Var2, 0);
                        i0Var = i0Var2;
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                c.d(this.b, this.f38479c, this.f38480d, this.f38481e, this.f38482f, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ o(in.swiggy.android.composer.feature.referral.data.c0 c0Var, Function1 function1, Function2 function2, Function0 function0, Function0 function3, int i2) {
        this.b = c0Var;
        this.f38479c = function1;
        this.f38480d = function2;
        this.f38481e = function0;
        this.f38482f = function3;
    }
}
