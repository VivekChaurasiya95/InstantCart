package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HttpRequestRetryKt$HttpRequestRetry$1 extends FunctionReferenceImpl implements Function0<w> {
    public static final /* synthetic */ int b = 0;

    public HttpRequestRetryKt$HttpRequestRetry$1() {
        super(0, w.class, "<init>", "<init>()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w wVar = new w();
        new HttpRequestRetryConfig$delay$1(2, null);
        new io.ktor.client.engine.i(new u(wVar), 1);
        return wVar;
    }
}
