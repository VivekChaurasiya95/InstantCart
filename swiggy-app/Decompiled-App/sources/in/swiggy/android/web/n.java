package in.swiggy.android.web;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.MailTo;
import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.y;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n extends WebViewClient {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.web.utility.f f68609a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f68610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f68612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f68613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f68614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f68615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f68616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f68617j;

    public n(in.swiggy.android.web.utility.f fVar, d0 d0Var, b bVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar2, boolean z, String str, HashMap map) {
        String name;
        sharedPreferences.getClass();
        this.f68609a = fVar;
        this.b = bVar;
        this.f68610c = sharedPreferences;
        this.f68611d = bVar2;
        this.f68612e = z;
        this.f68613f = str;
        this.f68614g = map;
        this.f68615h = new HashMap();
        this.f68617j = "";
        if (com.facebook.appevents.j.O(sharedPreferences.getString("android_enable_service_worker_client", "true"), false)) {
            if (this.f68616i == null) {
                this.f68616i = new m(this);
            }
            if (d0Var != null) {
                try {
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new SwiggyWebViewClient$serviceWorker$2(this, null), 2);
                } catch (Exception e2) {
                    if (getClass().isAnonymousClass()) {
                        name = getClass().getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = getClass().getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.l(name, e2);
                }
            }
        }
    }

    public static WebResourceResponse a(WebResourceRequest webResourceRequest, n nVar, WebView webView) {
        Uri url;
        String string;
        if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (string = url.toString()) != null) {
            nVar.f(string, nVar.f68617j);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public static WebResourceResponse b(String str, n nVar, WebView webView) {
        if (str != null) {
            nVar.f(str, nVar.f68617j);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public static final void c(n nVar, String str, String str2) {
        nVar.g(str, "web_caching_error_event", "unexpected", androidx.compose.ui.unit.a.p("error", str2));
    }

    public static /* synthetic */ void i(n nVar, String str, String str2, Long l2, int i2) {
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        nVar.h(str, str2, l2, null);
    }

    public final in.swiggy.android.web.utility.f d() {
        return this.f68609a;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
        if (str == null || ((Long) this.f68615h.get(str)) != null) {
            return;
        }
        i(this, str, "finished", null, 12);
    }

    public final void e(String str, String str2) {
        try {
            if (in.swiggy.android.analytics.newrelic.m.a()) {
                HashMap map = new HashMap();
                map.put(PaymentConstants.URL, str);
                in.swiggy.android.analytics.newrelic.b bVar = this.f68611d;
                if (bVar != null) {
                    bVar.a(str2, map);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void f(String str, String str2) {
        Boolean boolValueOf;
        in.swiggy.android.web.utility.f fVar = this.f68609a;
        if (fVar != null) {
            boolean zContainsKey = true;
            if (Intrinsics.e(fVar.b.getString("enable_revamped_webview_cache_miss", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
                in.swiggy.android.web.utility.f fVar2 = this.f68609a;
                if (fVar2 != null) {
                    str2.getClass();
                    if (str == null) {
                        zContainsKey = false;
                    } else if (!Boolean.valueOf(fVar2.b(str, str2)).equals(Boolean.TRUE)) {
                        zContainsKey = fVar2.f68671h.containsKey(str);
                    }
                    boolValueOf = Boolean.valueOf(zContainsKey);
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                    e(str, "webview_asset_miss");
                    return;
                }
            }
        }
        e(str, "cache_miss");
    }

    public final void g(String str, String str2, String str3, HashMap map) {
        HashMap mapO;
        try {
            if (in.swiggy.android.analytics.newrelic.m.a()) {
                HashMap map2 = new HashMap();
                map2.put(PaymentConstants.URL, str);
                map2.put("is_old_web_stack", Boolean.valueOf(this.f68612e));
                map2.put("web_old_stack_component", this.f68613f);
                map2.putAll(map);
                b bVar = this.b;
                if (bVar != null && (mapO = bVar.o()) != null) {
                    map2.putAll(mapO);
                }
                NewRelic.recordCustomEvent(str2, str3, map2);
            }
        } catch (Throwable unused) {
        }
    }

    public final void h(String str, String str2, Long l2, HashMap map) {
        HashMap map2 = new HashMap();
        if (l2 != null) {
            map2.put("loadTime", l2);
        }
        if (map != null) {
            map2.putAll(map);
        }
        HashMap map3 = this.f68614g;
        if (map3 != null) {
            map2.putAll(map3);
        }
        g(str, "web_page_event", str2, map2);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    public final String j(WebResourceRequest webResourceRequest) {
        String str;
        Map<String, String> requestHeaders;
        Map<String, String> requestHeaders2;
        if (webResourceRequest != null && (requestHeaders2 = webResourceRequest.getRequestHeaders()) != null) {
            requestHeaders2.get(SubscriptionPurchaseResolver.QUERY_PARAM_BL);
        }
        if (this.f68617j.length() == 0) {
            if (webResourceRequest == null || (requestHeaders = webResourceRequest.getRequestHeaders()) == null) {
                str = "";
            } else {
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = SubscriptionPurchaseResolver.QUERY_PARAM_BL.toLowerCase(locale);
                lowerCase.getClass();
                str = requestHeaders.get(lowerCase);
                if (str == null) {
                    str = "";
                }
            }
            this.f68617j = str;
        }
        return this.f68617j;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        WebViewInstrumentationCallbacks.onPageFinishedCalled(this, webView, str);
        super.onPageFinished(webView, str);
        if (str != null) {
            HashMap map = this.f68615h;
            Long l2 = (Long) map.get(str);
            if (l2 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l2.longValue();
                map.remove(str);
                i(this, str, "finished", Long.valueOf(jCurrentTimeMillis), 8);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        if (str != null) {
            this.f68615h.put(str, Long.valueOf(System.currentTimeMillis()));
            i(this, str, "started", null, 12);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Uri url;
        String string;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string = url.toString()) == null) {
            return;
        }
        HashMap map = this.f68615h;
        Long l2 = (Long) map.get(string);
        if (l2 == null) {
            i(this, string, "failed", null, 12);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l2.longValue();
        map.remove(string);
        HashMap map2 = new HashMap();
        map2.put(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, String.valueOf(webResourceError != null ? webResourceError.getDescription() : null));
        map2.put(CLConstants.FIELD_ERROR_CODE, String.valueOf(webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null));
        h(string, "failed", Long.valueOf(jCurrentTimeMillis), map2);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) throws Throwable {
        String strF;
        String strE;
        String strM;
        Throwable th;
        String str;
        String strH;
        String strE2;
        this.f68617j = j(webResourceRequest);
        BufferedInputStream bufferedInputStream = null;
        String strValueOf = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        String str2 = this.f68617j;
        in.swiggy.android.web.utility.f fVar = this.f68609a;
        ArrayList arrayListG = fVar != null ? fVar.g() : null;
        boolean zE = Intrinsics.e(this.f68610c.getString("android_intercept_web_links_v4", "true"), "true");
        if (arrayListG != null) {
            Boolean boolValueOf = Boolean.valueOf(arrayListG.isEmpty());
            Boolean bool = Boolean.TRUE;
            if (!boolValueOf.equals(bool) && zE) {
                in.swiggy.android.web.utility.f fVar2 = this.f68609a;
                String strSubstring = "";
                if (Intrinsics.e(fVar2 != null ? Boolean.valueOf(fVar2.b(strValueOf, str2)) : null, bool)) {
                    in.swiggy.android.web.utility.f fVar3 = this.f68609a;
                    String strH2 = fVar3 != null ? fVar3.h(strValueOf) : null;
                    if (strH2 != null && strH2.length() > 1) {
                        strSubstring = strH2.substring(StringsKt.U(6, strH2, CLConstants.DOT_SALT_DELIMETER) + 1, strH2.length());
                    }
                } else if (strValueOf.length() > 1) {
                    strSubstring = strValueOf.substring(StringsKt.U(6, strValueOf, CLConstants.DOT_SALT_DELIMETER) + 1, strValueOf.length());
                }
                in.swiggy.android.web.utility.f fVar4 = this.f68609a;
                boolean zE2 = Intrinsics.e(fVar4 != null ? Boolean.valueOf(fVar4.b(strValueOf, str2)) : null, bool);
                in.swiggy.android.web.utility.f fVar5 = this.f68609a;
                if (zE2) {
                    if (fVar5 != null) {
                        strF = fVar5.h(strValueOf);
                    } else {
                        strF = null;
                    }
                } else if (fVar5 != null) {
                    strF = in.swiggy.android.web.utility.f.f(strValueOf);
                } else {
                    strF = null;
                }
                if (com.facebook.appevents.j.C(Boolean.valueOf(CollectionsKt.N(arrayListG, strF)))) {
                    return a(webResourceRequest, this, webView);
                }
                in.swiggy.android.web.utility.f fVar6 = this.f68609a;
                boolean zE3 = Intrinsics.e(fVar6 != null ? Boolean.valueOf(fVar6.b(strValueOf, str2)) : null, bool);
                in.swiggy.android.web.utility.f fVar7 = this.f68609a;
                if (zE3) {
                    if (fVar7 == null || (strH = fVar7.h(strValueOf)) == null || !fVar7.c(strH) || (strE2 = fVar7.e()) == null) {
                        strM = null;
                    } else {
                        strM = defpackage.w.m(strE2, RemoteSettings.FORWARD_SLASH_STRING, strH);
                    }
                } else if (fVar7 != null) {
                    String strF2 = in.swiggy.android.web.utility.f.f(strValueOf);
                    if (!fVar7.c(strF2) || (strE = fVar7.e()) == null || strF2 == null) {
                        strM = null;
                    } else {
                        strM = defpackage.w.m(strE, RemoteSettings.FORWARD_SLASH_STRING, strF2);
                    }
                } else {
                    strM = null;
                }
                if (strM != null && strM.length() > 0) {
                    String strA = y.A(strSubstring);
                    if (strA == null || StringsKt.T(strA)) {
                        try {
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(strM));
                            try {
                                String strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(bufferedInputStream2);
                                bufferedInputStream2.close();
                                str = strGuessContentTypeFromStream;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = bufferedInputStream2;
                                if (bufferedInputStream == null) {
                                    throw th;
                                }
                                bufferedInputStream.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        str = strA;
                    }
                    if (str != null && str.length() > 0) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(new File(strM));
                            e(strValueOf, "cache_hit");
                            HashMap map = new HashMap();
                            map.put("Access-Control-Allow-Origin", ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
                            return new WebResourceResponse(str, "utf-8", 200, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, map, fileInputStream);
                        } catch (FileNotFoundException e2) {
                            c(this, strValueOf, e2.toString());
                            return a(webResourceRequest, this, webView);
                        }
                    }
                }
                return a(webResourceRequest, this, webView);
            }
        }
        return a(webResourceRequest, this, webView);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        String name;
        String name2;
        if (str != null) {
            if (x.x(str, "tel:", false)) {
                b bVar = this.b;
                if (bVar != null) {
                    Uri uri = Uri.parse(str);
                    uri.getClass();
                    bVar.b(com.facebook.appevents.j.O(this.f68610c.getString("use_dial_intent_android", "true"), true), uri);
                    return true;
                }
            } else if (x.x(str, "mailto:", false)) {
                try {
                    MailTo mailTo = MailTo.parse(str);
                    b bVar2 = this.b;
                    if (bVar2 != null) {
                        String to = mailTo.getTo();
                        to.getClass();
                        bVar2.p(to, mailTo.getSubject(), mailTo.getBody(), mailTo.getCc());
                        return true;
                    }
                } catch (Exception e2) {
                    if (getClass().isAnonymousClass()) {
                        name = getClass().getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = getClass().getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.l(name, e2);
                }
            } else if (!x.x(str, "https", false) && !x.x(str, "http", false)) {
                if (webView != null) {
                    try {
                        webView.evaluateJavascript("javascript:try{globalJSBridgeHandler('{\"type\":\"ALLOW_THIRD_PARTY_INTENT\"}')}catch(error){}", new in.swiggy.android.feature.web.c(str, webView, 1));
                        return true;
                    } catch (Exception e3) {
                        if (getClass().isAnonymousClass()) {
                            name2 = getClass().getName();
                            if (name2.length() > 23) {
                                name2 = name2.substring(name2.length() - 23, name2.length());
                            }
                        } else {
                            name2 = getClass().getSimpleName();
                            if (name2.length() > 23) {
                                name2 = name2.substring(0, 23);
                            }
                        }
                        w.l(name2, e3);
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                }
            }
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        if (str2 != null) {
            HashMap map = this.f68615h;
            Long l2 = (Long) map.get(str2);
            if (l2 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l2.longValue();
                map.remove(str2);
                HashMap map2 = new HashMap();
                map2.put(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, str);
                map2.put(CLConstants.FIELD_ERROR_CODE, Integer.valueOf(i2));
                h(str2, "failed", Long.valueOf(jCurrentTimeMillis), map2);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : null;
        if (webResourceRequest.getUrl() != null && string != null && x.x(string, "tel:", false)) {
            b bVar = this.b;
            if (bVar != null) {
                Uri uri = Uri.parse(string);
                uri.getClass();
                bVar.b(com.facebook.appevents.j.O(this.f68610c.getString("use_dial_intent_android", "true"), true), uri);
            }
            return true;
        }
        if ((string != null && x.x(string, "https", false)) || (string != null && x.x(string, "http", false))) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        try {
            webView.evaluateJavascript("javascript:try{globalJSBridgeHandler('{\"type\":\"ALLOW_THIRD_PARTY_INTENT\"}')}catch(error){}", new in.swiggy.android.feature.web.c(string, webView, 1));
            return true;
        } catch (Exception unused) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) throws Throwable {
        String strF;
        String strE;
        String strM;
        Throwable th;
        String str2;
        String strH;
        String strE2;
        String str3 = this.f68617j;
        in.swiggy.android.web.utility.f fVar = this.f68609a;
        BufferedInputStream bufferedInputStream = null;
        ArrayList arrayListG = fVar != null ? fVar.g() : null;
        boolean zE = Intrinsics.e(this.f68610c.getString("android_intercept_web_links_v4", "true"), "true");
        if (arrayListG != null) {
            Boolean boolValueOf = Boolean.valueOf(arrayListG.isEmpty());
            Boolean bool = Boolean.TRUE;
            if (!boolValueOf.equals(bool) && zE) {
                in.swiggy.android.web.utility.f fVar2 = this.f68609a;
                String strSubstring = "";
                if (Intrinsics.e(fVar2 != null ? Boolean.valueOf(fVar2.b(str, str3)) : null, bool)) {
                    in.swiggy.android.web.utility.f fVar3 = this.f68609a;
                    String strH2 = fVar3 != null ? fVar3.h(str) : null;
                    if (strH2 != null && strH2.length() > 1) {
                        strSubstring = strH2.substring(StringsKt.U(6, strH2, CLConstants.DOT_SALT_DELIMETER) + 1, strH2.length());
                    }
                } else if (str != null && str.length() > 1) {
                    strSubstring = str.substring(StringsKt.U(6, str, CLConstants.DOT_SALT_DELIMETER) + 1, str.length());
                }
                in.swiggy.android.web.utility.f fVar4 = this.f68609a;
                boolean zE2 = Intrinsics.e(fVar4 != null ? Boolean.valueOf(fVar4.b(str, str3)) : null, bool);
                in.swiggy.android.web.utility.f fVar5 = this.f68609a;
                if (zE2) {
                    if (fVar5 != null) {
                        strF = fVar5.h(str);
                    } else {
                        strF = null;
                    }
                } else if (fVar5 != null) {
                    strF = in.swiggy.android.web.utility.f.f(str);
                } else {
                    strF = null;
                }
                if (com.facebook.appevents.j.C(Boolean.valueOf(CollectionsKt.N(arrayListG, strF)))) {
                    return b(str, this, webView);
                }
                in.swiggy.android.web.utility.f fVar6 = this.f68609a;
                boolean zE3 = Intrinsics.e(fVar6 != null ? Boolean.valueOf(fVar6.b(str, str3)) : null, bool);
                in.swiggy.android.web.utility.f fVar7 = this.f68609a;
                if (zE3) {
                    if (fVar7 == null || (strH = fVar7.h(str)) == null || !fVar7.c(strH) || (strE2 = fVar7.e()) == null) {
                        strM = null;
                    } else {
                        strM = defpackage.w.m(strE2, RemoteSettings.FORWARD_SLASH_STRING, strH);
                    }
                } else if (fVar7 == null || str == null) {
                    strM = null;
                } else {
                    String strF2 = in.swiggy.android.web.utility.f.f(str);
                    if (!fVar7.c(strF2) || (strE = fVar7.e()) == null || strF2 == null) {
                        strM = null;
                    } else {
                        strM = defpackage.w.m(strE, RemoteSettings.FORWARD_SLASH_STRING, strF2);
                    }
                }
                if (strM != null && strM.length() > 0) {
                    String strA = y.A(strSubstring);
                    if (strA == null || StringsKt.T(strA)) {
                        try {
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(strM));
                            try {
                                String strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(bufferedInputStream2);
                                bufferedInputStream2.close();
                                str2 = strGuessContentTypeFromStream;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = bufferedInputStream2;
                                if (bufferedInputStream == null) {
                                    throw th;
                                }
                                bufferedInputStream.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        str2 = strA;
                    }
                    if (str2 != null && str2.length() > 0) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(new File(strM));
                            if (str != null) {
                                e(str, "cache_hit");
                            }
                            HashMap map = new HashMap();
                            map.put("Access-Control-Allow-Origin", ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
                            return new WebResourceResponse(str2, "utf-8", 200, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, map, fileInputStream);
                        } catch (FileNotFoundException e2) {
                            if (str != null) {
                                c(this, str, e2.toString());
                            }
                            return b(str, this, webView);
                        }
                    }
                }
                return b(str, this, webView);
            }
        }
        return b(str, this, webView);
    }
}
