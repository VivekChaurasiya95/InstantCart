package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.impl.l;
import androidx.work.impl.model.k;
import androidx.work.impl.model.m;
import androidx.work.impl.model.z;
import androidx.work.impl.q;
import androidx.work.r;
import defpackage.w;
import in.swiggy.android.utils.c0;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements androidx.work.impl.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f12486e = r.g("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f12487a;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f12488c = new l(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f12489d;

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        defpackage.e.f(w.D("Cannot invoke ", str, " on a background thread"));
    }

    public static k b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.a
    public final void c(k kVar, boolean z) {
        a("onExecuted");
        r.e().a(f12486e, kVar.f12632a + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.b.remove(kVar);
        this.f12488c.e(kVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            q qVarE = q.e(getApplicationContext());
            this.f12487a = qVarE;
            androidx.work.impl.e eVar = qVarE.f12704f;
            this.f12489d = new m(eVar, qVarE.f12702d);
            eVar.a(this);
        } catch (IllegalStateException e2) {
            if (Application.class.equals(getApplication().getClass())) {
                r.e().h(f12486e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
            } else {
                kotlinx.io.a.l("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        q qVar = this.f12487a;
        if (qVar != null) {
            qVar.f12704f.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        q qVar = this.f12487a;
        String str = f12486e;
        if (qVar == null) {
            r.e().a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        k kVarB = b(jobParameters);
        if (kVarB == null) {
            r.e().c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap map = this.b;
        if (map.containsKey(kVarB)) {
            r.e().a(str, "Job is already being executed by SystemJobService: " + kVarB);
            return false;
        }
        r.e().a(str, "onStartJob for " + kVarB);
        map.put(kVarB, jobParameters);
        z zVar = new z((byte) 0, 9);
        if (jobParameters.getTriggeredContentUris() != null) {
            zVar.f12685c = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            zVar.b = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            zVar.f12686d = c0.f(jobParameters);
        }
        this.f12489d.n(this.f12488c.g(kVarB), zVar);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        a("onStopJob");
        if (this.f12487a == null) {
            r.e().a(f12486e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        k kVarB = b(jobParameters);
        if (kVarB == null) {
            r.e().c(f12486e, "WorkSpec id not found!");
            return false;
        }
        r.e().a(f12486e, "onStopJob for " + kVarB);
        this.b.remove(kVarB);
        androidx.work.impl.k kVarE = this.f12488c.e(kVarB);
        if (kVarE != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? e.a(jobParameters) : -512;
            m mVar = this.f12489d;
            mVar.getClass();
            mVar.o(kVarE, iA);
        }
        androidx.work.impl.e eVar = this.f12487a.f12704f;
        String str = kVarB.f12632a;
        synchronized (eVar.f12587k) {
            zContains = eVar.f12585i.contains(str);
        }
        return !zContains;
    }
}
