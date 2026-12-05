package in.swiggy.android.mvvm.home.services;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/mvvm/home/services/a;", "", "", "a", "Z", "b", "()Z", "enabled", "", "J", "()J", "closeThreshold", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "message", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled")
    private final boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("closeThreshold")
    private final long closeThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("message")
    @NotNull
    private final String message;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCloseThreshold() {
        return this.closeThreshold;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.enabled == aVar.enabled && this.closeThreshold == aVar.closeThreshold && Intrinsics.e(this.message, aVar.message);
    }

    public final int hashCode() {
        return this.message.hashCode() + androidx.camera.camera2.internal.l.c(Boolean.hashCode(this.enabled) * 31, 31, this.closeThreshold);
    }

    public final String toString() {
        boolean z = this.enabled;
        long j2 = this.closeThreshold;
        String str = this.message;
        StringBuilder sb = new StringBuilder("AppCloseConfig(enabled=");
        sb.append(z);
        sb.append(", closeThreshold=");
        sb.append(j2);
        return w.p(sb, ", message=", str, ")");
    }
}
