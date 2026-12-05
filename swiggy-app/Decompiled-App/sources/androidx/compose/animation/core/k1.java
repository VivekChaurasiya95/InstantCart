package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f2587a;
    public final androidx.compose.runtime.h1 b = androidx.compose.runtime.t.p(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q1 f2588c;

    public k1(q1 q1Var, x1 x1Var, String str) {
        this.f2588c = q1Var;
        this.f2587a = x1Var;
    }

    public final j1 a(Function1 function1, Function1 function2) {
        androidx.compose.runtime.h1 h1Var = this.b;
        j1 j1Var = (j1) ((w2) h1Var).getValue();
        q1 q1Var = this.f2588c;
        if (j1Var == null) {
            Object objInvoke = function2.invoke(q1Var.f2630a.h());
            Object objInvoke2 = function2.invoke(q1Var.f2630a.h());
            x1 x1Var = this.f2587a;
            o oVar = (o) x1Var.f2695a.invoke(objInvoke2);
            oVar.d();
            n1 n1Var = new n1(q1Var, objInvoke, oVar, x1Var);
            j1Var = new j1(this, n1Var, function1, function2);
            ((w2) h1Var).setValue(j1Var);
            q1Var.f2637i.add(n1Var);
        }
        j1Var.f2581c = function2;
        j1Var.b = function1;
        j1Var.b(q1Var.f());
        return j1Var;
    }
}
