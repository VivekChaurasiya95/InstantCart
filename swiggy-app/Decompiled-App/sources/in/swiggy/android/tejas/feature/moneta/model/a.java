package in.swiggy.android.tejas.feature.moneta.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    @SerializedName("order_id")
    public String orderId;

    @SerializedName("status")
    public String status = "CONFIRMED";

    public a(String str) {
        this.orderId = str;
    }
}
