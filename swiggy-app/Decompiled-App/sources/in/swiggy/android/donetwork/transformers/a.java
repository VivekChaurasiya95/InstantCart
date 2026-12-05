package in.swiggy.android.donetwork.transformers;

import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.tejas.coroutineUtils.b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        return new f0(new DineoutErrorTransformer$execute$1(this, response, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.DefaultConstructorMarker, okio.ByteString] */
    /* JADX WARN: Type inference failed for: r2v16 */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final s transform(Response response) {
        response.getClass();
        String error_message = 0;
        if (Intrinsics.e(response.getSuccess(), new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null))) {
            if (Intrinsics.e(response.getFailure(), new FailureResponse(0, null, null, null, 15, null))) {
                return new q("default_failure", 200, response.getTid(), response.getSid(), null, 16);
            }
            FailureResponse failure = response.getFailure();
            int error_code = failure != null ? failure.getError_code() : 0;
            FailureResponse failure2 = response.getFailure();
            error_message = failure2 != null ? failure2.getError_message() : 0;
            if (error_message == 0) {
                error_message = "";
            }
            return new in.swiggy.android.tejas.commons.error.c(error_code, error_message, response.getTid(), response.getSid());
        }
        SuccessResponse success = response.getSuccess();
        if ((success != null ? success.getCommunication() : null) != null) {
            SuccessResponse success2 = response.getSuccess();
            success2.getClass();
            Communication communication = success2.getCommunication();
            if (!Intrinsics.e(communication != null ? communication.getBlack_zone() : null, new BlackZone(null, null, null, 7, null))) {
                SuccessResponse success3 = response.getSuccess();
                success3.getClass();
                Communication communication2 = success3.getCommunication();
                communication2.getClass();
                BlackZone black_zone = communication2.getBlack_zone();
                black_zone.getClass();
                String title = black_zone.getTitle();
                SuccessResponse success4 = response.getSuccess();
                success4.getClass();
                Communication communication3 = success4.getCommunication();
                communication3.getClass();
                BlackZone black_zone2 = communication3.getBlack_zone();
                black_zone2.getClass();
                return new in.swiggy.android.tejas.commons.error.b(title, black_zone2.getMessage(), response.getTid(), response.getSid());
            }
        }
        SuccessResponse success5 = response.getSuccess();
        if ((success5 != null ? success5.getCommunication() : null) != null) {
            SuccessResponse success6 = response.getSuccess();
            success6.getClass();
            Communication communication4 = success6.getCommunication();
            communication4.getClass();
            if (!Intrinsics.e(communication4.getSwiggy_not_present(), new SwiggyNotPresent(false ? 1 : 0, error_message, 3, error_message))) {
                return new j(response.getTid(), response.getSid());
            }
        }
        SuccessResponse success7 = response.getSuccess();
        return (success7 != null ? success7.getCommunication() : null) != null ? new q("success_communication_unknown", 200, response.getTid(), response.getSid(), null, 16) : new q("success_communication_empty", 200, response.getTid(), response.getSid(), null, 16);
    }
}
