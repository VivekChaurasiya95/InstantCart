package com.amazon.identity.auth.device.authorization;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.ResponseManager;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"Registered"})
@Instrumented
public class AuthorizationActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("AuthorizationActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "AuthorizationActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "AuthorizationActivity#onCreate", null);
        }
        super.onCreate(bundle);
        try {
            Uri data = getIntent().getData();
            String strA = com.amazon.identity.auth.device.d.a(getIntent().getData());
            if (data != null) {
                try {
                    if (com.amazon.identity.auth.device.d.c(data)) {
                        ResponseManager.getInstance().putPendingResponse(strA, data);
                    } else {
                        com.amazon.identity.auth.device.d dVar = com.amazon.identity.auth.device.d.getInstance(getApplicationContext());
                        Context applicationContext = getApplicationContext();
                        dVar.getClass();
                        String strA2 = com.amazon.identity.auth.device.d.a(data);
                        data.toString();
                        com.amazon.identity.auth.device.c cVar = (com.amazon.identity.auth.device.c) dVar.f14792a.remove(strA2);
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
        } catch (AuthError unused3) {
            getIntent().getData().toString();
        }
        finish();
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
