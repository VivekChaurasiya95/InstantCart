package in.swiggy.grouporder.data.models;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\f\u0010\u0017R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\t\u0010\u001b¨\u0006\u001d"}, d2 = {"Lin/swiggy/grouporder/data/models/b;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "hostUserId", "groupCartId", "c", "e", "sharedCartDeeplink", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "f", "sharedCartQr", "", "Lin/swiggy/grouporder/data/models/g;", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "userCartMap", "Lin/swiggy/grouporder/data/models/d;", "Lin/swiggy/grouporder/data/models/d;", "()Lin/swiggy/grouporder/data/models/d;", "restaurantDetails", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "lockedStatus", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("host_user_id")
    @NotNull
    private final String hostUserId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("group_cart_id")
    @NotNull
    private final String groupCartId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("shared_cart_deeplink")
    @NotNull
    private final String sharedCartDeeplink;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("shared_cart_qr")
    @NotNull
    private final String sharedCartQr;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_cart_map")
    @NotNull
    private final Map<String, g> userCartMap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("restaurant_details")
    @NotNull
    private final d restaurantDetails;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("locked_status")
    private final Boolean lockedStatus;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGroupCartId() {
        return this.groupCartId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHostUserId() {
        return this.hostUserId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getLockedStatus() {
        return this.lockedStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final d getRestaurantDetails() {
        return this.restaurantDetails;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSharedCartDeeplink() {
        return this.sharedCartDeeplink;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.hostUserId, bVar.hostUserId) && Intrinsics.e(this.groupCartId, bVar.groupCartId) && Intrinsics.e(this.sharedCartDeeplink, bVar.sharedCartDeeplink) && Intrinsics.e(this.sharedCartQr, bVar.sharedCartQr) && Intrinsics.e(this.userCartMap, bVar.userCartMap) && Intrinsics.e(this.restaurantDetails, bVar.restaurantDetails) && Intrinsics.e(this.lockedStatus, bVar.lockedStatus);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSharedCartQr() {
        return this.sharedCartQr;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Map getUserCartMap() {
        return this.userCartMap;
    }

    public final int hashCode() {
        int iHashCode = (this.restaurantDetails.hashCode() + androidx.activity.a.d(this.userCartMap, w.b(w.b(w.b(this.hostUserId.hashCode() * 31, 31, this.groupCartId), 31, this.sharedCartDeeplink), 31, this.sharedCartQr), 31)) * 31;
        Boolean bool = this.lockedStatus;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        String str = this.hostUserId;
        String str2 = this.groupCartId;
        String str3 = this.sharedCartDeeplink;
        String str4 = this.sharedCartQr;
        Map<String, g> map = this.userCartMap;
        d dVar = this.restaurantDetails;
        Boolean bool = this.lockedStatus;
        StringBuilder sbW = w.w("GroupCartData(hostUserId=", str, ", groupCartId=", str2, ", sharedCartDeeplink=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", sharedCartQr=", str4, ", userCartMap=");
        sbW.append(map);
        sbW.append(", restaurantDetails=");
        sbW.append(dVar);
        sbW.append(", lockedStatus=");
        return k.j(sbW, bool, ")");
    }
}
