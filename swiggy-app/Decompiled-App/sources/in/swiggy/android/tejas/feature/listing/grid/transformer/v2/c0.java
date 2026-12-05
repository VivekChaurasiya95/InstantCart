package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ImageWidgetType;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c clusterThemeTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.gradient.a gradientStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaInfoOverlayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c overlayIconTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c slaDetailsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c thirdPartyAdsTrackerTransformer;

    public c0(in.swiggy.android.tejas.commons.transformers.c cVar, h0 h0Var, in.swiggy.android.tejas.commons.transformers.c cVar2, k0 k0Var, f fVar, f0 f0Var, in.swiggy.android.tejas.feature.scenes.grid.transformers.e eVar, in.swiggy.android.tejas.commons.gradient.a aVar, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.slaDetailsTransformer = h0Var;
        this.frequencyCappingTransformer = cVar2;
        this.textStyleTransformer = k0Var;
        this.clusterThemeTypeTransformer = fVar;
        this.overlayIconTransformer = f0Var;
        this.mediaInfoOverlayTransformer = eVar;
        this.gradientStyleTransformer = aVar;
        this.thirdPartyAdsTrackerTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String name;
        String name2;
        Dimension height;
        Dimension.RelativeDimensionReference reference;
        String name3;
        Dimension height2;
        Dimension height3;
        Dimension.Type type;
        String name4;
        Dimension width;
        Dimension.RelativeDimensionReference reference2;
        Dimension width2;
        Dimension width3;
        Dimension.Type type2;
        ImageInfoLayoutCard imageInfoLayoutCard = (ImageInfoLayoutCard) obj;
        imageInfoLayoutCard.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<ImageInfoLayoutCard.ImageCardInfo> it = imageInfoLayoutCard.getInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ImageInfoLayoutCard.ImageCardInfo next = it.next();
            List<GradientStyle> gradient_config = next.getGradient_config();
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
            Cta action = next.getAction();
            String link = action != null ? action.getLink() : null;
            String str = link == null ? "" : link;
            Cta action2 = next.getAction();
            String text = action2 != null ? action2.getText() : null;
            String str2 = text == null ? "" : text;
            Cta action3 = next.getAction();
            String type3 = action3 != null ? action3.getType() : null;
            CTA cta = new CTA(str, str2, type3 == null ? "" : type3, null, null, null, null, null, null, null, null, null, 4088, null);
            String id = next.getId();
            String image_id = next.getImage_id();
            String entity_type = next.getEntity_type();
            boolean is_frequency_capping_enabled = next.getIs_frequency_capping_enabled();
            in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
            Analytics analytics = next.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
            ImageInfoLayoutCard.Accessibility accessibility = next.getAccessibility();
            String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
            String str3 = alt_text == null ? "" : alt_text;
            ImageInfoLayoutCard.Accessibility accessibility2 = next.getAccessibility();
            String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
            String str4 = alt_text_cta == null ? "" : alt_text_cta;
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.slaDetailsTransformer;
            ImageInfoLayoutCard.SlaDetails sla_details = next.getSla_details();
            if (sla_details == null) {
                sla_details = new ImageInfoLayoutCard.SlaDetails(null, null, null, null, null, 31, null);
            }
            SlaDetails slaDetails = (SlaDetails) cVar2.transform(sla_details);
            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.frequencyCappingTransformer;
            FrequencyCapping frequency_capping = next.getFrequency_capping();
            if (frequency_capping == null) {
                frequency_capping = new FrequencyCapping(false, null, null, 7, null);
            }
            in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar3.transform(frequency_capping);
            boolean is_manual_ads = next.getIs_manual_ads();
            String description = next.getDescription();
            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.textStyleTransformer;
            ImageInfoLayoutCard.TextStyle description_style = next.getDescription_style();
            if (description_style == null) {
                description_style = new ImageInfoLayoutCard.TextStyle(null, null, null, null, null, 31, null);
            }
            TextStyle textStyle = (TextStyle) cVar4.transform(description_style);
            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.clusterThemeTypeTransformer;
            ThemeType theme_type = next.getTheme_type();
            if (theme_type == null) {
                theme_type = ThemeType.THEME_TYPE_INVALID.INSTANCE;
            }
            ClusterThemeType clusterThemeType = (ClusterThemeType) cVar5.transform(theme_type);
            AdProviderType ad_provider_type = next.getAd_provider_type();
            in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType = (!Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE) && Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE)) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None;
            in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType2 = adProviderType;
            in.swiggy.android.tejas.commons.transformers.c cVar6 = this.overlayIconTransformer;
            ImageInfoLayoutCard.OverlayIcon overlay_icon = next.getOverlay_icon();
            if (overlay_icon == null) {
                overlay_icon = new ImageInfoLayoutCard.OverlayIcon(null, null, null, null, null, null, null, 127, null);
            }
            OverlayIcon overlayIcon = (OverlayIcon) cVar6.transform(overlay_icon);
            in.swiggy.android.tejas.commons.transformers.c cVar7 = this.mediaInfoOverlayTransformer;
            MediaInfoOverlay overlay = next.getOverlay();
            if (overlay == null) {
                overlay = new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null);
            }
            MediaInfoOverlayEntity mediaInfoOverlayEntity = (MediaInfoOverlayEntity) cVar7.transform(overlay);
            String entity_id = next.getEntity_id();
            String ad_unit_id = next.getAd_unit_id();
            in.swiggy.android.tejas.commons.transformers.c cVar8 = this.thirdPartyAdsTrackerTransformer;
            ExternalMarketing external_marketing = next.getExternal_marketing();
            if (external_marketing == null) {
                external_marketing = new ExternalMarketing(null, null, null, 7, null);
            }
            arrayList.add(new GridImageItem(id, image_id, cta, entity_type, is_frequency_capping_enabled, analyticsData, str3, str4, slaDetails, frequencyCapping, is_manual_ads, (ThirdPartyAdsTracker) cVar8.transform(external_marketing), description, textStyle, adProviderType2, clusterThemeType, overlayIcon, mediaInfoOverlayEntity, mapN, null, entity_id, ad_unit_id, null, 4718592, null));
        }
        ImageInfoLayoutCard.ItemStyle style = imageInfoLayoutCard.getStyle();
        String str5 = "TYPE_INVALID";
        if (style == null || (width3 = style.getWidth()) == null || (type2 = width3.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = "TYPE_INVALID";
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        ImageInfoLayoutCard.ItemStyle style2 = imageInfoLayoutCard.getStyle();
        float value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float value_2 = (style2 == null || (width2 = style2.getWidth()) == null) ? 0.0f : width2.getValue_();
        ImageInfoLayoutCard.ItemStyle style3 = imageInfoLayoutCard.getStyle();
        String str6 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        if (style3 == null || (width = style3.getWidth()) == null || (reference2 = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        ImageInfoLayoutCard.ItemStyle style4 = imageInfoLayoutCard.getStyle();
        if (style4 != null && (height3 = style4.getHeight()) != null && (type = height3.getType()) != null && (name4 = DimensionTypeKt.getName(type)) != null) {
            str5 = name4;
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(str5);
        ImageInfoLayoutCard.ItemStyle style5 = imageInfoLayoutCard.getStyle();
        if (style5 != null && (height2 = style5.getHeight()) != null) {
            value_ = height2.getValue_();
        }
        ImageInfoLayoutCard.ItemStyle style6 = imageInfoLayoutCard.getStyle();
        if (style6 != null && (height = style6.getHeight()) != null && (reference = height.getReference()) != null && (name3 = DimensionTypeKt.getName(reference)) != null) {
            str6 = name3;
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(str6));
        String strName = dimension.getType().name();
        Dimension.Type.TYPE_INVALID type_invalid = Dimension.Type.TYPE_INVALID.INSTANCE;
        if (!Intrinsics.e(strName, DimensionTypeKt.getName(type_invalid)) && !Intrinsics.e(dimension.getType().name(), "UNRECOGNIZED") && !Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_invalid)) && !Intrinsics.e(dimension2.getType().name(), "UNRECOGNIZED")) {
            String strName2 = dimension.getType().name();
            Dimension.Type.TYPE_RELATIVE type_relative = Dimension.Type.TYPE_RELATIVE.INSTANCE;
            if ((!Intrinsics.e(strName2, DimensionTypeKt.getName(type_relative)) || (!Intrinsics.e(dimension.getReference().name(), "UNRECOGNIZED") && !Intrinsics.e(dimension.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)))) && ((!Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_relative)) || (!Intrinsics.e(dimension2.getReference().name(), "UNRECOGNIZED") && !Intrinsics.e(dimension2.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)))) && ((!Intrinsics.e(dimension.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE)) || !Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension2.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE))) && ((!Intrinsics.e(dimension.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE)) || dimension.getValue() <= 1.0f) && ((!Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension2.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE))) && !arrayList.isEmpty()))))) {
                ItemStyle itemStyle = new ItemStyle(dimension, dimension2, null, null, null, null, 60, null);
                ImageInfoLayoutCard.WidgetType widget_type = imageInfoLayoutCard.getWidget_type();
                return new GridImageSection(arrayList, itemStyle, Intrinsics.e(widget_type, ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_IMAGE_WITH_TEXT.INSTANCE) ? ImageWidgetType.IMAGE_WITH_TEXT : Intrinsics.e(widget_type, ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION.INSTANCE) ? ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION : ImageWidgetType.INVALID);
            }
        }
        return null;
    }
}
