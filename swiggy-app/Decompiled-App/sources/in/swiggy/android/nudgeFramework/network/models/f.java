package in.swiggy.android.nudgeFramework.network.models;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/nudgeFramework/network/models/f;", "", "", "a", "I", "getStatusCode", "()I", "statusCode", "", "b", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "statusMessage", "", "Lin/swiggy/android/nudgeFramework/network/models/e;", "c", "Ljava/util/List;", "()Ljava/util/List;", "data", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusCode")
    private final int statusCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("statusMessage")
    @NotNull
    private final String statusMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("data")
    private final List<e> data;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getData() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.statusCode == fVar.statusCode && Intrinsics.e(this.statusMessage, fVar.statusMessage) && Intrinsics.e(this.data, fVar.data);
    }

    public final int hashCode() {
        int iB = w.b(Integer.hashCode(this.statusCode) * 31, 31, this.statusMessage);
        List<e> list = this.data;
        return iB + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        int i2 = this.statusCode;
        String str = this.statusMessage;
        return a1.m(androidx.compose.ui.unit.a.n(i2, "NudgeApiResponse(statusCode=", ", statusMessage=", str, ", data="), this.data, ")");
    }
}
