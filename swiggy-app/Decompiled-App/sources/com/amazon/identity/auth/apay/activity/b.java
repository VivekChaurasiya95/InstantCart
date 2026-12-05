package com.amazon.identity.auth.apay.activity;

import androidx.browser.customtabs.e;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthCancellation;
import com.amazon.identity.auth.device.api.authorization.AuthorizeListener;
import com.amazon.identity.auth.device.api.authorization.AuthorizeResult;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends AuthorizeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AuthActivity f14697a;

    public b(AuthActivity authActivity) {
        this.f14697a = authActivity;
    }

    @Override // com.amazon.identity.auth.device.api.authorization.AuthorizeListener, com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener
    public final void onCancel(Object obj) {
        this.f14697a.E0((AuthCancellation) obj);
    }

    @Override // com.amazon.identity.auth.device.api.authorization.AuthorizeListener, com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener, com.amazon.identity.auth.device.api.Listener
    public final void onError(AuthError authError) {
        e eVar = AuthActivity.p;
        AuthActivity authActivity = this.f14697a;
        if (authActivity.f14691i == null && authActivity.getIntent().getExtras() != null) {
            authActivity.D0(authActivity.getIntent().getExtras());
            InstrumentUtil.addMetricEvent("ListenerInvokedAfterActivityDestroyed", "LWA_LITE_SDK.AUTH_RESPONSE", authActivity.f14695m);
        }
        a.a aVar = authActivity.f14691i;
        if ((aVar != null && aVar.f41e) || aVar.f42f) {
            InstrumentUtil.addMetricEvent("FalseLoginFailed", "LWA_LITE_SDK.AUTH_RESPONSE", authActivity.f14695m);
        } else {
            InstrumentUtil.addMetricEvent("AuthError", "LWA_LITE_SDK.AUTH_RESPONSE", authActivity.f14695m);
            authActivity.K0("START_BROWSING_ERROR", authError.toString());
        }
    }

    @Override // com.amazon.identity.auth.device.api.authorization.AuthorizeListener, com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener, com.amazon.identity.auth.device.api.Listener
    public final void onSuccess(AuthorizeResult authorizeResult) {
        e eVar = AuthActivity.p;
        this.f14697a.H0(authorizeResult);
    }

    @Override // com.amazon.identity.auth.device.api.authorization.AuthorizeListener
    public final void onCancel(AuthCancellation authCancellation) {
        this.f14697a.E0(authCancellation);
    }
}
