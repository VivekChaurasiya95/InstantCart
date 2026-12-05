package in.swiggy.android.blpathways.view;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30707a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f30708c;

    public /* synthetic */ k(n nVar, int i2, int i3) {
        this.f30707a = i3;
        this.b = nVar;
        this.f30708c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f30707a;
        int i3 = this.f30708c;
        n nVar = this.b;
        switch (i2) {
            case 0:
                nVar.d(i3, 10);
                break;
            default:
                nVar.d(i3, 10);
                break;
        }
    }
}
