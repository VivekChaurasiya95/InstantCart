package in.swiggy.grouporder.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/grouporder/data/models/e;", "", "", "a", "Ljava/lang/String;", "getGroupCartId", "()Ljava/lang/String;", "groupCartId", "b", "getHostUserId", "hostUserId", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("group_cart_id")
    @NotNull
    private final String groupCartId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("host_user_id")
    @NotNull
    private final String hostUserId;

    public e(String str, String str2) {
        this.groupCartId = str;
        this.hostUserId = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.groupCartId, eVar.groupCartId) && Intrinsics.e(this.hostUserId, eVar.hostUserId);
    }

    public final int hashCode() {
        return this.hostUserId.hashCode() + (this.groupCartId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("UnlockGroupCartRequest(groupCartId=", this.groupCartId, ", hostUserId=", this.hostUserId, ")");
    }
}
