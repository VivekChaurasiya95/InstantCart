package in.swiggy.android.orderdetails.viewmodel.account;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61205a;
    public final /* synthetic */ in.swiggy.android.base.g b;

    public /* synthetic */ b(in.swiggy.android.base.g gVar, int i2) {
        this.f61205a = i2;
        this.b = gVar;
    }

    @Override // io.reactivex.functions.a
    public final void run() {
        int i2 = this.f61205a;
        in.swiggy.android.base.g gVar = this.b;
        switch (i2) {
            case 0:
                ((g) gVar).d2.invoke();
                break;
            case 1:
                ((g) gVar).d2.invoke();
                break;
            default:
                ((l) gVar).o4(false);
                break;
        }
    }
}
