package in.swiggy.android.tejas.feature.cart;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class e {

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
    public h mMeta;

    @SerializedName("sub_details")
    public List<f> mSubDetails = new ArrayList();

    @SerializedName("type")
    public String mType;

    @SerializedName("value")
    public String mValue;

    public final String toString() {
        return m.t().c(this);
    }
}
