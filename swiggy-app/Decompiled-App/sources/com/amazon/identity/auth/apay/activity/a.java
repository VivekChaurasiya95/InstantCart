package com.amazon.identity.auth.apay.activity;

import android.os.Handler;
import android.widget.TextView;
import androidx.browser.customtabs.e;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.authorization.ServiceConnectionState;
import com.amazon.identity.auth.device.authorization.ThirdPartyAuthorizationHelper;
import com.amazon.identity.auth.device.authorization.g;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14696a;
    public final /* synthetic */ AuthActivity b;

    public /* synthetic */ a(AuthActivity authActivity, int i2) {
        this.f14696a = i2;
        this.b = authActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14696a;
        AuthActivity authActivity = this.b;
        switch (i2) {
            case 0:
                e eVar = AuthActivity.p;
                authActivity.findViewById(g.cancelBtn).setVisibility(0);
                break;
            case 1:
                e eVar2 = AuthActivity.p;
                authActivity.findViewById(g.cancelBtn).setVisibility(0);
                InstrumentUtil.addMetricEvent("DelayedCancel", "LWA_LITE_SDK.BUSINESS_METRICS", authActivity.f14695m);
                break;
            case 2:
                e eVar3 = AuthActivity.p;
                if (!authActivity.isFinishing() && ThirdPartyAuthorizationHelper.serviceStatus == ServiceConnectionState.UNINITIATED) {
                    authActivity.f14691i.f41e = true;
                    authActivity.runOnUiThread(new a(authActivity, 3));
                    break;
                }
                break;
            case 3:
                e eVar4 = AuthActivity.p;
                ((TextView) authActivity.findViewById(g.loading_text)).setText("Canceling your Amazon Pay authorization");
                new Handler().postDelayed(new a(authActivity, 4), 1000L);
                break;
            default:
                InstrumentUtil.addMetricEvent("LoginDroppedOff", "LWA_LITE_SDK.BUSINESS_METRICS", authActivity.f14695m);
                authActivity.K0("AuthCancelled", "Auth cancelled");
                break;
        }
    }
}
