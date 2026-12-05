package in.swiggy.android.vegmode;

import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f68133a;
    public static final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q0 f68134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f68135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f68136e;

    static {
        q0 q0VarA = i.a(VegModeSelectType.VEG_MODE_TYPE_NONE);
        f68133a = q0VarA;
        b = i.d(q0VarA);
        q0 q0VarA2 = i.a(d.f68132a);
        f68134c = q0VarA2;
        f68135d = i.d(q0VarA2);
        f68136e = new AtomicBoolean(false);
    }

    public static boolean a() {
        return f68136e.getAndSet(false);
    }

    public static e0 b() {
        return b;
    }

    public static void c(VegModeSelectType vegModeSelectType) {
        vegModeSelectType.getClass();
        q0 q0Var = f68133a;
        q0Var.getClass();
        q0Var.l(null, vegModeSelectType);
    }

    public static void d(g gVar) {
        q0 q0Var = f68134c;
        q0Var.getClass();
        q0Var.l(null, gVar);
    }
}
