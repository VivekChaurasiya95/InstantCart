package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53920a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53921c;

    public /* synthetic */ y0(int i2, Object obj, Object obj2) {
        this.f53920a = i2;
        this.b = obj;
        this.f53921c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f53920a;
        Object obj2 = this.f53921c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                e1 e1Var = (e1) obj3;
                androidx.activity.compose.r rVar = (androidx.activity.compose.r) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.android.feature.header.location.a aVar = e1Var.f53671f;
                aVar.getClass();
                rVar.getClass();
                aVar.b = rVar;
                return new androidx.activity.compose.e(e1Var, 15);
            case 1:
                in.swiggy.dls.im.componentkit.items.tooltip.e eVar = (in.swiggy.dls.im.componentkit.items.tooltip.e) obj;
                eVar.getClass();
                return new ToolTipTargetData(in.swiggy.android.widget.instamart.grid.di.a.C(eVar.f84155a), ((in.swiggy.android.widget.compose.kit.c2) obj3).k(), "", null, null, null, new AnalyticsData(((z1) obj2).f53936e, null, null, null, null, null, null, null, 254, null), null, false, 432);
            default:
                g2 g2Var = (g2) obj3;
                ((in.swiggy.android.instamart.discovery.landing.e) obj).getClass();
                in.swiggy.android.widget.compose.kit.j1 j1Var = new in.swiggy.android.widget.compose.kit.j1(g2.j4(null), g2.j4(null), null, ((in.swiggy.android.widget.compose.kit.o1) obj2).f69940d);
                g0 g0Var = g2Var.f53725m;
                if (g0Var.a()) {
                    g2Var.R3(g0Var.f(j1Var, null, true));
                } else {
                    g2Var.Z3(j1Var);
                }
                return Unit.f87273a;
        }
    }
}
