package androidx.compose.ui.text.font;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f8444c = new n(kotlinx.coroutines.a0.f87708a, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.applinks.c f8445a;
    public final androidx.concurrent.futures.q b;

    public o(com.facebook.applinks.c cVar) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        this.f8445a = cVar;
        CoroutineContext coroutineContextPlus = f8444c.plus(androidx.compose.ui.text.platform.i.f8592a).plus(emptyCoroutineContext);
        emptyCoroutineContext.getClass();
        this.b = kotlinx.coroutines.n.a(coroutineContextPlus.plus(new w1(null)));
    }
}
