package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12902a;
    public final WorkerParameters b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f12903c = new AtomicInteger(-256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12904d;

    public q(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            com.google.gson.internal.c.t("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            com.google.gson.internal.c.t("WorkerParameters is null");
            throw null;
        }
        this.f12902a = context;
        this.b = workerParameters;
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.f12902a;
    }

    @NonNull
    public Executor getBackgroundExecutor() {
        return this.b.f12344f;
    }

    public com.google.common.util.concurrent.j getForegroundInfoAsync() {
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            jVar.d(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
            jVar.f8880a = "default failing getForegroundInfoAsync";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        return mVar;
    }

    @NonNull
    public final UUID getId() {
        return this.b.f12340a;
    }

    @NonNull
    public final g getInputData() {
        return this.b.b;
    }

    public final Network getNetwork() {
        return (Network) this.b.f12342d.f12686d;
    }

    public final int getRunAttemptCount() {
        return this.b.f12343e;
    }

    public final int getStopReason() {
        return this.f12903c.get();
    }

    @NonNull
    public final Set<String> getTags() {
        return this.b.f12341c;
    }

    @NonNull
    public androidx.work.impl.utils.taskexecutor.a getTaskExecutor() {
        return this.b.f12346h;
    }

    @NonNull
    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.b.f12342d.b;
    }

    @NonNull
    public final List<Uri> getTriggeredContentUris() {
        return (List) this.b.f12342d.f12685c;
    }

    @NonNull
    public h0 getWorkerFactory() {
        return this.b.f12347i;
    }

    public final boolean isStopped() {
        return this.f12903c.get() != -256;
    }

    public final boolean isUsed() {
        return this.f12904d;
    }

    public void onStopped() {
    }

    @NonNull
    public final com.google.common.util.concurrent.j setForegroundAsync(@NonNull j jVar) {
        return this.b.f12349k.a(getApplicationContext(), getId(), jVar);
    }

    @NonNull
    public com.google.common.util.concurrent.j setProgressAsync(@NonNull g gVar) {
        androidx.work.impl.utils.t tVar = this.b.f12348j;
        getApplicationContext();
        return com.facebook.appevents.cloudbridge.c.m(((androidx.work.impl.utils.taskexecutor.c) tVar.b).f12776a, "updateProgress", new androidx.compose.foundation.gestures.h(6, tVar, getId(), gVar));
    }

    public final void setUsed() {
        this.f12904d = true;
    }

    public abstract com.google.common.util.concurrent.j startWork();

    public final void stop(int i2) {
        if (this.f12903c.compareAndSet(-256, i2)) {
            onStopped();
        }
    }
}
