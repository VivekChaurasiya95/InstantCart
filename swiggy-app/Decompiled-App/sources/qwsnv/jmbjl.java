package qwsnv;

import android.util.Base64;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import krrvc.rcibs;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class jmbjl implements jmjou.rmqfk {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public HttpsURLConnection f90903chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public jmjou.jmjou f90904cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public boolean f90905irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public HttpURLConnection f90906jmjou;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public String f90907rmqfk;

    public final void chmha() throws NoSuchAlgorithmException, SSLPeerUnverifiedException {
        boolean z = this.f90905irjuc;
        if (z) {
            Certificate[] serverCertificates = z ? this.f90903chmha.getServerCertificates() : new Certificate[0];
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (Certificate certificate : serverCertificates) {
                byte[] encoded = ((X509Certificate) certificate).getPublicKey().getEncoded();
                messageDigest.update(encoded, 0, encoded.length);
                if (wlgrx.f90911irjuc.contains(Base64.encodeToString(messageDigest.digest(), 2))) {
                    return;
                }
            }
            throw new SSLPeerUnverifiedException("Unidentified server.");
        }
    }

    public final chmha.irjuc cqqlq() {
        String string;
        chmha.irjuc irjucVar = (chmha.irjuc) this.f90904cqqlq.irjuc(chmha.irjuc.class);
        if (irjuc() == null) {
            irjucVar.f90878chmha = false;
            irjucVar.f90879cqqlq = "http(s)  url connection is null, please check logs from same {APIManager}";
            irjucVar.f90880irjuc = -1;
            return irjucVar;
        }
        try {
            irjuc().connect();
            chmha();
            if (this.f90907rmqfk != null) {
                OutputStream outputStream = irjuc().getOutputStream();
                outputStream.write(this.f90907rmqfk.getBytes());
                outputStream.flush();
                outputStream.close();
            }
            int responseCode = irjuc().getResponseCode();
            URL url = irjuc().getURL();
            String string2 = url != null ? url.toString() : "";
            if (200 > responseCode || responseCode >= 300) {
                InputStream errorStream = irjuc().getErrorStream();
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
                String string3 = sb.toString();
                irjucVar.f90880irjuc = responseCode;
                irjucVar.f90879cqqlq = string3;
                irjucVar.f90878chmha = false;
                if (!irjuc().getURL().getPath().contains("/apis/v2/sdk/event")) {
                    krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) this.f90904cqqlq.irjuc(krrvc.cqqlq.class);
                    cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_NETWORK_ERROR").irjuc("errorMessage", irjucVar.f90879cqqlq));
                }
                string = string3;
            } else {
                InputStream inputStream = irjuc().getInputStream();
                StringBuilder sb2 = new StringBuilder();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    String line2 = bufferedReader2.readLine();
                    if (line2 == null) {
                        break;
                    }
                    sb2.append(line2);
                }
                bufferedReader2.close();
                string = sb2.toString();
                irjucVar.f90880irjuc = responseCode;
                irjucVar.f90879cqqlq = string;
                irjucVar.f90878chmha = true;
            }
            rcibs.irjuc("APIManager", "Url: " + string2 + "\nStatus Code: " + responseCode + "\nResponse: " + string);
            return irjucVar;
        } catch (Exception e2) {
            rcibs.irjuc("APIManager", e2.getMessage(), e2);
            String message = e2.getMessage();
            irjucVar.f90880irjuc = -1;
            irjucVar.f90879cqqlq = message;
            irjucVar.f90878chmha = false;
            return irjucVar;
        }
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        String message;
        String str;
        this.f90904cqqlq = jmjouVar;
        try {
            URL url = new URL((String) chmhaVar.irjuc(PaymentConstants.URL, null));
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) chmhaVar.irjuc("isPost", bool)).booleanValue();
            boolean zStartsWith = url.toString().startsWith("https://");
            this.f90905irjuc = zStartsWith;
            if (zStartsWith) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                this.f90903chmha = httpsURLConnection;
                httpsURLConnection.setReadTimeout(15000);
                httpsURLConnection.setConnectTimeout(15000);
                if (zBooleanValue) {
                    httpsURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
                    httpsURLConnection.setDoOutput(true);
                } else {
                    httpsURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_GET);
                }
                this.f90903chmha.setSSLSocketFactory(new gvumm());
                this.f90903chmha.setHostnameVerifier((HostnameVerifier) this.f90904cqqlq.irjuc(rmqfk.class));
            } else {
                HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                this.f90906jmjou = httpURLConnection;
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                if (zBooleanValue) {
                    httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
                    httpURLConnection.setDoOutput(true);
                } else {
                    httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_GET);
                }
            }
            this.f90904cqqlq.getClass();
            HashMap map = new HashMap();
            irjuc().setUseCaches(((Boolean) chmhaVar.irjuc("useCache", bool)).booleanValue());
            irjuc().setDefaultUseCaches(((Boolean) chmhaVar.irjuc("defaultCache", bool)).booleanValue());
            this.f90907rmqfk = (String) chmhaVar.irjuc(Constants.SessionReplay.OFFLINE_KEY_BODY, null);
            irjuc((Map) chmhaVar.irjuc("headers", map));
        } catch (ProtocolException e2) {
            message = e2.getMessage();
            str = "ProtocolException caught with message = {";
            this.f90904cqqlq.cqqlq().irjuc("APIManager", w.D(str, message, "}"));
        } catch (IOException e3) {
            message = e3.getMessage();
            str = "IOException caught with message = {";
            this.f90904cqqlq.cqqlq().irjuc("APIManager", w.D(str, message, "}"));
        } catch (KeyManagementException e4) {
            message = e4.getMessage();
            str = "KeyManagementException caught with message = {";
            this.f90904cqqlq.cqqlq().irjuc("APIManager", w.D(str, message, "}"));
        } catch (NoSuchAlgorithmException e5) {
            message = e5.getMessage();
            str = "NoSuchAlgorithmException caught with message = {";
            this.f90904cqqlq.cqqlq().irjuc("APIManager", w.D(str, message, "}"));
        }
    }

    public final void irjuc(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        URL url = irjuc().getURL();
        if (url != null) {
            sb.append(url.toString() + "\n");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            irjuc().setRequestProperty(entry.getKey(), entry.getValue());
            sb.append("Header :" + entry.getKey() + ":" + entry.getValue());
            sb.append('\n');
        }
        if (this.f90907rmqfk != null) {
            sb.append("Body: " + this.f90907rmqfk);
        }
        rcibs.irjuc("APIManager", sb.toString());
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return false;
    }

    public final HttpURLConnection irjuc() {
        return this.f90905irjuc ? this.f90903chmha : this.f90906jmjou;
    }
}
