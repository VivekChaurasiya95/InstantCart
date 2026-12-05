package com.google.android.exoplayer2.ext.okhttp;

import android.net.Uri;
import com.google.android.exoplayer2.m0;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.b0;
import com.google.android.exoplayer2.upstream.d;
import com.google.android.exoplayer2.upstream.m;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Call.Factory f17206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f17207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f17208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f17209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Response f17210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InputStream f17211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17214m;

    static {
        m0.a("goog.exo.okhttp");
    }

    public b(Call.Factory factory, String str, j jVar) {
        super(true);
        factory.getClass();
        this.f17206e = factory;
        this.f17208g = str;
        this.f17209h = jVar;
        this.f17207f = new j((byte) 0, 8);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        if (this.f17212k) {
            this.f17212k = false;
            d();
            g();
        }
    }

    public final void g() {
        Response response = this.f17210i;
        if (response != null) {
            ResponseBody body = response.getBody();
            body.getClass();
            body.close();
            this.f17210i = null;
        }
        this.f17211j = null;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        Response response = this.f17210i;
        if (response == null) {
            return null;
        }
        return Uri.parse(response.getRequest().getUrl().getUrl());
    }

    public final void h(long j2) throws HttpDataSource$HttpDataSourceException {
        if (j2 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j2 > 0) {
            try {
                int iMin = (int) Math.min(j2, 4096L);
                InputStream inputStream = this.f17211j;
                int i2 = x.f19759a;
                int i3 = inputStream.read(bArr, 0, iMin);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i3 == -1) {
                    throw new HttpDataSource$HttpDataSourceException(2008);
                }
                j2 -= (long) i3;
                b(i3);
            } catch (IOException e2) {
                if (!(e2 instanceof HttpDataSource$HttpDataSourceException)) {
                    throw new HttpDataSource$HttpDataSourceException(2001);
                }
                throw ((HttpDataSource$HttpDataSourceException) e2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        Response response = this.f17210i;
        return response == null ? Collections.EMPTY_MAP : response.getHeaders().toMultimap();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws HttpDataSource$HttpDataSourceException {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        try {
            long j2 = this.f17213l;
            if (j2 != -1) {
                long j3 = j2 - this.f17214m;
                if (j3 != 0) {
                    i3 = (int) Math.min(i3, j3);
                    InputStream inputStream = this.f17211j;
                    int i5 = x.f19759a;
                    i4 = inputStream.read(bArr, i2, i3);
                    if (i4 != -1) {
                        this.f17214m += (long) i4;
                        b(i4);
                        return i4;
                    }
                }
            } else {
                InputStream inputStream2 = this.f17211j;
                int i6 = x.f19759a;
                i4 = inputStream2.read(bArr, i2, i3);
                if (i4 != -1) {
                    this.f17214m += (long) i4;
                    b(i4);
                    return i4;
                }
            }
            return -1;
        } catch (IOException e2) {
            int i7 = x.f19759a;
            throw HttpDataSource$HttpDataSourceException.a(e2, 2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws HttpDataSource$HttpDataSourceException {
        this.f17214m = 0L;
        this.f17213l = 0L;
        e();
        long j2 = mVar.f19616f;
        int i2 = mVar.f19613c;
        long j3 = mVar.f19617g;
        HttpUrl httpUrl = HttpUrl.parse(mVar.f19612a.toString());
        if (httpUrl == null) {
            throw new HttpDataSource$HttpDataSourceException("Malformed URL", RibbonData.CONTENT_MODE_TEXT);
        }
        Request.Builder builderUrl = new Request.Builder().url(httpUrl);
        HashMap map = new HashMap();
        j jVar = this.f17209h;
        if (jVar != null) {
            map.putAll(jVar.l());
        }
        map.putAll(this.f17207f.l());
        map.putAll(mVar.f19615e);
        for (Map.Entry entry : map.entrySet()) {
            builderUrl.header((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = b0.a(j2, j3);
        if (strA != null) {
            builderUrl.addHeader("Range", strA);
        }
        String str = this.f17208g;
        if (str != null) {
            builderUrl.addHeader(Constants.Network.USER_AGENT_HEADER, str);
        }
        if ((mVar.f19619i & 1) != 1) {
            builderUrl.addHeader("Accept-Encoding", "identity");
        }
        byte[] bArr = mVar.f19614d;
        builderUrl.method(m.b(i2), bArr != null ? RequestBody.create((MediaType) null, bArr) : i2 == 2 ? RequestBody.create((MediaType) null, x.f19763f) : null);
        Request requestBuild = OkHttp3Instrumentation.build(builderUrl);
        try {
            Call.Factory factory = this.f17206e;
            Response responseExecute = (!(factory instanceof OkHttpClient) ? factory.newCall(requestBuild) : OkHttp3Instrumentation.newCall((OkHttpClient) factory, requestBuild)).execute();
            this.f17210i = responseExecute;
            ResponseBody body = responseExecute.getBody();
            body.getClass();
            this.f17211j = body.byteStream();
            int code = responseExecute.getCode();
            if (responseExecute.getIsSuccessful()) {
                MediaType mediaType = body.getMediaType();
                if (mediaType != null) {
                    mediaType.getMediaType();
                }
                long j4 = (code != 200 || j2 == 0) ? 0L : j2;
                if (j3 != -1) {
                    this.f17213l = j3;
                } else {
                    long contentLength = body.getContentLength();
                    this.f17213l = contentLength != -1 ? contentLength - j4 : -1L;
                }
                this.f17212k = true;
                f(mVar);
                try {
                    h(j4);
                    return this.f17213l;
                } catch (HttpDataSource$HttpDataSourceException e2) {
                    g();
                    throw e2;
                }
            }
            if (code == 416 && j2 == b0.b(responseExecute.getHeaders().get("Content-Range"))) {
                this.f17212k = true;
                f(mVar);
                if (j3 != -1) {
                    return j3;
                }
                return 0L;
            }
            try {
                InputStream inputStream = this.f17211j;
                inputStream.getClass();
                x.M(inputStream);
            } catch (IOException unused) {
                int i3 = x.f19759a;
            }
            Map<String, List<String>> multimap = responseExecute.getHeaders().toMultimap();
            g();
            DataSourceException dataSourceException = code == 416 ? new DataSourceException(2008) : null;
            responseExecute.getMessage();
            throw new HttpDataSource$InvalidResponseCodeException(code, dataSourceException, multimap);
        } catch (IOException e3) {
            throw HttpDataSource$HttpDataSourceException.a(e3, 1);
        }
    }
}
