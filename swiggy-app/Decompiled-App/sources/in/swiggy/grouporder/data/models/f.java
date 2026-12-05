package in.swiggy.grouporder.data.models;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/grouporder/data/models/f;", "", "", "a", "Ljava/lang/String;", "getRestaurantId", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "b", "getAddressId", "addressId", "c", "getGroupCartId", "groupCartId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getHostUserId", "hostUserId", "e", "getUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "f", "getChildCartId", "childCartId", "", "Lin/swiggy/android/tejas/commons/oldapi/models/cart/a;", "g", "Ljava/util/List;", "getCartItems", "()Ljava/util/List;", "cartItems", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    @NotNull
    private final String restaurantId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    @NotNull
    private final String addressId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("group_cart_id")
    @NotNull
    private final String groupCartId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("host_user_id")
    @NotNull
    private final String hostUserId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_id")
    @NotNull
    private final String userId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("child_cart_id")
    @NotNull
    private final String childCartId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cartItems")
    @NotNull
    private final List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> cartItems;

    public f(String str, String str2, String str3, String str4, String str5, List list) {
        str5.getClass();
        list.getClass();
        this.restaurantId = str;
        this.addressId = str2;
        this.groupCartId = str3;
        this.hostUserId = str4;
        this.userId = str5;
        this.childCartId = "";
        this.cartItems = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.restaurantId, fVar.restaurantId) && Intrinsics.e(this.addressId, fVar.addressId) && Intrinsics.e(this.groupCartId, fVar.groupCartId) && Intrinsics.e(this.hostUserId, fVar.hostUserId) && Intrinsics.e(this.userId, fVar.userId) && Intrinsics.e(this.childCartId, fVar.childCartId) && Intrinsics.e(this.cartItems, fVar.cartItems);
    }

    public final int hashCode() {
        return this.cartItems.hashCode() + w.b(w.b(w.b(w.b(w.b(this.restaurantId.hashCode() * 31, 31, this.addressId), 31, this.groupCartId), 31, this.hostUserId), 31, this.userId), 31, this.childCartId);
    }

    public final String toString() {
        String str = this.restaurantId;
        String str2 = this.addressId;
        String str3 = this.groupCartId;
        String str4 = this.hostUserId;
        String str5 = this.userId;
        String str6 = this.childCartId;
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list = this.cartItems;
        StringBuilder sbW = w.w("UpdateGroupCartRequest(restaurantId=", str, ", addressId=", str2, ", groupCartId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", hostUserId=", str4, ", userId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", childCartId=", str6, ", cartItems=");
        return a1.m(sbW, list, ")");
    }
}
