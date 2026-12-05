package in.swiggy.android.swiggylynx.plugin.gifting;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem;
import in.swiggy.android.tejas.oldapi.models.cart.c;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import in.swiggy.android.tejas.oldapi.models.cart.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R*\u0010'\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010-\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001c\u00103\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u00109\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001c\u0010<\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R\u001c\u0010?\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010\u0004\u001a\u0004\b>\u0010\u0006R\u001c\u0010B\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010\u0004\u001a\u0004\bA\u0010\u0006R\u001c\u0010H\u001a\u0004\u0018\u00010C8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010K\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010\u0004\u001a\u0004\bJ\u0010\u0006R*\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010L8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/gifting/a;", "", "", "a", "Ljava/lang/String;", "getAddressId", "()Ljava/lang/String;", "addressId", "b", "getRestaurantId", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "c", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "getCartJourneyCtx", "()Lin/swiggy/android/tejas/oldapi/models/cart/c;", "cartJourneyCtx", "", "Lin/swiggy/android/tejas/commons/oldapi/models/cart/a;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Ljava/util/List;", "getFoodCartItems", "()Ljava/util/List;", "foodCartItems", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartItem;", "e", "getImCartItems", "imCartItems", "Lin/swiggy/android/tejas/oldapi/models/cart/d1;", "f", "getSubscriptionItems", "subscriptionItems", "Ljava/util/ArrayList;", "Lin/swiggy/android/swiggylynx/plugin/gifting/CouponCode;", "Lkotlin/collections/ArrayList;", "g", "Ljava/util/ArrayList;", "getCouponCodes", "()Ljava/util/ArrayList;", "couponCodes", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "h", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "getTipDetails", "()Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "tipDetails", "Lin/swiggy/android/tejas/oldapi/models/cart/e;", "i", "Lin/swiggy/android/tejas/oldapi/models/cart/e;", "getCartLatLong", "()Lin/swiggy/android/tejas/oldapi/models/cart/e;", "cartLatLong", "", "j", "Ljava/lang/Double;", "getUserLiveLat", "()Ljava/lang/Double;", "userLiveLat", "k", "getUserLiveLng", "userLiveLng", "l", "getOrderComment", "orderComment", "m", "getCutleryComments", "cutleryComments", "", "n", "Ljava/lang/Integer;", "getSld", "()Ljava/lang/Integer;", "sld", "o", "getCartType", "cartType", "", "p", "Ljava/util/Map;", "getCartSavedPreferences", "()Ljava/util/Map;", "cartSavedPreferences", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    @NotNull
    private final String addressId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)
    @NotNull
    private final String restaurantId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cart_journey_ctx")
    private final c cartJourneyCtx;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("foodCartItems")
    @NotNull
    private final List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> foodCartItems;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("imCartItems")
    @NotNull
    private final List<LocalInstamartItem> imCartItems;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("subscriptionItems")
    private final List<d1> subscriptionItems;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("couponCodes")
    @NotNull
    private final ArrayList<CouponCode> couponCodes;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("tipDetails")
    private final in.swiggy.android.tejas.oldapi.models.cart.detip.b tipDetails;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cartLatLong")
    private final e cartLatLong;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("userLiveLat")
    private final Double userLiveLat;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("userLiveLng")
    private final Double userLiveLng;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("orderComment")
    private final String orderComment;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cutleryComments")
    private final String cutleryComments;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("sld")
    private final Integer sld;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("cart_type")
    @NotNull
    private final String cartType;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("cart_saved_preferences")
    private final Map<String, String> cartSavedPreferences;

    public a(String str, String str2, c cVar, List list, List list2, ArrayList arrayList, ArrayList arrayList2, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, e eVar, Double d2, Double d3, String str3, String str4, Integer num, Map map) {
        list.getClass();
        list2.getClass();
        this.addressId = str;
        this.restaurantId = str2;
        this.cartJourneyCtx = cVar;
        this.foodCartItems = list;
        this.imCartItems = list2;
        this.subscriptionItems = arrayList;
        this.couponCodes = arrayList2;
        this.tipDetails = bVar;
        this.cartLatLong = eVar;
        this.userLiveLat = d2;
        this.userLiveLng = d3;
        this.orderComment = str3;
        this.cutleryComments = str4;
        this.sld = num;
        this.cartType = "GIFTING";
        this.cartSavedPreferences = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.addressId, aVar.addressId) && Intrinsics.e(this.restaurantId, aVar.restaurantId) && Intrinsics.e(this.cartJourneyCtx, aVar.cartJourneyCtx) && Intrinsics.e(this.foodCartItems, aVar.foodCartItems) && Intrinsics.e(this.imCartItems, aVar.imCartItems) && Intrinsics.e(this.subscriptionItems, aVar.subscriptionItems) && Intrinsics.e(this.couponCodes, aVar.couponCodes) && Intrinsics.e(this.tipDetails, aVar.tipDetails) && Intrinsics.e(this.cartLatLong, aVar.cartLatLong) && Intrinsics.e(this.userLiveLat, aVar.userLiveLat) && Intrinsics.e(this.userLiveLng, aVar.userLiveLng) && Intrinsics.e(this.orderComment, aVar.orderComment) && Intrinsics.e(this.cutleryComments, aVar.cutleryComments) && Intrinsics.e(this.sld, aVar.sld) && Intrinsics.e(this.cartType, aVar.cartType) && Intrinsics.e(this.cartSavedPreferences, aVar.cartSavedPreferences);
    }

    public final int hashCode() {
        int iB = w.b(this.addressId.hashCode() * 31, 31, this.restaurantId);
        c cVar = this.cartJourneyCtx;
        int iD = l.d(l.d((iB + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.foodCartItems), 31, this.imCartItems);
        List<d1> list = this.subscriptionItems;
        int iHashCode = (this.couponCodes.hashCode() + ((iD + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        e eVar = this.cartLatLong;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Double d2 = this.userLiveLat;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.userLiveLng;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str = this.orderComment;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cutleryComments;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.sld;
        int iB2 = w.b((iHashCode7 + (num == null ? 0 : num.hashCode())) * 31, 31, this.cartType);
        Map<String, String> map = this.cartSavedPreferences;
        return iB2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        String str = this.addressId;
        String str2 = this.restaurantId;
        c cVar = this.cartJourneyCtx;
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list = this.foodCartItems;
        List<LocalInstamartItem> list2 = this.imCartItems;
        List<d1> list3 = this.subscriptionItems;
        ArrayList<CouponCode> arrayList = this.couponCodes;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        e eVar = this.cartLatLong;
        Double d2 = this.userLiveLat;
        Double d3 = this.userLiveLng;
        String str3 = this.orderComment;
        String str4 = this.cutleryComments;
        Integer num = this.sld;
        String str5 = this.cartType;
        Map<String, String> map = this.cartSavedPreferences;
        StringBuilder sbW = w.w("GiftingCartItem(addressId=", str, ", restaurantId=", str2, ", cartJourneyCtx=");
        sbW.append(cVar);
        sbW.append(", foodCartItems=");
        sbW.append(list);
        sbW.append(", imCartItems=");
        com.google.android.gms.internal.ads.a.y(sbW, list2, ", subscriptionItems=", list3, ", couponCodes=");
        sbW.append(arrayList);
        sbW.append(", tipDetails=");
        sbW.append(bVar);
        sbW.append(", cartLatLong=");
        sbW.append(eVar);
        sbW.append(", userLiveLat=");
        sbW.append(d2);
        sbW.append(", userLiveLng=");
        sbW.append(d3);
        sbW.append(", orderComment=");
        sbW.append(str3);
        sbW.append(", cutleryComments=");
        androidx.activity.a.y(num, str4, ", sld=", ", cartType=", sbW);
        sbW.append(str5);
        sbW.append(", cartSavedPreferences=");
        sbW.append(map);
        sbW.append(")");
        return sbW.toString();
    }
}
