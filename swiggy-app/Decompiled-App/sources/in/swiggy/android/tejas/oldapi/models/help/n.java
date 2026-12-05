package in.swiggy.android.tejas.oldapi.models.help;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.oldapi.models.order.Order;

/* JADX INFO: loaded from: classes7.dex */
public class n {

    @SerializedName("activeRefunds")
    public a activeRefunds;

    @SerializedName("conversations")
    public c conversations;

    @SerializedName("issueTypes")
    public g issues;

    @SerializedName("doesConversationExist")
    public boolean mDoesConversationExist;

    @SerializedName("hasMultipleOrders")
    public boolean mHasMultipleOrders;

    @SerializedName("lastOrder")
    public Order mLatestOrder;

    public final String toString() {
        return "RecentOrderHelpResponseData{mLatestOrder=" + this.mLatestOrder + ",mIssues=" + this.issues + "} " + super.toString();
    }
}
