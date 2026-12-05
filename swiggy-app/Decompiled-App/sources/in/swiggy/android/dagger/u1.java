package in.swiggy.android.dagger;

import android.content.Context;
import androidx.work.WorkerParameters;
import in.swiggy.swiggylytics.core.jobs.WorkManagerUtil;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements WorkManagerUtil.Factory {
    @Override // in.swiggy.swiggylytics.core.jobs.WorkManagerUtil.WorkManagerUtilFactoryInterface
    public final WorkManagerUtil a(Context context, WorkerParameters workerParameters) {
        return new WorkManagerUtil(context, workerParameters);
    }
}
