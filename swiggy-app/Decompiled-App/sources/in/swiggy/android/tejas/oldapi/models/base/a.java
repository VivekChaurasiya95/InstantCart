package in.swiggy.android.tejas.oldapi.models.base;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    @SerializedName("final_price")
    public double mFinalPrice;

    @SerializedName("mealDescription")
    public String mMealDescription;

    @SerializedName("in_stock")
    public boolean mMealInStock;

    @SerializedName("mealId")
    public String mMealItemID;

    @SerializedName("name")
    public String mMealName;

    @SerializedName("quantity")
    public int mMealQuantity;

    @SerializedName("subtotal")
    public double mMealSubtotal;

    @SerializedName("subtotal_trade_discount")
    public double mMealSubtotalTD;

    @SerializedName("total")
    public double mMealTotal;

    public final String toString() {
        return m.t().c(this);
    }
}
