package in.swiggy.android.tejas.oldapi.models.menustory;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/menustory/c;", "", "", "depthStoryText", "Ljava/lang/String;", "getDepthStoryText", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "termAndConditionText", "getTermAndConditionText", "swipeText", "getSwipeText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("depthOfStory")
    @NotNull
    private final String depthStoryText;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description;

    @SerializedName("swipeText")
    @NotNull
    private final String swipeText;

    @SerializedName("termsAndConditionsText")
    @NotNull
    private final String termAndConditionText;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.depthStoryText, cVar.depthStoryText) && Intrinsics.e(this.description, cVar.description) && Intrinsics.e(this.termAndConditionText, cVar.termAndConditionText) && Intrinsics.e(this.swipeText, cVar.swipeText);
    }

    public final int hashCode() {
        return this.swipeText.hashCode() + w.b(w.b(this.depthStoryText.hashCode() * 31, 31, this.description), 31, this.termAndConditionText);
    }

    public final String toString() {
        String str = this.depthStoryText;
        String str2 = this.description;
        return l.w(w.w("StoryStartCardData(depthStoryText=", str, ", description=", str2, ", termAndConditionText="), this.termAndConditionText, ", swipeText=", this.swipeText, ")");
    }
}
