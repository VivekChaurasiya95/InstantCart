package in.swiggy.android.transformersPlugin.feature.home.transformers.eatapp;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.ContentBlock;
import com.swiggy.presentation.dinersone.v1.DynamicBanner;
import com.swiggy.presentation.dinersone.v1.LogoCtx;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerLogoStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.LogoCtxTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f67925a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LogoCtxTransformer f67926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f67927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f67928e;

    public b(c cVar, c cVar2, LogoCtxTransformer logoCtxTransformer, c cVar3, a aVar) {
        j4.u(cVar, cVar2, cVar3);
        this.f67925a = cVar;
        this.b = cVar2;
        this.f67926c = logoCtxTransformer;
        this.f67927d = cVar3;
        this.f67928e = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextInfo textInfo;
        TextInfo textInfo2;
        Media icon;
        DynamicBanner dynamicBanner = (DynamicBanner) obj;
        dynamicBanner.getClass();
        TextInfo title = dynamicBanner.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        c cVar = this.f67925a;
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(title);
        ContentBlock content_block = dynamicBanner.getContent_block();
        if (content_block == null || (textInfo = content_block.getText()) == null) {
            textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV3 = (TextInfoV2) cVar.transform(textInfo);
        ContentBlock content_block2 = dynamicBanner.getContent_block();
        if (content_block2 == null || (textInfo2 = content_block2.getSubtext()) == null) {
            textInfo2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV4 = (TextInfoV2) cVar.transform(textInfo2);
        ContentBlock content_block3 = dynamicBanner.getContent_block();
        String url = (content_block3 == null || (icon = content_block3.getIcon()) == null) ? null : icon.getUrl();
        if (url == null) {
            url = "";
        }
        Cta action = dynamicBanner.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta = (CTA) this.b.transform(action);
        LogoCtx logo = dynamicBanner.getLogo();
        if (logo == null) {
            logo = new LogoCtx(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx logoCtx = (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx) this.f67926c.transform((Object) logo);
        String str = url;
        String background_asset_id = dynamicBanner.getBackground_asset_id();
        TextInfo footer = dynamicBanner.getFooter();
        if (footer == null) {
            footer = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV5 = (TextInfoV2) cVar.transform(footer);
        Analytics analytics = dynamicBanner.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) this.f67927d.transform(analytics);
        DynamicBanner.LogoStyle logo_style = dynamicBanner.getLogo_style();
        if (logo_style == null) {
            logo_style = new DynamicBanner.LogoStyle(null, null, null, null, 15, null);
        }
        return new DynamicBannerEntity(textInfoV2, textInfoV3, textInfoV4, str, cta, logoCtx, background_asset_id, textInfoV5, analyticsData, (DynamicBannerLogoStyle) this.f67928e.transform(logo_style));
    }
}
