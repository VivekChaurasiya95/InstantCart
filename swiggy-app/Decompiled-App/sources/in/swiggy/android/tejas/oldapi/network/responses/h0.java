package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class h0 {

    @SerializedName("customer_care_number")
    public String mCustomerCareNumber;

    @SerializedName("orders")
    public List<Order> mOrders = new ArrayList();

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleOrderResponseData{mCustomerCareNumber='");
        sb.append(this.mCustomerCareNumber);
        sb.append("', mSingleOrderStatus=");
        return androidx.activity.a.p(sb, this.mOrders, '}');
    }
}
