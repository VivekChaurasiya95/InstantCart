package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends io.reactivex.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterable f86743a;
    public final io.reactivex.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86744c;

    public z(Iterable iterable, io.reactivex.functions.c cVar, int i2) {
        this.f86743a = iterable;
        this.b = cVar;
        this.f86744c = i2;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        io.reactivex.m[] mVarArr = new io.reactivex.j[8];
        int i2 = 0;
        for (io.reactivex.m mVar : this.f86743a) {
            if (i2 == mVarArr.length) {
                io.reactivex.m[] mVarArr2 = new io.reactivex.m[(i2 >> 2) + i2];
                System.arraycopy(mVarArr, 0, mVarArr2, 0, i2);
                mVarArr = mVarArr2;
            }
            mVarArr[i2] = mVar;
            i2++;
        }
        if (i2 == 0) {
            EmptyDisposable.complete(nVar);
            return;
        }
        ObservableZip$ZipCoordinator observableZip$ZipCoordinator = new ObservableZip$ZipCoordinator(nVar, this.b, i2);
        int i3 = this.f86744c;
        y[] yVarArr = observableZip$ZipCoordinator.f86701c;
        int length = yVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            yVarArr[i4] = new y(observableZip$ZipCoordinator, i3);
        }
        observableZip$ZipCoordinator.lazySet(0);
        observableZip$ZipCoordinator.f86700a.onSubscribe(observableZip$ZipCoordinator);
        for (int i5 = 0; i5 < length && !observableZip$ZipCoordinator.f86703e; i5++) {
            mVarArr[i5].subscribe(yVarArr[i5]);
        }
    }
}
