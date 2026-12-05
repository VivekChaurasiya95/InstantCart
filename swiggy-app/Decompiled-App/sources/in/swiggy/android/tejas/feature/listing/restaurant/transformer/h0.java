package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RatingDisposition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuRatingDisposition;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        ratingDisposition.getClass();
        MenuRatingDisposition menuRatingDisposition = new MenuRatingDisposition(0);
        menuRatingDisposition.a(Integer.valueOf(ratingDisposition.getId()));
        menuRatingDisposition.b(ratingDisposition.getName());
        menuRatingDisposition.c(ratingDisposition.getValue_());
        return menuRatingDisposition;
    }
}
