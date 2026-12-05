package in.swiggy.android.track.v4.network;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/track/v4/network/TrackDlmUpdateRequest;", "", "orderId", "", "issueType", "ctaSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getIssueType", "getCtaSelected", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrackDlmUpdateRequest {
    public static final int $stable = 0;

    @SerializedName("cta_selected")
    @NotNull
    private final String ctaSelected;

    @SerializedName("issue_type")
    @NotNull
    private final String issueType;

    @SerializedName("order_id")
    @NotNull
    private final String orderId;

    public TrackDlmUpdateRequest(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.orderId = str;
        this.issueType = str2;
        this.ctaSelected = str3;
    }

    public static /* synthetic */ TrackDlmUpdateRequest copy$default(TrackDlmUpdateRequest trackDlmUpdateRequest, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = trackDlmUpdateRequest.orderId;
        }
        if ((i2 & 2) != 0) {
            str2 = trackDlmUpdateRequest.issueType;
        }
        if ((i2 & 4) != 0) {
            str3 = trackDlmUpdateRequest.ctaSelected;
        }
        return trackDlmUpdateRequest.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIssueType() {
        return this.issueType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaSelected() {
        return this.ctaSelected;
    }

    @NotNull
    public final TrackDlmUpdateRequest copy(@NotNull String orderId, @NotNull String issueType, @NotNull String ctaSelected) {
        orderId.getClass();
        issueType.getClass();
        ctaSelected.getClass();
        return new TrackDlmUpdateRequest(orderId, issueType, ctaSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackDlmUpdateRequest)) {
            return false;
        }
        TrackDlmUpdateRequest trackDlmUpdateRequest = (TrackDlmUpdateRequest) other;
        return Intrinsics.e(this.orderId, trackDlmUpdateRequest.orderId) && Intrinsics.e(this.issueType, trackDlmUpdateRequest.issueType) && Intrinsics.e(this.ctaSelected, trackDlmUpdateRequest.ctaSelected);
    }

    @NotNull
    public final String getCtaSelected() {
        return this.ctaSelected;
    }

    @NotNull
    public final String getIssueType() {
        return this.issueType;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public int hashCode() {
        return this.ctaSelected.hashCode() + w.b(this.orderId.hashCode() * 31, 31, this.issueType);
    }

    @NotNull
    public String toString() {
        String str = this.orderId;
        String str2 = this.issueType;
        return l.v(w.w("TrackDlmUpdateRequest(orderId=", str, ", issueType=", str2, ", ctaSelected="), this.ctaSelected, ")");
    }
}
