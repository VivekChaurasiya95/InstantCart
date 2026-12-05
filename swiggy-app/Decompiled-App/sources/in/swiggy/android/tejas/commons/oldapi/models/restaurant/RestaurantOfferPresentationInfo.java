package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantOfferPresentationInfo;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferPresentationInfo;", "offerPresentationInfo", "Ljava/util/List;", "a", "()Ljava/util/List;", "b", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantOfferPresentationInfo implements Serializable {

    @SerializedName("offer_presentation_info")
    private List<OfferPresentationInfo> offerPresentationInfo;

    public RestaurantOfferPresentationInfo(int i2) {
        this.offerPresentationInfo = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getOfferPresentationInfo() {
        return this.offerPresentationInfo;
    }

    public final void b(ArrayList arrayList) {
        this.offerPresentationInfo = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RestaurantOfferPresentationInfo) && Intrinsics.e(this.offerPresentationInfo, ((RestaurantOfferPresentationInfo) obj).offerPresentationInfo);
    }

    public final int hashCode() {
        List<OfferPresentationInfo> list = this.offerPresentationInfo;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("RestaurantOfferPresentationInfo(offerPresentationInfo=", ")", this.offerPresentationInfo);
    }

    public RestaurantOfferPresentationInfo() {
        this(0);
    }
}
