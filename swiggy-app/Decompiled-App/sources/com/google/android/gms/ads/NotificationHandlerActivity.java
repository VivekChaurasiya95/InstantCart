package com.google.android.gms.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbte;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class NotificationHandlerActivity extends Activity implements TraceFieldInterface {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("NotificationHandlerActivity");
        try {
            TraceMachine.enterMethod(null, "NotificationHandlerActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "NotificationHandlerActivity#onCreate", null);
        }
        super.onCreate(bundle);
        try {
            com.google.android.gms.ads.internal.client.r rVar = com.google.android.gms.ads.internal.client.u.f20132e.b;
            zzbph zzbphVar = new zzbph();
            rVar.getClass();
            zzbte zzbteVar = (zzbte) new com.google.android.gms.ads.internal.client.e(this, zzbphVar).d(this, false);
            if (zzbteVar == null) {
                com.google.android.gms.ads.internal.util.client.e.c("OfflineUtils is null");
                TraceMachine.exitMethod();
            } else {
                zzbteVar.zze(getIntent());
                TraceMachine.exitMethod();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.c("RemoteException calling handleNotificationIntent: ".concat(e2.toString()));
            TraceMachine.exitMethod();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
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
