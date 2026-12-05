package com.google.net.cronet.okhttptransport;

import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.commons.io.FileUtils;
import org.chromium.net.CronetEngine;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Interceptor, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f23458a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f23459c;

    public d(o oVar) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        this.f23459c = scheduledThreadPoolExecutor;
        this.f23458a = oVar;
        scheduledThreadPoolExecutor.scheduleAtFixedRate(new Runnable() { // from class: com.google.net.cronet.okhttptransport.a
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = this.f23454a.b.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((Call) entry.getKey()).getCanceled()) {
                            it.remove();
                            ((UrlRequest) entry.getValue()).cancel();
                        }
                    } catch (RuntimeException e2) {
                        LogInstrumentation.w("CronetInterceptor", "Unable to propagate cancellation status", e2);
                    }
                }
            }
        }, 500L, 500L, TimeUnit.MILLISECONDS);
    }

    public static b a(CronetEngine cronetEngine) {
        b bVar = new b();
        bVar.b = null;
        bVar.f23455a = cronetEngine;
        com.google.android.gms.dynamite.f.K(b.class.equals(b.class));
        return bVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f23459c.shutdown();
    }

    public final Response d(Call call, Response response) {
        response.getBody().getClass();
        if (response.getBody() instanceof c) {
            return response;
        }
        Response.Builder builderNewBuilder = response.newBuilder();
        c cVar = new c(this, response.getBody(), call);
        return (builderNewBuilder == null ? builderNewBuilder.body(cVar) : OkHttp3Instrumentation.body(builderNewBuilder, cVar)).build();
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        UploadDataProvider mVar = null;
        if (chain.call().getCanceled()) {
            kotlinx.io.a.B("Canceled");
            return null;
        }
        Request request = chain.request();
        int timeoutMillis = chain.readTimeoutMillis();
        int iWriteTimeoutMillis = chain.writeTimeoutMillis();
        long j2 = timeoutMillis;
        o oVar = this.f23458a;
        h hVar = new h(j2, oVar.f23489e);
        UrlRequest.Builder builderAllowDirectExecutor = oVar.f23486a.newUrlRequestBuilder(request.getUrl().getUrl(), hVar, com.google.common.util.concurrent.d.a()).allowDirectExecutor();
        builderAllowDirectExecutor.setHttpMethod(request.getMethod());
        for (int i2 = 0; i2 < request.getHeaders().size(); i2++) {
            builderAllowDirectExecutor.addHeader(request.getHeaders().name(i2), request.getHeaders().value(i2));
        }
        RequestBody body = request.getBody();
        if (body != null) {
            if (request.header(Constants.Network.CONTENT_LENGTH_HEADER) == null && body.contentLength() != -1) {
                builderAllowDirectExecutor.addHeader(Constants.Network.CONTENT_LENGTH_HEADER, String.valueOf(body.contentLength()));
            }
            if (body.contentLength() != 0) {
                if (body.getContentType() != null) {
                    builderAllowDirectExecutor.addHeader(Constants.Network.CONTENT_TYPE_HEADER, body.getContentType().getMediaType());
                } else if (request.header(Constants.Network.CONTENT_TYPE_HEADER) == null) {
                    builderAllowDirectExecutor.addHeader(Constants.Network.CONTENT_TYPE_HEADER, Constants.Network.ContentType.OCTET_STREAM);
                }
                in.swiggy.android.mndutils.m mVar2 = oVar.f23488d;
                long jContentLength = body.contentLength();
                if (jContentLength == -1 || jContentLength > FileUtils.ONE_MB) {
                    mVar = new m(body, new q(), (ExecutorService) ((com.google.android.exoplayer2.text.pgs.c) mVar2.f57184c).b, iWriteTimeoutMillis);
                } else {
                    Object obj = mVar2.b;
                    long jContentLength2 = body.contentLength();
                    if (jContentLength2 < 0 || jContentLength2 > FileUtils.ONE_MB) {
                        kotlinx.io.a.B(androidx.camera.camera2.internal.l.k(jContentLength2, "Expected definite length less than 1048576but got "));
                    } else {
                        mVar = new k(jContentLength2, body);
                    }
                }
                builderAllowDirectExecutor.setUploadDataProvider(mVar, oVar.b);
            }
        }
        UrlRequest urlRequestBuild = builderAllowDirectExecutor.build();
        com.google.android.material.internal.l lVar = new com.google.android.material.internal.l(urlRequestBuild, new n(oVar, request, hVar));
        Call call = chain.call();
        ConcurrentHashMap concurrentHashMap = this.b;
        concurrentHashMap.put(call, urlRequestBuild);
        try {
            urlRequestBuild.start();
            return d(chain.call(), lVar.q());
        } catch (IOException | RuntimeException e2) {
            concurrentHashMap.remove(chain.call());
            throw e2;
        }
    }
}
