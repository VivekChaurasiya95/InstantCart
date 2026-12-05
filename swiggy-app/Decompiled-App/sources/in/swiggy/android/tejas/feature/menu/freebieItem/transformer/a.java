package in.swiggy.android.tejas.feature.menu.freebieItem.transformer;

import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.FreebieItem;
import com.swiggy.presentation.food.v2.FreebieOffer;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c menuFreebieOfferTransformer;

    @NotNull
    private final c menuItemTransformer;

    public a(b bVar, j jVar) {
        this.menuFreebieOfferTransformer = bVar;
        this.menuItemTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FreebieItem freebieItem = (FreebieItem) obj;
        freebieItem.getClass();
        if (freebieItem.equals(new FreebieItem(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        c cVar = this.menuFreebieOfferTransformer;
        FreebieOffer offer = freebieItem.getOffer();
        if (offer == null) {
            offer = new FreebieOffer(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.feature.menu.freebieItem.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.freebieItem.model.c) cVar.transform(offer);
        String locked_lottie = freebieItem.getLocked_lottie();
        String title = freebieItem.getTitle();
        c cVar3 = this.menuItemTransformer;
        Dish item = freebieItem.getItem();
        if (item == null) {
            item = new Dish(null, null, null, false, false, false, null, null, null, null, 1023, null);
        }
        return new in.swiggy.android.tejas.feature.menu.freebieItem.model.b(new in.swiggy.android.tejas.feature.menu.freebieItem.model.a(cVar2, locked_lottie, title, (MenuItemV2Entity) cVar3.transform(item)));
    }
}
