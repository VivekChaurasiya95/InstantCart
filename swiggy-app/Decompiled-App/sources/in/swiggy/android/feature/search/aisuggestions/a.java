package in.swiggy.android.feature.search.aisuggestions;

import in.swiggy.android.dls.textview.TextGradient;
import in.swiggy.android.dls.textview.u;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.searchsuggestion.d0;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f50161a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f50163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f50164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CTA f50165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0 f50166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f50167h;

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    public a(LabelEntity labelEntity, k kVar, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData) {
        String str;
        kVar.getClass();
        aVar.getClass();
        this.f50161a = kVar;
        this.b = aVar;
        SearchLabel data = labelEntity.getData();
        this.f50162c = data.getText();
        this.f50163d = new u(TextGradient.SWIGGY_AI);
        AnalyticsData analyticsDataCopy$default = null;
        if (analyticsData != null) {
            String text = data.getText();
            String impressionObjectName = analyticsData.getImpressionObjectName();
            if (impressionObjectName != null) {
                str = StringsKt.T(impressionObjectName) ? null : impressionObjectName;
                str = str == null ? "impression-ai-auto-suggest-result" : str;
            }
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, text, null, str, "click-ai-auto-suggest-result", null, null, null, 229, null);
        }
        this.f50164e = analyticsDataCopy$default;
        this.f50165f = data.getCta();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50164e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.f50167h) {
            return;
        }
        this.f50167h = true;
        AnalyticsData analyticsData = this.f50164e;
        f2(analyticsData, analyticsData != null ? analyticsData.getImpressionObjectName() : null, new AiSuggestionItemViewModel$onImpression$1(1, this.b, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        AnalyticsData analyticsData = this.f50164e;
        f2(analyticsData, analyticsData != null ? analyticsData.getClickObjectName() : null, new AiSuggestionItemViewModel$onClick$1(1, this.b, in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), true);
        CTA cta = this.f50165f;
        String type = cta != null ? cta.getType() : null;
        String link = cta != null ? cta.getLink() : null;
        in.swiggy.android.dls.compose.filterchip.c cVar = new in.swiggy.android.dls.compose.filterchip.c(this, 12);
        if (type == null || link == null) {
            return;
        }
        cVar.invoke(type, link);
    }
}
