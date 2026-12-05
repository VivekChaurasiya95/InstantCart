package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l1 {
    public l1 a(x0 x0Var, u0 u0Var, long j2, long j3, long j4) {
        throw new IllegalStateException(("Active match can only be configured in ActiveMatchFoundConfigPending or ActiveMatchConfigured state. Current state: " + this).toString());
    }

    public boolean b() {
        return this instanceof a;
    }

    public androidx.compose.ui.geometry.c c() {
        return null;
    }

    public boolean d() {
        return false;
    }

    public androidx.appcompat.view.f e() {
        return null;
    }

    public androidx.compose.ui.geometry.c f(x0 x0Var) {
        return c();
    }

    public abstract l1 g(u0 u0Var);

    public abstract l1 h();

    public void i(androidx.compose.ui.geometry.c cVar) {
    }
}
