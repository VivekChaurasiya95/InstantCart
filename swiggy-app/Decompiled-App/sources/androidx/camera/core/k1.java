package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1718a;
    public final /* synthetic */ q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1719c;

    public /* synthetic */ k1(q1 q1Var, k kVar, int i2) {
        this.f1718a = i2;
        this.b = q1Var;
        this.f1719c = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1718a;
        k kVar = this.f1719c;
        q1 q1Var = this.b;
        switch (i2) {
            case 0:
                q1Var.c(kVar);
                break;
            default:
                q1Var.c(kVar);
                break;
        }
    }
}
