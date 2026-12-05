package in.swiggy.address.formV2.ui;

import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28190a = 0;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28194f;

    public /* synthetic */ c(in.swiggy.address.formV2.statemanagers.c cVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4) {
        this.f28191c = cVar;
        this.b = function1;
        this.f28192d = function2;
        this.f28193e = function3;
        this.f28194f = function4;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f28190a;
        Object obj4 = this.f28194f;
        Object obj5 = this.f28193e;
        Object obj6 = this.f28192d;
        Object obj7 = this.f28191c;
        switch (i2) {
            case 0:
                in.swiggy.address.formV2.statemanagers.c cVar = (in.swiggy.address.formV2.statemanagers.c) obj7;
                Function1 function1 = (Function1) obj6;
                Function1 function2 = (Function1) obj5;
                Function1 function3 = (Function1) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    h.b(null, cVar, this.b, function1, function2, function3, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                Function0 function0 = (Function0) obj7;
                y2 y2Var = (y2) obj6;
                ThemeType themeType = (ThemeType) obj5;
                in.swiggy.android.composer.feature.deliveryInstructions.data.f fVar = (in.swiggy.android.composer.feature.deliveryInstructions.data.f) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_cross, i0Var2, 0);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.delivery_instructions_close_button_content_description);
                    String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.action_delivery_instructions_close_button);
                    boolean zG = i0Var2.g(function0);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new in.swiggy.android.accounts.components.ui.screen.d(27, function0);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.foundation.p.a(cVarA0, strA, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.k(nVar, false, strA2, null, null, (Function0) objU, 13), 16.0f, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, 4), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 8, 120);
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.compose.search.result.overlays.x(15);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(nVar, true, (Function1) objU2);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function4 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function4);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.title_delivery_instructions);
                    z2 z2Var = androidx.compose.material.d0.f5512a;
                    long jD = ((androidx.compose.material.c0) i0Var2.k(z2Var)).d();
                    z2 z2Var2 = s5.b;
                    in.swiggy.android.commons.utils.c.p(strA3, androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), jD, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var2.k(z2Var2)).f5925a, false, i0Var2, 48, 0, 196600);
                    in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.delivery_instruction_header_subtext), com.google.android.gms.ads.y.j(androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2), 0.6f), ((androidx.compose.material.c0) i0Var2.k(z2Var)).d(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var2.k(z2Var2)).b, false, i0Var2, 48, 0, 196600);
                    i0Var2.s(true);
                    in.swiggy.android.composer.feature.deliveryInstructions.data.d dVar = (in.swiggy.android.composer.feature.deliveryInstructions.data.d) y2Var.getValue();
                    if (dVar == null) {
                        i0Var2.j0(-1926903574);
                    } else {
                        i0Var2.j0(-1926903573);
                        in.swiggy.android.composer.feature.deliveryInstructions.ui.a.c(i0Var2, 0);
                        in.swiggy.android.composer.feature.deliveryInstructions.ui.a.b(dVar, themeType, this.b, i0Var2, 0);
                        if (fVar.f37870a) {
                            i0Var2.j0(198880410);
                            in.swiggy.android.composer.feature.deliveryInstructions.ui.a.e(fVar.b, themeType, i0Var2, 0);
                        } else {
                            i0Var2.j0(193716895);
                        }
                        i0Var2.s(false);
                        in.swiggy.android.composer.feature.deliveryInstructions.ui.a.c(i0Var2, 0);
                    }
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(Function0 function0, y2 y2Var, ThemeType themeType, Function1 function1, in.swiggy.android.composer.feature.deliveryInstructions.data.f fVar) {
        this.f28191c = function0;
        this.f28192d = y2Var;
        this.f28193e = themeType;
        this.b = function1;
        this.f28194f = fVar;
    }
}
