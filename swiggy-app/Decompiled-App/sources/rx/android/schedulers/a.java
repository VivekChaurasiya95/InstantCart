package rx.android.schedulers;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static final AtomicReference b = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f90966a;

    public a() {
        AtomicReference atomicReference = rx.android.plugins.a.b.f90964a;
        if (atomicReference.get() == null) {
            while (!atomicReference.compareAndSet(null, rx.android.plugins.b.f90965a) && atomicReference.get() == null) {
            }
        }
        ((rx.android.plugins.b) atomicReference.get()).getClass();
        this.f90966a = new d(Looper.getMainLooper());
    }

    public static d a() {
        a aVar;
        loop0: while (true) {
            AtomicReference atomicReference = b;
            aVar = (a) atomicReference.get();
            if (aVar != null) {
                break;
            }
            aVar = new a();
            do {
                if (atomicReference.compareAndSet(null, aVar)) {
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        return aVar.f90966a;
    }
}
