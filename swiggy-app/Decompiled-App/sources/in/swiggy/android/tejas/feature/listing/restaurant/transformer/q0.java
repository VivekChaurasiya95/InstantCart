package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.Fee;
import com.swiggy.presentation.food.v2.FeeDetails;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantFee;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c feeDetailTransformer;

    public q0(v vVar) {
        this.feeDetailTransformer = vVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FeeDetails feeDetails = (FeeDetails) obj;
        feeDetails.getClass();
        RestaurantFee restaurantFee = new RestaurantFee();
        restaurantFee.title = feeDetails.getTitle();
        restaurantFee.amount = feeDetails.getAmount();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = feeDetails.getFees().iterator();
        while (it.hasNext()) {
            FeeDetail feeDetail = (FeeDetail) this.feeDetailTransformer.transform((Fee) it.next());
            if (feeDetail != null) {
                arrayList.add(feeDetail);
            }
        }
        restaurantFee.feeDetailsList = arrayList;
        restaurantFee.icon = feeDetails.getIcon();
        restaurantFee.message = feeDetails.getMessage();
        restaurantFee.strikeOffText = feeDetails.getStrike_off_text();
        return restaurantFee;
    }
}
