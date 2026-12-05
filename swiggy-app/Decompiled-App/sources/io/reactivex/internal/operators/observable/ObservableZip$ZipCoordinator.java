package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
final class ObservableZip$ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.disposables.b {
    private static final long serialVersionUID = 2983708048395377667L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86700a;
    public final io.reactivex.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y[] f86701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f86702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86703e;

    public ObservableZip$ZipCoordinator(io.reactivex.n nVar, io.reactivex.functions.c cVar, int i2) {
        this.f86700a = nVar;
        this.b = cVar;
        this.f86701c = new y[i2];
        this.f86702d = new Object[i2];
    }

    public final void a() {
        y[] yVarArr = this.f86701c;
        for (y yVar : yVarArr) {
            yVar.b.clear();
        }
        for (y yVar2 : yVarArr) {
            DisposableHelper.dispose(yVar2.f86742e);
        }
    }

    public final void b() {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        y[] yVarArr = this.f86701c;
        io.reactivex.n nVar = this.f86700a;
        Object[] objArr = this.f86702d;
        int iAddAndGet = 1;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            for (y yVar : yVarArr) {
                if (objArr[i3] == null) {
                    boolean z = yVar.f86740c;
                    Object objPoll = yVar.b.poll();
                    boolean z2 = objPoll == null;
                    if (this.f86703e) {
                        a();
                        return;
                    }
                    if (z) {
                        Throwable th2 = yVar.f86741d;
                        if (th2 != null) {
                            this.f86703e = true;
                            a();
                            nVar.onError(th2);
                            return;
                        } else if (z2) {
                            this.f86703e = true;
                            a();
                            nVar.onComplete();
                            return;
                        }
                    }
                    if (z2) {
                        i2++;
                    } else {
                        objArr[i3] = objPoll;
                    }
                } else if (yVar.f86740c && (th = yVar.f86741d) != null) {
                    this.f86703e = true;
                    a();
                    nVar.onError(th);
                    return;
                }
                i3++;
            }
            if (i2 != 0) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objApply = this.b.apply(objArr.clone());
                    io.reactivex.internal.functions.d.b(objApply, "The zipper returned a null value");
                    nVar.onNext(objApply);
                    Arrays.fill(objArr, (Object) null);
                } catch (Throwable th3) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th3);
                    a();
                    nVar.onError(th3);
                    return;
                }
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86703e) {
            return;
        }
        this.f86703e = true;
        for (y yVar : this.f86701c) {
            DisposableHelper.dispose(yVar.f86742e);
        }
        if (getAndIncrement() == 0) {
            for (y yVar2 : this.f86701c) {
                yVar2.b.clear();
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86703e;
    }
}
