package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.m1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.text.b1;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.composer.feature.referral.data.d1;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38408a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38411e;

    public /* synthetic */ g(in.swiggy.android.composer.feature.referral.data.w wVar, Function0 function0, float f2, androidx.compose.ui.q qVar, int i2) {
        this.f38408a = 1;
        this.f38410d = wVar;
        this.b = function0;
        this.f38409c = f2;
        this.f38411e = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38408a;
        Object obj3 = this.b;
        Object obj4 = this.f38411e;
        Object obj5 = this.f38410d;
        switch (i2) {
            case 0:
                d1 d1Var = (d1) obj5;
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj4;
                Function0 function0 = (Function0) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.compose.search.result.overlays.x(24);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU), "error_view");
                    long j2 = androidx.compose.ui.graphics.a0.f7009e;
                    androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarD, j2, u0Var);
                    boolean zI = i0Var.i(d1Var) | i0Var.d(16.0f);
                    float f2 = this.f38409c;
                    boolean zD = zI | i0Var.d(f2);
                    Object objU2 = i0Var.U();
                    if (zD || objU2 == w0Var) {
                        objU2 = new i(d1Var, f2);
                        i0Var.t0(objU2);
                    }
                    z0 z0Var = (z0) objU2;
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                    n1.a(i0Var, androidx.compose.foundation.p.d(nVar, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.v3_error_color), u0Var).then(n2.f3607c));
                    in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                        in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                    }
                    IconColor iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    androidx.compose.ui.q qVarD4 = in.swiggy.android.composer.utils.a.d(nVar, "error_back_icon");
                    boolean zG = i0Var.g(function0);
                    Object objU3 = i0Var.U();
                    if (zG || objU3 == w0Var) {
                        objU3 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(5, function0);
                        i0Var.t0(objU3);
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "", androidx.compose.foundation.p.i(qVarD4, lVar, null, false, null, null, (Function0) objU3, 28), iconColor, false, i0Var, 3120, 16);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(d1Var.f38188c, i0Var, 0), "", n2.e(androidx.compose.foundation.layout.c.a(1.0f, in.swiggy.android.composer.utils.a.d(nVar, "error_image"), false), 1.0f), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    String str = d1Var.f38187a;
                    if (str == null) {
                        i0Var.j0(-1783378383);
                    } else {
                        i0Var.j0(-1783378382);
                        androidx.compose.ui.q qVarD5 = in.swiggy.android.composer.utils.a.d(nVar, "error_title");
                        i0Var.j0(1043118094);
                        z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
                        i0Var.s(false);
                        d0Var.getClass();
                        in.swiggy.android.commons.utils.c.p(str, androidx.compose.ui.layout.f0.g(n2.e(androidx.compose.foundation.layout.k.o(qVarD5, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f), EntityTileTextContainer.TITLE), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, com.swiggy.lynx.b.black80), in.swiggy.android.composer.common.g.l(i0Var, 19), null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().b, false, i0Var, 0, 0, 196080);
                    }
                    i0Var.s(false);
                    String str2 = d1Var.b;
                    if (str2 == null) {
                        i0Var.j0(-1782622882);
                    } else {
                        i0Var.j0(-1782622881);
                        androidx.compose.ui.q qVarD6 = in.swiggy.android.composer.utils.a.d(nVar, AuthorizationResponseParser.ERROR_DESCRIPTION);
                        i0Var.j0(1043118094);
                        z2 z2Var2 = in.swiggy.android.dls.compose.theme.e0.f44707a;
                        in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var2), 1043118094, z2Var2);
                        i0Var.s(false);
                        d0Var2.getClass();
                        in.swiggy.android.commons.utils.c.p(str2, androidx.compose.ui.layout.f0.g(n2.e(androidx.compose.foundation.layout.k.o(qVarD6, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f), "subtitle"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, com.swiggy.lynx.b.black80), in.swiggy.android.composer.common.g.l(i0Var, 15), null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().f1365c, false, i0Var, 0, 0, 196080);
                    }
                    i0Var.s(false);
                    Function0 function2 = d1Var.f38191f;
                    if (function2 == null) {
                        i0Var.j0(-1781821842);
                    } else {
                        i0Var.j0(-1781821841);
                        String str3 = d1Var.f38190e;
                        if (str3 == null) {
                            i0Var.j0(879866663);
                        } else {
                            i0Var.j0(879866664);
                            androidx.compose.runtime.j.a(m1.b.a(Boolean.FALSE), androidx.compose.runtime.internal.g.d(-1753514193, new in.swiggy.android.accounts.components.ui.header.h(str3, function2), i0Var), i0Var, 56);
                        }
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                e.f((in.swiggy.android.composer.feature.referral.data.w) obj5, (Function0) obj3, this.f38409c, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                c.m((in.swiggy.android.composer.feature.referral.data.g0) obj5, this.f38409c, (Function0) obj3, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                org.slf4j.helpers.g.a((in.swiggy.dls.componentkit.orderitemcard.models.c) obj5, this.f38409c, (androidx.compose.ui.q) obj4, (ThemeType) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.transition.o.c((in.swiggy.dls.componentkit.orderitemcard.models.e) obj5, this.f38409c, (androidx.compose.ui.q) obj4, (Haptic) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(in.swiggy.android.composer.feature.referral.data.g0 g0Var, float f2, Function0 function0, androidx.compose.ui.q qVar, int i2) {
        this.f38408a = 2;
        this.f38410d = g0Var;
        this.f38409c = f2;
        this.b = function0;
        this.f38411e = qVar;
    }

    public /* synthetic */ g(d1 d1Var, float f2, androidx.compose.foundation.interaction.l lVar, Function0 function0) {
        this.f38408a = 0;
        this.f38410d = d1Var;
        this.f38409c = f2;
        this.f38411e = lVar;
        this.b = function0;
    }

    public /* synthetic */ g(in.swiggy.dls.componentkit.orderitemcard.models.g gVar, float f2, androidx.compose.ui.q qVar, Enum r4, int i2, int i3) {
        this.f38408a = i3;
        this.f38410d = gVar;
        this.f38409c = f2;
        this.f38411e = qVar;
        this.b = r4;
    }
}
