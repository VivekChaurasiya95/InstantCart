package io.ktor.client.plugins;

import java.io.IOException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/HttpRequestTimeoutException;", "Ljava/io/IOException;", "Lkotlinx/io/IOException;", "Lkotlinx/coroutines/w;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HttpRequestTimeoutException extends IOException implements kotlinx.coroutines.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85949a;
    public final Long b;

    public HttpRequestTimeoutException(String str, Long l2, Throwable th) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Request timeout has expired [url=");
        sb.append(str);
        sb.append(", request_timeout=");
        super(androidx.activity.a.o(sb, l2 == null ? "unknown" : l2, " ms]"), th);
        this.f85949a = str;
        this.b = l2;
    }

    @Override // kotlinx.coroutines.w
    public final Throwable a() {
        return new HttpRequestTimeoutException(this.f85949a, this.b, getCause());
    }
}
