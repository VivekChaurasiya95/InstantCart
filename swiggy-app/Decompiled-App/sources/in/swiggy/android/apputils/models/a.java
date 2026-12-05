package in.swiggy.android.apputils.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/apputils/models/a;", "", "Lin/swiggy/android/apputils/models/ExplicitSignalConfigDetails;", "a", "Lin/swiggy/android/apputils/models/ExplicitSignalConfigDetails;", "b", "()Lin/swiggy/android/apputils/models/ExplicitSignalConfigDetails;", "hiddenCard", "feedbackReceived", "Lin/swiggy/android/apputils/models/h;", "c", "Lin/swiggy/android/apputils/models/h;", "()Lin/swiggy/android/apputils/models/h;", "tooltipData", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("hiddenCard")
    private final ExplicitSignalConfigDetails hiddenCard;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("feedbackReceived")
    private final ExplicitSignalConfigDetails feedbackReceived;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("tooltipInfo")
    private final h tooltipData;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ExplicitSignalConfigDetails getFeedbackReceived() {
        return this.feedbackReceived;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ExplicitSignalConfigDetails getHiddenCard() {
        return this.hiddenCard;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final h getTooltipData() {
        return this.tooltipData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.hiddenCard, aVar.hiddenCard) && Intrinsics.e(this.feedbackReceived, aVar.feedbackReceived) && Intrinsics.e(this.tooltipData, aVar.tooltipData);
    }

    public final int hashCode() {
        ExplicitSignalConfigDetails explicitSignalConfigDetails = this.hiddenCard;
        int iHashCode = (explicitSignalConfigDetails == null ? 0 : explicitSignalConfigDetails.hashCode()) * 31;
        ExplicitSignalConfigDetails explicitSignalConfigDetails2 = this.feedbackReceived;
        int iHashCode2 = (iHashCode + (explicitSignalConfigDetails2 == null ? 0 : explicitSignalConfigDetails2.hashCode())) * 31;
        h hVar = this.tooltipData;
        return iHashCode2 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        return "ExplicitSignalConfig(hiddenCard=" + this.hiddenCard + ", feedbackReceived=" + this.feedbackReceived + ", tooltipData=" + this.tooltipData + ")";
    }
}
