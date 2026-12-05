package in.swiggy.android.tejas.im.stackedDiscovery;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.im.v1.CreativeAsset;
import com.swiggy.im.v1.StackedDiscoveryEntity;
import com.swiggy.im.v1.StackedDiscoveryWidget;
import com.swiggy.im.v1.TabConfig;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryItemEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryTabType;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativeAssetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c layoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c stackedDiscoveryItemTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, b bVar, a aVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.analyticsTransformer = cVar;
        this.stackedDiscoveryItemTransformer = bVar;
        this.creativeAssetTransformer = aVar;
        this.headerTransformer = cVar2;
        this.layoutTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StackedDiscoveryTabType stackedDiscoveryTabType;
        StackedDiscoveryWidget stackedDiscoveryWidget = (StackedDiscoveryWidget) obj;
        stackedDiscoveryWidget.getClass();
        if (stackedDiscoveryWidget.equals(new StackedDiscoveryWidget(null, null, false, null, null, null, null, null, null, null, 1023, null))) {
            return null;
        }
        String title = stackedDiscoveryWidget.getTitle();
        boolean is_minimized_initially = stackedDiscoveryWidget.getIs_minimized_initially();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.creativeAssetTransformer;
        CreativeAsset background_asset = stackedDiscoveryWidget.getBackground_asset();
        if (background_asset == null) {
            background_asset = new CreativeAsset(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVar = (in.swiggy.android.tejas.im.stackedDiscovery.data.a) cVar.transform(background_asset);
        List<StackedDiscoveryEntity> entities = stackedDiscoveryWidget.getEntities();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = entities.iterator();
        while (it.hasNext()) {
            StackedDiscoveryItemEntity stackedDiscoveryItemEntity = (StackedDiscoveryItemEntity) this.stackedDiscoveryItemTransformer.transform((StackedDiscoveryEntity) it.next());
            if (stackedDiscoveryItemEntity != null) {
                arrayList.add(stackedDiscoveryItemEntity);
            }
        }
        String theme_id = stackedDiscoveryWidget.getTheme_id();
        Header header_ = stackedDiscoveryWidget.getHeader_();
        GridHeaderData gridHeaderData = header_ != null ? (GridHeaderData) this.headerTransformer.transform(header_) : null;
        Layout layout = stackedDiscoveryWidget.getLayout();
        GridLayout gridLayout = layout != null ? (GridLayout) this.layoutTransformer.transform(layout) : null;
        TabConfig tab_config = stackedDiscoveryWidget.getTab_config();
        TabConfig.TabStyle tab_style = tab_config != null ? tab_config.getTab_style() : null;
        if (Intrinsics.e(tab_style, TabConfig.TabStyle.TAB_STYLE_IMAGE_ABOVE_TEXT.INSTANCE)) {
            stackedDiscoveryTabType = StackedDiscoveryTabType.TAB_STYLE_IMAGE_ABOVE_TEXT;
        } else {
            stackedDiscoveryTabType = (!Intrinsics.e(tab_style, TabConfig.TabStyle.TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY.INSTANCE) && Intrinsics.e(tab_style, TabConfig.TabStyle.TAB_STYLE_IMAGE_LEADING_TEXT.INSTANCE)) ? StackedDiscoveryTabType.TAB_STYLE_IMAGE_LEADING_TEXT : StackedDiscoveryTabType.TAB_STYLE_IMAGE_ABOVE_TEXT_LEGACY;
        }
        StackedDiscoveryTabType stackedDiscoveryTabType2 = stackedDiscoveryTabType;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = stackedDiscoveryWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new StackedDiscoveryWidgetEntity(new in.swiggy.android.tejas.im.stackedDiscovery.data.b(title, is_minimized_initially, aVar, arrayList, theme_id, (AnalyticsData) cVar2.transform(analytics), stackedDiscoveryTabType2, gridHeaderData, gridLayout), null, 2, null);
    }
}
