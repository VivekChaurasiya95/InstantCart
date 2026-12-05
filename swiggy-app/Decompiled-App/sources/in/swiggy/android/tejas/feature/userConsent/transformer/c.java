package in.swiggy.android.tejas.feature.userConsent.transformer;

import com.swiggy.sf.foundation.gateway.v1.UpdateUserConsentResponse;
import in.swiggy.android.tejas.feature.userConsent.model.e;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        UpdateUserConsentResponse updateUserConsentResponse = (UpdateUserConsentResponse) obj;
        updateUserConsentResponse.getClass();
        return new e(updateUserConsentResponse.getStatus_code(), updateUserConsentResponse.getStatus_message());
    }
}
