package in.swiggy.android.mxn.grid.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59555a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d0(Object obj, int i2) {
        this.f59555a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f59555a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((f0) obj).f59578a.g();
                break;
            default:
                ((c) obj).invoke();
                break;
        }
    }
}
