package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46510a;
    public final /* synthetic */ z0 b;

    public /* synthetic */ x0(z0 z0Var, int i2) {
        this.f46510a = i2;
        this.b = z0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f46510a;
        z0 z0Var = this.b;
        in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d dVar = (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d) obj;
        switch (i2) {
            case 0:
                dVar.getClass();
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar = z0Var.f46515d;
                try {
                    in.swiggy.android.analytics.interfaces.a aVar = z0Var.f46518g;
                    AnalyticsData analyticsDataB = bVar.a().b();
                    String screenName = analyticsDataB != null ? analyticsDataB.getScreenName() : null;
                    String str = dVar.b;
                    AnalyticsData analyticsDataB2 = bVar.a().b();
                    String value = analyticsDataB2 != null ? analyticsDataB2.getValue() : null;
                    AnalyticsData analyticsDataB3 = bVar.a().b();
                    String strR3 = z0Var.R3(analyticsDataB3 != null ? analyticsDataB3.getContext() : null);
                    AnalyticsData analyticsDataB4 = bVar.a().b();
                    z0Var.f46518g.d(aVar.s(screenName, str, value, 1, strR3, analyticsDataB4 != null ? analyticsDataB4.getExtraData() : null));
                    break;
                } catch (Exception unused) {
                }
                t tVar = z0Var.f46519h;
                if (tVar != null) {
                    tVar.invoke(dVar.f83247a, dVar.b);
                }
                break;
            default:
                dVar.getClass();
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar2 = z0Var.f46515d;
                try {
                    in.swiggy.android.analytics.interfaces.a aVar2 = z0Var.f46518g;
                    AnalyticsData analyticsDataB5 = bVar2.a().b();
                    String screenName2 = analyticsDataB5 != null ? analyticsDataB5.getScreenName() : null;
                    AnalyticsData analyticsDataB6 = bVar2.a().b();
                    String impressionObjectName = analyticsDataB6 != null ? analyticsDataB6.getImpressionObjectName() : null;
                    String str2 = dVar.b;
                    AnalyticsData analyticsDataB7 = bVar2.a().b();
                    String strR4 = z0Var.R3(analyticsDataB7 != null ? analyticsDataB7.getContext() : null);
                    AnalyticsData analyticsDataB8 = bVar2.a().b();
                    z0Var.f46518g.a(aVar2.s(screenName2, impressionObjectName, str2, 1, strR4, analyticsDataB8 != null ? analyticsDataB8.getExtraData() : null));
                    break;
                } catch (Exception unused2) {
                }
                break;
        }
        return Unit.f87273a;
    }
}
