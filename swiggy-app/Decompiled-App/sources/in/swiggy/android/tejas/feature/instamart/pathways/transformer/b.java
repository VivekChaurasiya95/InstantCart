package in.swiggy.android.tejas.feature.instamart.pathways.transformer;

import android.graphics.drawable.GradientDrawable;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AssetAttributes;
import com.swiggy.gandalf.widgets.v2.AssetColorAttributes;
import com.swiggy.gandalf.widgets.v2.AssetConfig;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.BackgroundElement;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Pathway;
import com.swiggy.gandalf.widgets.v2.ThemeDropWidget;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.egregiouscart.transformer.h;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayAsset;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayBackgroundScrollMasthead;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayData;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayItemColor;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayMasthead;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String PATHWAY_SCROLL_MASTHEAD_GRADIENT_END = "#F4F9FF";

    @NotNull
    private static final String PATHWAY_SCROLL_MASTHEAD_GRADIENT_MID = "#F4F9FF";

    @NotNull
    private static final String PATHWAY_SCROLL_MASTHEAD_GRADIENT_START = "#F4F9FF";

    @NotNull
    public static final String PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR = "#FFFFFF";

    @NotNull
    public static final String PATHWAY_SCROLL_MASTHEAD_TEXT_COLOR = "#02060C";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final h lottieStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pathwayMastheadTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c themeDropTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar, d dVar, in.swiggy.android.tejas.commons.transformers.c cVar2, h hVar, in.swiggy.android.tejas.feature.themeDrop.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.pathwayMastheadTransformer = dVar;
        this.ctaTransformer = cVar2;
        this.lottieStyleTransformer = hVar;
        this.themeDropTransformer = aVar;
    }

    public static CreativeType a(com.swiggy.gandalf.widgets.v2.CreativeType creativeType) {
        if (Intrinsics.e(creativeType, com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE)) {
            return CreativeType.LOTTIE;
        }
        if (Intrinsics.e(creativeType, com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_ICON.INSTANCE)) {
            return CreativeType.ICON;
        }
        return Intrinsics.e(creativeType, com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE) ? CreativeType.IMAGE : CreativeType.INVALID;
    }

    public final PathwayAsset b(AssetConfig assetConfig) {
        String asset_id = assetConfig.getAsset_id();
        CreativeType creativeTypeA = a(assetConfig.getAsset_media_type());
        LotteInfoLayoutCard.LotteStyle lotte_style = assetConfig.getLotte_style();
        return new PathwayAsset(asset_id, creativeTypeA, lotte_style != null ? this.lottieStyleTransformer.transform(lotte_style) : null);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        com.swiggy.gandalf.widgets.v2.CreativeType asset_media_type;
        LinearGradient linearGradient;
        AssetConfig assetConfig;
        AssetConfig assetConfig2;
        String str;
        String str2;
        ThemeDropWidget themeDropWidget;
        AssetColorAttributes asset_color_attributes;
        AssetColorAttributes asset_color_attributes2;
        AssetColorAttributes asset_color_attributes3;
        AssetColorAttributes asset_color_attributes4;
        AssetColorAttributes asset_color_attributes5;
        Pathway pathway = (Pathway) obj;
        pathway.getClass();
        if (pathway.equals(new Pathway(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        AssetAttributes asset_attributes = pathway.getAsset_attributes();
        String title = asset_attributes != null ? asset_attributes.getTitle() : null;
        String str3 = title == null ? "" : title;
        AssetAttributes asset_attributes2 = pathway.getAsset_attributes();
        String unselected_asset_id = asset_attributes2 != null ? asset_attributes2.getUnselected_asset_id() : null;
        String str4 = unselected_asset_id == null ? "" : unselected_asset_id;
        AssetAttributes asset_attributes3 = pathway.getAsset_attributes();
        String selected_asset_id = asset_attributes3 != null ? asset_attributes3.getSelected_asset_id() : null;
        String str5 = selected_asset_id == null ? "" : selected_asset_id;
        AssetAttributes asset_attributes4 = pathway.getAsset_attributes();
        if (asset_attributes4 == null || (asset_media_type = asset_attributes4.getAsset_media_type()) == null) {
            asset_media_type = com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        }
        CreativeType creativeTypeA = a(asset_media_type);
        AssetAttributes asset_attributes5 = pathway.getAsset_attributes();
        String selected_asset_placeholder_id = asset_attributes5 != null ? asset_attributes5.getSelected_asset_placeholder_id() : null;
        String str6 = selected_asset_placeholder_id == null ? "" : selected_asset_placeholder_id;
        AssetAttributes asset_attributes6 = pathway.getAsset_attributes();
        String unselected_asset_placeholder_id = asset_attributes6 != null ? asset_attributes6.getUnselected_asset_placeholder_id() : null;
        String str7 = unselected_asset_placeholder_id == null ? "" : unselected_asset_placeholder_id;
        BackgroundDetails selected_asset_background = pathway.getSelected_asset_background();
        if (selected_asset_background == null || (linearGradient = selected_asset_background.getLinear_gradient()) == null) {
            linearGradient = new LinearGradient(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105bB = in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.c.b(linearGradient);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = pathway.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        PathwayBackgroundScrollMasthead pathwayBackgroundScrollMasthead = new PathwayBackgroundScrollMasthead(new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b("#F4F9FF", "#F4F9FF", "#F4F9FF", orientation));
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.pathwayMastheadTransformer;
        BackgroundElement masthead_background = pathway.getMasthead_background();
        if (masthead_background == null) {
            masthead_background = new BackgroundElement(null, false, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        PathwayMasthead pathwayMasthead = (PathwayMasthead) cVar2.transform(masthead_background);
        AssetAttributes asset_attributes7 = pathway.getAsset_attributes();
        String selected_pathway_color = asset_attributes7 != null ? asset_attributes7.getSelected_pathway_color() : null;
        String str8 = selected_pathway_color == null ? "" : selected_pathway_color;
        AssetAttributes asset_attributes8 = pathway.getAsset_attributes();
        if (asset_attributes8 == null || (assetConfig = asset_attributes8.getSelected_asset()) == null) {
            assetConfig = new AssetConfig(null, null, null, null, 15, null);
        }
        PathwayAsset pathwayAssetB = b(assetConfig);
        AssetAttributes asset_attributes9 = pathway.getAsset_attributes();
        if (asset_attributes9 == null || (assetConfig2 = asset_attributes9.getUnselected_asset()) == null) {
            assetConfig2 = new AssetConfig(null, null, null, null, 15, null);
        }
        PathwayAsset pathwayAssetB2 = b(assetConfig2);
        AssetAttributes asset_attributes10 = pathway.getAsset_attributes();
        String selected_asset_title_color = (asset_attributes10 == null || (asset_color_attributes5 = asset_attributes10.getAsset_color_attributes()) == null) ? null : asset_color_attributes5.getSelected_asset_title_color();
        if (selected_asset_title_color == null) {
            selected_asset_title_color = "";
        }
        AssetAttributes asset_attributes11 = pathway.getAsset_attributes();
        String selected_asset_background_color = (asset_attributes11 == null || (asset_color_attributes4 = asset_attributes11.getAsset_color_attributes()) == null) ? null : asset_color_attributes4.getSelected_asset_background_color();
        if (selected_asset_background_color == null) {
            selected_asset_background_color = "";
        }
        AssetAttributes asset_attributes12 = pathway.getAsset_attributes();
        String unselected_bar_color = (asset_attributes12 == null || (asset_color_attributes3 = asset_attributes12.getAsset_color_attributes()) == null) ? null : asset_color_attributes3.getUnselected_bar_color();
        String str9 = unselected_bar_color == null ? "" : unselected_bar_color;
        AssetAttributes asset_attributes13 = pathway.getAsset_attributes();
        String unselected_asset_title_color = (asset_attributes13 == null || (asset_color_attributes2 = asset_attributes13.getAsset_color_attributes()) == null) ? null : asset_color_attributes2.getUnselected_asset_title_color();
        if (unselected_asset_title_color == null) {
            str2 = "";
            str = str2;
        } else {
            str = "";
            str2 = unselected_asset_title_color;
        }
        PathwayItemColor pathwayItemColor = new PathwayItemColor(selected_asset_title_color, str2, str9, selected_asset_background_color);
        AssetAttributes asset_attributes14 = pathway.getAsset_attributes();
        if (asset_attributes14 == null || (themeDropWidget = asset_attributes14.getTheme_drop()) == null) {
            themeDropWidget = new ThemeDropWidget(null, null, null, false, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 131071, null);
        }
        PathwayData pathwayData = new PathwayData(str3, str4, str5, creativeTypeA, str6, str7, c0105bB, pathwayItemColor, cta2, pathwayBackgroundScrollMasthead, pathwayMasthead, str8, pathwayAssetB, pathwayAssetB2, !themeDropWidget.equals(new ThemeDropWidget(null, null, null, false, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 131071, null)) ? (l) this.themeDropTransformer.transform(themeDropWidget) : null);
        PathwayMasthead backgroundMasthead = pathwayData.getBackgroundMasthead();
        AssetAttributes asset_attributes15 = pathway.getAsset_attributes();
        String selected_asset_background_color2 = (asset_attributes15 == null || (asset_color_attributes = asset_attributes15.getAsset_color_attributes()) == null) ? null : asset_color_attributes.getSelected_asset_background_color();
        if (selected_asset_background_color2 == null) {
            selected_asset_background_color2 = str;
        }
        PathwayData pathwayDataA = PathwayData.a(pathwayData, backgroundMasthead != null ? PathwayMasthead.a(backgroundMasthead, new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b(selected_asset_background_color2, selected_asset_background_color2, selected_asset_background_color2, orientation)) : null);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.analyticsTransformer;
        Analytics analytics = pathway.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.instamart.pathways.model.a(pathwayDataA, (AnalyticsData) cVar3.transform(analytics));
    }
}
