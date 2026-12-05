package in.swiggy.android.tejas.oldapi.models;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.oldapi.models.enums.AnalyticsEventType;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    @SerializedName("endPoint")
    public String mEndPoint;

    @SerializedName("eventData")
    public Map<String, String> mEventData;

    @SerializedName("eventTime")
    public long mEventDate;

    @SerializedName(AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE)
    public AnalyticsEventType mEventType;
}
