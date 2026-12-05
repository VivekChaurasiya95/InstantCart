package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class l0 {

    @SerializedName("id")
    public String mItemId;

    @SerializedName("quantity")
    public String mItemQuantity;

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutOfStockItem{mItemId=");
        sb.append(this.mItemId);
        sb.append(", mItemQuantity=");
        return androidx.camera.camera2.internal.l.t(sb, this.mItemQuantity, '}');
    }
}
