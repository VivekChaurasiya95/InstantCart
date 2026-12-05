package androidx.camera.camera2.internal;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o1 implements androidx.concurrent.futures.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f1158a;

    public void a() {
        r1 r1Var = this.f1158a;
        synchronized (r1Var.f1194a) {
            try {
                if (r1Var.f1201i == CaptureSession$State.OPENED) {
                    r1Var.j(r1Var.f1198f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        String str;
        r1 r1Var = this.f1158a;
        synchronized (r1Var.f1194a) {
            in.swiggy.android.feature.logout.a.o(r1Var.f1203k == null, "Release completer expected to be null");
            r1Var.f1203k = jVar;
            str = "Release[session=" + r1Var + "]";
        }
        return str;
    }
}
