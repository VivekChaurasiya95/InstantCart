package in.swiggy.android.tejas.ozone;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/ozone/c;", "", "", AnalyticsAttribute.USER_ID_ATTRIBUTE, "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", "tid", "getTid", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "getToken", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("tid")
    @NotNull
    private final String tid;

    @SerializedName(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN)
    @NotNull
    private final String token;

    @SerializedName("user_id")
    @NotNull
    private final String userId;

    public c(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.userId = str;
        this.tid = str2;
        this.token = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.userId, cVar.userId) && Intrinsics.e(this.tid, cVar.tid) && Intrinsics.e(this.token, cVar.token);
    }

    public final int hashCode() {
        return this.token.hashCode() + w.b(this.userId.hashCode() * 31, 31, this.tid);
    }

    public final String toString() {
        String str = this.userId;
        String str2 = this.tid;
        return l.v(w.w("SignInWithTidRequest(userId=", str, ", tid=", str2, ", token="), this.token, ")");
    }

    public c() {
        this("", "", "");
    }
}
