package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.ads.zzbtl;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class AdActivity extends Activity implements TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzbtl f20016a;

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzh(i2, i3, intent);
            }
        } catch (Exception e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null && !zzbtlVar.zzH()) {
                return;
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
        super.onBackPressed();
        try {
            zzbtl zzbtlVar2 = this.f20016a;
            if (zzbtlVar2 != null) {
                zzbtlVar2.zzi();
            }
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e3);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzk(new com.google.android.gms.dynamic.b(configuration));
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("AdActivity");
        try {
            TraceMachine.enterMethod(null, "AdActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "AdActivity#onCreate", null);
        }
        super.onCreate(bundle);
        com.google.android.gms.ads.internal.util.client.e.b("AdActivity onCreate");
        com.google.android.gms.ads.internal.client.r rVar = com.google.android.gms.ads.internal.client.u.f20132e.b;
        rVar.getClass();
        com.google.android.gms.ads.internal.client.b bVar = new com.google.android.gms.ads.internal.client.b(rVar, this);
        Intent intent = getIntent();
        boolean booleanExtra = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            booleanExtra = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            com.google.android.gms.ads.internal.util.client.e.c("useClientJar flag not found in activity intent extras.");
        }
        zzbtl zzbtlVar = (zzbtl) bVar.d(this, booleanExtra);
        this.f20016a = zzbtlVar;
        if (zzbtlVar == null) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", null);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        try {
            zzbtlVar.zzl(bundle);
            TraceMachine.exitMethod();
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            finish();
            TraceMachine.exitMethod();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        com.google.android.gms.ads.internal.util.client.e.b("AdActivity onDestroy");
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzm();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        com.google.android.gms.ads.internal.util.client.e.b("AdActivity onPause");
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzo();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzp(i2, strArr, iArr);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        com.google.android.gms.ads.internal.util.client.e.b("AdActivity onRestart");
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzq();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        com.google.android.gms.ads.internal.util.client.e.b("AdActivity onResume");
        super.onResume();
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzr();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzs(bundle);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        ApplicationStateMonitor.getInstance().activityStarted();
        super.onStart();
        com.google.android.gms.ads.internal.util.client.e.b("AdActivity onStart");
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzt();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
        com.google.android.gms.ads.internal.util.client.e.b("AdActivity onStop");
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzu();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            zzbtl zzbtlVar = this.f20016a;
            if (zzbtlVar != null) {
                zzbtlVar.zzv();
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i2) {
        super.setContentView(i2);
        zzbtl zzbtlVar = this.f20016a;
        if (zzbtlVar != null) {
            try {
                zzbtlVar.zzx();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(@NonNull View view) {
        super.setContentView(view);
        zzbtl zzbtlVar = this.f20016a;
        if (zzbtlVar != null) {
            try {
                zzbtlVar.zzx();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        zzbtl zzbtlVar = this.f20016a;
        if (zzbtlVar != null) {
            try {
                zzbtlVar.zzx();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
    }
}
