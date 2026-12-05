package in.swiggy.grouporder.data.models;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupOrderCartItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lin/swiggy/grouporder/data/models/g;", "", "Lin/swiggy/grouporder/data/models/h;", "a", "Lin/swiggy/grouporder/data/models/h;", "b", "()Lin/swiggy/grouporder/data/models/h;", "userDetails", "", "Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/GroupOrderCartItem;", "Ljava/util/List;", "()Ljava/util/List;", "userCart", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_details")
    @NotNull
    private final h userDetails;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("user_cart")
    @NotNull
    private final List<GroupOrderCartItem> userCart;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getUserCart() {
        return this.userCart;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final h getUserDetails() {
        return this.userDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.userDetails, gVar.userDetails) && Intrinsics.e(this.userCart, gVar.userCart);
    }

    public final int hashCode() {
        return this.userCart.hashCode() + (this.userDetails.hashCode() * 31);
    }

    public final String toString() {
        return "UserCart(userDetails=" + this.userDetails + ", userCart=" + this.userCart + ")";
    }
}
