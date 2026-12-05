package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.a1;
import com.google.common.collect.ImmutableMap;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.compose.factory.j f19684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.compose.factory.j f19685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HttpURLConnection f19686k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InputStream f19687l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19688m;
    public int n;
    public long o;
    public long p;

    public v(String str, int i2, int i3, boolean z, in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        super(true);
        this.f19683h = str;
        this.f19681f = i2;
        this.f19682g = i3;
        this.f19680e = z;
        this.f19684i = jVar;
        this.f19685j = new in.swiggy.android.widget.compact.item.compose.factory.j((byte) 0, 8);
    }

    public static void v(HttpURLConnection httpURLConnection, long j2) {
        int i2;
        if (httpURLConnection == null || (i2 = com.google.android.exoplayer2.util.x.f19759a) < 19 || i2 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j2 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j2 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        try {
            InputStream inputStream = this.f19687l;
            if (inputStream != null) {
                long j2 = this.o;
                long j3 = -1;
                if (j2 != -1) {
                    j3 = j2 - this.p;
                }
                v(this.f19686k, j3);
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    int i2 = com.google.android.exoplayer2.util.x.f19759a;
                    throw new HttpDataSource$HttpDataSourceException(e2, 2000, 3);
                }
            }
            this.f19687l = null;
            g();
            if (this.f19688m) {
                this.f19688m = false;
                d();
            }
        } catch (Throwable th) {
            this.f19687l = null;
            g();
            if (this.f19688m) {
                this.f19688m = false;
                d();
            }
            throw th;
        }
    }

    public final void g() {
        HttpURLConnection httpURLConnection = this.f19686k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                com.google.android.exoplayer2.util.b.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e2);
            }
            this.f19686k = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.f19686k;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final URL h(URL url, String str) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                String strValueOf = String.valueOf(protocol);
                throw new HttpDataSource$HttpDataSourceException(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "), 2001);
            }
            if (this.f19680e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb = new StringBuilder(protocol.length() + com.appsflyer.internal.k.b(41, protocol2));
            sb.append("Disallowed cross-protocol redirect (");
            sb.append(protocol2);
            sb.append(" to ");
            sb.append(protocol);
            sb.append(")");
            throw new HttpDataSource$HttpDataSourceException(sb.toString(), 2001);
        } catch (MalformedURLException e2) {
            throw new HttpDataSource$HttpDataSourceException(2001, e2);
        }
    }

    public final HttpURLConnection j(m mVar) throws IOException {
        URL url = new URL(mVar.f19612a.toString());
        int i2 = mVar.f19613c;
        byte[] bArr = mVar.f19614d;
        long j2 = mVar.f19616f;
        long j3 = mVar.f19617g;
        int i3 = 1;
        int i4 = 0;
        boolean z = (mVar.f19619i & 1) == 1;
        if (!this.f19680e) {
            return o(url, i2, bArr, j2, j3, z, true, mVar.f19615e);
        }
        while (true) {
            int i5 = i4 + 1;
            if (i4 > 20) {
                throw new HttpDataSource$HttpDataSourceException(2001, new NoRouteToHostException(a1.i(31, i5, "Too many redirects: ")));
            }
            HttpURLConnection httpURLConnectionO = o(url, i2, bArr, j2, j3, z, false, mVar.f19615e);
            int responseCode = httpURLConnectionO.getResponseCode();
            String headerField = httpURLConnectionO.getHeaderField("Location");
            if ((i2 == i3 || i2 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionO.disconnect();
                url = h(url, headerField);
            } else {
                if (i2 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionO;
                }
                httpURLConnectionO.disconnect();
                url = h(url, headerField);
                bArr = null;
                i2 = 1;
            }
            i4 = i5;
            i3 = 1;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        HttpURLConnection httpURLConnection = this.f19686k;
        return httpURLConnection == null ? ImmutableMap.k() : new u(httpURLConnection.getHeaderFields());
    }

    public final HttpURLConnection o(URL url, int i2, byte[] bArr, long j2, long j3, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
        httpURLConnection.setConnectTimeout(this.f19681f);
        httpURLConnection.setReadTimeout(this.f19682g);
        HashMap map2 = new HashMap();
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = this.f19684i;
        if (jVar != null) {
            map2.putAll(jVar.l());
        }
        map2.putAll(this.f19685j.l());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = b0.a(j2, j3);
        if (strA != null) {
            httpURLConnection.setRequestProperty("Range", strA);
        }
        String str = this.f19683h;
        if (str != null) {
            httpURLConnection.setRequestProperty(Constants.Network.USER_AGENT_HEADER, str);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(m.b(i2));
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws HttpDataSource$HttpDataSourceException {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        try {
            long j2 = this.o;
            if (j2 != -1) {
                long j3 = j2 - this.p;
                if (j3 != 0) {
                    i3 = (int) Math.min(i3, j3);
                    InputStream inputStream = this.f19687l;
                    int i5 = com.google.android.exoplayer2.util.x.f19759a;
                    i4 = inputStream.read(bArr, i2, i3);
                    if (i4 != -1) {
                        this.p += (long) i4;
                        b(i4);
                        return i4;
                    }
                }
            } else {
                InputStream inputStream2 = this.f19687l;
                int i6 = com.google.android.exoplayer2.util.x.f19759a;
                i4 = inputStream2.read(bArr, i2, i3);
                if (i4 != -1) {
                    this.p += (long) i4;
                    b(i4);
                    return i4;
                }
            }
            return -1;
        } catch (IOException e2) {
            int i7 = com.google.android.exoplayer2.util.x.f19759a;
            throw HttpDataSource$HttpDataSourceException.a(e2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8 A[Catch: NumberFormatException -> 0x0110, TRY_LEAVE, TryCatch #4 {NumberFormatException -> 0x0110, blocks: (B:32:0x00b2, B:37:0x00d8), top: B:99:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x012e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0134  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws HttpDataSource$HttpDataSourceException {
        long jMax;
        long j2;
        long j3;
        Matcher matcher;
        long j4;
        long j5 = 0;
        this.p = 0L;
        this.o = 0L;
        e();
        try {
            HttpURLConnection httpURLConnectionJ = j(mVar);
            long j6 = mVar.f19617g;
            long j7 = mVar.f19616f;
            this.f19686k = httpURLConnectionJ;
            this.n = httpURLConnectionJ.getResponseCode();
            httpURLConnectionJ.getResponseMessage();
            int i2 = this.n;
            if (i2 < 200 || i2 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionJ.getHeaderFields();
                if (this.n == 416 && j7 == b0.b(httpURLConnectionJ.getHeaderField("Content-Range"))) {
                    this.f19688m = true;
                    f(mVar);
                    if (j6 != -1) {
                        return j6;
                    }
                    return 0L;
                }
                InputStream errorStream = httpURLConnectionJ.getErrorStream();
                try {
                    if (errorStream != null) {
                        com.google.android.exoplayer2.util.x.M(errorStream);
                    } else {
                        int i3 = com.google.android.exoplayer2.util.x.f19759a;
                    }
                } catch (IOException unused) {
                    int i4 = com.google.android.exoplayer2.util.x.f19759a;
                }
                g();
                throw new HttpDataSource$InvalidResponseCodeException(this.n, this.n == 416 ? new DataSourceException(2008) : null, headerFields);
            }
            httpURLConnectionJ.getContentType();
            if (this.n != 200 || j7 == 0) {
                j7 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionJ.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase || j6 != -1) {
                this.o = j6;
            } else {
                String headerField = httpURLConnectionJ.getHeaderField(Constants.Network.CONTENT_LENGTH_HEADER);
                String headerField2 = httpURLConnectionJ.getHeaderField("Content-Range");
                Pattern pattern = b0.f19491a;
                if (!TextUtils.isEmpty(headerField)) {
                    try {
                        j5 = 0;
                        jMax = Long.parseLong(headerField);
                    } catch (NumberFormatException unused2) {
                        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(28, headerField));
                        sb.append("Unexpected Content-Length [");
                        sb.append(headerField);
                        sb.append("]");
                        LogInstrumentation.e("HttpUtil", sb.toString());
                        jMax = -1;
                    }
                    if (TextUtils.isEmpty(headerField2)) {
                        j2 = -1;
                    } else {
                        matcher = b0.f19491a.matcher(headerField2);
                        if (matcher.matches()) {
                            j2 = -1;
                            try {
                                String strGroup = matcher.group(2);
                                strGroup.getClass();
                                long j8 = Long.parseLong(strGroup);
                                String strGroup2 = matcher.group(1);
                                strGroup2.getClass();
                                j4 = (j8 - Long.parseLong(strGroup2)) + 1;
                                if (jMax < j5) {
                                    jMax = j4;
                                } else if (jMax != j4) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(headerField).length() + 26 + String.valueOf(headerField2).length());
                                    sb2.append("Inconsistent headers [");
                                    sb2.append(headerField);
                                    sb2.append("] [");
                                    sb2.append(headerField2);
                                    sb2.append("]");
                                    LogInstrumentation.w("HttpUtil", sb2.toString());
                                    jMax = Math.max(jMax, j4);
                                }
                            } catch (NumberFormatException unused3) {
                                StringBuilder sb3 = new StringBuilder(com.appsflyer.internal.k.b(27, headerField2));
                                sb3.append("Unexpected Content-Range [");
                                sb3.append(headerField2);
                                sb3.append("]");
                                LogInstrumentation.e("HttpUtil", sb3.toString());
                            }
                        } else {
                            j2 = -1;
                        }
                    }
                    if (jMax != j2) {
                        j3 = jMax - j7;
                    } else {
                        j3 = j2;
                    }
                    this.o = j3;
                }
                jMax = -1;
                if (TextUtils.isEmpty(headerField2)) {
                    matcher = b0.f19491a.matcher(headerField2);
                    if (matcher.matches()) {
                        j2 = -1;
                        String strGroup3 = matcher.group(2);
                        strGroup3.getClass();
                        long j9 = Long.parseLong(strGroup3);
                        String strGroup4 = matcher.group(1);
                        strGroup4.getClass();
                        j4 = (j9 - Long.parseLong(strGroup4)) + 1;
                        if (jMax < j5) {
                            jMax = j4;
                        } else if (jMax != j4) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(headerField).length() + 26 + String.valueOf(headerField2).length());
                            sb4.append("Inconsistent headers [");
                            sb4.append(headerField);
                            sb4.append("] [");
                            sb4.append(headerField2);
                            sb4.append("]");
                            LogInstrumentation.w("HttpUtil", sb4.toString());
                            jMax = Math.max(jMax, j4);
                        }
                    } else {
                        j2 = -1;
                    }
                } else {
                    j2 = -1;
                }
                if (jMax != j2) {
                    j3 = jMax - j7;
                } else {
                    j3 = j2;
                }
                this.o = j3;
            }
            try {
                this.f19687l = httpURLConnectionJ.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f19687l = new GZIPInputStream(this.f19687l);
                }
                this.f19688m = true;
                f(mVar);
                try {
                    x(j7);
                    return this.o;
                } catch (IOException e2) {
                    g();
                    if (e2 instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e2);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e2, 2000, 1);
                }
            } catch (IOException e3) {
                g();
                throw new HttpDataSource$HttpDataSourceException(e3, 2000, 1);
            }
        } catch (IOException e4) {
            g();
            throw HttpDataSource$HttpDataSourceException.a(e4, 1);
        }
    }

    public final void x(long j2) throws IOException {
        if (j2 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, 4096L);
            InputStream inputStream = this.f19687l;
            int i2 = com.google.android.exoplayer2.util.x.f19759a;
            int i3 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), 2000, 1);
            }
            if (i3 == -1) {
                throw new HttpDataSource$HttpDataSourceException(2008);
            }
            j2 -= (long) i3;
            b(i3);
        }
    }
}
