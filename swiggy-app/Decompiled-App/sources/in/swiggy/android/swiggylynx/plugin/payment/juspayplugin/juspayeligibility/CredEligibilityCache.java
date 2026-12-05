package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility;

import android.content.SharedPreferences;
import com.google.gson.reflect.TypeToken;
import in.swiggy.android.commons.utils.gson.c;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.m;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/CredEligibilityCache;", "", "<init>", "()V", "getResponse", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityResponsePayload;", "sharedPreferences", "Landroid/content/SharedPreferences;", "isEligible", "", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CredEligibilityCache {

    @NotNull
    public static final CredEligibilityCache INSTANCE = new CredEligibilityCache();

    private CredEligibilityCache() {
    }

    @NotNull
    public final JuspayEligibilityResponsePayload getResponse(@NotNull SharedPreferences sharedPreferences) {
        Object failure;
        Object objB;
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("juspay_eligibility_cached", "");
        try {
            k kVar = Result.b;
            if (string != null) {
                try {
                    c cVarU = m.u();
                    cVarU.getClass();
                    objB = cVarU.b(string, new TypeToken<JuspayEligibilityResponsePayload>() { // from class: in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.CredEligibilityCache$getResponse$lambda$0$$inlined$toClass$1
                    }.getType());
                } catch (Throwable th) {
                    w.l("Extension", th);
                    objB = null;
                }
                failure = (JuspayEligibilityResponsePayload) objB;
            } else {
                failure = null;
            }
        } catch (Throwable th2) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th2);
        }
        k kVar3 = Result.b;
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        JuspayEligibilityResponsePayload juspayEligibilityResponsePayload = (JuspayEligibilityResponsePayload) failure;
        return juspayEligibilityResponsePayload == null ? new JuspayEligibilityResponsePayload(false, null, null) : juspayEligibilityResponsePayload;
    }

    public final boolean isEligible(SharedPreferences sharedPreferences) {
        JuspayEligibilityResponsePayload response;
        if (sharedPreferences == null || (response = getResponse(sharedPreferences)) == null) {
            return false;
        }
        return response.getIsEligible();
    }
}
