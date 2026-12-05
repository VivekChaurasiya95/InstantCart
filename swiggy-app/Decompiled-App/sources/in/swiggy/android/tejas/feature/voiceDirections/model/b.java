package in.swiggy.android.tejas.feature.voiceDirections.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/voiceDirections/model/b;", "", "", "downloadType", "Ljava/lang/String;", "getDownloadType", "()Ljava/lang/String;", "setDownloadType", "(Ljava/lang/String;)V", "s3Uri", "getS3Uri", "setS3Uri", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("download_type")
    @NotNull
    private String downloadType;

    @SerializedName("s3_uri")
    private String s3Uri;

    public /* synthetic */ b(String str, int i2) {
        this("voice-directions", (i2 & 2) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.downloadType, bVar.downloadType) && Intrinsics.e(this.s3Uri, bVar.s3Uri);
    }

    public final int hashCode() {
        int iHashCode = this.downloadType.hashCode() * 31;
        String str = this.s3Uri;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.q("GetS3FileDownloadRequestData(downloadType=", this.downloadType, ", s3Uri=", this.s3Uri, ")");
    }

    public b() {
        this((String) null, 3);
    }

    public b(String str, String str2) {
        this.downloadType = str;
        this.s3Uri = str2;
    }
}
