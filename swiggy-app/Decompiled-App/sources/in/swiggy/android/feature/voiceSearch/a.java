package in.swiggy.android.feature.voiceSearch;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/feature/voiceSearch/a;", "", "", "a", "Ljava/lang/String;", "getTrackingId", "()Ljava/lang/String;", "trackingId", "b", "getQuery", "query", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("trackingId")
    @NotNull
    private final String trackingId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("query")
    @NotNull
    private final String query;

    public a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.trackingId = str;
        this.query = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.trackingId, aVar.trackingId) && Intrinsics.e(this.query, aVar.query);
    }

    public final int hashCode() {
        return this.query.hashCode() + (this.trackingId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("VoiceContextData(trackingId=", this.trackingId, ", query=", this.query, ")");
    }
}
