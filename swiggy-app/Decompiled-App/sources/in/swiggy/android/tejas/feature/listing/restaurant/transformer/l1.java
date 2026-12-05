package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.UserLastRatingDetails;

/* JADX INFO: loaded from: classes7.dex */
public final class l1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        UserLastRatingDetails userLastRatingDetails = (UserLastRatingDetails) obj;
        userLastRatingDetails.getClass();
        if (userLastRatingDetails.equals(new UserLastRatingDetails(null, null, null, null, 15, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.UserLastRatingDetails userLastRatingDetails2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.UserLastRatingDetails(0);
        userLastRatingDetails2.c(userLastRatingDetails.getTitle_string());
        userLastRatingDetails2.a(userLastRatingDetails.getDate());
        userLastRatingDetails2.b(userLastRatingDetails.getRating());
        return userLastRatingDetails2;
    }
}
