package androidx.camera.camera2.internal.compat;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f979a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f980c;

    public /* synthetic */ p(q qVar, String str, int i2) {
        this.f979a = i2;
        this.b = qVar;
        this.f980c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f979a;
        String str = this.f980c;
        q qVar = this.b;
        switch (i2) {
            case 0:
                qVar.b.onCameraAvailable(str);
                break;
            default:
                qVar.b.onCameraUnavailable(str);
                break;
        }
    }
}
