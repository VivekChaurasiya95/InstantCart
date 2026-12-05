package in.swiggy.android.instamart.transformers;

import androidx.navigation.v;
import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.tejas.coroutineUtils.b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f54153a;
    public v b;

    public a(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f54153a = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        evaluatePageResponse.getClass();
        return new f0(new InstamartErrorTransformer$execute$1(this, evaluatePageResponse, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final s transform(EvaluatePageResponse evaluatePageResponse) {
        Communication communication;
        evaluatePageResponse.getClass();
        SuccessResponse success = evaluatePageResponse.getSuccess();
        if (success == null) {
            success = new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null);
        }
        boolean zEquals = success.equals(new SuccessResponse(null, null, null, null, false, null, 0, 0, null, false, null, 0L, false, null, null, 32767, null));
        in.swiggy.android.analytics.newrelic.b bVar = this.f54153a;
        boolean z = false;
        if (zEquals) {
            if (Intrinsics.e(evaluatePageResponse.getFailure(), new FailureResponse(0, null, null, null, 15, null)) || evaluatePageResponse.getFailure() == null) {
                return new q("default_failure", 200, evaluatePageResponse.getTid(), evaluatePageResponse.getSid(), null, 16);
            }
            FailureResponse failure = evaluatePageResponse.getFailure();
            int error_code = failure != null ? failure.getError_code() : 0;
            FailureResponse failure2 = evaluatePageResponse.getFailure();
            String error_message = failure2 != null ? failure2.getError_message() : null;
            if (error_message == null) {
                error_message = "";
            }
            v vVar = this.b;
            if (vVar != null) {
                LinkedHashMap linkedHashMapB = vVar.b(false);
                linkedHashMapB.put("error_code", Integer.valueOf(error_code));
                linkedHashMapB.put("error_message", error_message);
                bVar.a("instamart_error_events", linkedHashMapB);
            }
            return new in.swiggy.android.tejas.commons.error.c(error_code, error_message, evaluatePageResponse.getTid(), evaluatePageResponse.getSid());
        }
        Communication communication2 = success.getCommunication();
        if (communication2 == null) {
            communication2 = new Communication(null, null, null, 7, null);
        }
        BlackZone black_zone = communication2.getBlack_zone();
        if (black_zone == null) {
            black_zone = new BlackZone(null, null, null, 7, null);
        }
        SwiggyNotPresent swiggy_not_present = communication2.getSwiggy_not_present();
        int i2 = 3;
        if (swiggy_not_present == null) {
            swiggy_not_present = new SwiggyNotPresent(z, null == true ? 1 : 0, i2, null == true ? 1 : 0);
        }
        if (!communication2.equals(new Communication(null, null, null, 7, null))) {
            if (!black_zone.equals(new BlackZone(null, null, null, 7, null))) {
                return new in.swiggy.android.tejas.commons.error.b(black_zone.getTitle(), black_zone.getMessage(), evaluatePageResponse.getTid(), evaluatePageResponse.getSid());
            }
        }
        if (!communication2.equals(new Communication(null, null, null, 7, null)) && !swiggy_not_present.equals(new SwiggyNotPresent(z, null == true ? 1 : 0, i2, null == true ? 1 : 0))) {
            bVar.a("instamart_location_not_serviceable_error", null);
            return new j(evaluatePageResponse.getTid(), evaluatePageResponse.getSid());
        }
        SuccessResponse success2 = evaluatePageResponse.getSuccess();
        if (success2 == null || (communication = success2.getCommunication()) == null) {
            communication = new Communication(null, null, null, 7, null);
        }
        return !communication.equals(new Communication(null, null, null, 7, null)) ? new q("success_communication_unknown", 200, evaluatePageResponse.getTid(), evaluatePageResponse.getSid(), null, 16) : new q("success_communication_empty", 200, evaluatePageResponse.getTid(), evaluatePageResponse.getSid(), null, 16);
    }
}
