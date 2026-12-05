package in.swiggy.android.tejas.feature.listing.collection.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.presentation.food.v2.RxDishGroupDynamicCollection;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    public j(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        rxDishGroupDynamicCollection.getClass();
        String title = rxDishGroupDynamicCollection.getTitle();
        String str = !StringsKt.T(title) ? title : null;
        if (str == null) {
            return null;
        }
        String sub_title = rxDishGroupDynamicCollection.getSub_title();
        String str2 = !StringsKt.T(sub_title) ? sub_title : null;
        String header_image_id = rxDishGroupDynamicCollection.getHeader_image_id();
        String str3 = !StringsKt.T(header_image_id) ? header_image_id : null;
        String id = rxDishGroupDynamicCollection.getId();
        in.swiggy.android.tejas.feature.listing.collection.model.e eVar = new in.swiggy.android.tejas.feature.listing.collection.model.e(str, str2, str3, !StringsKt.T(id) ? id : null, rxDishGroupDynamicCollection.getTheme(), rxDishGroupDynamicCollection.getWidget_id());
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = rxDishGroupDynamicCollection.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.listing.collection.model.f(eVar, (AnalyticsData) cVar.transform(analytics), rxDishGroupDynamicCollection.getWidget_id());
    }
}
