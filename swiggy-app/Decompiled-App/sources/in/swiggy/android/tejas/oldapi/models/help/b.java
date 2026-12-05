package in.swiggy.android.tejas.oldapi.models.help;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public static final String ARCHIVED = "archived";
    public static final String OPEN = "open";

    @SerializedName("createdAt")
    public long createdAt;

    @SerializedName("id")
    public String id;

    @SerializedName("issueId")
    public String issueId;

    @SerializedName("layerConversationId")
    public String layerConversationId;

    @SerializedName("layerUserId")
    public String layerUserId;

    @SerializedName(PaymentConstants.ORDER_DETAILS_CAMEL)
    public j orderDetails;

    @SerializedName("orderId")
    public String orderId;

    @SerializedName("state")
    public String state;

    @SerializedName("status")
    public String status;

    @SerializedName("subject")
    public String subject;

    @SerializedName("updatedAt")
    public long updatedAt;

    @SerializedName(AnalyticsAttribute.USER_ID_ATTRIBUTE)
    public String userId;
}
