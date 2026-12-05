package com.google.android.gms.internal.gtm;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.android.gms.analytics.n;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzfg extends zzbu {
    private static final byte[] zza = "\n".getBytes();
    private final String zzb;
    private final zzfq zzc;

    public zzfg(zzbx zzbxVar) {
        super(zzbxVar);
        String str = zzbv.zza;
        String str2 = Build.VERSION.RELEASE;
        String strZzd = zzfu.zzd(Locale.getDefault());
        String str3 = Build.MODEL;
        String str4 = Build.ID;
        StringBuilder sbW = w.w("GoogleAnalytics/", str, " (Linux; U; Android ", str2, ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        a.z(sbW, strZzd, ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, str3, " Build/");
        this.zzb = l.v(sbW, str4, ")");
        this.zzc = new zzfq(zzbxVar.zzr());
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v6 */
    private final int zzg(URL url, byte[] bArr, int i2) throws Throwable {
        ?? r4;
        HttpURLConnection httpURLConnectionZzb;
        c0.i(url);
        c0.i(bArr);
        int length = bArr.length;
        zzG("POST bytes, url", Integer.valueOf(length), url);
        if (zzbt.zzU()) {
            zzO("Post payload\n", new String(bArr));
        }
        OutputStream outputStream = null;
        try {
            try {
                httpURLConnectionZzb = zzb(url);
                try {
                    httpURLConnectionZzb.setDoOutput(true);
                    httpURLConnectionZzb.setFixedLengthStreamingMode(length);
                    httpURLConnectionZzb.connect();
                    outputStream = httpURLConnectionZzb.getOutputStream();
                    outputStream.write(bArr);
                    zzk(httpURLConnectionZzb);
                    int responseCode = httpURLConnectionZzb.getResponseCode();
                    if (responseCode == 200) {
                        zzs().zzi();
                        responseCode = 200;
                    }
                    zzF("POST status", Integer.valueOf(responseCode));
                    try {
                        outputStream.close();
                    } catch (IOException e2) {
                        zzJ("Error closing http post connection output stream", e2);
                    }
                    httpURLConnectionZzb.disconnect();
                    return responseCode;
                } catch (IOException e3) {
                    e = e3;
                    zzR("Network POST connection error", e);
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e4) {
                            zzJ("Error closing http post connection output stream", e4);
                        }
                    }
                    if (httpURLConnectionZzb == null) {
                        return 0;
                    }
                    httpURLConnectionZzb.disconnect();
                    return 0;
                }
            } catch (Throwable th) {
                th = th;
                r4 = url;
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (IOException e5) {
                        zzJ("Error closing http post connection output stream", e5);
                    }
                }
                if (r4 != 0) {
                    throw th;
                }
                r4.disconnect();
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            httpURLConnectionZzb = null;
        } catch (Throwable th2) {
            th = th2;
            r4 = 0;
            if (0 != 0) {
                outputStream.close();
            }
            if (r4 != 0) {
                throw th;
            }
            r4.disconnect();
            throw th;
        }
    }

    private final URL zzh() {
        zzw();
        String strZzi = zzcv.zzi();
        zzw();
        try {
            return new URL(strZzi.concat((String) zzew.zzt.zzb()));
        } catch (MalformedURLException e2) {
            zzJ("Error trying to parse the hardcoded host url", e2);
            return null;
        }
    }

    private final URL zzi(zzez zzezVar) {
        String strConcat;
        if (zzezVar.zzh()) {
            zzw();
            String strZzi = zzcv.zzi();
            zzw();
            strConcat = strZzi.concat(zzcv.zzj());
        } else {
            zzw();
            String strZzk = zzcv.zzk();
            zzw();
            strConcat = strZzk.concat(zzcv.zzj());
        }
        try {
            return new URL(strConcat);
        } catch (MalformedURLException e2) {
            zzJ("Error trying to parse the hardcoded host url", e2);
            return null;
        }
    }

    private final URL zzj(zzez zzezVar, String str) {
        String strP;
        if (zzezVar.zzh()) {
            zzw();
            String strZzi = zzcv.zzi();
            zzw();
            strP = l.p(strZzi, zzcv.zzj(), "?", str);
        } else {
            zzw();
            String strZzk = zzcv.zzk();
            zzw();
            strP = l.p(strZzk, zzcv.zzj(), "?", str);
        }
        try {
            return new URL(strP);
        } catch (MalformedURLException e2) {
            zzJ("Error trying to parse the hardcoded host url", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        zzJ("Error closing http connection input stream", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzk(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                do {
                } while (inputStream.read(new byte[1024]) > 0);
                inputStream.close();
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        zzJ("Error closing http connection input stream", e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    private static final void zzl(StringBuilder sb, String str, String str2) throws UnsupportedEncodingException {
        if (sb.length() != 0) {
            sb.append('&');
        }
        sb.append(URLEncoder.encode(str, "UTF-8"));
        sb.append('=');
        sb.append(URLEncoder.encode(str2, "UTF-8"));
    }

    public final String zza(zzez zzezVar, boolean z) {
        c0.i(zzezVar);
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry entry : zzezVar.zzg().entrySet()) {
                String str = (String) entry.getKey();
                if (!"ht".equals(str) && !"qt".equals(str) && !"AppUID".equals(str) && !"z".equals(str) && !"_gmsv".equals(str)) {
                    zzl(sb, str, (String) entry.getValue());
                }
            }
            zzl(sb, "ht", String.valueOf(zzezVar.zzd()));
            ((c) zzC()).getClass();
            zzl(sb, "qt", String.valueOf(System.currentTimeMillis() - zzezVar.zzd()));
            zzw();
            if (z) {
                long jZzc = zzezVar.zzc();
                zzl(sb, "z", jZzc != 0 ? String.valueOf(jZzc) : String.valueOf(zzezVar.zzb()));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            zzJ("Failed to encode name or value", e2);
            return null;
        }
    }

    public final HttpURLConnection zzb(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            kotlinx.io.a.B("Failed to obtain http connection");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        zzw();
        httpURLConnection.setConnectTimeout(((Integer) zzew.zzE.zzb()).intValue());
        zzw();
        httpURLConnection.setReadTimeout(((Integer) zzew.zzF.zzb()).intValue());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty(Constants.Network.USER_AGENT_HEADER, this.zzb);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:106:0x020d  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x031c A[EDGE_INSN: B:190:0x031c->B:162:0x031c BREAK  A[LOOP:1: B:110:0x0227->B:193:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:? A[LOOP:1: B:110:0x0227->B:193:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0037  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01da  */
    public final List zzc(List list) throws Throwable {
        boolean z;
        boolean z2;
        HttpURLConnection httpURLConnection;
        int size;
        int iZzg;
        Integer numValueOf;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnectionZzb;
        Throwable th2;
        n.b();
        zzV();
        c0.i(list);
        if (zzw().zza().isEmpty()) {
            z = false;
            z2 = false;
        } else {
            zzfq zzfqVar = this.zzc;
            zzw();
            if (zzfqVar.zzc(((long) ((Integer) zzew.zzC.zzb()).intValue()) * 1000)) {
                zzw();
                String str = (String) zzew.zzv.zzb();
                z = "BATCH_BY_SESSION".equalsIgnoreCase(str) || "BATCH_BY_TIME".equalsIgnoreCase(str) || "BATCH_BY_BRUTE_FORCE".equalsIgnoreCase(str) || "BATCH_BY_COUNT".equalsIgnoreCase(str) || "BATCH_BY_SIZE".equalsIgnoreCase(str);
                zzw();
                if (true == "GZIP".equalsIgnoreCase((String) zzew.zzw.zzb())) {
                    z2 = true;
                }
            } else {
                z = false;
            }
            z2 = false;
        }
        if (!z) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzez zzezVar = (zzez) it.next();
                c0.i(zzezVar);
                String strZza = zza(zzezVar, !zzezVar.zzh());
                if (strZza == null) {
                    zzz().zzb(zzezVar, "Error formatting hit for upload");
                } else {
                    zzw();
                    if (strZza.length() <= ((Integer) zzew.zzu.zzb()).intValue()) {
                        URL urlZzj = zzj(zzezVar, strZza);
                        if (urlZzj == null) {
                            zzI("Failed to build collect GET endpoint url");
                            return arrayList;
                        }
                        zzF("GET request", urlZzj);
                        try {
                            HttpURLConnection httpURLConnectionZzb2 = zzb(urlZzj);
                            try {
                                httpURLConnectionZzb2.connect();
                                zzk(httpURLConnectionZzb2);
                                int responseCode = httpURLConnectionZzb2.getResponseCode();
                                if (responseCode == 200) {
                                    zzs().zzi();
                                    responseCode = 200;
                                }
                                zzF("GET status", Integer.valueOf(responseCode));
                                httpURLConnectionZzb2.disconnect();
                                if (responseCode != 200) {
                                    break;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                httpURLConnection = httpURLConnectionZzb2;
                                try {
                                    zzR("Network GET connection error", e);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                httpURLConnection = httpURLConnectionZzb2;
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                throw th;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            httpURLConnection = null;
                        } catch (Throwable th5) {
                            th = th5;
                            httpURLConnection = null;
                        }
                    } else {
                        String strZza2 = zza(zzezVar, false);
                        if (strZza2 != null) {
                            byte[] bytes = strZza2.getBytes();
                            int length = bytes.length;
                            zzw();
                            if (length <= ((Integer) zzew.zzz.zzb()).intValue()) {
                                URL urlZzi = zzi(zzezVar);
                                if (urlZzi != null) {
                                    if (zzg(urlZzi, bytes, zzezVar.zza()) != 200) {
                                        break;
                                    }
                                } else {
                                    zzI("Failed to build collect POST endpoint url");
                                    return arrayList;
                                }
                            } else {
                                zzz().zzb(zzezVar, "Hit payload exceeds size limit");
                            }
                        } else {
                            zzz().zzb(zzezVar, "Error formatting hit for POST upload");
                        }
                        arrayList.add(Long.valueOf(zzezVar.zzb()));
                        size = arrayList.size();
                        zzw();
                        if (size >= zzcv.zzh()) {
                            break;
                        }
                    }
                }
                arrayList.add(Long.valueOf(zzezVar.zzb()));
                size = arrayList.size();
                zzw();
                if (size >= zzcv.zzh()) {
                    break;
                    break;
                }
            }
            return arrayList;
        }
        c0.a(!list.isEmpty());
        zzP("Uploading batched hits. compression, count", Boolean.valueOf(z2), Integer.valueOf(list.size()));
        zzff zzffVar = new zzff(this);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        int iZza = 0;
        while (it2.hasNext()) {
            zzez zzezVar2 = (zzez) it2.next();
            if (!zzffVar.zzb(zzezVar2)) {
                break;
            }
            arrayList2.add(Long.valueOf(zzezVar2.zzb()));
            if (iZza <= 0) {
                iZza = zzezVar2.zza();
            }
        }
        if (zzffVar.zza() == 0) {
            return arrayList2;
        }
        URL urlZzh = zzh();
        if (urlZzh == null) {
            zzI("Failed to build batching endpoint url");
            return Collections.EMPTY_LIST;
        }
        if (z2) {
            byte[] bArrZzc = zzffVar.zzc();
            c0.i(bArrZzc);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(bArrZzc);
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                int length2 = byteArray.length;
                Integer numValueOf2 = Integer.valueOf(length2);
                int length3 = bArrZzc.length;
                zzH("POST compressed size, ratio %, url", numValueOf2, Long.valueOf((((long) length2) * 100) / ((long) length3)), urlZzh);
                if (length2 > length3) {
                    zzS("Compressed payload is larger then uncompressed. compressed, uncompressed", numValueOf2, Integer.valueOf(length3));
                }
                if (zzbt.zzU()) {
                    zzO("Post payload", "\n" + new String(bArrZzc));
                }
                httpURLConnectionZzb = zzb(urlZzh);
                try {
                    httpURLConnectionZzb.setDoOutput(true);
                    httpURLConnectionZzb.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnectionZzb.setFixedLengthStreamingMode(length2);
                    httpURLConnectionZzb.connect();
                    OutputStream outputStream2 = httpURLConnectionZzb.getOutputStream();
                    try {
                        outputStream2.write(byteArray);
                        outputStream2.close();
                        zzk(httpURLConnectionZzb);
                        int responseCode2 = httpURLConnectionZzb.getResponseCode();
                        if (responseCode2 == 200) {
                            zzs().zzi();
                            responseCode2 = 200;
                        }
                        zzF("POST status", Integer.valueOf(responseCode2));
                        httpURLConnectionZzb.disconnect();
                        iZzg = responseCode2;
                    } catch (IOException e4) {
                        e = e4;
                        outputStream = outputStream2;
                        try {
                            zzR("Network compressed POST connection error", e);
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e5) {
                                    zzJ("Error closing http compressed post connection output stream", e5);
                                }
                            }
                            if (httpURLConnectionZzb != null) {
                                httpURLConnectionZzb.disconnect();
                            }
                            iZzg = 0;
                        } catch (Throwable th6) {
                            th2 = th6;
                            httpURLConnection2 = httpURLConnectionZzb;
                            th = th2;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e6) {
                                    zzJ("Error closing http compressed post connection output stream", e6);
                                }
                            }
                            if (httpURLConnection2 == null) {
                                throw th;
                            }
                            httpURLConnection2.disconnect();
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        httpURLConnection2 = httpURLConnectionZzb;
                        outputStream = outputStream2;
                        th = th2;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection2 == null) {
                            throw th;
                        }
                        httpURLConnection2.disconnect();
                        throw th;
                    }
                } catch (IOException e7) {
                    e = e7;
                    outputStream = null;
                    zzR("Network compressed POST connection error", e);
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnectionZzb != null) {
                        httpURLConnectionZzb.disconnect();
                    }
                    iZzg = 0;
                    if (iZzg == 200) {
                        zzO("Batched upload completed. Hits batched", Integer.valueOf(zzffVar.zza()));
                        return arrayList2;
                    }
                    numValueOf = Integer.valueOf(iZzg);
                    zzO("Network error uploading hits. status code", numValueOf);
                    if (zzw().zza().contains(numValueOf)) {
                        zzQ("Server instructed the client to stop batching");
                        this.zzc.zzb();
                    }
                    return Collections.EMPTY_LIST;
                } catch (Throwable th8) {
                    th2 = th8;
                    httpURLConnection2 = httpURLConnectionZzb;
                    outputStream = null;
                }
            } catch (IOException e8) {
                e = e8;
                httpURLConnectionZzb = null;
            } catch (Throwable th9) {
                th = th9;
                outputStream = null;
                httpURLConnection2 = null;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection2 == null) {
                    throw th;
                }
                httpURLConnection2.disconnect();
                throw th;
            }
        } else {
            iZzg = zzg(urlZzh, zzffVar.zzc(), iZza);
        }
        if (iZzg == 200) {
            zzO("Batched upload completed. Hits batched", Integer.valueOf(zzffVar.zza()));
            return arrayList2;
        }
        numValueOf = Integer.valueOf(iZzg);
        zzO("Network error uploading hits. status code", numValueOf);
        if (zzw().zza().contains(numValueOf)) {
            zzQ("Server instructed the client to stop batching");
            this.zzc.zzb();
        }
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
        zzO("Network initialized. User agent", this.zzb);
    }

    public final boolean zze() {
        NetworkInfo activeNetworkInfo;
        n.b();
        zzV();
        try {
            activeNetworkInfo = ((ConnectivityManager) zzo().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzN("No network connectivity");
        return false;
    }
}
