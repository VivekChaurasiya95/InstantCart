package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import androidx.collection.a1;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.reflect.Modifier;
import java.util.Set;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
@Instrumented
public class SignInHubActivity extends FragmentActivity implements TraceFieldInterface {
    public static boolean n = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20499i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SignInConfiguration f20500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f20501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Intent f20503m;

    public final void A0() {
        androidx.loader.app.a supportLoaderManager = getSupportLoaderManager();
        com.google.android.exoplayer2.text.cea.i iVar = new com.google.android.exoplayer2.text.cea.i(this, 3);
        androidx.loader.app.f fVar = (androidx.loader.app.f) supportLoaderManager;
        LifecycleOwner lifecycleOwner = fVar.f10889a;
        androidx.loader.app.e eVar = fVar.b;
        boolean z = eVar.b;
        a1 a1Var = eVar.f10888a;
        if (z) {
            defpackage.e.f("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            defpackage.e.f("initLoader must be called on the main thread");
            return;
        }
        androidx.loader.app.b bVar = (androidx.loader.app.b) a1Var.b(0);
        if (bVar == null) {
            try {
                eVar.b = true;
                Set set = n.f20689a;
                synchronized (set) {
                }
                c cVar = new c(this, set);
                if (c.class.isMemberClass() && !Modifier.isStatic(c.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + cVar);
                }
                androidx.loader.app.b bVar2 = new androidx.loader.app.b(cVar);
                a1Var.d(0, bVar2);
                eVar.b = false;
                androidx.loader.app.c cVar2 = new androidx.loader.app.c(bVar2.f10884a, iVar);
                bVar2.observe(lifecycleOwner, cVar2);
                androidx.loader.app.c cVar3 = bVar2.f10885c;
                if (cVar3 != null) {
                    bVar2.removeObserver(cVar3);
                }
                bVar2.b = lifecycleOwner;
                bVar2.f10885c = cVar2;
            } catch (Throwable th) {
                eVar.b = false;
                throw th;
            }
        } else {
            androidx.loader.app.c cVar4 = new androidx.loader.app.c(bVar.f10884a, iVar);
            bVar.observe(lifecycleOwner, cVar4);
            androidx.loader.app.c cVar5 = bVar.f10885c;
            if (cVar5 != null) {
                bVar.removeObserver(cVar5);
            }
            bVar.b = lifecycleOwner;
            bVar.f10885c = cVar4;
        }
        n = false;
    }

    public final void C0(int i2) {
        Status status = new Status(i2, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        n = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f20499i) {
            return;
        }
        setResult(0);
        if (i2 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.b) != null) {
                h hVarO0 = h.o0(this);
                GoogleSignInOptions googleSignInOptions = this.f20500j.b;
                synchronized (hVarO0) {
                    ((a) hVarO0.b).c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f20501k = true;
                this.f20502l = i3;
                this.f20503m = intent;
                A0();
                return;
            }
            if (intent.hasExtra(CLConstants.FIELD_ERROR_CODE)) {
                int intExtra = intent.getIntExtra(CLConstants.FIELD_ERROR_CODE, 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                C0(intExtra);
                return;
            }
        }
        C0(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("SignInHubActivity");
        try {
            TraceMachine.enterMethod(null, "SignInHubActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "SignInHubActivity#onCreate", null);
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            LogInstrumentation.e("AuthSignInClient", "Null action");
            C0(12500);
            TraceMachine.exitMethod();
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            LogInstrumentation.e("AuthSignInClient", "Action not implemented");
            C0(12500);
            TraceMachine.exitMethod();
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            LogInstrumentation.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            TraceMachine.exitMethod();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra(PaymentConstants.Category.CONFIG);
        if (bundleExtra == null) {
            LogInstrumentation.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable(PaymentConstants.Category.CONFIG);
        if (signInConfiguration == null) {
            LogInstrumentation.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        this.f20500j = signInConfiguration;
        if (bundle == null) {
            if (n) {
                setResult(0);
                C0(12502);
                TraceMachine.exitMethod();
                return;
            }
            n = true;
            Intent intent2 = new Intent(action);
            if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
                intent2.setPackage("com.google.android.gms");
            } else {
                intent2.setPackage(getPackageName());
            }
            intent2.putExtra(PaymentConstants.Category.CONFIG, this.f20500j);
            try {
                startActivityForResult(intent2, 40962);
            } catch (ActivityNotFoundException unused2) {
                this.f20499i = true;
                LogInstrumentation.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
                C0(17);
            }
            TraceMachine.exitMethod();
            return;
        }
        boolean z = bundle.getBoolean("signingInGoogleApiClients");
        this.f20501k = z;
        if (!z) {
            TraceMachine.exitMethod();
            return;
        }
        this.f20502l = bundle.getInt("signInResultCode");
        Intent intent3 = (Intent) bundle.getParcelable("signInResultData");
        if (intent3 != null) {
            this.f20503m = intent3;
            A0();
            TraceMachine.exitMethod();
        } else {
            LogInstrumentation.e("AuthSignInClient", "Sign in result data cannot be null");
            setResult(0);
            finish();
            TraceMachine.exitMethod();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        n = false;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f20501k);
        if (this.f20501k) {
            bundle.putInt("signInResultCode", this.f20502l);
            bundle.putParcelable("signInResultData", this.f20503m);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
