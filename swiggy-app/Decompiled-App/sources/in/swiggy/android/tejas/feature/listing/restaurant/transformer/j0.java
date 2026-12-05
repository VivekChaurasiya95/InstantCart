package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestAttributeDescription;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestAttributeDescription restAttributeDescription = (RestAttributeDescription) obj;
        restAttributeDescription.getClass();
        if (restAttributeDescription.equals(new RestAttributeDescription(null, null, null, null, 15, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributeDescription restAttributeDescription2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributeDescription(0);
        restAttributeDescription2.a(restAttributeDescription.getIcon());
        restAttributeDescription2.b(restAttributeDescription.getText());
        restAttributeDescription2.c(restAttributeDescription.getTitle());
        return restAttributeDescription2;
    }
}
