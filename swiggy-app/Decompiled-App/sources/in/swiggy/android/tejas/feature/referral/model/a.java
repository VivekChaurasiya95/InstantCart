package in.swiggy.android.tejas.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/a;", "", "", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "cta", "getCta", "segment", "getSegment", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("cta")
    @NotNull
    private final String cta;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    @NotNull
    private final String mobile;

    @SerializedName("segment")
    @NotNull
    private final String segment;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.mobile, aVar.mobile) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.segment, aVar.segment);
    }

    public final int hashCode() {
        return this.segment.hashCode() + w.b(this.mobile.hashCode() * 31, 31, this.cta);
    }

    public final String toString() {
        String str = this.mobile;
        String str2 = this.cta;
        return androidx.camera.camera2.internal.l.v(w.w("ContactList(mobile=", str, ", cta=", str2, ", segment="), this.segment, ")");
    }
}
