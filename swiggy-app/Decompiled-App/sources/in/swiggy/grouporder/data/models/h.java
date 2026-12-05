package in.swiggy.grouporder.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, d2 = {"Lin/swiggy/grouporder/data/models/h;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", AnalyticsAttribute.USER_ID_ATTRIBUTE, "userFirstName", "c", "getUserLastName", "userLastName", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_id")
    @NotNull
    private final String userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("user_first_name")
    @NotNull
    private final String userFirstName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_last_name")
    @NotNull
    private final String userLastName;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getUserFirstName() {
        return this.userFirstName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.userId, hVar.userId) && Intrinsics.e(this.userFirstName, hVar.userFirstName) && Intrinsics.e(this.userLastName, hVar.userLastName);
    }

    public final int hashCode() {
        return this.userLastName.hashCode() + w.b(this.userId.hashCode() * 31, 31, this.userFirstName);
    }

    public final String toString() {
        String str = this.userId;
        String str2 = this.userFirstName;
        return l.v(w.w("UserDetails(userId=", str, ", userFirstName=", str2, ", userLastName="), this.userLastName, ")");
    }
}
