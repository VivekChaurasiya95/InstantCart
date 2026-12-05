package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0005\u001a\u0004\b\u0018\u0010\u0007R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\u000eR\"\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u0005\u001a\u0004\b2\u0010\u0007R*\u00104\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u0001038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001c\u00109\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010>\u001a\u0004\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR \u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010\u0005\u001a\u0004\bD\u0010\u0007R \u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010\u0005\u001a\u0004\bG\u0010\u0007R\u001a\u0010H\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010\u001b\u001a\u0004\bI\u0010\u001cR\u001a\u0010J\u001a\u00020E8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010\u001b\u001a\u0004\bO\u0010\u001cR\u001c\u0010Q\u001a\u0004\u0018\u00010P8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\"\u0010U\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bU\u0010\u0005\u001a\u0004\bV\u0010\u0007R\u001a\u0010W\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010\u001b\u001a\u0004\bW\u0010\u001cR\u001c\u0010Y\u001a\u0004\u0018\u00010X8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001c\u0010^\u001a\u0004\u0018\u00010]8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001c\u0010c\u001a\u0004\u0018\u00010b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001c\u0010h\u001a\u0004\u0018\u00010g8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bh\u0010jR\u001c\u0010k\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bk\u0010\f\u001a\u0004\bl\u0010\u000eR\u001c\u0010m\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bm\u0010\f\u001a\u0004\bn\u0010\u000eR\u001c\u0010o\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bo\u0010\f\u001a\u0004\bp\u0010\u000eR\u001c\u0010q\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bq\u0010\f\u001a\u0004\br\u0010\u000eR\u001c\u0010s\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bs\u0010\f\u001a\u0004\bt\u0010\u000eR\u001c\u0010u\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bu\u0010wR\"\u0010x\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bx\u0010\u0005\u001a\u0004\by\u0010\u0007R\u001c\u0010{\u001a\u0004\u0018\u00010z8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R%\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\u007f\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010\u0005\u001a\u0005\b\u0081\u0001\u0010\u0007R\u001f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010$\u001a\u0005\b\u0083\u0001\u0010&R\u001f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010$\u001a\u0005\b\u0085\u0001\u0010&R\u001f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010$\u001a\u0005\b\u0087\u0001\u0010&R\u001f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010$\u001a\u0005\b\u0089\u0001\u0010&R\u001f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010$\u001a\u0005\b\u008b\u0001\u0010&¨\u0006\u008c\u0001"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/b0;", "", "", "Lin/swiggy/android/tejas/oldapi/models/cart/d0;", "childCarts", "Ljava/util/List;", "b", "()Ljava/util/List;", "", "selectedRxIds", "getSelectedRxIds", "addressId", "Ljava/lang/String;", "getAddressId", "()Ljava/lang/String;", "cartType", "getCartType", "Lin/swiggy/android/tejas/oldapi/models/cart/l;", "collapsedCartPresentationalData", "Lin/swiggy/android/tejas/oldapi/models/cart/l;", "c", "()Lin/swiggy/android/tejas/oldapi/models/cart/l;", "Lin/swiggy/android/tejas/oldapi/models/cart/z;", "croutonList", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "isIncognitoCart", "Z", "()Z", "Lin/swiggy/android/tejas/oldapi/models/cart/e;", "cartLatLong", "Lin/swiggy/android/tejas/oldapi/models/cart/e;", "getCartLatLong", "()Lin/swiggy/android/tejas/oldapi/models/cart/e;", "", "userLiveLat", "Ljava/lang/Double;", "getUserLiveLat", "()Ljava/lang/Double;", "userLiveLng", "getUserLiveLng", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "tipDetails", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "getTipDetails", "()Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "couponCode", "getCouponCode", "Lin/swiggy/android/tejas/oldapi/models/cart/i;", "cartUpdateCouponRequest", "getCartUpdateCouponRequest", "", "cartSavedPreferences", "Ljava/util/Map;", "getCartSavedPreferences", "()Ljava/util/Map;", "Lin/swiggy/android/tejas/oldapi/models/cart/a1;", "savedPaymentInstruments", "Lin/swiggy/android/tejas/oldapi/models/cart/a1;", "getSavedPaymentInstruments", "()Lin/swiggy/android/tejas/oldapi/models/cart/a1;", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "adsCartVoucherCrossSellWidget", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "getAdsCartVoucherCrossSellWidget", "()Lin/swiggy/android/tejas/oldapi/models/cart/a;", "Lin/swiggy/android/tejas/oldapi/models/cart/d1;", "subscriptionItems", "getSubscriptionItems", "", "removedPlanIds", "getRemovedPlanIds", "addressNudgeCheck", "getAddressNudgeCheck", "date", "J", "getDate", "()J", "firstTimeUser", "getFirstTimeUser", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "cartJourneyCtx", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "getCartJourneyCtx", "()Lin/swiggy/android/tejas/oldapi/models/cart/c;", "selectedDropOffInstructionIds", "getSelectedDropOffInstructionIds", "isMenuToCartTransition", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "getFlowContext", "()Lin/swiggy/android/tejas/feature/menu/FlowContext;", "Lin/swiggy/android/tejas/oldapi/models/cart/f1;", "userFlowInfo", "Lin/swiggy/android/tejas/oldapi/models/cart/f1;", "getUserFlowInfo", "()Lin/swiggy/android/tejas/oldapi/models/cart/f1;", "Lin/swiggy/android/tejas/feature/irctc/b;", "irctcPayload", "Lin/swiggy/android/tejas/feature/irctc/b;", "getIrctcPayload", "()Lin/swiggy/android/tejas/feature/irctc/b;", "", "isCouponValid", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "discountMessage", "getDiscountMessage", "discountMessageType", "getDiscountMessageType", "cartId", "getCartId", "cartIdCamel", "getCartIdCamel", "originalCartId", "getOriginalCartId", "isAwayLocation", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "cartContextDrop", "getCartContextDrop", "Lin/swiggy/android/tejas/oldapi/models/cart/e0;", "mroConfigurationData", "Lin/swiggy/android/tejas/oldapi/models/cart/e0;", "getMroConfigurationData", "()Lin/swiggy/android/tejas/oldapi/models/cart/e0;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "addresses", "getAddresses", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ITEM_TOTAL, "getItemTotal", "orderTotal", "getOrderTotal", "deliveryCharges", "getDeliveryCharges", "couponDiscountTotal", "getCouponDiscountTotal", "totalWithoutCouponDiscount", "getTotalWithoutCouponDiscount", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b0 {

    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    private final String addressId;

    @SerializedName("address_nudge_check")
    private final boolean addressNudgeCheck;

    @SerializedName("addresses")
    private final List<Address> addresses;

    @SerializedName("ads_cart_voucher_cross_sell_widget")
    private final a adsCartVoucherCrossSellWidget;

    @SerializedName("cart_context_drop")
    private final List<String> cartContextDrop;

    @SerializedName("cart_id")
    private final String cartId;

    @SerializedName("cartId")
    private final String cartIdCamel;

    @SerializedName("cart_journey_ctx")
    private final c cartJourneyCtx;

    @SerializedName("cartLatLong")
    private final e cartLatLong;

    @SerializedName("cart_saved_preferences")
    private final Map<String, String> cartSavedPreferences;

    @SerializedName("cart_type")
    @NotNull
    private final String cartType;

    @SerializedName("cart_update_coupon_request")
    private final List<i> cartUpdateCouponRequest;

    @SerializedName("child_carts")
    private final List<d0> childCarts;

    @SerializedName("collapsed_cart_presentational_data")
    private final l collapsedCartPresentationalData;

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("coupon_discount_total")
    private final Double couponDiscountTotal;

    @SerializedName("croutonList")
    private final List<z> croutonList;

    @SerializedName("date")
    private final long date;

    @SerializedName("delivery_charges")
    private final Double deliveryCharges;

    @SerializedName("discount_message")
    private final String discountMessage;

    @SerializedName("discount_message_type")
    private final String discountMessageType;

    @SerializedName("first_time_user")
    private final boolean firstTimeUser;

    @SerializedName("flowContext")
    private final FlowContext flowContext;

    @SerializedName("irctc_data")
    private final in.swiggy.android.tejas.feature.irctc.b irctcPayload;

    @SerializedName("is_away_location")
    private final Boolean isAwayLocation;

    @SerializedName("isCouponValid")
    private final Integer isCouponValid;

    @SerializedName("is_incognito_cart")
    private final boolean isIncognitoCart;

    @SerializedName("is_menu_to_cart_transition")
    private final boolean isMenuToCartTransition;

    @SerializedName("item_total")
    private final Double itemTotal;

    @SerializedName("mro_configuration_data")
    private final e0 mroConfigurationData;

    @SerializedName("order_total")
    private final Double orderTotal;

    @SerializedName("originalCartId")
    private final String originalCartId;

    @SerializedName("removed_plan_ids")
    @NotNull
    private final List<Long> removedPlanIds;

    @SerializedName("savedPaymentInstruments")
    private final a1 savedPaymentInstruments;

    @SerializedName("selected_drop_off_instruction_ids")
    private final List<String> selectedDropOffInstructionIds;

    @SerializedName("selected_rxids")
    private final List<String> selectedRxIds;

    @SerializedName("subscriptionItems")
    @NotNull
    private final List<d1> subscriptionItems;

    @SerializedName("tipDetails")
    private final in.swiggy.android.tejas.oldapi.models.cart.detip.b tipDetails;

    @SerializedName("total_without_coupon_discount")
    private final Double totalWithoutCouponDiscount;

    @SerializedName("user_flow_info")
    private final f1 userFlowInfo;

    @SerializedName("userLiveLat")
    private final Double userLiveLat;

    @SerializedName("userLiveLng")
    private final Double userLiveLng;

    public b0(ArrayList arrayList, ArrayList arrayList2, String str, String str2, boolean z, e eVar, Double d2, Double d3, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, String str3, List list, Map map, a aVar, ArrayList arrayList3, List list2, boolean z2, c cVar, List list3, in.swiggy.android.tejas.feature.irctc.b bVar2, Integer num, String str4, String str5, String str6, String str7, String str8, int i2, int i3) {
        this((i2 & 1) != 0 ? null : arrayList, (i2 & 2) != 0 ? null : arrayList2, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? "REGULAR" : str2, null, null, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? null : eVar, (i2 & 256) != 0 ? null : d2, (i2 & 512) != 0 ? null : d3, (i2 & 1024) != 0 ? null : bVar, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str3, (i2 & 4096) != 0 ? null : list, (i2 & 8192) != 0 ? null : map, null, (32768 & i2) != 0 ? null : aVar, (65536 & i2) != 0 ? EmptyList.f87280a : arrayList3, (131072 & i2) != 0 ? EmptyList.f87280a : list2, (262144 & i2) != 0 ? false : z2, 0L, true, (2097152 & i2) != 0 ? null : cVar, (4194304 & i2) != 0 ? null : list3, true, null, null, (67108864 & i2) != 0 ? null : bVar2, (134217728 & i2) != 0 ? null : num, (268435456 & i2) != 0 ? null : str4, (536870912 & i2) != 0 ? null : str5, (1073741824 & i2) != 0 ? null : str6, (i2 & Integer.MIN_VALUE) != 0 ? null : str7, (i3 & 1) != 0 ? null : str8, null, null, null, null, null, null, null, null, null);
    }

    public static b0 a(b0 b0Var, a1 a1Var) {
        List<d0> list = b0Var.childCarts;
        List<String> list2 = b0Var.selectedRxIds;
        String str = b0Var.addressId;
        String str2 = b0Var.cartType;
        l lVar = b0Var.collapsedCartPresentationalData;
        List<z> list3 = b0Var.croutonList;
        boolean z = b0Var.isIncognitoCart;
        e eVar = b0Var.cartLatLong;
        Double d2 = b0Var.userLiveLat;
        Double d3 = b0Var.userLiveLng;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = b0Var.tipDetails;
        String str3 = b0Var.couponCode;
        List<i> list4 = b0Var.cartUpdateCouponRequest;
        Map<String, String> map = b0Var.cartSavedPreferences;
        a aVar = b0Var.adsCartVoucherCrossSellWidget;
        List<d1> list5 = b0Var.subscriptionItems;
        List<Long> list6 = b0Var.removedPlanIds;
        boolean z2 = b0Var.addressNudgeCheck;
        long j2 = b0Var.date;
        boolean z3 = b0Var.firstTimeUser;
        c cVar = b0Var.cartJourneyCtx;
        List<String> list7 = b0Var.selectedDropOffInstructionIds;
        boolean z4 = b0Var.isMenuToCartTransition;
        FlowContext flowContext = b0Var.flowContext;
        f1 f1Var = b0Var.userFlowInfo;
        in.swiggy.android.tejas.feature.irctc.b bVar2 = b0Var.irctcPayload;
        Integer num = b0Var.isCouponValid;
        String str4 = b0Var.discountMessage;
        String str5 = b0Var.discountMessageType;
        String str6 = b0Var.cartId;
        String str7 = b0Var.cartIdCamel;
        String str8 = b0Var.originalCartId;
        Boolean bool = b0Var.isAwayLocation;
        List<String> list8 = b0Var.cartContextDrop;
        e0 e0Var = b0Var.mroConfigurationData;
        List<Address> list9 = b0Var.addresses;
        Double d4 = b0Var.itemTotal;
        Double d5 = b0Var.orderTotal;
        Double d6 = b0Var.deliveryCharges;
        Double d7 = b0Var.couponDiscountTotal;
        Double d8 = b0Var.totalWithoutCouponDiscount;
        str2.getClass();
        list5.getClass();
        list6.getClass();
        return new b0(list, list2, str, str2, lVar, list3, z, eVar, d2, d3, bVar, str3, list4, map, a1Var, aVar, list5, list6, z2, j2, z3, cVar, list7, z4, flowContext, f1Var, bVar2, num, str4, str5, str6, str7, str8, bool, list8, e0Var, list9, d4, d5, d6, d7, d8);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getChildCarts() {
        return this.childCarts;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final l getCollapsedCartPresentationalData() {
        return this.collapsedCartPresentationalData;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getCroutonList() {
        return this.croutonList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.childCarts, b0Var.childCarts) && Intrinsics.e(this.selectedRxIds, b0Var.selectedRxIds) && Intrinsics.e(this.addressId, b0Var.addressId) && Intrinsics.e(this.cartType, b0Var.cartType) && Intrinsics.e(this.collapsedCartPresentationalData, b0Var.collapsedCartPresentationalData) && Intrinsics.e(this.croutonList, b0Var.croutonList) && this.isIncognitoCart == b0Var.isIncognitoCart && Intrinsics.e(this.cartLatLong, b0Var.cartLatLong) && Intrinsics.e(this.userLiveLat, b0Var.userLiveLat) && Intrinsics.e(this.userLiveLng, b0Var.userLiveLng) && Intrinsics.e(this.tipDetails, b0Var.tipDetails) && Intrinsics.e(this.couponCode, b0Var.couponCode) && Intrinsics.e(this.cartUpdateCouponRequest, b0Var.cartUpdateCouponRequest) && Intrinsics.e(this.cartSavedPreferences, b0Var.cartSavedPreferences) && Intrinsics.e(this.savedPaymentInstruments, b0Var.savedPaymentInstruments) && Intrinsics.e(this.adsCartVoucherCrossSellWidget, b0Var.adsCartVoucherCrossSellWidget) && Intrinsics.e(this.subscriptionItems, b0Var.subscriptionItems) && Intrinsics.e(this.removedPlanIds, b0Var.removedPlanIds) && this.addressNudgeCheck == b0Var.addressNudgeCheck && this.date == b0Var.date && this.firstTimeUser == b0Var.firstTimeUser && Intrinsics.e(this.cartJourneyCtx, b0Var.cartJourneyCtx) && Intrinsics.e(this.selectedDropOffInstructionIds, b0Var.selectedDropOffInstructionIds) && this.isMenuToCartTransition == b0Var.isMenuToCartTransition && Intrinsics.e(this.flowContext, b0Var.flowContext) && Intrinsics.e(this.userFlowInfo, b0Var.userFlowInfo) && Intrinsics.e(this.irctcPayload, b0Var.irctcPayload) && Intrinsics.e(this.isCouponValid, b0Var.isCouponValid) && Intrinsics.e(this.discountMessage, b0Var.discountMessage) && Intrinsics.e(this.discountMessageType, b0Var.discountMessageType) && Intrinsics.e(this.cartId, b0Var.cartId) && Intrinsics.e(this.cartIdCamel, b0Var.cartIdCamel) && Intrinsics.e(this.originalCartId, b0Var.originalCartId) && Intrinsics.e(this.isAwayLocation, b0Var.isAwayLocation) && Intrinsics.e(this.cartContextDrop, b0Var.cartContextDrop) && Intrinsics.e(this.mroConfigurationData, b0Var.mroConfigurationData) && Intrinsics.e(this.addresses, b0Var.addresses) && Intrinsics.e(this.itemTotal, b0Var.itemTotal) && Intrinsics.e(this.orderTotal, b0Var.orderTotal) && Intrinsics.e(this.deliveryCharges, b0Var.deliveryCharges) && Intrinsics.e(this.couponDiscountTotal, b0Var.couponDiscountTotal) && Intrinsics.e(this.totalWithoutCouponDiscount, b0Var.totalWithoutCouponDiscount);
    }

    public final int hashCode() {
        List<d0> list = this.childCarts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.selectedRxIds;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.addressId;
        int iB = defpackage.w.b((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.cartType);
        l lVar = this.collapsedCartPresentationalData;
        int iHashCode3 = (iB + (lVar == null ? 0 : lVar.hashCode())) * 31;
        List<z> list3 = this.croutonList;
        int iC = defpackage.w.c((iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31, 31, this.isIncognitoCart);
        e eVar = this.cartLatLong;
        int iHashCode4 = (iC + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Double d2 = this.userLiveLat;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.userLiveLng;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        int iHashCode7 = (iHashCode6 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str2 = this.couponCode;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<i> list4 = this.cartUpdateCouponRequest;
        int iHashCode9 = (iHashCode8 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Map<String, String> map = this.cartSavedPreferences;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        a1 a1Var = this.savedPaymentInstruments;
        int iHashCode11 = (iHashCode10 + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        a aVar = this.adsCartVoucherCrossSellWidget;
        int iC2 = defpackage.w.c(androidx.camera.camera2.internal.l.c(defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode11 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.subscriptionItems), 31, this.removedPlanIds), 31, this.addressNudgeCheck), 31, this.date), 31, this.firstTimeUser);
        c cVar = this.cartJourneyCtx;
        int iHashCode12 = (iC2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        List<String> list5 = this.selectedDropOffInstructionIds;
        int iC3 = defpackage.w.c((iHashCode12 + (list5 == null ? 0 : list5.hashCode())) * 31, 31, this.isMenuToCartTransition);
        FlowContext flowContext = this.flowContext;
        int iHashCode13 = (iC3 + (flowContext == null ? 0 : flowContext.hashCode())) * 31;
        f1 f1Var = this.userFlowInfo;
        int iHashCode14 = (iHashCode13 + (f1Var == null ? 0 : f1Var.hashCode())) * 31;
        in.swiggy.android.tejas.feature.irctc.b bVar2 = this.irctcPayload;
        int iHashCode15 = (iHashCode14 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        Integer num = this.isCouponValid;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.discountMessage;
        int iHashCode17 = (iHashCode16 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.discountMessageType;
        int iHashCode18 = (iHashCode17 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cartId;
        int iHashCode19 = (iHashCode18 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cartIdCamel;
        int iHashCode20 = (iHashCode19 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.originalCartId;
        int iHashCode21 = (iHashCode20 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.isAwayLocation;
        int iHashCode22 = (iHashCode21 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list6 = this.cartContextDrop;
        int iHashCode23 = (iHashCode22 + (list6 == null ? 0 : list6.hashCode())) * 31;
        e0 e0Var = this.mroConfigurationData;
        int iHashCode24 = (iHashCode23 + (e0Var == null ? 0 : e0Var.hashCode())) * 31;
        List<Address> list7 = this.addresses;
        int iHashCode25 = (iHashCode24 + (list7 == null ? 0 : list7.hashCode())) * 31;
        Double d4 = this.itemTotal;
        int iHashCode26 = (iHashCode25 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.orderTotal;
        int iHashCode27 = (iHashCode26 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.deliveryCharges;
        int iHashCode28 = (iHashCode27 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.couponDiscountTotal;
        int iHashCode29 = (iHashCode28 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.totalWithoutCouponDiscount;
        return iHashCode29 + (d8 != null ? d8.hashCode() : 0);
    }

    public final String toString() {
        List<d0> list = this.childCarts;
        List<String> list2 = this.selectedRxIds;
        String str = this.addressId;
        String str2 = this.cartType;
        l lVar = this.collapsedCartPresentationalData;
        List<z> list3 = this.croutonList;
        boolean z = this.isIncognitoCart;
        e eVar = this.cartLatLong;
        Double d2 = this.userLiveLat;
        Double d3 = this.userLiveLng;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        String str3 = this.couponCode;
        List<i> list4 = this.cartUpdateCouponRequest;
        Map<String, String> map = this.cartSavedPreferences;
        a1 a1Var = this.savedPaymentInstruments;
        a aVar = this.adsCartVoucherCrossSellWidget;
        List<d1> list5 = this.subscriptionItems;
        List<Long> list6 = this.removedPlanIds;
        boolean z2 = this.addressNudgeCheck;
        long j2 = this.date;
        boolean z3 = this.firstTimeUser;
        c cVar = this.cartJourneyCtx;
        List<String> list7 = this.selectedDropOffInstructionIds;
        boolean z4 = this.isMenuToCartTransition;
        FlowContext flowContext = this.flowContext;
        f1 f1Var = this.userFlowInfo;
        in.swiggy.android.tejas.feature.irctc.b bVar2 = this.irctcPayload;
        Integer num = this.isCouponValid;
        String str4 = this.discountMessage;
        String str5 = this.discountMessageType;
        String str6 = this.cartId;
        String str7 = this.cartIdCamel;
        String str8 = this.originalCartId;
        Boolean bool = this.isAwayLocation;
        List<String> list8 = this.cartContextDrop;
        e0 e0Var = this.mroConfigurationData;
        List<Address> list9 = this.addresses;
        Double d4 = this.itemTotal;
        Double d5 = this.orderTotal;
        Double d6 = this.deliveryCharges;
        Double d7 = this.couponDiscountTotal;
        Double d8 = this.totalWithoutCouponDiscount;
        StringBuilder sbN = com.appsflyer.internal.k.n(list, list2, "MroCartItems(childCarts=", ", selectedRxIds=", ", addressId=");
        androidx.compose.ui.unit.a.z(sbN, str, ", cartType=", str2, ", collapsedCartPresentationalData=");
        sbN.append(lVar);
        sbN.append(", croutonList=");
        sbN.append(list3);
        sbN.append(", isIncognitoCart=");
        sbN.append(z);
        sbN.append(", cartLatLong=");
        sbN.append(eVar);
        sbN.append(", userLiveLat=");
        sbN.append(d2);
        sbN.append(", userLiveLng=");
        sbN.append(d3);
        sbN.append(", tipDetails=");
        sbN.append(bVar);
        sbN.append(", couponCode=");
        sbN.append(str3);
        sbN.append(", cartUpdateCouponRequest=");
        sbN.append(list4);
        sbN.append(", cartSavedPreferences=");
        sbN.append(map);
        sbN.append(", savedPaymentInstruments=");
        sbN.append(a1Var);
        sbN.append(", adsCartVoucherCrossSellWidget=");
        sbN.append(aVar);
        sbN.append(", subscriptionItems=");
        com.google.android.gms.internal.ads.a.y(sbN, list5, ", removedPlanIds=", list6, ", addressNudgeCheck=");
        sbN.append(z2);
        sbN.append(", date=");
        sbN.append(j2);
        sbN.append(", firstTimeUser=");
        sbN.append(z3);
        sbN.append(", cartJourneyCtx=");
        sbN.append(cVar);
        sbN.append(", selectedDropOffInstructionIds=");
        sbN.append(list7);
        sbN.append(", isMenuToCartTransition=");
        sbN.append(z4);
        sbN.append(", flowContext=");
        sbN.append(flowContext);
        sbN.append(", userFlowInfo=");
        sbN.append(f1Var);
        sbN.append(", irctcPayload=");
        sbN.append(bVar2);
        sbN.append(", isCouponValid=");
        sbN.append(num);
        androidx.compose.ui.unit.a.z(sbN, ", discountMessage=", str4, ", discountMessageType=", str5);
        androidx.compose.ui.unit.a.z(sbN, ", cartId=", str6, ", cartIdCamel=", str7);
        sbN.append(", originalCartId=");
        sbN.append(str8);
        sbN.append(", isAwayLocation=");
        sbN.append(bool);
        sbN.append(", cartContextDrop=");
        sbN.append(list8);
        sbN.append(", mroConfigurationData=");
        sbN.append(e0Var);
        sbN.append(", addresses=");
        sbN.append(list9);
        sbN.append(", itemTotal=");
        sbN.append(d4);
        sbN.append(", orderTotal=");
        sbN.append(d5);
        sbN.append(", deliveryCharges=");
        sbN.append(d6);
        sbN.append(", couponDiscountTotal=");
        sbN.append(d7);
        sbN.append(", totalWithoutCouponDiscount=");
        sbN.append(d8);
        sbN.append(")");
        return sbN.toString();
    }

    public b0(List list, List list2, String str, String str2, l lVar, List list3, boolean z, e eVar, Double d2, Double d3, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, String str3, List list4, Map map, a1 a1Var, a aVar, List list5, List list6, boolean z2, long j2, boolean z3, c cVar, List list7, boolean z4, FlowContext flowContext, f1 f1Var, in.swiggy.android.tejas.feature.irctc.b bVar2, Integer num, String str4, String str5, String str6, String str7, String str8, Boolean bool, List list8, e0 e0Var, List list9, Double d4, Double d5, Double d6, Double d7, Double d8) {
        str2.getClass();
        list5.getClass();
        list6.getClass();
        this.childCarts = list;
        this.selectedRxIds = list2;
        this.addressId = str;
        this.cartType = str2;
        this.collapsedCartPresentationalData = lVar;
        this.croutonList = list3;
        this.isIncognitoCart = z;
        this.cartLatLong = eVar;
        this.userLiveLat = d2;
        this.userLiveLng = d3;
        this.tipDetails = bVar;
        this.couponCode = str3;
        this.cartUpdateCouponRequest = list4;
        this.cartSavedPreferences = map;
        this.savedPaymentInstruments = a1Var;
        this.adsCartVoucherCrossSellWidget = aVar;
        this.subscriptionItems = list5;
        this.removedPlanIds = list6;
        this.addressNudgeCheck = z2;
        this.date = j2;
        this.firstTimeUser = z3;
        this.cartJourneyCtx = cVar;
        this.selectedDropOffInstructionIds = list7;
        this.isMenuToCartTransition = z4;
        this.flowContext = flowContext;
        this.userFlowInfo = f1Var;
        this.irctcPayload = bVar2;
        this.isCouponValid = num;
        this.discountMessage = str4;
        this.discountMessageType = str5;
        this.cartId = str6;
        this.cartIdCamel = str7;
        this.originalCartId = str8;
        this.isAwayLocation = bool;
        this.cartContextDrop = list8;
        this.mroConfigurationData = e0Var;
        this.addresses = list9;
        this.itemTotal = d4;
        this.orderTotal = d5;
        this.deliveryCharges = d6;
        this.couponDiscountTotal = d7;
        this.totalWithoutCouponDiscount = d8;
    }

    public b0() {
        this(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, -1, 1023);
    }
}
