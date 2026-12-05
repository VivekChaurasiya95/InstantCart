package in.swiggy.android.tejas.feature.menu.vegfilter.transformer;

import com.swiggy.presentation.food.v2.RestaurantAttributeDescription;
import com.swiggy.presentation.food.v2.RestaurantAttributes;
import in.swiggy.android.tejas.feature.menu.vegfilter.model.e;
import in.swiggy.android.tejas.feature.menu.vegfilter.model.f;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public d(a aVar) {
        this.transformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantAttributes restaurantAttributes = (RestaurantAttributes) obj;
        restaurantAttributes.getClass();
        if (restaurantAttributes.equals(new RestaurantAttributes(null, null, null, null, 15, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = restaurantAttributes.getAttribute_description().iterator();
        while (it.hasNext()) {
            e eVar = (e) this.transformer.transform((RestaurantAttributeDescription) it.next());
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        return new f(restaurantAttributes.getType(), restaurantAttributes.getIcon_img(), arrayList);
    }
}
