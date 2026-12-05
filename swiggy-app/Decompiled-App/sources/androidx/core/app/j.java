package androidx.core.app;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JobIntentService f9626a;

    public j(JobIntentService jobIntentService) {
        this.f9626a = jobIntentService;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        while (true) {
            JobIntentService jobIntentService = this.f9626a;
            n nVarDequeueWork = jobIntentService.dequeueWork();
            if (nVarDequeueWork == null) {
                return null;
            }
            jobIntentService.onHandleWork(nVarDequeueWork.getIntent());
            nVarDequeueWork.a();
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.f9626a.processorFinished();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f9626a.processorFinished();
    }
}
