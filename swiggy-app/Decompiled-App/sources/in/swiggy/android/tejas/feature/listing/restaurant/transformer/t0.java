package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.DiscountInfo;
import com.swiggy.presentation.food.v2.ItemNudge;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c movComputationTypeTransformer;

    public t0(in.swiggy.android.tejas.commons.transformers.c cVar, d0 d0Var) {
        cVar.getClass();
        this.ctaTransformer = cVar;
        this.movComputationTypeTransformer = d0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ItemNudge itemNudge = (ItemNudge) obj;
        itemNudge.getClass();
        Double dValueOf = null;
        if (itemNudge.equals(new ItemNudge(0, 0, 0, null, null, null, 0, 0, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null))) {
            return null;
        }
        Double dValueOf2 = Double.valueOf(itemNudge.getMin_value());
        Double dValueOf3 = Double.valueOf(itemNudge.getMax_value());
        Integer numValueOf = Integer.valueOf(itemNudge.getPriority());
        String coupon_code = itemNudge.getCoupon_code();
        String locked_message = itemNudge.getLocked_message();
        String unlocked_message = itemNudge.getUnlocked_message();
        int min_item_count = itemNudge.getMin_item_count();
        int max_item_count = itemNudge.getMax_item_count();
        String type = itemNudge.getType();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = itemNudge.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        DiscountInfo discount_info = itemNudge.getDiscount_info();
        String discount_type = discount_info != null ? discount_info.getDiscount_type() : null;
        if (discount_type == null) {
            discount_type = "";
        }
        DiscountInfo discount_info2 = itemNudge.getDiscount_info();
        Integer numValueOf2 = discount_info2 != null ? Integer.valueOf(discount_info2.getValue_()) : null;
        if (numValueOf2 != null) {
            dValueOf = Double.valueOf(numValueOf2.intValue());
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo discountInfo = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo(discount_type, Double.valueOf(dValueOf != null ? dValueOf.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        MovComputationType movComputationType = (MovComputationType) this.movComputationTypeTransformer.transform(itemNudge.getMov_computation_type());
        if (movComputationType == null) {
            movComputationType = MovComputationType.MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE;
        }
        return new RestaurantItemNudge(dValueOf2, dValueOf3, numValueOf, coupon_code, locked_message, unlocked_message, min_item_count, max_item_count, type, cta2, discountInfo, movComputationType);
    }
}
