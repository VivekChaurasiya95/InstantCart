package io.ktor.client.engine.okhttp;

import kotlin.Metadata;
import kotlinx.coroutines.w;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/engine/okhttp/UnsupportedFrameTypeException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "Lkotlinx/coroutines/w;", "ktor-client-okhttp"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UnsupportedFrameTypeException extends IllegalArgumentException implements w {
    @Override // kotlinx.coroutines.w
    public final Throwable a() {
        Object obj = null;
        obj.getClass();
        new UnsupportedFrameTypeException("Unsupported frame type: " + ((Object) null));
        throw null;
    }
}
