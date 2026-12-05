package com.newrelic.agent.android.instrumentation.okhttp3;

import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.HttpHeaders;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.ReplaceCallSite;
import com.newrelic.agent.android.instrumentation.TransactionState;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import defpackage.w;
import in.swiggy.android.analytics.newrelic.models.b;
import in.swiggy.android.feature.logout.a;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;

/* JADX INFO: loaded from: classes.dex */
public class OkHttp3Instrumentation {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    static NewRelicWebSocketListener webSocketListener = new NewRelicWebSocketListener();

    public static class NewRelicInterceptor implements Interceptor {
        private final TransactionState transactionState;

        public NewRelicInterceptor(TransactionState transactionState) {
            this.transactionState = transactionState;
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            Request request = chain.request();
            String string = request.getUrl().getUrl();
            OkHttp3Instrumentation.log.debug("New Relic interceptor capturing final URL: " + string);
            TransactionState transactionState = this.transactionState;
            if (transactionState != null) {
                transactionState.setUrl(string);
            }
            return chain.proceed(request);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class OkHttp35 {
        @ReplaceCallSite
        public static Call newWebSocketCall(Internal internal, OkHttpClient okHttpClient, Request request) {
            OkHttp3Instrumentation.setWebSocketListener(okHttpClient, request);
            try {
                Method method = Internal.class.getMethod("newWebSocketCall", OkHttpClient.class, Request.class);
                if (method == null) {
                    OkHttp3Instrumentation.logReflectionError("newWebSocketCall(Lokhttp3/OkHttpClient;Lokhttp3/Request;)Lokhttp3/Call;");
                    return null;
                }
                TransactionState transactionState = new TransactionState();
                if (!FeatureFlag.featureEnabled(FeatureFlag.DistributedTracing)) {
                    return new CallExtension(okHttpClient, request, (Call) method.invoke(internal, okHttpClient, request), transactionState);
                }
                transactionState.setTrace(DistributedTracing.getInstance().startTrace(transactionState));
                Request distributedTraceHeaders = OkHttp3TransactionStateUtil.setDistributedTraceHeaders(transactionState, request);
                return new CallExtension(okHttpClient, distributedTraceHeaders, (Call) method.invoke(internal, okHttpClient, distributedTraceHeaders), transactionState);
            } catch (Exception e2) {
                OkHttp3Instrumentation.log.error("OkHttp3Instrumentation: " + e2.getMessage());
                return null;
            }
        }

        @ReplaceCallSite
        public static void setCallWebSocket(Internal internal, Call call) {
            try {
                if (call instanceof CallExtension) {
                    call = ((CallExtension) call).getImpl();
                }
                Method method = Internal.class.getMethod("setCallWebSocket", Call.class);
                if (method != null) {
                    method.invoke(internal, call);
                } else {
                    OkHttp3Instrumentation.logReflectionError("setCallWebSocket(Lokhttp3/Call;)V");
                }
            } catch (Exception e2) {
                OkHttp3Instrumentation.log.error("OkHttp3Instrumentation: " + e2.getMessage());
            }
        }
    }

    private OkHttp3Instrumentation() {
    }

    private static void addHeadersAsCustomAttribute(TransactionState transactionState, Request request) {
        HashMap map = new HashMap();
        for (String str : new HashSet(HttpHeaders.getInstance().getHttpHeaders())) {
            String str2 = request.getHeaders().get(str);
            if (str2 != null) {
                map.put(HttpHeaders.translateApolloHeader(str), str2);
            }
        }
        transactionState.setParams(map);
    }

    private static OkHttpClient addNewRelicInterceptor(OkHttpClient okHttpClient, TransactionState transactionState) {
        try {
            Iterator<Interceptor> it = okHttpClient.interceptors().iterator();
            while (it.hasNext()) {
                if (it.next() instanceof NewRelicInterceptor) {
                    log.debug("New Relic interceptor already present");
                    return okHttpClient;
                }
            }
            OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
            if (builderNewBuilder.interceptors().isEmpty()) {
                return okHttpClient;
            }
            builderNewBuilder.addInterceptor(new NewRelicInterceptor(transactionState));
            return builderNewBuilder.build();
        } catch (Exception e2) {
            log.error("Failed to add New Relic interceptor: " + e2.getMessage());
            return okHttpClient;
        }
    }

    @ReplaceCallSite
    public static Response.Builder body(Response.Builder builder, ResponseBody responseBody) {
        return new ResponseBuilderExtension(builder).body(responseBody);
    }

    @ReplaceCallSite
    public static Request build(Request.Builder builder) {
        return new RequestBuilderExtension(builder).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logReflectionError(String str) {
        String property = System.getProperty("line.separator");
        AgentLog agentLog = log;
        StringBuilder sbW = w.w("Unable to resolve method \"", str, "\".", property, "This is usually due to building the app with unsupported OkHttp versions.");
        sbW.append(property);
        sbW.append("Check your build configuration for compatibility.");
        agentLog.error(sbW.toString());
    }

    @ReplaceCallSite
    public static Response.Builder newBuilder(Response.Builder builder) {
        return new ResponseBuilderExtension(builder);
    }

    @ReplaceCallSite
    public static Call newCall(OkHttpClient okHttpClient, Request request) {
        String strHost = request.getUrl().getHost();
        strHost.getClass();
        b bVar = a.f49545c;
        if (a.M(bVar != null ? bVar.getMobileRequests() : null, strHost)) {
            return okHttpClient.newCall(request);
        }
        TransactionState transactionState = new TransactionState();
        addHeadersAsCustomAttribute(transactionState, request);
        OkHttpClient okHttpClientAddNewRelicInterceptor = addNewRelicInterceptor(okHttpClient, transactionState);
        if (FeatureFlag.featureEnabled(FeatureFlag.DistributedTracing)) {
            try {
                transactionState.setTrace(DistributedTracing.getInstance().startTrace(transactionState));
                Request distributedTraceHeaders = OkHttp3TransactionStateUtil.setDistributedTraceHeaders(transactionState, request);
                return new CallExtension(okHttpClientAddNewRelicInterceptor, distributedTraceHeaders, okHttpClientAddNewRelicInterceptor.newCall(distributedTraceHeaders), transactionState);
            } catch (Exception e2) {
                log.error(e2.getMessage());
            }
        }
        return new CallExtension(okHttpClientAddNewRelicInterceptor, request, okHttpClientAddNewRelicInterceptor.newCall(request), transactionState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setWebSocketListener(OkHttpClient okHttpClient, Request request) {
        okHttpClient.newWebSocket(request, webSocketListener);
    }
}
