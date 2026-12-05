package in.swiggy.android.compose.search.result.overlays;

import android.view.View;
import androidx.compose.foundation.gestures.q1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37013a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f37014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f37015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f37016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f37017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y2 f37018g;

    public /* synthetic */ c(Function0 function0, Function0 function1, f fVar, androidx.compose.ui.q qVar, y2 y2Var, y2 y2Var2, int i2) {
        this.f37013a = i2;
        this.b = function0;
        this.f37014c = function1;
        this.f37015d = fVar;
        this.f37016e = qVar;
        this.f37017f = y2Var;
        this.f37018g = y2Var2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        f fVar;
        switch (this.f37013a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(-2016704581, new c(this.b, this.f37014c, this.f37015d, this.f37016e, this.f37017f, this.f37018g, 1), i0Var), i0Var, 48, 1);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var2.j0(-1022850693);
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    i0Var2.j0(1043118094);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var);
                    i0Var2.s(false);
                    d0Var.getClass();
                    float fV0 = dVar.v0(16.0f);
                    i0Var2.s(false);
                    View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                    h1 h1VarW = androidx.compose.runtime.t.w(this.b, i0Var2);
                    h1 h1VarW2 = androidx.compose.runtime.t.w(this.f37014c, i0Var2);
                    f fVar2 = this.f37015d;
                    h1 h1VarW3 = androidx.compose.runtime.t.w(Boolean.valueOf(fVar2.f37032a), i0Var2);
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.corner_radius_large));
                    androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
                    y2 y2Var = this.f37017f;
                    boolean zG = i0Var2.g(y2Var) | i0Var2.d(fV0);
                    y2 y2Var2 = this.f37018g;
                    boolean zG2 = zG | i0Var2.g(y2Var2);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG2 || objU == w0Var) {
                        objU = new q1(fV0, y2Var, y2Var2, 4);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(this.f37016e, (Function1) objU);
                    i0Var2.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var);
                    i0Var2.s(false);
                    d0Var2.getClass();
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.e(qVarH, 4.0f, fVarB, false, 0L, 0L, 24), in.swiggy.android.dls.compose.theme.a.w0, fVarB);
                    boolean zG3 = i0Var2.g(h1VarW3) | i0Var2.g(h1VarW2) | i0Var2.i(view) | i0Var2.g(h1VarW);
                    Object objU2 = i0Var2.U();
                    if (zG3 || objU2 == w0Var) {
                        objU2 = new d(h1VarW3, h1VarW2, view, h1VarW);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarD, view, (PointerInputEventHandler) objU2);
                    boolean zG4 = i0Var2.g(fVar2) | i0Var2.g(h1VarW3) | i0Var2.g(h1VarW2) | i0Var2.g(h1VarW);
                    Object objU3 = i0Var2.U();
                    if (zG4 || objU3 == w0Var) {
                        androidx.compose.animation.core.a aVar = new androidx.compose.animation.core.a(fVar2, h1VarW3, h1VarW2, h1VarW, 12);
                        fVar = fVar2;
                        i0Var2.t0(aVar);
                        objU3 = aVar;
                    } else {
                        fVar = fVar2;
                    }
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarA, (Function1) objU3), "back_to_top_layout"), 10.0f);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar3, i0Var2, 48);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_up_12dp, i0Var2, 0);
                    i0Var2.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var);
                    i0Var2.s(false);
                    d0Var3.getClass();
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarO = n2.o(nVar, 16.0f);
                    Object objU4 = i0Var2.U();
                    if (objU4 == w0Var) {
                        objU4 = new le(16);
                        i0Var2.t0(objU4);
                    }
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU4), "crouton_image");
                    in.swiggy.android.dls.imageloading.a aVar2 = fVar.f37034d;
                    if (aVar2 == null || StringsKt.T(fVar.f37033c)) {
                        i0Var2.j0(-1830929823);
                        androidx.compose.foundation.p.a(cVarA0, null, qVarJ, null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(-1831342123);
                        in.swiggy.android.dls.compose.imagecard.g.b(fVar.f37033c, aVar2, qVarJ, cVarA0, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 1798144, 16256);
                        i0Var2 = i0Var2;
                        i0Var2.s(false);
                    }
                    n1.a(i0Var2, n2.s(nVar, 6.0f));
                    androidx.compose.runtime.i0 i0Var3 = i0Var2;
                    com.facebook.internal.x.g(fVar.b, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, in.swiggy.android.widget.compose.kit.e.j(nVar, EntityTileTextContainer.TITLE), 0, null, 0, true, null, false, null, null, null, i0Var3, 12583344, 0, 8048);
                    i0Var3.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
