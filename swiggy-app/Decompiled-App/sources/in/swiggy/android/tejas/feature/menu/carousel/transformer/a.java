package in.swiggy.android.tejas.feature.menu.carousel.transformer;

import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.MenuCarouselItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c menuItemTransformer;

    public a(j jVar) {
        this.menuItemTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MenuCarouselItem menuCarouselItem = (MenuCarouselItem) obj;
        menuCarouselItem.getClass();
        if (Intrinsics.e(menuCarouselItem, new MenuCarouselItem(null, null, null, null, null, null, null, null, null, null, null, 2047, null))) {
            return null;
        }
        String type = menuCarouselItem.getType();
        String subtype = menuCarouselItem.getSubtype();
        String banner_id = menuCarouselItem.getBanner_id();
        String creative_id = menuCarouselItem.getCreative_id();
        String creative_thumbnail = menuCarouselItem.getCreative_thumbnail();
        String title = menuCarouselItem.getTitle();
        String description = menuCarouselItem.getDescription();
        String font_color = menuCarouselItem.getFont_color();
        c cVar = this.menuItemTransformer;
        Dish dish = menuCarouselItem.getDish();
        if (dish == null) {
            dish = new Dish(null, null, null, false, false, false, null, null, null, null, 1023, null);
        }
        return new in.swiggy.android.tejas.feature.menu.carousel.model.b(type, subtype, banner_id, creative_id, creative_thumbnail, title, description, font_color, (MenuItemV2Entity) cVar.transform(dish));
    }
}
