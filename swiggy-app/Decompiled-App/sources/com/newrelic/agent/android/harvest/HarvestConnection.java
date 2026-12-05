package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import com.newrelic.agent.android.harvest.type.Harvestable;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.stats.TicToc;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Deflator;
import com.newrelic.agent.android.util.ExceptionHelper;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public class HarvestConnection implements HarvestErrorCodes, HarvestConfigurable {
    protected static final String COLLECTOR_CONNECT_URI = "/mobile/v5/connect";
    protected static final String COLLECTOR_DATA_URI = "/mobile/v3/data";
    private static final int MAX_PLAINTEXT_MESSAGE_SIZE = 512;
    private static final int READ_TIMEOUT_IN_SECONDS = 4;
    private static final int RESPONSE_BUFFER_SIZE = 8192;
    private static final int TIMEOUT_IN_SECONDS = 20;
    private String applicationToken;
    private String collectorHost;
    private ConnectInformation connectInformation;
    private long serverTimestamp;
    protected static final int CONNECTION_TIMEOUT = 20000;
    protected static final int READ_TIMEOUT = 4000;
    private final AgentLog log = AgentLogManager.getAgentLog();
    private boolean useSsl = true;
    protected Map<String, String> requestHeaders = new HashMap();

    private String getCollectorUri(String str) {
        return w.D("https://", this.collectorHost, str);
    }

    private void recordCollectorError(Exception exc) {
        this.log.error("HarvestConnection: Attempting to convert network exception " + exc.getClass().getName() + " to error code.");
        StatsEngine.get().inc("Supportability/AgentHealth/Collector/ResponseErrorCodes/" + ExceptionHelper.exceptionToErrorCode(exc));
    }

    public HttpURLConnection createConnectPost() {
        return createPost(getCollectorConnectUri());
    }

    public HttpURLConnection createDataPost() {
        return createPost(getCollectorDataUri());
    }

    public HttpURLConnection createPost(String str) {
        Exception e2;
        HttpURLConnection httpURLConnection;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
                httpURLConnection.setConnectTimeout(CONNECTION_TIMEOUT);
                httpURLConnection.setReadTimeout(READ_TIMEOUT);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestProperty(Constants.Network.APPLICATION_LICENSE_HEADER, this.applicationToken);
                httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
                String property = System.getProperty("http.agent");
                if (property != null && property.length() > 0) {
                    httpURLConnection.setRequestProperty(Constants.Network.USER_AGENT_HEADER, property);
                }
                long j2 = this.serverTimestamp;
                if (j2 != 0) {
                    httpURLConnection.setRequestProperty(Constants.Network.CONNECT_TIME_HEADER, Long.valueOf(j2).toString());
                }
                for (Map.Entry<String, String> entry : this.requestHeaders.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                return httpURLConnection;
            } catch (Exception e3) {
                e2 = e3;
                StatsEngine.get().inc("Supportability/AgentHealth/Collector/Connection/Errors");
                this.log.error("Failed to create data POST: " + e2.getMessage());
                return httpURLConnection;
            }
        } catch (Exception e4) {
            e2 = e4;
            httpURLConnection = null;
        }
    }

    public String getCollectorConnectUri() {
        return getCollectorUri(COLLECTOR_CONNECT_URI);
    }

    public String getCollectorDataUri() {
        return getCollectorUri(COLLECTOR_DATA_URI);
    }

    public String readResponse(HttpURLConnection httpURLConnection) throws IOException {
        try {
            return readStream(httpURLConnection.getInputStream());
        } catch (IOException unused) {
            return readStream(httpURLConnection.getErrorStream());
        }
    }

    public String readStream(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        if (inputStream != null) {
            char[] cArr = new char[8192];
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                try {
                    int i2 = bufferedReader.read(cArr);
                    if (i2 < 0) {
                        break;
                    }
                    sb.append(cArr, 0, i2);
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            bufferedReader.close();
        }
        return sb.toString();
    }

    public HarvestResponse send(HttpURLConnection httpURLConnection, String str) {
        HarvestResponse harvestResponse = new HarvestResponse();
        String str2 = str.length() <= 512 ? "identity" : Constants.Network.Encoding.DEFLATE;
        try {
            try {
                try {
                    TicToc ticToc = new TicToc();
                    ticToc.tic();
                    ByteBuffer byteBufferWrap = Constants.Network.Encoding.DEFLATE.equals(str2.toLowerCase()) ? ByteBuffer.wrap(Deflator.deflate(str.getBytes())) : ByteBuffer.wrap(str.getBytes());
                    try {
                        httpURLConnection.setFixedLengthStreamingMode(byteBufferWrap.array().length);
                        httpURLConnection.setRequestProperty("Content-Encoding", str2);
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        try {
                            bufferedOutputStream.write(byteBufferWrap.array());
                            bufferedOutputStream.close();
                            harvestResponse.setResponseTime(ticToc.toc());
                            harvestResponse.setStatusCode(httpURLConnection.getResponseCode());
                            harvestResponse.setResponseBody(readResponse(httpURLConnection));
                            DeviceInformation deviceInformation = Agent.getDeviceInformation();
                            String strReplace = MetricNames.SUPPORTABILITY_SUBDESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, deviceInformation.getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR);
                            if (httpURLConnection.getURL().getFile().contains(COLLECTOR_CONNECT_URI)) {
                                strReplace = strReplace.replace(MetricNames.TAG_SUBDESTINATION, "connect");
                            } else if (httpURLConnection.getURL().getFile().contains(COLLECTOR_DATA_URI)) {
                                strReplace = strReplace.replace(MetricNames.TAG_SUBDESTINATION, "data");
                            }
                            StatsEngine.get().sampleMetricDataUsage(strReplace, byteBufferWrap.array().length, harvestResponse.getResponseBody() == null ? b.DEFAULT_ASPECT_RATIO : harvestResponse.getResponseBody().length());
                            if (byteBufferWrap.array().length > Constants.Network.MAX_PAYLOAD_SIZE) {
                                String strReplace2 = MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, deviceInformation.getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR);
                                if (httpURLConnection.getURL().getFile().contains(COLLECTOR_CONNECT_URI)) {
                                    strReplace2 = strReplace2.replace(MetricNames.TAG_SUBDESTINATION, "connect");
                                } else if (httpURLConnection.getURL().getFile().contains(COLLECTOR_DATA_URI)) {
                                    strReplace2 = strReplace2.replace(MetricNames.TAG_SUBDESTINATION, "data");
                                }
                                StatsEngine.notice().inc(strReplace2);
                                this.log.error("Unable to send harvest data because payload is larger than 1 MB, harvest data will be discarded.");
                            }
                            httpURLConnection.disconnect();
                            return harvestResponse;
                        } catch (Throwable th) {
                            try {
                                bufferedOutputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        this.log.error("Failed to retrieve collector response: " + e.getMessage());
                        recordCollectorError(e);
                        httpURLConnection.disconnect();
                        return harvestResponse;
                    }
                } catch (Throwable th3) {
                    httpURLConnection.disconnect();
                    throw th3;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Exception e4) {
            this.log.error("Failed to send POST to collector: " + e4.getMessage());
            recordCollectorError(e4);
            httpURLConnection.disconnect();
            return null;
        }
    }

    public HarvestResponse sendConnect() {
        if (this.connectInformation == null) {
            a.w();
            return null;
        }
        HttpURLConnection httpURLConnectionCreateConnectPost = createConnectPost();
        if (httpURLConnectionCreateConnectPost == null) {
            this.log.error("Failed to create connect POST");
            return null;
        }
        TicToc ticToc = new TicToc();
        ticToc.tic();
        HarvestResponse harvestResponseSend = send(httpURLConnectionCreateConnectPost, this.connectInformation.toJsonString());
        StatsEngine.get().sampleTimeMs("Supportability/AgentHealth/Collector/Connect", ticToc.toc());
        return harvestResponseSend;
    }

    public HarvestResponse sendData(String str) {
        if (str == null) {
            a.w();
            return null;
        }
        HttpURLConnection httpURLConnectionCreateDataPost = createDataPost();
        if (httpURLConnectionCreateDataPost != null) {
            return send(httpURLConnectionCreateDataPost, str);
        }
        this.log.error("Failed to create data POST");
        return null;
    }

    public void setApplicationToken(String str) {
        this.applicationToken = str;
    }

    public void setCollectorHost(String str) {
        this.collectorHost = str;
    }

    public void setConnectInformation(ConnectInformation connectInformation) {
        this.connectInformation = connectInformation;
    }

    public void setRequestHeaderMap(Map<String, String> map) {
        this.requestHeaders = map;
    }

    public void setServerTimestamp(long j2) {
        this.log.debug("Setting server timestamp: " + j2);
        this.serverTimestamp = j2;
    }

    public void updateConfiguration(AgentConfiguration agentConfiguration) {
        setApplicationToken(agentConfiguration.getApplicationToken());
        setCollectorHost(agentConfiguration.getCollectorHost());
        useSsl(agentConfiguration.useSsl());
    }

    public void useSsl(boolean z) {
        if (!z) {
            this.log.error("Unencrypted http requests are no longer supported");
        }
        this.useSsl = true;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestConfigurable
    public void updateConfiguration(HarvestConfiguration harvestConfiguration) {
        setServerTimestamp(harvestConfiguration.getServer_timestamp());
        setRequestHeaderMap(harvestConfiguration.getRequest_headers_map());
    }

    public HarvestResponse sendData(Harvestable harvestable) {
        return sendData(harvestable.toJsonString());
    }
}
