package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27643a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27647f;

    public /* synthetic */ q0(String str, String str2, String str3, String str4, Object obj, int i2) {
        this.f27643a = i2;
        this.b = str;
        this.f27644c = str2;
        this.f27645d = str3;
        this.f27646e = str4;
        this.f27647f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27643a) {
            case 0:
                SdkTracker.lambda$trackBootLifecycle$2(this.b, this.f27644c, this.f27645d, this.f27646e, this.f27647f);
                break;
            default:
                SdkTracker.lambda$trackBootAction$3(this.b, this.f27644c, this.f27645d, this.f27646e, this.f27647f);
                break;
        }
    }
}
