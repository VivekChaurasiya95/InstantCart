package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.error.r;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends in.swiggy.android.tejas.coroutineUtils.c {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        in.swiggy.android.tejas.g gVar;
        Throwable th = (Throwable) obj;
        th.getClass();
        if (th instanceof SwiggyExpiredTokenException) {
            gVar = new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) th).b), null, null, 30);
        } else {
            String message = th.getMessage();
            if (message == null) {
                message = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th);
            }
            gVar = new in.swiggy.android.tejas.g(new r(message, th), null, null, 30);
        }
        return new kotlinx.coroutines.flow.j(gVar, 1);
    }
}
