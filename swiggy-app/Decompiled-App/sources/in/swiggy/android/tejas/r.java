package in.swiggy.android.tejas;

import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final int ERROR_CODE_BAD_GATEWAY = 502;
    public static final int ERROR_CODE_BAD_REQUEST = 400;
    public static final int ERROR_CODE_GATEWAY_TIMEOUT = 504;
    public static final int ERROR_CODE_INTERNAL = 503;
    public static final int ERROR_CODE_INTERNAL_SECONDARY = 403;
    public static final int ERROR_CODE_INTERNAL_SERVER_ERROR = 500;
    public static final int ERROR_CODE_IRCTC_LANDING_FAILURE = 405;
    public static final int ERROR_CODE_IRCTC_VALIDATION_FAILURE = 406;
    public static final int ERROR_CODE_REQUEST_TIMEOUT = 408;
    public static final int ERROR_CODE_THROTTLE = 429;
    public static final int ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN = 401;
    public static final int ERROR_CODE_UNPROCESSABLE_CONTENT = 422;

    @NotNull
    public static final r INSTANCE = new r();

    @NotNull
    public static final String MESSAGE_NULL_RESPONSE_BODY = "null_response_body";

    @NotNull
    public static final String MESSAGE_UNSUCCESSFUL_RESPONSE = "unsuccessful_response";

    private r() {
    }

    public static g a(r rVar, Response response, Object obj, ResponseBody responseBody, int i2) {
        String str;
        if ((i2 & 1) != 0) {
            response = null;
        }
        if ((i2 & 2) != 0) {
            obj = null;
        }
        if ((i2 & 4) != 0) {
            responseBody = null;
        }
        int i3 = i2 & 8;
        String str2 = MESSAGE_NULL_RESPONSE_BODY;
        String str3 = i3 != 0 ? null : MESSAGE_NULL_RESPONSE_BODY;
        rVar.getClass();
        if (str3 == null) {
            if (obj != null || responseBody != null) {
                str2 = MESSAGE_UNSUCCESSFUL_RESPONSE;
            }
            str = str2;
        } else {
            str = str3;
        }
        return new g(new in.swiggy.android.tejas.commons.error.q(str, null, null, null, null, 30), null, obj == null ? responseBody : obj, response != null ? Integer.valueOf(response.code()) : null, response != null ? response.message() : null);
    }

    public static kotlinx.coroutines.flow.n d(r rVar, kotlinx.coroutines.flow.g gVar, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.tejas.coroutineUtils.d dVar, in.swiggy.android.tejas.coroutineUtils.b bVar, in.swiggy.android.tejas.coroutineUtils.c cVar2, CacheEvaluateResponseInfo cacheEvaluateResponseInfo, int i2) {
        if ((i2 & 4) != 0) {
            cVar = null;
        }
        if ((i2 & 8) != 0) {
            dVar = null;
        }
        if ((i2 & 16) != 0) {
            bVar = null;
        }
        in.swiggy.android.tejas.coroutineUtils.c cVar3 = (i2 & 32) != 0 ? null : cVar2;
        if ((i2 & 64) != 0) {
            cacheEvaluateResponseInfo = null;
        }
        rVar.getClass();
        gVar.getClass();
        return new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.f0(new ResponseTransformerManager$buildResponse$$inlined$transform$1(gVar, null, cacheEvaluateResponseInfo, true, bVar, cVar, dVar)), new ResponseTransformerManager$buildResponse$4(cVar3, null), 1);
    }

    public static kotlinx.coroutines.flow.n e(r rVar, kotlinx.coroutines.flow.f0 f0Var) {
        rVar.getClass();
        return new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.f0(new ResponseTransformerManager$buildResponseForInAppUpi$$inlined$transform$1(f0Var, null, true, null, null, null)), new ResponseTransformerManager$buildResponseForInAppUpi$2(null, null), 1);
    }

    public static kotlinx.coroutines.flow.n f(r rVar, kotlinx.coroutines.flow.f0 f0Var) {
        rVar.getClass();
        return new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.f0(new ResponseTransformerManager$buildResponseForOzone$$inlined$transform$1(f0Var, null, true, null, null, null)), new ResponseTransformerManager$buildResponseForOzone$2(null, null), 1);
    }

    public static f g(Response response) {
        response.getClass();
        Object objBody = response.body();
        if (response.code() == 503 || response.code() == 403) {
            return new g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(response.code()), null, 22);
        }
        if (response.code() == 429) {
            return new g(new in.swiggy.android.tejas.commons.error.o(), Integer.valueOf(response.code()), null, 22);
        }
        if (objBody == null || !response.isSuccessful()) {
            return new g(new in.swiggy.android.tejas.commons.error.q(objBody == null ? MESSAGE_NULL_RESPONSE_BODY : MESSAGE_UNSUCCESSFUL_RESPONSE, Integer.valueOf(response.code()), null, null, null, 28), null, null, 30);
        }
        return new h(6, (Integer) null, objBody);
    }

    public final f b(Response response, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        response.getClass();
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        Object objBody = response.body();
        if (response.code() == 503 || response.code() == 403) {
            return new g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(response.code()), null, 22);
        }
        if (response.code() == 429) {
            return new g(new in.swiggy.android.tejas.commons.error.o(), Integer.valueOf(response.code()), null, 22);
        }
        if (objBody != null && response.isSuccessful()) {
            if (cVar.shouldCheckForErrors(objBody)) {
                in.swiggy.android.tejas.commons.error.s sVar = (in.swiggy.android.tejas.commons.error.s) cVar3.transform(objBody);
                if (sVar != null) {
                    return new g(sVar, null, null, 30);
                }
            } else {
                Object objTransform = cVar2.transform(objBody);
                if (objTransform != null) {
                    return new h(6, (Integer) null, objTransform);
                }
            }
        }
        return a(this, response, objBody, null, 12);
    }

    public final f c(Response response, in.swiggy.android.tejas.commons.transformers.c cVar) {
        Object objTransform;
        response.getClass();
        cVar.getClass();
        Object objBody = response.body();
        if (response.code() == 503 || response.code() == 403) {
            return new g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(response.code()), null, 22);
        }
        if (response.code() == 429) {
            return new g(new in.swiggy.android.tejas.commons.error.o(), Integer.valueOf(response.code()), null, 22);
        }
        return (objBody == null || !response.isSuccessful() || (objTransform = cVar.transform(objBody)) == null) ? a(this, response, objBody, null, 12) : new h(6, (Integer) null, objTransform);
    }
}
