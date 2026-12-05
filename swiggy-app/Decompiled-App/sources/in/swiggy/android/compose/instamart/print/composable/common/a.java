package in.swiggy.android.compose.instamart.print.composable.common;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33526a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f33529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f33530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f33531g;

    public /* synthetic */ a(String str, String str2, String str3, String str4, Function0 function0, Function0 function1, int i2) {
        this.f33526a = i2;
        this.b = str;
        this.f33527c = str2;
        this.f33528d = str3;
        this.f33529e = str4;
        this.f33530f = function0;
        this.f33531g = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        switch (this.f33526a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.commonsui.view.illustration.g(23);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.window.c.a((Function0) objU, new androidx.compose.ui.window.m(4, false, false), androidx.compose.runtime.internal.g.d(-347362614, new a(this.b, this.f33527c, this.f33528d, this.f33529e, this.f33530f, this.f33531g, 1), i0Var), i0Var, 438, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    n nVar = n.b;
                    q qVarE = n2.e(nVar, 1.0f);
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    q qVarK = androidx.compose.foundation.layout.k.k(p.d(qVarE, wVar.Q1(), androidx.compose.foundation.shape.g.b(16.0f)), 16.0f);
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6890m, i0Var2, 54);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
                    x.g(this.b, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, null, null, i0Var2, 432, 0, 8152);
                    x.g(this.f33527c, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, null, null, i0Var2, 3504, 0, 8144);
                    String str = this.f33528d;
                    String str2 = this.f33529e;
                    Function0 function6 = this.f33530f;
                    in.swiggy.android.dls.compose.superbutton.k kVar = in.swiggy.android.dls.compose.superbutton.k.b;
                    if (str == null) {
                        i0Var2.j0(2146269801);
                        in.swiggy.android.instamart_widgets.di.b.i(o.x(str2, kVar, function6), androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, null, null, i0Var2, 48, 60);
                        i0Var2.s(false);
                        z = true;
                    } else {
                        i0Var2.j0(2146731980);
                        q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var2, 6);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                        androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
                        in.swiggy.android.instamart_widgets.di.b.i(o.x(str, in.swiggy.android.dls.compose.superbutton.l.b, this.f33531g), j2.a(nVar, 1.0f), null, null, null, null, i0Var2, 0, 60);
                        in.swiggy.android.instamart_widgets.di.b.i(o.x(str2, kVar, function6), j2.a(nVar, 1.0f), null, null, null, null, i0Var2, 0, 60);
                        z = true;
                        i0Var2.s(true);
                        i0Var2.s(false);
                    }
                    i0Var2.s(z);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
