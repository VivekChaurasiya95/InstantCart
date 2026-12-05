package in.swiggy.android.apputils.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lin/swiggy/android/apputils/models/b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "collectionId", "b", "tooltipText", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("collectionId")
    private final String collectionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("tooltipText")
    private final String tooltipText;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTooltipText() {
        return this.tooltipText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.collectionId, bVar.collectionId) && Intrinsics.e(this.tooltipText, bVar.tooltipText);
    }

    public final int hashCode() {
        String str = this.collectionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tooltipText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("InSessionConfig(collectionId=", this.collectionId, ", tooltipText=", this.tooltipText, ")");
    }
}
