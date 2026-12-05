package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f88095a;

    static {
        String property;
        k0 k0Var;
        int i2 = kotlinx.coroutines.internal.t.f88135a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            kotlinx.coroutines.android.d dVar2 = dVar.f87714d;
            k0Var = dVar;
            if (dVar == null) {
                k0Var = g0.f88088h;
            }
        } else {
            k0Var = g0.f88088h;
        }
        f88095a = k0Var;
    }
}
