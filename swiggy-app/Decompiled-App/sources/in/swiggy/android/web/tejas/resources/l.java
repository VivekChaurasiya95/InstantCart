package in.swiggy.android.web.tejas.resources;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lin/swiggy/android/web/tejas/resources/l;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "contentLink", "b", "getSha256Hash", "sha256Hash", "web"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("contentLink")
    @NotNull
    private final String contentLink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("sha256_hash")
    @NotNull
    private final String sha256Hash;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContentLink() {
        return this.contentLink;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSha256Hash() {
        return this.sha256Hash;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.contentLink, lVar.contentLink) && Intrinsics.e(this.sha256Hash, lVar.sha256Hash);
    }

    public final int hashCode() {
        return this.sha256Hash.hashCode() + (this.contentLink.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("WebAsset(contentLink=", this.contentLink, ", sha256Hash=", this.sha256Hash, ")");
    }
}
