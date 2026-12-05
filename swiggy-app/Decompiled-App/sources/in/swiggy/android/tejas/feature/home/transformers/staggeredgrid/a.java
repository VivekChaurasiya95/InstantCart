package in.swiggy.android.tejas.feature.home.transformers.staggeredgrid;

import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.h0;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaInfoOverlayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c slaDetailsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c thirdPartyAdsTrackerTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar, h0 h0Var, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar, k0 k0Var, in.swiggy.android.tejas.feature.scenes.grid.transformers.e eVar) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.slaDetailsTransformer = h0Var;
        this.frequencyCappingTransformer = cVar2;
        this.thirdPartyAdsTrackerTransformer = aVar;
        this.textStyleTransformer = k0Var;
        this.mediaInfoOverlayTransformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) obj;
        imageCardInfo.getClass();
        Cta action = imageCardInfo.getAction();
        String link = action != null ? action.getLink() : null;
        if (link == null) {
            link = "";
        }
        Cta action2 = imageCardInfo.getAction();
        String text = action2 != null ? action2.getText() : null;
        if (text == null) {
            text = "";
        }
        Cta action3 = imageCardInfo.getAction();
        String type = action3 != null ? action3.getType() : null;
        if (type == null) {
            type = "";
        }
        CTA cta = new CTA(link, text, type, null, null, null, null, null, null, null, null, null, 4088, null);
        String id = imageCardInfo.getId();
        String image_id = imageCardInfo.getImage_id();
        String entity_type = imageCardInfo.getEntity_type();
        boolean is_frequency_capping_enabled = imageCardInfo.getIs_frequency_capping_enabled();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = imageCardInfo.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        ImageInfoLayoutCard.Accessibility accessibility = imageCardInfo.getAccessibility();
        String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
        String str = alt_text == null ? "" : alt_text;
        ImageInfoLayoutCard.Accessibility accessibility2 = imageCardInfo.getAccessibility();
        String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
        String str2 = alt_text_cta == null ? "" : alt_text_cta;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.slaDetailsTransformer;
        ImageInfoLayoutCard.SlaDetails sla_details = imageCardInfo.getSla_details();
        if (sla_details == null) {
            sla_details = new ImageInfoLayoutCard.SlaDetails(null, null, null, null, null, 31, null);
        }
        SlaDetails slaDetails = (SlaDetails) cVar2.transform(sla_details);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = imageCardInfo.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar3.transform(frequency_capping);
        boolean is_manual_ads = imageCardInfo.getIs_manual_ads();
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.thirdPartyAdsTrackerTransformer;
        ExternalMarketing external_marketing = imageCardInfo.getExternal_marketing();
        if (external_marketing == null) {
            external_marketing = new ExternalMarketing(null, null, null, 7, null);
        }
        ThirdPartyAdsTracker thirdPartyAdsTracker = (ThirdPartyAdsTracker) cVar4.transform(external_marketing);
        AdProviderType ad_provider_type = imageCardInfo.getAd_provider_type();
        in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType = (!Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE) && Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE)) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None;
        in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType2 = adProviderType;
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.textStyleTransformer;
        ImageInfoLayoutCard.TextStyle description_style = imageCardInfo.getDescription_style();
        if (description_style == null) {
            description_style = new ImageInfoLayoutCard.TextStyle(null, null, null, null, null, 31, null);
        }
        TextStyle textStyle = (TextStyle) cVar5.transform(description_style);
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.mediaInfoOverlayTransformer;
        MediaInfoOverlay overlay = imageCardInfo.getOverlay();
        if (overlay == null) {
            overlay = new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null);
        }
        return new GridImageItem(id, image_id, cta, entity_type, is_frequency_capping_enabled, analyticsData, str, str2, slaDetails, frequencyCapping, is_manual_ads, thirdPartyAdsTracker, null, textStyle, adProviderType2, null, null, (MediaInfoOverlayEntity) cVar6.transform(overlay), null, null, imageCardInfo.getEntity_id(), imageCardInfo.getAd_unit_id(), null, 5083136, null);
    }
}
