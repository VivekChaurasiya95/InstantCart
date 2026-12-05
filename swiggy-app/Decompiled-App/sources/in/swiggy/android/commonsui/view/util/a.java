package in.swiggy.android.commonsui.view.util;

import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Closeable, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f32984a;

    public a(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.f32984a = coroutineContext;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        n.g(this.f32984a, null);
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f32984a;
    }
}
