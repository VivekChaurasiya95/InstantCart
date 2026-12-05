package in.swiggy.android.tejas.oldapi.models.order;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class n {

    @SerializedName("orders")
    public List<Order> mOrders = new ArrayList(1);

    @SerializedName("total_orders")
    public int totalOrders;

    public final String toString() {
        return androidx.activity.a.p(new StringBuilder("OrderList{mOrder="), this.mOrders, '}');
    }
}
