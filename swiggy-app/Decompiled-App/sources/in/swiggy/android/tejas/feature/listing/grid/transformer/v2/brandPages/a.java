package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.brandPages;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.BrandPagesInfoCard;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f;
import in.swiggy.android.tejas.feature.scenes.grid.transformers.e;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c clusterThemeTypeTransformer;

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final c mediaInfoOverlayTransformer;

    @NotNull
    private final c remoteLottieEntityTransformer;

    @NotNull
    private final c thirdPartyAdsTrackerTransformer;

    public a(d dVar, c cVar, f fVar, e eVar, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar) {
        cVar.getClass();
        this.remoteLottieEntityTransformer = dVar;
        this.frequencyCappingTransformer = cVar;
        this.clusterThemeTypeTransformer = fVar;
        this.mediaInfoOverlayTransformer = eVar;
        this.thirdPartyAdsTrackerTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BrandPagesInfoCard brandPagesInfoCard = (BrandPagesInfoCard) obj;
        brandPagesInfoCard.getClass();
        if (!brandPagesInfoCard.equals(new BrandPagesInfoCard(null, 0L, 0L, null, 15, null))) {
            ArrayList arrayList = new ArrayList();
            for (AnyMessage anyMessage : brandPagesInfoCard.getInfo()) {
                ProtoAdapter<ImageInfoLayoutCard.ImageCardInfo> protoAdapter = ImageInfoLayoutCard.ImageCardInfo.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter) != null) {
                    ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) anyMessage.unpack(protoAdapter);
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
                    ImageInfoLayoutCard.Accessibility accessibility = imageCardInfo.getAccessibility();
                    String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
                    String str = alt_text == null ? "" : alt_text;
                    ImageInfoLayoutCard.Accessibility accessibility2 = imageCardInfo.getAccessibility();
                    String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
                    String str2 = alt_text_cta == null ? "" : alt_text_cta;
                    c cVar = this.frequencyCappingTransformer;
                    FrequencyCapping frequency_capping = imageCardInfo.getFrequency_capping();
                    if (frequency_capping == null) {
                        frequency_capping = new FrequencyCapping(false, null, null, 7, null);
                    }
                    in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar.transform(frequency_capping);
                    boolean is_manual_ads = imageCardInfo.getIs_manual_ads();
                    ClusterThemeType clusterThemeType = (ClusterThemeType) this.clusterThemeTypeTransformer.transform(imageCardInfo.getTheme_type());
                    c cVar2 = this.mediaInfoOverlayTransformer;
                    MediaInfoOverlay overlay = imageCardInfo.getOverlay();
                    if (overlay == null) {
                        overlay = new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null);
                    }
                    MediaInfoOverlayEntity mediaInfoOverlayEntity = (MediaInfoOverlayEntity) cVar2.transform(overlay);
                    String ad_unit_id = imageCardInfo.getAd_unit_id();
                    AdProviderType ad_provider_type = imageCardInfo.getAd_provider_type();
                    in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType = (!Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE) && Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE)) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None;
                    in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType2 = adProviderType;
                    c cVar3 = this.thirdPartyAdsTrackerTransformer;
                    ExternalMarketing external_marketing = imageCardInfo.getExternal_marketing();
                    if (external_marketing == null) {
                        external_marketing = new ExternalMarketing(null, null, null, 7, null);
                    }
                    arrayList.add(new GridImageItem(id, image_id, cta, entity_type, is_frequency_capping_enabled, null, str, str2, null, frequencyCapping, is_manual_ads, (ThirdPartyAdsTracker) cVar3.transform(external_marketing), null, null, adProviderType2, clusterThemeType, null, mediaInfoOverlayEntity, null, null, null, ad_unit_id, null, 6107392, null));
                } else {
                    ProtoAdapter<LotteInfoLayoutCard.LotteCardInfo> protoAdapter2 = LotteInfoLayoutCard.LotteCardInfo.ADAPTER;
                    if (anyMessage.unpackOrNull(protoAdapter2) != null) {
                        RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) this.remoteLottieEntityTransformer.transform((LotteInfoLayoutCard.LotteCardInfo) anyMessage.unpack(protoAdapter2));
                        if (remoteLottieEntity != null) {
                            arrayList.add(remoteLottieEntity);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new in.swiggy.android.tejas.commons.oldapi.models.restaurant.a(Long.valueOf(brandPagesInfoCard.getImage_max_duration()), Long.valueOf(brandPagesInfoCard.getLottie_max_duration()), arrayList);
            }
        }
        return null;
    }
}
