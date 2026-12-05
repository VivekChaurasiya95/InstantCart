package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.TrainOrderDetails;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TrainOrderDetailsData;

/* JADX INFO: loaded from: classes7.dex */
public final class k1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TrainOrderDetails trainOrderDetails = (TrainOrderDetails) obj;
        trainOrderDetails.getClass();
        if (new TrainOrderDetails(null, null, null, null, 15, null).equals(trainOrderDetails)) {
            return null;
        }
        return new TrainOrderDetailsData(trainOrderDetails.getIcon_id(), trainOrderDetails.getTitle(), trainOrderDetails.getSubtitle());
    }
}
