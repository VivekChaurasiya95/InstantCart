package com.wibmo.threeds2.sdk.ui;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.pojo.CRes;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ChallengeHtmlActivity extends a {
    public SDKWebView z;
    public final com.google.android.exoplayer2.extractor.m y = new com.google.android.exoplayer2.extractor.m();
    public String A = "";
    public boolean B = false;
    public Boolean C = Boolean.FALSE;

    public static void O0(ChallengeHtmlActivity challengeHtmlActivity, String str) {
        String strSubstring = str.substring(str.indexOf("?") + 1);
        if (a.w != null) {
            ConfigParameters configParameters = challengeHtmlActivity.t;
            if (configParameters == null || !configParameters.f27190f) {
                challengeHtmlActivity.C = Boolean.FALSE;
            } else {
                challengeHtmlActivity.q = new q(challengeHtmlActivity, challengeHtmlActivity.t.f27191g);
                challengeHtmlActivity.C = Boolean.TRUE;
            }
            challengeHtmlActivity.p = new r(challengeHtmlActivity);
            if (!challengeHtmlActivity.isFinishing() && !challengeHtmlActivity.s) {
                if (challengeHtmlActivity.C.booleanValue()) {
                    challengeHtmlActivity.q.show();
                } else {
                    challengeHtmlActivity.p.show();
                }
            }
        }
        rx.d.a(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(14, challengeHtmlActivity, strSubstring)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new com.google.android.exoplayer2.text.cea.i(challengeHtmlActivity, 17));
    }

    @Override // com.wibmo.threeds2.sdk.ui.a
    public final void N0() {
        CRes cRes = this.f27239i;
        if (cRes != null) {
            cRes.getAcsUiType();
            if (this.f27239i.getAcsHTML() == null || this.f27239i.getAcsHTML().isEmpty()) {
                LogInstrumentation.e("wibmo.3dssdk.ChHtml", "We do not have acsHTML!");
            }
            boolean z = this.o;
            CRes cRes2 = this.f27239i;
            if (z) {
                this.A = cRes2.getAcsHTMLRefreshHTML();
                this.o = true;
            } else {
                this.A = cRes2.getAcsHTML();
            }
            String str = new String(new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(this.A));
            if (str.length() > 30) {
                str.substring(0, 30);
            }
            S0(str);
        }
    }

    public final void S0(String str) {
        boolean z;
        String lowerCase = str.toLowerCase();
        int iIndexOf = lowerCase.indexOf("<form");
        String str2 = null;
        if (iIndexOf != -1) {
            int iIndexOf2 = lowerCase.indexOf(FirebaseAnalytics.Param.METHOD, iIndexOf + 5);
            str.substring(iIndexOf2, iIndexOf2 + 80);
            if (iIndexOf2 != -1) {
                int iIndexOf3 = lowerCase.indexOf("\"", iIndexOf2);
                if (iIndexOf3 == -1) {
                    iIndexOf3 = lowerCase.indexOf("'", iIndexOf2);
                    z = true;
                } else {
                    z = false;
                }
                if (iIndexOf3 != -1) {
                    int iIndexOf4 = z ? lowerCase.indexOf("'", iIndexOf3 + 1) : lowerCase.indexOf("\"", iIndexOf3 + 1);
                    if (iIndexOf4 != -1) {
                        int i2 = iIndexOf3 + 1;
                        str.substring(i2, iIndexOf4);
                        str2 = str.substring(0, i2) + APIConstants.HTTP_REQUEST_TYPE_GET + str.substring(iIndexOf4);
                    }
                }
            }
        }
        if (str2 != null) {
            str = str2;
        }
        this.z.loadData(str, "text/html", "utf-8");
    }

    @Override // com.wibmo.threeds2.sdk.ui.a, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.s = ((Boolean) bundle.getSerializable("configChanged")).booleanValue();
            this.B = bundle.getBoolean("refresh_ui", false);
        }
        setContentView(com.wibmo.threeds2.sdk.f.activity_challenge_html);
        SDKWebView sDKWebView = (SDKWebView) findViewById(com.wibmo.threeds2.sdk.d.web_view);
        this.z = sDKWebView;
        ConfigParameters configParameters = this.t;
        if (configParameters == null || !configParameters.f27190f) {
            this.C = Boolean.FALSE;
        } else {
            this.C = Boolean.TRUE;
        }
        sDKWebView.loadData("<html><body><center><h4>please wait</h4><center></body></html>", "text/html", "utf-8");
        this.z.setWebChromeClient(new com.payu.threedsui.webivew.b(1));
        this.z.setWebViewClientInternal(new b(this));
        J0();
    }

    @Override // com.wibmo.threeds2.sdk.ui.a, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        q qVar;
        super.onDestroy();
        if (!this.s) {
            if (this.C.booleanValue() && (qVar = this.q) != null && qVar.isShowing()) {
                t.f(this.q);
            } else {
                r rVar = this.p;
                if (rVar != null && rVar.isShowing()) {
                    t.g(this.p);
                }
            }
        }
        if (a.w != null) {
            if (this.C.booleanValue()) {
                a.w.w.dismiss();
            } else {
                a.w.v.dismiss();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.B = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.B && this.f27239i.getAcsUiType().equals(APIConstants.WIBMO_SDK_MAX_TIMEOUT)) {
            if (this.f27239i.getAcsHTMLRefreshHTML() != null && !this.f27239i.getAcsHTMLRefreshHTML().isEmpty()) {
                this.o = true;
            }
            if (this.f27239i.getAcsHTMLRefreshHTML() == null || this.f27239i.getAcsHTMLRefreshHTML().isEmpty() || !this.o) {
                return;
            }
            String acsHTMLRefreshHTML = this.f27239i.getAcsHTMLRefreshHTML();
            this.A = acsHTMLRefreshHTML;
            String str = new String(new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(acsHTMLRefreshHTML));
            if (str.length() > 30) {
                str.substring(0, 30);
            }
            S0(str);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("configChanged", Boolean.TRUE);
        bundle.putBoolean("refresh_ui", true);
    }
}
