package androidx.camera.core.streamsharing;

import androidx.camera.core.b0;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.z0;
import androidx.camera.core.t1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f1903a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f1904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f1905d;

    public f(v vVar, g gVar, b0 b0Var) {
        this.f1903a = vVar;
        this.f1905d = gVar;
        this.b = new h1(vVar.e(), b0Var);
        this.f1904c = new i(vVar.h());
    }

    @Override // androidx.camera.core.s1
    public final void c(t1 t1Var) {
        in.swiggy.android.nux.fragments.b.v();
        this.f1905d.c(t1Var);
    }

    @Override // androidx.camera.core.s1
    public final void d(t1 t1Var) {
        in.swiggy.android.nux.fragments.b.v();
        this.f1905d.d(t1Var);
    }

    @Override // androidx.camera.core.impl.v
    public final t e() {
        return this.b;
    }

    @Override // androidx.camera.core.impl.v
    public final u h() {
        return this.f1904c;
    }

    @Override // androidx.camera.core.s1
    public final void j(t1 t1Var) {
        in.swiggy.android.nux.fragments.b.v();
        this.f1905d.j(t1Var);
    }

    @Override // androidx.camera.core.impl.v
    public final z0 k() {
        return this.f1903a.k();
    }

    @Override // androidx.camera.core.impl.v
    public final void l(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.v
    public final void m(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.v
    public final boolean n() {
        return false;
    }

    @Override // androidx.camera.core.s1
    public final void p(t1 t1Var) {
        in.swiggy.android.nux.fragments.b.v();
        this.f1905d.p(t1Var);
    }
}
