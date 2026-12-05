package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/a0;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "", "showTimer", "Z", "b", "()Z", "", "endTimestamp", "Ljava/lang/Long;", "a", "()Ljava/lang/Long;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a0 {

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text = null;

    @SerializedName("showTimer")
    private final boolean showTimer = false;

    @SerializedName("endTimestamp")
    private final Long endTimestamp = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getShowTimer() {
        return this.showTimer;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.text, a0Var.text) && this.showTimer == a0Var.showTimer && Intrinsics.e(this.endTimestamp, a0Var.endTimestamp);
    }

    public final int hashCode() {
        String str = this.text;
        int iC = defpackage.w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.showTimer);
        Long l2 = this.endTimestamp;
        return iC + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        boolean z = this.showTimer;
        Long l2 = this.endTimestamp;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MroCartCroutonData(text=", str, ", showTimer=", z, ", endTimestamp=");
        sbR.append(l2);
        sbR.append(")");
        return sbR.toString();
    }
}
