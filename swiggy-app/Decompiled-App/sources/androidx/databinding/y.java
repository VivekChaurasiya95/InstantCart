package androidx.databinding;

import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class y extends p implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f10139a;

    public y(z zVar, int i2, ReferenceQueue referenceQueue) {
        this.f10139a = new d0(zVar, i2, this, referenceQueue);
    }

    @Override // androidx.databinding.s
    public final void a(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.databinding.s
    public final void b(Object obj) {
        ((ObservableArrayList) ((q) obj)).c(this);
    }

    @Override // androidx.databinding.s
    public final void c(Object obj) {
        ((ObservableArrayList) ((q) obj)).a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.p
    public final void d(q qVar) {
        q qVar2;
        d0 d0Var = this.f10139a;
        z zVar = (z) d0Var.get();
        if (zVar == null) {
            d0Var.a();
        }
        if (zVar != null && (qVar2 = (q) d0Var.f10123c) == qVar) {
            zVar.o(d0Var.b, 0, qVar2);
        }
    }

    @Override // androidx.databinding.p
    public final void e(q qVar, int i2, int i3) {
        d(qVar);
    }

    @Override // androidx.databinding.p
    public final void f(q qVar, int i2, int i3) {
        d(qVar);
    }

    @Override // androidx.databinding.p
    public final void g(int i2, q qVar) {
        d(qVar);
    }

    @Override // androidx.databinding.p
    public final void h(q qVar, int i2, int i3) {
        d(qVar);
    }
}
