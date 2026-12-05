package in.swiggy.android.commons.exceptions;

import androidx.camera.camera2.internal.l;
import java.net.UnknownHostException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commons/exceptions/SwiggyUnknownHostException;", "Ljava/net/UnknownHostException;", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SwiggyUnknownHostException extends UnknownHostException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31877a;

    public SwiggyUnknownHostException(int i2) {
        super(l.i(i2, "SwiggyUnknownHostException : "));
        this.f31877a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SwiggyUnknownHostException) && this.f31877a == ((SwiggyUnknownHostException) obj).f31877a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31877a);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return l.j(this.f31877a, "SwiggyUnknownHostException(code=", ")");
    }
}
