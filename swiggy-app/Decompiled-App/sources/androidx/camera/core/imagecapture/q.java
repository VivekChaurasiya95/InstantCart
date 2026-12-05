package androidx.camera.core.imagecapture;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1401a;
    public final /* synthetic */ r b;

    public /* synthetic */ q(r rVar, int i2) {
        this.f1401a = i2;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1401a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                rVar.f1404d = null;
                rVar.b();
                break;
            default:
                rVar.b();
                break;
        }
    }
}
