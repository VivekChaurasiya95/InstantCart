package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f854a;
    public final /* synthetic */ Toolbar b;

    public /* synthetic */ w2(Toolbar toolbar, int i2) {
        this.f854a = i2;
        this.b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f854a;
        Toolbar toolbar = this.b;
        switch (i2) {
            case 0:
                y2 y2Var = toolbar.M;
                androidx.appcompat.view.menu.p pVar = y2Var == null ? null : y2Var.b;
                if (pVar != null) {
                    pVar.collapseActionView();
                }
                break;
            default:
                toolbar.n();
                break;
        }
    }
}
