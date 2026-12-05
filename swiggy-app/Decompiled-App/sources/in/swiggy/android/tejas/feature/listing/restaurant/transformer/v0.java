package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantOfferPresentationInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferPresentationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerPresentationTransformer;

    public v0(g0 g0Var) {
        this.offerPresentationTransformer = g0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfo = (RestaurantOfferPresentationInfo) obj;
        restaurantOfferPresentationInfo.getClass();
        if (restaurantOfferPresentationInfo.equals(new RestaurantOfferPresentationInfo(null, null, 3, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantOfferPresentationInfo restaurantOfferPresentationInfo2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantOfferPresentationInfo(0);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = restaurantOfferPresentationInfo.getOffer_presentation_info().iterator();
        while (it.hasNext()) {
            OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) this.offerPresentationTransformer.transform((com.swiggy.presentation.food.v2.OfferPresentationInfo) it.next());
            if (offerPresentationInfo != null) {
                arrayList.add(offerPresentationInfo);
            }
        }
        restaurantOfferPresentationInfo2.b(arrayList);
        return restaurantOfferPresentationInfo2;
    }
}
