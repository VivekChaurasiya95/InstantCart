package in.swiggy.android.menupage.viewmodel;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56922a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ k(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f56922a = i2;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f56922a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                ((s) aVar).A4.f(true);
                break;
            default:
                ((v) aVar).B.f(true);
                break;
        }
    }
}
