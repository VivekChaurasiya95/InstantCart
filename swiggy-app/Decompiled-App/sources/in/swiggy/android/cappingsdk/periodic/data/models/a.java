package in.swiggy.android.cappingsdk.periodic.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\b\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/cappingsdk/periodic/data/models/a;", "", "", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "widgetId", "b", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "jid", "c", "entityId", "", "Z", "g", "()Z", "isSoftDismissed", "", "e", "I", "()I", "currentCount", "", "J", "()J", "lastUpdatedTime", "frequency-capping"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("a")
    @NotNull
    private final String widgetId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("b")
    @NotNull
    private final String jid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("c")
    @NotNull
    private final String entityId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(PayUAnalyticsConstant.PA_CT_DATA_PARAM)
    private final boolean isSoftDismissed;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("e")
    private final int currentCount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("f")
    private final long lastUpdatedTime;

    public a(int i2, long j2, String str, String str2, String str3, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.widgetId = str;
        this.jid = str2;
        this.entityId = str3;
        this.isSoftDismissed = z;
        this.currentCount = i2;
        this.lastUpdatedTime = j2;
    }

    public static a a(a aVar, String str, String str2, boolean z, int i2, long j2, int i3) {
        int i4 = i2;
        String str3 = aVar.widgetId;
        if ((i3 & 2) != 0) {
            str = aVar.jid;
        }
        if ((i3 & 4) != 0) {
            str2 = aVar.entityId;
        }
        if ((i3 & 16) != 0) {
            i4 = aVar.currentCount;
        }
        if ((i3 & 32) != 0) {
            j2 = aVar.lastUpdatedTime;
        }
        aVar.getClass();
        str3.getClass();
        str.getClass();
        str2.getClass();
        return new a(i4, j2, str3, str, str2, z);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCurrentCount() {
        return this.currentCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getJid() {
        return this.jid;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.widgetId, aVar.widgetId) && Intrinsics.e(this.jid, aVar.jid) && Intrinsics.e(this.entityId, aVar.entityId) && this.isSoftDismissed == aVar.isSoftDismissed && this.currentCount == aVar.currentCount && this.lastUpdatedTime == aVar.lastUpdatedTime;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsSoftDismissed() {
        return this.isSoftDismissed;
    }

    public final int hashCode() {
        return Long.hashCode(this.lastUpdatedTime) + l.b(this.currentCount, w.c(w.b(w.b(this.widgetId.hashCode() * 31, 31, this.jid), 31, this.entityId), 31, this.isSoftDismissed), 31);
    }

    public final String toString() {
        String str = this.widgetId;
        String str2 = this.jid;
        String str3 = this.entityId;
        boolean z = this.isSoftDismissed;
        int i2 = this.currentCount;
        long j2 = this.lastUpdatedTime;
        StringBuilder sbW = w.w("PeriodicCappingDetailStore(widgetId=", str, ", jid=", str2, ", entityId=");
        androidx.compose.ui.unit.a.A(sbW, str3, ", isSoftDismissed=", z, ", currentCount=");
        sbW.append(i2);
        sbW.append(", lastUpdatedTime=");
        sbW.append(j2);
        sbW.append(")");
        return sbW.toString();
    }
}
