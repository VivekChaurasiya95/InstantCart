package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.h0;
import in.swiggy.android.tejas.feature.scenes.grid.transformers.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c clusterThemeTypeTransformer;

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final c mediaInfoOverlayTransformer;

    @NotNull
    private final c remoteLottieEntityTransformer;

    @NotNull
    private final c slaDetailsTransformer;

    @NotNull
    private final c thirdPartyAdsTrackerTransformer;

    public a(d dVar, c cVar, h0 h0Var, c cVar2, f fVar, e eVar, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        this.remoteLottieEntityTransformer = dVar;
        this.analyticsTransformer = cVar;
        this.slaDetailsTransformer = h0Var;
        this.frequencyCappingTransformer = cVar2;
        this.clusterThemeTypeTransformer = fVar;
        this.mediaInfoOverlayTransformer = eVar;
        this.thirdPartyAdsTrackerTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnyMessage anyMessage = (AnyMessage) obj;
        anyMessage.getClass();
        ProtoAdapter<ImageInfoLayoutCard.ImageCardInfo> protoAdapter = ImageInfoLayoutCard.ImageCardInfo.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter) == null) {
            ProtoAdapter<LotteInfoLayoutCard.LotteCardInfo> protoAdapter2 = LotteInfoLayoutCard.LotteCardInfo.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter2) != null) {
                RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) this.remoteLottieEntityTransformer.transform((LotteInfoLayoutCard.LotteCardInfo) anyMessage.unpack(protoAdapter2));
                if (remoteLottieEntity != null) {
                    return remoteLottieEntity;
                }
            }
            return null;
        }
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) anyMessage.unpack(protoAdapter);
        Cta action = imageCardInfo.getAction();
        String link = action != null ? action.getLink() : null;
        String str = link == null ? "" : link;
        Cta action2 = imageCardInfo.getAction();
        String text = action2 != null ? action2.getText() : null;
        String str2 = text == null ? "" : text;
        Cta action3 = imageCardInfo.getAction();
        String type = action3 != null ? action3.getType() : null;
        CTA cta = new CTA(str, str2, type == null ? "" : type, null, null, null, null, null, null, null, null, null, 4088, null);
        String id = imageCardInfo.getId();
        String image_id = imageCardInfo.getImage_id();
        String entity_type = imageCardInfo.getEntity_type();
        boolean is_frequency_capping_enabled = imageCardInfo.getIs_frequency_capping_enabled();
        c cVar = this.analyticsTransformer;
        Analytics analytics = imageCardInfo.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        ImageInfoLayoutCard.Accessibility accessibility = imageCardInfo.getAccessibility();
        String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
        String str3 = alt_text == null ? "" : alt_text;
        ImageInfoLayoutCard.Accessibility accessibility2 = imageCardInfo.getAccessibility();
        String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
        String str4 = alt_text_cta == null ? "" : alt_text_cta;
        c cVar2 = this.slaDetailsTransformer;
        ImageInfoLayoutCard.SlaDetails sla_details = imageCardInfo.getSla_details();
        if (sla_details == null) {
            sla_details = new ImageInfoLayoutCard.SlaDetails(null, null, null, null, null, 31, null);
        }
        SlaDetails slaDetails = (SlaDetails) cVar2.transform(sla_details);
        c cVar3 = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = imageCardInfo.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar3.transform(frequency_capping);
        c cVar4 = this.clusterThemeTypeTransformer;
        ThemeType theme_type = imageCardInfo.getTheme_type();
        if (theme_type == null) {
            theme_type = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        }
        ClusterThemeType clusterThemeType = (ClusterThemeType) cVar4.transform(theme_type);
        AdProviderType ad_provider_type = imageCardInfo.getAd_provider_type();
        in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType = (!Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE) && Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE)) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None;
        in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType2 = adProviderType;
        c cVar5 = this.mediaInfoOverlayTransformer;
        MediaInfoOverlay overlay = imageCardInfo.getOverlay();
        if (overlay == null) {
            overlay = new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null);
        }
        MediaInfoOverlayEntity mediaInfoOverlayEntity = (MediaInfoOverlayEntity) cVar5.transform(overlay);
        String entity_id = imageCardInfo.getEntity_id();
        String ad_unit_id = imageCardInfo.getAd_unit_id();
        c cVar6 = this.thirdPartyAdsTrackerTransformer;
        ExternalMarketing external_marketing = imageCardInfo.getExternal_marketing();
        if (external_marketing == null) {
            external_marketing = new ExternalMarketing(null, null, null, 7, null);
        }
        return new GridImageItem(id, image_id, cta, entity_type, is_frequency_capping_enabled, analyticsData, str3, str4, slaDetails, frequencyCapping, false, (ThirdPartyAdsTracker) cVar6.transform(external_marketing), null, null, adProviderType2, clusterThemeType, null, mediaInfoOverlayEntity, null, null, entity_id, ad_unit_id, null, 5059584, null);
    }
}
