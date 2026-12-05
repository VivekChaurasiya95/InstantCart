package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.b;
import com.google.android.gms.common.util.c;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.dynamite.e;
import com.google.android.gms.measurement.api.a;
import com.google.android.gms.measurement.internal.t1;
import com.google.android.gms.measurement.internal.u1;
import com.google.android.gms.measurement.internal.w1;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.payload.PayloadController;
import in.swiggy.android.mndutils.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class zzdv {
    private static volatile zzdv zzb;
    protected final b zza;
    private final String zzc;
    private final ExecutorService zzd;
    private final a zze;
    private final List<Pair<w1, zzd>> zzf;
    private int zzg;
    private boolean zzh;
    private String zzi;
    private volatile zzdk zzj;

    public class zzc implements Application.ActivityLifecycleCallbacks {
        public zzc() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            zzdv.this.zza(new zzfg(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            zzdv.this.zza(new zzfl(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            zzdv.this.zza(new zzfh(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            zzdv.this.zza(new zzfi(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            zzdi zzdiVar = new zzdi();
            zzdv.this.zza(new zzfj(this, activity, zzdiVar));
            Bundle bundleZza = zzdiVar.zza(50L);
            if (bundleZza != null) {
                bundle.putAll(bundleZza);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            zzdv.this.zza(new zzff(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            zzdv.this.zza(new zzfk(this, activity));
        }
    }

    private zzdv(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !zzc(str2, str3)) {
            this.zzc = "FA";
        } else {
            this.zzc = str;
        }
        this.zza = c.f20892a;
        this.zzd = zzcz.zza().zza(new zzeh(this), 1);
        this.zze = new a(this);
        this.zzf = new ArrayList();
        if (zzb(context) && !zzk()) {
            this.zzi = null;
            this.zzh = true;
            LogInstrumentation.w(this.zzc, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
            return;
        }
        if (zzc(str2, str3)) {
            this.zzi = str2;
        } else {
            this.zzi = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    LogInstrumentation.w(this.zzc, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                LogInstrumentation.v(this.zzc, "Deferring to Google Analytics for Firebase for event data collection. https://firebase.google.com/docs/analytics");
            }
        }
        zza(new zzdy(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            LogInstrumentation.w(this.zzc, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new zzc());
        }
    }

    private final boolean zzk() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, getClass().getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final void zza(w1 w1Var) {
        c0.i(w1Var);
        synchronized (this.zzf) {
            for (int i2 = 0; i2 < this.zzf.size(); i2++) {
                try {
                    if (w1Var.equals(this.zzf.get(i2).first)) {
                        LogInstrumentation.w(this.zzc, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzd zzdVar = new zzd(w1Var);
            this.zzf.add(new Pair<>(w1Var, zzdVar));
            if (this.zzj != null) {
                try {
                    this.zzj.registerOnMeasurementEventListener(zzdVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    LogInstrumentation.w(this.zzc, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            zza(new zzfb(this, zzdVar));
        }
    }

    public final void zzb(w1 w1Var) {
        Pair<w1, zzd> pair;
        c0.i(w1Var);
        synchronized (this.zzf) {
            int i2 = 0;
            while (true) {
                try {
                    if (i2 >= this.zzf.size()) {
                        pair = null;
                        break;
                    } else {
                        if (w1Var.equals(this.zzf.get(i2).first)) {
                            pair = this.zzf.get(i2);
                            break;
                        }
                        i2++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair == null) {
                LogInstrumentation.w(this.zzc, "OnEventListener had not been registered.");
                return;
            }
            this.zzf.remove(pair);
            zzd zzdVar = (zzd) pair.second;
            if (this.zzj != null) {
                try {
                    this.zzj.unregisterOnMeasurementEventListener(zzdVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    LogInstrumentation.w(this.zzc, "Failed to unregister event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            zza(new zzfe(this, zzdVar));
        }
    }

    public final Long zzc() {
        zzdi zzdiVar = new zzdi();
        zza(new zzey(this, zzdiVar));
        return zzdiVar.zzb(PayloadController.PAYLOAD_REQUEUE_PERIOD_MS);
    }

    public final void zzd(Bundle bundle) {
        zza(new zzez(this, bundle));
    }

    public final String zze() {
        zzdi zzdiVar = new zzdi();
        zza(new zzev(this, zzdiVar));
        return zzdiVar.zzc(PayloadController.PAYLOAD_REQUEUE_PERIOD_MS);
    }

    public final String zzf() {
        zzdi zzdiVar = new zzdi();
        zza(new zzeo(this, zzdiVar));
        return zzdiVar.zzc(50L);
    }

    public final String zzg() {
        zzdi zzdiVar = new zzdi();
        zza(new zzep(this, zzdiVar));
        return zzdiVar.zzc(500L);
    }

    public final String zzh() {
        zzdi zzdiVar = new zzdi();
        zza(new zzeq(this, zzdiVar));
        return zzdiVar.zzc(500L);
    }

    public final String zzi() {
        zzdi zzdiVar = new zzdi();
        zza(new zzel(this, zzdiVar));
        return zzdiVar.zzc(500L);
    }

    public final void zzj() {
        zza(new zzei(this));
    }

    public static class zzd extends zzdp {
        private final w1 zza;

        public zzd(w1 w1Var) {
            this.zza = w1Var;
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final int zza() {
            return System.identityHashCode(this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final void zza(String str, String str2, Bundle bundle, long j2) {
            this.zza.onEvent(str, str2, bundle, j2);
        }
    }

    public final String zzd() {
        return this.zzi;
    }

    public final void zzd(String str) {
        zza(new zzeb(this, str));
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class zza extends zzdp {
        private final t1 zza;

        public zza(t1 t1Var) {
            this.zza = t1Var;
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final void zza(String str, String str2, Bundle bundle, long j2) {
            ((n) this.zza).x(str, str2, bundle, j2);
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final int zza() {
            return System.identityHashCode(this.zza);
        }
    }

    public final void zzc(String str) {
        zza(new zzem(this, str));
    }

    public final void zzc(Bundle bundle) {
        zza(new zzef(this, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzc(String str, String str2) {
        return (str2 == null || str == null || zzk()) ? false : true;
    }

    public abstract class zzb implements Runnable {
        final long zza;
        final long zzb;
        private final boolean zzc;

        public zzb(boolean z) {
            ((c) zzdv.this.zza).getClass();
            this.zza = System.currentTimeMillis();
            ((c) zzdv.this.zza).getClass();
            this.zzb = SystemClock.elapsedRealtime();
            this.zzc = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zzdv.this.zzh) {
                zzb();
                return;
            }
            try {
                zza();
            } catch (Exception e2) {
                zzdv.this.zza(e2, false, this.zzc);
                zzb();
            }
        }

        public abstract void zza() throws RemoteException;

        public void zzb() {
        }

        public zzb(zzdv zzdvVar) {
            this(true);
        }
    }

    public final int zza(String str) {
        zzdi zzdiVar = new zzdi();
        zza(new zzew(this, str, zzdiVar));
        Integer num = (Integer) zzdi.zza(zzdiVar.zza(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final a zzb() {
        return this.zze;
    }

    public final void zzb(String str) {
        zza(new zzej(this, str));
    }

    public final long zza() {
        zzdi zzdiVar = new zzdi();
        zza(new zzen(this, zzdiVar));
        Long lZzb = zzdiVar.zzb(500L);
        if (lZzb == null) {
            long jNanoTime = System.nanoTime();
            ((c) this.zza).getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i2 = this.zzg + 1;
            this.zzg = i2;
            return jNextLong + ((long) i2);
        }
        return lZzb.longValue();
    }

    public final void zzb(String str, String str2, Bundle bundle) {
        zza(str, str2, bundle, true, true, null);
    }

    public final void zzb(Bundle bundle) {
        zza(new zzeg(this, bundle));
    }

    public final void zzb(String str, String str2) {
        zza((String) null, str, (Object) str2, false);
    }

    private static boolean zzb(Context context) {
        try {
            String strA = u1.a(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strA)) {
                strA = u1.a(context);
            }
            int identifier = resources.getIdentifier("google_app_id", "string", strA);
            String string = null;
            if (identifier != 0) {
                try {
                    string = resources.getString(identifier);
                } catch (Resources.NotFoundException unused) {
                }
            }
            return string != null;
        } catch (IllegalStateException unused2) {
        }
    }

    public final Bundle zza(Bundle bundle, boolean z) {
        zzdi zzdiVar = new zzdi();
        zza(new zzet(this, bundle, zzdiVar));
        if (z) {
            return zzdiVar.zza(5000L);
        }
        return null;
    }

    public final zzdk zza(Context context, boolean z) {
        try {
            return zzdj.asInterface(e.c(context, e.f20925d, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule$LoadingException e2) {
            zza((Exception) e2, true, false);
            return null;
        }
    }

    public static zzdv zza(@NonNull Context context) {
        return zza(context, (String) null, (String) null, (String) null, (Bundle) null);
    }

    public static zzdv zza(Context context, String str, String str2, String str3, Bundle bundle) {
        c0.i(context);
        if (zzb == null) {
            synchronized (zzdv.class) {
                try {
                    if (zzb == null) {
                        zzb = new zzdv(context, str, str2, str3, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzb;
    }

    public final Object zza(int i2) {
        zzdi zzdiVar = new zzdi();
        zza(new zzex(this, zzdiVar, i2));
        return zzdi.zza(zzdiVar.zza(15000L), Object.class);
    }

    public final List<Bundle> zza(String str, String str2) {
        zzdi zzdiVar = new zzdi();
        zza(new zzec(this, str, str2, zzdiVar));
        List<Bundle> list = (List) zzdi.zza(zzdiVar.zza(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map<String, Object> zza(String str, String str2, boolean z) {
        zzdi zzdiVar = new zzdi();
        zza(new zzes(this, str, str2, z, zzdiVar));
        Bundle bundleZza = zzdiVar.zza(5000L);
        if (bundleZza != null && bundleZza.size() != 0) {
            HashMap map = new HashMap(bundleZza.size());
            for (String str3 : bundleZza.keySet()) {
                Object obj = bundleZza.get(str3);
                if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                    map.put(str3, obj);
                }
            }
            return map;
        }
        return Collections.EMPTY_MAP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Exception exc, boolean z, boolean z2) {
        zzdv zzdvVar;
        Exception exc2;
        this.zzh |= z;
        if (z) {
            LogInstrumentation.w(this.zzc, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            zzdvVar = this;
            exc2 = exc;
            zzdvVar.zza(5, "Error with data collection. Data lost.", exc2, (Object) null, (Object) null);
        } else {
            zzdvVar = this;
            exc2 = exc;
        }
        LogInstrumentation.w(zzdvVar.zzc, "Error with data collection. Data lost.", exc2);
    }

    public final void zza(String str, String str2, Bundle bundle) {
        zza(new zzdz(this, str, str2, bundle));
    }

    public final void zza(@NonNull String str, Bundle bundle) {
        zza(null, str, bundle, false, true, null);
    }

    public final void zza(String str, String str2, Bundle bundle, long j2) {
        zza(str, str2, bundle, true, false, Long.valueOf(j2));
    }

    private final void zza(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l2) {
        zza(new zzfd(this, l2, str, str2, bundle, z, z2));
    }

    public final void zza(int i2, String str, Object obj, Object obj2, Object obj3) {
        zza(new zzer(this, false, 5, str, obj, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzb zzbVar) {
        this.zzd.execute(zzbVar);
    }

    public final void zza(Bundle bundle) {
        zza(new zzea(this, bundle));
    }

    public final void zza(Activity activity, String str, String str2) {
        zza(new zzee(this, activity, str, str2));
    }

    public final void zza(boolean z) {
        zza(new zzfa(this, z));
    }

    public final void zza(t1 t1Var) {
        zza zzaVar = new zza(t1Var);
        if (this.zzj != null) {
            try {
                this.zzj.setEventInterceptor(zzaVar);
                return;
            } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                LogInstrumentation.w(this.zzc, "Failed to set event interceptor on calling thread. Trying again on the dynamite thread.");
            }
        }
        zza(new zzeu(this, zzaVar));
    }

    public final void zza(Boolean bool) {
        zza(new zzed(this, bool));
    }

    public final void zza(long j2) {
        zza(new zzek(this, j2));
    }

    public final void zza(Intent intent) {
        zza(new zzfc(this, intent));
    }

    public final void zza(String str, String str2, Object obj, boolean z) {
        zza(new zzdx(this, str, str2, obj, z));
    }
}
