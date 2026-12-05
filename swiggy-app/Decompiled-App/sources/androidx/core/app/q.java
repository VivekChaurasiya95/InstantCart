package androidx.core.app;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JobInfo f9650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JobScheduler f9651e;

    public q(Context context, ComponentName componentName, int i2) {
        super(componentName);
        b(i2);
        this.f9650d = new JobInfo.Builder(i2, componentName).setOverrideDeadline(0L).build();
        this.f9651e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    @Override // androidx.core.app.r
    public final void a(Intent intent) {
        this.f9651e.enqueue(this.f9650d, new JobWorkItem(intent));
    }
}
