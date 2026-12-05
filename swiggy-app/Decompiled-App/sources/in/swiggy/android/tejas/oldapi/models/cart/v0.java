package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class v0 {

    @SerializedName("address_sort")
    public AddressSortingWeight addressSortingWeight;

    @SerializedName("cancellation_message")
    public in.swiggy.android.tejas.feature.cart.a cancellationMessage;

    @SerializedName("configurations")
    public in.swiggy.android.tejas.oldapi.models.d cartConfiguration;

    @SerializedName("cartId")
    public String cartId;

    @SerializedName("cart_total_shown_to_coupon")
    public double cartTotalForCoupon;

    @SerializedName("coupon_details")
    public o couponDetails;

    @SerializedName("tipDetails")
    public in.swiggy.android.tejas.oldapi.models.cart.detip.a deTipDetails;

    @SerializedName("tipExperimentData")
    public in.swiggy.android.tejas.oldapi.models.cart.detip.c deTipExperimentData;

    @SerializedName("discount_message")
    public String discountMessage;

    @SerializedName("discount_message_type")
    public String discountMessageType;

    @SerializedName("is_away_location")
    public boolean isAwayLocation;

    @SerializedName("last_mile")
    public Double lastMile;

    @SerializedName("cart_subtotal")
    public double mCartSubtotal;

    @SerializedName("cart_total")
    public double mCartTotal;

    @SerializedName("total_without_coupon_discount")
    public double mCartTotalWithoutDiscount;

    @SerializedName("coupon_code")
    public String mCouponCode;

    @SerializedName("coupon_discount_total")
    public double mCouponDiscount;

    @SerializedName("coupon_error_message")
    public String mCouponErrorMessage;

    @SerializedName("coupon_success_message")
    public String mCouponSuccessMsg;

    @SerializedName("delivery_charges")
    public String mDeliveryCharge;

    @SerializedName("delivery_fee_type")
    public Integer mFeeType;

    @SerializedName("is_assured")
    public boolean mIsSwiggyAssured;

    @SerializedName("order_total")
    public double mOrderTotal;

    @SerializedName("cart_popup_msg")
    public String mPopupMessage;

    @SerializedName("cart_popup_title")
    public String mPopupTitle;

    @SerializedName("restaurant_details")
    public Restaurant mRestaurant;

    @SerializedName("cross_selling_suggestion")
    public y0 mSuggestions;

    @SerializedName("cart_total_count")
    public Integer mTotalOrderCount;

    @SerializedName("new_rendering_model")
    public boolean newRenderingModel;

    @SerializedName("originalCartId")
    public String originalCartId;

    @SerializedName("subscription_nudge")
    public s0 reviewCartSubscriptionNudge;

    @SerializedName("special_fee")
    public Double specialFee;

    @SerializedName("crouton")
    public SurgeCrouton surgeCrouton;

    @SerializedName("cart_menu_items")
    public List<in.swiggy.android.tejas.commons.oldapi.models.cart.b> mCartItems = new ArrayList(1);

    @SerializedName("subscription_items")
    public List<x0> mSubscriptionItems = new ArrayList(1);

    @SerializedName("is_coupon_valid")
    public boolean mIsCouponValid = false;

    @SerializedName("unavailable_items")
    public List<l0> mOutOfStockItems = new ArrayList(1);

    @SerializedName("cod_enabled")
    public boolean mCODEnabled = true;

    @SerializedName("cart_popup_version")
    public Float mPopUpVersion = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    @SerializedName("rendering_details")
    public List<n0> mBillRendering = new ArrayList();

    @SerializedName("addresses")
    public List<Address> mAddresses = new ArrayList(1);

    @SerializedName("trade_discount_reward_list")
    public List<String> mTradeDiscountRewardType = new ArrayList(1);

    @SerializedName("group_tag_details")
    public List<q0> discountedItemGroupTagDetails = new ArrayList(1);

    @SerializedName("discount_total")
    public Double totalDiscount = null;

    @SerializedName("user_flow_info")
    public f1 userFlowInfo = null;

    public final double a() {
        return this.mCartTotal;
    }

    public final double b() {
        return this.mIsCouponValid ? this.mCartTotalWithoutDiscount : this.mCartTotal;
    }

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
