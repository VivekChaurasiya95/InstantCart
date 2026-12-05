package in.swiggy.android.docombinedinventory.usecase;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Pair;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f45725a;
    public static final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f45726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q0 f45727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e0 f45728e;

    static {
        q0 q0VarA = i.a(new Pair(0, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)));
        f45725a = q0VarA;
        b = i.d(q0VarA);
        f45726c = i.d(i.a(null));
        q0 q0VarA2 = i.a(0L);
        f45727d = q0VarA2;
        f45728e = i.d(q0VarA2);
    }

    public static void a() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        q0 q0Var = f45727d;
        q0Var.getClass();
        q0Var.l(null, lValueOf);
    }

    public static void b(int i2, double d2) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = 0.0d;
        }
        Pair pair = new Pair(Integer.valueOf(i2), Double.valueOf(d2));
        q0 q0Var = f45725a;
        q0Var.getClass();
        q0Var.l(null, pair);
    }
}
