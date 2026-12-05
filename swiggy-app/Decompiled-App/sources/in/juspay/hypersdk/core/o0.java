package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27631a;
    public final /* synthetic */ SdkTracker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f27636g;

    public /* synthetic */ o0(SdkTracker sdkTracker, String str, String str2, String str3, String str4, Object obj, int i2) {
        this.f27631a = i2;
        this.b = sdkTracker;
        this.f27632c = str;
        this.f27633d = str2;
        this.f27634e = str3;
        this.f27635f = str4;
        this.f27636g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27631a) {
            case 0:
                this.b.lambda$trackLifecycle$6(this.f27632c, this.f27633d, this.f27634e, this.f27635f, this.f27636g);
                break;
            case 1:
                this.b.lambda$trackAction$8(this.f27632c, this.f27633d, this.f27634e, this.f27635f, this.f27636g);
                break;
            default:
                this.b.lambda$trackContext$11(this.f27632c, this.f27633d, this.f27634e, this.f27635f, this.f27636g);
                break;
        }
    }
}
