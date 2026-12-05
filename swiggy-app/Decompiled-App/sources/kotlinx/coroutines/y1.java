package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f88293a = new ThreadLocal();

    public static t0 a() {
        ThreadLocal threadLocal = f88293a;
        t0 t0Var = (t0) threadLocal.get();
        if (t0Var != null) {
            return t0Var;
        }
        h hVar = new h(Thread.currentThread());
        threadLocal.set(hVar);
        return hVar;
    }
}
