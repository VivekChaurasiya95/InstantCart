package io.reactivex.internal.disposables;

import com.facebook.appevents.j;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class CancellableDisposable extends AtomicReference<in.swiggy.swiggylytics.core.jobs.a> implements io.reactivex.disposables.b {
    private static final long serialVersionUID = 5718521705281392066L;

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        in.swiggy.swiggylytics.core.jobs.a andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.f85572a.removeObserver(andSet.b);
        } catch (Exception e2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(e2);
            j.G(e2);
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == null;
    }
}
