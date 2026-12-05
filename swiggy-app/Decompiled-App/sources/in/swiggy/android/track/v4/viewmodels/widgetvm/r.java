package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.relayvendor.RelayVendorRequest;
import in.swiggy.android.tejas.feature.relayvendor.RequestContext;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67780a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ r(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f67780a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String screenName;
        String context;
        String link;
        CTA ctaB;
        int i2 = this.f67780a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                t tVar = (t) aVar;
                ObservableBoolean observableBoolean = tVar.f67787g;
                if (observableBoolean.b) {
                    observableBoolean.f(false);
                } else {
                    tVar.onClick();
                    if (tVar.f67782a.a() != null) {
                        tVar.f2(tVar.f67789i, "impression-faq-hyperlink", new TrackFaqV2ItemViewModel$onItemClick$1$1(1, tVar.b, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
                    }
                    observableBoolean.f(true);
                }
                break;
            default:
                b bVar = (b) aVar;
                String str = bVar.f67650g;
                in.swiggy.android.track.v4.data.pharma.model.c cVar = bVar.f67647d;
                in.swiggy.android.tejas.feature.superbutton.model.a aVar2 = cVar.f66575c;
                AnalyticsData analyticsDataA = aVar2 != null ? aVar2.a() : null;
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f67652i;
                if (analyticsDataA == null || (screenName = analyticsDataA.getScreenName()) == null) {
                    screenName = "im_track_v4";
                }
                String str2 = bVar.f67649f;
                if (analyticsDataA == null || (context = analyticsDataA.getContext()) == null) {
                    context = "-";
                }
                aVar3.d(aVar3.s(screenName, "click-callout-widget", str2, 9999, context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.h(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, str, analyticsDataA != null ? analyticsDataA.getExtraData() : null)));
                RelayVendorRequest relayVendorRequest = new RelayVendorRequest(bVar.f67649f, new RequestContext(com.google.android.gms.dynamite.f.Y(bVar.f67651h), str), EmptyList.f87280a);
                in.swiggy.android.track.v4.navigation.a aVar4 = bVar.f67648e;
                in.swiggy.android.tejas.feature.superbutton.model.a aVar5 = cVar.f66575c;
                if (aVar5 == null || (ctaB = aVar5.b()) == null || (link = ctaB.getLink()) == null) {
                    link = "";
                }
                aVar4.a(link, null, relayVendorRequest);
                break;
        }
        return Unit.f87273a;
    }
}
