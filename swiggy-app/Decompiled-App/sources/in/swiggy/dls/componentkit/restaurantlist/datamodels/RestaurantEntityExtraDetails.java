package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/restaurantlist/datamodels/RestaurantEntityExtraDetails;", "Ljava/io/Serializable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantEntityExtraDetails implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81834a;

    public RestaurantEntityExtraDetails(boolean z) {
        this.f81834a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RestaurantEntityExtraDetails) && this.f81834a == ((RestaurantEntityExtraDetails) obj).f81834a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81834a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("RestaurantEntityExtraDetails(isFirstItemAndEligibleForExpressLottie=", ")", this.f81834a);
    }
}
