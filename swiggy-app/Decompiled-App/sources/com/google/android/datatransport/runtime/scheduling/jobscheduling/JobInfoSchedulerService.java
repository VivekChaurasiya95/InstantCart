package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.work.impl.model.z;
import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f16784a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i2 = jobParameters.getExtras().getInt(HexAttribute.HEX_ATTR_THREAD_PRI);
        int i3 = jobParameters.getExtras().getInt("attemptNumber");
        r.b(getApplicationContext());
        z zVarA = j.a();
        zVarA.N(string);
        zVarA.S(com.google.android.datatransport.runtime.util.a.valueOf(i2));
        if (string2 != null) {
            zVarA.f12685c = Base64.decode(string2, 0);
        }
        t tVar = r.a().f16770d;
        ((Executor) tVar.f16684e).execute(new f(tVar, zVarA.e(), i3, new androidx.activity.d(12, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
