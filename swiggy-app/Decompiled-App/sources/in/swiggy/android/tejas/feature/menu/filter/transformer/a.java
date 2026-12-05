package in.swiggy.android.tejas.feature.menu.filter.transformer;

import com.swiggy.presentation.food.v2.Filter;
import com.swiggy.presentation.food.v2.MenuVegFilterAndBadgeV2;
import com.swiggy.presentation.food.v2.RestaurantAttributes;
import com.swiggy.presentation.food.v2.RestaurantBadges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.m0;
import in.swiggy.android.tejas.feature.menu.vegfilter.model.f;
import in.swiggy.android.tejas.feature.menu.vegfilter.transformer.b;
import in.swiggy.android.tejas.feature.menu.vegfilter.transformer.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c attributesTransformer;

    @NotNull
    private final c badgeTransformer;

    @NotNull
    private final c menuFilterChipTransformer;

    public a(m0 m0Var, d dVar, b bVar) {
        this.badgeTransformer = m0Var;
        this.attributesTransformer = dVar;
        this.menuFilterChipTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MenuVegFilterAndBadgeV2 menuVegFilterAndBadgeV2 = (MenuVegFilterAndBadgeV2) obj;
        menuVegFilterAndBadgeV2.getClass();
        if (Intrinsics.e(menuVegFilterAndBadgeV2, new MenuVegFilterAndBadgeV2(null, null, null, null, null, 31, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = menuVegFilterAndBadgeV2.getAttributes().iterator();
        while (it.hasNext()) {
            f fVar = (f) this.attributesTransformer.transform((RestaurantAttributes) it.next());
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = menuVegFilterAndBadgeV2.getFilter().iterator();
        while (it2.hasNext()) {
            in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) this.menuFilterChipTransformer.transform((Filter) it2.next());
            if (cVar != null) {
                arrayList2.add(cVar);
            }
        }
        c cVar2 = this.badgeTransformer;
        RestaurantBadges badges = menuVegFilterAndBadgeV2.getBadges();
        if (badges == null) {
            badges = new RestaurantBadges(null, null, null, 0, null, 31, null);
        }
        return new in.swiggy.android.tejas.feature.menu.filter.model.b(new in.swiggy.android.tejas.feature.menu.filter.model.c(arrayList2, (Badges) cVar2.transform(badges), arrayList), "null");
    }
}
