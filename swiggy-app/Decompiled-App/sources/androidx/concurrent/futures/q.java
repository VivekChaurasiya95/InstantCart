package androidx.concurrent.futures;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8886a = 0;
    public final CoroutineContext b;

    public q() {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.b = kotlinx.coroutines.internal.m.f88127a;
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        switch (this.f8886a) {
            case 0:
                return (kotlinx.coroutines.android.d) this.b;
            default:
                return this.b;
        }
    }

    public String toString() {
        switch (this.f8886a) {
            case 1:
                return "CoroutineScope(coroutineContext=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public q(CoroutineContext coroutineContext) {
        this.b = coroutineContext;
    }
}
