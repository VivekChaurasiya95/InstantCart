package in.swiggy.android.tejas.feature.listing.error;

import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.api.c {
    @Override // in.swiggy.android.tejas.api.c
    public final boolean shouldCheckForErrors(Object obj) {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        FailureResponse failure = evaluatePageResponse.getFailure();
        if (failure == null) {
            failure = new FailureResponse(0, null, null, null, 15, null);
        }
        SuccessResponse success = evaluatePageResponse.getSuccess();
        if (success == null) {
            success = new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null);
        }
        Communication communication = success.getCommunication();
        if (communication == null) {
            communication = new Communication(null, null, null, 7, null);
        }
        BlackZone black_zone = communication.getBlack_zone();
        if (black_zone == null) {
            black_zone = new BlackZone(null, null, null, 7, null);
        }
        SwiggyNotPresent swiggy_not_present = communication.getSwiggy_not_present();
        if (swiggy_not_present == null) {
            swiggy_not_present = new SwiggyNotPresent(false, null, 3, null);
        }
        if (failure.equals(new FailureResponse(0, null, null, null, 15, null))) {
            return (success.equals(new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null)) || !success.getCards().isEmpty() || communication.equals(new Communication(null, null, null, 7, null)) || !success.getFirst_offset_request() || (black_zone.equals(new BlackZone(null, null, null, 7, null)) && swiggy_not_present.equals(new SwiggyNotPresent(false, null, 3, null)))) ? false : true;
        }
        return true;
    }
}
