package io.ktor.client.plugins;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/ResponseException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class ResponseException extends IllegalStateException {
    public ResponseException(io.ktor.client.call.e eVar, String str) {
        eVar.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder("Bad response: ");
        sb.append(eVar);
        sb.append(". Text: \"");
        super(androidx.camera.camera2.internal.l.t(sb, str, '\"'));
    }
}
