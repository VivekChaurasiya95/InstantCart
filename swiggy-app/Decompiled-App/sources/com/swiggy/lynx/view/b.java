package com.swiggy.lynx.view;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.AttributeSet;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.camera.core.impl.utils.futures.j;
import androidx.work.impl.model.p;
import com.google.common.util.concurrent.h;
import com.moengage.core.internal.utils.f;
import com.swiggy.lynx.webinterface.c;
import com.swiggy.lynx.webinterface.d;
import com.swiggy.lynx.webinterface.e;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends WebView implements com.swiggy.lynx.webinterface.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27013a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f27014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f27015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f27017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f27018g;

    public b(Context context) {
        context.getClass();
        new LinkedHashMap();
        super(context);
        this.f27013a = "AndroidBridge";
        this.b = new ArrayList();
        this.f27014c = new LinkedHashMap();
        this.f27015d = new ArrayList();
        this.f27016e = "nativeResponse";
        e();
    }

    public final void c() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((com.swiggy.lynx.plugin.a) it.next()).c();
        }
    }

    @Override // android.webkit.WebView
    public final boolean canGoBack() {
        boolean z;
        Iterator it = this.b.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                com.swiggy.lynx.plugin.a aVar = (com.swiggy.lynx.plugin.a) it.next();
                if (z || aVar.d(getViewUpdateHandler())) {
                    z = true;
                }
            }
        }
        if (z) {
            return true;
        }
        if (!super.canGoBack()) {
            return false;
        }
        goBack();
        return true;
    }

    public final boolean d(WebResourceRequest webResourceRequest, e eVar) {
        for (Object obj : this.b) {
            obj.getClass();
        }
        return false;
    }

    public void e() {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        super.addJavascriptInterface(new d(this), this.f27013a);
    }

    public final void f(String str, Map map, boolean z) {
        str.getClass();
        map.getClass();
        if (!z) {
            super.loadUrl(str, map);
            return;
        }
        a aVar = this.f27018g;
        if (aVar != null) {
            ((in.swiggy.android.swiggylynx.webviewclient.e) aVar).s = true;
        }
        super.loadUrl(str, map);
    }

    public final void g(int i2, int i3, Intent intent) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((com.swiggy.lynx.plugin.a) it.next()).onActivityResult(i2, i3, intent);
        }
    }

    @NotNull
    public final c getViewUpdateHandler() {
        c cVar = this.f27017f;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("viewUpdateHandler");
        throw null;
    }

    public final void h(Intent intent) {
        intent.getClass();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((com.swiggy.lynx.plugin.a) it.next()).b(intent);
        }
    }

    public void i(String str) {
        str.getClass();
        arrow.core.c cVar = (arrow.core.c) arrow.typeclasses.d.a(new LynxWebView$getLynxRequest$1(str, this.f27014c, null));
        if (cVar instanceof arrow.core.b) {
            com.swiggy.lynx.model.request.c cVar2 = (com.swiggy.lynx.model.request.c) ((arrow.core.b) cVar).f12914a;
            Context context = getContext();
            context.getClass();
            new Handler(context.getMainLooper()).post(new j(25, (SwiggyLynxWebView) this, cVar2));
            return;
        }
        if (!(cVar instanceof arrow.core.a)) {
            p.j();
            return;
        }
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar = ((arrow.core.a) cVar).f12913a;
        String strQ = aVar.q();
        int iS = aVar.s();
        String strP = aVar.p();
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        a(strQ, iS, strP, aVar2, aVar2.serializer());
    }

    public final void j(String str, String str2, int i2, String str3, Object obj, KSerializer kSerializer) {
        f fVar = new f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "type", str);
        in.swiggy.android.feature.logout.a.S(fVar, "requestId", str2);
        in.swiggy.android.feature.logout.a.R(fVar, "statusCode", Integer.valueOf(i2));
        if (obj != null) {
            in.swiggy.android.feature.logout.a.S(fVar, PaymentConstants.PAYLOAD, kotlinx.serialization.json.b.f88604d.d(kSerializer, obj));
        }
        if (str3 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "statusMessage", str3);
        }
        z zVarB = fVar.b();
        Context context = getContext();
        context.getClass();
        new Handler(context.getMainLooper()).post(new h(27, this, zVarB));
    }

    public final void setPlugins(@NotNull com.swiggy.lynx.plugin.a... aVarArr) {
        aVarArr.getClass();
        f0.v(this.b, aVarArr);
        for (com.swiggy.lynx.plugin.a aVar : aVarArr) {
            Iterator it = aVar.e().iterator();
            while (it.hasNext()) {
                this.f27014c.put((com.swiggy.lynx.plugin.d) it.next(), aVar);
            }
        }
    }

    public final void setViewUpdateHandler(@NotNull c cVar) {
        cVar.getClass();
        this.f27017f = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebView
    public void setWebViewClient(@NotNull WebViewClient webViewClient) {
        webViewClient.getClass();
        if (!(webViewClient instanceof a)) {
            throw new Exception("passed WebViewClient must implement LynxWebViewClient");
        }
        this.f27018g = (a) webViewClient;
        super.setWebViewClient(webViewClient);
    }

    public final void setWhiteListedDomains(@NotNull List<String> list) {
        list.getClass();
        this.f27015d.addAll(list);
    }

    public b(Context context, AttributeSet attributeSet) {
        context.getClass();
        new LinkedHashMap();
        super(context, attributeSet);
        this.f27013a = "AndroidBridge";
        this.b = new ArrayList();
        this.f27014c = new LinkedHashMap();
        this.f27015d = new ArrayList();
        this.f27016e = "nativeResponse";
        e();
    }

    public b(Context context, AttributeSet attributeSet, int i2) {
        context.getClass();
        new LinkedHashMap();
        super(context, attributeSet, i2);
        this.f27013a = "AndroidBridge";
        this.b = new ArrayList();
        this.f27014c = new LinkedHashMap();
        this.f27015d = new ArrayList();
        this.f27016e = "nativeResponse";
        e();
    }
}
