package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.presentation.dinersone.v1.ResponseWithCta;
import com.swiggy.presentation.dinersone.v1.VerifyPinResponse;
import com.swiggy.presentation.dinersone.v2.DigitalMenuUserSessionConfigResponse;
import com.swiggy.presentation.dinersone.v2.UpdateDigitalMenuUserConsentResponse;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.tejas.coroutineUtils.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46080a;

    public /* synthetic */ f(int i2) {
        this.f46080a = i2;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        switch (this.f46080a) {
            case 0:
                ResponseWithCta responseWithCta = (ResponseWithCta) obj;
                responseWithCta.getClass();
                return new f0(new QuickActionResponseTransformer$execute$1(responseWithCta, null));
            case 1:
                ResponseWithCta responseWithCta2 = (ResponseWithCta) obj;
                responseWithCta2.getClass();
                return new f0(new TablePinResponseTransformer$execute$1(responseWithCta2, null));
            case 2:
                UpdateDigitalMenuUserConsentResponse updateDigitalMenuUserConsentResponse = (UpdateDigitalMenuUserConsentResponse) obj;
                updateDigitalMenuUserConsentResponse.getClass();
                return new f0(new UpdateUserConsentResponseTransformer$execute$1(updateDigitalMenuUserConsentResponse, null));
            case 3:
                DigitalMenuUserSessionConfigResponse digitalMenuUserSessionConfigResponse = (DigitalMenuUserSessionConfigResponse) obj;
                digitalMenuUserSessionConfigResponse.getClass();
                return new f0(new UserSessionConfigResponseTransformer$execute$1(digitalMenuUserSessionConfigResponse, null));
            default:
                VerifyPinResponse verifyPinResponse = (VerifyPinResponse) obj;
                verifyPinResponse.getClass();
                return new f0(new VerifyPinResponseTransformer$execute$1(verifyPinResponse, null));
        }
    }
}
