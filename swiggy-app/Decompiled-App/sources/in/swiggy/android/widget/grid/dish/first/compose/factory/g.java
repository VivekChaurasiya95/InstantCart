package in.swiggy.android.widget.grid.dish.first.compose.factory;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71949a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.o b;

    public /* synthetic */ g(in.swiggy.android.widget.compose.kit.o oVar, int i2) {
        this.f71949a = i2;
        this.b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f71949a;
        in.swiggy.android.widget.compose.kit.o oVar = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) oVar;
                hVar.t = false;
                hVar.u = false;
                break;
            case 1:
                p pVar = (p) oVar;
                pVar.f72010k = false;
                pVar.f72011l = false;
                break;
            case 2:
                r rVar = (r) oVar;
                rVar.f72025m = false;
                rVar.n = false;
                break;
            case 3:
                w wVar = (w) oVar;
                wVar.t = false;
                wVar.u = false;
                break;
            default:
                j0 j0Var = (j0) oVar;
                j0Var.u = false;
                j0Var.v = false;
                break;
        }
    }
}
