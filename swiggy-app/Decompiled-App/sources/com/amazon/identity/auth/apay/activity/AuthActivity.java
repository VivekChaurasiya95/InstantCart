package com.amazon.identity.auth.apay.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.e;
import androidx.fragment.app.FragmentActivity;
import com.amazon.android.apay.commonlibrary.commonlib.exception.ApayUncaughtExceptionHandler;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.Constants;
import com.amazon.identity.auth.device.api.authorization.AuthCancellation;
import com.amazon.identity.auth.device.api.authorization.AuthorizationManager;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.api.authorization.AuthorizeResult;
import com.amazon.identity.auth.device.api.authorization.Scope;
import com.amazon.identity.auth.device.api.authorization.ScopeFactory;
import com.amazon.identity.auth.device.api.workflow.RequestContext;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.amazon.identity.auth.device.authorization.InternalAuthManager;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.g;
import com.amazon.identity.auth.device.authorization.h;
import com.amazon.identity.auth.device.authorization.i;
import com.amazon.identity.auth.device.authorization.j;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.payu.threedsbase.constants.APIConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class AuthActivity extends AppCompatActivity implements TraceFieldInterface {
    public static e p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a.a f14691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f14692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f14693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RequestContext f14694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f14695m;
    public ApayUncaughtExceptionHandler n;
    public final Handler o = new Handler();

    public static Scope[] N0(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ScopeFactory.scopeNamed("payments::conduct_silentpay"));
        arrayList.add(ScopeFactory.scopeNamed("profile:user_id"));
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ScopeFactory.scopeNamed((String) it.next()));
            }
        }
        return (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
    }

    public final void C0(int i2, Intent intent, String str) {
        intent.toString();
        InstrumentUtil.addMetricEvent("AUTHORIZE.OperationCompleted", "AUTHORIZE", str);
        setResult(i2, intent);
        InstrumentUtil.addMetricEvent("AuthComplete", "LWA_LITE_SDK.BUSINESS_METRICS", str);
        finish();
    }

    public final void D0(Bundle bundle) {
        String stringExtra;
        if (bundle == null) {
            InstrumentUtil.addMetricEvent("SavedBundleNotPresent", "LWA_LITE_SDK.AUTH_ACTIVITY_OPERATION", this.f14695m);
            K0("AUTH_FAILURE", "SavedBundleNotPresent");
            return;
        }
        if (bundle != null) {
            stringExtra = bundle.getString("stitchingId");
        } else {
            stringExtra = getIntent().getExtras() != null ? getIntent().getStringExtra("stitchingId") : UUID.randomUUID().toString();
        }
        this.f14695m = stringExtra;
        a.a aVar = (a.a) bundle.getParcelable("AuthRequest");
        this.f14691i = aVar;
        if (aVar == null) {
            InstrumentUtil.addMetricEvent("ExtractStateFailed", "LWA_LITE_SDK.AUTH_ACTIVITY_OPERATION", this.f14695m);
            K0("AUTH_FAILURE", "NullAuthRequestExtracted");
        }
        InstrumentUtil.addMetricEvent("ExtractStateSuccess", "LWA_LITE_SDK.AUTH_ACTIVITY_OPERATION", this.f14695m);
    }

    public final void E0(AuthCancellation authCancellation) {
        authCancellation.toString();
        if (this.f14691i == null && getIntent().getExtras() != null) {
            D0(getIntent().getExtras());
            InstrumentUtil.addMetricEvent("ListenerInvokedAfterActivityDestroyed", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
        }
        if ((this.f14691i != null && this.f14691i.f41e) || this.f14691i.f42f) {
            InstrumentUtil.addMetricEvent("FalseLoginCanceled", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
            return;
        }
        InstrumentUtil.addMetricEvent("AuthCancelled", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
        if (authCancellation.getCause() == AuthCancellation.Cause.FAILED_AUTHENTICATION) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("AUTH_STATUS", "DENIED");
            intent.putExtras(bundle);
            C0(-1, intent, this.f14695m);
            return;
        }
        Intent intent2 = new Intent();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("AUTH_STATUS", APIConstants.FAILURE);
        intent2.putExtras(bundle2);
        C0(-1, intent2, this.f14695m);
    }

    public final void H0(AuthorizeResult authorizeResult) {
        new StringBuilder("LWAAuthorizeListener:onSuccess invoked: ").append(authorizeResult);
        if (this.f14691i == null && getIntent().getExtras() != null) {
            D0(getIntent().getExtras());
            InstrumentUtil.addMetricEvent("ListenerInvokedAfterActivityDestroyed", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
        }
        if (this.f14691i == null || !this.f14691i.f41e) {
            a.a aVar = this.f14691i;
            if (!aVar.f42f) {
                boolean z = aVar.f39c;
                String str = this.f14695m;
                if (z) {
                    InstrumentUtil.addMetricEvent("CCTAuthSuccess", "LWA_LITE_SDK.AUTH_RESPONSE", str);
                } else {
                    InstrumentUtil.addMetricEvent("SSOAuthSuccess", "LWA_LITE_SDK.AUTH_RESPONSE", str);
                }
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putSerializable("authCode", authorizeResult.getAuthorizationCode());
                bundle.putSerializable("lwaClientId", authorizeResult.getClientId());
                bundle.putSerializable(AuthorizationResponseParser.REDIRECT_URI_STATE, authorizeResult.getRedirectURI());
                intent.putExtras(bundle);
                Bundle extras = intent.getExtras();
                extras.putSerializable("AUTH_STATUS", "GRANTED");
                intent.putExtras(extras);
                C0(-1, intent, this.f14695m);
                return;
            }
        }
        InstrumentUtil.addMetricEvent("FalseLoginSuccess", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
    }

    public final void J0(String str) throws AuthError {
        Bundle bundleExtractResultsBundle = new AuthorizationResponseParser().extractResultsBundle(str, (String[]) null);
        if (bundleExtractResultsBundle.containsKey(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)) {
            E0(new AuthCancellation(bundleExtractResultsBundle));
            return;
        }
        if (!bundleExtractResultsBundle.getBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, false)) {
            InstrumentUtil.addMetricEvent("ReturnAuthCodeFalse", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
            K0("AUTH_FAILURE", "Authorisation failed");
        } else {
            if (TextUtils.isEmpty(bundleExtractResultsBundle.getString("code"))) {
                InstrumentUtil.addMetricEvent("EmptyCode", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
                K0("AUTH_FAILURE", "Authorisation failed");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(AuthzConstants.BUNDLE_KEY.AUTHORIZATION_CODE.val, bundleExtractResultsBundle.getString("code"));
            bundle.putString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val, InternalAuthManager.getInstance(this).getClientId());
            bundle.putString(AuthzConstants.BUNDLE_KEY.REDIRECT_URI.val, InternalAuthManager.getInstance(this).getRedirectURI(this));
            H0(new AuthorizeResult(bundle));
        }
    }

    public final void K0(String str, String str2) {
        InstrumentUtil.addMetricEvent(str, str2, this.f14695m);
        AmazonPayError amazonPayError = new AmazonPayError(MerchantConstants.AUTH_ERROR, str);
        Bundle bundle = new Bundle();
        bundle.putParcelable("ERROR", amazonPayError);
        C0(0, new Intent().putExtras(bundle), this.f14695m);
    }

    public final void O0() {
        InstrumentUtil.addMetricEvent("AuthInitialize", "LWA_LITE_SDK.AUTH_OPERATION", this.f14695m);
        try {
            d dVar = new d(0);
            ((Intent) dVar.f896c).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", -1);
            dVar.f899f = bundle;
            e eVarH = dVar.h();
            p = eVarH;
            eVarH.f900a.setPackage("com.android.chrome");
            RequestContext requestContextCreate = RequestContext.create((FragmentActivity) this, getIntent(), p);
            this.f14694l = requestContextCreate;
            requestContextCreate.registerListener(new b(this));
            AuthorizeRequest authorizeRequestBuild = new AuthorizeRequest.Builder(this.f14694l).addScopes(N0(this.f14691i.f46j)).shouldReturnUserData(false).forGrantType(AuthorizeRequest.GrantType.AUTHORIZATION_CODE).withProofKeyParameters(this.f14691i.f38a, "S256").splitSignInForSubRegion(Constants.AuthConstants.b).build();
            AuthorizationManager.setRegion(this, Constants.AuthConstants.f14704a);
            AuthorizationManager.authorize(authorizeRequestBuild);
        } catch (Exception e2) {
            if (Objects.equals(e2.getMessage(), "Invalid API Key")) {
                K0("INVALID_API_KEY_ERROR", "Invalid API key provided");
            } else {
                K0("AUTH_FAILURE", "Authorisation failed");
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        try {
            if (this.f14691i.f41e) {
                InstrumentUtil.addMetricEvent("BackBtnClickAfterCancel", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
                return;
            }
            InstrumentUtil.addMetricEvent("BackBtnClick", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
            this.f14691i.f42f = true;
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("AUTH_STATUS", "DENIED");
            intent.putExtras(bundle);
            C0(0, intent, this.f14695m);
        } catch (Exception e2) {
            K0("OnBackPressFailed", e2.toString());
        }
    }

    public void onCancelBtnClick(View view) {
        try {
            this.f14691i.f41e = true;
            InstrumentUtil.addMetricEvent("CancelBtnClick", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
            findViewById(g.cancelBtn).setVisibility(4);
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("AUTH_STATUS", "DENIED");
            intent.putExtras(bundle);
            C0(-1, intent, this.f14695m);
        } catch (Exception e2) {
            K0("CancelButtonFailed", e2.toString());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        TraceMachine.startTracing("AuthActivity");
        try {
            TraceMachine.enterMethod(null, "AuthActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "AuthActivity#onCreate", null);
        }
        try {
            if (Build.VERSION.SDK_INT < 28) {
                setTheme(j.AppTheme_Opaque);
            }
            super.onCreate(bundle);
            Bundle extras = getIntent().getExtras();
            if (bundle != null) {
                stringExtra = bundle.getString("stitchingId");
            } else {
                stringExtra = getIntent().getExtras() != null ? getIntent().getStringExtra("stitchingId") : UUID.randomUUID().toString();
            }
            this.f14695m = stringExtra;
            if (extras == null) {
                K0(CLConstants.ERROR_INVALID_REQUEST, "Invalid request");
                TraceMachine.exitMethod();
                return;
            }
            ApayUncaughtExceptionHandler apayUncaughtExceptionHandler = new ApayUncaughtExceptionHandler(this, stringExtra);
            this.n = apayUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(apayUncaughtExceptionHandler);
            if (bundle == null || bundle.isEmpty()) {
                D0(getIntent().getExtras());
            } else {
                D0(bundle);
            }
            setContentView(h.activity_browser_apay);
            ((TextView) findViewById(g.loading_text)).setText(i.processing_text);
            this.f14693k = new a(this, 0);
            this.f14692j = new a(this, 1);
            InstrumentUtil.addMetricEvent("OnCreateCalled", "LWA_LITE_SDK.AUTH_ACTIVITY_OPERATION", this.f14695m);
            TraceMachine.exitMethod();
        } catch (Exception e2) {
            K0("OnCreateFailed", e2.toString());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Handler handler = this.o;
        try {
            super.onDestroy();
            this.f14691i = null;
            if (findViewById(g.cancelBtn) != null) {
                findViewById(g.cancelBtn).setVisibility(4);
            }
            handler.removeCallbacks(this.f14693k);
            handler.removeCallbacks(this.f14692j);
            Thread.setDefaultUncaughtExceptionHandler(this.n.getF14627c());
            this.n.tearDown();
            this.n = null;
        } catch (Exception e2) {
            K0("OnDestroyFailed", e2.toString());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        try {
            super.onNewIntent(intent);
            setIntent(intent);
            a.a aVar = this.f14691i;
            aVar.f39c = true;
            InstrumentUtil.addMetricEvent("OnNewIntentCalled", "LWA_LITE_SDK.AUTH_ACTIVITY_OPERATION", aVar.f43g);
        } catch (Exception e2) {
            K0("OnNewIntentFailed", e2.toString());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        try {
            super.onResume();
            if (this.f14691i == null) {
                K0(CLConstants.ERROR_INVALID_REQUEST, "Invalid request");
            }
            if (this.f14691i.f45i.intValue() > 1) {
                InstrumentUtil.addMetricEvent("AppSwitchDone", "LWA_LITE_SDK.BUSINESS_METRICS", this.f14695m);
            }
            boolean z = this.f14691i.b;
            Handler handler = this.o;
            if (!z) {
                handler.postDelayed(this.f14692j, 12000L);
                O0();
                this.f14691i.b = true;
                return;
            }
            Intent intent = getIntent();
            if (intent.getData() != null) {
                InstrumentUtil.addMetricEvent("CCTAuthRedirectSuccess", "LWA_LITE_SDK.AUTH_OPERATION", this.f14695m);
                intent.getData().toString();
                Bundle extras = intent.getExtras();
                extras.putSerializable("AUTH_STATUS", "GRANTED");
                intent.putExtras(extras);
                C0(-1, intent, this.f14695m);
            }
            a.a aVar = this.f14691i;
            boolean z2 = aVar.f39c;
            if (aVar.f40d && !z2) {
                handler.postDelayed(this.f14693k, 6000L);
            }
            RequestContext requestContext = this.f14694l;
            if (requestContext != null) {
                requestContext.onResume();
                return;
            }
            String stringExtra = getIntent().getStringExtra("authResponse");
            if (stringExtra == null) {
                new Handler().postDelayed(new a(this, 2), 200L);
                return;
            }
            try {
                try {
                    J0(stringExtra);
                } catch (Exception unused) {
                    K0("AUTH_FAILURE", "Authorisation failed");
                }
            } catch (AuthError e2) {
                if (this.f14691i == null && getIntent().getExtras() != null) {
                    D0(getIntent().getExtras());
                    InstrumentUtil.addMetricEvent("ListenerInvokedAfterActivityDestroyed", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
                }
                a.a aVar2 = this.f14691i;
                if ((aVar2 != null && aVar2.f41e) || aVar2.f42f) {
                    InstrumentUtil.addMetricEvent("FalseLoginFailed", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
                } else {
                    InstrumentUtil.addMetricEvent("AuthError", "LWA_LITE_SDK.AUTH_RESPONSE", this.f14695m);
                    K0("START_BROWSING_ERROR", e2.toString());
                }
            }
        } catch (Exception e3) {
            K0("OnResumeFailed", e3.toString());
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        InstrumentUtil.addMetricEvent("SaveStateSuccess", "LWA_LITE_SDK.AUTH_ACTIVITY_OPERATION", this.f14695m);
        bundle.putParcelable("AuthRequest", this.f14691i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
        try {
            super.onStop();
            a.a aVar = this.f14691i;
            aVar.f40d = true;
            aVar.f45i = Integer.valueOf(aVar.f45i.intValue() + 1);
            this.o.removeCallbacks(this.f14692j);
        } catch (Exception e2) {
            K0("OnStopFailed", e2.toString());
        }
    }
}
