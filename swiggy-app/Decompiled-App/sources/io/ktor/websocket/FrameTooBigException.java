package io.ktor.websocket;

import kotlin.Metadata;
import kotlinx.coroutines.w;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/FrameTooBigException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlinx/coroutines/w;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FrameTooBigException extends Exception implements w {
    @Override // kotlinx.coroutines.w
    public final Throwable a() {
        return new FrameTooBigException(this);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Frame is too big".concat(": 0");
    }
}
