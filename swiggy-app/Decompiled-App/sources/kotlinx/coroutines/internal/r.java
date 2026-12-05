package kotlinx.coroutines.internal;

import com.newrelic.agent.android.util.Streams;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.s1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r extends c implements s1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88132d = AtomicIntegerFieldUpdater.newUpdater(r.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f88133c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public r(long j2, r rVar, int i2) {
        super(rVar);
        this.f88133c = j2;
        this.cleanedAndPointers$volatile = i2 << 16;
    }

    @Override // kotlinx.coroutines.internal.c
    public final boolean d() {
        return f88132d.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return f88132d.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i2, CoroutineContext coroutineContext);

    public final void i() {
        if (f88132d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f88132d;
            i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, Streams.DEFAULT_BUFFER_SIZE + i2));
        return true;
    }
}
