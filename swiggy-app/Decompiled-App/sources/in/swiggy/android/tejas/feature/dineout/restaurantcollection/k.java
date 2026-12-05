package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.HeaderWidget;
import com.swiggy.presentation.food.v2.COCList;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DineoutRestaurantInfo;
import com.swiggy.presentation.food.v2.DynamicContent;
import com.swiggy.presentation.food.v2.DynamicContentList;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionItemData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallFlatTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final f bigTileTransformer;

    @NotNull
    private final q flatTileTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerWidgetTransformer;

    @NotNull
    private final t smallTileTransformer;

    @NotNull
    private final j styleTransformer;

    public k(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, q qVar, t tVar, f fVar, j jVar) {
        cVar.getClass();
        cVar2.getClass();
        this.headerWidgetTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.flatTileTransformer = qVar;
        this.smallTileTransformer = tVar;
        this.bigTileTransformer = fVar;
        this.styleTransformer = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DynamicContentList dineout_list;
        Object large;
        DineoutRestaurantBigTileData dineoutRestaurantBigTileDataTransform;
        COCList.Collection collection = (COCList.Collection) obj;
        collection.getClass();
        COCList.ContentList content = collection.getContent();
        if (content == null || (dineout_list = content.getDineout_list()) == null) {
            return null;
        }
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyleA = this.styleTransformer.a(dineout_list.getStyle());
        List<DynamicContent> content_list = dineout_list.getContent_list();
        ArrayList<DineoutRestaurantCollectionItemData> arrayList = new ArrayList();
        Iterator<T> it = content_list.iterator();
        while (it.hasNext()) {
            DineoutRestaurant entity = ((DynamicContent) it.next()).getEntity();
            if (entity != null) {
                j jVar = this.styleTransformer;
                jVar.getClass();
                DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyleA2 = jVar.a(entity.getStyle());
                if (dineoutRestaurantCollectionStyleA2 == null) {
                    dineoutRestaurantCollectionStyleA2 = dineoutRestaurantCollectionStyleA;
                } else if (dineoutRestaurantCollectionStyleA != null) {
                    Dimension width = dineoutRestaurantCollectionStyleA2.getWidth();
                    if (width == null) {
                        width = dineoutRestaurantCollectionStyleA.getWidth();
                    }
                    Dimension dimension = width;
                    Dimension height = dineoutRestaurantCollectionStyleA2.getHeight();
                    if (height == null) {
                        height = dineoutRestaurantCollectionStyleA.getHeight();
                    }
                    Dimension dimension2 = height;
                    String backgroundColor = dineoutRestaurantCollectionStyleA2.getBackgroundColor();
                    if (StringsKt.T(backgroundColor)) {
                        backgroundColor = dineoutRestaurantCollectionStyleA.getBackgroundColor();
                    }
                    String str = backgroundColor;
                    CornerRadius cornerRadius = dineoutRestaurantCollectionStyleA2.getCornerRadius();
                    if (cornerRadius == null) {
                        cornerRadius = dineoutRestaurantCollectionStyleA.getCornerRadius();
                    }
                    CornerRadius cornerRadius2 = cornerRadius;
                    Padding padding = dineoutRestaurantCollectionStyleA2.getPadding();
                    if (padding == null) {
                        padding = dineoutRestaurantCollectionStyleA.getPadding();
                    }
                    dineoutRestaurantCollectionStyleA2 = dineoutRestaurantCollectionStyleA2.copy(dimension, dimension2, str, cornerRadius2, padding);
                }
                DineoutRestaurant.WidgetType widget_type = entity.getWidget_type();
                if (Intrinsics.e(widget_type, DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_FLAT_TILE.INSTANCE)) {
                    DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileDataTransform = this.flatTileTransformer.transform(entity);
                    if (dineoutRestaurantSmallFlatTileDataTransform != null) {
                        large = new DineoutRestaurantCollectionItemData.SmallFlat(dineoutRestaurantSmallFlatTileDataTransform, dineoutRestaurantCollectionStyleA2);
                    } else {
                        large = null;
                    }
                } else if (Intrinsics.e(widget_type, DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_TILE.INSTANCE)) {
                    DineoutRestaurantSmallTileData dineoutRestaurantSmallTileDataTransform = this.smallTileTransformer.transform(entity);
                    if (dineoutRestaurantSmallTileDataTransform == null) {
                        large = null;
                    } else {
                        if (!Intrinsics.e(dineoutRestaurantSmallTileDataTransform.getContentAlignment(), DineoutRestaurantInfo.ContentAlignment.CONTENT_ALIGNMENT_HORIZONTAL.INSTANCE)) {
                            dineoutRestaurantSmallTileDataTransform = null;
                        }
                        if (dineoutRestaurantSmallTileDataTransform != null) {
                            Analytics analytics = entity.getAnalytics();
                            large = new DineoutRestaurantCollectionItemData.HorizontalSmall(dineoutRestaurantSmallTileDataTransform, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null, dineoutRestaurantCollectionStyleA2);
                        } else {
                            large = null;
                        }
                    }
                } else if (!Intrinsics.e(widget_type, DineoutRestaurant.WidgetType.WIDGET_TYPE_LARGE_TILE.INSTANCE) || (dineoutRestaurantBigTileDataTransform = this.bigTileTransformer.transform(entity)) == null) {
                    large = null;
                } else {
                    large = new DineoutRestaurantCollectionItemData.Large(dineoutRestaurantBigTileDataTransform, dineoutRestaurantCollectionStyleA2);
                }
            } else {
                large = null;
            }
            if (large != null) {
                arrayList.add(large);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (DineoutRestaurantCollectionItemData dineoutRestaurantCollectionItemData : arrayList) {
            DineoutRestaurantCollectionItemData.SmallFlat smallFlat = dineoutRestaurantCollectionItemData instanceof DineoutRestaurantCollectionItemData.SmallFlat ? (DineoutRestaurantCollectionItemData.SmallFlat) dineoutRestaurantCollectionItemData : null;
            DineoutRestaurantSmallFlatTileData data = smallFlat != null ? smallFlat.getData() : null;
            if (data != null) {
                arrayList2.add(data);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (DineoutRestaurantCollectionItemData dineoutRestaurantCollectionItemData2 : arrayList) {
            DineoutRestaurantCollectionItemData.Large large2 = dineoutRestaurantCollectionItemData2 instanceof DineoutRestaurantCollectionItemData.Large ? (DineoutRestaurantCollectionItemData.Large) dineoutRestaurantCollectionItemData2 : null;
            DineoutRestaurantBigTileData data2 = large2 != null ? large2.getData() : null;
            if (data2 != null) {
                arrayList3.add(data2);
            }
        }
        HeaderWidget header_ = collection.getHeader_();
        HeaderWidgetEntity headerWidgetEntity = header_ != null ? (HeaderWidgetEntity) this.headerWidgetTransformer.transform(header_) : null;
        Analytics analytics2 = collection.getAnalytics();
        AnalyticsData analyticsData = analytics2 != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics2) : null;
        j jVar2 = this.styleTransformer;
        jVar2.getClass();
        return new DineoutRestaurantCollectionEntity(new DineoutRestaurantCollectionData(headerWidgetEntity, false, null, null, arrayList, arrayList2, arrayList3, null, dineout_list.getWidget_id(), z.c(new DineoutRestaurantCollectionCardData(headerWidgetEntity, jVar2.a(collection.getStyle()), null, arrayList, arrayList2, arrayList3, null, dineout_list.getWidget_id(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, analyticsData, 836, null)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3214, null), null, 2, null);
    }
}
