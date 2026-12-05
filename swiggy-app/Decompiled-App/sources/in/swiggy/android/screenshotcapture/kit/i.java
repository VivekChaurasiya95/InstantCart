package in.swiggy.android.screenshotcapture.kit;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/screenshotcapture/kit/i;", "", "", "a", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "", "b", "I", "getCount", "()I", "count", "screenshot-capture-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("content_type")
    @NotNull
    private final String contentType = "CONTENT_TYPE_IMAGE_WEBP";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("count")
    private final int count;

    public i(int i2) {
        this.count = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.contentType, iVar.contentType) && this.count == iVar.count;
    }

    public final int hashCode() {
        return Integer.hashCode(this.count) + (this.contentType.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.count, "GetScreenshotUploadUrlsRequest(contentType=", this.contentType, ", count=", ")");
    }
}
