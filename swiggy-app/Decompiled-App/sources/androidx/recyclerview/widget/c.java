package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends t {
    public final /* synthetic */ androidx.fragment.app.w1 b;

    public c(androidx.fragment.app.w1 w1Var) {
        this.b = w1Var;
    }

    @Override // androidx.recyclerview.widget.t
    public final boolean a(int i2, int i3) {
        androidx.fragment.app.w1 w1Var = this.b;
        Object obj = w1Var.f10811c.get(i2);
        Object obj2 = w1Var.f10812d.get(i3);
        if (obj != null && obj2 != null) {
            return ((b) ((d) w1Var.f10814f).b.b).a(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        kotlinx.io.a.a();
        return false;
    }

    @Override // androidx.recyclerview.widget.t
    public final boolean b(int i2, int i3) {
        androidx.fragment.app.w1 w1Var = this.b;
        Object obj = w1Var.f10811c.get(i2);
        Object obj2 = w1Var.f10812d.get(i3);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        return ((b) ((d) w1Var.f10814f).b.b).b(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.t
    public final void g(int i2, int i3) {
        androidx.fragment.app.w1 w1Var = this.b;
        Object obj = w1Var.f10811c.get(i2);
        Object obj2 = w1Var.f10812d.get(i3);
        if (obj == null || obj2 == null) {
            kotlinx.io.a.a();
        } else {
            Object obj3 = ((d) w1Var.f10814f).b.b;
        }
    }

    @Override // androidx.recyclerview.widget.t
    public final int h() {
        return this.b.f10812d.size();
    }

    @Override // androidx.recyclerview.widget.t
    public final int i() {
        return this.b.f10811c.size();
    }
}
