package in.swiggy.android.tejas.feature.userConsent.transformer;

import com.swiggy.sf.foundation.gateway.v1.ConsentPageDetails;
import in.swiggy.android.tejas.feature.userConsent.model.d;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ConsentPageDetails consentPageDetails = (ConsentPageDetails) obj;
        consentPageDetails.getClass();
        return new d(consentPageDetails.getConsent_provided(), consentPageDetails.getAsset_id());
    }
}
