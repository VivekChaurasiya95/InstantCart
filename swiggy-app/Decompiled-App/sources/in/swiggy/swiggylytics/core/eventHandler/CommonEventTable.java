package in.swiggy.swiggylytics.core.eventHandler;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/CommonEventTable;", "", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CommonEventTable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85404a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f85405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f85406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CustomEventType f85407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f85408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f85409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f85410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f85411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f85412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f85413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f85414l;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/CommonEventTable$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static CommonEventTable a(Event event, CustomEventType customEventType) {
            event.getClass();
            customEventType.getClass();
            CommonEventTable commonEventTable = new CommonEventTable(0, null, null, null, null, null, null, 0L, false, false, null, null);
            commonEventTable.f85405c = event.l();
            commonEventTable.f85406d = "";
            try {
                commonEventTable.b = event.e();
                commonEventTable.f85406d = event.i();
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            commonEventTable.f85407e = customEventType;
            commonEventTable.f85411i = event.h();
            commonEventTable.f85410h = event.f85619e;
            return commonEventTable;
        }
    }

    public CommonEventTable(int i2, String str, String str2, String str3, CustomEventType customEventType, String str4, String str5, long j2, boolean z, boolean z2, String str6, String str7) {
        this.f85404a = i2;
        this.b = str;
        this.f85405c = str2;
        this.f85406d = str3;
        this.f85407e = customEventType;
        this.f85408f = str4;
        this.f85409g = str5;
        this.f85410h = j2;
        this.f85411i = z;
        this.f85412j = z2;
        this.f85413k = str6;
        this.f85414l = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonEventTable)) {
            return false;
        }
        CommonEventTable commonEventTable = (CommonEventTable) obj;
        return this.f85404a == commonEventTable.f85404a && Intrinsics.e(this.b, commonEventTable.b) && Intrinsics.e(this.f85405c, commonEventTable.f85405c) && Intrinsics.e(this.f85406d, commonEventTable.f85406d) && this.f85407e == commonEventTable.f85407e && Intrinsics.e(this.f85408f, commonEventTable.f85408f) && Intrinsics.e(this.f85409g, commonEventTable.f85409g) && this.f85410h == commonEventTable.f85410h && this.f85411i == commonEventTable.f85411i && this.f85412j == commonEventTable.f85412j && Intrinsics.e(this.f85413k, commonEventTable.f85413k) && Intrinsics.e(this.f85414l, commonEventTable.f85414l);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f85404a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f85405c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f85406d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CustomEventType customEventType = this.f85407e;
        int iHashCode5 = (iHashCode4 + (customEventType == null ? 0 : customEventType.hashCode())) * 31;
        String str4 = this.f85408f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f85409g;
        int iC = w.c(w.c(l.c((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f85410h), 31, this.f85411i), 31, this.f85412j);
        String str6 = this.f85413k;
        int iHashCode7 = (iC + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f85414l;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        String str = this.b;
        String str2 = this.f85405c;
        String str3 = this.f85406d;
        CustomEventType customEventType = this.f85407e;
        long j2 = this.f85410h;
        boolean z = this.f85411i;
        boolean z2 = this.f85412j;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f85404a, "CommonEventTable(uid=", ", eventId=", str, ", uuid=");
        androidx.compose.ui.unit.a.z(sbN, str2, ", postableData=", str3, ", eventType=");
        sbN.append(customEventType);
        sbN.append(", screenName=");
        sbN.append(this.f85408f);
        sbN.append(", objectName=");
        k.r(j2, this.f85409g, ", timestamp=", sbN);
        sbN.append(", isOrphan=");
        sbN.append(z);
        sbN.append(", isInMemory=");
        sbN.append(z2);
        androidx.compose.ui.unit.a.z(sbN, ", param1=", this.f85413k, ", param2=", this.f85414l);
        sbN.append(")");
        return sbN.toString();
    }
}
