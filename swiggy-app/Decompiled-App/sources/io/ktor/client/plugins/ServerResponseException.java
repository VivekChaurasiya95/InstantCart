package io.ktor.client.plugins;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/ServerResponseException;", "Lio/ktor/client/plugins/ResponseException;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ServerResponseException extends ResponseException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85966a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerResponseException(io.ktor.client.call.e eVar, String str) {
        super(eVar, str);
        eVar.getClass();
        str.getClass();
        this.f85966a = "Server error(" + eVar.J2().c().getMethod().f86213a + SafeJsonPrimitive.NULL_CHAR + eVar.J2().c().getUrl() + ComposeSessionReplayConstants.Formats.COLON_SPACE + eVar.d() + ". Text: \"" + str + '\"';
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f85966a;
    }
}
