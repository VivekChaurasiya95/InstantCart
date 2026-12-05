package androidx.camera.core.processing;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1791a;
    public final /* synthetic */ m b;

    public /* synthetic */ g(m mVar, int i2) {
        this.f1791a = i2;
        this.b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1791a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new g(mVar, 1));
                break;
            default:
                if (!mVar.n) {
                    mVar.d();
                }
                break;
        }
    }
}
