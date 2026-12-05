package in.juspay.hypersmshandler;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27733a;
    public final /* synthetic */ SmsConsentHandler b;

    public /* synthetic */ a(SmsConsentHandler smsConsentHandler, int i2) {
        this.f27733a = i2;
        this.b = smsConsentHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27733a;
        SmsConsentHandler smsConsentHandler = this.b;
        switch (i2) {
            case 0:
                SmsConsentHandler.a(smsConsentHandler);
                break;
            default:
                SmsConsentHandler.b(smsConsentHandler);
                break;
        }
    }
}
