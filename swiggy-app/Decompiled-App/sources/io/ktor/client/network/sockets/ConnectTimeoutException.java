package io.ktor.client.network.sockets;

import java.io.IOException;
import java.net.ConnectException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/network/sockets/ConnectTimeoutException;", "Ljava/net/ConnectException;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ConnectTimeoutException extends ConnectException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f85880a;

    public ConnectTimeoutException(String str, IOException iOException) {
        super(str);
        this.f85880a = iOException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f85880a;
    }
}
