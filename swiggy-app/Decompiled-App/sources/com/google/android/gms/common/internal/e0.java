package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.common.zzg;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends zzg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f20753a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f fVar, Looper looper) {
        super(looper);
        this.f20753a = fVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        x xVar;
        f fVar = this.f20753a;
        int i2 = fVar.zzd.get();
        int i3 = message.arg1;
        int i4 = message.what;
        if (i2 != i3) {
            if ((i4 == 2 || i4 == 1 || i4 == 7) && (xVar = (x) message.obj) != null) {
                synchronized (xVar) {
                    xVar.f20798a = null;
                }
                f fVar2 = xVar.f20799c;
                synchronized (fVar2.zzj()) {
                    fVar2.zzj().remove(xVar);
                }
                return;
            }
            return;
        }
        if ((i4 == 1 || i4 == 7 || ((i4 == 4 && !fVar.enableLocalFallback()) || message.what == 5)) && !fVar.isConnecting()) {
            x xVar2 = (x) message.obj;
            if (xVar2 != null) {
                synchronized (xVar2) {
                    xVar2.f20798a = null;
                }
                f fVar3 = xVar2.f20799c;
                synchronized (fVar3.zzj()) {
                    fVar3.zzj().remove(xVar2);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 == 4) {
            fVar.zzn(new ConnectionResult(message.arg2, null, null));
            if (fVar.zzg() && !fVar.zzo()) {
                fVar.zzd(3, null);
                return;
            }
            ConnectionResult connectionResultZzm = fVar.zzm() != null ? fVar.zzm() : new ConnectionResult(8, null, null);
            fVar.zzc.c(connectionResultZzm);
            fVar.onConnectionFailed(connectionResultZzm);
            return;
        }
        if (i5 == 5) {
            ConnectionResult connectionResultZzm2 = fVar.zzm() != null ? fVar.zzm() : new ConnectionResult(8, null, null);
            fVar.zzc.c(connectionResultZzm2);
            fVar.onConnectionFailed(connectionResultZzm2);
            return;
        }
        if (i5 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, null, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            fVar.zzc.c(connectionResult);
            fVar.onConnectionFailed(connectionResult);
            return;
        }
        if (i5 == 6) {
            fVar.zzd(5, null);
            if (fVar.zzk() != null) {
                fVar.zzk().onConnectionSuspended(message.arg2);
            }
            fVar.onConnectionSuspended(message.arg2);
            fVar.zze(5, 1, null);
            return;
        }
        if (i5 == 2 && !fVar.isConnected()) {
            x xVar3 = (x) message.obj;
            if (xVar3 != null) {
                synchronized (xVar3) {
                    xVar3.f20798a = null;
                }
                f fVar4 = xVar3.f20799c;
                synchronized (fVar4.zzj()) {
                    fVar4.zzj().remove(xVar3);
                }
                return;
            }
            return;
        }
        int i6 = message.what;
        if (i6 != 2 && i6 != 1 && i6 != 7) {
            Log.wtf("GmsClient", androidx.camera.camera2.internal.l.u(new StringBuilder(String.valueOf(i6).length() + 34), "Don't know how to handle message: ", i6), new Exception());
            return;
        }
        x xVar4 = (x) message.obj;
        synchronized (xVar4) {
            try {
                bool = xVar4.f20798a;
                if (xVar4.b) {
                    String string = xVar4.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    LogInstrumentation.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            f fVar5 = xVar4.f20802f;
            int i7 = xVar4.f20800d;
            if (i7 != 0) {
                fVar5.zzd(1, null);
                Bundle bundle = xVar4.f20801e;
                xVar4.b(new ConnectionResult(i7, null, bundle != null ? (PendingIntent) bundle.getParcelable(f.KEY_PENDING_INTENT) : null));
            } else if (!xVar4.a()) {
                fVar5.zzd(1, null);
                xVar4.b(new ConnectionResult(8, null, null));
            }
        }
        synchronized (xVar4) {
            xVar4.b = true;
        }
        synchronized (xVar4) {
            xVar4.f20798a = null;
        }
        f fVar6 = xVar4.f20799c;
        synchronized (fVar6.zzj()) {
            fVar6.zzj().remove(xVar4);
        }
    }
}
