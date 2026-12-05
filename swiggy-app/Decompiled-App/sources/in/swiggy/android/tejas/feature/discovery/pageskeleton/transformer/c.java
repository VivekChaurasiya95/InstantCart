package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BottomBar;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.DynamicValue;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemsOrientation;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarLottieDynamicConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarOverlay;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarVariant;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.accessibility.transformers.a accessibilityTransformer;

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final b bottomBarOverlayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bottomBarThemeConfigTransformer;

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.b dynamicTooltipTransformer;

    @NotNull
    private final FontTransformer fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.multicreative.a itemStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.egregiouscart.transformer.h lottieStyleTransformer;

    public c(in.swiggy.android.tejas.feature.listing.accessibility.transformers.a aVar, in.swiggy.android.tejas.feature.egregiouscart.transformer.h hVar, AnalyticsTransformer analyticsTransformer, in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar2, FontTransformer fontTransformer, ContainerStyleV2Transformer containerStyleV2Transformer, b bVar, in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d dVar, in.swiggy.android.tejas.commons.transformers.b bVar2) {
        aVar.getClass();
        this.accessibilityTransformer = aVar;
        this.lottieStyleTransformer = hVar;
        this.analyticsTransformer = analyticsTransformer;
        this.itemStyleTransformer = aVar2;
        this.fontTransformer = fontTransformer;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.bottomBarOverlayTransformer = bVar;
        this.bottomBarThemeConfigTransformer = dVar;
        this.dynamicTooltipTransformer = bVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ArrayList transform(BottomBar bottomBar) {
        BottomBarType bottomBarType;
        BottomBarVariant bottomBarVariant;
        String value_;
        BottomBarType bottomBarType2;
        AnalyticsData analyticsDataTransform;
        bottomBar.getClass();
        ArrayList arrayList = new ArrayList();
        List<BottomBar.Options> options = bottomBar.getOptions();
        if (options != null) {
            Iterator it = options.iterator();
            while (it.hasNext()) {
                BottomBar.Options options2 = (BottomBar.Options) it.next();
                BottomBar.Options.Type type = options2.getType();
                if (Intrinsics.e(type, BottomBar.Options.Type.TYPE_EXPANDABLE_HORIZONTAL.INSTANCE)) {
                    bottomBarType = BottomBarType.TYPE_EXPANDABLE_HORIZONTAL;
                } else if (Intrinsics.e(type, BottomBar.Options.Type.TYPE_EXPANDABLE_VERTICAL.INSTANCE)) {
                    bottomBarType = BottomBarType.TYPE_EXPANDABLE_VERTICAL;
                } else if (Intrinsics.e(type, BottomBar.Options.Type.TYPE_INLINE.INSTANCE)) {
                    bottomBarType = BottomBarType.TYPE_INLINE;
                } else if (Intrinsics.e(type, BottomBar.Options.Type.TYPE_FULL_IMAGE.INSTANCE)) {
                    bottomBarType = BottomBarType.TYPE_FULL_IMAGE;
                } else {
                    bottomBarType = Intrinsics.e(type, BottomBar.Options.Type.TYPE_FLICKER.INSTANCE) ? BottomBarType.TYPE_FLICKER : BottomBarType.TYPE_INVALID;
                }
                BottomBarType bottomBarType3 = bottomBarType;
                Cta cta = options2.getCta();
                String link = cta != null ? cta.getLink() : null;
                String str = link == null ? "" : link;
                Cta cta2 = options2.getCta();
                String text = cta2 != null ? cta2.getText() : null;
                String str2 = text == null ? "" : text;
                Cta cta3 = options2.getCta();
                String type2 = cta3 != null ? cta3.getType() : null;
                CTA cta4 = new CTA(str, str2, type2 == null ? "" : type2, null, null, null, null, null, null, null, null, null, 4088, null);
                in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar = this.itemStyleTransformer;
                ImageInfoLayoutCard.ItemStyle item_style = options2.getItem_style();
                if (item_style == null) {
                    item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
                }
                aVar.getClass();
                ItemStyle itemStyleA = in.swiggy.android.tejas.feature.home.transformers.multicreative.a.a(item_style);
                String selected_text_style = options2.getSelected_text_style();
                if (selected_text_style == null) {
                    selected_text_style = "";
                }
                LabelFont labelFontB = b(selected_text_style);
                String unselected_text_style = options2.getUnselected_text_style();
                if (unselected_text_style == null) {
                    unselected_text_style = "";
                }
                LabelFont labelFontB2 = b(unselected_text_style);
                String title = options2.getTitle();
                String subtitle = options2.getSubtitle();
                String selected_text_color = options2.getSelected_text_color();
                String unselected_text_color = options2.getUnselected_text_color();
                String selected_asset_id = options2.getSelected_asset_id();
                String unselected_asset_id = options2.getUnselected_asset_id();
                List<BottomBar.Options> items = options2.getItems();
                ArrayList arrayList2 = new ArrayList();
                for (BottomBar.Options options3 : items) {
                    BottomBar.Options.Type type3 = options3.getType();
                    Iterator it2 = it;
                    if (Intrinsics.e(type3, BottomBar.Options.Type.TYPE_EXPANDABLE_HORIZONTAL.INSTANCE)) {
                        bottomBarType2 = BottomBarType.TYPE_EXPANDABLE_HORIZONTAL;
                    } else if (Intrinsics.e(type3, BottomBar.Options.Type.TYPE_FLICKER.INSTANCE)) {
                        bottomBarType2 = BottomBarType.TYPE_FLICKER;
                    } else if (Intrinsics.e(type3, BottomBar.Options.Type.TYPE_EXPANDABLE_VERTICAL.INSTANCE)) {
                        bottomBarType2 = BottomBarType.TYPE_EXPANDABLE_VERTICAL;
                    } else if (Intrinsics.e(type3, BottomBar.Options.Type.TYPE_INLINE.INSTANCE)) {
                        bottomBarType2 = BottomBarType.TYPE_INLINE;
                    } else {
                        bottomBarType2 = Intrinsics.e(type3, BottomBar.Options.Type.TYPE_FULL_IMAGE.INSTANCE) ? BottomBarType.TYPE_FULL_IMAGE : BottomBarType.TYPE_INVALID;
                    }
                    Cta cta5 = options3.getCta();
                    String link2 = cta5 != null ? cta5.getLink() : null;
                    String str3 = link2 == null ? "" : link2;
                    Cta cta6 = options3.getCta();
                    String text2 = cta6 != null ? cta6.getText() : null;
                    String str4 = text2 == null ? "" : text2;
                    Cta cta7 = options3.getCta();
                    String type4 = cta7 != null ? cta7.getType() : null;
                    CTA cta8 = new CTA(str3, str4, type4 == null ? "" : type4, null, null, null, null, null, null, null, null, null, 4088, null);
                    LabelFont labelFontB3 = b(options3.getSelected_text_style());
                    LabelFont labelFontB4 = b(options3.getUnselected_text_style());
                    String title2 = options3.getTitle();
                    String subtitle2 = options3.getSubtitle();
                    String selected_text_color2 = options3.getSelected_text_color();
                    String unselected_text_color2 = options3.getUnselected_text_color();
                    String selected_asset_id2 = options3.getSelected_asset_id();
                    String unselected_asset_id2 = options3.getUnselected_asset_id();
                    String unselected_background_color = options3.getUnselected_background_color();
                    String selected_background_color = options3.getSelected_background_color();
                    String selected_image_tint = options3.getSelected_image_tint();
                    in.swiggy.android.tejas.feature.listing.accessibility.transformers.a aVar2 = this.accessibilityTransformer;
                    ImageInfoLayoutCard.Accessibility accessibility = options3.getAccessibility();
                    if (accessibility == null) {
                        accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
                    }
                    aVar2.getClass();
                    AccessibilityData accessibilityDataA = in.swiggy.android.tejas.feature.listing.accessibility.transformers.a.a(accessibility);
                    boolean default_bl_option = options3.getDefault_bl_option();
                    boolean pre_selected_option = options3.getPre_selected_option();
                    BottomBar.Options options4 = options2;
                    CreativeType creativeType = Intrinsics.e(options3.getAsset_media_type(), com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE) ? CreativeType.LOTTIE : CreativeType.IMAGE;
                    String selected_placeholder_image_id = options3.getSelected_placeholder_image_id();
                    String unselected_placeholder_image_id = options3.getUnselected_placeholder_image_id();
                    LotteInfoLayoutCard.LotteStyle selected_lotte_style = options3.getSelected_lotte_style();
                    if (selected_lotte_style == null) {
                        selected_lotte_style = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
                    }
                    LottieStyle lottieStyleA = this.lottieStyleTransformer.transform(selected_lotte_style);
                    LotteInfoLayoutCard.LotteStyle unselected_lotte_style = options3.getUnselected_lotte_style();
                    if (unselected_lotte_style == null) {
                        unselected_lotte_style = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
                    }
                    LottieStyle lottieStyleA2 = this.lottieStyleTransformer.transform(unselected_lotte_style);
                    String transition_asset_id = options3.getTransition_asset_id();
                    String id = options3.getId();
                    if (bottomBarType2 == BottomBarType.TYPE_FLICKER || bottomBarType2 == BottomBarType.TYPE_INLINE) {
                        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
                        Analytics analytics = options3.getAnalytics();
                        if (analytics == null) {
                            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                        }
                        analyticsDataTransform = analyticsTransformer.transform(analytics);
                    } else {
                        analyticsDataTransform = null;
                    }
                    String bl_identifier = options3.getBl_identifier();
                    in.swiggy.android.tejas.commons.transformers.c cVar = this.bottomBarThemeConfigTransformer;
                    BottomBar.ThemeConfig light_theme = options3.getLight_theme();
                    if (light_theme == null) {
                        light_theme = new BottomBar.ThemeConfig(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                    }
                    BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) cVar.transform(light_theme);
                    in.swiggy.android.tejas.commons.transformers.c cVar2 = this.bottomBarThemeConfigTransformer;
                    BottomBar.ThemeConfig dark_theme = options3.getDark_theme();
                    if (dark_theme == null) {
                        dark_theme = new BottomBar.ThemeConfig(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                    }
                    BottomBarItemThemeConfig bottomBarItemThemeConfig2 = (BottomBarItemThemeConfig) cVar2.transform(dark_theme);
                    Layout.Theme.ThemeInfo bottom_bar_theme = options3.getBottom_bar_theme();
                    Layout.Theme.ThemeInfo themeInfo = bottom_bar_theme == null ? new Layout.Theme.ThemeInfo(null, null, null, null, 15, null) : bottom_bar_theme;
                    b bVar = this.bottomBarOverlayTransformer;
                    BottomBar.Overlay overlay = options3.getOverlay();
                    if (overlay == null) {
                        overlay = new BottomBar.Overlay(null, null, null, null, null, 31, null);
                    }
                    BottomBarOverlay bottomBarOverlayA = bVar.transform(overlay);
                    in.swiggy.android.tejas.commons.transformers.b bVar2 = this.dynamicTooltipTransformer;
                    TooltipV2 tooltip_v2 = options3.getTooltip_v2();
                    if (tooltip_v2 == null) {
                        tooltip_v2 = new TooltipV2(null, null, null, null, null, null, null, null, 255, null);
                    }
                    DynamicTooltipV2Entity dynamicTooltipV2EntityA = bVar2.transform(tooltip_v2);
                    Layout.Theme.ThemeInfo bottom_bar_theme2 = options3.getBottom_bar_theme();
                    arrayList2.add(new BottomBarInfo(bottomBarType2, title2, subtitle2, selected_text_color2, unselected_text_color2, selected_asset_id2, unselected_asset_id2, cta8, null, unselected_background_color, selected_background_color, selected_image_tint, accessibilityDataA, default_bl_option, pre_selected_option, creativeType, selected_placeholder_image_id, unselected_placeholder_image_id, lottieStyleA, lottieStyleA2, id, labelFontB3, labelFontB4, bl_identifier, bottomBarItemThemeConfig2, bottomBarItemThemeConfig, null, null, analyticsDataTransform, transition_asset_id, themeInfo, bottomBarOverlayA, dynamicTooltipV2EntityA, bottom_bar_theme2 != null ? bottom_bar_theme2.getTheme_variant() : null, 201326592, 0, null));
                    options2 = options4;
                    it = it2;
                }
                Iterator it3 = it;
                BottomBar.Options options5 = options2;
                String unselected_background_color2 = options5.getUnselected_background_color();
                String selected_background_color2 = options5.getSelected_background_color();
                String selected_image_tint2 = options2.getSelected_image_tint();
                in.swiggy.android.tejas.feature.listing.accessibility.transformers.a aVar3 = this.accessibilityTransformer;
                ImageInfoLayoutCard.Accessibility accessibility2 = options2.getAccessibility();
                if (accessibility2 == null) {
                    accessibility2 = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
                }
                aVar3.getClass();
                AccessibilityData accessibilityDataA2 = in.swiggy.android.tejas.feature.listing.accessibility.transformers.a.a(accessibility2);
                boolean default_bl_option2 = options2.getDefault_bl_option();
                boolean pre_selected_option2 = options2.getPre_selected_option();
                CreativeType creativeType2 = Intrinsics.e(options2.getAsset_media_type(), com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE) ? CreativeType.LOTTIE : CreativeType.IMAGE;
                String selected_placeholder_image_id2 = options2.getSelected_placeholder_image_id();
                String unselected_placeholder_image_id2 = options2.getUnselected_placeholder_image_id();
                LotteInfoLayoutCard.LotteStyle selected_lotte_style2 = options2.getSelected_lotte_style();
                if (selected_lotte_style2 == null) {
                    selected_lotte_style2 = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
                }
                LottieStyle lottieStyleA3 = this.lottieStyleTransformer.transform(selected_lotte_style2);
                LotteInfoLayoutCard.LotteStyle unselected_lotte_style2 = options2.getUnselected_lotte_style();
                if (unselected_lotte_style2 == null) {
                    unselected_lotte_style2 = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
                }
                LottieStyle lottieStyleA4 = this.lottieStyleTransformer.transform(unselected_lotte_style2);
                String id2 = options2.getId();
                String bl_identifier2 = options2.getBl_identifier();
                in.swiggy.android.tejas.commons.transformers.c cVar3 = this.bottomBarThemeConfigTransformer;
                BottomBar.ThemeConfig light_theme2 = options2.getLight_theme();
                if (light_theme2 == null) {
                    light_theme2 = new BottomBar.ThemeConfig(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                }
                BottomBarItemThemeConfig bottomBarItemThemeConfig3 = (BottomBarItemThemeConfig) cVar3.transform(light_theme2);
                in.swiggy.android.tejas.commons.transformers.c cVar4 = this.bottomBarThemeConfigTransformer;
                BottomBar.ThemeConfig dark_theme2 = options2.getDark_theme();
                if (dark_theme2 == null) {
                    dark_theme2 = new BottomBar.ThemeConfig(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                }
                BottomBarItemThemeConfig bottomBarItemThemeConfig4 = (BottomBarItemThemeConfig) cVar4.transform(dark_theme2);
                ArrayList arrayListG0 = CollectionsKt.G0(options2.getDynamic_info_v2());
                ArrayList arrayList3 = new ArrayList();
                for (Iterator it4 = arrayListG0.iterator(); it4.hasNext(); it4 = it4) {
                    DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) it4.next();
                    DynamicValue dynamic_value = dynamicInfoV2.getDynamic_value();
                    if (dynamic_value != null && (value_ = dynamic_value.getValue_()) != null) {
                        arrayList3.add(new BottomBarLottieDynamicConfig(dynamicInfoV2.getKey(), value_));
                    }
                    options2 = options2;
                }
                BottomBar.Options options6 = options2;
                String transition_asset_id2 = options6.getTransition_asset_id();
                AnalyticsTransformer analyticsTransformer2 = this.analyticsTransformer;
                Analytics analytics2 = options6.getAnalytics();
                if (analytics2 == null) {
                    analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                AnalyticsData analyticsDataTransform2 = analyticsTransformer2.transform(analytics2);
                Layout.Theme.ThemeInfo bottom_bar_theme3 = options6.getBottom_bar_theme();
                b bVar3 = this.bottomBarOverlayTransformer;
                BottomBar.Overlay overlay2 = options6.getOverlay();
                BottomBarOverlay bottomBarOverlayA2 = bVar3.transform(overlay2 == null ? new BottomBar.Overlay(null, null, null, null, null, 31, null) : overlay2);
                in.swiggy.android.tejas.commons.transformers.b bVar4 = this.dynamicTooltipTransformer;
                TooltipV2 tooltip_v3 = options6.getTooltip_v2();
                DynamicTooltipV2Entity dynamicTooltipV2EntityA2 = bVar4.transform(tooltip_v3 == null ? new TooltipV2(null, null, null, null, null, null, null, null, 255, null) : tooltip_v3);
                Layout.Theme.ThemeInfo bottom_bar_theme4 = options6.getBottom_bar_theme();
                BottomBarInfo bottomBarInfo = new BottomBarInfo(bottomBarType3, title, subtitle, selected_text_color, unselected_text_color, selected_asset_id, unselected_asset_id, cta4, arrayList2, unselected_background_color2, selected_background_color2, selected_image_tint2, accessibilityDataA2, default_bl_option2, pre_selected_option2, creativeType2, selected_placeholder_image_id2, unselected_placeholder_image_id2, lottieStyleA3, lottieStyleA4, id2, labelFontB, labelFontB2, bl_identifier2, bottomBarItemThemeConfig4, bottomBarItemThemeConfig3, itemStyleA, arrayList3, analyticsDataTransform2, transition_asset_id2, bottom_bar_theme3, bottomBarOverlayA2, dynamicTooltipV2EntityA2, bottom_bar_theme4 != null ? bottom_bar_theme4.getTheme_variant() : null);
                String widget_id = bottomBar.getWidget_id();
                BottomBar.BottomBarVariant variant = bottomBar.getVariant();
                if (Intrinsics.e(variant, BottomBar.BottomBarVariant.BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR.INSTANCE)) {
                    bottomBarVariant = BottomBarVariant.BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR;
                } else if (Intrinsics.e(variant, BottomBar.BottomBarVariant.BOTTOM_BAR_VARIANT_OVERLAY.INSTANCE)) {
                    bottomBarVariant = BottomBarVariant.BOTTOM_BAR_VARIANT_OVERLAY;
                } else {
                    bottomBarVariant = Intrinsics.e(variant, BottomBar.BottomBarVariant.BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2.INSTANCE) ? BottomBarVariant.BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2 : BottomBarVariant.INVALID;
                }
                BottomBarVariant bottomBarVariant2 = bottomBarVariant;
                BottomBar.LayoutOrientation orientation = bottomBar.getOrientation();
                BottomBarItemsOrientation bottomBarItemsOrientation = Intrinsics.e(orientation, BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_VERTICAL.INSTANCE) ? BottomBarItemsOrientation.VERTICAL : Intrinsics.e(orientation, BottomBar.LayoutOrientation.LAYOUT_ORIENTATION_HORIZONTAL.INSTANCE) ? BottomBarItemsOrientation.HORIZONTAL : BottomBarItemsOrientation.INVALID;
                ContainerStyleV2Transformer containerStyleV2Transformer = this.containerStyleV2Transformer;
                ContainerStyle container_style = bottomBar.getContainer_style();
                if (container_style == null) {
                    container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
                }
                arrayList.add(new BottomBarEntity(bottomBarInfo, widget_id, bottomBarItemsOrientation, bottomBarVariant2, containerStyleV2Transformer.transform(container_style)));
                it = it3;
            }
        }
        return arrayList;
    }

    public final LabelFont b(String str) {
        try {
            FontTransformer fontTransformer = this.fontTransformer;
            ProtoAdapter<FontName> protoAdapter = FontName.ADAPTER;
            return fontTransformer.transform(in.swiggy.android.tejas.commons.extensions.a.a(str));
        } catch (Exception unused) {
            return LabelFont.V2Body3NeutralRegular;
        }
    }
}
