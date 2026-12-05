package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import androidx.appcompat.app.y;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.cloudmessaging.zzf;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ServiceConnection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.foundation.text.input.internal.n f20548c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f20551f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20547a = 0;
    public final Messenger b = new Messenger(new zzf(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.i
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i2 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                LogInstrumentation.d("MessengerIpcClient", "Received response to request: " + i2);
            }
            j jVar = this.f20546a;
            synchronized (jVar) {
                try {
                    k kVar = (k) jVar.f20550e.get(i2);
                    if (kVar == null) {
                        LogInstrumentation.w("MessengerIpcClient", "Received response for unknown request: " + i2);
                        return true;
                    }
                    jVar.f20550e.remove(i2);
                    jVar.c();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        kVar.b(new zzt("Not supported by GmsCore", null));
                        return true;
                    }
                    switch (kVar.f20555e) {
                        case 0:
                            if (data.getBoolean("ack", false)) {
                                kVar.c(null);
                                return true;
                            }
                            kVar.b(new zzt("Invalid response to one way request", null));
                            return true;
                        default:
                            Bundle bundle = data.getBundle("data");
                            if (bundle == null) {
                                bundle = Bundle.EMPTY;
                            }
                            kVar.c(bundle);
                            return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f20549d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f20550e = new SparseArray();

    public /* synthetic */ j(l lVar) {
        this.f20551f = lVar;
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                LogInstrumentation.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i2 = this.f20547a;
            if (i2 == 0) {
                throw new IllegalStateException();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.f20547a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                LogInstrumentation.v("MessengerIpcClient", "Unbinding service");
            }
            this.f20547a = 4;
            com.google.android.gms.common.stats.a.b().c((Context) this.f20551f.f20558c, this);
            zzt zztVar = new zzt(str, securityException);
            Iterator it = this.f20549d.iterator();
            while (it.hasNext()) {
                ((k) it.next()).b(zztVar);
            }
            this.f20549d.clear();
            int i3 = 0;
            while (true) {
                int size = this.f20550e.size();
                SparseArray sparseArray = this.f20550e;
                if (i3 >= size) {
                    sparseArray.clear();
                    return;
                } else {
                    ((k) sparseArray.valueAt(i3)).b(zztVar);
                    i3++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.f20547a == 2 && this.f20549d.isEmpty() && this.f20550e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    LogInstrumentation.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f20547a = 3;
                com.google.android.gms.common.stats.a.b().c((Context) this.f20551f.f20558c, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized boolean d(k kVar) {
        int i2 = this.f20547a;
        Object[] objArr = 0;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                this.f20549d.add(kVar);
                return true;
            }
            if (i2 != 2) {
                return false;
            }
            this.f20549d.add(kVar);
            ((ScheduledExecutorService) this.f20551f.f20559d).execute(new h(this, objArr == true ? 1 : 0));
            return true;
        }
        this.f20549d.add(kVar);
        c0.k(this.f20547a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            LogInstrumentation.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f20547a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (com.google.android.gms.common.stats.a.b().a((Context) this.f20551f.f20558c, intent, this, 1)) {
                ((ScheduledExecutorService) this.f20551f.f20559d).schedule(new h(this, i3), 30L, TimeUnit.SECONDS);
            } else {
                a("Unable to bind to service");
            }
        } catch (SecurityException e2) {
            b("Unable to bind to service", e2);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            LogInstrumentation.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f20551f.f20559d).execute(new androidx.emoji.text.h(this, iBinder, false, 4));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            LogInstrumentation.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f20551f.f20559d).execute(new y(this, 23));
    }
}
