package io.reactivex;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t<T> {
    public static io.reactivex.internal.operators.maybe.e b(Object obj) {
        io.reactivex.internal.functions.d.b(obj, "item is null");
        return new io.reactivex.internal.operators.maybe.e(obj, 6);
    }

    public final Object a() {
        io.reactivex.internal.observers.b bVar = new io.reactivex.internal.observers.b();
        c(bVar);
        return bVar.a();
    }

    public final void c(u uVar) {
        io.reactivex.internal.functions.d.b(uVar, "observer is null");
        try {
            d(uVar);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void d(u uVar);

    public final io.reactivex.internal.operators.single.d e(s sVar) {
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new io.reactivex.internal.operators.single.d(this, sVar, 1);
    }
}
