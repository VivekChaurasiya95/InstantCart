package in.swiggy.android.utils;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR*\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u001aj\b\u0012\u0004\u0012\u00020\u000b`\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010&\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010,\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010/\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\r\u001a\u0004\b.\u0010\u000f¨\u00060"}, d2 = {"Lin/swiggy/android/utils/z;", "", "", "a", "Ljava/lang/Double;", "getUserLat", "()Ljava/lang/Double;", "userLat", "b", "getUserLong", "userLong", "", "c", "Ljava/lang/String;", "getPremiseId", "()Ljava/lang/String;", "premiseId", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "I", "getNearbyCount", "()I", "nearbyCount", "e", "getUserAddressId", "userAddressId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "getNearbyId", "()Ljava/util/ArrayList;", "nearbyId", "", "g", "Ljava/lang/Float;", "getAccuracy", "()Ljava/lang/Float;", "accuracy", "", "h", "Ljava/lang/Long;", "getStaleness", "()Ljava/lang/Long;", "staleness", "i", "getAddressUid", "addressUid", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_lat")
    private final Double userLat;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("user_long")
    private final Double userLong;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("premise_id")
    private final String premiseId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nearby_count")
    private final int nearbyCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_address_id")
    private final String userAddressId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nearby_id")
    @NotNull
    private final ArrayList<String> nearbyId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("accuracy")
    private final Float accuracy;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("staleness")
    private final Long staleness;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("address_uid")
    private final String addressUid;

    public z() {
        ArrayList<String> arrayList = new ArrayList<>();
        this.userLat = null;
        this.userLong = null;
        this.premiseId = null;
        this.nearbyCount = 0;
        this.userAddressId = null;
        this.nearbyId = arrayList;
        this.accuracy = null;
        this.staleness = null;
        this.addressUid = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.userLat, zVar.userLat) && Intrinsics.e(this.userLong, zVar.userLong) && Intrinsics.e(this.premiseId, zVar.premiseId) && this.nearbyCount == zVar.nearbyCount && Intrinsics.e(this.userAddressId, zVar.userAddressId) && Intrinsics.e(this.nearbyId, zVar.nearbyId) && Intrinsics.e(this.accuracy, zVar.accuracy) && Intrinsics.e(this.staleness, zVar.staleness) && Intrinsics.e(this.addressUid, zVar.addressUid);
    }

    public final int hashCode() {
        Double d2 = this.userLat;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.userLong;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str = this.premiseId;
        int iB = androidx.camera.camera2.internal.l.b(this.nearbyCount, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.userAddressId;
        int iHashCode3 = (this.nearbyId.hashCode() + ((iB + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Float f2 = this.accuracy;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Long l2 = this.staleness;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.addressUid;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        Double d2 = this.userLat;
        Double d3 = this.userLong;
        String str = this.premiseId;
        int i2 = this.nearbyCount;
        String str2 = this.userAddressId;
        ArrayList<String> arrayList = this.nearbyId;
        Float f2 = this.accuracy;
        Long l2 = this.staleness;
        String str3 = this.addressUid;
        StringBuilder sb = new StringBuilder("RecommendsEventData(userLat=");
        sb.append(d2);
        sb.append(", userLong=");
        sb.append(d3);
        sb.append(", premiseId=");
        androidx.compose.ui.unit.a.y(sb, str, ", nearbyCount=", i2, ", userAddressId=");
        sb.append(str2);
        sb.append(", nearbyId=");
        sb.append(arrayList);
        sb.append(", accuracy=");
        sb.append(f2);
        sb.append(", staleness=");
        sb.append(l2);
        sb.append(", addressUid=");
        return androidx.camera.camera2.internal.l.v(sb, str3, ")");
    }
}
