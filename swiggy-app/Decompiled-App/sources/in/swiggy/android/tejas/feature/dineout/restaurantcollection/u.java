package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.presentation.food.v2.ContentBanner;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DynamicContent;
import com.swiggy.presentation.food.v2.DynamicContentList;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionItemData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallFlatTileData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final q flatTileTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridHeaderTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerWidgetTransformer;

    @NotNull
    private final j styleTransformer;

    public u(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, q qVar, j jVar) {
        j4.u(cVar, cVar2, cVar3);
        this.headerWidgetTransformer = cVar;
        this.gridHeaderTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.flatTileTransformer = qVar;
        this.styleTransformer = jVar;
    }

    public final DineoutRestaurantCollectionEntity a(DynamicContentList dynamicContentList, HeaderWidgetEntity headerWidgetEntity, AnalyticsData analyticsData, String str) {
        dynamicContentList.getClass();
        str.getClass();
        if (Intrinsics.e(dynamicContentList, new DynamicContentList(null, null, null, null, null, 31, null))) {
            return null;
        }
        List<DynamicContent> content_list = dynamicContentList.getContent_list();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = content_list.iterator();
        while (it.hasNext()) {
            ContentBanner banner = ((DynamicContent) it.next()).getBanner();
            if (banner != null) {
                arrayList.add(banner);
            }
        }
        List<DynamicContent> content_list2 = dynamicContentList.getContent_list();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = content_list2.iterator();
        while (it2.hasNext()) {
            DineoutRestaurant entity = ((DynamicContent) it2.next()).getEntity();
            if (entity == null || entity.getInfo() == null) {
                entity = null;
            }
            if (entity != null) {
                arrayList2.add(entity);
            }
        }
        if (arrayList2.isEmpty() && arrayList.isEmpty()) {
            return null;
        }
        q qVar = this.flatTileTransformer;
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileDataTransform = qVar.transform((DineoutRestaurant) it3.next());
            if (dineoutRestaurantSmallFlatTileDataTransform != null) {
                arrayList3.add(dineoutRestaurantSmallFlatTileDataTransform);
            }
        }
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            return null;
        }
        String widget_id = dynamicContentList.getWidget_id();
        String str2 = StringsKt.T(widget_id) ? str : widget_id;
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyleA = this.styleTransformer.a(dynamicContentList.getStyle());
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(new DineoutRestaurantCollectionItemData.SmallFlat((DineoutRestaurantSmallFlatTileData) it4.next(), dineoutRestaurantCollectionStyleA));
        }
        return new DineoutRestaurantCollectionEntity(new DineoutRestaurantCollectionData(headerWidgetEntity, headerWidgetEntity != null, null, null, arrayList4, arrayList3, null, arrayList, str2, z.c(new DineoutRestaurantCollectionCardData(headerWidgetEntity, null, null, arrayList4, arrayList3, null, arrayList, str2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 1830, null)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3148, null), analyticsData);
    }

    public final DineoutRestaurantCollectionEntity b(DynamicContentList dynamicContentList, Header header, Analytics analytics, String str) {
        GridHeaderData gridHeaderData;
        dynamicContentList.getClass();
        str.getClass();
        return a(dynamicContentList, (header == null || (gridHeaderData = (GridHeaderData) this.gridHeaderTransformer.transform(header)) == null) ? null : new HeaderWidgetEntity(gridHeaderData), analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null, str);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DynamicContentList dynamicContentList = (DynamicContentList) obj;
        dynamicContentList.getClass();
        return a(dynamicContentList, null, null, "");
    }
}
