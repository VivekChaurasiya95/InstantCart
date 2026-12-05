package androidx.camera.core.processing;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1794a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1796d;

    public /* synthetic */ j(Object obj, int i2, int i3, int i4) {
        this.f1794a = i4;
        this.f1796d = obj;
        this.b = i2;
        this.f1795c = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i2 = this.f1794a;
        boolean z2 = true;
        int i3 = this.f1795c;
        int i4 = this.b;
        Object obj = this.f1796d;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                if (mVar.f1808i != i4) {
                    mVar.f1808i = i4;
                    z = true;
                } else {
                    z = false;
                }
                if (mVar.f1807h != i3) {
                    mVar.f1807h = i3;
                } else {
                    z2 = z;
                }
                if (z2) {
                    mVar.e();
                }
                break;
            default:
                ((in.swiggy.android.blpathways.view.n) obj).d(i4, i3 - 1);
                break;
        }
    }
}
