package in.swiggy.android.tejas.commons.oldapi.models.offers;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import in.swiggy.android.tejas.commons.oldapi.models.offers.carddata.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/offers/CouponMenuCard;", "Lin/swiggy/android/tejas/commons/feature/listing/base/BaseCard;", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/d;", "dataCode", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/d;", "e", "()Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CouponMenuCard extends BaseCard {

    @SerializedName("data")
    private final d dataCode = null;

    /* JADX INFO: renamed from: e, reason: from getter */
    public final d getDataCode() {
        return this.dataCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CouponMenuCard) && Intrinsics.e(this.dataCode, ((CouponMenuCard) obj).dataCode);
    }

    public final int hashCode() {
        d dVar = this.dataCode;
        if (dVar == null) {
            return 0;
        }
        return dVar.hashCode();
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.base.BaseCard
    public final String toString() {
        return "CouponMenuCard(dataCode=" + this.dataCode + ")";
    }
}
