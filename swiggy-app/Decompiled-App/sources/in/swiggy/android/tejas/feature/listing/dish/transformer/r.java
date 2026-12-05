package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.MenuScrollConfig;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MenuScrollConfig menuScrollConfig = (MenuScrollConfig) obj;
        menuScrollConfig.getClass();
        return new in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig(menuScrollConfig.getDisable_scroll(), menuScrollConfig.getScroll_identifier());
    }
}
