package in.swiggy.android.compose.search.result.filters;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.v3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.j1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36811a = 0;
    public final /* synthetic */ androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f36812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f36814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f36815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f36816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f36817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f36818i;

    public /* synthetic */ q(h1 h1Var, androidx.compose.ui.unit.d dVar, n nVar, int i2, y2 y2Var, h1 h1Var2, h1 h1Var3, String str) {
        this.f36814e = h1Var;
        this.b = dVar;
        this.f36812c = nVar;
        this.f36813d = i2;
        this.f36815f = y2Var;
        this.f36816g = h1Var2;
        this.f36817h = h1Var3;
        this.f36818i = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f36811a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    Unit unit = Unit.f87273a;
                    Object objU = i0Var.U();
                    h1 h1Var = this.f36814e;
                    if (objU == w0Var) {
                        objU = new androidx.compose.foundation.text.n(13, h1Var);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.e(unit, (Function1) objU, i0Var);
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1464781042, new q(this.b, this.f36812c, this.f36813d, h1Var, this.f36815f, this.f36816g, this.f36817h, this.f36818i), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    float fN0 = this.b.n0(this.f36813d);
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarS = n2.s(nVar, fN0);
                    n nVar2 = this.f36812c;
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.ui.draw.n.c(qVarS, nVar2.f36790a, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_16dp));
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        objU2 = new androidx.compose.foundation.text.n(14, this.f36814e);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarB = j1.b(qVarK, (Function1) objU2);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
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
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    com.facebook.internal.x.d(androidx.compose.foundation.layout.k.l(new r1(1.0f, true), 20.0f, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_12dp)), coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(-1843914409, new v3(this.f36818i, 4), i0Var2), i0Var2), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, 4, null, 2, false, null, null, false, i0Var2, 1600896, 1952);
                    coil3.compose.o oVar = nVar2.b;
                    String str = nVar2.f36791c;
                    androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 20.0f);
                    Object objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
                    y2 y2Var = this.f36815f;
                    boolean zG = i0Var2.g(y2Var);
                    h1 h1Var2 = this.f36816g;
                    boolean zG2 = zG | i0Var2.g(h1Var2);
                    h1 h1Var3 = this.f36817h;
                    boolean zG3 = zG2 | i0Var2.g(h1Var3);
                    Object objU4 = i0Var2.U();
                    if (zG3 || objU4 == w0Var) {
                        objU4 = new o(y2Var, h1Var2, h1Var3, 2);
                        i0Var2.t0(objU4);
                    }
                    androidx.compose.foundation.p.a(oVar, str, androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.i(qVarO, lVar, null, false, null, null, (Function0) objU4, 28), 5.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 8, 120);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ q(androidx.compose.ui.unit.d dVar, n nVar, int i2, h1 h1Var, y2 y2Var, h1 h1Var2, h1 h1Var3, String str) {
        this.b = dVar;
        this.f36812c = nVar;
        this.f36813d = i2;
        this.f36814e = h1Var;
        this.f36815f = y2Var;
        this.f36816g = h1Var2;
        this.f36817h = h1Var3;
        this.f36818i = str;
    }
}
