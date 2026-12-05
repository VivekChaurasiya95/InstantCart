package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestaurantBadges;
import com.swiggy.presentation.food.v2.RestaurantImageBadge;
import com.swiggy.presentation.food.v2.RestaurantTextBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TextBadge;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantImageBadgeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantTextBadgeTransformer;

    public m0(s0 s0Var, a1 a1Var) {
        this.restaurantImageBadgeTransformer = s0Var;
        this.restaurantTextBadgeTransformer = a1Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantBadges restaurantBadges = (RestaurantBadges) obj;
        restaurantBadges.getClass();
        Badges badges = new Badges(0);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = restaurantBadges.getImage_badges().iterator();
        while (it.hasNext()) {
            ImageBadge imageBadge = (ImageBadge) this.restaurantImageBadgeTransformer.transform((RestaurantImageBadge) it.next());
            if (imageBadge != null) {
                arrayList.add(imageBadge);
            }
        }
        badges.d(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = restaurantBadges.getText_badges().iterator();
        while (it2.hasNext()) {
            TextBadge textBadge = (TextBadge) this.restaurantTextBadgeTransformer.transform((RestaurantTextBadge) it2.next());
            if (textBadge != null) {
                arrayList2.add(textBadge);
            }
        }
        badges.e(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = restaurantBadges.getText_extended_badges().iterator();
        while (it3.hasNext()) {
            TextBadge textBadge2 = (TextBadge) this.restaurantTextBadgeTransformer.transform((RestaurantTextBadge) it3.next());
            if (textBadge2 != null) {
                arrayList3.add(textBadge2);
            }
        }
        badges.f(arrayList3);
        return badges;
    }
}
