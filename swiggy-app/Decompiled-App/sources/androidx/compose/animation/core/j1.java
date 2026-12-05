package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1 f2580a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f2581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f2582d;

    public j1(k1 k1Var, n1 n1Var, Function1 function1, Function1 function2) {
        this.f2582d = k1Var;
        this.f2580a = n1Var;
        this.b = function1;
        this.f2581c = function2;
    }

    public final void b(l1 l1Var) {
        Object objInvoke = this.f2581c.invoke(l1Var.a());
        boolean zG = this.f2582d.f2588c.g();
        n1 n1Var = this.f2580a;
        if (zG) {
            n1Var.g(this.f2581c.invoke(l1Var.b()), objInvoke, (b0) this.b.invoke(l1Var));
        } else {
            n1Var.h(objInvoke, (b0) this.b.invoke(l1Var));
        }
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        b(this.f2582d.f2588c.f());
        return ((w2) this.f2580a.f2609j).getValue();
    }
}
