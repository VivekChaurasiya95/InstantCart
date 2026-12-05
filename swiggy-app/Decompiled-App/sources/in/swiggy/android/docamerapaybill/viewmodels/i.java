package in.swiggy.android.docamerapaybill.viewmodels;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45478a;
    public final /* synthetic */ j b;

    public /* synthetic */ i(j jVar, int i2) {
        this.f45478a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String clickObjectName;
        String impressionObjectName;
        int i2 = this.f45478a;
        String str = "";
        j jVar = this.b;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar = (in.swiggy.dls.componentkit.deals.datamodels.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                k kVar = jVar.f45480c;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                String str2 = aVar.b;
                k.v(kVar, CTAData.TYPE_INTERNAL, str2, null, 4);
                AnalyticsData analyticsData = jVar.f45479a.getAnalyticsData();
                if (StringsKt.K(str2, "enableCamera", true)) {
                    str = "enable-camera-click";
                } else if (StringsKt.K(str2, "openSettings", true)) {
                    str = "go-to-settings-click";
                }
                jVar.I0().d(jVar.I0().f(0, jVar.b, (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) ? "scan-qr-page" : clickObjectName, str, analyticsData != null ? analyticsData.getContext() : null));
                return Unit.f87273a;
            default:
                aVar.getClass();
                AnalyticsData analyticsData2 = jVar.f45479a.getAnalyticsData();
                String str3 = aVar.b;
                if (StringsKt.K(str3, "enableCamera", true)) {
                    str = "enable-camera-impression";
                } else if (StringsKt.K(str3, "openSettings", true)) {
                    str = "go-to-settings-impression";
                }
                jVar.I0().a(jVar.I0().f(0, jVar.b, (analyticsData2 == null || (impressionObjectName = analyticsData2.getImpressionObjectName()) == null) ? "scan-qr-page" : impressionObjectName, str, analyticsData2 != null ? analyticsData2.getContext() : null));
                return Unit.f87273a;
        }
    }
}
