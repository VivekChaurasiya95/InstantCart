package in.swiggy.grouporder.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lin/swiggy/grouporder/data/models/a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "groupCartId", "b", AnalyticsAttribute.USER_ID_ATTRIBUTE, "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("groupCartId")
    @NotNull
    private final String groupCartId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(AnalyticsAttribute.USER_ID_ATTRIBUTE)
    @NotNull
    private final String userId;

    public a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.groupCartId = str;
        this.userId = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGroupCartId() {
        return this.groupCartId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.groupCartId, aVar.groupCartId) && Intrinsics.e(this.userId, aVar.userId);
    }

    public final int hashCode() {
        return this.userId.hashCode() + (this.groupCartId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("CommonGroupOrderRequest(groupCartId=", this.groupCartId, ", userId=", this.userId, ")");
    }
}
