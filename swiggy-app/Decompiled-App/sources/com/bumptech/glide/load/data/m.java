package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import defpackage.w;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.model.m f15122a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpURLConnection f15123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStream f15124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f15125e;

    public m(com.bumptech.glide.load.model.m mVar, int i2) {
        this.f15122a = mVar;
        this.b = i2;
    }

    public static int b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e2) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            LogInstrumentation.d("HttpUrlFetcher", "Failed to get a response code", e2);
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        InputStream inputStream = this.f15124d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f15123c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f15123c = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        this.f15125e = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, c cVar) {
        com.bumptech.glide.load.model.m mVar = this.f15122a;
        int i2 = com.bumptech.glide.util.h.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            if (mVar.f15353f == null) {
                mVar.f15353f = new URL(mVar.d());
            }
            cVar.f(f(mVar.f15353f, 0, null, mVar.b.getHeaders()));
        } catch (IOException e2) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                LogInstrumentation.d("HttpUrlFetcher", "Failed to load data for url", e2);
            }
            cVar.b(e2);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                LogInstrumentation.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + com.bumptech.glide.util.h.a(jElapsedRealtimeNanos));
            }
        }
    }

    public final InputStream f(URL url, int i2, URL url2, Map map) throws HttpException {
        if (i2 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1, null);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1, null);
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i3 = this.b;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i3);
            httpURLConnection.setReadTimeout(i3);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f15123c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f15124d = this.f15123c.getInputStream();
                if (this.f15125e) {
                    return null;
                }
                int iB = b(this.f15123c);
                int i4 = iB / 100;
                if (i4 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f15123c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f15124d = new com.bumptech.glide.util.d(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                LogInstrumentation.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.f15124d = httpURLConnection2.getInputStream();
                        }
                        return this.f15124d;
                    } catch (IOException e2) {
                        throw new HttpException("Failed to obtain InputStream", b(httpURLConnection2), e2);
                    }
                }
                if (i4 != 3) {
                    if (iB == -1) {
                        throw new HttpException("Http request failed", iB, null);
                    }
                    try {
                        throw new HttpException(this.f15123c.getResponseMessage(), iB, null);
                    } catch (IOException e3) {
                        throw new HttpException("Failed to get a response message", iB, e3);
                    }
                }
                String headerField = this.f15123c.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new HttpException("Received empty or null redirect url", iB, null);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    c();
                    return f(url3, i2 + 1, url, map);
                } catch (MalformedURLException e4) {
                    throw new HttpException(w.k("Bad redirect url: ", headerField), iB, e4);
                }
            } catch (IOException e5) {
                throw new HttpException("Failed to connect or obtain data", b(this.f15123c), e5);
            }
        } catch (IOException e6) {
            throw new HttpException("URL.openConnection threw", 0, e6);
        }
    }
}
