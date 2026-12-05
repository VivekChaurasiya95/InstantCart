package in.swiggy.android.tejas.feature.listing.splitcard.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.im.v1.NavigationCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import in.swiggy.android.tejas.feature.listing.splitcard.model.TabType;
import in.swiggy.android.tejas.feature.listing.splitcard.model.ViewType;
import in.swiggy.android.tejas.feature.listing.splitcard.model.e;
import in.swiggy.android.tejas.feature.listing.splitcard.model.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicInfoV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c splitCardNavigationTabTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar, d dVar, in.swiggy.android.tejas.commons.transformers.c cVar2, k kVar) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.splitCardNavigationTabTransformer = dVar;
        this.headerTransformer = cVar2;
        this.dynamicInfoV2Transformer = kVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NavigationCard navigationCard = (NavigationCard) obj;
        navigationCard.getClass();
        GridHeaderData gridHeaderData = null;
        if (navigationCard.equals(new NavigationCard(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Analytics analytics = navigationCard.getAnalytics();
        Object objTransform = analytics != null ? this.analyticsTransformer.transform(analytics) : null;
        Iterator<T> it = navigationCard.getNavigation_tabs().iterator();
        while (it.hasNext()) {
            f fVar = (f) this.splitCardNavigationTabTransformer.transform((NavigationCard.Tab) it.next());
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        if (!Intrinsics.e(navigationCard.getHeader_(), new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null)) && navigationCard.getHeader_() != null) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.headerTransformer;
            Header header_ = navigationCard.getHeader_();
            if (header_ == null) {
                header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
            }
            gridHeaderData = (GridHeaderData) cVar.transform(header_);
        }
        GridHeaderData gridHeaderData2 = gridHeaderData;
        List<DynamicInfoV2> dynamic_info = navigationCard.getDynamic_info();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = dynamic_info.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2 dynamicInfoV2 = (in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it2.next());
            if (dynamicInfoV2 != null) {
                arrayList2.add(dynamicInfoV2);
            }
        }
        return new in.swiggy.android.tejas.feature.listing.splitcard.model.b(new e(arrayList), (AnalyticsData) objTransform, Intrinsics.e(navigationCard.getView_type(), NavigationCard.ViewType.VIEW_TYPE_HORIZONTAL.INSTANCE) ? ViewType.VIEW_HORIZONTAL : ViewType.VIEW_VERTICAL, gridHeaderData2, Intrinsics.e(navigationCard.getTab_type(), NavigationCard.TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM.INSTANCE) ? TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM : TabType.TAB_TYPE_INVALID, arrayList2);
    }
}
