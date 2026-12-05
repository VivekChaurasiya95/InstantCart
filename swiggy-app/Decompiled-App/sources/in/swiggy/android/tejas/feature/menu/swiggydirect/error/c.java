package in.swiggy.android.tejas.feature.menu.swiggydirect.error;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.e;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.j;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.tejas.coroutineUtils.c {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        Throwable th = (Throwable) obj;
        th.getClass();
        String message = th.getMessage();
        if (message == null) {
            message = j4.l(e.MESSAGE_HTTP_EXCEPTION, th);
        }
        return new j(new in.swiggy.android.tejas.g(new q(message, null, null, null, th, 14), null, null, 30), 1);
    }
}
