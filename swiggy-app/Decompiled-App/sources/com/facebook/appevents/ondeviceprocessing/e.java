package com.facebook.appevents.ondeviceprocessing;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.internal.f;
import com.facebook.k;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16212a = new e();
    public static Boolean b;

    public final Intent a(Context context) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    Intent intent = new Intent("ReceiverService");
                    intent.setPackage("com.facebook.katana");
                    if (packageManager.resolveService(intent, 0) != null && f.a(context, "com.facebook.katana")) {
                        return intent;
                    }
                    Intent intent2 = new Intent("ReceiverService");
                    intent2.setPackage("com.facebook.wakizashi");
                    if (packageManager.resolveService(intent2, 0) != null && f.a(context, "com.facebook.wakizashi")) {
                        return intent2;
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final RemoteServiceWrapper$ServiceResult b(RemoteServiceWrapper$EventType remoteServiceWrapper$EventType, String str, List list) {
        RemoteServiceWrapper$ServiceResult remoteServiceWrapper$ServiceResult;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            RemoteServiceWrapper$ServiceResult remoteServiceWrapper$ServiceResult2 = RemoteServiceWrapper$ServiceResult.SERVICE_NOT_AVAILABLE;
            Context contextA = k.a();
            Intent intentA = a(contextA);
            if (intentA == null) {
                return remoteServiceWrapper$ServiceResult2;
            }
            d dVar = new d();
            try {
                if (!contextA.bindService(intentA, dVar, 1)) {
                    return RemoteServiceWrapper$ServiceResult.SERVICE_ERROR;
                }
                try {
                    dVar.f16211a.await(5L, TimeUnit.SECONDS);
                    IBinder iBinder = dVar.b;
                    if (iBinder != null) {
                        com.facebook.ppml.receiver.c cVarD = com.facebook.ppml.receiver.b.d(iBinder);
                        Bundle bundleA = c.a(remoteServiceWrapper$EventType, str, list);
                        if (bundleA != null) {
                            ((com.facebook.ppml.receiver.a) cVarD).d(bundleA);
                            bundleA.toString();
                        }
                        remoteServiceWrapper$ServiceResult2 = RemoteServiceWrapper$ServiceResult.OPERATION_SUCCESS;
                    }
                    contextA.unbindService(dVar);
                    return remoteServiceWrapper$ServiceResult2;
                } catch (RemoteException unused) {
                    remoteServiceWrapper$ServiceResult = RemoteServiceWrapper$ServiceResult.SERVICE_ERROR;
                    k kVar = k.f16347a;
                    contextA.unbindService(dVar);
                    return remoteServiceWrapper$ServiceResult;
                } catch (InterruptedException unused2) {
                    remoteServiceWrapper$ServiceResult = RemoteServiceWrapper$ServiceResult.SERVICE_ERROR;
                    k kVar2 = k.f16347a;
                    contextA.unbindService(dVar);
                    return remoteServiceWrapper$ServiceResult;
                }
            } catch (Throwable th) {
                contextA.unbindService(dVar);
                k kVar3 = k.f16347a;
                throw th;
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
            return null;
        }
    }
}
