package in.swiggy.android.swiggylynx.ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.webkit.WebView;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class SwiggyLynxWebView extends com.swiggy.lynx.view.b {

    @NotNull
    public static final z Companion = new z();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f65937h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyLynxWebView(Context context) {
        super(context);
        context.getClass();
    }

    @Override // com.swiggy.lynx.webinterface.a
    public final void a(String str, int i2, String str2, Object obj, KSerializer kSerializer) {
        str.getClass();
        kSerializer.getClass();
        m(i2, str, str2);
        in.swiggy.android.commons.utils.w.e("SwiggyLynxWebView", "Failure Response: ".concat(kotlinx.serialization.json.b.f88604d.d(kSerializer, obj)));
        str.getClass();
        kSerializer.getClass();
        j("FAILED", str, i2, str2, obj, kSerializer);
    }

    @Override // android.webkit.WebView
    public final void addJavascriptInterface(Object obj, String str) {
        obj.getClass();
        str.getClass();
        super.addJavascriptInterface(obj, str);
    }

    @Override // com.swiggy.lynx.webinterface.a
    public final void b(String str, int i2, String str2, Object obj, KSerializer kSerializer) {
        str.getClass();
        kSerializer.getClass();
        m(i2, str, str2);
        in.swiggy.android.commons.utils.w.e("SwiggyLynxWebView", "Success Response: ".concat(kotlinx.serialization.json.b.f88604d.d(kSerializer, obj)));
        j("SUCCESS", str, 0, str2, obj, kSerializer);
    }

    @Override // com.swiggy.lynx.view.b
    public final void e() {
        try {
            super.e();
            WebView.setWebContentsDebuggingEnabled(false);
            if (Build.VERSION.SDK_INT >= 29) {
                getSettings().setForceDark(0);
            }
            in.swiggy.android.feature.logout.a.F(getContext().getApplicationContext()).edit().putString("userAgent", getSettings().getUserAgentString()).apply();
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("SwiggyLynxWebView", e2);
        }
    }

    public final in.swiggy.android.analytics.newrelic.b getNewrelicPerformanceUtils() {
        return this.f65937h;
    }

    @Override // com.swiggy.lynx.view.b
    public final void i(String str) {
        arrow.a aVar;
        Object obj;
        String str2;
        kotlinx.serialization.json.l lVar;
        Object obj2;
        str.getClass();
        try {
            aVar = new arrow.core.b(kotlinx.serialization.json.m.j(kotlinx.serialization.json.b.f88604d.e(str)));
        } catch (SerializationException unused) {
            aVar = new arrow.core.a(new com.swiggy.lynx.exception.b(0));
        }
        String strA = null;
        if (aVar instanceof arrow.core.b) {
            obj = ((arrow.core.b) aVar).f12914a;
        } else {
            if (!(aVar instanceof arrow.core.a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            obj = null;
        }
        kotlinx.serialization.json.z zVar = (kotlinx.serialization.json.z) obj;
        if (zVar != null) {
            kotlinx.serialization.json.l lVar2 = (kotlinx.serialization.json.l) zVar.get("requestId");
            String strA2 = lVar2 != null ? kotlinx.serialization.json.m.k(lVar2).a() : null;
            arrow.a bVar = strA2 != null ? new arrow.core.b(strA2) : new arrow.core.a(new com.swiggy.lynx.exception.b(1));
            if (bVar instanceof arrow.core.b) {
                obj2 = ((arrow.core.b) bVar).f12914a;
            } else {
                if (!(bVar instanceof arrow.core.a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                obj2 = null;
            }
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (zVar != null && (lVar = (kotlinx.serialization.json.l) zVar.get("type")) != null) {
            strA = kotlinx.serialization.json.m.k(lVar).a();
        }
        if (str2 != null && strA != null) {
            HashMap mapS = com.airbnb.lottie.compose.a.s(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str2, "request_type", strA);
            in.swiggy.android.analytics.newrelic.b bVar2 = this.f65937h;
            if (bVar2 != null) {
                bVar2.a("payment_web_native_bridge_request", mapS);
            }
        }
        in.swiggy.android.commons.utils.w.e("SwiggyLynxWebView", str);
        super.i(str);
    }

    public final void k() {
        super.e();
    }

    public final void l(IFeatureFlags iFeatureFlags) {
        String value = iFeatureFlags.getValue("system_font_disable");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (value.equals("true")) {
            getSettings().setTextZoom(100);
        }
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map map) {
        str.getClass();
        map.getClass();
        Companion.getClass();
        super.loadUrl(str, z.a(map));
    }

    public final void m(int i2, String str, String str2) {
        HashMap map = new HashMap();
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str);
        map.put("status_code", Integer.valueOf(i2));
        if (str2 == null) {
            str2 = "";
        }
        map.put("status_message", str2);
        in.swiggy.android.analytics.newrelic.b bVar = this.f65937h;
        if (bVar != null) {
            bVar.a("payment_web_native_bridge_response", map);
        }
    }

    @Override // android.webkit.WebView
    public final void postUrl(String str, byte[] bArr) {
        str.getClass();
        bArr.getClass();
        super.postUrl(str, bArr);
    }

    public final void setNewrelicPerformanceUtils(in.swiggy.android.analytics.newrelic.b bVar) {
        this.f65937h = bVar;
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i2) {
        try {
            super.setOverScrollMode(i2);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("SwiggyLynxWebView", e2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyLynxWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyLynxWebView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }
}
