package dphej;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.phonepe.intent.sdk.api.PhonePe;
import com.phonepe.intent.sdk.api.PhonePeInitException;
import java.net.URL;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import jmjou.jmjou;
import krrvc.oohtx;
import krrvc.rcibs;
import qwsnv.gvumm;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class irjuc extends WebViewClient {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public static List<String> f27401cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public static boolean f27402irjuc;

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (f27402irjuc) {
            try {
                jmjou objectFactory = PhonePe.getObjectFactory();
                if (webView == null || webResourceRequest == null || webResourceRequest.getUrl() == null || webResourceRequest.getMethod().matches(APIConstants.HTTP_REQUEST_TYPE_POST) || !oohtx.chmha(objectFactory)) {
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
                Uri url = webResourceRequest.getUrl();
                String path = url.getPath();
                boolean z = false;
                for (int i2 = 0; i2 < f27401cqqlq.size(); i2++) {
                    if (path.endsWith(f27401cqqlq.get(i2))) {
                        z = true;
                    }
                }
                if (z) {
                    try {
                        URL url2 = new URL(url.toString());
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url2.openConnection());
                        httpsURLConnection.setSSLSocketFactory(new gvumm());
                        httpsURLConnection.setRequestMethod(webResourceRequest.getMethod());
                        httpsURLConnection.setUseCaches(true);
                        httpsURLConnection.connect();
                        int responseCode = httpsURLConnection.getResponseCode();
                        if (responseCode >= 200 && responseCode < 400) {
                            String contentType = httpsURLConnection.getContentType();
                            if (contentType != null) {
                                int iIndexOf = contentType.indexOf("; charset=");
                                String strSubstring = iIndexOf >= 0 ? contentType.substring(0, iIndexOf) : contentType;
                                String strSubstring2 = iIndexOf >= 0 ? contentType.substring(iIndexOf + 10) : "UTF-8";
                                rcibs.irjuc("WEB_VIEW_CLIENT", url2.toString());
                                return new WebResourceResponse(strSubstring, strSubstring2, httpsURLConnection.getInputStream());
                            }
                            rcibs.cqqlq("WEB_VIEW_CLIENT", "failed to intercept request because of either content_type is null or invalid. content_type = {" + contentType + "}");
                        }
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    } catch (Exception e2) {
                        rcibs.cqqlq("WEB_VIEW_CLIENT", "failed to intercept the request, because of throwable = {" + e2.getMessage() + "}");
                    }
                } else {
                    rcibs.irjuc("WEB_VIEW_CLIENT", String.format("request check 2 = {url:%s, method:%s} is not a valid candidate for interception", url, webResourceRequest.getMethod()));
                }
            } catch (PhonePeInitException e3) {
                rcibs.irjuc("WEB_VIEW_CLIENT", e3.getMessage(), e3);
            }
        } else {
            rcibs.chmha("WEB_VIEW_CLIENT", "Precache has been disabled either by merchant or config");
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }
}
