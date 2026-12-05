package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.OfferSubType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/OfferSubTypeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferSubType;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/dinersone/deals/v1/OfferSubType;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferSubType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferSubTypeTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public OfferSubType transform(@NotNull com.swiggy.dinersone.deals.v1.OfferSubType t) {
        t.getClass();
        if (Intrinsics.e(t, com.swiggy.dinersone.deals.v1.OfferSubType.OFFER_SUB_TYPE_INVALID.INSTANCE)) {
            return null;
        }
        if (Intrinsics.e(t, com.swiggy.dinersone.deals.v1.OfferSubType.OFFER_SUB_TYPE_TOTAL_BILL.INSTANCE)) {
            return OfferSubType.TOTAL_BILL;
        }
        if (Intrinsics.e(t, com.swiggy.dinersone.deals.v1.OfferSubType.OFFER_SUB_TYPE_BUFFET.INSTANCE)) {
            return OfferSubType.BUFFET;
        }
        if (t instanceof com.swiggy.dinersone.deals.v1.OfferSubType.Unrecognized) {
            return null;
        }
        p.j();
        return null;
    }
}
