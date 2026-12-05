package in.swiggy.android.tejas.oldapi.network.requests;

import com.google.gson.annotations.SerializedName;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.tejas.feature.timeline.model.Destination;

/* JADX INFO: loaded from: classes.dex */
public class j {

    @SerializedName("customerId")
    private String mCustomerID;

    @SerializedName("userType")
    private String mUserType = Destination.TYPE_CUSTOMER;

    @SerializedName(LogSubCategory.Context.DEVICE)
    private in.swiggy.android.commons.utils.y postableDeviceDetailsSPNS;

    public j(String str, in.swiggy.android.commons.utils.y yVar) {
        this.mCustomerID = str;
        this.postableDeviceDetailsSPNS = yVar;
    }

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
