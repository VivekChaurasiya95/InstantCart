package in.swiggy.android.tejas.im.reels;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.im.v1.ReelWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.p;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final p gridEntityTransformer;

    public b(p pVar, AnalyticsTransformer analyticsTransformer) {
        this.gridEntityTransformer = pVar;
        this.analyticsTransformer = analyticsTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GridEntity gridEntityCopy$default;
        List<String> subtexts;
        String subtext_icon;
        String subtext_color;
        String title_color;
        String title;
        Analytics analytics;
        GridEntity gridEntityTransform;
        ThemeInfo defaultMode;
        ReelWidget reelWidget = (ReelWidget) obj;
        reelWidget.getClass();
        AnalyticsData analyticsDataTransform = null;
        if (reelWidget.equals(new ReelWidget(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        GridWidget grid = reelWidget.getGrid();
        if (grid == null || (gridEntityTransform = this.gridEntityTransformer.transform(grid)) == null) {
            gridEntityCopy$default = null;
        } else {
            GridLayout layout = gridEntityTransform.getData().getLayout();
            WidgetTheme widgetTheme = layout.getWidgetTheme();
            ThemeInfo themeInfo = new ThemeInfo((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getBackgroundColor(), ThemeType.THEME_TYPE_DARK);
            WidgetTheme widgetTheme2 = layout.getWidgetTheme();
            WidgetTheme widgetTheme3 = new WidgetTheme(themeInfo, widgetTheme2 != null ? widgetTheme2.getDarkMode() : null);
            CardGrid data = gridEntityTransform.getData();
            gridEntityCopy$default = GridEntity.copy$default(gridEntityTransform, data.copy((16382 & 1) != 0 ? data.header : null, (16382 & 2) != 0 ? data.layout : GridLayout.copy$default(layout, 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, false, null, null, null, null, widgetTheme3, null, null, null, null, null, null, null, null, 16744447, null), (16382 & 4) != 0 ? data.widgetItem : null, (16382 & 8) != 0 ? data.id : null, (16382 & 16) != 0 ? data.footer : null, (16382 & 32) != 0 ? data.type : null, (16382 & 64) != 0 ? data.isMenuVisitable : false, (16382 & 128) != 0 ? data.analytics : null, (16382 & 256) != 0 ? data.animationConfig : null, (16382 & 512) != 0 ? data.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data.entityType : null, (16382 & 4096) != 0 ? data.frequencyCapping : null, (16382 & 8192) != 0 ? data.entityId : null), null, null, null, null, false, null, null, null, 510, null);
        }
        if (gridEntityCopy$default != null) {
            GridWidget grid2 = reelWidget.getGrid();
            if (grid2 != null && (analytics = grid2.getAnalytics()) != null) {
                analyticsDataTransform = this.analyticsTransformer.transform(analytics);
            }
            gridEntityCopy$default.setAnalyticsData(analyticsDataTransform);
        }
        ReelWidget.Header header_ = reelWidget.getHeader_();
        String str = (header_ == null || (title = header_.getTitle()) == null) ? "" : title;
        String str2 = (header_ == null || (title_color = header_.getTitle_color()) == null) ? "" : title_color;
        if (header_ == null || (subtexts = header_.getSubtexts()) == null) {
            subtexts = EmptyList.f87280a;
        }
        c cVar = new c(str, str2, (header_ == null || (subtext_color = header_.getSubtext_color()) == null) ? "" : subtext_color, subtexts, (header_ == null || (subtext_icon = header_.getSubtext_icon()) == null) ? "" : subtext_icon);
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics2 = reelWidget.getAnalytics();
        if (analytics2 == null) {
            analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new ImReelWidgetEntity(new a(reelWidget.getReel_id(), reelWidget.getVideo_path(), reelWidget.getThumbnail_path(), gridEntityCopy$default, analyticsTransformer.transform(analytics2), cVar));
    }
}
