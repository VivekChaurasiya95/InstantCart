package in.swiggy.android.tejas.feature.listing.analytics.transformer;

import com.swiggy.presentation.food.v2.DishAttribute;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishAttribute dishAttribute = (DishAttribute) obj;
        dishAttribute.getClass();
        MenuAttributes menuAttributes = new MenuAttributes();
        menuAttributes.vegClassifier = dishAttribute.getVeg_classifier();
        menuAttributes.spiceLevel = dishAttribute.getSpice_level();
        menuAttributes.portionSize = dishAttribute.getPortion_size();
        menuAttributes.accompaniments = dishAttribute.getAccompaniments();
        menuAttributes.allergenInfo = dishAttribute.getAllergen_info();
        return menuAttributes;
    }
}
