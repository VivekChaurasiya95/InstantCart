package io.reactivex.schedulers;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86922a;

    public /* synthetic */ b(int i2) {
        this.f86922a = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f86922a) {
            case 0:
                return a.f86921a;
            case 1:
                return c.f86923a;
            case 2:
                return d.f86924a;
            default:
                return e.f86925a;
        }
    }
}
