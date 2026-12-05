package in.swiggy.android.tejas.feature.listing.error;

import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import in.swiggy.android.tejas.commons.error.h;
import in.swiggy.android.tejas.commons.error.i;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String MESSAGE_COMMUNICATION_EMPTY = "success_communication_empty";

    @NotNull
    private static final String MESSAGE_DEFAULT_FAILURE = "default_failure";

    @NotNull
    private static final String MESSAGE_UNKNOWN_COMMUNICATION = "success_communication_unknown";
    private static final int STATUS_CODE_SUCCESS = 200;

    @NotNull
    public static final String TAG = "ErrorTransformer";

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SwiggyNotPresent swiggyNotPresent;
        BlackZone blackZone;
        Response response = (Response) obj;
        response.getClass();
        SuccessResponse success = response.getSuccess();
        if (success == null) {
            success = new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null);
        }
        FailureResponse failure = response.getFailure();
        if (failure == null) {
            failure = new FailureResponse(0, null, null, null, 15, null);
        }
        if (success.equals(new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null))) {
            if (failure.equals(new FailureResponse(0, null, null, null, 15, null))) {
                return new q(MESSAGE_DEFAULT_FAILURE, 200, response.getTid(), response.getSid(), null, 16);
            }
            int error_code = failure.getError_code();
            if (error_code != 405) {
                return error_code != 406 ? new in.swiggy.android.tejas.commons.error.c(failure.getError_code(), failure.getError_message(), response.getTid(), response.getSid()) : new i(failure.getError_message());
            }
            return new h(failure.getError_message());
        }
        Communication communication = success.getCommunication();
        if (communication == null || (swiggyNotPresent = communication.getSwiggy_not_present()) == null) {
            swiggyNotPresent = new SwiggyNotPresent(false, null, 3, null);
        }
        if (communication == null || (blackZone = communication.getBlack_zone()) == null) {
            blackZone = new BlackZone(null, null, null, 7, null);
        }
        if (!blackZone.equals(new BlackZone(null, null, null, 7, null))) {
            return new in.swiggy.android.tejas.commons.error.b(blackZone.getTitle(), blackZone.getMessage(), response.getTid(), response.getSid());
        }
        if (swiggyNotPresent.equals(new SwiggyNotPresent(false, null, 3, null))) {
            return communication != null ? new q(MESSAGE_UNKNOWN_COMMUNICATION, 200, response.getTid(), response.getSid(), null, 16) : new q(MESSAGE_COMMUNICATION_EMPTY, 200, response.getTid(), response.getSid(), null, 16);
        }
        return new j(response.getTid(), response.getSid());
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
