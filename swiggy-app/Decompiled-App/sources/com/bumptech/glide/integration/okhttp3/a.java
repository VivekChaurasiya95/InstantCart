package com.bumptech.glide.integration.okhttp3;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.e;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.m;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Call.Factory f15088a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.util.d f15089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ResponseBody f15090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.data.c f15091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Call f15092f;

    public a(Call.Factory factory, m mVar) {
        this.f15088a = factory;
        this.b = mVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        try {
            com.bumptech.glide.util.d dVar = this.f15089c;
            if (dVar != null) {
                dVar.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f15090d;
        if (responseBody != null) {
            responseBody.close();
        }
        this.f15091e = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        Call call = this.f15092f;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, com.bumptech.glide.load.data.c cVar) {
        Request.Builder builderUrl = new Request.Builder().url(this.b.d());
        for (Map.Entry entry : this.b.b.getHeaders().entrySet()) {
            builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        Request requestBuild = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
        this.f15091e = cVar;
        Call.Factory factory = this.f15088a;
        this.f15092f = !(factory instanceof OkHttpClient) ? factory.newCall(requestBuild) : OkHttp3Instrumentation.newCall((OkHttpClient) factory, requestBuild);
        this.f15092f.enqueue(this);
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            LogInstrumentation.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f15091e.b(iOException);
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        this.f15090d = response.getBody();
        if (!response.getIsSuccessful()) {
            this.f15091e.b(new HttpException(response.getMessage(), response.getCode(), null));
            return;
        }
        ResponseBody responseBody = this.f15090d;
        e.h(responseBody, "Argument must not be null");
        com.bumptech.glide.util.d dVar = new com.bumptech.glide.util.d(this.f15090d.byteStream(), responseBody.getContentLength());
        this.f15089c = dVar;
        this.f15091e.f(dVar);
    }
}
