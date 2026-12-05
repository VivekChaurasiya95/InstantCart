package io.ktor.client.call;

import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.text.r;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/call/NoTransformationFoundException;", "Ljava/lang/UnsupportedOperationException;", "Lkotlin/UnsupportedOperationException;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NoTransformationFoundException extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85810a;

    public NoTransformationFoundException(e eVar, f fVar, f fVar2) {
        this.f85810a = r.c("\n        Expected response body of the type '" + fVar2 + "' but was '" + fVar + "'\n        In response from `" + eVar.J2().c().getUrl() + "`\n        Response status `" + eVar.d() + "`\n        Response header `ContentType: " + eVar.getHeaders().get(Constants.Network.CONTENT_TYPE_HEADER) + "` \n        Request header `Accept: " + eVar.J2().c().getHeaders().get("Accept") + "`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f85810a;
    }
}
