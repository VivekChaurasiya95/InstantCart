package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.g;
import com.google.android.gms.measurement.internal.h0;

/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f21311c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f21311c == null) {
            this.f21311c = new g(this, 2);
        }
        g gVar = this.f21311c;
        gVar.getClass();
        h0 h0Var = f1.a(context, null, null).f21418i;
        f1.d(h0Var);
        if (intent == null) {
            h0Var.f21446j.b("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        h0Var.o.c("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                h0Var.f21446j.b("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        h0Var.o.b("Starting wakeful intent.");
        ((AppMeasurementReceiver) gVar.b).getClass();
        SparseArray sparseArray = WakefulBroadcastReceiver.f10839a;
        synchronized (sparseArray) {
            try {
                int i2 = WakefulBroadcastReceiver.b;
                int i3 = i2 + 1;
                WakefulBroadcastReceiver.b = i3;
                if (i3 <= 0) {
                    WakefulBroadcastReceiver.b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i2);
                ComponentName componentNameStartService = context.startService(className);
                if (componentNameStartService == null) {
                    return;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(60000L);
                sparseArray.put(i2, wakeLockNewWakeLock);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
