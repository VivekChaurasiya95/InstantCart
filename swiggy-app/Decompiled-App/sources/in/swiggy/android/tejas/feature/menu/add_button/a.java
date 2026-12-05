package in.swiggy.android.tejas.feature.menu.add_button;

import com.swiggy.presentation.food.v2.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AddButtonConfiguration addButtonConfiguration = (AddButtonConfiguration) obj;
        addButtonConfiguration.getClass();
        return new in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration(addButtonConfiguration.getText(), Integer.valueOf(addButtonConfiguration.getIcon().getF27073a()));
    }
}
