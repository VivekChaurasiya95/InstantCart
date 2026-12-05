package in.swiggy.android.commons.exceptions;

import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/commons/exceptions/SwiggyExpiredTokenException;", "Lin/swiggy/android/commons/exceptions/SwiggySealedException;", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SwiggyExpiredTokenException extends SwiggySealedException {
    public final String b;

    public SwiggyExpiredTokenException(String str) {
        super(str);
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SwiggyExpiredTokenException) && Intrinsics.e(this.b, ((SwiggyExpiredTokenException) obj).b);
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
        return w.D("SwiggyExpiredTokenException(message=", this.b, ")");
    }
}
