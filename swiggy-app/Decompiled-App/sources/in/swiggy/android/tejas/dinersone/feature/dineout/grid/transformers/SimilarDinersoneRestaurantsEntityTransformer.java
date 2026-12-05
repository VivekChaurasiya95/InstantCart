package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import com.swiggy.presentation.dinersone.v1.DinersoneRestaurant;
import com.swiggy.presentation.dinersone.v1.SimilarDinersoneRestaurants;
import com.swiggy.presentation.dinersone.v1.WidgetType;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/SimilarDinersoneRestaurantsEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/SimilarDinersoneRestaurants;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantEntity;", "restaurantTransformer", "Lcom/swiggy/presentation/food/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "styleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/SimilarDinersoneRestaurants;)Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "Lin/swiggy/android/tejas/commons/transformers/c;", "getRestaurantTransformer", "()Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SimilarDinersoneRestaurantsEntityTransformer implements c {

    @NotNull
    private final c restaurantTransformer;

    @NotNull
    private final c styleTransformer;

    public SimilarDinersoneRestaurantsEntityTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.restaurantTransformer = cVar;
        this.styleTransformer = cVar2;
    }

    @NotNull
    public final c getRestaurantTransformer() {
        return this.restaurantTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GridGenericDinersoneRestaurantSection transform(@NotNull SimilarDinersoneRestaurants t) {
        t.getClass();
        if (Intrinsics.e(t, new SimilarDinersoneRestaurants(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        WidgetType widget_type = t.getWidget_type();
        DinersoneRestaurantType dinersoneRestaurantType = Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_GENERIC_SMALL.INSTANCE) ? DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL : (!Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_GENERIC_LARGE_V2.INSTANCE) && Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_GENERIC_PAGER.INSTANCE)) ? DinersoneRestaurantType.WIDGET_TYPE_PAGER : DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2;
        DinersoneRestaurantType dinersoneRestaurantType2 = dinersoneRestaurantType;
        List<DinersoneRestaurant> restaurants = t.getRestaurants();
        ArrayList<DinersoneRestaurantEntity> arrayList = new ArrayList();
        Iterator<T> it = restaurants.iterator();
        while (it.hasNext()) {
            DinersoneRestaurantEntity dinersoneRestaurantEntity = (DinersoneRestaurantEntity) this.restaurantTransformer.transform((DinersoneRestaurant) it.next());
            if (dinersoneRestaurantEntity != null) {
                arrayList.add(dinersoneRestaurantEntity);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (DinersoneRestaurantEntity dinersoneRestaurantEntity2 : arrayList) {
            arrayList2.add(new DinersoneRestaurantEntity(dinersoneRestaurantType2, in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant.copy$default(dinersoneRestaurantEntity2.getData(), null, null, null, null, null, null, CollectionsKt.w0(dinersoneRestaurantEntity2.getData().getMediaFiles(), 1), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108543, null), dinersoneRestaurantEntity2.getCta(), dinersoneRestaurantEntity2.getSecondaryCta(), dinersoneRestaurantEntity2.getAnalyticsData()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        c cVar = this.styleTransformer;
        Style style = t.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar.transform(style);
        if (favouriteItemStyle == null) {
            return null;
        }
        return new GridGenericDinersoneRestaurantSection(Intrinsics.e(t.getWidget_type(), WidgetType.WIDGET_TYPE_GENERIC_PAGER.INSTANCE) ? DinersoneSectionType.PAGER : DinersoneSectionType.SIMILAR_DINERSONE_RESTAURANTS, arrayList2, new ItemStyle(favouriteItemStyle.getWidth(), favouriteItemStyle.getHeight(), null, null, null, null, 60, null), null, t.getCollection_id(), 8, null);
    }
}
