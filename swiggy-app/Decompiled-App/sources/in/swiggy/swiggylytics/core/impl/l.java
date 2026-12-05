package in.swiggy.swiggylytics.core.impl;

import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import in.swiggy.swiggylytics.core.utils.DailyEventCountStore;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements io.reactivex.functions.b, DailyEventCountStore.EnabledProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85546a;
    public final /* synthetic */ SwiggylyticsCore b;

    public /* synthetic */ l(SwiggylyticsCore swiggylyticsCore, int i2) {
        this.f85546a = i2;
        this.b = swiggylyticsCore;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f85546a;
        int i3 = 17;
        final SwiggylyticsCore swiggylyticsCore = this.b;
        switch (i2) {
            case 0:
                final Batch batch = (Batch) obj;
                swiggylyticsCore.f85503c.d(true);
                swiggylyticsCore.b.d("SwiggylyticsCore", "noPendingInNonRealTimeDispatch called");
                if (batch.b() && batch.b) {
                    swiggylyticsCore.f85505e.getClass();
                    io.reactivex.j.fromCallable(new androidx.work.impl.utils.g(batch, i3)).subscribeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.SwiggylyticsCore.2

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ Batch f85515a;

                        public AnonymousClass2() {
                            batch = batch;
                        }

                        @Override // io.reactivex.n
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.n
                        public final void onError(Throwable th) {
                        }

                        @Override // io.reactivex.n
                        public final void onNext(Object obj2) {
                            SwiggylyticsCore.this.c(batch);
                        }

                        @Override // io.reactivex.n
                        public final void onSubscribe(io.reactivex.disposables.b bVar) {
                        }
                    });
                } else {
                    swiggylyticsCore.c(batch);
                }
                break;
            case 1:
                final Batch batch2 = (Batch) obj;
                swiggylyticsCore.f85503c.a(true);
                swiggylyticsCore.b.d("SwiggylyticsCore", "noPendingInNonConfigDispatch called");
                if (batch2.b() && batch2.b) {
                    swiggylyticsCore.f85506f.getClass();
                    io.reactivex.j.fromCallable(new o(batch2, 2)).subscribeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.SwiggylyticsCore.3

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ Batch f85516a;

                        public AnonymousClass3() {
                            batch = batch2;
                        }

                        @Override // io.reactivex.n
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.n
                        public final void onError(Throwable th) {
                        }

                        @Override // io.reactivex.n
                        public final void onNext(Object obj2) {
                            SwiggylyticsCore.this.b(batch);
                        }

                        @Override // io.reactivex.n
                        public final void onSubscribe(io.reactivex.disposables.b bVar) {
                        }
                    });
                } else {
                    swiggylyticsCore.b(batch2);
                }
                break;
            case 2:
                final Batch batch3 = (Batch) obj;
                swiggylyticsCore.f85503c.c(true);
                swiggylyticsCore.b.d("SwiggylyticsCore", "noPendingInRealTimeDispatch called");
                if (batch3.b() && batch3.b) {
                    swiggylyticsCore.f85505e.getClass();
                    io.reactivex.j.fromCallable(new androidx.work.impl.utils.g(batch3, i3)).subscribeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.SwiggylyticsCore.1

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ Batch f85514a;

                        public AnonymousClass1() {
                            batch = batch3;
                        }

                        @Override // io.reactivex.n
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.n
                        public final void onError(Throwable th) {
                        }

                        @Override // io.reactivex.n
                        public final void onNext(Object obj2) {
                            SwiggylyticsCore.this.d(batch);
                        }

                        @Override // io.reactivex.n
                        public final void onSubscribe(io.reactivex.disposables.b bVar) {
                        }
                    });
                } else {
                    swiggylyticsCore.d(batch3);
                }
                break;
            case 3:
                swiggylyticsCore.b.e("SwiggylyticsCore", "Failed DB event metadata snapshot subscribe: " + ((Throwable) obj).getMessage());
                break;
            case 4:
                swiggylyticsCore.w();
                break;
            case 5:
                Throwable th = (Throwable) obj;
                swiggylyticsCore.f85512l.set(false);
                ILogger iLogger = swiggylyticsCore.b;
                iLogger.e("SwiggylyticsCore", "Failed startup DB snapshot subscribe: " + th.getMessage());
                iLogger.b(th);
                break;
            case 6:
                swiggylyticsCore.f85503c.f(((Batch) obj).f85615a);
                break;
            case 7:
                swiggylyticsCore.f85503c.f(((Batch) obj).f85615a);
                break;
            case 8:
                swiggylyticsCore.f85503c.f(((Batch) obj).f85615a);
                break;
            case 9:
                Throwable th2 = (Throwable) obj;
                ILogger iLogger2 = swiggylyticsCore.b;
                iLogger2.e("SwiggylyticsCore", "Failed non-config foreground removeExtra: " + th2.getMessage());
                iLogger2.b(th2);
                swiggylyticsCore.w();
                break;
            case 10:
                swiggylyticsCore.w();
                break;
            default:
                Throwable th3 = (Throwable) obj;
                ILogger iLogger3 = swiggylyticsCore.b;
                iLogger3.e("SwiggylyticsCore", "Failed foreground removeExtra instrumentation: " + th3.getMessage());
                iLogger3.b(th3);
                swiggylyticsCore.w();
                break;
        }
    }
}
