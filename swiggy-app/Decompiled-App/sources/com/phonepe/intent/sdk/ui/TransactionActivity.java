package com.phonepe.intent.sdk.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.appcompat.app.e;
import androidx.appcompat.app.i;
import androidx.appcompat.app.j;
import com.phonepe.intent.sdk.R;
import defpackage.w;
import java.util.ArrayList;
import jmjou.jmjou;
import krrvc.jmbjl;
import krrvc.oohtx;
import krrvc.rcibs;
import rmqfk.hnxwl;
import rmqfk.qhvsh;
import rmqfk.zihjx;

/* JADX INFO: loaded from: classes4.dex */
public class TransactionActivity extends zihjx.chmha implements jmbjl.chmha {

    /* JADX INFO: renamed from: krrvc, reason: collision with root package name */
    public static final /* synthetic */ int f25382krrvc = 0;

    /* JADX INFO: renamed from: npzhg, reason: collision with root package name */
    public jmbjl.irjuc f25383npzhg;

    public class chmha extends dphej.irjuc {
        public chmha() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            jmbjl.irjuc irjucVar = TransactionActivity.this.f25383npzhg;
            if (irjucVar == null || str == null) {
                return;
            }
            irjucVar.chmha(str);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            jmbjl.irjuc irjucVar = TransactionActivity.this.f25383npzhg;
            if (irjucVar == null || str == null) {
                return;
            }
            irjucVar.jmjou(str);
        }
    }

    public class cqqlq extends WebChromeClient {
        public cqqlq() {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (((hnxwl) TransactionActivity.this.f91188jmbjl.irjuc(hnxwl.class)).f90951cqqlq.irjuc().getBoolean("areWebLogsEnabled", false)) {
                int i2 = irjuc.f25386irjuc[consoleMessage.messageLevel().ordinal()];
                if (i2 == 1) {
                    String strMessage = consoleMessage.message();
                    int iLineNumber = consoleMessage.lineNumber();
                    String strSourceId = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar = rcibs.f88747irjuc;
                    if (cqqlqVar != null) {
                        cqqlqVar.chmha(strMessage, iLineNumber, strSourceId);
                    }
                } else if (i2 == 2) {
                    String strMessage2 = consoleMessage.message();
                    int iLineNumber2 = consoleMessage.lineNumber();
                    String strSourceId2 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar2 = rcibs.f88747irjuc;
                    if (cqqlqVar2 != null) {
                        cqqlqVar2.cqqlq(strMessage2, iLineNumber2, strSourceId2);
                    }
                } else if (i2 == 3) {
                    String strMessage3 = consoleMessage.message();
                    int iLineNumber3 = consoleMessage.lineNumber();
                    String strSourceId3 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar3 = rcibs.f88747irjuc;
                    if (cqqlqVar3 != null) {
                        cqqlqVar3.irjuc(strMessage3, iLineNumber3, strSourceId3);
                    }
                } else if (i2 == 4) {
                    String strMessage4 = consoleMessage.message();
                    int iLineNumber4 = consoleMessage.lineNumber();
                    String strSourceId4 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar4 = rcibs.f88747irjuc;
                    if (cqqlqVar4 != null) {
                        cqqlqVar4.rmqfk(strMessage4, iLineNumber4, strSourceId4);
                    }
                } else if (i2 == 5) {
                    String strMessage5 = consoleMessage.message();
                    int iLineNumber5 = consoleMessage.lineNumber();
                    String strSourceId5 = consoleMessage.sourceId();
                    rcibs.cqqlq cqqlqVar5 = rcibs.f88747irjuc;
                    if (cqqlqVar5 != null) {
                        cqqlqVar5.jmjou(strMessage5, iLineNumber5, strSourceId5);
                    }
                }
            }
            krrvc.cqqlq cqqlqVar6 = (krrvc.cqqlq) TransactionActivity.this.f91188jmbjl.irjuc(krrvc.cqqlq.class);
            cqqlqVar6.cqqlq(cqqlqVar6.irjuc("SDK_WEB_VIEW_CONSOLE_ERROR").irjuc("errorMessage", consoleMessage.message()));
            return false;
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i2) {
            WebView webView2;
            if ("card".matches(TransactionActivity.this.f91193zihjx)) {
                if (i2 < 95) {
                    WebView webView3 = TransactionActivity.this.f91191rmqfk;
                    if (webView3 == null || webView3.getVisibility() != 0) {
                        return;
                    }
                    rcibs.irjuc("WEB_VIEW_FAIL", "hidding webview");
                    TransactionActivity.this.f91191rmqfk.setVisibility(4);
                    return;
                }
                if (i2 < 95 || (webView2 = TransactionActivity.this.f91191rmqfk) == null || webView2.getVisibility() == 0) {
                    return;
                }
                rcibs.irjuc("WEB_VIEW_FAIL", "showing webview");
                TransactionActivity.this.f91191rmqfk.setVisibility(0);
                TransactionActivity.this.cqqlq();
            }
        }
    }

    public static /* synthetic */ class irjuc {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public static final /* synthetic */ int[] f25386irjuc;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f25386irjuc = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.LOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25386irjuc[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25386irjuc[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25386irjuc[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25386irjuc[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qwsnv() {
        this.f91192wlgrx.setVisibility(0);
        this.f91191rmqfk.setVisibility(4);
    }

    @Override // jmbjl.chmha
    public final void chmha(String str) {
        Intent intent = new Intent();
        intent.putExtra("key_txn_result", str);
        setResult(0, intent);
        finish();
    }

    @Override // jmbjl.chmha
    public final void cqqlq(String str) {
        Intent intent = new Intent();
        intent.putExtra("key_txn_result", str);
        setResult(-1, intent);
        finish();
    }

    @Override // jmbjl.chmha
    public final void irjuc(String str, boolean z) {
        this.f91192wlgrx.setVisibility(8);
        ((jmbjl) this.f91188jmbjl.irjuc(jmbjl.class)).getClass();
        String str2 = String.format(z ? "%s\nPlease try again." : "%s\nPlease try again.\n\nRedirecting back to %s.", str, oohtx.irjuc(this.f91188jmbjl, getPackageName()));
        krrvc.cqqlq cqqlqVar = this.f91190qwsnv;
        cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_ERROR_TO_USER").irjuc("errorMessage", str2));
        ((jmbjl) this.f91188jmbjl.irjuc(jmbjl.class)).getClass();
        String str3 = String.format(z ? "%s\nPlease try again." : "%s\nPlease try again.\n\nRedirecting back to %s.", str, oohtx.irjuc(this.f91188jmbjl, getPackageName()));
        i iVar = new i(this);
        e eVar = iVar.f265a;
        eVar.f236f = str3;
        int i2 = 0;
        eVar.f241k = false;
        if (z) {
            iVar.b("Retry", new b(this, i2));
            iVar.a("Close", new b(this, 1));
        }
        j jVarCreate = iVar.create();
        jVarCreate.show();
        jVarCreate.g(-2).setTextColor(getResources().getColor(R.color.colorText));
        jVarCreate.g(-1).setTextColor(getResources().getColor(R.color.colorText));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    @Override // zihjx.chmha, jmbjl.chmha
    public final void jmjou(String str) {
        boolean z;
        hnxwl hnxwlVar = (hnxwl) this.f91188jmbjl.irjuc(hnxwl.class);
        if (hnxwlVar.f90951cqqlq.irjuc().getBoolean("usePrecache", true)) {
            this.f91188jmbjl.getClass();
            z = oohtx.irjuc((Boolean) jmjou.irjuc("com.phonepe.android.sdk.PreCacheEnabled"));
        }
        dphej.irjuc.f27402irjuc = z;
        dphej.irjuc.f27401cqqlq = hnxwlVar.irjuc();
        super.jmjou(str);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        String string = intent == null ? "null" : intent.toString();
        StringBuilder sbU = w.u("activity result received. requestCode = {", "}, resultCode = {", i2, i3, "}, Intent = {");
        sbU.append(string);
        sbU.append("}.");
        rcibs.irjuc("TransactionActivity", sbU.toString());
        if (i2 != 725) {
            super.onActivityResult(i2, i3, intent);
            return;
        }
        boolean z = i3 == 0;
        zihjx zihjxVarIrjuc = zihjx.irjuc(intent);
        this.f25383npzhg.irjuc(z, zihjxVarIrjuc);
        String string2 = zihjxVarIrjuc != null ? zihjxVarIrjuc.toString() : this.f91188jmbjl.jmjou("FAILED").toJsonString();
        Intent intent2 = new Intent();
        intent2.putExtra("key_txn_result", string2);
        setResult(z ? 0 : -1, intent2);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        jmbjl.irjuc irjucVar = this.f25383npzhg;
        if (irjucVar != null) {
            irjucVar.cqqlq();
        }
    }

    @Override // zihjx.chmha, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Parcelable parcelable;
        getWindow().getAttributes().windowAnimations = R.style.FadeAnimation;
        rcibs.irjuc("TransactionActivity", "transaction activity creating...");
        if (getIntent() == null || getIntent().getExtras() == null) {
            if (bundle != null) {
                parcelable = bundle.getParcelable("data_factory");
            }
            super.onCreate(bundle);
            this.f25383npzhg.irjuc(getIntent(), bundle);
            rcibs.irjuc("TransactionActivity", "transaction activity created.");
        }
        parcelable = getIntent().getParcelableExtra("data_factory");
        jmjou jmjouVar = (jmjou) parcelable;
        jmjou.chmha chmhaVar = (jmjou.chmha) jmjouVar.irjuc(jmjou.chmha.class);
        chmhaVar.put("trxView", this);
        chmhaVar.put("bridgeCallback", this);
        this.f25383npzhg = (jmbjl.irjuc) jmjouVar.irjuc(jmbjl.cqqlq.class, chmhaVar);
        super.onCreate(bundle);
        this.f25383npzhg.irjuc(getIntent(), bundle);
        rcibs.irjuc("TransactionActivity", "transaction activity created.");
    }

    @Override // zihjx.chmha, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        jmbjl.irjuc irjucVar = this.f25383npzhg;
        if (irjucVar != null) {
            irjucVar.jmjou();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("data_factory", this.f91188jmbjl);
        jmbjl.irjuc irjucVar = this.f25383npzhg;
        if (irjucVar != null) {
            irjucVar.irjuc(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chmha(DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        this.f25383npzhg.rmqfk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cqqlq(DialogInterface dialogInterface, int i2) {
        this.f25383npzhg.irjuc();
        dialogInterface.cancel();
    }

    @Override // chmha.irjuc
    public final void cqqlq(String str, String str2, String str3) {
        this.f25383npzhg.cqqlq(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jmjou(DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        this.f25383npzhg.irjuc("FAILED");
    }

    @Override // zihjx.chmha
    public final void jmjou() {
        rcibs.irjuc("TransactionActivity", "initializing web views..");
        this.f91188jmbjl.getClass();
        new ArrayList();
        this.f91191rmqfk.setWebViewClient(new chmha());
        this.f91191rmqfk.setWebChromeClient(new cqqlq());
        super.jmjou();
        rcibs.irjuc("TransactionActivity", "web views initialized");
    }

    @Override // chmha.irjuc
    public final void irjuc(qhvsh qhvshVar) {
        this.f25383npzhg.irjuc(qhvshVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void irjuc(DialogInterface dialogInterface, int i2) {
        this.f25383npzhg.chmha();
    }

    @Override // chmha.irjuc
    public final void irjuc(String str) {
        jmbjl.irjuc irjucVar = this.f25383npzhg;
        if (irjucVar != null) {
            irjucVar.irjuc(str);
        }
    }

    @Override // chmha.irjuc
    public final void irjuc(String str, String str2, String str3) {
        this.f25383npzhg.irjuc(str, str2, str3);
    }

    @Override // jmbjl.chmha
    public final void irjuc(Uri uri) {
        rcibs.irjuc("TransactionActivity", String.format("request activity start for result for uri = {%s}.", uri));
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setPackage(oohtx.cqqlq(this.f91188jmbjl));
        if (isFinishing()) {
            return;
        }
        rcibs.irjuc("TransactionActivity", "starting activity for intent = {" + intent.toString() + "}.");
        chmha();
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(intent, 725);
        } else {
            krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) this.f91188jmbjl.irjuc(krrvc.cqqlq.class);
            cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_INTENT_NOT_SUPPORTED"));
        }
    }

    @Override // jmbjl.chmha
    public final void irjuc(boolean z) {
        if (z) {
            runOnUiThread(new com.appsflyer.internal.i(this, 22));
        } else {
            cqqlq();
        }
    }

    @Override // jmbjl.chmha
    public final void irjuc() {
        i iVar = new i(this);
        String string = getString(R.string.cancel_confirmation);
        e eVar = iVar.f265a;
        eVar.f236f = string;
        eVar.f241k = false;
        iVar.b(getString(R.string.ok), new b(this, 2));
        iVar.a(getString(R.string.cancel), new b(this, 3));
        j jVarCreate = iVar.create();
        jVarCreate.show();
        jVarCreate.g(-2).setTextColor(getResources().getColor(R.color.colorText));
        jVarCreate.g(-1).setTextColor(getResources().getColor(R.color.colorText));
    }
}
