package in.swiggy.android.commons.exceptions;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commons/exceptions/HttpConnectionErrorException;", "Lin/swiggy/android/commons/exceptions/SwiggySealedException;", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HttpConnectionErrorException extends SwiggySealedException {
    public final int b;

    public HttpConnectionErrorException(int i2) {
        super(null);
        this.b = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HttpConnectionErrorException) && this.b == ((HttpConnectionErrorException) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return l.j(this.b, "HttpConnectionErrorException(errorCode=", ")");
    }
}
