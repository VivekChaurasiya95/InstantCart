package in.swiggy.android.blpathways.datamodel;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\t\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/blpathways/datamodel/i;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "b", "J", "()J", "autoDismissalTimeInMs", "", "Z", "()Z", "enabled", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "I", "()I", "userViewCapping", "blpathways"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("autoDismissalTimeInMS")
    private final long autoDismissalTimeInMs;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled")
    private final boolean enabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("userViewCapping")
    private final int userViewCapping;

    public i(int i2, long j2, String str, boolean z) {
        str.getClass();
        this.text = str;
        this.autoDismissalTimeInMs = j2;
        this.enabled = z;
        this.userViewCapping = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAutoDismissalTimeInMs() {
        return this.autoDismissalTimeInMs;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getUserViewCapping() {
        return this.userViewCapping;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.text, iVar.text) && this.autoDismissalTimeInMs == iVar.autoDismissalTimeInMs && this.enabled == iVar.enabled && this.userViewCapping == iVar.userViewCapping;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userViewCapping) + w.c(l.c(this.text.hashCode() * 31, 31, this.autoDismissalTimeInMs), 31, this.enabled);
    }

    public final String toString() {
        String str = this.text;
        long j2 = this.autoDismissalTimeInMs;
        boolean z = this.enabled;
        int i2 = this.userViewCapping;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(j2, "FoodPathwaysTooltipInfo(text=", str, ", autoDismissalTimeInMs=");
        sbO.append(", enabled=");
        sbO.append(z);
        sbO.append(", userViewCapping=");
        sbO.append(i2);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ i(int i2) {
        this(0, 4000L, "Based on your preferences.", true);
    }

    public i() {
        this(0);
    }
}
