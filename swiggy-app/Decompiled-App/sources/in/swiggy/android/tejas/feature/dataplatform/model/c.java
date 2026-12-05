package in.swiggy.android.tejas.feature.dataplatform.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/feature/dataplatform/model/c;", "", "", "eventId", "J", "getEventId", "()J", "", "uuid", "Ljava/lang/String;", "getUuid", "()Ljava/lang/String;", AnalyticsAttribute.APP_NAME_ATTRIBUTE, "getAppName", "timestamp", "getTimestamp", "schemaVersion", "getSchemaVersion", "name", "getName", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(AnalyticsAttribute.APP_NAME_ATTRIBUTE)
    @NotNull
    private final String appName;

    @SerializedName("eventId")
    private final long eventId;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("schemaVersion")
    @NotNull
    private final String schemaVersion;

    @SerializedName("timestamp")
    private final long timestamp;

    @SerializedName("uuid")
    @NotNull
    private final String uuid;

    public c(long j2, String str, String str2, long j3, String str3, String str4) {
        str.getClass();
        this.eventId = j2;
        this.uuid = str;
        this.appName = str2;
        this.timestamp = j3;
        this.schemaVersion = str3;
        this.name = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.eventId == cVar.eventId && Intrinsics.e(this.uuid, cVar.uuid) && Intrinsics.e(this.appName, cVar.appName) && this.timestamp == cVar.timestamp && Intrinsics.e(this.schemaVersion, cVar.schemaVersion) && Intrinsics.e(this.name, cVar.name);
    }

    public final int hashCode() {
        return this.name.hashCode() + w.b(l.c(w.b(w.b(Long.hashCode(this.eventId) * 31, 31, this.uuid), 31, this.appName), 31, this.timestamp), 31, this.schemaVersion);
    }

    public final String toString() {
        long j2 = this.eventId;
        String str = this.uuid;
        String str2 = this.appName;
        long j3 = this.timestamp;
        String str3 = this.schemaVersion;
        String str4 = this.name;
        StringBuilder sb = new StringBuilder("MessageHeader(eventId=");
        sb.append(j2);
        sb.append(", uuid=");
        sb.append(str);
        a1.B(sb, ", appName=", str2, ", timestamp=");
        sb.append(j3);
        sb.append(", schemaVersion=");
        sb.append(str3);
        return w.p(sb, ", name=", str4, ")");
    }
}
