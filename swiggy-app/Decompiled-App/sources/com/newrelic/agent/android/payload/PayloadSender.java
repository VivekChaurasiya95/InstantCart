package com.newrelic.agent.android.payload;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.stats.TicToc;
import com.newrelic.agent.android.util.Streams;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public abstract class PayloadSender implements Callable<PayloadSender> {
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    protected final AgentConfiguration agentConfiguration;
    protected Payload payload;
    protected int responseCode;
    protected final TicToc timer;

    /* JADX INFO: loaded from: classes4.dex */
    public interface CompletionHandler {
        default void onException(PayloadSender payloadSender, Exception exc) {
        }

        default void onResponse(PayloadSender payloadSender) {
        }
    }

    public PayloadSender(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
        this.timer = new TicToc().tic();
        this.responseCode = 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0051: INVOKE (r1 I:java.net.HttpURLConnection) VIRTUAL call: java.net.HttpURLConnection.disconnect():void A[Catch: Exception -> 0x0048, MD:():void (c)] (LINE:82), block:B:27:0x0051 */
    @Override // java.util.concurrent.Callable
    public PayloadSender call() throws Exception {
        HttpURLConnection httpURLConnectionDisconnect;
        try {
            try {
                byte[] bytes = getPayload().getBytes();
                HttpURLConnection connection = getConnection();
                try {
                    this.timer.tic();
                    connection.connect();
                    if (connection.getDoOutput()) {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(connection.getOutputStream());
                        try {
                            bufferedOutputStream.write(bytes);
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    this.responseCode = connection.getResponseCode();
                    onRequestResponse(connection);
                    connection.disconnect();
                    return this;
                } catch (Exception e2) {
                    onRequestException(e2);
                    connection.disconnect();
                    return this;
                }
            } catch (Throwable th3) {
                httpURLConnectionDisconnect.disconnect();
                throw th3;
            }
        } catch (Exception e3) {
            onFailedUpload("Unable to upload payload [" + this.payload.getUuid() + "]  to New Relic, will try again later. " + String.valueOf(e3));
            return this;
        }
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof PayloadSender) && getPayload() == ((PayloadSender) obj).getPayload();
    }

    public URI getCollectorURI() {
        return URI.create(getProtocol() + this.agentConfiguration.getCollectorHost());
    }

    public abstract HttpURLConnection getConnection() throws IOException;

    public Payload getPayload() {
        return this.payload;
    }

    public int getPayloadSize() {
        return this.payload.getBytes().length;
    }

    public String getProtocol() {
        return "https://";
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public boolean isSuccessfulResponse() {
        int i2 = this.responseCode;
        return i2 == 200 || i2 == 202 || i2 == 500;
    }

    public void onFailedUpload(String str) {
        log.error(str);
    }

    public void onRequestContent(String str) {
    }

    public void onRequestException(Exception exc) {
        onFailedUpload("Payload [" + this.payload.getUuid() + "] upload failed: " + String.valueOf(exc));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    public void onRequestResponse(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream;
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 202) {
            if (httpURLConnection.getDoInput() && (inputStream = httpURLConnection.getInputStream()) != null) {
                onRequestContent(readStream(inputStream, inputStream.available()));
            }
        } else if (responseCode == 403) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "Payload [", this.payload.getUuid(), "] was rejected and will be deleted - Response code [", "]"));
        } else if (responseCode == 408) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] has timed out (will try again later) - Response code [", "]"));
        } else if (responseCode == 413) {
            onFailedUpload("The request was rejected due to payload size limits - Response code [" + responseCode + "]");
        } else if (responseCode == 429) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "The request to submit the payload [", this.payload.getUuid(), "] was throttled (will try again later) - Response code [", "]"));
        } else if (responseCode != 500) {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "Something went wrong while submitting the payload [", this.payload.getUuid(), "] (will try again later) - Response code [", "]"));
        } else {
            onFailedUpload(androidx.compose.ui.unit.a.j(responseCode, "Payload [", this.payload.getUuid(), "] was rejected and will be deleted - Response code [", "]"));
        }
        AgentLog agentLog = log;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.timer.duration(), "Payload [", this.payload.getUuid(), "] delivery took ");
        sbO.append("ms");
        agentLog.debug(sbO.toString());
    }

    public String readStream(InputStream inputStream, int i2) throws IOException {
        String strSlurpString = Streams.slurpString(inputStream, StandardCharsets.UTF_8.toString());
        if (i2 < strSlurpString.length()) {
            strSlurpString.substring(0, i2);
        }
        return strSlurpString;
    }

    public void setPayload(byte[] bArr) {
        this.payload.putBytes(bArr);
    }

    public boolean shouldRetry() {
        return false;
    }

    public boolean shouldUploadOpportunistically() {
        return Agent.hasReachableNetworkConnection(null);
    }

    public PayloadSender(Payload payload, AgentConfiguration agentConfiguration) {
        this(agentConfiguration);
        this.payload = payload;
    }

    public PayloadSender(byte[] bArr, AgentConfiguration agentConfiguration) {
        this(agentConfiguration);
        this.payload = new Payload(bArr);
    }
}
