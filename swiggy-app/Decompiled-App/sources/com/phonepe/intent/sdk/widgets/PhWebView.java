package com.phonepe.intent.sdk.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.phonepe.intent.sdk.api.PhonePe;
import com.phonepe.intent.sdk.api.PhonePeInitException;
import jmjou.jmjou;
import krrvc.oohtx;
import krrvc.rcibs;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class PhWebView extends WebView {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou f25396irjuc;

    public PhWebView(Context context) {
        super(context);
        try {
            irjuc(PhonePe.getObjectFactory());
        } catch (PhonePeInitException e2) {
            rcibs.irjuc("PhWebView", e2.getMessage(), e2);
        }
    }

    public final void irjuc(@NonNull jmjou jmjouVar) {
        rcibs.jmjou("PhWebView", "initialization started ..");
        this.f25396irjuc = jmjouVar;
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setAppCacheEnabled(true);
        getSettings().setCacheMode(-1);
        requestFocus(130);
        setBackgroundColor(-1);
        this.f25396irjuc.getClass();
        boolean zIrjuc = oohtx.irjuc((Boolean) jmjou.irjuc("com.phonepe.android.sdk.isUAT"));
        if (zIrjuc) {
            WebView.setWebContentsDebuggingEnabled(zIrjuc);
        }
        rcibs.jmjou("PhWebView", "initialization completed.");
    }

    public PhWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        try {
            irjuc(PhonePe.getObjectFactory());
        } catch (PhonePeInitException e2) {
            rcibs.irjuc("PhWebView", e2.getMessage(), e2);
        }
    }

    public PhWebView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        try {
            irjuc(PhonePe.getObjectFactory());
        } catch (PhonePeInitException e2) {
            rcibs.irjuc("PhWebView", e2.getMessage(), e2);
        }
    }
}
