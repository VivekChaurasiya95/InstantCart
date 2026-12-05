package androidx.camera.camera2.internal;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements androidx.camera.core.imagecapture.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f1179a;
    public final v0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1180c;

    public q0(v0 v0Var, androidx.camera.core.impl.utils.executor.k kVar, int i2) {
        this.b = v0Var;
        this.f1179a = kVar;
        this.f1180c = i2;
    }

    @Override // androidx.camera.core.imagecapture.h
    public final com.google.common.util.concurrent.j a() {
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "invokePreCapture");
        return androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(this.b.a(this.f1180c)), new i.c(new androidx.appcompat.app.c0(7), 8), this.f1179a);
    }

    @Override // androidx.camera.core.imagecapture.h
    public final com.google.common.util.concurrent.j b() {
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            this.b.f1257i.c();
            jVar.b(null);
            jVar.f8880a = "invokePostCaptureFuture";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        return mVar;
    }
}
