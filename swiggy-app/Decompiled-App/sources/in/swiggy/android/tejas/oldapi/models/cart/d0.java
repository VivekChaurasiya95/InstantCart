package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u0083\u00012\u00020\u0001:\u0001ZR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000bR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u000bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b&\u0010\u000bR\u001c\u0010'\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b(\u0010\u000bR\u001c\u0010)\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\t\u001a\u0004\b*\u0010\u000bR\u001a\u0010+\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001c\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\t\u001a\u0004\b5\u0010\u000bR\u001c\u00106\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b7\u0010\u000bR\u001a\u00109\u001a\u0002088\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R*\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\"\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010\"\u001a\u0004\bD\u0010$R(\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bF\u0010AR\u001c\u0010H\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010\t\u001a\u0004\bM\u0010\u000bR\"\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010\"\u001a\u0004\bO\u0010$R\"\u0010Q\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bQ\u0010\"\u001a\u0004\bR\u0010$R\u001c\u0010T\u001a\u0004\u0018\u00010S8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\"\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bY\u0010\"\u001a\u0004\bZ\u0010$R\u001c\u0010[\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001c\u0010_\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u0010\t\u001a\u0004\b`\u0010\u000bR\u001c\u0010b\u001a\u0004\u0018\u00010a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010f\u001a\u0004\u0018\u00010a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bf\u0010c\u001a\u0004\bg\u0010eR\u001c\u0010h\u001a\u0004\u0018\u00010a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bh\u0010c\u001a\u0004\bi\u0010eR\u001c\u0010j\u001a\u0004\u0018\u00010a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bj\u0010c\u001a\u0004\bk\u0010eR\u001c\u0010l\u001a\u0004\u0018\u00010a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bl\u0010c\u001a\u0004\bm\u0010eR\u001c\u0010n\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bn\u0010\\\u001a\u0004\bn\u0010^R\u001c\u0010o\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\bo\u0010\t\u001a\u0004\bp\u0010\u000bR\u001c\u0010q\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bq\u0010sR\u001c\u0010t\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\f\n\u0004\bt\u0010r\u001a\u0004\bt\u0010sR\u001c\u0010v\u001a\u0004\u0018\u00010u8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u001c\u0010{\u001a\u0004\u0018\u00010z8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001c\u0010\u007f\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u007f\u0010r\u001a\u0004\b\u007f\u0010sR&\u0010\u0081\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\"\u001a\u0005\b\u0082\u0001\u0010$¨\u0006\u0084\u0001"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/d0;", "", "", "createdAt", "Ljava/lang/Long;", "getCreatedAt", "()Ljava/lang/Long;", "", "cartState", "Ljava/lang/String;", "getCartState", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, PayUAnalyticsConstant.PA_CT_DATA_PARAM, EntityTileTextContainer.RX_NAME, "getRestaurantName", "parentRestaurantId", "b", "pSegmentId", "getPSegmentId", "cartId", "getCartId", "cartIdCamel", "getCartIdCamel", "originalCartId", "getOriginalCartId", "", "sld", "I", "getSld", "()I", "", "Lin/swiggy/android/tejas/commons/oldapi/models/cart/a;", "cartItems", "Ljava/util/List;", "getCartItems", "()Ljava/util/List;", "couponCode", "getCouponCode", "orderComment", "getOrderComment", "cutleryComments", "getCutleryComments", "date", "J", "getDate", "()J", "Lin/swiggy/android/tejas/feature/address/model/Address;", "selectedAddress", "Lin/swiggy/android/tejas/feature/address/model/Address;", "getSelectedAddress", "()Lin/swiggy/android/tejas/feature/address/model/Address;", "slaOption", "getSlaOption", "customerSelectedSlaOption", "getCustomerSelectedSlaOption", "", "deliveryTypeOptIn", "Z", "getDeliveryTypeOptIn", "()Z", "", "cartSavedPreferences", "Ljava/util/Map;", "getCartSavedPreferences", "()Ljava/util/Map;", "Lin/swiggy/android/tejas/oldapi/models/cart/i;", "cartUpdateCouponRequest", "getCartUpdateCouponRequest", "cartContinuityState", "getCartContinuityState", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "adsCartVoucherCrossSellWidget", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "getAdsCartVoucherCrossSellWidget", "()Lin/swiggy/android/tejas/oldapi/models/cart/a;", "restaurantCloudinaryImageId", "getRestaurantCloudinaryImageId", "mealItems", "getMealItems", "Lin/swiggy/android/tejas/oldapi/models/cart/x;", "mealIds", "getMealIds", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "getFlowContext", "()Lin/swiggy/android/tejas/feature/menu/FlowContext;", "Lin/swiggy/android/tejas/oldapi/models/cart/h;", "cartMenuItems", "a", "statusCode", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "statusMessage", "getStatusMessage", "", "orderTotal", "Ljava/lang/Double;", "getOrderTotal", "()Ljava/lang/Double;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ITEM_TOTAL, "getItemTotal", "cartTotalShownToCoupon", "getCartTotalShownToCoupon", "totalWithoutCouponDiscount", "getTotalWithoutCouponDiscount", "couponDiscountTotal", "getCouponDiscountTotal", "isCouponValid", "couponCodeSnake", "getCouponCodeSnake", "isBoltCart", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isBulkCart", "Lin/swiggy/android/tejas/oldapi/models/cart/f0;", "restaurantDetails", "Lin/swiggy/android/tejas/oldapi/models/cart/f0;", "c", "()Lin/swiggy/android/tejas/oldapi/models/cart/f0;", "Lin/swiggy/android/tejas/oldapi/models/cart/y;", "configurations", "Lin/swiggy/android/tejas/oldapi/models/cart/y;", "getConfigurations", "()Lin/swiggy/android/tejas/oldapi/models/cart/y;", "isRestaurantSelfDeliveryV2Enabled", "Lin/swiggy/android/tejas/oldapi/models/cart/c0;", "addresses", "getAddresses", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d0 {

    @NotNull
    public static final String STATE_SELECTED = "SELECTED";

    @NotNull
    public static final String STATE_UNSELECTED = "UNSELECTED";

    @SerializedName("addresses")
    private final List<c0> addresses;

    @SerializedName("ads_cart_voucher_cross_sell_widget")
    private final a adsCartVoucherCrossSellWidget;

    @SerializedName("cart_continuity_state_attributes")
    private final Map<String, String> cartContinuityState;

    @SerializedName("cart_id")
    private final String cartId;

    @SerializedName("cartId")
    private final String cartIdCamel;

    @SerializedName("cartItems")
    @NotNull
    private final List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> cartItems;

    @SerializedName("cart_menu_items")
    private final List<h> cartMenuItems;

    @SerializedName("cart_saved_preferences")
    private final Map<String, String> cartSavedPreferences;

    @SerializedName("cart_state")
    private final String cartState;

    @SerializedName("cart_total_shown_to_coupon")
    private final Double cartTotalShownToCoupon;

    @SerializedName("cart_update_coupon_request")
    private final List<i> cartUpdateCouponRequest;

    @SerializedName("configurations")
    private final y configurations;

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("coupon_code")
    private final String couponCodeSnake;

    @SerializedName("coupon_discount_total")
    private final Double couponDiscountTotal;

    @SerializedName("created_at")
    private final Long createdAt;

    @SerializedName("customer_selected_sla_option")
    private final String customerSelectedSlaOption;

    @SerializedName("cutleryComments")
    private final String cutleryComments;

    @SerializedName("date")
    private final long date;

    @SerializedName("delivery_type_opt_in")
    private final boolean deliveryTypeOptIn;

    @SerializedName("flowContext")
    private final FlowContext flowContext;

    @SerializedName("is_bolt_cart")
    private final Boolean isBoltCart;

    @SerializedName("is_bulk_cart")
    private final Boolean isBulkCart;

    @SerializedName("is_coupon_valid")
    private final Integer isCouponValid;

    @SerializedName("isRestaurantSelfDeliveryV2Enabled")
    private final Boolean isRestaurantSelfDeliveryV2Enabled;

    @SerializedName("item_total")
    private final Double itemTotal;

    @SerializedName("mealIds")
    private final List<x> mealIds;

    @SerializedName("mealItems")
    private final List<Object> mealItems;

    @SerializedName("orderComment")
    private final String orderComment;

    @SerializedName("order_total")
    private final Double orderTotal;

    @SerializedName("originalCartId")
    private final String originalCartId;

    @SerializedName("p_segment_id")
    private final String pSegmentId;

    @SerializedName("parent_restaurant_id")
    private final String parentRestaurantId;

    @SerializedName("restaurantCloudinaryImageId")
    private final String restaurantCloudinaryImageId;

    @SerializedName("restaurant_details")
    private final f0 restaurantDetails;

    @SerializedName(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)
    private final String restaurantId;

    @SerializedName(EntityTileTextContainer.RX_NAME)
    private final String restaurantName;

    @SerializedName("selectedAddress")
    private final Address selectedAddress;

    @SerializedName("selected_sla_option")
    private final String slaOption;

    @SerializedName("sld")
    private final int sld;

    @SerializedName("statusCode")
    private final Integer statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    @SerializedName("total_without_coupon_discount")
    private final Double totalWithoutCouponDiscount;

    public d0(Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, List list, String str9, String str10, String str11, long j2, Address address, String str12, String str13, boolean z, Map map, List list2, Map map2, a aVar, String str14, ArrayList arrayList, FlowContext flowContext, int i3) {
        Long l3 = (i3 & 1) != 0 ? null : l2;
        String str15 = (i3 & 2) != 0 ? null : str;
        String str16 = (i3 & 4) != 0 ? null : str2;
        String str17 = (i3 & 8) != 0 ? null : str3;
        String str18 = (i3 & 16) != 0 ? null : str4;
        String str19 = (i3 & 32) != 0 ? null : str5;
        String str20 = (i3 & 64) != 0 ? null : str6;
        String str21 = (i3 & 128) != 0 ? null : str7;
        String str22 = (i3 & 256) != 0 ? null : str8;
        int i4 = (i3 & 512) != 0 ? 0 : i2;
        List list3 = (i3 & 1024) != 0 ? EmptyList.f87280a : list;
        String str23 = (i3 & Barcode.FORMAT_PDF417) != 0 ? null : str9;
        String str24 = (i3 & 4096) != 0 ? null : str10;
        String str25 = (i3 & 8192) != 0 ? null : str11;
        long j3 = (i3 & 16384) != 0 ? 0L : j2;
        Address address2 = (32768 & i3) != 0 ? null : address;
        String str26 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str12;
        String str27 = (i3 & 131072) != 0 ? null : str13;
        boolean z2 = (i3 & 262144) != 0 ? false : z;
        Map map3 = (i3 & 524288) != 0 ? null : map;
        List list4 = (i3 & 1048576) != 0 ? null : list2;
        Map map4 = (i3 & 2097152) != 0 ? null : map2;
        a aVar2 = (i3 & 4194304) != 0 ? null : aVar;
        String str28 = (i3 & 8388608) != 0 ? null : str14;
        ArrayList arrayList2 = (i3 & 33554432) != 0 ? null : arrayList;
        FlowContext flowContext2 = (i3 & 67108864) != 0 ? null : flowContext;
        list3.getClass();
        this.createdAt = l3;
        this.cartState = str15;
        this.restaurantId = str16;
        this.restaurantName = str17;
        this.parentRestaurantId = str18;
        this.pSegmentId = str19;
        this.cartId = str20;
        this.cartIdCamel = str21;
        this.originalCartId = str22;
        this.sld = i4;
        this.cartItems = list3;
        this.couponCode = str23;
        this.orderComment = str24;
        this.cutleryComments = str25;
        this.date = j3;
        this.selectedAddress = address2;
        this.slaOption = str26;
        this.customerSelectedSlaOption = str27;
        this.deliveryTypeOptIn = z2;
        this.cartSavedPreferences = map3;
        this.cartUpdateCouponRequest = list4;
        this.cartContinuityState = map4;
        this.adsCartVoucherCrossSellWidget = aVar2;
        this.restaurantCloudinaryImageId = str28;
        this.mealItems = null;
        this.mealIds = arrayList2;
        this.flowContext = flowContext2;
        this.cartMenuItems = null;
        this.statusCode = null;
        this.statusMessage = null;
        this.orderTotal = null;
        this.itemTotal = null;
        this.cartTotalShownToCoupon = null;
        this.totalWithoutCouponDiscount = null;
        this.couponDiscountTotal = null;
        this.isCouponValid = null;
        this.couponCodeSnake = null;
        this.isBoltCart = null;
        this.isBulkCart = null;
        this.restaurantDetails = null;
        this.configurations = null;
        this.isRestaurantSelfDeliveryV2Enabled = null;
        this.addresses = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCartMenuItems() {
        return this.cartMenuItems;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getParentRestaurantId() {
        return this.parentRestaurantId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final f0 getRestaurantDetails() {
        return this.restaurantDetails;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.createdAt, d0Var.createdAt) && Intrinsics.e(this.cartState, d0Var.cartState) && Intrinsics.e(this.restaurantId, d0Var.restaurantId) && Intrinsics.e(this.restaurantName, d0Var.restaurantName) && Intrinsics.e(this.parentRestaurantId, d0Var.parentRestaurantId) && Intrinsics.e(this.pSegmentId, d0Var.pSegmentId) && Intrinsics.e(this.cartId, d0Var.cartId) && Intrinsics.e(this.cartIdCamel, d0Var.cartIdCamel) && Intrinsics.e(this.originalCartId, d0Var.originalCartId) && this.sld == d0Var.sld && Intrinsics.e(this.cartItems, d0Var.cartItems) && Intrinsics.e(this.couponCode, d0Var.couponCode) && Intrinsics.e(this.orderComment, d0Var.orderComment) && Intrinsics.e(this.cutleryComments, d0Var.cutleryComments) && this.date == d0Var.date && Intrinsics.e(this.selectedAddress, d0Var.selectedAddress) && Intrinsics.e(this.slaOption, d0Var.slaOption) && Intrinsics.e(this.customerSelectedSlaOption, d0Var.customerSelectedSlaOption) && this.deliveryTypeOptIn == d0Var.deliveryTypeOptIn && Intrinsics.e(this.cartSavedPreferences, d0Var.cartSavedPreferences) && Intrinsics.e(this.cartUpdateCouponRequest, d0Var.cartUpdateCouponRequest) && Intrinsics.e(this.cartContinuityState, d0Var.cartContinuityState) && Intrinsics.e(this.adsCartVoucherCrossSellWidget, d0Var.adsCartVoucherCrossSellWidget) && Intrinsics.e(this.restaurantCloudinaryImageId, d0Var.restaurantCloudinaryImageId) && Intrinsics.e(this.mealItems, d0Var.mealItems) && Intrinsics.e(this.mealIds, d0Var.mealIds) && Intrinsics.e(this.flowContext, d0Var.flowContext) && Intrinsics.e(this.cartMenuItems, d0Var.cartMenuItems) && Intrinsics.e(this.statusCode, d0Var.statusCode) && Intrinsics.e(this.statusMessage, d0Var.statusMessage) && Intrinsics.e(this.orderTotal, d0Var.orderTotal) && Intrinsics.e(this.itemTotal, d0Var.itemTotal) && Intrinsics.e(this.cartTotalShownToCoupon, d0Var.cartTotalShownToCoupon) && Intrinsics.e(this.totalWithoutCouponDiscount, d0Var.totalWithoutCouponDiscount) && Intrinsics.e(this.couponDiscountTotal, d0Var.couponDiscountTotal) && Intrinsics.e(this.isCouponValid, d0Var.isCouponValid) && Intrinsics.e(this.couponCodeSnake, d0Var.couponCodeSnake) && Intrinsics.e(this.isBoltCart, d0Var.isBoltCart) && Intrinsics.e(this.isBulkCart, d0Var.isBulkCart) && Intrinsics.e(this.restaurantDetails, d0Var.restaurantDetails) && Intrinsics.e(this.configurations, d0Var.configurations) && Intrinsics.e(this.isRestaurantSelfDeliveryV2Enabled, d0Var.isRestaurantSelfDeliveryV2Enabled) && Intrinsics.e(this.addresses, d0Var.addresses);
    }

    public final int hashCode() {
        Long l2 = this.createdAt;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.cartState;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.restaurantId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.restaurantName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.parentRestaurantId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pSegmentId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cartId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cartIdCamel;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.originalCartId;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.sld, (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31, 31), 31, this.cartItems);
        String str9 = this.couponCode;
        int iHashCode9 = (iD + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.orderComment;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cutleryComments;
        int iC = androidx.camera.camera2.internal.l.c((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.date);
        Address address = this.selectedAddress;
        int iHashCode11 = (iC + (address == null ? 0 : address.hashCode())) * 31;
        String str12 = this.slaOption;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.customerSelectedSlaOption;
        int iC2 = defpackage.w.c((iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31, 31, this.deliveryTypeOptIn);
        Map<String, String> map = this.cartSavedPreferences;
        int iHashCode13 = (iC2 + (map == null ? 0 : map.hashCode())) * 31;
        List<i> list = this.cartUpdateCouponRequest;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map2 = this.cartContinuityState;
        int iHashCode15 = (iHashCode14 + (map2 == null ? 0 : map2.hashCode())) * 31;
        a aVar = this.adsCartVoucherCrossSellWidget;
        int iHashCode16 = (iHashCode15 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str14 = this.restaurantCloudinaryImageId;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<Object> list2 = this.mealItems;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<x> list3 = this.mealIds;
        int iHashCode19 = (iHashCode18 + (list3 == null ? 0 : list3.hashCode())) * 31;
        FlowContext flowContext = this.flowContext;
        int iHashCode20 = (iHashCode19 + (flowContext == null ? 0 : flowContext.hashCode())) * 31;
        List<h> list4 = this.cartMenuItems;
        int iHashCode21 = (iHashCode20 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.statusCode;
        int iHashCode22 = (iHashCode21 + (num == null ? 0 : num.hashCode())) * 31;
        String str15 = this.statusMessage;
        int iHashCode23 = (iHashCode22 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Double d2 = this.orderTotal;
        int iHashCode24 = (iHashCode23 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.itemTotal;
        int iHashCode25 = (iHashCode24 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.cartTotalShownToCoupon;
        int iHashCode26 = (iHashCode25 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.totalWithoutCouponDiscount;
        int iHashCode27 = (iHashCode26 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.couponDiscountTotal;
        int iHashCode28 = (iHashCode27 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Integer num2 = this.isCouponValid;
        int iHashCode29 = (iHashCode28 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str16 = this.couponCodeSnake;
        int iHashCode30 = (iHashCode29 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Boolean bool = this.isBoltCart;
        int iHashCode31 = (iHashCode30 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isBulkCart;
        int iHashCode32 = (iHashCode31 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        f0 f0Var = this.restaurantDetails;
        int iHashCode33 = (iHashCode32 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
        y yVar = this.configurations;
        int iHashCode34 = (iHashCode33 + (yVar == null ? 0 : yVar.hashCode())) * 31;
        Boolean bool3 = this.isRestaurantSelfDeliveryV2Enabled;
        int iHashCode35 = (iHashCode34 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<c0> list5 = this.addresses;
        return iHashCode35 + (list5 != null ? list5.hashCode() : 0);
    }

    public final String toString() {
        Long l2 = this.createdAt;
        String str = this.cartState;
        String str2 = this.restaurantId;
        String str3 = this.restaurantName;
        String str4 = this.parentRestaurantId;
        String str5 = this.pSegmentId;
        String str6 = this.cartId;
        String str7 = this.cartIdCamel;
        String str8 = this.originalCartId;
        int i2 = this.sld;
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list = this.cartItems;
        String str9 = this.couponCode;
        String str10 = this.orderComment;
        String str11 = this.cutleryComments;
        long j2 = this.date;
        Address address = this.selectedAddress;
        String str12 = this.slaOption;
        String str13 = this.customerSelectedSlaOption;
        boolean z = this.deliveryTypeOptIn;
        Map<String, String> map = this.cartSavedPreferences;
        List<i> list2 = this.cartUpdateCouponRequest;
        Map<String, String> map2 = this.cartContinuityState;
        a aVar = this.adsCartVoucherCrossSellWidget;
        String str14 = this.restaurantCloudinaryImageId;
        List<Object> list3 = this.mealItems;
        List<x> list4 = this.mealIds;
        FlowContext flowContext = this.flowContext;
        List<h> list5 = this.cartMenuItems;
        Integer num = this.statusCode;
        String str15 = this.statusMessage;
        Double d2 = this.orderTotal;
        Double d3 = this.itemTotal;
        Double d4 = this.cartTotalShownToCoupon;
        Double d5 = this.totalWithoutCouponDiscount;
        Double d6 = this.couponDiscountTotal;
        Integer num2 = this.isCouponValid;
        String str16 = this.couponCodeSnake;
        Boolean bool = this.isBoltCart;
        Boolean bool2 = this.isBulkCart;
        f0 f0Var = this.restaurantDetails;
        y yVar = this.configurations;
        Boolean bool3 = this.isRestaurantSelfDeliveryV2Enabled;
        List<c0> list6 = this.addresses;
        StringBuilder sb = new StringBuilder("MroChildCart(createdAt=");
        sb.append(l2);
        sb.append(", cartState=");
        sb.append(str);
        sb.append(", restaurantId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", restaurantName=", str3, ", parentRestaurantId=");
        androidx.compose.ui.unit.a.z(sb, str4, ", pSegmentId=", str5, ", cartId=");
        androidx.compose.ui.unit.a.z(sb, str6, ", cartIdCamel=", str7, ", originalCartId=");
        androidx.compose.ui.unit.a.y(sb, str8, ", sld=", i2, ", cartItems=");
        androidx.activity.a.B(sb, list, ", couponCode=", str9, ", orderComment=");
        androidx.compose.ui.unit.a.z(sb, str10, ", cutleryComments=", str11, ", date=");
        sb.append(j2);
        sb.append(", selectedAddress=");
        sb.append(address);
        androidx.compose.ui.unit.a.z(sb, ", slaOption=", str12, ", customerSelectedSlaOption=", str13);
        sb.append(", deliveryTypeOptIn=");
        sb.append(z);
        sb.append(", cartSavedPreferences=");
        sb.append(map);
        sb.append(", cartUpdateCouponRequest=");
        sb.append(list2);
        sb.append(", cartContinuityState=");
        sb.append(map2);
        sb.append(", adsCartVoucherCrossSellWidget=");
        sb.append(aVar);
        sb.append(", restaurantCloudinaryImageId=");
        sb.append(str14);
        sb.append(", mealItems=");
        sb.append(list3);
        sb.append(", mealIds=");
        sb.append(list4);
        sb.append(", flowContext=");
        sb.append(flowContext);
        sb.append(", cartMenuItems=");
        sb.append(list5);
        sb.append(", statusCode=");
        sb.append(num);
        sb.append(", statusMessage=");
        sb.append(str15);
        sb.append(", orderTotal=");
        sb.append(d2);
        sb.append(", itemTotal=");
        sb.append(d3);
        sb.append(", cartTotalShownToCoupon=");
        sb.append(d4);
        sb.append(", totalWithoutCouponDiscount=");
        sb.append(d5);
        sb.append(", couponDiscountTotal=");
        sb.append(d6);
        sb.append(", isCouponValid=");
        sb.append(num2);
        sb.append(", couponCodeSnake=");
        sb.append(str16);
        sb.append(", isBoltCart=");
        sb.append(bool);
        sb.append(", isBulkCart=");
        sb.append(bool2);
        sb.append(", restaurantDetails=");
        sb.append(f0Var);
        sb.append(", configurations=");
        sb.append(yVar);
        sb.append(", isRestaurantSelfDeliveryV2Enabled=");
        sb.append(bool3);
        sb.append(", addresses=");
        sb.append(list6);
        sb.append(")");
        return sb.toString();
    }

    public d0() {
        this(null, null, null, null, null, null, null, null, null, 0, null, null, null, null, 0L, null, null, null, false, null, null, null, null, null, null, null, -1);
    }
}
