package in.swiggy.android.tejas.oldapi.models;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.oldapi.models.order.Order;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    @SerializedName("collect")
    public String collect;

    @SerializedName("order")
    public Order order;

    public final String toString() {
        return "CheckFeedback{collect='" + this.collect + "', order=" + this.order + '}';
    }
}
