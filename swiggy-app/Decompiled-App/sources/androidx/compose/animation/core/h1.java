package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2560a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2561c;

    public /* synthetic */ h1(int i2, Object obj, Object obj2) {
        this.f2560a = i2;
        this.b = obj;
        this.f2561c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f2560a;
        int i3 = 3;
        boolean z = false;
        int i4 = 1;
        Object obj2 = this.b;
        Object obj3 = this.f2561c;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w((kotlinx.coroutines.d0) obj2, null, CoroutineStart.UNDISPATCHED, new Transition$animateTo$1$1$1((q1) obj3, null), 1);
                return new p1(0);
            case 1:
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj2;
                Function0 function0 = (Function0) obj;
                if (obj3 == Thread.currentThread()) {
                    function0.invoke();
                } else {
                    kotlinx.coroutines.n.w(d0Var, null, null, new TransitionKt$rememberTransition$1$1$snapshotStateObserver$1$1(function0, null), 3);
                }
                return Unit.f87273a;
            case 2:
                i0 i0Var = (i0) obj2;
                h0 h0Var = (h0) obj3;
                i0Var.f2563a.b(h0Var);
                ((w2) i0Var.b).setValue(Boolean.TRUE);
                return new androidx.activity.compose.l(i4, i0Var, h0Var);
            case 3:
                q1 q1Var = (q1) obj3;
                n1 n1Var = (n1) obj2;
                q1Var.f2637i.add(n1Var);
                return new androidx.activity.compose.l(4, q1Var, n1Var);
            case 4:
                q1 q1Var2 = (q1) obj3;
                q1 q1Var3 = (q1) obj2;
                q1Var2.f2638j.add(q1Var3);
                return new androidx.activity.compose.l(2, q1Var2, q1Var3);
            case 5:
                return new androidx.activity.compose.l(i3, (q1) obj3, (k1) obj2);
            default:
                v1 v1Var = (v1) obj3;
                ((u0) v1Var).H(new androidx.compose.runtime.snapshots.v(new h1(Thread.currentThread(), (kotlinx.coroutines.d0) obj2, z, i4)));
                return new androidx.activity.compose.e(v1Var, i4);
        }
    }

    public /* synthetic */ h1(Object obj, Object obj2, boolean z, int i2) {
        this.f2560a = i2;
        this.f2561c = obj;
        this.b = obj2;
    }
}
