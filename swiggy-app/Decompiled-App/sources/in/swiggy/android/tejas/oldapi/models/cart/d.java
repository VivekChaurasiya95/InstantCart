package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {

    @SerializedName("address_nudge_check")
    public boolean addressNudgeShown;

    @SerializedName("batch_opt_in")
    public boolean batchOptIn;

    @SerializedName("cart_journey_ctx")
    public c cartContext;

    @SerializedName("cartLatLong")
    public e cartLatLng;

    @SerializedName("cart_update_coupon_request")
    public List<i> cartUpdateCouponRequest;

    @SerializedName("corporate_passcode")
    public String corporatePasscode;

    @SerializedName("cutleryComments")
    public String cutleryComments;

    @SerializedName("date")
    public long date;

    @SerializedName("tipDetails")
    public in.swiggy.android.tejas.oldapi.models.cart.detip.b deTipDetails;

    @SerializedName("delivery_type_opt_in")
    public boolean deliveryTypeOptIn;

    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    public String mAddressId;

    @SerializedName("couponCode")
    public String mCouponCode;

    @SerializedName("parent_restaurant_id")
    public String mParentRestaurantId;

    @SerializedName(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)
    public String mRestaurantId;

    @SerializedName(EntityTileTextContainer.RX_NAME)
    public String mRestaurantName;

    @SerializedName("orderComment")
    public String orderComment;

    @SerializedName("p_segment_id")
    public String pSegmentId;

    @SerializedName("selected_drop_off_instruction_ids")
    public List<String> selectedDeliveryInstructions;

    @SerializedName("shared")
    public boolean shared;

    @SerializedName("userLiveLat")
    public Double userLiveLat;

    @SerializedName("userLiveLng")
    public Double userLiveLng;

    @SerializedName("cartItems")
    public List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> mCartItems = new ArrayList(1);

    @SerializedName("cart_type")
    public CartType mCartType = CartType.REGULAR;

    @SerializedName("subscriptionItems")
    public List<d1> subscriptionCartItems = new ArrayList(1);

    @SerializedName("removed_plan_ids")
    public List<Long> removedSubscriptionPlanId = new ArrayList(1);

    @SerializedName("sld")
    public int isSld = 0;

    @SerializedName("first_time_user")
    public boolean firstTimeUser = true;

    @SerializedName("user_flow_info")
    public f1 userFlowInfo = null;

    @SerializedName("selected_sla_option")
    public String slaOption = null;

    @SerializedName("irctc_data")
    public in.swiggy.android.tejas.feature.irctc.b irctcPayload = null;

    @SerializedName("is_incognito_cart")
    public Boolean isIncognitoCart = Boolean.FALSE;

    @SerializedName("customer_selected_sla_option")
    public String customerSelectedSlaOption = null;

    @SerializedName("cart_saved_preferences")
    public Map<String, String> cartSavedPreferences = null;

    @SerializedName("savedPaymentInstruments")
    public a1 savedPaymentInstruments = null;

    @SerializedName("flowContext")
    public FlowContext flowContext = null;

    @SerializedName("cart_continuity_state_attributes")
    public Map<String, String> cartContinuityState = null;

    @SerializedName("ads_cart_voucher_cross_sell_widget")
    public a adsCartVoucherCrossSellWidget = null;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
