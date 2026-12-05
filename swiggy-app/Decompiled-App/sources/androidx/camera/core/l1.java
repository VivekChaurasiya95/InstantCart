package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1720a;
    public final /* synthetic */ r1 b;

    public /* synthetic */ l1(r1 r1Var, int i2) {
        this.f1720a = i2;
        this.b = r1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1720a;
        r1 r1Var = this.b;
        switch (i2) {
            case 0:
                r1Var.f1864f.cancel(true);
                break;
            default:
                r1Var.c();
                break;
        }
    }
}
