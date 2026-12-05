package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantOutlets;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantChain;", "restaurantChains", "Ljava/util/List;", "a", "()Ljava/util/List;", "setRestaurantChains", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantOutlets implements Serializable {

    @SerializedName("otherOutlets")
    @NotNull
    private List<? extends RestaurantChain> restaurantChains = new ArrayList();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getRestaurantChains() {
        return this.restaurantChains;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RestaurantOutlets) && Intrinsics.e(this.restaurantChains, ((RestaurantOutlets) obj).restaurantChains);
    }

    public final int hashCode() {
        return this.restaurantChains.hashCode();
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
