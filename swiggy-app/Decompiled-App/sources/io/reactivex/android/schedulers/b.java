package io.reactivex.android.schedulers;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f86427a;

    static {
        try {
            e eVar = a.f86426a;
            if (eVar == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            f86427a = eVar;
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.X(th);
            throw null;
        }
    }

    public static e a() {
        e eVar = f86427a;
        if (eVar != null) {
            return eVar;
        }
        com.google.gson.internal.c.s("scheduler == null");
        return null;
    }
}
