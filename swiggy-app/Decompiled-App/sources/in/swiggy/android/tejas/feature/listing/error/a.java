package in.swiggy.android.tejas.feature.listing.error;

import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.tejas.api.c {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.api.c
    public final boolean shouldCheckForErrors(Object obj) {
        Response response = (Response) obj;
        FailureResponse failure = response.getFailure();
        if (failure == null) {
            failure = new FailureResponse(0, null, null, null, 15, null);
        }
        SuccessResponse success = response.getSuccess();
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
        int i2 = 3;
        ByteString byteString = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        boolean z = false;
        if (swiggy_not_present == null) {
            swiggy_not_present = new SwiggyNotPresent(z, byteString, i2, objArr3 == true ? 1 : 0);
        }
        if (!failure.equals(new FailureResponse(0, null, null, null, 15, null))) {
            return true;
        }
        if (!success.equals(new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null)) && success.getCards().isEmpty() && success.getFirst_offset_request()) {
            if (!black_zone.equals(new BlackZone(null, null, null, 7, null)) || !swiggy_not_present.equals(new SwiggyNotPresent(z, objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0))) {
                return true;
            }
        }
        return false;
    }
}
