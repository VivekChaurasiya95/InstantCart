package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.oldapi.models.cart.v0;

/* JADX INFO: loaded from: classes7.dex */
public class e0 extends in.swiggy.android.tejas.commons.api.models.b {
    private static final int STATUS_CODE_ADDRESS_ID_INCORRECT = 10;
    private static final int STATUS_CODE_CAFE_AUTHORIZATION_ERROR = 29;
    private static final int STATUS_CODE_CLEAR_CART = 1;
    private static final int STATUS_CODE_INVENTORY_DOWN = 13;
    private static final int STATUS_CODE_ITEM_OOS = 8;
    private static final int STATUS_CODE_OOS = 7;
    private static final int STATUS_CODE_ORDER_VALUE_INSUFFICIENT = 41;
    private static final int STATUS_CODE_RESTAURANT_CLOSED = 6;
    private static final int STATUS_CODE_RESTAURANT_UNSERVICEABLE = 9;
    private static final int STATUS_CODE_SIMILAR_RESTAURANTS = 43;
    private static final int STATUS_CODE_SITE_CLOSED = 5;
    private static final int STATUS_CODE_SUBSCRIPTION_NOT_VALID = 21;
    private static final int STATUS_CODE_TOO_MANY_ITEMS = 11;

    @SerializedName("ctaAction")
    public String ctaAction;

    @SerializedName("cta_meta")
    public in.swiggy.android.tejas.oldapi.models.cart.s ctaMeta;

    @SerializedName("ctaText")
    public String ctaText;

    @SerializedName("ctaIcon")
    public String mIcon;

    @SerializedName("data")
    public v0 mReviewedCart;

    @SerializedName("stayOnCartScreen")
    public boolean mStayOnCart;

    @SerializedName("titleMessage")
    public String mTitle;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
