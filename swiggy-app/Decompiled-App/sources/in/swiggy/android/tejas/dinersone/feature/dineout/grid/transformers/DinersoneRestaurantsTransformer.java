package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurant;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurants;
import com.swiggy.presentation.dinersone.v1.WidgetType;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BE\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/grid/transformers/DinersoneRestaurantsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurants;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantEntity;", "restaurantTransformer", "Lcom/swiggy/presentation/food/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "styleTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurants;)Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersoneRestaurantsTransformer implements c {

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c restaurantTransformer;

    @NotNull
    private final c styleTransformer;

    public DinersoneRestaurantsTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.restaurantTransformer = cVar;
        this.styleTransformer = cVar2;
        this.ctaTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GridGenericDinersoneRestaurantSection transform(@NotNull DinersoneRestaurants t) {
        DinersoneRestaurantType dinersoneRestaurantType;
        t.getClass();
        if (Intrinsics.e(t, new DinersoneRestaurants(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        WidgetType widget_type = t.getWidget_type();
        if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_NEARBY_PAY_CX.INSTANCE)) {
            dinersoneRestaurantType = DinersoneRestaurantType.NEARBY_PAY_CX;
        } else if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_NEARBY_PAY_CX_SINGLE.INSTANCE)) {
            dinersoneRestaurantType = DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE;
        } else {
            dinersoneRestaurantType = (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_GENERIC_LARGE_V2.INSTANCE) || Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_GENERIC_LARGE.INSTANCE)) ? DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2 : DinersoneRestaurantType.MINIATURE;
        }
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
            arrayList2.add(dinersoneRestaurantType2 == DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2 ? new DinersoneRestaurantEntity(dinersoneRestaurantType2, in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant.copy$default(dinersoneRestaurantEntity2.getData(), null, null, null, null, null, null, CollectionsKt.w0(dinersoneRestaurantEntity2.getData().getMediaFiles(), 1), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108543, null), dinersoneRestaurantEntity2.getCta(), dinersoneRestaurantEntity2.getSecondaryCta(), dinersoneRestaurantEntity2.getAnalyticsData()) : new DinersoneRestaurantEntity(dinersoneRestaurantType2, dinersoneRestaurantEntity2.getData(), dinersoneRestaurantEntity2.getCta(), dinersoneRestaurantEntity2.getSecondaryCta(), dinersoneRestaurantEntity2.getAnalyticsData()));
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
        ItemStyle itemStyle = new ItemStyle(favouriteItemStyle.getWidth(), favouriteItemStyle.getHeight(), null, null, null, null, 60, null);
        c cVar2 = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        WidgetType widget_type2 = t.getWidget_type();
        return new GridGenericDinersoneRestaurantSection(Intrinsics.e(widget_type2, WidgetType.WIDGET_TYPE_NEARBY_PAY_CX.INSTANCE) ? DinersoneSectionType.NEARBY_PAY_CX_DINERSONE_RESTAURANTS : Intrinsics.e(widget_type2, WidgetType.WIDGET_TYPE_NEARBY_PAY_CX_SINGLE.INSTANCE) ? DinersoneSectionType.NEARBY_PAY_CX_SINGLE_DINERSONE_RESTAURANTS : DinersoneSectionType.GENERIC_DINERSONE_RESTAURANTS, arrayList2, itemStyle, cta2, t.getCollection_id());
    }
}
