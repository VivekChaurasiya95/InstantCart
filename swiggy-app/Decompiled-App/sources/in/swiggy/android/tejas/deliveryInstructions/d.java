package in.swiggy.android.tejas.deliveryInstructions;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/deliveryInstructions/d;", "", "Lin/swiggy/android/tejas/feature/address/model/Address;", "deliveryAddress", "Lin/swiggy/android/tejas/feature/address/model/Address;", "a", "()Lin/swiggy/android/tejas/feature/address/model/Address;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("delivery_address")
    @NotNull
    private final Address deliveryAddress;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.deliveryAddress, ((d) obj).deliveryAddress);
    }

    public final int hashCode() {
        return this.deliveryAddress.hashCode();
    }

    public final String toString() {
        return "EditOrderData(deliveryAddress=" + this.deliveryAddress + ")";
    }
}
