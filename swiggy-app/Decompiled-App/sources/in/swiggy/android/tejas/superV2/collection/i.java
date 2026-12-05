package in.swiggy.android.tejas.superV2.collection;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/superV2/collection/i;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "usageSubText", "getUsageSubText", "", "isColoredSubText", "Z", "()Z", "textIconRequired", "Ljava/lang/Boolean;", "getTextIconRequired", "()Ljava/lang/Boolean;", "tag", "getTag", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("is_colored_subtext")
    private final boolean isColoredSubText;

    @SerializedName("tag")
    private final String tag;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    @SerializedName("text_icon_required")
    private final Boolean textIconRequired;

    @SerializedName("sub_text")
    private final String usageSubText;

    public i(Boolean bool, String str, String str2, String str3, boolean z) {
        this.text = str;
        this.usageSubText = str2;
        this.isColoredSubText = z;
        this.textIconRequired = bool;
        this.tag = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.text, iVar.text) && Intrinsics.e(this.usageSubText, iVar.usageSubText) && this.isColoredSubText == iVar.isColoredSubText && Intrinsics.e(this.textIconRequired, iVar.textIconRequired) && Intrinsics.e(this.tag, iVar.tag);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.usageSubText;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isColoredSubText);
        Boolean bool = this.textIconRequired;
        int iHashCode2 = (iC + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.tag;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.usageSubText;
        boolean z = this.isColoredSubText;
        Boolean bool = this.textIconRequired;
        String str3 = this.tag;
        StringBuilder sbW = w.w("SuperV2MastHeadUsage(text=", str, ", usageSubText=", str2, ", isColoredSubText=");
        sbW.append(z);
        sbW.append(", textIconRequired=");
        sbW.append(bool);
        sbW.append(", tag=");
        return l.v(sbW, str3, ")");
    }

    public i() {
        this(null, null, null, null, false);
    }
}
