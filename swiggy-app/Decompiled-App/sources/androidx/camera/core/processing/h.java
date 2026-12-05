package androidx.camera.core.processing;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1792a;
    public final /* synthetic */ l b;

    public /* synthetic */ h(l lVar, int i2) {
        this.f1792a = i2;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1792a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.a();
                break;
            case 1:
                lVar.b();
                break;
            default:
                n nVar = lVar.r;
                if (nVar != null) {
                    nVar.e();
                }
                if (lVar.q == null) {
                    lVar.p.c();
                }
                break;
        }
    }
}
