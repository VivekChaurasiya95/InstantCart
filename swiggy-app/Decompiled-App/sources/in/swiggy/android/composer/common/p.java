package in.swiggy.android.composer.common;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.material.t2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.text.b1;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37731a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f37732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f37733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f37735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f37736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f37737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f37738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f37739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y2 f37740k;

    public /* synthetic */ p(int i2, y2 y2Var, y2 y2Var2, String str, String str2, y2 y2Var3, String str3, Function0 function0, String str4, Function0 function1) {
        this.b = i2;
        this.f37732c = y2Var;
        this.f37733d = y2Var2;
        this.f37734e = str;
        this.f37735f = str2;
        this.f37740k = y2Var3;
        this.f37737h = str3;
        this.f37736g = function0;
        this.f37739j = str4;
        this.f37738i = function1;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:63:0x0504  */
    /* JADX WARN: Code duplicated, block: B:64:0x0508  */
    /* JADX WARN: Code duplicated, block: B:67:0x053b  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        Boolean bool;
        boolean zBooleanValue;
        boolean z4;
        switch (this.f37731a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(this.b, i0Var, 0);
                    float fIntValue = ((Number) this.f37732c.getValue()).intValue();
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.ui.layout.f0.g(n2.g(n2.s(nVar, fIntValue), ((Number) this.f37733d.getValue()).intValue()), CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    androidx.compose.ui.q qVarG = androidx.compose.ui.layout.f0.g(nVar, "illustration_title");
                    long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape80);
                    z2 z2Var = s5.b;
                    b1 b1VarK = g.k(b1.b(((r5) i0Var.k(z2Var)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(14), null, null, 0L, 0, 0L, null, null, 16777213), i0Var);
                    Locale locale = Locale.ROOT;
                    String upperCase = this.f37734e.toUpperCase(locale);
                    upperCase.getClass();
                    in.swiggy.android.commons.utils.c.p(upperCase, qVarG, jN, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 2, false, 2, 0, null, b1VarK, false, i0Var, 48, 3120, 185848);
                    in.swiggy.android.commons.utils.c.p(this.f37735f, androidx.compose.ui.layout.f0.g(nVar, "illustration_description"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape40), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 2, false, 4, 0, null, g.k(b1.b(((r5) i0Var.k(z2Var)).f5927d, 0L, com.google.android.gms.dynamite.f.o0(12), null, null, 0L, 0, 0L, null, null, 16777213), i0Var), false, i0Var, 48, 3120, 185848);
                    i0 i0Var2 = i0Var;
                    androidx.compose.ui.q qVarW = n2.w(n2.e(androidx.compose.ui.layout.f0.g(nVar, "illustration_action_layout"), 1.0f), null, 3);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6887j, i0Var2, 6);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarW);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
                    u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    String str = this.f37737h;
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (str == null || str.length() == 0) {
                        z = false;
                        int i3 = 1787200512;
                        i0Var2.j0(i3);
                    } else {
                        x0.t(i0Var2, 1795193149, nVar, 16.0f, i0Var2);
                        androidx.compose.ui.q qVarW2 = n2.w(n2.e(androidx.compose.ui.layout.f0.g(nVar, "button_action_1"), 0.5f), null, 3);
                        androidx.compose.foundation.c0 c0VarA = com.facebook.appevents.j.a(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.orange100), 1.3f);
                        androidx.compose.ui.q qVarG2 = androidx.compose.foundation.p.g(qVarW2, c0VarA.f2969a, c0VarA.b, u0Var);
                        Object objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var2);
                        }
                        androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                        androidx.compose.material.z2 z2VarA = androidx.compose.material.y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.orange30), false);
                        Function0 function6 = this.f37736g;
                        boolean zG = i0Var2.g(function6);
                        Object objU2 = i0Var2.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.accounts.components.ui.screen.d(15, function6);
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.i(qVarG2, lVar, z2VarA, false, null, null, (Function0) objU2, 28), 18.0f, 8.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.white100), u0Var);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarD2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                        androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                        long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.orange100);
                        b1 b1VarK2 = g.k(b1.b(((r5) i0Var2.k(z2Var)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(12), null, null, 0L, 0, 0L, null, null, 16777213), i0Var2);
                        String upperCase2 = str.toUpperCase(locale);
                        upperCase2.getClass();
                        z2Var = z2Var;
                        u0Var = u0Var;
                        function4 = function4;
                        function2 = function2;
                        function1 = function1;
                        locale = locale;
                        function5 = function5;
                        function3 = function3;
                        function0 = function0;
                        in.swiggy.android.commons.utils.c.p(upperCase2, null, jN2, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, b1VarK2, false, i0Var2, 0, 0, 196090);
                        i0Var2 = i0Var2;
                        i0Var2.s(true);
                        nVar = nVar;
                        n1.a(i0Var2, n2.s(nVar, 8.0f));
                        z = false;
                    }
                    i0Var2.s(z);
                    String str2 = this.f37739j;
                    if (str2 != null) {
                        if (str2.length() == 0) {
                            z2 = true;
                            i2 = 1787200512;
                            z3 = false;
                        } else {
                            x0.t(i0Var2, 1796912502, nVar, 16.0f, i0Var2);
                            androidx.compose.ui.q qVarW3 = n2.w(n2.e(androidx.compose.ui.layout.f0.g(nVar, "button_action_2"), 0.5f), null, 3);
                            androidx.compose.foundation.c0 c0VarA2 = com.facebook.appevents.j.a(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.orange100), 1.3f);
                            androidx.compose.ui.q qVarG3 = androidx.compose.foundation.p.g(qVarW3, c0VarA2.f2969a, c0VarA2.b, u0Var);
                            Object objU3 = i0Var2.U();
                            if (objU3 == w0Var) {
                                objU3 = androidx.camera.camera2.internal.l.e(i0Var2);
                            }
                            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU3;
                            androidx.compose.material.z2 z2VarA2 = androidx.compose.material.y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.orange30), false);
                            Function0 function7 = this.f37738i;
                            boolean zG2 = i0Var2.g(function7);
                            Object objU4 = i0Var2.U();
                            if (zG2 || objU4 == w0Var) {
                                objU4 = new in.swiggy.android.accounts.components.ui.screen.d(16, function7);
                                i0Var2.t0(objU4);
                            }
                            androidx.compose.ui.q qVarD4 = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.i(qVarG3, lVar2, z2VarA2, false, null, null, (Function0) objU4, 28), 18.0f, 8.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.white100), u0Var);
                            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                            int iHashCode3 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarD4);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
                            androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                            Function1 function8 = function1;
                            androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function8);
                            Function2 function9 = function5;
                            androidx.compose.runtime.j.r(i0Var2, qVarD5, function9);
                            long jN3 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.orange100);
                            b1 b1VarK3 = g.k(b1.b(((r5) i0Var2.k(z2Var)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(12), null, null, 0L, 0, 0L, null, null, 16777213), i0Var2);
                            String upperCase3 = str2.toUpperCase(locale);
                            upperCase3.getClass();
                            i0 i0Var3 = i0Var2;
                            function1 = function8;
                            function4 = function4;
                            nVar = nVar;
                            function5 = function9;
                            in.swiggy.android.commons.utils.c.p(upperCase3, null, jN3, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, b1VarK3, false, i0Var3, 0, 0, 196090);
                            i0Var2 = i0Var3;
                            z2 = true;
                            i0Var2.s(true);
                            n1.a(i0Var2, n2.s(nVar, 16.0f));
                            z3 = false;
                        }
                        i0Var2.s(z3);
                        i0Var2.s(z2);
                        bool = (Boolean) this.f37740k.getValue();
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            i0Var2.j0(-435621501);
                            androidx.compose.ui.q qVarD6 = androidx.compose.foundation.p.d(androidx.compose.ui.layout.f0.g(nVar, "progress_bar_layout"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.white100), u0Var);
                            z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                            int iHashCode4 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarD6);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD3, function2);
                            androidx.compose.runtime.j.r(i0Var2, kVarM4, function3);
                            androidx.activity.a.u(iHashCode4, i0Var2, function4, i0Var2, function1);
                            androidx.compose.runtime.j.r(i0Var2, qVarD7, function5);
                            t2.a(n2.o(nVar, 36.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.nasty_orange), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0, i0Var2, 6, 28);
                            i0Var2.s(true);
                            z4 = false;
                        } else {
                            z4 = false;
                            i0Var2.j0(-447122532);
                        }
                        i0Var2.s(z4);
                    } else {
                        z2 = true;
                        z3 = false;
                        i2 = 1787200512;
                    }
                    i0Var2.j0(i2);
                    i0Var2.s(z3);
                    i0Var2.s(z2);
                    bool = (Boolean) this.f37740k.getValue();
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        i0Var2.j0(-435621501);
                        androidx.compose.ui.q qVarD8 = androidx.compose.foundation.p.d(androidx.compose.ui.layout.f0.g(nVar, "progress_bar_layout"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.white100), u0Var);
                        z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode5 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                        androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var2, qVarD8);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD4, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM5, function3);
                        androidx.activity.a.u(iHashCode5, i0Var2, function4, i0Var2, function1);
                        androidx.compose.runtime.j.r(i0Var2, qVarD9, function5);
                        t2.a(n2.o(nVar, 36.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.nasty_orange), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0, i0Var2, 6, 28);
                        i0Var2.s(true);
                        z4 = false;
                    } else {
                        z4 = false;
                        i0Var2.j0(-447122532);
                    }
                    i0Var2.s(z4);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                g.h(this.b, this.f37732c, this.f37733d, this.f37734e, this.f37735f, this.f37736g, this.f37737h, this.f37738i, this.f37739j, this.f37740k, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ p(int i2, y2 y2Var, y2 y2Var2, String str, String str2, Function0 function0, String str3, Function0 function1, String str4, y2 y2Var3, int i3) {
        this.b = i2;
        this.f37732c = y2Var;
        this.f37733d = y2Var2;
        this.f37734e = str;
        this.f37735f = str2;
        this.f37736g = function0;
        this.f37737h = str3;
        this.f37738i = function1;
        this.f37739j = str4;
        this.f37740k = y2Var3;
    }
}
