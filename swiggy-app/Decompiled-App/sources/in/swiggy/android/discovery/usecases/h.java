package in.swiggy.android.discovery.usecases;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42828a;
    public final /* synthetic */ o b;

    public /* synthetic */ h(o oVar, int i2) {
        this.f42828a = i2;
        this.b = oVar;
    }

    @Override // io.reactivex.functions.a
    public final void run() {
        int i2 = this.f42828a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                oVar.y1.invoke();
                break;
            default:
                oVar.x1.invoke();
                break;
        }
    }
}
