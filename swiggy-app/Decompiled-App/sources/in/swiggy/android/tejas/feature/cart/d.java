package in.swiggy.android.tejas.feature.cart;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    @SerializedName("id")
    public String mItemId;

    @SerializedName("quantity")
    public String mItemQuantity;

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutOfStockItem{mItemId=");
        sb.append(this.mItemId);
        sb.append(", mItemQuantity=");
        return l.t(sb, this.mItemQuantity, '}');
    }
}
