package in.swiggy.android.tejas.oldapi.network.requests;

import com.appsflyer.AppsFlyerProperties;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    @SerializedName("call_wait_time")
    public String mCallWaitTime;

    @SerializedName(AppsFlyerProperties.CHANNEL)
    public String mChannel;

    @SerializedName("chat_wait_time")
    public String mChatWaitTime;

    @SerializedName("initiated_at")
    public String mInitiatedAt;

    @SerializedName("main_category")
    public String mMainCategory;

    @SerializedName("order_id")
    public String mOrderId;

    @SerializedName("sub_category")
    public String mSubCategory;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
