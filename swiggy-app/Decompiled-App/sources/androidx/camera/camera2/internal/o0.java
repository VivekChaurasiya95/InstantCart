package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f1155a;
    public final androidx.camera.camera2.internal.compat.workaround.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1157d = false;

    public o0(q qVar, int i2, androidx.camera.camera2.internal.compat.workaround.a aVar) {
        this.f1155a = qVar;
        this.f1156c = i2;
        this.b = aVar;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final com.google.common.util.concurrent.j a(TotalCaptureResult totalCaptureResult) {
        if (!d1.g(this.f1156c, totalCaptureResult)) {
            return androidx.camera.core.impl.utils.futures.k.c(Boolean.FALSE);
        }
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "Trigger AE");
        this.f1157d = true;
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            this.f1155a.f1173h.f(jVar);
            this.b.b = true;
            jVar.f8880a = "AePreCapture";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        androidx.camera.core.impl.utils.futures.d dVarA = androidx.camera.core.impl.utils.futures.d.a(mVar);
        androidx.appcompat.app.c0 c0Var = new androidx.appcompat.app.c0(6);
        return androidx.camera.core.impl.utils.futures.k.f(dVarA, new i.c(c0Var, 8), in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    @Override // androidx.camera.camera2.internal.w0
    public final boolean b() {
        return this.f1156c == 0;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final void c() {
        if (this.f1157d) {
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "cancel TriggerAePreCapture");
            this.f1155a.f1173h.a(false, true);
            this.b.b = false;
        }
    }
}
