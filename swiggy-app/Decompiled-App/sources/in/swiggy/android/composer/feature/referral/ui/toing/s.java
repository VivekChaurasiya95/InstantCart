package in.swiggy.android.composer.feature.referral.ui.toing;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import app.rive.RiveInitializationException;
import in.swiggy.android.composer.feature.referral.data.b0;
import in.swiggy.android.composer.feature.referral.data.c0;
import in.swiggy.android.composer.feature.referral.data.c1;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.composer.feature.referral.data.t0;
import in.swiggy.android.composer.feature.referral.data.u0;
import in.swiggy.android.composer.feature.referral.data.v0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.referral.k0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f38699a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f38700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f38701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f38702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f38703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f38704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f38705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function2 f38706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function0 f38707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f38708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function1 f38709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Function1 f38710m;

    public s(List list, float f2, Function0 function0, Function0 function1, Function0 function2, h1 h1Var, Function1 function3, Function0 function4, Function2 function5, Function0 function6, Function1 function7, Function1 function8, Function1 function9) {
        this.f38699a = list;
        this.b = f2;
        this.f38700c = function0;
        this.f38701d = function1;
        this.f38702e = function2;
        this.f38703f = h1Var;
        this.f38704g = function3;
        this.f38705h = function4;
        this.f38706i = function5;
        this.f38707j = function6;
        this.f38708k = function7;
        this.f38709l = function8;
        this.f38710m = function9;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws RiveInitializationException {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            Object obj5 = this.f38699a.get(iIntValue);
            i0Var.j0(657940355);
            if (obj5 instanceof u0) {
                i0Var.j0(657910594);
                String str = ((u0) obj5).f38284a;
                float f2 = this.b;
                b.f(null, f2, f2, str, this.f38700c, this.f38701d, this.f38702e, null, i0Var, 0);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                boolean z = obj5 instanceof t0;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                if (z) {
                    i0Var.j0(658525851);
                    i0Var.j0(1043118094);
                    z2 z2Var = e0.f44707a;
                    d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
                    i0Var.s(false);
                    d0Var.getClass();
                    a.a(n2.e(androidx.compose.foundation.layout.k.n(nVar, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f), 1.0f), (t0) obj5, i0Var, 0);
                    i0Var.s(false);
                } else if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.u) {
                    i0Var.j0(659161847);
                    i0Var.j0(1043118094);
                    d0 d0Var2 = (d0) i0Var.k(e0.f44707a);
                    i0Var.s(false);
                    d0Var2.getClass();
                    b.b(n2.e(androidx.compose.foundation.layout.k.n(nVar, 46.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 46.0f, 24.0f), 1.0f), (in.swiggy.android.composer.feature.referral.data.u) obj5, i0Var, 0);
                    i0Var.s(false);
                } else {
                    boolean z2 = obj5 instanceof c1;
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (z2) {
                        i0Var.j0(659772144);
                        c1 c1Var = (c1) obj5;
                        this.f38703f.setValue(Boolean.valueOf(c1Var.f38175h));
                        boolean z3 = c1Var.f38175h;
                        Function0 function0 = this.f38702e;
                        boolean zG = i0Var.g(function0);
                        Object objU = i0Var.U();
                        if (zG || objU == w0Var) {
                            objU = new q(function0);
                            i0Var.t0(objU);
                        }
                        in.swiggy.android.composer.feature.referral.ui.pop.m.s(c1Var, this.b, this.f38700c, z3, this.f38701d, (Function0) objU, null, i0Var, 0);
                        i0Var = i0Var;
                        i0Var.s(false);
                    } else {
                        boolean z4 = obj5 instanceof b0;
                        Function1 function1 = this.f38704g;
                        if (z4) {
                            i0Var.j0(660443139);
                            in.swiggy.android.composer.feature.referral.ui.pop.o.e((b0) obj5, function1, this.f38705h, i0Var, 0);
                            i0Var.s(false);
                        } else if (obj5 instanceof c0) {
                            i0Var.j0(660815821);
                            in.swiggy.android.composer.feature.referral.ui.pop.m.r((c0) obj5, this.f38704g, this.f38706i, this.f38707j, this.f38708k, i0Var, 0);
                            i0Var.s(false);
                        } else if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.v) {
                            i0Var.j0(661256331);
                            in.swiggy.android.composer.feature.referral.ui.pop.o.f(this.f38700c, (in.swiggy.android.composer.feature.referral.data.v) obj5, this.f38709l, this.b, this.f38710m, i0Var, 0);
                            i0Var.s(false);
                        } else if (obj5 instanceof v0) {
                            i0Var.j0(1822458559);
                            in.swiggy.android.composer.feature.referral.ui.pop.m.k((v0) obj5, i0Var, 0);
                            i0Var.s(false);
                        } else if (obj5 instanceof h0) {
                            i0Var.j0(1822463201);
                            h0 h0Var = (h0) obj5;
                            boolean zG2 = i0Var.g(function1);
                            Object objU2 = i0Var.U();
                            if (zG2 || objU2 == w0Var) {
                                objU2 = new r(0, function1);
                                i0Var.t0(objU2);
                            }
                            l.a(h0Var, (Function1) objU2, i0Var, 0);
                            i0Var.s(false);
                        } else {
                            if (obj5 instanceof in.swiggy.android.composer.feature.referral.data.i0) {
                                i0Var.j0(1822467987);
                                in.swiggy.android.composer.feature.referral.data.i0 i0Var2 = (in.swiggy.android.composer.feature.referral.data.i0) obj5;
                                k0 k0Var = i0Var2.f38239d;
                                boolean zG3 = i0Var.g(function1);
                                Object objU3 = i0Var.U();
                                if (zG3 || objU3 == w0Var) {
                                    objU3 = new r(1, function1);
                                    i0Var.t0(objU3);
                                }
                                l.b(i0Var2, k0Var, (Function1) objU3, i0Var, 0);
                            } else {
                                i0Var.j0(653511973);
                            }
                            i0Var.s(false);
                        }
                    }
                }
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
