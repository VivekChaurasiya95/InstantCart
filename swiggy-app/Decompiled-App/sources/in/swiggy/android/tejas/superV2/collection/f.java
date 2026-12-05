package in.swiggy.android.tejas.superV2.collection;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/superV2/collection/f;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "", "isIconRequired", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("is_icon_required")
    private final Boolean isIconRequired;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    public f(String str, Boolean bool) {
        this.text = str;
        this.isIconRequired = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.text, fVar.text) && Intrinsics.e(this.isIconRequired, fVar.isIconRequired);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isIconRequired;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "SuperV2MastHeadCopy(text=" + this.text + ", isIconRequired=" + this.isIconRequired + ")";
    }

    public f() {
        this(null, null);
    }
}
