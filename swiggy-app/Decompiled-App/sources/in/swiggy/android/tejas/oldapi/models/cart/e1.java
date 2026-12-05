package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class e1 {

    @SerializedName("service_charges")
    public double mServiceCharge;

    @SerializedName("service_tax")
    public double mServiceTax;

    @SerializedName("vat")
    public double mVat;

    public final String toString() {
        return "Taxes{mVat=" + this.mVat + ", mServiceTax=" + this.mServiceTax + ", mServiceCharge=" + this.mServiceCharge + '}';
    }
}
