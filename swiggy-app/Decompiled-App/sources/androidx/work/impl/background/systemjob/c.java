package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.compose.ui.graphics.layer.m;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.r;
import androidx.work.s;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f12492d = r.g("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f12493a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12494c;

    public c(Context context, s sVar, boolean z) {
        this.b = sVar;
        this.f12493a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f12494c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JobInfo a(androidx.work.impl.model.s sVar, int i2) {
        int i3;
        String str;
        androidx.work.e eVar = sVar.f12662j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", sVar.f12654a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", sVar.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", sVar.d());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i2, this.f12493a).setRequiresCharging(eVar.f12379c);
        boolean z = eVar.f12380d;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z).setExtras(persistableBundle);
        NetworkRequest networkRequestA = eVar.a();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 28 || networkRequestA == null) {
            NetworkType networkType = eVar.f12378a;
            if (i4 < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
                int i5 = b.f12491a[networkType.ordinal()];
                if (i5 != 1) {
                    i3 = 2;
                    if (i5 == 2) {
                        i3 = 1;
                    } else if (i5 != 3) {
                        i3 = 4;
                        if (i5 == 4) {
                            i3 = 3;
                        } else if (i5 != 5 || i4 < 26) {
                            r.e().a(f12492d, "API version too low. Cannot convert network type value " + networkType);
                            i3 = 1;
                        }
                    }
                } else {
                    i3 = 0;
                }
                extras.setRequiredNetworkType(i3);
            } else {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            m.m(extras, networkRequestA);
        }
        if (!z) {
            extras.setBackoffCriteria(sVar.f12665m, sVar.f12664l == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jA = sVar.a();
        this.b.getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i4 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!sVar.q && this.f12494c) {
            extras.setImportantWhileForeground(true);
        }
        if (eVar.b()) {
            for (androidx.work.d dVar : eVar.f12385i) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(dVar.a(), dVar.b() ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(eVar.f12383g);
            extras.setTriggerContentMaxDelay(eVar.f12384h);
        }
        extras.setPersisted(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            extras.setRequiresBatteryNotLow(eVar.f12381e);
            extras.setRequiresStorageNotLow(eVar.f12382f);
        }
        Object[] objArr = sVar.f12663k > 0;
        boolean z2 = jMax > 0;
        if (i6 >= 31 && sVar.q && objArr == false && !z2) {
            extras.setExpedited(true);
        }
        if (i6 >= 35 && (str = sVar.x) != null) {
            extras.setTraceTag(str);
        }
        return extras.build();
    }
}
