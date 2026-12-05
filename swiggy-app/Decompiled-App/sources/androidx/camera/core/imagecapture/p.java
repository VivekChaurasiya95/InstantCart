package androidx.camera.core.imagecapture;

import androidx.camera.core.q0;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f1393a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1398g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1399h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.camera.core.impl.utils.futures.b f1400i;

    public p(f fVar, r rVar) {
        this.f1393a = fVar;
        this.b = rVar;
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        try {
            this.f1396e = jVar;
            jVar.f8880a = "CaptureCompleteFuture";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        this.f1394c = mVar;
        androidx.concurrent.futures.j jVar2 = new androidx.concurrent.futures.j();
        jVar2.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar2 = new androidx.concurrent.futures.m(jVar2);
        jVar2.b = mVar2;
        try {
            this.f1397f = jVar2;
            jVar2.f8880a = "RequestCompleteFuture";
        } catch (Exception e3) {
            mVar2.a(e3);
        }
        this.f1395d = mVar2;
    }

    public final void a() {
        in.swiggy.android.feature.logout.a.o(!this.f1395d.b.isDone(), "The callback can only complete once.");
        this.f1397f.b(null);
    }

    public final void b() {
        in.swiggy.android.nux.fragments.b.v();
        if (this.f1398g || this.f1399h) {
            return;
        }
        this.f1399h = true;
        q0 q0Var = this.f1393a.f1353c;
        if (q0Var != null) {
            q0Var.onCaptureStarted();
        }
    }
}
