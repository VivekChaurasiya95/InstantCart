package in.swiggy.android.tejas.feature.home.transformers.config.multictapopup;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DismissButton;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.MultiCTAPopUp;
import com.swiggy.gandalf.widgets.v2.RibbonAsset;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.d;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final CtaTransformer ctaTransformer;

    @NotNull
    private final d dismissButtonTransformer;

    @NotNull
    private final f frequencyCappingInfoTransformer;

    @NotNull
    private final b ribbonAssetTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public a(g gVar, CtaTransformer ctaTransformer, b bVar, d dVar, f fVar, AnalyticsTransformer analyticsTransformer) {
        this.textInfoV2Transformer = gVar;
        this.ctaTransformer = ctaTransformer;
        this.ribbonAssetTransformer = bVar;
        this.dismissButtonTransformer = dVar;
        this.frequencyCappingInfoTransformer = fVar;
        this.analyticsTransformer = analyticsTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a transform(MultiCTAPopUp multiCTAPopUp) {
        multiCTAPopUp.getClass();
        String widget_id = multiCTAPopUp.getWidget_id();
        String banner_id = multiCTAPopUp.getBanner_id();
        g gVar = this.textInfoV2Transformer;
        TextInfo title = multiCTAPopUp.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(title);
        g gVar2 = this.textInfoV2Transformer;
        TextInfo subtitle = multiCTAPopUp.getSubtitle();
        if (subtitle == null) {
            subtitle = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(subtitle);
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta primary_cta = multiCTAPopUp.getPrimary_cta();
        if (primary_cta == null) {
            primary_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA ctaTransform = ctaTransformer.transform(primary_cta);
        CtaTransformer ctaTransformer2 = this.ctaTransformer;
        Cta secondary_cta = multiCTAPopUp.getSecondary_cta();
        if (secondary_cta == null) {
            secondary_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA ctaTransform2 = ctaTransformer2.transform(secondary_cta);
        b bVar = this.ribbonAssetTransformer;
        RibbonAsset banner_asset = multiCTAPopUp.getBanner_asset();
        if (banner_asset == null) {
            banner_asset = new RibbonAsset(null, 0, 0, null, 15, null);
        }
        bVar.getClass();
        in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.b bVar2 = new in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.b(banner_asset.getIcon(), banner_asset.getWidth(), banner_asset.getHeight());
        d dVar = this.dismissButtonTransformer;
        DismissButton dismiss_button = multiCTAPopUp.getDismiss_button();
        if (dismiss_button == null) {
            dismiss_button = new DismissButton(null, null, null, null, 15, null);
        }
        CrossButton crossButtonTransform = dVar.transform(dismiss_button);
        f fVar = this.frequencyCappingInfoTransformer;
        FrequencyCappingInfo frequency_capping_info = multiCTAPopUp.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo frequencyCappingInfoTransform = fVar.transform(frequency_capping_info);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = multiCTAPopUp.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a(widget_id, banner_id, textInfoV2Transform, textInfoV2Transform2, ctaTransform, ctaTransform2, bVar2, crossButtonTransform, frequencyCappingInfoTransform, analyticsTransformer.transform(analytics));
    }
}
