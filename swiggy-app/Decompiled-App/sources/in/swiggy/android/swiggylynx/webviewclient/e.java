package in.swiggy.android.swiggylynx.webviewclient;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.web.n;
import in.swiggy.android.web.utility.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends n implements com.swiggy.lynx.view.a {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f66103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f66104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SharedPreferences f66105m;
    public final OkHttpClient n;
    public final in.swiggy.android.commons.utils.contextservice.c o;
    public final in.swiggy.android.swiggylynx.network.b p;
    public in.swiggy.android.commonsui.ui.service.a q;
    public final Boolean r;
    public boolean s;
    public boolean t;
    public volatile boolean u;
    public final HashMap v;
    public final Lazy w;
    public final Lazy x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, d0 d0Var, Context context, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.commons.utils.gson.c cVar, OkHttpClient okHttpClient, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.analytics.newrelic.b bVar3, HashMap map, in.swiggy.android.swiggylynx.network.b bVar4, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.ui.service.a aVar, Boolean bool) {
        super(new f(context, sharedPreferences, bVar2, cVar, iFeatureFlags), d0Var, bVar, sharedPreferences, bVar3, false, "lynx_component", map);
        sharedPreferences.getClass();
        bVar2.getClass();
        cVar.getClass();
        okHttpClient.getClass();
        cVar2.getClass();
        bVar4.getClass();
        this.f66103k = bVar;
        this.f66104l = context;
        this.f66105m = sharedPreferences;
        this.n = okHttpClient;
        this.o = cVar2;
        this.p = bVar4;
        this.q = aVar;
        this.r = bool;
        this.v = new HashMap();
        final int i2 = 0;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.webviewclient.c
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i3 = i2;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        zO = j.O(eVar.f66105m.getString("instamart_hide_loader_on_page_finished_enabled", "true"), false);
                        break;
                    default:
                        zO = Intrinsics.e(eVar.f66105m.getString("android_webview_http_error_logging_enabled", "true"), "true");
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i3 = 1;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.webviewclient.c
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        zO = j.O(eVar.f66105m.getString("instamart_hide_loader_on_page_finished_enabled", "true"), false);
                        break;
                    default:
                        zO = Intrinsics.e(eVar.f66105m.getString("android_webview_http_error_logging_enabled", "true"), "true");
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
    }

    public static WebResourceResponse m(Context context, InputStream inputStream, String str, String str2) {
        String name;
        byte[] bytes;
        HashMap mapP = androidx.compose.ui.unit.a.p("Access-Control-Allow-Origin", ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
        if (context != null && inputStream != null) {
            try {
                if (Intrinsics.e(str, "text/html")) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (byteArray != null) {
                        in.swiggy.android.swiggylynx.network.dns.b.Companion.getClass();
                        String strA = in.swiggy.android.swiggylynx.network.dns.a.a(context, byteArray);
                        if (strA != null) {
                            bytes = strA.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                        } else {
                            bytes = null;
                        }
                        return new WebResourceResponse(str, str2, new ByteArrayInputStream(bytes));
                    }
                }
            } catch (Throwable th) {
                if (e.class.isAnonymousClass()) {
                    name = e.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = e.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, th);
            }
        }
        return new WebResourceResponse(str, str2, 200, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, mapP, inputStream);
    }

    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        in.swiggy.android.commonsui.ui.service.a aVar;
        super.doUpdateVisitedHistory(webView, str, z);
        if (str == null || (aVar = this.q) == null) {
            return;
        }
        aVar.W(str);
    }

    public final void k() {
        this.b = null;
        this.f68609a = null;
        this.f68616i = null;
        this.f66104l = null;
        this.f66103k = null;
        this.q = null;
    }

    public final void l(WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (Intrinsics.e(webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null, Boolean.TRUE)) {
            b bVar = this.f66103k;
            if (webResourceError == null) {
                if (bVar != null) {
                    b.e(bVar, true, false, webResourceRequest, null, 16);
                }
            } else if (bVar != null) {
                int errorCode = webResourceError.getErrorCode();
                CharSequence description = webResourceError.getDescription();
                description.getClass();
                b.e(bVar, true, false, webResourceRequest, new com.swiggy.lynx.webinterface.e(errorCode, description), 16);
            }
        }
    }

    public final boolean n() {
        Intent intent;
        Boolean bool = this.r;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context context = this.f66104l;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (intent = activity.getIntent()) == null) {
            return false;
        }
        return intent.getBooleanExtra("darkTheme", false);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
        if (!n() || webView == null) {
            return;
        }
        webView.setAlpha(1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        b bVar;
        b bVar2;
        if (this.t) {
            bVar = this.f66103k;
            if (Intrinsics.e(bVar != null ? Boolean.valueOf(bVar.getO2()) : null, Boolean.TRUE) && ((Boolean) this.w.getF87262a()).booleanValue() && (bVar2 = this.f66103k) != null) {
                bVar2.b1(false);
            }
        } else {
            b bVar3 = this.f66103k;
            if (j.C(bVar3 != null ? Boolean.valueOf(bVar3.getO2()) : null)) {
                b bVar4 = this.f66103k;
                if (bVar4 != null) {
                    bVar4.b1(false);
                }
            } else {
                bVar = this.f66103k;
                if (Intrinsics.e(bVar != null ? Boolean.valueOf(bVar.getO2()) : null, Boolean.TRUE)) {
                    bVar2.b1(false);
                }
            }
        }
        if (this.s) {
            this.s = false;
            if (webView != null) {
                webView.clearHistory();
            }
        }
        super.onPageFinished(webView, str);
        b bVar5 = this.f66103k;
        if (bVar5 != null) {
            bVar5.o1(str);
        }
    }

    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        b bVar = this.f66103k;
        if (bVar != null) {
            boolean z = false;
            if (str != null && StringsKt.K(str, "refund-policy", false)) {
                z = true;
            }
            b.e(bVar, false, true ^ z, null, null, 28);
        }
        b bVar2 = this.f66103k;
        if (bVar2 != null) {
            bVar2.o0(str);
        }
        if (n()) {
            if (webView != null) {
                webView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            if (webView != null) {
                try {
                    webView.evaluateJavascript("\n        (function() {\n            console.log('Before override:', window.matchMedia('(prefers-color-scheme: dark)').matches);\n            const originalMatchMedia = window.matchMedia;\n            window.matchMedia = function(query) {\n                if (query.trim() === '(prefers-color-scheme: dark)') {\n                    return {\n                        matches: true,\n                        media: query,\n                        onchange: null,\n                        addListener: function() {},\n                        removeListener: function() {},\n                        addEventListener: function() {},\n                        removeEventListener: function() {},\n                        dispatchEvent: function() { return false; }\n                    };\n                }\n                return originalMatchMedia.call(window, query);\n            };\n            console.log('After override:', window.matchMedia('(prefers-color-scheme: dark)').matches);\n        })();\n    ", null);
                } catch (Exception e2) {
                    w.l("WebViewDarkThemeHelper", e2);
                }
            }
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (!Intrinsics.e(webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null, Boolean.TRUE) || webResourceError == null || webResourceError.getErrorCode() != -2) {
            l(webResourceRequest, webResourceError);
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            return;
        }
        String string = this.f66105m.getString("web_custom_lookup_enabled_v2", "true");
        if (string == null) {
            string = "";
        }
        if (!j.O(string, true) || webResourceRequest == null || !((in.swiggy.android.commons.utils.contextservice.b) this.o).J()) {
            l(webResourceRequest, webResourceError);
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            return;
        }
        this.t = true;
        if (webView != null) {
            webView.addJavascriptInterface(new in.swiggy.android.swiggylynx.network.dns.b(this), "interception");
        }
        if (webView != null) {
            String string2 = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(string2, requestHeaders);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        WebResourceRequest webResourceRequest2;
        String reasonPhrase;
        Uri url;
        String string;
        b bVar;
        if (!Intrinsics.e(webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null, Boolean.TRUE) || (bVar = this.f66103k) == null) {
            webResourceRequest2 = webResourceRequest;
        } else {
            webResourceRequest2 = webResourceRequest;
            b.e(bVar, true, false, webResourceRequest2, new com.swiggy.lynx.webinterface.e(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, "HTTPError"), 16);
        }
        if (((Boolean) this.x.getF87262a()).booleanValue()) {
            int statusCode = webResourceResponse != null ? webResourceResponse.getStatusCode() : 0;
            String str = "";
            if (webResourceResponse == null || (reasonPhrase = webResourceResponse.getReasonPhrase()) == null) {
                reasonPhrase = "";
            }
            if (webResourceRequest2 != null && (url = webResourceRequest2.getUrl()) != null && (string = url.toString()) != null) {
                str = string;
            }
            HashMap mapP = androidx.compose.ui.unit.a.p(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, reasonPhrase);
            mapP.put(CLConstants.FIELD_ERROR_CODE, Integer.valueOf(statusCode));
            mapP.put(PaymentConstants.URL, str);
            in.swiggy.android.analytics.newrelic.b bVar2 = this.f68611d;
            if (bVar2 != null) {
                bVar2.a("web_page_http_error_event", mapP);
            }
        }
        super.onReceivedHttpError(webView, webResourceRequest2, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String name;
        if (renderProcessGoneDetail != null) {
            if (e.class.isAnonymousClass()) {
                name = e.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = e.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.h(name, "Render process gone: didCrash: " + renderProcessGoneDetail.didCrash() + " rendererPriorityAtExit: " + renderProcessGoneDetail.rendererPriorityAtExit());
        }
        b bVar = this.f66103k;
        if (bVar == null) {
            return true;
        }
        bVar.x0(true, false, null, new com.swiggy.lynx.webinterface.e(-1, "Render process gone"), renderProcessGoneDetail != null ? renderProcessGoneDetail.didCrash() : false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x021b A[EDGE_INSN: B:108:0x021b->B:109:0x021c BREAK  A[LOOP:1: B:103:0x0208->B:137:?]] */
    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String name;
        String name2;
        String str;
        RequestBody requestBodyCreate;
        Charset charset;
        boolean z = true;
        WebResourceResponse webResourceResponseB = null;
        if (webResourceRequest == null || !this.t) {
            if (webResourceRequest != null) {
                in.swiggy.android.swiggylynx.network.b bVar = this.p;
                bVar.getClass();
                if (!((Boolean) bVar.f64919c.getF87262a()).booleanValue()) {
                    z = false;
                    break;
                }
                String string = webResourceRequest.getUrl().toString();
                string.getClass();
                List list = in.swiggy.android.swiggylynx.network.b.f64917d;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (!x.x(string, (String) it.next(), false));
                } else {
                    z = false;
                    break;
                }
                if (!j.C(Boolean.valueOf(z))) {
                    try {
                        webResourceResponseB = in.swiggy.android.swiggylynx.network.b.b(bVar.a(webResourceRequest));
                    } catch (Exception e2) {
                        if (in.swiggy.android.swiggylynx.network.b.class.isAnonymousClass()) {
                            name = in.swiggy.android.swiggylynx.network.b.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = in.swiggy.android.swiggylynx.network.b.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        w.l(name, e2);
                    }
                }
            }
            return webResourceResponseB != null ? webResourceResponseB : super.shouldInterceptRequest(webView, webResourceRequest);
        }
        try {
            Headers.Builder builder = new Headers.Builder();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            requestHeaders.getClass();
            for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                key.getClass();
                value.getClass();
                builder.add(key, value);
            }
            Uri url = webResourceRequest.getUrl();
            String string2 = webResourceRequest.getUrl().toString();
            string2.getClass();
            if (StringsKt.K(string2, "FETCH_INTERCEPT", false)) {
                String string3 = webResourceRequest.getUrl().toString();
                string3.getClass();
                String[] strArr = (String[]) new Regex("FETCH_INTERCEPT").i(string3).toArray(new String[0]);
                String str2 = strArr != null ? strArr[1] : null;
                if (str2 != null) {
                    HashMap map = this.v;
                    str = (String) map.get(str2);
                    map.remove(str2);
                } else {
                    str = null;
                }
                String string4 = webResourceRequest.getUrl().toString();
                string4.getClass();
                String[] strArr2 = (String[]) new Regex("FETCH_INTERCEPT").i(string4).toArray(new String[0]);
                url = Uri.parse(strArr2 != null ? strArr2[0] : null);
            } else {
                str = null;
            }
            Request.Builder builder2 = new Request.Builder();
            String string5 = url.toString();
            string5.getClass();
            Request.Builder builderUrl = builder2.url(string5);
            String method = webResourceRequest.getMethod();
            method.getClass();
            if (str != null) {
                RequestBody.Companion companion = RequestBody.INSTANCE;
                String str3 = webResourceRequest.getRequestHeaders().get(Constants.Network.CONTENT_TYPE_HEADER);
                requestBodyCreate = companion.create(str3 != null ? MediaType.INSTANCE.parse(str3) : null, str);
            } else {
                requestBodyCreate = null;
            }
            Request.Builder builderHeaders = builderUrl.method(method, requestBodyCreate).headers(builder.build());
            Request requestBuild = builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders);
            OkHttpClient okHttpClient = this.n;
            Response responseExecute = (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute();
            ResponseBody body = responseExecute.getBody();
            MediaType mediaType = body != null ? body.get$contentType() : null;
            if (!this.u && webView != null) {
                webView.postDelayed(new in.swiggy.android.imOverlay.ui.b(this, 25), 250L);
            }
            ResponseBody body2 = responseExecute.getBody();
            InputStream inputStreamByteStream = body2 != null ? body2.byteStream() : null;
            String type = mediaType != null ? mediaType.getType() : null;
            String subtype = mediaType != null ? mediaType.getSubtype() : null;
            if (type == null || !(!StringsKt.T(type))) {
                type = null;
            }
            if (subtype != null && (!StringsKt.T(subtype))) {
                type = type + RemoteSettings.FORWARD_SLASH_STRING + subtype;
            }
            return m(webView != null ? webView.getContext() : null, inputStreamByteStream, type, (mediaType == null || (charset = mediaType.charset(null)) == null) ? null : charset.toString());
        } catch (Exception e3) {
            if (e.class.isAnonymousClass()) {
                name2 = e.class.getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = e.class.getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            w.l(name2, e3);
            if (webView != null) {
                webView.post(new in.swiggy.android.splashrevamped.helper.e(this, webView, webResourceRequest));
            }
            return null;
        }
    }

    public /* synthetic */ e(b bVar, d0 d0Var, Context context, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.commons.utils.gson.c cVar, OkHttpClient okHttpClient, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.analytics.newrelic.b bVar3, HashMap map, in.swiggy.android.swiggylynx.network.b bVar4, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.ui.service.a aVar) {
        this(bVar, d0Var, context, sharedPreferences, bVar2, cVar, okHttpClient, cVar2, bVar3, map, bVar4, iFeatureFlags, aVar, null);
    }
}
