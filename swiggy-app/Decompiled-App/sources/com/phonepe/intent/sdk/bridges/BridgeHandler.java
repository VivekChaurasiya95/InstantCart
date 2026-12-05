package com.phonepe.intent.sdk.bridges;

import android.webkit.JavascriptInterface;
import chmha.irjuc;
import com.google.android.gms.internal.ads.a;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import jmjou.jmjou;
import jmjou.rmqfk;
import krrvc.auttf;
import krrvc.rcibs;
import org.json.JSONException;
import org.json.JSONObject;
import rmqfk.qhvsh;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class BridgeHandler implements rmqfk {
    public static final String TAG = "NativeSDK";

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public jmjou f25357cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public irjuc f25358irjuc;

    public jmjou getObjectFactory() {
        return this.f25357cqqlq;
    }

    @Override // jmjou.rmqfk
    public void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        this.f25358irjuc = (irjuc) chmhaVar.irjuc("bridgeCallback", null);
        this.f25357cqqlq = jmjouVar;
    }

    @Override // jmjou.rmqfk
    public boolean isCachingAllowed() {
        return false;
    }

    @JavascriptInterface
    public void onJSLoadStateChanged(String str, String str2, String str3) {
        rcibs.irjuc(TAG, "onJSLoadStateChanged: isJSLoaded = {" + str2 + "}");
        this.f25358irjuc.irjuc(str, str2, str3);
    }

    @JavascriptInterface
    public void onTransactionComplete(String str) {
        rcibs.irjuc(TAG, "onTransactionComplete: paymentResponse = {" + str + "}");
        this.f25358irjuc.irjuc(str);
    }

    @JavascriptInterface
    public void setUrlConfig(String str) {
        qhvsh qhvshVarIrjuc;
        rcibs.irjuc(TAG, "setUrlConfig : jsData = {" + str + "}");
        if (str != null && str.length() > 0 && this.f25358irjuc != null) {
            jmjou jmjouVar = this.f25357cqqlq;
            try {
                JSONObject jSONObjectIrjuc = auttf.irjuc(new JSONObject(str), "urlConfig", true, true);
                qhvshVarIrjuc = jSONObjectIrjuc != null ? qhvsh.irjuc(jmjouVar, JSONObjectInstrumentation.toString(jSONObjectIrjuc)) : null;
            } catch (JSONException e2) {
                rcibs.irjuc("UrlConfigData", "JSONException caught with message = {" + e2.getMessage() + "}", e2);
            }
            if (qhvshVarIrjuc != null) {
                this.f25358irjuc.irjuc(qhvshVarIrjuc);
                return;
            }
        }
        String strG = a.g("setUrlConfig is called with jsData = {", str, "}. bridgeCallback is null = {", this.f25358irjuc == null, "}");
        rcibs.cqqlq(TAG, strG);
        this.f25357cqqlq.cqqlq().irjuc(TAG, strG);
    }

    @JavascriptInterface
    public void showLoader(String str, String str2, String str3) {
        rcibs.irjuc(TAG, "showLoader: shouldShowLoader = {" + str2 + "}");
        this.f25358irjuc.cqqlq(str, str2, str3);
    }
}
