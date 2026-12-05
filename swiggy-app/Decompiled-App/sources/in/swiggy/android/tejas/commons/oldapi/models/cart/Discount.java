package in.swiggy.android.tejas.commons.oldapi.models.cart;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class Discount implements Serializable {

    @SerializedName("discountLevel")
    public String mDiscountLevel;

    @SerializedName("displayMessage")
    public String mDisplayMessage;

    @SerializedName("type")
    public String mType;

    @SerializedName("minCartAmount")
    public double mMinimumCartAmount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("flatDiscountAmount")
    public double mFlatDiscountAmount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("percentDiscount")
    public double mPercentDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("percentDiscountAbsoluteCap")
    public double mPercentDiscountAbsoluteMax = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    public final String toString() {
        return "Discount{mType='" + this.mType + "', mDisplayMessage=" + this.mDisplayMessage + ", mDiscountLevel=" + this.mDiscountLevel + ", mMinimumCartAmount=" + this.mMinimumCartAmount + ", mFlatDiscountAmount=" + this.mFlatDiscountAmount + ", mPercentDiscount=" + this.mPercentDiscount + ", mPercentDiscountAbsoluteCap=" + this.mPercentDiscountAbsoluteMax + '}';
    }
}
