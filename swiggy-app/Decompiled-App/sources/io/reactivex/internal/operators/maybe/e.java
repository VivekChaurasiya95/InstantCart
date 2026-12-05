package io.reactivex.internal.operators.maybe;

import io.reactivex.g;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.observable.p;
import io.reactivex.j;
import io.reactivex.t;
import io.reactivex.u;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86666a;
    public final Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f86666a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.t
    public final void d(u uVar) {
        int i2 = this.f86666a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((g) obj).a(new d(uVar, 0));
                break;
            case 1:
                ((j) obj).subscribe(new p(uVar, 1));
                break;
            case 2:
                try {
                    ((t) ((com.airbnb.lottie.e) obj).call()).c(uVar);
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    EmptyDisposable.error(th, uVar);
                    return;
                }
                break;
            case 3:
                try {
                    th = (Throwable) ((androidx.loader.content.b) obj).b;
                } catch (Throwable th2) {
                    th = th2;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                }
                EmptyDisposable.error(th, uVar);
                break;
            case 4:
                io.reactivex.disposables.b bVarC = io.reactivex.disposables.c.c(io.reactivex.internal.functions.c.b);
                uVar.onSubscribe(bVarC);
                if (!bVarC.isDisposed()) {
                    try {
                        Object objCall = ((Callable) obj).call();
                        io.reactivex.internal.functions.d.b(objCall, "The callable returned a null value");
                        if (!bVarC.isDisposed()) {
                            uVar.onSuccess(objCall);
                        }
                        break;
                    } catch (Throwable th3) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th3);
                        if (bVarC.isDisposed()) {
                            com.facebook.appevents.j.G(th3);
                            return;
                        } else {
                            uVar.onError(th3);
                            return;
                        }
                    }
                }
                break;
            case 5:
                ((kotlinx.coroutines.reactive.b) obj).a(new io.reactivex.internal.operators.single.c(uVar));
                break;
            default:
                uVar.onSubscribe(EmptyDisposable.INSTANCE);
                uVar.onSuccess(obj);
                break;
        }
    }
}
