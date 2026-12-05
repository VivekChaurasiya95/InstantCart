package com.newrelic.agent.android.instrumentation;

import com.newrelic.agent.android.TaskQueue;
import com.newrelic.agent.android.api.common.TransactionData;
import com.newrelic.agent.android.measurement.HttpTransactionMeasurement;
import in.swiggy.android.analytics.newrelic.models.b;
import in.swiggy.android.feature.logout.a;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class URLConnectionInstrumentation {
    private URLConnectionInstrumentation() {
    }

    public static void httpClientError(TransactionState transactionState, Exception exc) {
        if (transactionState.isComplete()) {
            return;
        }
        TransactionStateUtil.setErrorCodeFromException(transactionState, exc);
        TransactionData transactionDataEnd = transactionState.end();
        if (transactionDataEnd != null) {
            transactionDataEnd.setResponseBody(exc.toString());
            TaskQueue.queue(new HttpTransactionMeasurement(transactionDataEnd));
        }
    }

    @WrapReturn(className = "java/net/URL", methodDesc = "()Ljava/net/URLConnection;", methodName = "openConnection")
    public static URLConnection openConnection(URLConnection uRLConnection) {
        String string = uRLConnection.getURL().toString();
        string.getClass();
        b bVar = a.f49545c;
        if (!a.M(bVar != null ? bVar.getMobileRequests() : null, string)) {
            if (uRLConnection instanceof HttpsURLConnection) {
                return new HttpsURLConnectionExtension((HttpsURLConnection) uRLConnection);
            }
            if (uRLConnection instanceof HttpURLConnection) {
                return new HttpURLConnectionExtension((HttpURLConnection) uRLConnection);
            }
        }
        return uRLConnection;
    }

    @WrapReturn(className = "java/net/URL", methodDesc = "(Ljava/net/Proxy;)Ljava/net/URLConnection;", methodName = "openConnection")
    public static URLConnection openConnectionWithProxy(URLConnection uRLConnection) {
        String string = uRLConnection.getURL().toString();
        string.getClass();
        b bVar = a.f49545c;
        if (!a.M(bVar != null ? bVar.getMobileRequests() : null, string)) {
            if (uRLConnection instanceof HttpsURLConnection) {
                return new HttpsURLConnectionExtension((HttpsURLConnection) uRLConnection);
            }
            if (uRLConnection instanceof HttpURLConnection) {
                return new HttpURLConnectionExtension((HttpURLConnection) uRLConnection);
            }
        }
        return uRLConnection;
    }
}
