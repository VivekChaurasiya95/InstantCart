package in.swiggy.android.tejas.feature.listing.trackImmersiveAds;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicWidgetConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c remoteLottieEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c videoCardTransformer;

    public e(in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d dVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.feature.home.transformers.multicreative.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.feature.dynamicwidget.transformer.b bVar) {
        cVar.getClass();
        cVar3.getClass();
        this.remoteLottieEntityTransformer = dVar;
        this.analyticsTransformer = cVar;
        this.videoCardTransformer = cVar2;
        this.ctaTransformer = cVar3;
        this.dynamicWidgetConfigTransformer = bVar;
    }

    public static ThemeType a(com.swiggy.gandalf.widgets.v2.ThemeType themeType) {
        return Intrinsics.e(themeType, com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK.INSTANCE) ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MediaInfoLayoutCard mediaInfoLayoutCard = (MediaInfoLayoutCard) obj;
        mediaInfoLayoutCard.getClass();
        if (!mediaInfoLayoutCard.equals(new MediaInfoLayoutCard(null, null, null, null, 0, null, 0, null, 255, null))) {
            ArrayList arrayList = new ArrayList();
            for (AnyMessage anyMessage : mediaInfoLayoutCard.getInfo()) {
                ProtoAdapter<ImageInfoLayoutCard.ImageCardInfo> protoAdapter = ImageInfoLayoutCard.ImageCardInfo.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter) != null) {
                    ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) anyMessage.unpack(protoAdapter);
                    ExternalMarketing external_marketing = imageCardInfo.getExternal_marketing();
                    String pixel_seen_url = external_marketing != null ? external_marketing.getPixel_seen_url() : null;
                    if (pixel_seen_url == null) {
                        pixel_seen_url = "";
                    }
                    ExternalMarketing external_marketing2 = imageCardInfo.getExternal_marketing();
                    String pixel_click_url = external_marketing2 != null ? external_marketing2.getPixel_click_url() : null;
                    if (pixel_click_url == null) {
                        pixel_click_url = "";
                    }
                    ThirdPartyAdsTracker thirdPartyAdsTracker = new ThirdPartyAdsTracker(pixel_seen_url, pixel_click_url);
                    String id = imageCardInfo.getId();
                    String image_id = imageCardInfo.getImage_id();
                    in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
                    Cta action = imageCardInfo.getAction();
                    if (action == null) {
                        action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                    }
                    CTA cta = (CTA) cVar.transform(action);
                    String entity_type = imageCardInfo.getEntity_type();
                    boolean is_frequency_capping_enabled = imageCardInfo.getIs_frequency_capping_enabled();
                    in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
                    Analytics analytics = imageCardInfo.getAnalytics();
                    if (analytics == null) {
                        analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                    }
                    AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
                    ImageInfoLayoutCard.Accessibility accessibility = imageCardInfo.getAccessibility();
                    String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
                    String str = alt_text == null ? "" : alt_text;
                    ImageInfoLayoutCard.Accessibility accessibility2 = imageCardInfo.getAccessibility();
                    String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
                    arrayList.add(new b(id, image_id, cta, entity_type, is_frequency_capping_enabled, analyticsData, str, alt_text_cta == null ? "" : alt_text_cta, imageCardInfo.getThumbnail(), imageCardInfo.getTitle(), imageCardInfo.getSub_title(), imageCardInfo.getTitle_icon(), imageCardInfo.getAspect_ratio(), Integer.valueOf(imageCardInfo.getAuto_scroll_timer()), imageCardInfo.getBackground_image(), thirdPartyAdsTracker, a(imageCardInfo.getTheme_type()), Intrinsics.e(imageCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None, imageCardInfo.getAd_unit_id()));
                } else {
                    ProtoAdapter<LotteInfoLayoutCard.LotteCardInfo> protoAdapter2 = LotteInfoLayoutCard.LotteCardInfo.ADAPTER;
                    if (anyMessage.unpackOrNull(protoAdapter2) != null) {
                        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = (LotteInfoLayoutCard.LotteCardInfo) anyMessage.unpack(protoAdapter2);
                        RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) this.remoteLottieEntityTransformer.transform(lotteCardInfo);
                        if (remoteLottieEntity != null) {
                            ExternalMarketing external_marketing3 = lotteCardInfo.getExternal_marketing();
                            String pixel_seen_url2 = external_marketing3 != null ? external_marketing3.getPixel_seen_url() : null;
                            if (pixel_seen_url2 == null) {
                                pixel_seen_url2 = "";
                            }
                            ExternalMarketing external_marketing4 = lotteCardInfo.getExternal_marketing();
                            String pixel_click_url2 = external_marketing4 != null ? external_marketing4.getPixel_click_url() : null;
                            ThirdPartyAdsTracker thirdPartyAdsTracker2 = new ThirdPartyAdsTracker(pixel_seen_url2, pixel_click_url2 != null ? pixel_click_url2 : "");
                            String id2 = lotteCardInfo.getId();
                            String lotte_url = lotteCardInfo.getLotte_url();
                            List<DynamicInfoV2> dynamicInfoV2 = remoteLottieEntity.getData().getDynamicInfoV2();
                            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.analyticsTransformer;
                            Analytics analytics2 = lotteCardInfo.getAnalytics();
                            if (analytics2 == null) {
                                analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                            }
                            AnalyticsData analyticsData2 = (AnalyticsData) cVar3.transform(analytics2);
                            String thumbnail = lotteCardInfo.getThumbnail();
                            String title = lotteCardInfo.getTitle();
                            String sub_title = lotteCardInfo.getSub_title();
                            String title_icon = lotteCardInfo.getTitle_icon();
                            int auto_scroll_timer = lotteCardInfo.getAuto_scroll_timer();
                            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.ctaTransformer;
                            Cta action2 = lotteCardInfo.getAction();
                            if (action2 == null) {
                                action2 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                            }
                            CTA cta2 = (CTA) cVar4.transform(action2);
                            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.ctaTransformer;
                            Cta banner_cta = lotteCardInfo.getBanner_cta();
                            if (banner_cta == null) {
                                banner_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                            }
                            arrayList.add(new c(id2, lotte_url, cta2, (CTA) cVar5.transform(banner_cta), lotteCardInfo.getEntity_type(), lotteCardInfo.getIs_frequency_capping_enabled(), analyticsData2, lotteCardInfo.getLotte_style(), thumbnail, title, sub_title, title_icon, auto_scroll_timer, dynamicInfoV2, thirdPartyAdsTracker2, a(lotteCardInfo.getTheme_type())));
                        }
                    } else {
                        ProtoAdapter<VideoCardInfo> protoAdapter3 = VideoCardInfo.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter3) != null) {
                            VideoCardInfo videoCardInfo = (VideoCardInfo) anyMessage.unpack(protoAdapter3);
                            VideoCard videoCard = (VideoCard) this.videoCardTransformer.transform(videoCardInfo);
                            if (videoCard != null) {
                                ExternalMarketing external_marketing5 = videoCardInfo.getExternal_marketing();
                                String pixel_seen_url3 = external_marketing5 != null ? external_marketing5.getPixel_seen_url() : null;
                                if (pixel_seen_url3 == null) {
                                    pixel_seen_url3 = "";
                                }
                                ExternalMarketing external_marketing6 = videoCardInfo.getExternal_marketing();
                                String pixel_click_url3 = external_marketing6 != null ? external_marketing6.getPixel_click_url() : null;
                                ThirdPartyAdsTracker thirdPartyAdsTracker3 = new ThirdPartyAdsTracker(pixel_seen_url3, pixel_click_url3 != null ? pixel_click_url3 : "");
                                in.swiggy.android.tejas.commons.transformers.c cVar6 = this.ctaTransformer;
                                Cta cta3 = videoCardInfo.getCta();
                                if (cta3 == null) {
                                    cta3 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                                }
                                videoCard.setCta((CTA) cVar6.transform(cta3));
                                videoCard.setTitle(videoCardInfo.getTitle());
                                videoCard.setSubTitle(videoCardInfo.getSub_title());
                                videoCard.setTitleIcon(videoCardInfo.getTitle_icon());
                                videoCard.setFallbackImageId(videoCardInfo.getFallback_image_id());
                                videoCard.setAutoScrollTimer(Integer.valueOf(videoCardInfo.getAuto_scroll_timer()));
                                videoCard.setExternalMarketing(thirdPartyAdsTracker3);
                                videoCard.setThemeType(a(videoCardInfo.getTheme_type()));
                                arrayList.add(videoCard);
                            }
                        } else {
                            ProtoAdapter<DynamicCreativeInfoCard> protoAdapter4 = DynamicCreativeInfoCard.ADAPTER;
                            if (anyMessage.unpackOrNull(protoAdapter4) != null) {
                                DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) anyMessage.unpack(protoAdapter4);
                                in.swiggy.android.tejas.commons.transformers.c cVar7 = this.dynamicWidgetConfigTransformer;
                                DynamicWidget dynamic_widget = dynamicCreativeInfoCard.getDynamic_widget();
                                if (dynamic_widget == null) {
                                    dynamic_widget = new DynamicWidget(null, null, null, null, null, null, 63, null);
                                }
                                DynamicWidgetConfig dynamicWidgetConfig = (DynamicWidgetConfig) cVar7.transform(dynamic_widget);
                                if (dynamicWidgetConfig != null) {
                                    ExternalMarketing external_marketing7 = dynamicCreativeInfoCard.getExternal_marketing();
                                    String pixel_seen_url4 = external_marketing7 != null ? external_marketing7.getPixel_seen_url() : null;
                                    if (pixel_seen_url4 == null) {
                                        pixel_seen_url4 = "";
                                    }
                                    ExternalMarketing external_marketing8 = dynamicCreativeInfoCard.getExternal_marketing();
                                    String pixel_click_url4 = external_marketing8 != null ? external_marketing8.getPixel_click_url() : null;
                                    ThirdPartyAdsTracker thirdPartyAdsTracker4 = new ThirdPartyAdsTracker(pixel_seen_url4, pixel_click_url4 != null ? pixel_click_url4 : "");
                                    in.swiggy.android.tejas.commons.transformers.c cVar8 = this.ctaTransformer;
                                    Cta action3 = dynamicCreativeInfoCard.getAction();
                                    if (action3 == null) {
                                        action3 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                                    }
                                    CTA cta4 = (CTA) cVar8.transform(action3);
                                    in.swiggy.android.tejas.commons.transformers.c cVar9 = this.analyticsTransformer;
                                    Analytics analytics3 = dynamicCreativeInfoCard.getAnalytics();
                                    if (analytics3 == null) {
                                        analytics3 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                                    }
                                    arrayList.add(new a(dynamicWidgetConfig, cta4, (AnalyticsData) cVar9.transform(analytics3), dynamicCreativeInfoCard.getTitle(), dynamicCreativeInfoCard.getSub_title(), dynamicCreativeInfoCard.getTitle_icon(), Integer.valueOf(dynamicCreativeInfoCard.getAuto_scroll_timer()), dynamicCreativeInfoCard.getBackground_image(), thirdPartyAdsTracker4, a(dynamicCreativeInfoCard.getTheme_type())));
                                }
                            }
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new f(arrayList, mediaInfoLayoutCard.getAspect_ratio(), mediaInfoLayoutCard.getFab_timer(), mediaInfoLayoutCard.getInitial_banner_position(), Intrinsics.e(mediaInfoLayoutCard.getMedia_grid_layout_type(), MediaInfoLayoutCard.MediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED.INSTANCE) ? TrackMediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED : TrackMediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK);
            }
        }
        return null;
    }
}
