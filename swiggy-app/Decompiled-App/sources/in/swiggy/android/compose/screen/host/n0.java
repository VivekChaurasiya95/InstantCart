package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35299a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n0(Object obj, int i2) {
        this.f35299a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35299a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                p0 p0Var = (p0) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.n2.e(nVar2, 1.0f));
                    float f2 = o0.b;
                    androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, androidx.compose.foundation.layout.n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, o0.f35319c, 1, androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(qVarM, 4.0f, androidx.compose.foundation.shape.g.b(f2), false, 0L, 0L, 28), androidx.compose.foundation.shape.g.b(f2)), o0.f35318a, androidx.compose.ui.graphics.i0.b)));
                    androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    Integer num = p0Var.b;
                    i0Var.j0(917017546);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), null, androidx.compose.foundation.layout.n2.o(androidx.compose.foundation.layout.k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 20.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    i0Var.s(false);
                    com.facebook.internal.x.g(p0Var.f35354a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                r4 r4Var = (r4) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(nVar, r4Var.b.size());
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarL);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    r4Var.f35498a.a(i0Var2, 0);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                in.swiggy.android.floatingcta.g gVar = (in.swiggy.android.floatingcta.g) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.z2.k(nVar);
                    Set set = in.swiggy.android.floatingcta.g.I;
                    in.swiggy.android.floatingcta.ui.d.a(gVar, qVarK, i0Var3, 8, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((l6) obj3).a((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                g2 g2Var = (g2) obj3;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ((l6) g2Var.f34949a).a(i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                e9.g((n9) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                e9.f((m9) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                pb pbVar = (pb) obj3;
                String str = (String) obj;
                str.getClass();
                ((String) obj2).getClass();
                if (!StringsKt.T(str)) {
                    String strI = kotlin.text.b0.I(50, str);
                    pbVar.R3();
                    kotlinx.coroutines.flow.q0 q0Var = pbVar.i2;
                    q0Var.l(null, vf.a((vf) q0Var.getValue(), true, strI, null, false, true, of.f35350a, 12));
                    pbVar.S3();
                    pbVar.q3 = s0.F();
                    pbVar.r3 = MenuSearchInputSource.Voice;
                    pbVar.W2 = false;
                    pbVar.s4(true);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n0(Object obj, int i2, int i3) {
        this.f35299a = i3;
        this.b = obj;
    }
}
