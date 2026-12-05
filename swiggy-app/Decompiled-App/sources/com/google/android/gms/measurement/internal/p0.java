package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcv;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f21553a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f21554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f21556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f21557f;

    public p0(n0 n0Var, String str, URL url, byte[] bArr, Map map, m0 m0Var) {
        this.f21557f = n0Var;
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.i(url);
        this.f21553a = url;
        this.b = bArr;
        this.f21554c = m0Var;
        this.f21555d = str;
        this.f21556e = map;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        IOException iOException;
        Map<String, List<String>> map;
        OutputStream outputStream2;
        int responseCode;
        ?? r16;
        int i2;
        String str = this.f21555d;
        n0 n0Var = this.f21557f;
        a1 a1Var = ((f1) n0Var.b).f21419j;
        f1.d(a1Var);
        a1Var.H();
        OutputStream outputStream3 = null;
        try {
            URLConnection uRLConnectionZza = zzcv.zza().zza(this.f21553a, "client-measurement");
            if (!(uRLConnectionZza instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionZza;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map map2 = this.f21556e;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                byte[] bArr = this.b;
                if (bArr != null) {
                    byte[] bArrH0 = n0Var.w().h0(bArr);
                    n0Var.zzj().o.c("Uploading data. size", Integer.valueOf(bArrH0.length));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(bArrH0.length);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArrH0);
                        outputStream.close();
                    } catch (IOException e2) {
                        iOException = e2;
                        map = null;
                        responseCode = 0;
                        outputStream3 = outputStream;
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (IOException e3) {
                                n0Var.zzj().f21443g.a(h0.z(str), "Error closing HTTP compressed POST connection output stream. appId", e3);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n0Var.zzl().E(new k0(this.f21555d, this.f21554c, responseCode, iOException, (byte[]) null, map));
                    } catch (Throwable th) {
                        th = th;
                        outputStream2 = null;
                        i2 = 0;
                        r16 = outputStream2;
                        Throwable th2 = th;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e4) {
                                n0Var.zzj().f21443g.a(h0.z(str), "Error closing HTTP compressed POST connection output stream. appId", e4);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n0Var.zzl().E(new k0(this.f21555d, this.f21554c, i2, (IOException) null, (byte[]) null, (Map) r16));
                        throw th2;
                    }
                }
                responseCode = httpURLConnection.getResponseCode();
                try {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    try {
                        byte[] bArrC = n0.C(httpURLConnection);
                        httpURLConnection.disconnect();
                        n0Var.zzl().E(new k0(this.f21555d, this.f21554c, responseCode, (IOException) null, bArrC, headerFields));
                    } catch (IOException e5) {
                        e = e5;
                        map = headerFields;
                        iOException = e;
                        if (outputStream3 != null) {
                            outputStream3.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n0Var.zzl().E(new k0(this.f21555d, this.f21554c, responseCode, iOException, (byte[]) null, map));
                    } catch (Throwable th3) {
                        th = th3;
                        outputStream = null;
                        i2 = responseCode;
                        r16 = headerFields;
                        Throwable th4 = th;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n0Var.zzl().E(new k0(this.f21555d, this.f21554c, i2, (IOException) null, (byte[]) null, (Map) r16));
                        throw th4;
                    }
                } catch (IOException e6) {
                    e = e6;
                    map = null;
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = null;
                    r16 = 0;
                    i2 = responseCode;
                }
            } catch (IOException e7) {
                iOException = e7;
                map = null;
                responseCode = 0;
                if (outputStream3 != null) {
                    outputStream3.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                n0Var.zzl().E(new k0(this.f21555d, this.f21554c, responseCode, iOException, (byte[]) null, map));
            } catch (Throwable th6) {
                th = th6;
                outputStream = null;
                outputStream2 = outputStream;
                i2 = 0;
                r16 = outputStream2;
                Throwable th7 = th;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                n0Var.zzl().E(new k0(this.f21555d, this.f21554c, i2, (IOException) null, (byte[]) null, (Map) r16));
                throw th7;
            }
        } catch (IOException e8) {
            iOException = e8;
            httpURLConnection = null;
            map = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            outputStream = null;
        }
    }
}
