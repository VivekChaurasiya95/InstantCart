package com.newrelic.agent.android.instrumentation.okhttp3;

import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.HttpHeaders;
import com.newrelic.agent.android.TaskQueue;
import com.newrelic.agent.android.api.common.TransactionData;
import com.newrelic.agent.android.distributedtracing.TraceContext;
import com.newrelic.agent.android.distributedtracing.TraceHeader;
import com.newrelic.agent.android.harvest.HarvestConfiguration;
import com.newrelic.agent.android.instrumentation.TransactionState;
import com.newrelic.agent.android.instrumentation.TransactionStateUtil;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.measurement.HttpTransactionMeasurement;
import com.newrelic.agent.android.util.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class OkHttp3TransactionStateUtil extends TransactionStateUtil {
    public static void addHeadersAsCustomAttribute(TransactionState transactionState, Request request) {
        HashMap map = new HashMap();
        for (String str : HttpHeaders.getInstance().getHttpHeaders()) {
            String str2 = request.getHeaders().get(str);
            if (str2 != null) {
                map.put(HttpHeaders.translateApolloHeader(str), str2);
            }
        }
        transactionState.setParams(map);
    }

    public static Response addTransactionAndErrorData(TransactionState transactionState, Response response) {
        TransactionData transactionDataEnd = transactionState.end();
        if (transactionDataEnd != null) {
            if (response != null && transactionState.isErrorOrFailure()) {
                String strHeader = response.header(Constants.Network.CONTENT_TYPE_HEADER);
                TreeMap treeMap = new TreeMap();
                if (strHeader != null && !strHeader.isEmpty()) {
                    treeMap.put("content_type", strHeader);
                }
                long bytesReceived = transactionState.getBytesReceived();
                StringBuilder sb = new StringBuilder();
                sb.append(bytesReceived);
                treeMap.put(Constants.Transactions.CONTENT_LENGTH, sb.toString());
                String message = "";
                try {
                    long jExhaustiveContentLength = exhaustiveContentLength(response);
                    if (jExhaustiveContentLength > 0) {
                        long jMin = Math.min(jExhaustiveContentLength, 4096L);
                        message = response.peekBody(jMin).string();
                        if (message.length() > 4096) {
                            message = message.substring(0, 4096);
                            TransactionStateUtil.log.debug("Response body truncated to 4096 characters");
                        }
                        if (jExhaustiveContentLength > jMin) {
                            TransactionStateUtil.log.debug("Error response body truncated from " + jExhaustiveContentLength + " to " + jMin + " bytes");
                        }
                    }
                } catch (Exception e2) {
                    AgentLog agentLog = TransactionStateUtil.log;
                    agentLog.debug("Failed to read error response body: " + e2.getMessage());
                    if (response.getMessage() != null) {
                        agentLog.debug("Using response message as fallback");
                        message = response.getMessage();
                        if (message.length() > 4096) {
                            message = message.substring(0, 4096);
                        }
                    }
                }
                transactionDataEnd.setResponseBody(message);
                transactionDataEnd.getParams().putAll(treeMap);
            }
            TaskQueue.queue(new HttpTransactionMeasurement(transactionDataEnd));
            setDistributedTraceHeaders(transactionState, response);
        }
        return response;
    }

    private static long exhaustiveContentLength(Response response) {
        long contentLength = -1;
        if (response != null) {
            contentLength = response.getBody() != null ? response.getBody().getContentLength() : -1L;
            if (contentLength < 0) {
                String strHeader = response.header(Constants.Network.CONTENT_LENGTH_HEADER);
                if (strHeader == null || strHeader.length() <= 0) {
                    Response networkResponse = response.getNetworkResponse();
                    if (networkResponse != null) {
                        String strHeader2 = networkResponse.header(Constants.Network.CONTENT_LENGTH_HEADER);
                        if (strHeader2 != null && strHeader2.length() > 0) {
                            try {
                                return Long.parseLong(strHeader2);
                            } catch (NumberFormatException e2) {
                                TransactionStateUtil.log.debug("Failed to parse network response content length: ".concat(String.valueOf(e2)));
                            }
                        } else if (networkResponse.getBody() != null) {
                            return networkResponse.getBody().getContentLength();
                        }
                    } else {
                        TransactionStateUtil.log.debug("No network response available, content length unknown");
                    }
                } else {
                    try {
                        return Long.parseLong(strHeader);
                    } catch (NumberFormatException e3) {
                        TransactionStateUtil.log.debug("Failed to parse content length: ".concat(String.valueOf(e3)));
                    }
                }
            }
        }
        return contentLength;
    }

    public static void inspectAndInstrument(TransactionState transactionState, Request request) {
        if (request == null) {
            TransactionStateUtil.log.debug("Missing request");
            return;
        }
        TransactionStateUtil.inspectAndInstrument(transactionState, request.getUrl().getUrl(), request.getMethod());
        try {
            RequestBody body = request.getBody();
            if (body == null || body.contentLength() <= 0) {
                return;
            }
            transactionState.setBytesSent(body.contentLength());
        } catch (IOException e2) {
            TransactionStateUtil.log.debug("Could not determine request length: ".concat(String.valueOf(e2)));
        }
    }

    public static Response inspectAndInstrumentResponse(TransactionState transactionState, Response response) {
        String strHeader;
        int code;
        long jExhaustiveContentLength;
        long j2 = 0;
        if (response == null) {
            TransactionStateUtil.log.debug("Missing response");
            strHeader = "";
            code = 500;
        } else {
            Request request = response.getRequest();
            addHeadersAsCustomAttribute(transactionState, request);
            if (request != null && request.getUrl() != null) {
                String url = request.getUrl().getUrl();
                if (!url.isEmpty()) {
                    TransactionStateUtil.inspectAndInstrument(transactionState, url, request.getMethod());
                }
            }
            strHeader = response.header(Constants.Network.APP_DATA_HEADER);
            code = response.getCode();
            try {
                jExhaustiveContentLength = exhaustiveContentLength(response);
            } catch (Exception unused) {
                jExhaustiveContentLength = 0;
            }
            if (jExhaustiveContentLength < 0) {
                TransactionStateUtil.log.debug("OkHttp3TransactionStateUtil: Missing body or content length");
            }
            j2 = jExhaustiveContentLength;
        }
        TransactionStateUtil.inspectAndInstrumentResponse(transactionState, strHeader, (int) j2, code);
        return addTransactionAndErrorData(transactionState, response);
    }

    public static Response setDistributedTraceHeaders(TransactionState transactionState, Response response) {
        if (FeatureFlag.featureEnabled(FeatureFlag.DistributedTracing) && !HarvestConfiguration.getDefaultHarvestConfiguration().getAccount_id().isEmpty()) {
            try {
                Response.Builder builderNewBuilder = response.newBuilder();
                TraceContext trace = transactionState.getTrace();
                if (trace != null) {
                    Headers headers = response.getHeaders();
                    for (TraceHeader traceHeader : trace.getHeaders()) {
                        if (headers.get(traceHeader.getHeaderName()) == null) {
                            builderNewBuilder = builderNewBuilder.addHeader(traceHeader.getHeaderName(), traceHeader.getHeaderValue());
                        }
                    }
                }
                return builderNewBuilder.build();
            } catch (Exception e2) {
                TransactionStateUtil.log.error("setDistributedTraceHeaders: Unable to add trace headers. ", e2);
                TraceContext.reportSupportabilityExceptionMetric(e2);
            }
        }
        return response;
    }

    public static Request setDistributedTraceHeaders(TransactionState transactionState, Request request) {
        if (FeatureFlag.featureEnabled(FeatureFlag.DistributedTracing) && !HarvestConfiguration.getDefaultHarvestConfiguration().getAccount_id().isEmpty()) {
            try {
                Request.Builder builderNewBuilder = request.newBuilder();
                TraceContext trace = transactionState.getTrace();
                if (trace != null) {
                    for (TraceHeader traceHeader : trace.getHeaders()) {
                        builderNewBuilder = builderNewBuilder.header(traceHeader.getHeaderName(), traceHeader.getHeaderValue());
                    }
                    TraceContext.reportSupportabilityMetrics();
                }
                return builderNewBuilder.build();
            } catch (Exception e2) {
                TransactionStateUtil.log.error("setDistributedTraceHeaders: Unable to add trace headers. ", e2);
                TraceContext.reportSupportabilityExceptionMetric(e2);
            }
        }
        return request;
    }
}
