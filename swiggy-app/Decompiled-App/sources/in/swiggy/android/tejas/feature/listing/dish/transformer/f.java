package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.CustomisationCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishCustomisation;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dishCustomisationTransformer;

    public f(g gVar) {
        this.dishCustomisationTransformer = gVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CustomisationCategory customisationCategory = (CustomisationCategory) obj;
        customisationCategory.getClass();
        if (customisationCategory.equals(new CustomisationCategory(null, null, null, 7, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = customisationCategory.getCustomisations().iterator();
        while (it.hasNext()) {
            DishCustomisation dishCustomisation = (DishCustomisation) this.dishCustomisationTransformer.transform((com.swiggy.presentation.food.v2.DishCustomisation) it.next());
            if (dishCustomisation != null) {
                arrayList.add(dishCustomisation);
            }
        }
        return new in.swiggy.android.tejas.commons.oldapi.models.menu.CustomisationCategory(customisationCategory.getTitle(), arrayList);
    }
}
