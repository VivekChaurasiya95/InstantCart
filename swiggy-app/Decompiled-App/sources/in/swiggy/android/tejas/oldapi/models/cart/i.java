package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    @SerializedName("coupon_code")
    public String couponCode;

    @SerializedName("coupon_type")
    public String couponType;

    public i(String str, String str2) {
        this.couponType = str;
        this.couponCode = str2;
    }
}
