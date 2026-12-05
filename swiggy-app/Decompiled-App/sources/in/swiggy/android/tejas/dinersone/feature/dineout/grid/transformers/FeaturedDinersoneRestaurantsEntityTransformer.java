package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurant;
import com.swiggy.presentation.dinersone.v1.FeaturedDineoutRestaurants;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/FeaturedDinersoneRestaurantsEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/FeaturedDineoutRestaurants;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantEntity;", "restaurantTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/FeaturedDineoutRestaurants;)Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "Lin/swiggy/android/tejas/commons/transformers/c;", "getRestaurantTransformer", "()Lin/swiggy/android/tejas/commons/transformers/c;", "getItemStyleTransformer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeaturedDinersoneRestaurantsEntityTransformer implements c {

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c restaurantTransformer;

    public FeaturedDinersoneRestaurantsEntityTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.restaurantTransformer = cVar;
        this.itemStyleTransformer = cVar2;
    }

    @NotNull
    public final c getItemStyleTransformer() {
        return this.itemStyleTransformer;
    }

    @NotNull
    public final c getRestaurantTransformer() {
        return this.restaurantTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GridGenericDinersoneRestaurantSection transform(@NotNull FeaturedDineoutRestaurants t) {
        t.getClass();
        if (Intrinsics.e(t, new FeaturedDineoutRestaurants(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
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
            arrayList2.add(new DinersoneRestaurantEntity(DinersoneRestaurantType.FEATURED, in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant.copy$default(dinersoneRestaurantEntity2.getData(), null, null, null, null, null, null, CollectionsKt.w0(dinersoneRestaurantEntity2.getData().getMediaFiles(), 1), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108799, null), dinersoneRestaurantEntity2.getCta(), dinersoneRestaurantEntity2.getSecondaryCta(), dinersoneRestaurantEntity2.getAnalyticsData()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        c cVar = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle style = t.getStyle();
        if (style == null) {
            style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        ItemStyle itemStyle = (ItemStyle) cVar.transform(style);
        if (itemStyle == null) {
            return null;
        }
        return new GridGenericDinersoneRestaurantSection(DinersoneSectionType.FEATURED_DINERSONE_RESTAURANTS, arrayList2, itemStyle, null, t.getCollection_id(), 8, null);
    }
}
