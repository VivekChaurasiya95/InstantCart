package in.swiggy.android.commons.timer;

import in.swiggy.android.commons.utils.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public u1 b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f31930d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f31928a = LazyKt.lazy(new in.swiggy.android.clusterwidget.themedrop.a(20));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f31929c = LazyKt.lazy(new in.swiggy.android.clusterwidget.themedrop.a(21));

    public final void a() {
        u1 u1Var = this.b;
        if (u1Var != null) {
            p.c(u1Var);
        }
        u1 u1Var2 = this.f31930d;
        if (u1Var2 != null) {
            p.c(u1Var2);
        }
    }

    public final void b(String str, Function1 function1) {
        str.getClass();
        u1 u1Var = this.b;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.b = n.w((d0) this.f31928a.getF87262a(), null, null, new CountDownTimer$startTimer$1(str, this, function1, null), 3);
    }
}
