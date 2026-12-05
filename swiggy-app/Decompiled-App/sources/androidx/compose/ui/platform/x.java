package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements androidx.compose.ui.semantics.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8159a;
    public final /* synthetic */ androidx.compose.ui.graphics.z0 b;

    public x(androidx.compose.ui.graphics.z0 z0Var) {
        this.b = z0Var;
    }

    @Override // androidx.compose.ui.semantics.b0
    public final void a(androidx.compose.ui.semantics.a0 a0Var, Object obj) {
        if (obj == this.b) {
            this.f8159a = true;
        }
    }

    public final boolean b() {
        return this.f8159a;
    }
}
