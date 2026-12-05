package com.facebook.appevents.iap;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClass();
        iBinder.getClass();
        AtomicBoolean atomicBoolean = d.f16056a;
        Context contextA = com.facebook.k.a();
        o oVar = o.f16099a;
        Object objI = null;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(o.class)) {
            try {
                objI = o.f16099a.i(contextA, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, o.class);
            }
        }
        d.f16061g = objI;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
    }
}
