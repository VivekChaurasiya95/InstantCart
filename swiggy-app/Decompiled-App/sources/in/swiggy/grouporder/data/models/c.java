package in.swiggy.grouporder.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/grouporder/data/models/c;", "", "", "a", "Ljava/lang/String;", "getRestaurantId", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "b", "getGroupCartId", "groupCartId", "c", "getUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    private final String restaurantId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("group_cart_id")
    private final String groupCartId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_id")
    private final String userId;

    public c(String str, String str2, String str3) {
        this.restaurantId = str;
        this.groupCartId = str2;
        this.userId = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.restaurantId, cVar.restaurantId) && Intrinsics.e(this.groupCartId, cVar.groupCartId) && Intrinsics.e(this.userId, cVar.userId);
    }

    public final int hashCode() {
        String str = this.restaurantId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupCartId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.restaurantId;
        String str2 = this.groupCartId;
        return l.v(w.w("JoinGroupCartRequest(restaurantId=", str, ", groupCartId=", str2, ", userId="), this.userId, ")");
    }
}
