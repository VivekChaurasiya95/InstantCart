package in.juspay.hypersmshandler;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"in/juspay/hypersmshandler/SmsServices$resetSmsConsentHandler$1", "Lin/juspay/hypersmshandler/SmsConsentHandler;", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SmsServices$resetSmsConsentHandler$1 extends SmsConsentHandler {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SmsServices f27732f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmsServices$resetSmsConsentHandler$1(SmsServices smsServices, SmsComponents smsComponents) {
        super(smsComponents);
        this.f27732f = smsServices;
    }

    @Override // in.juspay.hypersmshandler.SmsConsentHandler
    public final void a() {
        SmsServices smsServices = this.f27732f;
        SmsConsentHandler smsConsentHandler = smsServices.b;
        if (smsConsentHandler != null) {
            smsConsentHandler.c();
        }
        SmsServices$resetSmsConsentHandler$1 smsServices$resetSmsConsentHandler$1 = new SmsServices$resetSmsConsentHandler$1(smsServices, smsServices.f27730a);
        smsServices.b = smsServices$resetSmsConsentHandler$1;
        smsServices$resetSmsConsentHandler$1.f27718d = null;
    }
}
