package in.swiggy.android.instamart_widgets.inlinebanner.usecase;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerWidgetType;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InlineBannerWidgetType f54672a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f54673c;

    public i(in.swiggy.android.tejas.im.inlinebanner.data.a aVar) {
        aVar.getClass();
        this.f54672a = InlineBannerWidgetType.SPONSORED;
        String backgroundImageId = aVar.getBackgroundImageId();
        backgroundImageId = backgroundImageId == null ? "" : backgroundImageId;
        String logoId = aVar.getLogoId();
        logoId = logoId == null ? "" : logoId;
        String title = aVar.getTitle();
        title = title == null ? "" : title;
        String adTag = aVar.getAdTag();
        this.b = new f(backgroundImageId, logoId, title, adTag != null ? adTag : "");
        this.f54673c = LazyKt.lazy(new in.swiggy.android.instamart_base.product.a(21));
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final AnalyticsData l() {
        return null;
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final in.swiggy.android.instamart_widgets.inlinebanner.b m() {
        return null;
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final InlineBannerWidgetType n() {
        return this.f54672a;
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final CornerRadius o() {
        return (CornerRadius) this.f54673c.getF87262a();
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final GridHeaderData p() {
        return null;
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final f q() {
        return this.b;
    }
}
