package in.swiggy.swiggylytics.core.models.config;

import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/models/config/NetworkConfig;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NetworkConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85647a;

    public NetworkConfig(String str) {
        this.f85647a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NetworkConfig) && this.f85647a.equals(((NetworkConfig) obj).f85647a);
    }

    public final int hashCode() {
        return this.f85647a.hashCode();
    }

    public final String toString() {
        return w.D("NetworkConfig(host=", this.f85647a, ")");
    }
}
