package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.google.android.gms.ads.internal.client.o1;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbph;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class OutOfContextTestingActivity extends Activity implements TraceFieldInterface {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("OutOfContextTestingActivity");
        try {
            TraceMachine.enterMethod(null, "OutOfContextTestingActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "OutOfContextTestingActivity#onCreate", null);
        }
        super.onCreate(bundle);
        com.google.android.gms.ads.internal.client.r rVar = com.google.android.gms.ads.internal.client.u.f20132e.b;
        zzbph zzbphVar = new zzbph();
        rVar.getClass();
        o1 o1Var = (o1) new com.google.android.gms.ads.internal.client.c(this, zzbphVar).d(this, false);
        if (o1Var == null) {
            finish();
            TraceMachine.exitMethod();
            return;
        }
        setContentView(s.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(r.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            TraceMachine.exitMethod();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            TraceMachine.exitMethod();
            return;
        }
        try {
            com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this);
            com.google.android.gms.dynamic.b bVar2 = new com.google.android.gms.dynamic.b(linearLayout);
            Parcel parcelZza = o1Var.zza();
            parcelZza.writeString(stringExtra);
            zzaym.zzf(parcelZza, bVar);
            zzaym.zzf(parcelZza, bVar2);
            o1Var.zzdb(1, parcelZza);
            TraceMachine.exitMethod();
        } catch (RemoteException unused2) {
            finish();
            TraceMachine.exitMethod();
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
