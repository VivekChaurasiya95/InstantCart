package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49371a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ i(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f49371a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String type;
        int i2 = this.f49371a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) aVar;
                ObservableBoolean observableBoolean = kVar.f49380g;
                if (observableBoolean.b) {
                    observableBoolean.f(false);
                } else {
                    kVar.onClick();
                    if (kVar.f49375a.a() != null) {
                        kVar.f2(kVar.f49382i, "impression-faq-hyperlink", new FaqItemViewModel$onItemClick$1$1(1, kVar.b, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
                    }
                    observableBoolean.f(true);
                }
                return Unit.f87273a;
            case 1:
                v vVar = (v) aVar;
                in.swiggy.android.analytics.interfaces.a aVar2 = vVar.f49435c;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                AnalyticsData analyticsData = vVar.b;
                in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(analyticsData != null ? analyticsData.getScreenName() : null, analyticsData != null ? analyticsData.getClickObjectName() : null, vVar.f49439g.d(), vVar.f49434a, "-", analyticsData != null ? analyticsData.getExtraData() : null);
                in.swiggy.android.analytics.interfaces.a aVar3 = vVar.f49435c;
                if (aVar3 != null) {
                    aVar3.d(cVarS);
                    return Unit.f87273a;
                }
                Intrinsics.l("eventHandler");
                throw null;
            case 2:
                ((z) aVar).a();
                return Unit.f87273a;
            case 3:
                a0 a0Var = (a0) aVar;
                in.swiggy.android.tejas.feature.restaurant.model.t tVar = a0Var.f49356e;
                CTA ctaB = tVar.b();
                if (ctaB != null && (type = ctaB.getType()) != null) {
                    in.swiggy.android.analytics.interfaces.a aVar4 = a0Var.f49354c;
                    if (aVar4 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    AnalyticsData analyticsData2 = a0Var.b;
                    in.swiggy.android.analytics.gtm.c cVarS2 = aVar4.s(analyticsData2 != null ? analyticsData2.getScreenName() : null, "click-savings-one-view-details-button", "-", a0Var.f49353a, defpackage.w.k("cta_text=", a0Var.f49357f), analyticsData2 != null ? analyticsData2.getExtraData() : null);
                    in.swiggy.android.analytics.interfaces.a aVar5 = a0Var.f49354c;
                    if (aVar5 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    aVar5.d(cVarS2);
                    in.swiggy.android.listingkit.interfaces.k kVar2 = a0Var.f49355d;
                    if (kVar2 == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    CTA ctaB2 = tVar.b();
                    in.swiggy.android.listingkit.interfaces.k.v(kVar2, type, ctaB2 != null ? ctaB2.getLink() : null, null, 4);
                }
                return Unit.f87273a;
            default:
                n0 n0Var = (n0) aVar;
                n0Var.n.f(true);
                n0Var.b.invoke();
                return Unit.f87273a;
        }
    }
}
