package in.swiggy.android.feature.diagnostics.filestorage;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u0004\u0010\u000b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/feature/diagnostics/filestorage/c;", "", "", "", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "emailIds", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "subject", Constants.SessionReplay.OFFLINE_KEY_BODY, in.juspay.airborne.ota.Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("emailIds")
    @NotNull
    private final List<String> emailIds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("subject")
    @NotNull
    private final String subject;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_BODY)
    @NotNull
    private final String body;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getEmailIds() {
        return this.emailIds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.emailIds, cVar.emailIds) && Intrinsics.e(this.subject, cVar.subject) && Intrinsics.e(this.body, cVar.body);
    }

    public final int hashCode() {
        return this.body.hashCode() + w.b(this.emailIds.hashCode() * 31, 31, this.subject);
    }

    public final String toString() {
        List<String> list = this.emailIds;
        String str = this.subject;
        return l.v(com.google.android.gms.internal.ads.a.k("FileStorageEmailDao(emailIds=", ", subject=", str, list, ", body="), this.body, ")");
    }
}
