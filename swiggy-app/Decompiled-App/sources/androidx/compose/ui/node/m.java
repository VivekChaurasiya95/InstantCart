package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.app.v f7838a = new androidx.appcompat.app.v(5);
    public final androidx.appcompat.app.v b = new androidx.appcompat.app.v(5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.app.v f7839c = new androidx.appcompat.app.v(5);

    public final void a(f0 f0Var, Invalidation invalidation) {
        int i2 = l.f7833a[invalidation.ordinal()];
        androidx.appcompat.app.v vVar = this.f7838a;
        androidx.appcompat.app.v vVar2 = this.f7839c;
        if (i2 == 1) {
            vVar.f(f0Var);
            vVar2.f(f0Var);
            return;
        }
        androidx.appcompat.app.v vVar3 = this.b;
        if (i2 == 2) {
            vVar3.f(f0Var);
            vVar2.f(f0Var);
            return;
        }
        if (i2 == 3) {
            if (f0Var.f7809i != null) {
                vVar2.f(f0Var);
                return;
            } else {
                vVar.f(f0Var);
                return;
            }
        }
        if (i2 != 4) {
            androidx.work.impl.model.p.j();
        } else if (f0Var.f7809i != null) {
            vVar2.f(f0Var);
        } else {
            vVar3.f(f0Var);
        }
    }

    public final boolean b(f0 f0Var) {
        return !(f0Var.f7809i == null) && (((SortedSet) this.f7838a.b).contains(f0Var) || ((SortedSet) this.b.b).contains(f0Var));
    }

    public final boolean c() {
        return !(((SortedSet) this.f7838a.b).isEmpty() && ((SortedSet) this.f7839c.b).isEmpty() && ((SortedSet) this.b.b).isEmpty());
    }
}
