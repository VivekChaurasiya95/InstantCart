package in.swiggy.android.tejas.im.aisearch;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.home.model.multicreative.LeftToRightLinearGradient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/im/aisearch/a;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "gradient", "Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "getGradient", "()Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text = null;

    @SerializedName("gradient")
    private final LeftToRightLinearGradient gradient = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.gradient, aVar.gradient);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LeftToRightLinearGradient leftToRightLinearGradient = this.gradient;
        return iHashCode + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0);
    }

    public final String toString() {
        return "SearchAnimationText(text=" + this.text + ", gradient=" + this.gradient + ")";
    }
}
