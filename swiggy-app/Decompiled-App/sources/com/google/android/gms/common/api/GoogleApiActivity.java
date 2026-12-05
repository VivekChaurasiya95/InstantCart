package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.base.zao;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.TraceMachine;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@KeepName
@Instrumented
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener, TraceFieldInterface {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20584a = 0;

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f20584a = 0;
            setResult(i3, intent);
            if (booleanExtra) {
                com.google.android.gms.common.api.internal.h hVarE = com.google.android.gms.common.api.internal.h.e(this);
                if (i3 == -1) {
                    zao zaoVar = hVarE.n;
                    zaoVar.sendMessage(zaoVar.obtainMessage(3));
                } else if (i3 == 0) {
                    hVarE.j(new ConnectionResult(13, null, null), getIntent().getIntExtra("failing_client_id", -1));
                }
            }
        } else if (i2 == 2) {
            this.f20584a = 0;
            setResult(i3, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f20584a = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        GoogleApiActivity googleApiActivity;
        TraceMachine.startTracing("GoogleApiActivity");
        try {
            TraceMachine.enterMethod(null, "GoogleApiActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "GoogleApiActivity#onCreate", null);
        }
        super.onCreate(bundle);
        if (bundle != null) {
            this.f20584a = bundle.getInt("resolution");
        }
        if (this.f20584a == 1) {
            TraceMachine.exitMethod();
            return;
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            LogInstrumentation.e("GoogleApiActivity", "Activity started without extras");
            finish();
        } else {
            PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
            Integer num = (Integer) extras.get("error_code");
            if (pendingIntent == null && num == null) {
                LogInstrumentation.e("GoogleApiActivity", "Activity started without resolution");
                finish();
            } else if (pendingIntent != null) {
                try {
                    googleApiActivity = this;
                    try {
                        googleApiActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                        googleApiActivity.f20584a = 1;
                    } catch (ActivityNotFoundException e2) {
                        e = e2;
                        ActivityNotFoundException activityNotFoundException = e;
                        if (extras.getBoolean("notify_manager", true)) {
                            com.google.android.gms.common.api.internal.h.e(googleApiActivity).j(new ConnectionResult(22, null, null), googleApiActivity.getIntent().getIntExtra("failing_client_id", -1));
                        } else {
                            String string = pendingIntent.toString();
                            String strP = defpackage.w.p(new StringBuilder(string.length() + 36), "Activity not found while launching ", string, CLConstants.DOT_SALT_DELIMETER);
                            if (Build.FINGERPRINT.contains("generic")) {
                                strP = strP.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                            }
                            LogInstrumentation.e("GoogleApiActivity", strP, activityNotFoundException);
                        }
                        googleApiActivity.f20584a = 1;
                        googleApiActivity.finish();
                    } catch (IntentSender.SendIntentException e3) {
                        e = e3;
                        LogInstrumentation.e("GoogleApiActivity", "Failed to launch pendingIntent", e);
                        googleApiActivity.finish();
                    }
                } catch (ActivityNotFoundException e4) {
                    e = e4;
                    googleApiActivity = this;
                } catch (IntentSender.SendIntentException e5) {
                    e = e5;
                    googleApiActivity = this;
                }
            } else {
                c0.i(num);
                AlertDialog alertDialogE = com.google.android.gms.common.c.f20694d.e(this, num.intValue(), 2, this);
                if (alertDialogE != null) {
                    com.google.android.gms.common.c.j(this, alertDialogE, "GooglePlayServicesErrorDialog", this);
                }
                this.f20584a = 1;
            }
        }
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f20584a);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
