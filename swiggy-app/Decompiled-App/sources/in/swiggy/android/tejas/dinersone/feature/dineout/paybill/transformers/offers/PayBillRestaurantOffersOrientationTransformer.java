package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.OrientationType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersOrientationTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OrientationType;", "<init>", "()V", "type", "mapAnimationType", "(Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OrientationType;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OrientationType;", "t", "transform", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillRestaurantOffersOrientationTransformer implements c {
    private final OrientationType mapAnimationType(PayAtRestaurantOffers.OrientationType type) {
        return Intrinsics.e(type, PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_HORIZONTAL.INSTANCE) ? OrientationType.ORIENTATION_TYPE_HORIZONTAL : OrientationType.ORIENTATION_TYPE_VERTICAL;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public OrientationType transform(@NotNull PayAtRestaurantOffers.OrientationType t) {
        t.getClass();
        return mapAnimationType(t);
    }
}
