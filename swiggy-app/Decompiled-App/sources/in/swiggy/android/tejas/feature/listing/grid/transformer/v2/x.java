package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Asset;
import com.swiggy.gandalf.widgets.v2.BorderStyleV2;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Margin;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.PageScrollBar;
import com.swiggy.gandalf.widgets.v2.ScrollBar;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetData;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.BackgroundInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.CategoryItemBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridPageIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollBarInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridScrollDotIndicatorTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.SeparatorConfigTransformer;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c autoscrollTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c backgroundInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridBorderStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridItemOrderingTransformer;

    @NotNull
    private final y gridPageIndicatorTransformer;

    @NotNull
    private final GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer;

    @NotNull
    private final z gridScrollTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridThemeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gyroConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c marginTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c separatorConfigTransformer;

    public x(z zVar, y yVar, GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer, in.swiggy.android.tejas.commons.transformers.c cVar, o oVar, GridThemeTransformer gridThemeTransformer, w wVar, SeparatorConfigTransformer separatorConfigTransformer, a aVar, q qVar, in.swiggy.android.tejas.feature.events.grid.transformers.d dVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.gridScrollTransformer = zVar;
        this.gridPageIndicatorTransformer = yVar;
        this.gridScrollDotIndicatorTransformer = gridScrollDotIndicatorTransformer;
        this.autoscrollTransformer = cVar;
        this.gridBorderStyleTransformer = oVar;
        this.gridThemeTransformer = gridThemeTransformer;
        this.gridItemOrderingTransformer = wVar;
        this.separatorConfigTransformer = separatorConfigTransformer;
        this.backgroundInfoTransformer = aVar;
        this.gyroConfigTransformer = qVar;
        this.marginTransformer = dVar;
        this.analyticsTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final GridLayout transform(Layout layout) {
        Padding padding;
        Layout.CornerRadius cornerRadius;
        GradientStyle gradientStyle;
        AssetData assetData;
        Asset.Position position;
        AssetPosition assetPosition;
        BorderStyleV2 borderStyleV2;
        Margin margin;
        layout.getClass();
        Padding widget_padding = layout.getWidget_padding();
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = widget_padding != null ? widget_padding.getLeft() : 0.0f;
        float top = widget_padding != null ? widget_padding.getTop() : 0.0f;
        float right = widget_padding != null ? widget_padding.getRight() : 0.0f;
        if (widget_padding != null) {
            bottom = widget_padding.getBottom();
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding2 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom);
        Layout.ContainerStyle container_style = layout.getContainer_style();
        if (container_style == null || (padding = container_style.getContainer_padding()) == null) {
            padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding3 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
        Layout.ContainerStyle container_style2 = layout.getContainer_style();
        if (container_style2 == null || (cornerRadius = container_style2.getContainer_corner_radius()) == null) {
            cornerRadius = new Layout.CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        CornerRadius cornerRadius2 = new CornerRadius(cornerRadius.getTop_left(), cornerRadius.getTop_right(), cornerRadius.getBottom_left(), cornerRadius.getBottom_right());
        Layout.ContainerStyle container_style3 = layout.getContainer_style();
        if (container_style3 == null || (gradientStyle = container_style3.getContainer_background_gradient()) == null) {
            gradientStyle = new GradientStyle(null, 0, null, 0, 0, null, 63, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle gradientStyle2 = new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle(CollectionsKt.E0(gradientStyle.getColours()), gradientStyle.getGradient_angle(), Integer.valueOf(gradientStyle.getType().getF26884a()), gradientStyle.getHeight(), gradientStyle.getWidth());
        Layout.ContainerStyle container_style4 = layout.getContainer_style();
        String container_color = container_style4 != null ? container_style4.getContainer_color() : null;
        ContainerStyle containerStyle = new ContainerStyle(padding3, container_color == null ? "" : container_color, cornerRadius2, gradientStyle2, null, null, null, null, null, 496, null);
        z zVar = this.gridScrollTransformer;
        ScrollBar scroll_bar = layout.getScroll_bar();
        if (scroll_bar == null) {
            scroll_bar = new ScrollBar(null, null, 0, 0, false, null, null, 127, null);
        }
        zVar.getClass();
        GridScrollBarInfo gridScrollBarInfoA = z.a(scroll_bar);
        GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer = this.gridScrollDotIndicatorTransformer;
        DotScrollBar dot_scroll_bar = layout.getDot_scroll_bar();
        if (dot_scroll_bar == null) {
            dot_scroll_bar = new DotScrollBar(null, null, 0, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, null, false, null, 16383, null);
        }
        GridScrollDotIndicator gridScrollDotIndicatorTransform = gridScrollDotIndicatorTransformer.transform(dot_scroll_bar);
        y yVar = this.gridPageIndicatorTransformer;
        PageScrollBar page_scroll_bar = layout.getPage_scroll_bar();
        if (page_scroll_bar == null) {
            page_scroll_bar = new PageScrollBar(0, null, 0, 0, false, null, false, null, 255, null);
        }
        yVar.getClass();
        GridPageIndicator gridPageIndicatorA = y.a(page_scroll_bar);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.autoscrollTransformer;
        Layout.AutoScrollConfig auto_scroll_config = layout.getAuto_scroll_config();
        if (auto_scroll_config == null) {
            auto_scroll_config = new Layout.AutoScrollConfig(false, 0, 0, null, null, 31, null);
        }
        AutoscrollConfig autoscrollConfig = (AutoscrollConfig) cVar.transform(auto_scroll_config);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.gridBorderStyleTransformer;
        Layout.WidgetBorderStyle widget_border_style = layout.getWidget_border_style();
        if (widget_border_style == null) {
            widget_border_style = new Layout.WidgetBorderStyle(null, null, null, null, null, 31, null);
        }
        WidgetBorderStyle widgetBorderStyle = (WidgetBorderStyle) cVar2.transform(widget_border_style);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.gridThemeTransformer;
        Layout.Theme widget_theme = layout.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar3.transform(widget_theme);
        GridItemOrdering gridItemOrdering = (GridItemOrdering) this.gridItemOrderingTransformer.transform(layout.getOrdering());
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.separatorConfigTransformer;
        Layout.SeparatorConfig separator_config = layout.getSeparator_config();
        if (separator_config == null) {
            separator_config = new Layout.SeparatorConfig(false, null, null, null, null, null, 63, null);
        }
        SeparatorConfig separatorConfig = (SeparatorConfig) cVar4.transform(separator_config);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.backgroundInfoTransformer;
        Layout.BackgroundInfo background_info = layout.getBackground_info();
        if (background_info == null) {
            background_info = new Layout.BackgroundInfo(false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 31, null);
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) cVar5.transform(background_info);
        int rows = layout.getRows();
        int columns = layout.getColumns();
        boolean horizontal_scroll_enabled = layout.getHorizontal_scroll_enabled();
        boolean should_snap = layout.getShould_snap();
        float item_spacing = layout.getItem_spacing();
        float line_spacing = layout.getLine_spacing();
        Layout.SeparatorConfig separator_config2 = layout.getSeparator_config();
        boolean is_separator_visible = separator_config2 != null ? separator_config2.getIs_separator_visible() : false;
        String background_color = layout.getBackground_color();
        String display_style = layout.getDisplay_style();
        String background_asset_id = layout.getBackground_asset_id();
        String background_asset_id2 = (background_asset_id == null || background_asset_id.length() == 0) ? null : layout.getBackground_asset_id();
        Asset foreground_asset = layout.getForeground_asset();
        if (foreground_asset != null) {
            String asset_id = foreground_asset.getAsset_id();
            int width = foreground_asset.getWidth();
            int height = foreground_asset.getHeight();
            Asset.AssetStyle style = foreground_asset.getStyle();
            if (style == null || (position = style.getPosition()) == null) {
                position = Asset.Position.POSITION_INVALID.INSTANCE;
            }
            Asset.Position position2 = position;
            position2.getClass();
            if (position2.equals(Asset.Position.POSITION_TOP.INSTANCE)) {
                assetPosition = AssetPosition.POSITION_TOP;
            } else {
                assetPosition = position2.equals(Asset.Position.POSITION_BOTTOM.INSTANCE) ? AssetPosition.POSITION_BOTTOM : AssetPosition.POSITION_INVALID;
            }
            in.swiggy.android.tejas.commons.transformers.c cVar6 = this.marginTransformer;
            Asset.AssetStyle style2 = foreground_asset.getStyle();
            WidgetMargin widgetMargin = (WidgetMargin) cVar6.transform((style2 == null || (margin = style2.getMargin()) == null) ? new Margin(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null) : margin);
            Asset.AssetStyle style3 = foreground_asset.getStyle();
            if (style3 == null || (borderStyleV2 = style3.getBorder_style()) == null) {
                borderStyleV2 = new BorderStyleV2(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255, null);
            }
            AssetStyle assetStyle = new AssetStyle(assetPosition, widgetMargin, borderStyleV2.equals(new BorderStyleV2(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255, null)) ? null : new CategoryItemBorderStyle(borderStyleV2.getColor(), borderStyleV2.getHeight(), borderStyleV2.getOpacity(), borderStyleV2.getBlur_value(), borderStyleV2.getRadius(), borderStyleV2.getGap()));
            Asset.Cta cta = foreground_asset.getCta();
            String link = cta != null ? cta.getLink() : null;
            String str = link == null ? "" : link;
            Asset.Cta cta2 = foreground_asset.getCta();
            String text = cta2 != null ? cta2.getText() : null;
            String str2 = text == null ? "" : text;
            Asset.Cta cta3 = foreground_asset.getCta();
            String type = cta3 != null ? cta3.getType() : null;
            CTA cta4 = new CTA(str, str2, type == null ? "" : type, null, null, null, null, null, null, null, null, null, 4088, null);
            in.swiggy.android.tejas.commons.transformers.c cVar7 = this.analyticsTransformer;
            Analytics analytics = foreground_asset.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            assetData = new AssetData(asset_id, width, height, assetStyle, cta4, (AnalyticsData) cVar7.transform(analytics));
        } else {
            columns = columns;
            assetData = null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar8 = this.gyroConfigTransformer;
        Layout.GyroConfig gyro_config = layout.getGyro_config();
        if (gyro_config == null) {
            gyro_config = new Layout.GyroConfig(false, null, 0, null, null, 31, null);
        }
        return new GridLayout(rows, columns, horizontal_scroll_enabled, should_snap, item_spacing, line_spacing, padding2, cornerRadius2, containerStyle, gridScrollBarInfoA, is_separator_visible, separatorConfig, autoscrollConfig, background_color, widgetBorderStyle, widgetTheme, gridItemOrdering, gridScrollDotIndicatorTransform, display_style, background_asset_id2, assetData, gridPageIndicatorA, backgroundInfo, (GridGyroConfig) cVar8.transform(gyro_config));
    }
}
