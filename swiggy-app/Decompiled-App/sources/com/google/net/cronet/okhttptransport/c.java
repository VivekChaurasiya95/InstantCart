package com.google.net.cronet.okhttptransport;

import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResponseBody f23456a;
    public final Call b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f23457c;

    public c(d dVar, ResponseBody responseBody, Call call) {
        this.f23457c = dVar;
        this.f23456a = responseBody;
        this.b = call;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23456a.close();
        this.f23457c.b.remove(this.b);
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public final long getContentLength() {
        return this.f23456a.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType get$contentType() {
        return this.f23456a.get$contentType();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public final BufferedSource getSource() {
        return this.f23456a.getSource();
    }
}
