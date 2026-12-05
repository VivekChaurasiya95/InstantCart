package com.amazon.identity.auth.device.workflow;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.ResponseManager;
import com.amazon.identity.auth.device.c;
import com.amazon.identity.auth.device.d;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"Registered"})
@Instrumented
public final class WorkflowActivity extends Activity implements TraceFieldInterface {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("WorkflowActivity");
        try {
            TraceMachine.enterMethod(null, "WorkflowActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "WorkflowActivity#onCreate", null);
        }
        super.onCreate(bundle);
        try {
            String strA = d.a(getIntent().getData());
            Uri data = getIntent().getData();
            if (data != null) {
                try {
                    if (d.c(data)) {
                        ResponseManager.getInstance().putPendingResponse(strA, data);
                    } else {
                        d dVar = d.getInstance(getApplicationContext());
                        Context applicationContext = getApplicationContext();
                        dVar.getClass();
                        String strA2 = d.a(data);
                        data.toString();
                        c cVar = (c) dVar.f14792a.remove(strA2);
                        if (cVar == null) {
                            data.toString();
                        } else if (!cVar.handleResponse(data, applicationContext)) {
                            dVar.b(cVar, applicationContext);
                        }
                    }
                } catch (AuthError unused2) {
                    data.toString();
                }
            }
            c cVar2 = (c) d.getInstance(this).f14792a.get(strA);
            if (cVar2 == null) {
                AuthError authError = new AuthError("Could not find request id: " + strA + " in active requests", AuthError.ERROR_TYPE.ERROR_UNKNOWN);
                TraceMachine.exitMethod();
                throw authError;
            }
            Intent invokingIntent = cVar2.getOriginalRequest().getRequestContext().getInvokingIntent();
            if (invokingIntent != null) {
                invokingIntent.setFlags(603979776);
                invokingIntent.putExtra("authResponse", getIntent().getData().toString());
                startActivity(invokingIntent);
            }
            finish();
            TraceMachine.exitMethod();
        } catch (AuthError unused3) {
            getIntent().getData().toString();
        }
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
