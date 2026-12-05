package androidx.work.impl.background.systemalarm;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12462a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f12462a = i2;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12462a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                f.a(fVar);
                break;
            default:
                f.b(fVar);
                break;
        }
    }
}
