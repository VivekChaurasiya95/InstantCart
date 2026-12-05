package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 extends i1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f87774f = AtomicIntegerFieldUpdater.newUpdater(f1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f87775e;

    public f1(Function1 function1) {
        this.f87775e = function1;
    }

    @Override // kotlinx.coroutines.i1
    public final boolean j() {
        return true;
    }

    @Override // kotlinx.coroutines.i1
    public final void k(Throwable th) {
        if (f87774f.compareAndSet(this, 0, 1)) {
            this.f87775e.invoke(th);
        }
    }
}
