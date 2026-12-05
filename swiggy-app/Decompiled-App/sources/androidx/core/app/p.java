package androidx.core.app;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends JobServiceEngine implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobIntentService f9646a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobParameters f9647c;

    public p(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.b = new Object();
        this.f9646a = jobIntentService;
    }

    public final IBinder a() {
        return getBinder();
    }

    public final o b() {
        synchronized (this.b) {
            try {
                JobParameters jobParameters = this.f9647c;
                if (jobParameters == null) {
                    return null;
                }
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return null;
                }
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f9646a.getClassLoader());
                return new o(this, jobWorkItemDequeueWork);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f9647c = jobParameters;
        this.f9646a.ensureProcessorRunningLocked(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zDoStopCurrentWork = this.f9646a.doStopCurrentWork();
        synchronized (this.b) {
            this.f9647c = null;
        }
        return zDoStopCurrentWork;
    }
}
