package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class AdvertisingIdClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.common.a f20044a;
    public zzf b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20046d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f20047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f20048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20049g;

    public static final class Info {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20050a;
        public final boolean b;

        public Info(String str, boolean z) {
            this.f20050a = str;
            this.b = z;
        }

        public String getId() {
            return this.f20050a;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.b;
        }

        public final String toString() {
            String str = this.f20050a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(this.b);
            return sb.toString();
        }
    }

    public AdvertisingIdClient(Context context, long j2, boolean z) {
        Context applicationContext;
        c0.i(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f20048f = context;
        this.f20045c = false;
        this.f20049g = j2;
    }

    public static void c(Info info, long j2, Throwable th) {
        if (Math.random() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            HashMap mapP = androidx.compose.ui.unit.a.p("app_context", "1");
            if (info != null) {
                mapP.put("limit_ad_tracking", true != info.isLimitAdTrackingEnabled() ? "0" : "1");
                String id = info.getId();
                if (id != null) {
                    mapP.put("ad_id_size", Integer.toString(id.length()));
                }
            }
            if (th != null) {
                mapP.put("error", th.getClass().getName());
            }
            mapP.put("tag", "AdvertisingIdClient");
            mapP.put("time_spent", Long.toString(j2));
            new a(mapP).start();
        }
    }

    @NonNull
    public static Info getAdvertisingIdInfo(@NonNull Context context) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, true);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            advertisingIdClient.b(false);
            Info infoD = advertisingIdClient.d();
            c(infoD, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            advertisingIdClient.a();
            return infoD;
        } catch (Throwable th) {
            try {
                c(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                advertisingIdClient.a();
                throw th2;
            }
        }
    }

    public final void a() {
        c0.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f20048f == null || this.f20044a == null) {
                    return;
                }
                try {
                    if (this.f20045c) {
                        com.google.android.gms.common.stats.a.b().c(this.f20048f, this.f20044a);
                    }
                } catch (Throwable th) {
                    LogInstrumentation.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f20045c = false;
                this.b = null;
                this.f20044a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(boolean z) {
        c0.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f20045c) {
                    a();
                }
                Context context = this.f20048f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iC = d.b.c(context, 12451000);
                    if (iC != 0 && iC != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    com.google.android.gms.common.a aVar = new com.google.android.gms.common.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!com.google.android.gms.common.stats.a.b().a(context, intent, aVar, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f20044a = aVar;
                        try {
                            this.b = zze.zza(aVar.a());
                            this.f20045c = true;
                            if (z) {
                                e();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final Info d() {
        Info info;
        c0.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f20045c) {
                    synchronized (this.f20046d) {
                        b bVar = this.f20047e;
                        if (bVar == null || !bVar.f20054d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        b(false);
                        if (!this.f20045c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e2) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e2);
                    }
                }
                c0.i(this.f20044a);
                c0.i(this.b);
                try {
                    info = new Info(this.b.zzc(), this.b.zze(true));
                } catch (RemoteException e3) {
                    LogInstrumentation.i("AdvertisingIdClient", "GMS remote exception ", e3);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e();
        return info;
    }

    public final void e() {
        synchronized (this.f20046d) {
            b bVar = this.f20047e;
            if (bVar != null) {
                bVar.f20053c.countDown();
                try {
                    this.f20047e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j2 = this.f20049g;
            if (j2 > 0) {
                this.f20047e = new b(this, j2);
            }
        }
    }

    public final void finalize() throws Throwable {
        a();
        super.finalize();
    }
}
