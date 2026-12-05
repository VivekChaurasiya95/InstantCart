package androidx.core.app;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobWorkItem f9645a;
    public final /* synthetic */ p b;

    public o(p pVar, JobWorkItem jobWorkItem) {
        this.b = pVar;
        this.f9645a = jobWorkItem;
    }

    @Override // androidx.core.app.n
    public final void a() {
        synchronized (this.b.b) {
            try {
                JobParameters jobParameters = this.b.f9647c;
                if (jobParameters != null) {
                    jobParameters.completeWork(this.f9645a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.core.app.n
    public final Intent getIntent() {
        return this.f9645a.getIntent();
    }
}
