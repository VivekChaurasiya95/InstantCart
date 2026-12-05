package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class n0 {

    @SerializedName("discount_message")
    public String discountMessage;

    @SerializedName("icon")
    public String imgSurgeIcon;

    @SerializedName("display_text")
    public String mDisplayText;

    @SerializedName("hierarchy")
    public String mHierarchy;

    @SerializedName("info_text")
    public String mInfoText;

    @SerializedName("intermediateText")
    public String mIntermediateText;

    @SerializedName("is_collapsible")
    public String mIsCollapsible;

    @SerializedName("is_negative")
    public boolean mIsNegative;

    @SerializedName(PayU3DS2Constants.KEY)
    public String mKey;

    @SerializedName("meta")
    public r0 mMeta;

    @SerializedName("sub_details")
    public List<o0> mSubDetails = new ArrayList();

    @SerializedName("type")
    public String mType;

    @SerializedName("value")
    public String mValue;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
