package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20545a;
    public final /* synthetic */ j b;

    public /* synthetic */ h(j jVar, int i2) {
        this.f20545a = i2;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20545a) {
            case 0:
                break;
            default:
                j jVar = this.b;
                synchronized (jVar) {
                    if (jVar.f20547a == 1) {
                        jVar.a("Timed out while binding");
                    }
                    break;
                }
                return;
        }
        while (true) {
            j jVar2 = this.b;
            synchronized (jVar2) {
                try {
                    if (jVar2.f20547a != 2) {
                        return;
                    }
                    if (jVar2.f20549d.isEmpty()) {
                        jVar2.c();
                        return;
                    }
                    k kVar = (k) jVar2.f20549d.poll();
                    jVar2.f20550e.put(kVar.f20552a, kVar);
                    ((ScheduledExecutorService) jVar2.f20551f.f20559d).schedule(new androidx.emoji.text.h(jVar2, kVar, false, 5), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        LogInstrumentation.d("MessengerIpcClient", "Sending ".concat(String.valueOf(kVar)));
                    }
                    l lVar = jVar2.f20551f;
                    Messenger messenger = jVar2.b;
                    int i2 = kVar.f20553c;
                    Context context = (Context) lVar.f20558c;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i2;
                    messageObtain.arg1 = kVar.f20552a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", kVar.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", kVar.f20554d);
                    messageObtain.setData(bundle);
                    try {
                        androidx.compose.foundation.text.input.internal.n nVar = jVar2.f20548c;
                        Messenger messenger2 = (Messenger) nVar.b;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            zzd zzdVar = (zzd) nVar.f4810c;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            zzdVar.a(messageObtain);
                        }
                    } catch (RemoteException e2) {
                        jVar2.a(e2.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
