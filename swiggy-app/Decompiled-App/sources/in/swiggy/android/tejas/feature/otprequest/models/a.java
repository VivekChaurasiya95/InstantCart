package in.swiggy.android.tejas.feature.otprequest.models;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/otprequest/models/a;", "", "", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    @NotNull
    private final String mobile;

    public a(String str) {
        str.getClass();
        this.mobile = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.mobile, ((a) obj).mobile);
    }

    public final int hashCode() {
        return this.mobile.hashCode();
    }

    public final String toString() {
        return w.D("RequestOtpData(mobile=", this.mobile, ")");
    }
}
