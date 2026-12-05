package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import androidx.camera.core.b0;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.parcelable.ParcelableResult;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/multiprocess/RemoteListenableDelegatingWorker;", "Landroidx/work/q;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-multiprocess_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RemoteListenableDelegatingWorker extends androidx.work.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f12844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WorkerParameters f12845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f12846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ComponentName f12847h;

    /* JADX INFO: renamed from: androidx.work.multiprocess.RemoteListenableDelegatingWorker$startWork$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.work.multiprocess.RemoteListenableDelegatingWorker$startWork$1", f = "RemoteListenableDelegatingWorker.kt", l = {76}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {1, 8, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super androidx.work.p>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12848a;

        public AnonymousClass1(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return RemoteListenableDelegatingWorker.this.new AnonymousClass1(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f12848a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                String strB = RemoteListenableDelegatingWorker.this.getInputData().b("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
                String strB2 = RemoteListenableDelegatingWorker.this.getInputData().b("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
                String strB3 = RemoteListenableDelegatingWorker.this.getInputData().b("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
                if (strB == null) {
                    com.google.gson.internal.c.t("Need to specify a package name for the Remote Service.");
                    return null;
                }
                if (strB2 == null) {
                    com.google.gson.internal.c.t("Need to specify a class name for the Remote Service.");
                    return null;
                }
                if (strB3 == null) {
                    com.google.gson.internal.c.t("Need to specify a class name for the RemoteListenableWorker to delegate to.");
                    return null;
                }
                RemoteListenableDelegatingWorker.this.f12847h = new ComponentName(strB, strB2);
                RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = RemoteListenableDelegatingWorker.this;
                j jVar = remoteListenableDelegatingWorker.f12846g;
                ComponentName componentName = remoteListenableDelegatingWorker.f12847h;
                componentName.getClass();
                androidx.concurrent.futures.p pVarA = jVar.a(componentName, new androidx.camera.camera2.interop.d(11, strB3, RemoteListenableDelegatingWorker.this));
                RemoteListenableDelegatingWorker remoteListenableDelegatingWorker2 = RemoteListenableDelegatingWorker.this;
                this.f12848a = 1;
                obj = androidx.work.impl.d0.a(pVarA, remoteListenableDelegatingWorker2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            Object objI0 = com.facebook.appevents.cloudbridge.c.i0((byte[]) obj, ParcelableResult.CREATOR);
            objI0.getClass();
            ParcelableResult parcelableResult = (ParcelableResult) objI0;
            androidx.work.r.e().a("RemoteListenableDelegatingWorker", "Cleaning up");
            j jVar2 = RemoteListenableDelegatingWorker.this.f12846g;
            synchronized (jVar2.f12868c) {
                try {
                    i iVar = jVar2.f12869d;
                    if (iVar != null) {
                        jVar2.f12867a.unbindService(iVar);
                        jVar2.f12869d = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            androidx.work.p pVar = parcelableResult.f12877a;
            pVar.getClass();
            return pVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteListenableDelegatingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f12844e = context;
        this.f12845f = workerParameters;
        this.f12846g = new j(context, workerParameters.f12344f);
    }

    @Override // androidx.work.q
    public final void onStopped() {
        super.onStopped();
        ComponentName componentName = this.f12847h;
        if (componentName != null) {
            this.f12846g.a(componentName, new b0(this, 10));
        }
    }

    @Override // androidx.work.q
    public final com.google.common.util.concurrent.j startWork() {
        androidx.work.impl.q qVarE = androidx.work.impl.q.e(this.f12844e.getApplicationContext());
        qVarE.getClass();
        z zVar = ((androidx.work.impl.utils.taskexecutor.c) qVarE.f12702d).b;
        zVar.getClass();
        androidx.concurrent.futures.q qVar = androidx.concurrent.futures.r.f8887a;
        return androidx.concurrent.futures.r.a(zVar, true, new AnonymousClass1(null));
    }
}
