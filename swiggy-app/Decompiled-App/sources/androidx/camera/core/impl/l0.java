package androidx.camera.core.impl;

import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l0 implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f1493a;

    public l0(u uVar) {
        this.f1493a = uVar;
    }

    @Override // androidx.camera.core.impl.u
    public int a() {
        return this.f1493a.a();
    }

    @Override // androidx.camera.core.impl.u
    public String b() {
        return this.f1493a.b();
    }

    @Override // androidx.camera.core.impl.u
    public final int c() {
        return this.f1493a.c();
    }

    @Override // androidx.camera.core.impl.u
    public final f1 d() {
        return this.f1493a.d();
    }

    @Override // androidx.camera.core.impl.u
    public final List e(int i2) {
        return this.f1493a.e(i2);
    }

    @Override // androidx.camera.core.impl.u
    public final void f(j jVar) {
        this.f1493a.f(jVar);
    }

    @Override // androidx.camera.core.impl.u
    public LiveData g() {
        return this.f1493a.g();
    }

    @Override // androidx.camera.core.impl.u
    public u getImplementation() {
        return this.f1493a.getImplementation();
    }

    @Override // androidx.camera.core.impl.u
    public final String h() {
        return this.f1493a.h();
    }

    @Override // androidx.camera.core.impl.u
    public int i(int i2) {
        return this.f1493a.i(i2);
    }

    @Override // androidx.camera.core.impl.u
    public final void j(Executor executor, androidx.camera.camera2.internal.n nVar) {
        this.f1493a.j(executor, nVar);
    }
}
