package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FooterOverlay;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.GyroConfig;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import com.swiggy.presentation.dinersone.v1.DynamicBanner;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.h0;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.o;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.r;
import in.swiggy.android.tejas.feature.scenes.grid.transformers.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c clusterThemeTypeTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c dimensionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.c dinersoneDynamicBannerFactory;

    @NotNull
    private final c dynamicCreativeConfigTransformer;

    @NotNull
    private final c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.gradient.a gradientStyleTransformer;

    @NotNull
    private final o gridBorderStyleTransformer;

    @NotNull
    private final c gyroConfigTransformerV2;

    @NotNull
    private final c mediaInfoOverlayTransformer;

    @NotNull
    private final c remoteLottieEntityTransformer;

    @NotNull
    private final c slaDetailsTransformer;

    @NotNull
    private final c thirdPartyAdsTrackerTransformer;

    @NotNull
    private final c videoCardTransformer;

    public b(d dVar, c cVar, c cVar2, in.swiggy.android.tejas.feature.home.transformers.multicreative.c cVar3, in.swiggy.android.tejas.feature.dynamicwidget.transformer.a aVar, c cVar4, h0 h0Var, c cVar5, f fVar, e eVar, in.swiggy.android.tejas.commons.gradient.a aVar2, o oVar, r rVar, in.swiggy.android.imshoppinglist.databinding.f fVar2, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar3) {
        cVar.getClass();
        cVar2.getClass();
        cVar4.getClass();
        cVar5.getClass();
        this.remoteLottieEntityTransformer = dVar;
        this.dimensionTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.videoCardTransformer = cVar3;
        this.dynamicCreativeConfigTransformer = aVar;
        this.ctaTransformer = cVar4;
        this.slaDetailsTransformer = h0Var;
        this.frequencyCappingTransformer = cVar5;
        this.clusterThemeTypeTransformer = fVar;
        this.mediaInfoOverlayTransformer = eVar;
        this.gradientStyleTransformer = aVar2;
        this.gridBorderStyleTransformer = oVar;
        this.gyroConfigTransformerV2 = rVar;
        this.dinersoneDynamicBannerFactory = fVar2;
        this.thirdPartyAdsTrackerTransformer = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0389  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final GridMediaSection transform(MediaInfoLayoutCard mediaInfoLayoutCard) {
        ItemStyle itemStyle;
        Cta cta;
        BottomOverlay bottomOverlay;
        ThemeType theme;
        TextInfo subtitle;
        TextInfo title;
        mediaInfoLayoutCard.getClass();
        if (!mediaInfoLayoutCard.equals(new MediaInfoLayoutCard(null, null, null, null, 0, null, 0, null, 255, null))) {
            ArrayList arrayList = new ArrayList();
            for (AnyMessage anyMessage : mediaInfoLayoutCard.getInfo()) {
                ProtoAdapter<ImageInfoLayoutCard.ImageCardInfo> protoAdapter = ImageInfoLayoutCard.ImageCardInfo.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter) != null) {
                    ImageInfoLayoutCard.ImageCardInfo imageCardInfo = (ImageInfoLayoutCard.ImageCardInfo) anyMessage.unpack(protoAdapter);
                    List<GradientStyle> gradient_config = imageCardInfo.getGradient_config();
                    ArrayList arrayList2 = new ArrayList();
                    for (GradientStyle gradientStyle : gradient_config) {
                        this.gradientStyleTransformer.getClass();
                        in.swiggy.android.tejas.commons.gradient.GradientStyle gradientStyleA = in.swiggy.android.tejas.commons.gradient.a.a(gradientStyle);
                        Pair pair = gradientStyleA != null ? new Pair(Integer.valueOf(gradientStyleA.getType()), gradientStyleA) : null;
                        if (pair != null) {
                            arrayList2.add(pair);
                        }
                    }
                    Map mapN = p0.n(arrayList2);
                    imageCardInfo.getGradient_config();
                    Cta action = imageCardInfo.getAction();
                    String link = action != null ? action.getLink() : null;
                    String str = link == null ? "" : link;
                    Cta action2 = imageCardInfo.getAction();
                    String text = action2 != null ? action2.getText() : null;
                    String str2 = text == null ? "" : text;
                    Cta action3 = imageCardInfo.getAction();
                    String type = action3 != null ? action3.getType() : null;
                    CTA cta2 = new CTA(str, str2, type == null ? "" : type, null, null, null, null, null, null, null, null, null, 4088, null);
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
                    boolean is_manual_ads = imageCardInfo.getIs_manual_ads();
                    ClusterThemeType clusterThemeType = (ClusterThemeType) this.clusterThemeTypeTransformer.transform(imageCardInfo.getTheme_type());
                    c cVar4 = this.mediaInfoOverlayTransformer;
                    MediaInfoOverlay overlay = imageCardInfo.getOverlay();
                    if (overlay == null) {
                        overlay = new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null);
                    }
                    MediaInfoOverlayEntity mediaInfoOverlayEntity = (MediaInfoOverlayEntity) cVar4.transform(overlay);
                    AdProviderType ad_provider_type = imageCardInfo.getAd_provider_type();
                    in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType = (!Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE) && Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE)) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None;
                    in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType2 = adProviderType;
                    c cVar5 = this.thirdPartyAdsTrackerTransformer;
                    ExternalMarketing external_marketing = imageCardInfo.getExternal_marketing();
                    if (external_marketing == null) {
                        external_marketing = new ExternalMarketing(null, null, null, 7, null);
                    }
                    ThirdPartyAdsTracker thirdPartyAdsTracker = (ThirdPartyAdsTracker) cVar5.transform(external_marketing);
                    String entity_id = imageCardInfo.getEntity_id();
                    String ad_unit_id = imageCardInfo.getAd_unit_id();
                    c cVar6 = this.ctaTransformer;
                    FooterOverlay footer_overlay = imageCardInfo.getFooter_overlay();
                    if (footer_overlay == null || (cta = footer_overlay.getCta()) == null) {
                        cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                    }
                    CTA cta3 = (CTA) cVar6.transform(cta);
                    if (cta3 != null) {
                        FooterOverlay footer_overlay2 = imageCardInfo.getFooter_overlay();
                        if (footer_overlay2 == null || (theme = footer_overlay2.getTheme()) == null) {
                            theme = ThemeType.THEME_TYPE_INVALID.INSTANCE;
                        }
                        in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType = Intrinsics.e(theme, ThemeType.THEME_TYPE_DARK.INSTANCE) ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK : in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT;
                        FooterOverlay footer_overlay3 = imageCardInfo.getFooter_overlay();
                        String info = (footer_overlay3 == null || (title = footer_overlay3.getTitle()) == null) ? null : title.getInfo();
                        if (info == null) {
                            info = "";
                        }
                        FooterOverlay footer_overlay4 = imageCardInfo.getFooter_overlay();
                        String info2 = (footer_overlay4 == null || (subtitle = footer_overlay4.getSubtitle()) == null) ? null : subtitle.getInfo();
                        if (info2 == null) {
                            info2 = "";
                        }
                        bottomOverlay = new BottomOverlay(cta3, themeType, info, info2);
                    } else {
                        bottomOverlay = null;
                    }
                    arrayList.add(new GridImageItem(id, image_id, cta2, entity_type, is_frequency_capping_enabled, analyticsData, str3, str4, slaDetails, frequencyCapping, is_manual_ads, thirdPartyAdsTracker, null, null, adProviderType2, clusterThemeType, null, mediaInfoOverlayEntity, mapN, null, entity_id, ad_unit_id, bottomOverlay, 602112, null));
                } else {
                    ProtoAdapter<LotteInfoLayoutCard.LotteCardInfo> protoAdapter2 = LotteInfoLayoutCard.LotteCardInfo.ADAPTER;
                    if (anyMessage.unpackOrNull(protoAdapter2) != null) {
                        RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) this.remoteLottieEntityTransformer.transform((LotteInfoLayoutCard.LotteCardInfo) anyMessage.unpack(protoAdapter2));
                        if (remoteLottieEntity != null) {
                            arrayList.add(remoteLottieEntity);
                        }
                    } else {
                        ProtoAdapter<VideoCardInfo> protoAdapter3 = VideoCardInfo.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter3) != null) {
                            VideoCardInfo videoCardInfo = (VideoCardInfo) anyMessage.unpack(protoAdapter3);
                            VideoCard videoCard = (VideoCard) this.videoCardTransformer.transform(videoCardInfo);
                            if (videoCard != null) {
                                c cVar7 = this.ctaTransformer;
                                Cta cta4 = videoCardInfo.getCta();
                                if (cta4 == null) {
                                    cta4 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                                }
                                videoCard.setCta((CTA) cVar7.transform(cta4));
                                arrayList.add(videoCard);
                            }
                        } else {
                            ProtoAdapter<DynamicCreativeInfoCard> protoAdapter4 = DynamicCreativeInfoCard.ADAPTER;
                            if (anyMessage.unpackOrNull(protoAdapter4) != null) {
                                DynamicCreativeConfig dynamicCreativeConfig = (DynamicCreativeConfig) this.dynamicCreativeConfigTransformer.transform((DynamicCreativeInfoCard) anyMessage.unpack(protoAdapter4));
                                if (dynamicCreativeConfig != null) {
                                    arrayList.add(dynamicCreativeConfig);
                                }
                            } else {
                                in.swiggy.android.imshoppinglist.databinding.f fVar = (in.swiggy.android.imshoppinglist.databinding.f) this.dinersoneDynamicBannerFactory;
                                fVar.getClass();
                                ProtoAdapter<DynamicBanner> protoAdapter5 = DynamicBanner.ADAPTER;
                                DynamicBannerEntity dynamicBannerEntity = anyMessage.unpackOrNull(protoAdapter5) != null ? (DynamicBannerEntity) ((in.swiggy.android.transformersPlugin.feature.home.transformers.eatapp.b) fVar.b).transform((DynamicBanner) anyMessage.unpack(protoAdapter5)) : null;
                                if (dynamicBannerEntity != null) {
                                    arrayList.add(dynamicBannerEntity);
                                }
                            }
                        }
                    }
                }
            }
            MediaInfoLayoutCard.ItemStyle style = mediaInfoLayoutCard.getStyle();
            if (style == null) {
                style = new MediaInfoLayoutCard.ItemStyle(null, null, null, null, null, null, null, 127, null);
            }
            if (style.equals(new MediaInfoLayoutCard.ItemStyle(null, null, null, null, null, null, null, 127, null))) {
                itemStyle = null;
            } else {
                c cVar8 = this.dimensionTransformer;
                Dimension width = style.getWidth();
                if (width == null) {
                    width = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
                }
                in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar8.transform(width);
                c cVar9 = this.dimensionTransformer;
                Dimension height = style.getHeight();
                if (height == null) {
                    height = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
                }
                in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar9.transform(height);
                if (dimension == null || dimension2 == null) {
                    itemStyle = null;
                } else {
                    ProtoDimensionUtil protoDimensionUtil = ProtoDimensionUtil.INSTANCE;
                    if (protoDimensionUtil.isTypeInvalid(dimension, dimension2) || protoDimensionUtil.isRelativeInvalid(dimension, dimension2) || protoDimensionUtil.isRelativeLoop(dimension, dimension2)) {
                        itemStyle = null;
                    } else {
                        BorderStyle border_style = style.getBorder_style();
                        if (border_style == null) {
                            border_style = new BorderStyle(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255, null);
                        }
                        WidgetBorder widgetBorder = new WidgetBorder(border_style.getColor(), border_style.getHeight());
                        CornerRadius corner_radius = style.getCorner_radius();
                        if (corner_radius == null) {
                            corner_radius = new CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
                        }
                        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius = new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right());
                        o oVar = this.gridBorderStyleTransformer;
                        Layout.WidgetBorderStyle widget_border_style = style.getWidget_border_style();
                        if (widget_border_style == null) {
                            widget_border_style = new Layout.WidgetBorderStyle(null, null, null, null, null, 31, null);
                        }
                        oVar.getClass();
                        WidgetBorderStyle widgetBorderStyleA = o.a(widget_border_style);
                        c cVar10 = this.gyroConfigTransformerV2;
                        GyroConfig gyro_config = style.getGyro_config();
                        if (gyro_config == null) {
                            gyro_config = new GyroConfig(false, null, 0, null, null, 31, null);
                        }
                        itemStyle = new ItemStyle(dimension, dimension2, widgetBorder, cornerRadius, widgetBorderStyleA, (GridGyroConfig) cVar10.transform(gyro_config));
                    }
                }
            }
            if (itemStyle != null && !arrayList.isEmpty()) {
                return new GridMediaSection(arrayList, itemStyle);
            }
        }
        return null;
    }
}
