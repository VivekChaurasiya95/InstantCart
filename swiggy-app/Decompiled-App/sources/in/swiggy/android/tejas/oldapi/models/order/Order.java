package in.swiggy.android.tejas.oldapi.models.order;

import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.oldapi.models.cart.v;
import in.swiggy.android.tejas.oldapi.models.cart.x0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class Order {
    public static final String ORDER_STATUS_DELIVERED = "delivered";
    public static final String ORDER_STATUS_PROCESSING = "processing";

    @SerializedName("brand_id")
    public String brandId;

    @SerializedName("cafe_data")
    public a cafeData;

    @SerializedName("cancellation_refund_amount")
    public double cancellationRefundAmount;

    @SerializedName("category_info_json")
    public String categoryInfo;

    @SerializedName("child_orders")
    public List<Order> childOrders;

    @SerializedName("default_delivery_text")
    public String defaultDeliveryText;

    @SerializedName("irctc_data")
    public g irctcData;

    @SerializedName("is_bulk_order")
    public Boolean isBulkOrder;

    @SerializedName("is_dormant_user")
    public boolean isDormantUser;

    @SerializedName("is_swiggy_black_applicable")
    public boolean isSwiggyBlackApplicable;
    public long mCancellationCode;
    public String mCancellationReason;

    @SerializedName("mCancellationTime")
    public long mCancellationTime;

    @SerializedName("charges")
    public j mCharges;

    @SerializedName("coupon_applied")
    public String mCouponApplied;

    @SerializedName("coupon_discount")
    private double mCouponDiscount;

    @SerializedName("customer_care_number")
    public String mCustomerCareNumber;

    @SerializedName("delivered_time_in_seconds")
    public long mDeliveredTime;
    public long mDeliveredTimeMS;

    @SerializedName("delivery_address")
    public Address mDeliveryAddress;

    @SerializedName("delivery_boy")
    public d mDeliveryBoy;
    public long mDispatchTime;

    @SerializedName("endTime")
    public String mEndTime;

    @SerializedName("free_gifts")
    public List<v> mFreeGifts;

    @SerializedName("has_rating")
    public int mHasRating;

    @SerializedName("is_cancellable")
    private boolean mIsCancellable;

    @SerializedName("is_feedback_submitted")
    public boolean mIsFeedbackSubmitted;

    @SerializedName("first_order")
    public String mIsFirstOrder;

    @SerializedName("is_long_distance")
    public boolean mIsLongDistance;
    public boolean mIsPastOrder;

    @SerializedName("is_refund_initiated")
    public boolean mIsRefundInitiated;

    @SerializedName("is_assured")
    public boolean mIsSwiggyAssured;

    @SerializedName("on_time")
    public boolean mOnTime;

    @SerializedName("configurations")
    private k mOrderConfiguration;

    @SerializedName("order_delivery_status")
    public String mOrderDeliveryStatus;

    @SerializedName("order_discount")
    public double mOrderDiscount;

    @SerializedName("order_id")
    public String mOrderId;

    @SerializedName("order_payment_method")
    public String mOrderPaymentMethod;

    @SerializedName("order_placement_status")
    public int mOrderPlacementStatus;

    @SerializedName(in.swiggy.android.tejas.oldapi.models.tracknew.o.ORDER_STATE_MESSAGE_KEY)
    public String mOrderStatus;

    @SerializedName("order_status_info_text")
    public String mOrderStatusInfoText;

    @SerializedName("ordered_time_in_seconds")
    public long mOrderTime;
    public long mOrderTimeMS;

    @SerializedName("order_time")
    public String mOrderTimeString;

    @SerializedName(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    public String mOrderType;
    public in.swiggy.android.tejas.feature.order.history.model.f mPLData;

    @SerializedName("payment_method")
    public String mPaymentMode;

    @SerializedName("payment")
    public String mPaymentStatus;

    @SerializedName("post_status")
    public String mPostStatus;

    @SerializedName("restaurant_address")
    public String mRestaurantAddress;

    @SerializedName("restaurant_area")
    public String mRestaurantArea;

    @SerializedName("restaurant_area_name")
    public String mRestaurantAreaName;

    @SerializedName("restaurant_cover_image_id")
    public String mRestaurantCoverImageId;

    @SerializedName("restaurant_coverage_area")
    public String mRestaurantCoverageArea;

    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    public String mRestaurantId;

    @SerializedName("restaurant_name")
    public String mRestaurantName;

    @SerializedName("startTime")
    public String mStartTime;
    public double mSubTotalAmount;
    public int mSubTotalQuantity;

    @SerializedName("success_message")
    public String mSuccessMessage;

    @SerializedName("success_message_info")
    public String mSuccessMessageInfo;

    @SerializedName("success_message_type")
    public String mSuccessMessageType;

    @SerializedName("success_title")
    public String mSuccessTitle;

    @SerializedName("order_tax")
    public double mTaxAmount;
    public double mTaxPercentage;

    @SerializedName("order_total")
    public double mTotalAmount;

    @SerializedName("trade_discount")
    private double mTradeDiscount;

    @SerializedName("order_delivery_charge")
    public String orderDeliveryCharge;

    @SerializedName("rating_meta")
    public p orderRatingMeta;

    @SerializedName("parent_order_id")
    public String parentOrderId;

    @SerializedName("restaurant_locality")
    public String restaurantLocality;
    public List<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b> shipments;
    private static final SimpleDateFormat sDateFormatter = new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT);
    private static final String TAG = Order.class.getSimpleName();

    @SerializedName("order_meals")
    public List<l> mMealItems = new ArrayList();

    @SerializedName("order_items")
    public List<OrderItem> mOrderItems = new ArrayList();

    @SerializedName("rendering_details")
    public List<t> mRenderingDetailItems = new ArrayList();
    public State mOrderState = State.PLACED_AT_RESTAURANT;

    @SerializedName("restaurant_order_rating")
    public double restaurantRating = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("show_rate_us")
    public boolean showRateUs = true;

    @SerializedName("order_subscriptions")
    public List<x0> mSubscriptionItems = new ArrayList(1);

    public enum State {
        PLACED_AT_RESTAURANT,
        ARRIVED_AT_RESTAURANT,
        DISPATCHED,
        DELIVERED,
        CANCELED_BY_SWIGGY
    }

    public static Order b(String str) {
        try {
            return (Order) kotlin.jvm.internal.m.t().a(str, Order.class);
        } catch (Throwable th) {
            w.l(TAG, th);
            return null;
        }
    }

    public final boolean a() {
        try {
            in.swiggy.android.tejas.feature.order.history.model.f fVar = this.mPLData;
            if (fVar != null) {
                return fVar.e();
            }
            return (this.orderRatingMeta.getDeliveryRating() == null || TextUtils.isEmpty(this.orderRatingMeta.getDeliveryRating().getRating()) || Integer.valueOf(this.orderRatingMeta.getDeliveryRating().getRating()).intValue() != 0) ? false : true;
        } catch (NumberFormatException e2) {
            w.l(TAG, e2);
            return false;
        }
    }

    public final String c() {
        String str = this.brandId;
        String strTrim = str == null ? null : str.trim();
        if (TextUtils.isEmpty(strTrim)) {
            return null;
        }
        return strTrim;
    }

    public final Restaurant d() {
        Restaurant restaurant = new Restaurant();
        restaurant.mId = this.mRestaurantId;
        restaurant.mName = this.mRestaurantName;
        restaurant.coverImageId = this.mRestaurantCoverImageId;
        restaurant.mArea = this.mRestaurantArea;
        restaurant.parentId = c();
        restaurant.mIsOpen = true;
        return restaurant;
    }

    public final boolean e() {
        String str = this.mOrderType;
        return str != null && str.equalsIgnoreCase(in.swiggy.android.tejas.commons.oldapi.models.reorder.a.CAFE_ORDER);
    }

    public final boolean f() {
        String str;
        d dVar = this.mDeliveryBoy;
        return (dVar == null || (str = dVar.mName) == null || str.trim().isEmpty()) ? false : true;
    }

    public final boolean g() {
        k kVar = this.mOrderConfiguration;
        return kVar != null && kVar.a();
    }

    public final boolean h() {
        k kVar = this.mOrderConfiguration;
        return kVar != null && kVar.b();
    }

    public final boolean i() {
        try {
            in.swiggy.android.tejas.feature.order.history.model.f fVar = this.mPLData;
            if (fVar != null) {
                return fVar.h();
            }
            return (this.orderRatingMeta.getRestaurantRating() == null || TextUtils.isEmpty(this.orderRatingMeta.getRestaurantRating().getRating()) || Integer.valueOf(this.orderRatingMeta.getRestaurantRating().getRating()).intValue() != 0) ? false : true;
        } catch (NumberFormatException e2) {
            w.l(TAG, e2);
            return false;
        }
    }

    public final void j(k kVar) {
        this.mOrderConfiguration = kVar;
    }

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
