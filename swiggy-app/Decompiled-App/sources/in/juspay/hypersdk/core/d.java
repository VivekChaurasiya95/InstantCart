package in.juspay.hypersdk.core;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27572a;
    public final /* synthetic */ AndroidInterface b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27575e;

    public /* synthetic */ d(AndroidInterface androidInterface, String str, int i2, String str2, int i3) {
        this.f27572a = i3;
        this.b = androidInterface;
        this.f27573c = str;
        this.f27574d = i2;
        this.f27575e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27572a;
        String str = this.f27575e;
        int i3 = this.f27574d;
        String str2 = this.f27573c;
        AndroidInterface androidInterface = this.b;
        switch (i2) {
            case 0:
                androidInterface.lambda$toggleKeyboard$13(str2, i3, str);
                break;
            default:
                androidInterface.lambda$setImage$12(str2, i3, str);
                break;
        }
    }
}
