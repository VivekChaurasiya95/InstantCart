package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/c;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "", "statusCode", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "statusMessage", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/GroupUserType;", "groupUserType", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/GroupUserType;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/GroupUserType;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/e;", "hostLocation", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/e;", "b", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/e;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("groupUserType")
    private final GroupUserType groupUserType;

    @SerializedName("hostLocation")
    private final e hostLocation;

    @SerializedName("statusCode")
    private final Integer statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public c(String str, Integer num, String str2, GroupUserType groupUserType, e eVar) {
        this.title = str;
        this.statusCode = num;
        this.statusMessage = str2;
        this.groupUserType = groupUserType;
        this.hostLocation = eVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final GroupUserType getGroupUserType() {
        return this.groupUserType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getHostLocation() {
        return this.hostLocation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.statusCode, cVar.statusCode) && Intrinsics.e(this.statusMessage, cVar.statusMessage) && this.groupUserType == cVar.groupUserType && Intrinsics.e(this.hostLocation, cVar.hostLocation);
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GroupUserType groupUserType = this.groupUserType;
        int iHashCode4 = (iHashCode3 + (groupUserType == null ? 0 : groupUserType.hashCode())) * 31;
        e eVar = this.hostLocation;
        return iHashCode4 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        Integer num = this.statusCode;
        String str2 = this.statusMessage;
        GroupUserType groupUserType = this.groupUserType;
        e eVar = this.hostLocation;
        StringBuilder sbM = com.appsflyer.internal.k.m("GroupCartData(title=", str, ", statusCode=", ", statusMessage=", num);
        sbM.append(str2);
        sbM.append(", groupUserType=");
        sbM.append(groupUserType);
        sbM.append(", hostLocation=");
        sbM.append(eVar);
        sbM.append(")");
        return sbM.toString();
    }
}
