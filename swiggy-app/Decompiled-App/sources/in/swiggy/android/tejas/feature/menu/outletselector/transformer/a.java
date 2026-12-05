package in.swiggy.android.tejas.feature.menu.outletselector.transformer;

import com.swiggy.presentation.food.v2.RestaurantInfo;
import com.swiggy.presentation.food.v2.SiblingOutletInfo;
import com.swiggy.presentation.food.v2.SiblingOutletsSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantChain;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c restaurantTransformer;

    public a(c cVar) {
        cVar.getClass();
        this.restaurantTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SiblingOutletsSection siblingOutletsSection = (SiblingOutletsSection) obj;
        siblingOutletsSection.getClass();
        List<SiblingOutletInfo> sibling_outlets = siblingOutletsSection.getSibling_outlets();
        ArrayList arrayList = new ArrayList();
        for (SiblingOutletInfo siblingOutletInfo : sibling_outlets) {
            c cVar = this.restaurantTransformer;
            RestaurantInfo sibling_outlet = siblingOutletInfo.getSibling_outlet();
            if (sibling_outlet == null) {
                sibling_outlet = new RestaurantInfo(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
            }
            Restaurant restaurant = (Restaurant) cVar.transform(sibling_outlet);
            if (restaurant != null) {
                arrayList.add(RestaurantChain.b(restaurant));
            }
        }
        return new in.swiggy.android.tejas.feature.menu.outletselector.model.a(siblingOutletsSection.getSee_more_threshold(), siblingOutletsSection.getTitle(), siblingOutletsSection.getSee_more_title(), arrayList);
    }
}
