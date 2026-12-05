package in.swiggy.android.tejas.network.retrofit.interceptors;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.i0;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends RequestBody {
    final /* synthetic */ RequestBody $body;

    public j(RequestBody requestBody) {
        this.$body = requestBody;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return -1L;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType getContentType() {
        return this.$body.getContentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(okio.g gVar) throws IOException {
        gVar.getClass();
        i0 i0Var = new i0(new okio.t(gVar));
        this.$body.writeTo(i0Var);
        i0Var.close();
    }
}
