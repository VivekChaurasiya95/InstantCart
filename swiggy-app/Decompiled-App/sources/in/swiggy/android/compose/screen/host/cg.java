package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34759a;
    public final /* synthetic */ ig b;

    public /* synthetic */ cg(ig igVar, int i2) {
        this.f34759a = i2;
        this.b = igVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f34759a;
        ig igVar = this.b;
        switch (i2) {
            case 0:
                ig.a(igVar);
                break;
            case 1:
                ig.a(igVar);
                break;
            case 2:
                igVar.f();
                break;
            default:
                igVar.f();
                break;
        }
    }
}
