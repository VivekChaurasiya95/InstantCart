package in.swiggy.swiggylytics.core.utils;

import java.io.IOException;
import kotlin.Metadata;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.g;
import okio.i0;
import okio.t;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/GzipUtils;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GzipUtils {
    /* JADX WARN: Type inference failed for: r0v0, types: [in.swiggy.swiggylytics.core.utils.GzipUtils$gzip$1] */
    public static GzipUtils$gzip$1 a(final RequestBody requestBody) {
        return new RequestBody() { // from class: in.swiggy.swiggylytics.core.utils.GzipUtils$gzip$1
            @Override // okhttp3.RequestBody
            public final long contentLength() {
                return -1L;
            }

            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: contentType */
            public final MediaType get$contentType() {
                return requestBody.get$contentType();
            }

            @Override // okhttp3.RequestBody
            public final void writeTo(g gVar) throws IOException {
                gVar.getClass();
                i0 i0Var = new i0(new t(gVar));
                requestBody.writeTo(i0Var);
                i0Var.close();
            }
        };
    }
}
