package qwsnv;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.phonepe.intent.sdk.api.CheckPhonePeAvailabilityInternalCallback;
import com.phonepe.intent.sdk.api.PhonePe;
import kotlin.jvm.internal.Intrinsics;
import krrvc.rcibs;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class zihjx implements qwsnv {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ CheckPhonePeAvailabilityInternalCallback f90923irjuc;

    public zihjx(PhonePe.irjuc irjucVar) {
        this.f90923irjuc = irjucVar;
    }

    @Override // qwsnv.qwsnv
    public final void cqqlq(@NotNull String str) {
        str.getClass();
        rcibs.irjuc("checkAvailability", Intrinsics.i(str, "onSuccess "));
        rmqfk.chmha chmhaVar = (rmqfk.chmha) rmqfk.irjuc.fromJsonString(str, PhonePe.getObjectFactory(), rmqfk.chmha.class);
        if (chmhaVar == null) {
            return;
        }
        CheckPhonePeAvailabilityInternalCallback checkPhonePeAvailabilityInternalCallback = this.f90923irjuc;
        String str2 = (String) chmhaVar.get("code");
        if (str2 == null ? false : str2.equals("SUCCESS")) {
            StringBuilder sb = new StringBuilder("availabilityCheckResponse isPaymentSupported ");
            Object obj = rmqfk.irjuc.get((JSONObject) chmhaVar.get("data"), "available");
            obj.getClass();
            sb.append(((Boolean) obj).booleanValue());
            sb.append(SafeJsonPrimitive.NULL_CHAR);
            Object obj2 = rmqfk.irjuc.get((JSONObject) chmhaVar.get("data"), "responseCode");
            obj2.getClass();
            sb.append((String) obj2);
            rcibs.irjuc("checkAvailability", sb.toString());
            Object obj3 = rmqfk.irjuc.get((JSONObject) chmhaVar.get("data"), "available");
            obj3.getClass();
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            Object obj4 = rmqfk.irjuc.get((JSONObject) chmhaVar.get("data"), "responseCode");
            obj4.getClass();
            checkPhonePeAvailabilityInternalCallback.onSuccess(zBooleanValue, (String) obj4);
        }
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(@NotNull String str, int i2) {
        str.getClass();
        rcibs.irjuc("checkAvailability", Intrinsics.i(str, "onFailure "));
        this.f90923irjuc.onFailure(false, "API_CALL_FAILED");
    }
}
