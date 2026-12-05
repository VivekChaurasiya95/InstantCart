package in.swiggy.android.nudgeFramework.network.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/nudgeFramework/network/models/a;", "", "", "a", "Ljava/lang/String;", "getNudgeId", "()Ljava/lang/String;", "nudgeId", "b", "getIntent", "intent", "c", "getTenant", "tenant", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getUserCta", "userCta", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nudge_id")
    @NotNull
    private final String nudgeId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("intent")
    @NotNull
    private final String intent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("tenant")
    @NotNull
    private final String tenant;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_cta")
    @NotNull
    private final String userCta;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.nudgeId, aVar.nudgeId) && Intrinsics.e(this.intent, aVar.intent) && Intrinsics.e(this.tenant, aVar.tenant) && Intrinsics.e(this.userCta, aVar.userCta);
    }

    public final int hashCode() {
        return this.userCta.hashCode() + w.b(w.b(this.nudgeId.hashCode() * 31, 31, this.intent), 31, this.tenant);
    }

    public final String toString() {
        String str = this.nudgeId;
        String str2 = this.intent;
        return l.w(w.w("AcknowledgeApiRequest(nudgeId=", str, ", intent=", str2, ", tenant="), this.tenant, ", userCta=", this.userCta, ")");
    }
}
