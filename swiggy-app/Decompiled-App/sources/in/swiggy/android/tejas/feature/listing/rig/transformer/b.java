package in.swiggy.android.tejas.feature.listing.rig.transformer;

import com.swiggy.presentation.food.v2.DishGroup;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public b(c cVar) {
        this.transformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishGroup dishGroup = (DishGroup) obj;
        dishGroup.getClass();
        RIGItem rIGItem = (RIGItem) this.transformer.transform(dishGroup);
        if (rIGItem != null) {
            return new RIGEntity(rIGItem);
        }
        return null;
    }
}
