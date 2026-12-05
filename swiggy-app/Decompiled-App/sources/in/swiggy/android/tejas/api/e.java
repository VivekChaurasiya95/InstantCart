package in.swiggy.android.tejas.api;

import in.swiggy.android.commons.utils.k;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    public static k a(Response response, in.swiggy.android.perfkit.perfprofiling.network.a aVar, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        if (d(response)) {
            return k.a((BaseException) aVar.apply(b.a(response)));
        }
        in.swiggy.android.tejas.api.models.b bVar = (in.swiggy.android.tejas.api.models.b) response.body();
        in.swiggy.android.tejas.commons.api.models.a aVar2 = bVar != null ? (in.swiggy.android.tejas.commons.api.models.a) bVar.getData() : null;
        BaseException baseException = (cVar3 == null || aVar2 == null || !cVar.shouldCheckForErrors(aVar2)) ? null : (BaseException) cVar3.transform(aVar2);
        if (aVar2 == null) {
            return k.a((BaseException) aVar.apply(new androidx.core.util.b("KEY_NO_CONTENT", null)));
        }
        Object data = aVar2.getData();
        return new k(new in.swiggy.android.tejas.api.models.d(baseException, data != null ? cVar2.transform(data) : null), null);
    }

    public static k b(Response response, in.swiggy.android.perfkit.perfprofiling.network.a aVar, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        if (d(response)) {
            return k.a((BaseException) aVar.apply(b.a(response)));
        }
        in.swiggy.android.tejas.commons.api.models.a aVar2 = (in.swiggy.android.tejas.commons.api.models.a) response.body();
        BaseException baseException = (cVar3 == null || aVar2 == null || !cVar.shouldCheckForErrors(aVar2)) ? null : (BaseException) cVar3.transform(aVar2);
        if (aVar2 == null) {
            return k.a((BaseException) aVar.apply(new androidx.core.util.b("KEY_NO_CONTENT", null)));
        }
        Object data = aVar2.getData();
        return new k(new in.swiggy.android.tejas.api.models.d(baseException, data != null ? cVar2.transform(data) : null), null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    public static k c(Response response, in.swiggy.android.perfkit.perfprofiling.network.a aVar, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        in.swiggy.android.tejas.commons.api.models.a aVar2;
        if (d(response)) {
            return k.a((BaseException) aVar.apply(b.a(response)));
        }
        in.swiggy.android.tejas.api.models.c cVar4 = (in.swiggy.android.tejas.api.models.c) response.body();
        if (cVar4 == null) {
            aVar2 = null;
        } else if (cVar4.getData() != null) {
            aVar2 = new in.swiggy.android.tejas.commons.api.models.a(cVar4.getErrorCode(), cVar4.getStatusCode(), cVar4.getStatusTitle(), cVar4.getStatusMessage(), cVar4.getTid(), cVar4.getSid(), cVar4.getData());
        } else if (cVar4.getRawData() != null) {
            aVar2 = (in.swiggy.android.tejas.commons.api.models.a) cVar4.getRawData();
        } else {
            aVar2 = null;
        }
        BaseException baseException = (cVar3 == null || aVar2 == null || !cVar.shouldCheckForErrors(aVar2)) ? null : (BaseException) cVar3.transform(aVar2);
        if (aVar2 == null) {
            return k.a((BaseException) aVar.apply(new androidx.core.util.b("KEY_NO_CONTENT", null)));
        }
        Object data = aVar2.getData();
        return new k(new in.swiggy.android.tejas.api.models.d(baseException, data != null ? cVar2.transform(data) : null), null);
    }

    public static boolean d(Response response) {
        return !response.isSuccessful() || response.code() == 204;
    }
}
