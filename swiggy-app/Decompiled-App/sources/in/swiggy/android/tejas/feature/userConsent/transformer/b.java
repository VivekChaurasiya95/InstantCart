package in.swiggy.android.tejas.feature.userConsent.transformer;

import com.swiggy.sf.foundation.gateway.v1.ConsentPageDetails;
import com.swiggy.sf.foundation.gateway.v1.GetUserConsentResponse;
import in.swiggy.android.tejas.feature.userConsent.model.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pageDetailsTransformer;

    public b(a aVar) {
        this.pageDetailsTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GetUserConsentResponse getUserConsentResponse = (GetUserConsentResponse) obj;
        getUserConsentResponse.getClass();
        int status_code = getUserConsentResponse.getStatus_code();
        String status_message = getUserConsentResponse.getStatus_message();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.pageDetailsTransformer;
        ConsentPageDetails page_details = getUserConsentResponse.getPage_details();
        if (page_details == null) {
            page_details = new ConsentPageDetails(false, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.feature.userConsent.model.a(status_code, status_message, (d) cVar.transform(page_details));
    }
}
