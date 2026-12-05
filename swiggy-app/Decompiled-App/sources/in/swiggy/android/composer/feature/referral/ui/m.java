package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.z2;
import in.swiggy.android.composer.feature.referral.data.a1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38463a = 0;
    public final /* synthetic */ in.swiggy.android.composer.feature.referral.data.b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f38464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f38465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f38466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f38467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f38468g;

    public /* synthetic */ m(in.swiggy.android.composer.feature.referral.data.b0 b0Var, Function1 function1, Function0 function0, h1 h1Var, Function2 function2, Function1 function3) {
        this.b = b0Var;
        this.f38465d = function1;
        this.f38466e = function0;
        this.f38467f = h1Var;
        this.f38464c = function2;
        this.f38468g = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jW1;
        switch (this.f38463a) {
            case 0:
                in.swiggy.android.composer.feature.referral.data.b0 b0Var = this.b;
                in.swiggy.android.composer.feature.referral.data.p pVar = b0Var.f38152c;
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
                    in.swiggy.android.composer.feature.referral.data.w0 w0Var = b0Var.f38154e;
                    a1 a1Var = b0Var.f38153d;
                    Function1 function1 = this.f38465d;
                    Function0 function2 = this.f38466e;
                    if (pVar == null) {
                        i0Var.j0(1226892997);
                    } else {
                        i0Var.j0(1226892998);
                        e.D(b0Var, function1, function2, this.f38467f, i0Var, 0);
                    }
                    i0Var.s(false);
                    if (a1Var == null) {
                        i0Var.j0(1227067062);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1227067063);
                        e.G(a1Var, w0Var != null, function1, function2, i0Var, 0);
                        i0Var.s(false);
                    }
                    boolean z = pVar == null && a1Var == null;
                    if (z) {
                        i0Var.j0(1227352666);
                        e.l(b0Var.f38151a, b0Var.b, i0Var, 0);
                    } else {
                        i0Var.j0(1223450448);
                    }
                    i0Var.s(false);
                    if (z) {
                        i0Var.j0(-1484421536);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jW1 = wVar.m1();
                    } else {
                        i0Var.j0(-1484420295);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jW1 = wVar2.w1();
                    }
                    i0Var.s(false);
                    long j2 = jW1;
                    if (w0Var == 0) {
                        i0Var.j0(1227665300);
                    } else {
                        i0Var.j0(1227665301);
                        i0Var.j0(1043118094);
                        z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
                        i0Var.s(false);
                        d0Var.getClass();
                        e.d(n2.e(androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 16.0f, 2), 1.0f), !z, j2, i0Var, 0, 0);
                        e.n(w0Var, this.f38464c, this.f38468g, i0Var, 0);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                e.i(this.b, this.f38464c, this.f38465d, this.f38466e, this.f38467f, this.f38468g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(in.swiggy.android.composer.feature.referral.data.b0 b0Var, Function2 function2, Function1 function1, Function0 function0, h1 h1Var, Function1 function3, int i2) {
        this.b = b0Var;
        this.f38464c = function2;
        this.f38465d = function1;
        this.f38466e = function0;
        this.f38467f = h1Var;
        this.f38468g = function3;
    }
}
