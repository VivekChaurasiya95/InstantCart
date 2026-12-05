package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.d;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.j;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f9098a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f9099c;

    @Override // androidx.constraintlayout.core.state.d
    public final void a(e eVar) {
        if (eVar instanceof j) {
            this.f9098a = (j) eVar;
        } else {
            this.f9098a = null;
        }
    }

    @Override // androidx.constraintlayout.core.state.d
    public final void apply() {
        this.f9098a.W(1);
        j jVar = this.f9098a;
        float f2 = this.b;
        if (f2 <= -1.0f) {
            jVar.getClass();
            return;
        }
        jVar.u0 = f2;
        jVar.v0 = -1;
        jVar.w0 = -1;
    }

    @Override // androidx.constraintlayout.core.state.d
    public final e b() {
        if (this.f9098a == null) {
            this.f9098a = new j();
        }
        return this.f9098a;
    }

    @Override // androidx.constraintlayout.core.state.d
    public final a c() {
        return null;
    }

    @Override // androidx.constraintlayout.core.state.d
    public final Object getKey() {
        return this.f9099c;
    }
}
