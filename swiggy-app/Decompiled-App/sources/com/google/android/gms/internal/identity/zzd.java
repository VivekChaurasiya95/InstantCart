package com.google.android.gms.internal.identity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.c0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzd extends zzf {
    private final int zza;
    private Activity zzb;

    public zzd(int i2, Activity activity) {
        this.zza = i2;
        this.zzb = activity;
    }

    @Override // com.google.android.gms.internal.identity.zzg
    public final void zzc(int i2, Bundle bundle) {
        PendingIntent pendingIntentCreatePendingResult;
        if (i2 == 1) {
            Intent intent = new Intent();
            intent.putExtras(bundle);
            Activity activity = this.zzb;
            if (activity == null || (pendingIntentCreatePendingResult = activity.createPendingResult(this.zza, intent, 1073741824)) == null) {
                return;
            }
            try {
                pendingIntentCreatePendingResult.send(1);
                return;
            } catch (PendingIntent.CanceledException e2) {
                LogInstrumentation.w("AddressClientImpl", "Exception settng pending result", e2);
                return;
            }
        }
        PendingIntent pendingIntent = bundle != null ? (PendingIntent) bundle.getParcelable("com.google.android.gms.identity.intents.EXTRA_PENDING_INTENT") : null;
        ConnectionResult connectionResult = new ConnectionResult(i2, null, pendingIntent);
        boolean zA = connectionResult.a();
        Activity activity2 = this.zzb;
        if (!zA) {
            try {
                c0.i(activity2);
                PendingIntent pendingIntentCreatePendingResult2 = activity2.createPendingResult(this.zza, new Intent(), 1073741824);
                if (pendingIntentCreatePendingResult2 != null) {
                    pendingIntentCreatePendingResult2.send(1);
                    return;
                }
                return;
            } catch (PendingIntent.CanceledException e3) {
                LogInstrumentation.w("AddressClientImpl", "Exception setting pending result", e3);
                return;
            }
        }
        try {
            c0.i(activity2);
            int i3 = this.zza;
            if (connectionResult.a()) {
                c0.i(pendingIntent);
                activity2.startIntentSenderForResult(pendingIntent.getIntentSender(), i3, null, 0, 0, 0);
            }
        } catch (IntentSender.SendIntentException e4) {
            LogInstrumentation.w("AddressClientImpl", "Exception starting pending intent", e4);
        }
    }
}
