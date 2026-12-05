package in.swiggy.android.commons.exceptions;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commons/exceptions/SwiggyUnknownHostExceptionV2;", "Lin/swiggy/android/commons/exceptions/SwiggySealedException;", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SwiggyUnknownHostExceptionV2 extends SwiggySealedException {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof SwiggyUnknownHostExceptionV2);
    }

    @Override // in.swiggy.android.commons.exceptions.SwiggySealedException, java.lang.Throwable
    /* JADX INFO: renamed from: getMessage */
    public final String getF31876a() {
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "SwiggyUnknownHostExceptionV2(message=null)";
    }
}
