package kotlinx.coroutines.internal;

import androidx.compose.foundation.text.h2;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.x1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88136a = new com.google.android.play.core.appupdate.internal.l("NO_THREAD_ELEMENTS", 2);
    public static final h2 b = new h2(12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h2 f88137c = new h2(13);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h2 f88138d = new h2(14);

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == f88136a) {
            return;
        }
        if (obj instanceof y) {
            ((y) obj).b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, f88137c);
        objFold.getClass();
        ((x1) objFold).H(obj);
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, b);
        objFold.getClass();
        return objFold;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return f88136a;
        }
        return obj instanceof Integer ? coroutineContext.fold(new y(((Number) obj).intValue(), coroutineContext), f88138d) : ((x1) obj).S();
    }
}
