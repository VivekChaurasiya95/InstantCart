package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46509a;
    public final /* synthetic */ z0 b;

    public /* synthetic */ w0(z0 z0Var, int i2) {
        this.f46509a = i2;
        this.b = z0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f46509a;
        z0 z0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar = z0Var.f46515d;
                try {
                    in.swiggy.android.analytics.interfaces.a aVar = z0Var.f46518g;
                    AnalyticsData analyticsDataB = bVar.a().b();
                    String screenName = analyticsDataB != null ? analyticsDataB.getScreenName() : null;
                    AnalyticsData analyticsDataB2 = bVar.a().b();
                    String impressionObjectName = analyticsDataB2 != null ? analyticsDataB2.getImpressionObjectName() : null;
                    AnalyticsData analyticsDataB3 = bVar.a().b();
                    String value = analyticsDataB3 != null ? analyticsDataB3.getValue() : null;
                    AnalyticsData analyticsDataB4 = bVar.a().b();
                    String strR3 = z0Var.R3(analyticsDataB4 != null ? analyticsDataB4.getContext() : null);
                    AnalyticsData analyticsDataB5 = bVar.a().b();
                    z0Var.f46518g.d(aVar.s(screenName, impressionObjectName, value, 1, strR3, analyticsDataB5 != null ? analyticsDataB5.getExtraData() : null));
                    break;
                } catch (Exception unused) {
                }
                break;
            case 1:
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar2 = z0Var.f46515d;
                try {
                    in.swiggy.android.analytics.interfaces.a aVar2 = z0Var.f46518g;
                    AnalyticsData analyticsDataB6 = bVar2.a().b();
                    String screenName2 = analyticsDataB6 != null ? analyticsDataB6.getScreenName() : null;
                    AnalyticsData analyticsDataB7 = bVar2.a().b();
                    String impressionObjectName2 = analyticsDataB7 != null ? analyticsDataB7.getImpressionObjectName() : null;
                    AnalyticsData analyticsDataB8 = bVar2.a().b();
                    String strR4 = z0Var.R3(analyticsDataB8 != null ? analyticsDataB8.getContext() : null);
                    AnalyticsData analyticsDataB9 = bVar2.a().b();
                    z0Var.f46518g.d(aVar2.s(screenName2, impressionObjectName2, "close", 1, strR4, analyticsDataB9 != null ? analyticsDataB9.getExtraData() : null));
                    break;
                } catch (Exception unused2) {
                }
                break;
            default:
                z0Var.S3();
                break;
        }
        return Unit.f87273a;
    }
}
