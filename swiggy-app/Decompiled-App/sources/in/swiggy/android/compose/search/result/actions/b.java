package in.swiggy.android.compose.search.result.actions;

import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.r;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.j;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36550a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f36551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f36552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f36553e;

    public /* synthetic */ b(boolean z, q qVar, y2 y2Var, d dVar, int i2) {
        this.f36550a = i2;
        this.b = z;
        this.f36551c = qVar;
        this.f36552d = y2Var;
        this.f36553e = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36550a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartDark, g.d(1494694315, new b(this.b, this.f36551c, this.f36552d, this.f36553e, 1), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    j.a(null, g.d(-397354078, new b(this.b, this.f36551c, this.f36552d, this.f36553e, 2), i0Var2), i0Var2, 48, 1);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    n nVar = n.b;
                    q qVarS = this.b ? n2.s(nVar, 500.0f) : n2.e(nVar, 1.0f);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
                    q qVarThen = this.f36551c.then(qVarS);
                    y2 y2Var = this.f36552d;
                    boolean zG = i0Var3.g(y2Var);
                    Object objU = i0Var3.U();
                    if (zG || objU == l.f6605a) {
                        objU = new r(y2Var, 4);
                        i0Var3.t0(objU);
                    }
                    q qVarE = androidx.compose.ui.draw.n.e(androidx.compose.ui.graphics.i0.h(qVarThen, (Function1) objU), 18.0f, null, false, 0L, 0L, 26);
                    i0Var3.j0(468356887);
                    w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var3.s(false);
                    q qVarI = n2.i(56.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(qVarE, wVar.s(), androidx.compose.ui.graphics.i0.b));
                    i0Var3.j0(1043118094);
                    d0 d0Var = (d0) i0Var3.k(e0.f44707a);
                    i0Var3.s(false);
                    d0Var.getClass();
                    q qVarL = k.l(qVarI, 18.0f, 12.0f);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var3, qVarL);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function0);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM, f.f7796f);
                    androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), f.f7800j);
                    androidx.compose.runtime.j.q(i0Var3, f.f7801k);
                    androidx.compose.runtime.j.r(i0Var3, qVarD, f.f7794d);
                    x.g(this.f36553e.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT), 0, null, 0, true, null, false, null, null, null, i0Var3, 12583344, 0, 8048);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
