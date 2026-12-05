package androidx.camera.core.impl.utils.futures;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1590a;
    public final /* synthetic */ androidx.concurrent.futures.j b;

    public /* synthetic */ i(androidx.concurrent.futures.j jVar, int i2) {
        this.f1590a = i2;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1590a;
        androidx.concurrent.futures.j jVar = this.b;
        switch (i2) {
            case 0:
                jVar.b(null);
                break;
            default:
                jVar.d(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                break;
        }
    }
}
