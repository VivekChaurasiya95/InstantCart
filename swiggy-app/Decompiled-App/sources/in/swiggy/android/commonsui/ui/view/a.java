package in.swiggy.android.commonsui.ui.view;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32471a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f32471a = i2;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f32471a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                dVar.b();
                break;
            default:
                if (dVar.f32485m && !dVar.n) {
                    dVar.f32477e.setAlpha(255);
                    dVar.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    dVar.c();
                } else {
                    dVar.a();
                }
                break;
        }
    }
}
