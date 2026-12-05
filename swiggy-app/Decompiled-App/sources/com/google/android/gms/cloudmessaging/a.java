package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.app.y;
import androidx.collection.z0;
import com.google.android.gms.internal.cloudmessaging.zza;
import com.google.android.gms.tasks.q;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.airborne.ota.Constants;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f20526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static PendingIntent f20527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f20528j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f20530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f20531d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Messenger f20533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public zzd f20534g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f20529a = new z0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Messenger f20532e = new Messenger(new d(this, Looper.getMainLooper()));

    public a(Context context) {
        this.b = context;
        this.f20530c = new m(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f20531d = scheduledThreadPoolExecutor;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    public final q a(Bundle bundle) {
        String string;
        int iB;
        Context context;
        synchronized (a.class) {
            int i2 = f20526h;
            f20526h = i2 + 1;
            string = Integer.toString(i2);
        }
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        synchronized (this.f20529a) {
            this.f20529a.put(string, iVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f20530c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context2 = this.b;
        synchronized (a.class) {
            try {
                if (f20527i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f20527i = PendingIntent.getBroadcast(context2, 0, intent2, zza.zza);
                }
                intent.putExtra(Constants.APP_DIR, f20527i);
            } catch (Throwable th) {
                throw th;
            }
        }
        intent.putExtra("kid", "|ID|" + string + CLConstants.SALT_DELIMETER);
        if (Log.isLoggable("Rpc", 3)) {
            LogInstrumentation.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f20532e);
        if (this.f20533f == null && this.f20534g == null) {
            iB = this.f20530c.b();
            context = this.b;
            if (iB == 2) {
                context.sendBroadcast(intent);
            } else {
                context.startService(intent);
            }
        } else {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f20533f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f20534g.a(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    LogInstrumentation.d("Rpc", "Messenger failed, fallback to startService");
                }
                iB = this.f20530c.b();
                context = this.b;
                if (iB == 2) {
                    context.sendBroadcast(intent);
                } else {
                    context.startService(intent);
                }
            }
        }
        iVar.f21802a.b(f.f20539c, new org.jose4j.jwa.e(11, this, string, this.f20531d.schedule(new y(iVar, 22), 30L, TimeUnit.SECONDS)));
        return iVar.f21802a;
    }

    public final void b(Bundle bundle, String str) {
        synchronized (this.f20529a) {
            try {
                com.google.android.gms.tasks.i iVar = (com.google.android.gms.tasks.i) this.f20529a.remove(str);
                if (iVar != null) {
                    iVar.b(bundle);
                    return;
                }
                LogInstrumentation.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
