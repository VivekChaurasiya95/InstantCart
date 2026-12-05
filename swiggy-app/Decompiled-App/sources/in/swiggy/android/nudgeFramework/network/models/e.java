package in.swiggy.android.nudgeFramework.network.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/nudgeFramework/network/models/e;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "nudgeId", "Lin/swiggy/android/nudgeFramework/network/models/d;", "Lin/swiggy/android/nudgeFramework/network/models/d;", "()Lin/swiggy/android/nudgeFramework/network/models/d;", "notificationBody", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nudge_id")
    private final String nudgeId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("notification_body")
    private final d notificationBody;

    public e(String str, d dVar) {
        this.nudgeId = str;
        this.notificationBody = dVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final d getNotificationBody() {
        return this.notificationBody;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNudgeId() {
        return this.nudgeId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.nudgeId, eVar.nudgeId) && Intrinsics.e(this.notificationBody, eVar.notificationBody);
    }

    public final int hashCode() {
        String str = this.nudgeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        d dVar = this.notificationBody;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "Nudge(nudgeId=" + this.nudgeId + ", notificationBody=" + this.notificationBody + ")";
    }
}
