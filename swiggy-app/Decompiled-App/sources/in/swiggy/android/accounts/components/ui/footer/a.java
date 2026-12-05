package in.swiggy.android.accounts.components.ui.footer;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.h;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menu.header.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29428a = 1;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29429c;

    public /* synthetic */ a(String str, String str2) {
        this.b = str;
        this.f29429c = str2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f29428a;
        n nVar = n.b;
        switch (i2) {
            case 0:
                y yVar = (y) obj;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar).g(yVar) ? 4 : 2;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    float fD = yVar.d() - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i2 i2VarA = g2.a(k.f3591g, androidx.compose.ui.b.f6887j, i0Var, 54);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, nVar);
                    g.N0.getClass();
                    Function0 function0 = f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    Function2 function3 = f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                    Function1 function1 = f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function1);
                    Function2 function5 = f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                    q qVarS = n2.s(nVar, fD);
                    a0 a0VarA = z.a(new h(1.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = j.d(i0Var, qVarS);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                    i2 i2VarA2 = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD3 = j.d(i0Var, nVar);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                    i0Var.j0(-472698734);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_error_filled, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    i0Var.j0(1043118094);
                    d0 d0Var = (d0) i0Var.k(e0.f44707a);
                    i0Var.s(false);
                    d0Var.getClass();
                    n1.a(i0Var, n2.s(nVar, 4.0f));
                    i0Var.s(false);
                    String str = this.f29429c;
                    x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, s.l(nVar, str), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                    i0Var.s(true);
                    String str2 = this.b;
                    x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, s.l(nVar, str2), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                    i0Var.s(true);
                    i0Var.j0(-1343566446);
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                Function2 function6 = (Function2) obj;
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                function6.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar2).i(function6) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    q qVarE = n2.e(nVar, 1.0f);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6881d, false);
                    int iHashCode4 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                    q qVarD4 = j.d(i0Var2, qVarE);
                    g.N0.getClass();
                    Function0 function7 = f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function7);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM4, f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode4), f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD4, f.f7794d);
                    if (this.b.length() == 0) {
                        i0Var2.j0(-713365189);
                        x.g(this.f29429c, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
                    } else {
                        i0Var2.j0(-731553292);
                    }
                    i0Var2.s(false);
                    function6.invoke(i0Var2, Integer.valueOf(iIntValue2 & 14));
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(String str, String str2, Integer num) {
        this.b = str;
        this.f29429c = str2;
    }
}
