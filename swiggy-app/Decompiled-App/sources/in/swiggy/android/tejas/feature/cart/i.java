package in.swiggy.android.tejas.feature.cart;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\"\u0010!\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\"\u0010$\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\b\"\u0004\b/\u0010\nR$\u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0006\u001a\u0004\b1\u0010\b\"\u0004\b2\u0010\nR$\u00103\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\nR(\u00107\u001a\b\u0012\u0004\u0012\u0002060\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u000e\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012R\"\u0010:\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010)\u001a\u0004\b;\u0010*\"\u0004\b<\u0010,R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010D\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR$\u0010G\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\b\"\u0004\bI\u0010\nR$\u0010J\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0006\u001a\u0004\bK\u0010\b\"\u0004\bL\u0010\nR$\u0010M\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u0006\u001a\u0004\bN\u0010\b\"\u0004\bO\u0010\nR$\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010W\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010)\u001a\u0004\bX\u0010*\"\u0004\bY\u0010,R\"\u0010Z\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u0019\u001a\u0004\b[\u0010\u001b\"\u0004\b\\\u0010\u001dR(\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010\u000e\u001a\u0004\b_\u0010\u0010\"\u0004\b`\u0010\u0012R$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR(\u0010i\u001a\b\u0012\u0004\u0012\u00020h0\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010\u000e\u001a\u0004\bj\u0010\u0010\"\u0004\bk\u0010\u0012R$\u0010l\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0006\u001a\u0004\bm\u0010\b\"\u0004\bn\u0010\nR$\u0010o\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010\u0006\u001a\u0004\bp\u0010\b\"\u0004\bq\u0010\nR\"\u0010r\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010)\u001a\u0004\bs\u0010*\"\u0004\bt\u0010,R(\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010\u000e\u001a\u0004\bv\u0010\u0010\"\u0004\bw\u0010\u0012R$\u0010y\u001a\u0004\u0018\u00010x8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~¨\u0006\u007f"}, d2 = {"Lin/swiggy/android/tejas/feature/cart/i;", "", "<init>", "()V", "", "cartId", "Ljava/lang/String;", "getCartId", "()Ljava/lang/String;", "setCartId", "(Ljava/lang/String;)V", "", "Lin/swiggy/android/tejas/feature/cart/j;", "mCartItems", "Ljava/util/List;", "getMCartItems", "()Ljava/util/List;", "setMCartItems", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/cart/k;", "mSubscriptionItems", "getMSubscriptionItems", "setMSubscriptionItems", "", "mCartSubtotal", "D", "getMCartSubtotal", "()D", "setMCartSubtotal", "(D)V", "mCartTotal", "getMCartTotal", "setMCartTotal", "swiggyMoneyBalance", "getSwiggyMoneyBalance", "setSwiggyMoneyBalance", "mOrderTotal", "getMOrderTotal", "setMOrderTotal", "", "isCouponValid", "Z", "()Z", "setCouponValid", "(Z)V", "mCouponCode", "getMCouponCode", "setMCouponCode", "mCouponErrorMessage", "getMCouponErrorMessage", "setMCouponErrorMessage", "mCouponSuccessMsg", "getMCouponSuccessMsg", "setMCouponSuccessMsg", "Lin/swiggy/android/tejas/feature/cart/d;", "mOutOfStockItems", "getMOutOfStockItems", "setMOutOfStockItems", "mCODEnabled", "getMCODEnabled", "setMCODEnabled", "", "mTotalOrderCount", "Ljava/lang/Integer;", "getMTotalOrderCount", "()Ljava/lang/Integer;", "setMTotalOrderCount", "(Ljava/lang/Integer;)V", "mFeeType", "getMFeeType", "setMFeeType", "mDeliveryCharge", "getMDeliveryCharge", "setMDeliveryCharge", "mPopupTitle", "getMPopupTitle", "setMPopupTitle", "mPopupMessage", "getMPopupMessage", "setMPopupMessage", "", "mPopUpVersion", "Ljava/lang/Float;", "getMPopUpVersion", "()Ljava/lang/Float;", "setMPopUpVersion", "(Ljava/lang/Float;)V", "mIsSwiggyAssured", "getMIsSwiggyAssured", "setMIsSwiggyAssured", "mCartTotalWithoutDiscount", "getMCartTotalWithoutDiscount", "setMCartTotalWithoutDiscount", "Lin/swiggy/android/tejas/feature/cart/e;", "mBillRendering", "getMBillRendering", "setMBillRendering", "Lin/swiggy/android/tejas/feature/cart/b;", "cartConfiguration", "Lin/swiggy/android/tejas/feature/cart/b;", "getCartConfiguration", "()Lin/swiggy/android/tejas/feature/cart/b;", "setCartConfiguration", "(Lin/swiggy/android/tejas/feature/cart/b;)V", "Lin/swiggy/android/tejas/feature/address/model/Address;", "mAddresses", "getMAddresses", "setMAddresses", "discountMessage", "getDiscountMessage", "setDiscountMessage", "discountMessageType", "getDiscountMessageType", "setDiscountMessageType", "newRenderingModel", "getNewRenderingModel", "setNewRenderingModel", "mTradeDiscountRewardType", "getMTradeDiscountRewardType", "setMTradeDiscountRewardType", "Lin/swiggy/android/tejas/feature/cart/a;", "cancellationMessage", "Lin/swiggy/android/tejas/feature/cart/a;", "getCancellationMessage", "()Lin/swiggy/android/tejas/feature/cart/a;", "setCancellationMessage", "(Lin/swiggy/android/tejas/feature/cart/a;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class i {

    @SerializedName("cancellation_message")
    private a cancellationMessage;

    @SerializedName("configurations")
    private b cartConfiguration;

    @SerializedName("cartId")
    private String cartId;

    @SerializedName("discount_message")
    private String discountMessage;

    @SerializedName("discount_message_type")
    private String discountMessageType;

    @SerializedName("is_coupon_valid")
    private boolean isCouponValid;

    @SerializedName("cart_subtotal")
    private double mCartSubtotal;

    @SerializedName("cart_total")
    private double mCartTotal;

    @SerializedName("total_without_coupon_discount")
    private double mCartTotalWithoutDiscount;

    @SerializedName("coupon_code")
    private String mCouponCode;

    @SerializedName("coupon_error_message")
    private String mCouponErrorMessage;

    @SerializedName("coupon_success_message")
    private String mCouponSuccessMsg;

    @SerializedName("delivery_charges")
    private String mDeliveryCharge;

    @SerializedName("delivery_fee_type")
    private Integer mFeeType;

    @SerializedName("is_assured")
    private boolean mIsSwiggyAssured;

    @SerializedName("order_total")
    private double mOrderTotal;

    @SerializedName("cart_popup_msg")
    private String mPopupMessage;

    @SerializedName("cart_popup_title")
    private String mPopupTitle;

    @SerializedName("cart_total_count")
    private Integer mTotalOrderCount;

    @SerializedName("new_rendering_model")
    private boolean newRenderingModel;

    @SerializedName("user_swiggy_money")
    private double swiggyMoneyBalance;

    @SerializedName("cart_menu_items")
    @NotNull
    private List<j> mCartItems = new ArrayList(1);

    @SerializedName("subscription_items")
    @NotNull
    private List<k> mSubscriptionItems = new ArrayList(1);

    @SerializedName("unavailable_items")
    @NotNull
    private List<? extends d> mOutOfStockItems = new ArrayList(1);

    @SerializedName("cod_enabled")
    private boolean mCODEnabled = true;

    @SerializedName("cart_popup_version")
    private Float mPopUpVersion = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    @SerializedName("rendering_details")
    @NotNull
    private List<? extends e> mBillRendering = new ArrayList();

    @SerializedName("addresses")
    @NotNull
    private List<Address> mAddresses = new ArrayList(1);

    @SerializedName("trade_discount_reward_list")
    @NotNull
    private List<String> mTradeDiscountRewardType = new ArrayList(1);
}
