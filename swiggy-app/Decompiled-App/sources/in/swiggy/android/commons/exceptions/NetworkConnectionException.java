package in.swiggy.android.commons.exceptions;

import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commons/exceptions/NetworkConnectionException;", "Lin/swiggy/android/commons/exceptions/SwiggySealedException;", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NetworkConnectionException extends SwiggySealedException {
    public final String b;

    public NetworkConnectionException() {
        super("Network NOT available");
        this.b = "Network NOT available";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NetworkConnectionException) && Intrinsics.e(this.b, ((NetworkConnectionException) obj).b);
    }

    @Override // in.swiggy.android.commons.exceptions.SwiggySealedException, java.lang.Throwable
    /* JADX INFO: renamed from: getMessage */
    public final String getF31876a() {
        return this.b;
    }

    public final int hashCode() {
        String str = this.b;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return w.D("NetworkConnectionException(message=", this.b, ")");
    }
}
