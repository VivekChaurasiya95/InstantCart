package in.swiggy.android.tejas.rating;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/rating/d;", "", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "", "orderTotal", "I", "b", "()I", PaymentConstants.ITEM_COUNT, "a", EntityTileTextContainer.TITLE, "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName(PaymentConstants.ITEM_COUNT)
    private final int itemCount;

    @SerializedName("orderId")
    @NotNull
    private final String orderId;

    @SerializedName("orderTotal")
    private final int orderTotal;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public d(String str, int i2, int i3, String str2) {
        str.getClass();
        str2.getClass();
        this.orderId = str;
        this.orderTotal = i2;
        this.itemCount = i3;
        this.title = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getOrderTotal() {
        return this.orderTotal;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.orderId, dVar.orderId) && this.orderTotal == dVar.orderTotal && this.itemCount == dVar.itemCount && Intrinsics.e(this.title, dVar.title);
    }

    public final int hashCode() {
        return this.title.hashCode() + l.b(this.itemCount, l.b(this.orderTotal, this.orderId.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str = this.orderId;
        int i2 = this.orderTotal;
        return com.google.android.gms.internal.ads.a.h(androidx.activity.a.r(i2, "OrderInfo(orderId=", str, ", orderTotal=", ", itemCount="), this.itemCount, ", title=", this.title, ")");
    }
}
