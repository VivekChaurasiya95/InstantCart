package in.swiggy.android.composer.feature.deliveryInstructions.ui;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37885a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ThemeType f37886c;

    public /* synthetic */ f(String str, ThemeType themeType, int i2) {
        this.f37885a = 1;
        this.b = str;
        this.f37886c = themeType;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37885a;
        String str = this.b;
        int i3 = 2;
        ThemeType themeType = this.f37886c;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, n.b);
                    g.N0.getClass();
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
                    com.facebook.appevents.internal.e.e(themeType == ThemeType.INSTAMART_LIGHT ? ThemeColorMode.InstamartDark : ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(1780044925, new f(themeType, str, i3), i0Var), i0Var, 48);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                a.e(str, themeType, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    n nVar = n.b;
                    q qVarO = k.o(p.d(k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), androidx.compose.ui.graphics.i0.c(4279967268L), androidx.compose.foundation.shape.g.b(10.0f)), 16.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 4);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    q qVarD2 = j.d(i0Var2, qVarO);
                    g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                    Function1 function5 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function5);
                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                    i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    q qVarD3 = j.d(i0Var2, nVar);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function5);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
                    p.a(com.google.android.play.core.appupdate.b.A0(themeType == ThemeType.INSTAMART_LIGHT ? in.swiggy.android.composer.c.ic_mic_with_white_bg_im : in.swiggy.android.composer.c.ic_mic_with_white_bg, i0Var2, 0), "Voice Direction Present", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 124);
                    q qVarO2 = k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    long jB = wVar.B();
                    i0Var2.j0(1076531830);
                    g0 g0Var = (g0) i0Var2.k(l0.f44793a);
                    i0Var2.s(false);
                    in.swiggy.android.commons.utils.c.p(this.b, qVarO2, jB, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, g0Var.s, false, i0Var2, 48, 0, 196600);
                    i0Var2.s(true);
                    i0Var2.s(true);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_down_arrow, i0Var2, 0), "", k.o(nVar, 92.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(ThemeType themeType, String str, int i2) {
        this.f37885a = i2;
        this.f37886c = themeType;
        this.b = str;
    }
}
