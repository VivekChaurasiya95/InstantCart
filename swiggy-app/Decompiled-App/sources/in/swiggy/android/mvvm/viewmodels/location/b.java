package in.swiggy.android.mvvm.viewmodels.location;

import com.wibmo.threeds2.sdk.ui.g;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.SplashConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58127a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f58127a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String widgetId;
        int i2 = this.f58127a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                g gVar = dVar.K;
                if (gVar == null) {
                    Intrinsics.l("countTimer");
                    throw null;
                }
                gVar.onFinish();
                in.swiggy.android.analytics.interfaces.a aVarS3 = dVar.S3();
                SplashConfig splashConfig = dVar.H;
                if (splashConfig == null || (widgetId = splashConfig.getWidgetId()) == null) {
                    widgetId = "-";
                }
                aVarS3.d(aVarS3.t("ux4-home-page", "equitable-cta-click", widgetId, 9999));
                SplashConfig splashConfig2 = dVar.H;
                if (splashConfig2 != null) {
                    CappingMode cappingMode = CappingMode.CLICK;
                    in.swiggy.android.cappingsdk.b bVar = dVar.Z1;
                    if (bVar == null) {
                        Intrinsics.l("frequencyCappingHelper");
                        throw null;
                    }
                    bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(splashConfig2.getWidgetId(), "SPLASH", splashConfig2.getFrequencyCapping(), false));
                }
                return Unit.f87273a;
            case 1:
                dVar.c1.f(0);
                dVar.e1.f(true);
                return Unit.f87273a;
            default:
                dVar.z.setValue(new l(new in.swiggy.android.splashcommon.models.g(dVar.c0)));
                return Unit.f87273a;
        }
    }
}
