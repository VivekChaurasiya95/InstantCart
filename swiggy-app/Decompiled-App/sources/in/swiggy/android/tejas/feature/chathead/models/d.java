package in.swiggy.android.tejas.feature.chathead.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/chathead/models/d;", "", "", "orderId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "orderRestaurantName", "b", "orderType", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("orderId")
    @NotNull
    private final String orderId;

    @SerializedName("orderRestaurantName")
    @NotNull
    private final String orderRestaurantName;

    @SerializedName("orderType")
    @NotNull
    private final String orderType;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderRestaurantName() {
        return this.orderRestaurantName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.orderId, dVar.orderId) && Intrinsics.e(this.orderRestaurantName, dVar.orderRestaurantName) && Intrinsics.e(this.orderType, dVar.orderType);
    }

    public final int hashCode() {
        return this.orderType.hashCode() + w.b(this.orderId.hashCode() * 31, 31, this.orderRestaurantName);
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.orderRestaurantName;
        return l.v(w.w("Meta(orderId=", str, ", orderRestaurantName=", str2, ", orderType="), this.orderType, ")");
    }
}
