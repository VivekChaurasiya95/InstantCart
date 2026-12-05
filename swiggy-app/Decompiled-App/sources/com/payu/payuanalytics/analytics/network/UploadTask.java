package com.payu.payuanalytics.analytics.network;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.payu.payuanalytics.analytics.listener.OnEventsLogListener;
import com.payu.payuanalytics.analytics.model.BaseAnalytics;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.payu.payuanalytics.analytics.network.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u000f\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/payu/payuanalytics/analytics/network/UploadTask;", "", "baseAnalytics", "Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", "postData", "", "onEventsLogListener", "Lcom/payu/payuanalytics/analytics/listener/OnEventsLogListener;", "(Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;Ljava/lang/String;Lcom/payu/payuanalytics/analytics/listener/OnEventsLogListener;)V", "getBaseAnalytics", "()Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", "getOnEventsLogListener", "()Lcom/payu/payuanalytics/analytics/listener/OnEventsLogListener;", "getPostData", "()Ljava/lang/String;", "push", "", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class UploadTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BaseAnalytics f25233a;

    @NotNull
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final OnEventsLogListener f25234c;

    /* JADX INFO: renamed from: com.payu.payuanalytics.analytics.network.a$a */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/payu/payuanalytics/analytics/network/UploadTask$push$1", "Lokhttp3/Callback;", "onFailure", "", "call", "Lokhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lokhttp3/Response;", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @Instrumented
    public static final class a implements Callback {
        public a() {
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call call, @NotNull IOException e2) {
            call.getClass();
            e2.getClass();
            LogInstrumentation.d("", "kibana log onFailure");
            UploadTask.this.f25234c.onEventsLoggedFailed();
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call call, @NotNull Response response) {
            call.getClass();
            response.getClass();
            LogInstrumentation.d("", Intrinsics.i(Boolean.valueOf(response.getIsSuccessful()), "kibana log onResponse "));
            UploadTask.this.f25234c.onEventsLoggedSuccessful(response);
        }
    }

    public UploadTask(@NotNull BaseAnalytics baseAnalytics, @NotNull String str, @NotNull OnEventsLogListener onEventsLogListener) {
        baseAnalytics.getClass();
        str.getClass();
        onEventsLogListener.getClass();
        this.f25233a = baseAnalytics;
        this.b = str;
        this.f25234c = onEventsLogListener;
    }

    public final void a() {
        OkHttpClient okHttpClient = new OkHttpClient();
        Request.Builder builderPost = new Request.Builder().url(this.f25233a.getB()).post(RequestBody.INSTANCE.create(this.b, MediaType.INSTANCE.parse("application/json")));
        for (Map.Entry<String, String> entry : this.f25233a.getHeaders().entrySet()) {
            builderPost.addHeader(entry.getKey(), entry.getValue());
        }
        Request.Builder request = this.f25233a.getRequest(builderPost, this.b);
        OkHttp3Instrumentation.newCall(okHttpClient, request == null ? request.build() : OkHttp3Instrumentation.build(request)).enqueue(new a());
    }
}
