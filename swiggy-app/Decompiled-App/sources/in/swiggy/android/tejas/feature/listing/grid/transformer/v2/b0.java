package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c clusterThemeTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaInfoOverlayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c overlayIconTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c scaleTypeEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c slaDetailsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c thirdPartyAdsTrackerTransformer;

    public b0(in.swiggy.android.tejas.commons.transformers.c cVar, h0 h0Var, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar, k0 k0Var, f fVar, f0 f0Var, in.swiggy.android.tejas.feature.scenes.grid.transformers.e eVar, in.swiggy.android.tejas.feature.scenes.grid.transformers.f fVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.slaDetailsTransformer = h0Var;
        this.frequencyCappingTransformer = cVar2;
        this.thirdPartyAdsTrackerTransformer = aVar;
        this.textStyleTransformer = k0Var;
        this.clusterThemeTypeTransformer = fVar;
        this.overlayIconTransformer = f0Var;
        this.mediaInfoOverlayTransformer = eVar;
        this.scaleTypeEntityTransformer = fVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String name;
        String name2;
        ImageWidgetType imageWidgetType;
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
        GridWidget gridWidget = (GridWidget) obj;
        gridWidget.getClass();
        ImageInfoLayoutCard image_grid_cards = gridWidget.getImage_grid_cards();
        if (image_grid_cards == null) {
            image_grid_cards = new ImageInfoLayoutCard(null, null, null, null, 15, null);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ImageInfoLayoutCard.ImageCardInfo> it = image_grid_cards.getInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ImageInfoLayoutCard.ImageCardInfo next = it.next();
            Cta action = next.getAction();
            String link = action != null ? action.getLink() : null;
            if (link == null) {
                link = "";
            }
            Cta action2 = next.getAction();
            String text = action2 != null ? action2.getText() : null;
            if (text == null) {
                text = "";
            }
            Cta action3 = next.getAction();
            String type3 = action3 != null ? action3.getType() : null;
            if (type3 == null) {
                type3 = "";
            }
            CTA cta = new CTA(link, text, type3, null, null, null, null, null, null, null, null, null, 4088, null);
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
            String str = alt_text == null ? "" : alt_text;
            ImageInfoLayoutCard.Accessibility accessibility2 = next.getAccessibility();
            String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
            String str2 = alt_text_cta == null ? "" : alt_text_cta;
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
            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.thirdPartyAdsTrackerTransformer;
            ExternalMarketing external_marketing = next.getExternal_marketing();
            if (external_marketing == null) {
                external_marketing = new ExternalMarketing(null, null, null, 7, null);
            }
            ThirdPartyAdsTracker thirdPartyAdsTracker = (ThirdPartyAdsTracker) cVar4.transform(external_marketing);
            AdProviderType ad_provider_type = next.getAd_provider_type();
            in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType = (!Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE) && Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE)) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None;
            in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType2 = adProviderType;
            String text2 = cta.getText();
            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.textStyleTransformer;
            ImageInfoLayoutCard.TextStyle description_style = next.getDescription_style();
            if (description_style == null) {
                description_style = new ImageInfoLayoutCard.TextStyle(null, null, null, null, null, 31, null);
            }
            TextStyle textStyle = (TextStyle) cVar5.transform(description_style);
            in.swiggy.android.tejas.commons.transformers.c cVar6 = this.clusterThemeTypeTransformer;
            ThemeType theme_type = next.getTheme_type();
            if (theme_type == null) {
                theme_type = ThemeType.THEME_TYPE_INVALID.INSTANCE;
            }
            ClusterThemeType clusterThemeType = (ClusterThemeType) cVar6.transform(theme_type);
            in.swiggy.android.tejas.commons.transformers.c cVar7 = this.overlayIconTransformer;
            ImageInfoLayoutCard.OverlayIcon overlay_icon = next.getOverlay_icon();
            if (overlay_icon == null) {
                overlay_icon = new ImageInfoLayoutCard.OverlayIcon(null, null, null, null, null, null, null, 127, null);
            }
            OverlayIcon overlayIcon = (OverlayIcon) cVar7.transform(overlay_icon);
            in.swiggy.android.tejas.commons.transformers.c cVar8 = this.mediaInfoOverlayTransformer;
            MediaInfoOverlay overlay = next.getOverlay();
            if (overlay == null) {
                overlay = new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null);
            }
            arrayList.add(new GridImageItem(id, image_id, cta, entity_type, is_frequency_capping_enabled, analyticsData, str, str2, slaDetails, frequencyCapping, is_manual_ads, thirdPartyAdsTracker, text2, textStyle, adProviderType2, clusterThemeType, overlayIcon, (MediaInfoOverlayEntity) cVar8.transform(overlay), null, (ScaleTypeEntity) this.scaleTypeEntityTransformer.transform(next.getScale_type()), next.getEntity_id(), next.getAd_unit_id(), null, 4456448, null));
        }
        ImageInfoLayoutCard.ItemStyle style = image_grid_cards.getStyle();
        String str3 = "TYPE_INVALID";
        if (style == null || (width3 = style.getWidth()) == null || (type2 = width3.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = "TYPE_INVALID";
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        ImageInfoLayoutCard.ItemStyle style2 = image_grid_cards.getStyle();
        float value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float value_2 = (style2 == null || (width2 = style2.getWidth()) == null) ? 0.0f : width2.getValue_();
        ImageInfoLayoutCard.ItemStyle style3 = image_grid_cards.getStyle();
        if (style3 == null || (width = style3.getWidth()) == null || (reference2 = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        String str4 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        ImageInfoLayoutCard.ItemStyle style4 = image_grid_cards.getStyle();
        if (style4 != null && (height3 = style4.getHeight()) != null && (type = height3.getType()) != null && (name4 = DimensionTypeKt.getName(type)) != null) {
            str3 = name4;
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(str3);
        ImageInfoLayoutCard.ItemStyle style5 = image_grid_cards.getStyle();
        if (style5 != null && (height2 = style5.getHeight()) != null) {
            value_ = height2.getValue_();
        }
        ImageInfoLayoutCard.ItemStyle style6 = image_grid_cards.getStyle();
        if (style6 != null && (height = style6.getHeight()) != null && (reference = height.getReference()) != null && (name3 = DimensionTypeKt.getName(reference)) != null) {
            str4 = name3;
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(str4));
        String strName = dimension.getType().name();
        Dimension.Type.TYPE_INVALID type_invalid = Dimension.Type.TYPE_INVALID.INSTANCE;
        if (!Intrinsics.e(strName, DimensionTypeKt.getName(type_invalid)) && !Intrinsics.e(dimension.getType().name(), "UNRECOGNIZED") && !Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_invalid)) && !Intrinsics.e(dimension2.getType().name(), "UNRECOGNIZED")) {
            String strName2 = dimension.getType().name();
            Dimension.Type.TYPE_RELATIVE type_relative = Dimension.Type.TYPE_RELATIVE.INSTANCE;
            if ((!Intrinsics.e(strName2, DimensionTypeKt.getName(type_relative)) || (!Intrinsics.e(dimension.getReference().name(), "UNRECOGNIZED") && !Intrinsics.e(dimension.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)))) && ((!Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_relative)) || (!Intrinsics.e(dimension2.getReference().name(), "UNRECOGNIZED") && !Intrinsics.e(dimension2.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE)))) && ((!Intrinsics.e(dimension.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE)) || !Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension2.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE))) && ((!Intrinsics.e(dimension.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE)) || dimension.getValue() <= 1.0f) && ((!Intrinsics.e(dimension2.getType().name(), DimensionTypeKt.getName(type_relative)) || !Intrinsics.e(dimension2.getReference().name(), DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE))) && !arrayList.isEmpty()))))) {
                ItemStyle itemStyle = new ItemStyle(dimension, dimension2, null, null, null, null, 60, null);
                ImageInfoLayoutCard.WidgetType widget_type = image_grid_cards.getWidget_type();
                if (Intrinsics.e(widget_type, ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_IMAGE_WITH_TEXT.INSTANCE)) {
                    imageWidgetType = ImageWidgetType.IMAGE_WITH_TEXT;
                } else {
                    imageWidgetType = Intrinsics.e(widget_type, ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_IMAGE_WITH_TEXT_AND_SELECTION.INSTANCE) ? ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION : ImageWidgetType.INVALID;
                }
                return new GridImageSection(arrayList, itemStyle, imageWidgetType);
            }
        }
        return null;
    }
}
