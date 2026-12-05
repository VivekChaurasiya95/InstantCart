package in.swiggy.android.tejas.feature.home.transformers.staggeredgrid;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.gandalf.widgets.v2.SelectionConfig;
import com.swiggy.gandalf.widgets.v2.StaggeredGrid;
import com.swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.feature.home.model.staggeredgrid.SelectTypeV2;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final d Companion = new d(0);

    @NotNull
    public static final String TAG = "StaggeredGridTransformer";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerAnimationTransformer;

    @NotNull
    private final x gridLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerTransformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c staggeredMediaItemTransformer;

    public e(x xVar, f fVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, ScrollAnchorTransformer scrollAnchorTransformer, ContainerAnimationTransformer containerAnimationTransformer) {
        xVar.getClass();
        cVar.getClass();
        cVar2.getClass();
        this.gridLayoutTransformer = xVar;
        this.staggeredMediaItemTransformer = fVar;
        this.headerTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
        this.containerAnimationTransformer = containerAnimationTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SelectTypeV2 selectTypeV2;
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.c cVar;
        StaggeredGrid staggeredGrid = (StaggeredGrid) obj;
        staggeredGrid.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = staggeredGrid.getInfo().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.home.model.staggeredgrid.e eVar = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.e) this.staggeredMediaItemTransformer.transform((StaggeredMediaLayoutCard) it.next());
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        x xVar = this.gridLayoutTransformer;
        Layout layout = staggeredGrid.getLayout();
        if (layout == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayoutTransform = xVar.transform(layout);
        ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor = staggeredGrid.getScroll_anchor();
        if (scroll_anchor == null) {
            scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer.transform(scroll_anchor);
        String id = staggeredGrid.getId();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.headerTransformer;
        Header header_ = staggeredGrid.getHeader_();
        if (header_ == null) {
            header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        GridHeaderData gridHeaderData = (GridHeaderData) cVar2.transform(header_);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.analyticsTransformer;
        Analytics analytics = staggeredGrid.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar3.transform(analytics);
        SelectionConfig select_config = staggeredGrid.getSelect_config();
        if (select_config == null) {
            select_config = new SelectionConfig(null, 0, null, 7, null);
        }
        if (select_config.equals(new SelectionConfig(null, 0, null, 7, null))) {
            cVar = null;
        } else {
            SelectionConfig.SelectType select_type = select_config.getSelect_type();
            if (Intrinsics.e(select_type, SelectionConfig.SelectType.SELECT_TYPE_INVALID.INSTANCE)) {
                selectTypeV2 = SelectTypeV2.SELECT_TYPE_INVALID;
            } else if (Intrinsics.e(select_type, SelectionConfig.SelectType.SELECT_TYPE_SINGLESELECT.INSTANCE)) {
                selectTypeV2 = SelectTypeV2.SELECT_TYPE_SINGLESELECT;
            } else {
                selectTypeV2 = Intrinsics.e(select_type, SelectionConfig.SelectType.SELECT_TYPE_MULTISELECT.INSTANCE) ? SelectTypeV2.SELECT_TYPE_MULTISELECT : SelectTypeV2.SELECT_TYPE_INVALID;
            }
            cVar = new in.swiggy.android.tejas.feature.home.model.staggeredgrid.c(selectTypeV2, select_config.getMinimum_selection());
        }
        return new in.swiggy.android.tejas.feature.home.model.staggeredgrid.d(new in.swiggy.android.tejas.feature.home.model.staggeredgrid.f(arrayList, gridLayoutTransform, id, gridHeaderData, analyticsData, cVar, (ContainerAnimation) this.containerAnimationTransformer.transform(staggeredGrid.getAnimation_config())), scrollAnchorDataTransform.getScrollAnchorId());
    }
}
