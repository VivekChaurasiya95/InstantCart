package zihjx;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91184a;
    public final /* synthetic */ chmha b;

    public /* synthetic */ a(chmha chmhaVar, int i2) {
        this.f91184a = i2;
        this.b = chmhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f91184a;
        chmha chmhaVar = this.b;
        switch (i2) {
            case 0:
                chmhaVar.rmqfk();
                break;
            default:
                chmhaVar.jmbjl();
                break;
        }
    }
}
