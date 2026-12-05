package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class FeedbackOrder implements Serializable {

    @SerializedName("collect")
    public boolean collect;

    @SerializedName("crouton_type")
    public String croutonType;

    @SerializedName("icon_type")
    public String iconType;

    @SerializedName("de_name")
    public String mDeliveryBoyName;

    @SerializedName("order_delivery_status")
    public String mOrderDeliveryStatus;

    @SerializedName("order_id")
    public String mOrderId;

    @SerializedName("order_items")
    public List<OrderItem> mOrderItems;

    @SerializedName("ordered_time_in_seconds")
    public long mOrderTime;

    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    public String mRestaurantId;

    @SerializedName("restaurant_name")
    public String mRestaurantName;

    @SerializedName("order_total")
    public double mTotalAmount;

    @SerializedName("message_body")
    public String messageBody;

    @SerializedName("message_title")
    public String messageTitle;

    @SerializedName(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    public String orderType;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
