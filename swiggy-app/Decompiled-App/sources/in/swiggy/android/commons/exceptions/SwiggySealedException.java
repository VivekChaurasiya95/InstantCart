package in.swiggy.android.commons.exceptions;

import java.io.IOException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001\u0082\u0001\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/commons/exceptions/SwiggySealedException;", "Ljava/io/IOException;", "Lin/swiggy/android/commons/exceptions/HttpConnectionErrorException;", "Lin/swiggy/android/commons/exceptions/NetworkConnectionException;", "Lin/swiggy/android/commons/exceptions/SwiggyExpiredTokenException;", "Lin/swiggy/android/commons/exceptions/SwiggyInternalErrorException;", "Lin/swiggy/android/commons/exceptions/SwiggyUnknownHostExceptionV2;", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SwiggySealedException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31876a;

    public SwiggySealedException(String str) {
        super(str);
        this.f31876a = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f31876a;
    }
}
