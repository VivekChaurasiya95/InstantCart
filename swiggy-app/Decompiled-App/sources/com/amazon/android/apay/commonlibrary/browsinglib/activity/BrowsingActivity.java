package com.amazon.android.apay.commonlibrary.browsinglib.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.amazon.android.apay.commonlibrary.b;
import com.amazon.android.apay.commonlibrary.browsinglib.model.BrowsingRequest;
import com.amazon.android.apay.commonlibrary.c;
import com.amazon.android.apay.commonlibrary.commonlib.exception.ApayUncaughtExceptionHandler;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.d;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class BrowsingActivity extends AppCompatActivity implements TraceFieldInterface {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f14612l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BrowsingRequest f14613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ApayUncaughtExceptionHandler f14614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f14615k;

    public static Intent C0(AmazonPayError amazonPayError) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("ERROR", amazonPayError);
        return new Intent().putExtras(bundle);
    }

    public final void D0(Bundle bundle) {
        BrowsingRequest browsingRequest = (BrowsingRequest) bundle.getParcelable("BrowsingActivityRequest");
        this.f14613i = browsingRequest;
        if (browsingRequest == null) {
            InstrumentUtil.addMetricEvent("ExtractStateFailed", "BrowsingActivity", this.f14615k);
            E0("ExtractStateFailed", "BrowsingRequestExtractionFailed");
        } else {
            this.f14614j.setStitchingId(this.f14615k);
            InstrumentUtil.addMetricEvent("ExtractStateSuccess", "BrowsingActivity", this.f14615k);
        }
    }

    public final void E0(String str, String str2) {
        InstrumentUtil.addMetricEvent(str, "BrowsingActivity", this.f14615k);
        setResult(0, C0(new AmazonPayError(MerchantConstants.PAYMENT_ERROR, str2)));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        TraceMachine.startTracing("BrowsingActivity");
        try {
            TraceMachine.enterMethod(null, "BrowsingActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "BrowsingActivity#onCreate", null);
        }
        try {
            if (Build.VERSION.SDK_INT < 28) {
                setTheme(d.AppTheme_Opaque);
            }
            super.onCreate(bundle);
            ApayUncaughtExceptionHandler apayUncaughtExceptionHandler = new ApayUncaughtExceptionHandler(this, "UNKNOWN");
            this.f14614j = apayUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(apayUncaughtExceptionHandler);
            setContentView(b.browsing_activity);
            if (bundle != null) {
                stringExtra = bundle.getString("stitchingId");
            } else {
                stringExtra = getIntent().getExtras() != null ? getIntent().getStringExtra("stitchingId") : UUID.randomUUID().toString();
            }
            this.f14615k = stringExtra;
            if (bundle == null) {
                Bundle extras = getIntent().getExtras();
                if (extras == null) {
                    E0("IntentExtrasNotFound", "Invalid Request : Intent Extras not passed from 3p App");
                    TraceMachine.exitMethod();
                    return;
                }
                D0(extras);
            } else {
                D0(bundle);
            }
            InstrumentUtil.addMetricEvent("OnCreateCalled", "BrowsingActivity", this.f14615k);
        } catch (Exception e2) {
            E0("OnCreateFailed", e2.toString());
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        try {
            super.onDestroy();
            InstrumentUtil.addMetricEvent("OnDestroyCalled", "BrowsingActivity", getIntent().getExtras() != null ? getIntent().getStringExtra("stitchingId") : UUID.randomUUID().toString());
            Thread.setDefaultUncaughtExceptionHandler(this.f14614j.getF14627c());
            this.f14614j.tearDown();
            this.f14614j = null;
        } catch (Exception e2) {
            E0("OnDestroyFailed", e2.toString());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        try {
            super.onNewIntent(intent);
            setIntent(intent);
            this.f14613i.setIsNewIntentCalled(Boolean.TRUE);
            InstrumentUtil.addMetricEvent("OnNewIntentCalled", "BrowsingActivity", this.f14615k);
        } catch (Exception e2) {
            E0("OnNewIntentFailed", e2.toString());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        try {
            super.onResume();
            if (!this.f14613i.isBrowserLaunched().booleanValue()) {
                InstrumentUtil.addMetricEvent("BrowsingInitiated", "BrowsingActivity", this.f14615k);
                final int i2 = 0;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable(this) { // from class: com.amazon.android.apay.commonlibrary.browsinglib.activity.a
                    public final /* synthetic */ BrowsingActivity b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        BrowsingActivity browsingActivity = this.b;
                        switch (i3) {
                            case 0:
                                int i4 = BrowsingActivity.f14612l;
                                try {
                                    n.d(browsingActivity.f14613i, browsingActivity);
                                    InstrumentUtil.addMetricEvent("OpenUrlSuccess", "BrowsingActivity", browsingActivity.f14615k);
                                } catch (AmazonPayError e2) {
                                    browsingActivity.setResult(0, BrowsingActivity.C0(e2));
                                    browsingActivity.finish();
                                    return;
                                }
                                break;
                            default:
                                int i5 = BrowsingActivity.f14612l;
                                ((TextView) browsingActivity.findViewById(com.amazon.android.apay.commonlibrary.a.loading_text)).setText(c.canceling_your_amazon_pay_transaction);
                                browsingActivity.setResult(0, BrowsingActivity.C0(new AmazonPayError(MerchantConstants.PAYMENT_ERROR, "Operation Canceled by User")));
                                browsingActivity.finish();
                                break;
                        }
                    }
                }, 100L);
                this.f14613i.setIsBrowserLaunched(Boolean.TRUE);
                return;
            }
            Intent intent = getIntent();
            if (intent.getData() != null) {
                InstrumentUtil.addMetricEvent("BrowserRedirectSuccess", "BrowsingActivity", this.f14615k);
                intent.putExtra("SUCCESS", getIntent().getData());
                setResult(-1, intent);
                finish();
                return;
            }
            if (this.f14613i.isNewIntentCalled().booleanValue()) {
                return;
            }
            InstrumentUtil.addMetricEvent("BrowsingCanceled", "BrowsingActivity", this.f14615k);
            final int i3 = 1;
            runOnUiThread(new Runnable(this) { // from class: com.amazon.android.apay.commonlibrary.browsinglib.activity.a
                public final /* synthetic */ BrowsingActivity b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    BrowsingActivity browsingActivity = this.b;
                    switch (i4) {
                        case 0:
                            int i5 = BrowsingActivity.f14612l;
                            try {
                                n.d(browsingActivity.f14613i, browsingActivity);
                                InstrumentUtil.addMetricEvent("OpenUrlSuccess", "BrowsingActivity", browsingActivity.f14615k);
                            } catch (AmazonPayError e2) {
                                browsingActivity.setResult(0, BrowsingActivity.C0(e2));
                                browsingActivity.finish();
                                return;
                            }
                            break;
                        default:
                            int i6 = BrowsingActivity.f14612l;
                            ((TextView) browsingActivity.findViewById(com.amazon.android.apay.commonlibrary.a.loading_text)).setText(c.canceling_your_amazon_pay_transaction);
                            browsingActivity.setResult(0, BrowsingActivity.C0(new AmazonPayError(MerchantConstants.PAYMENT_ERROR, "Operation Canceled by User")));
                            browsingActivity.finish();
                            break;
                    }
                }
            });
        } catch (Exception e2) {
            E0("OnResumeFailed", e2.toString());
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("BrowsingActivityRequest", this.f14613i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
