package in.swiggy.android.perfkit.startup.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.Process;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfkit.startup.internal.AppStartMeasureLifeCycleCallBacks$onAppLaunch$1", f = "AppStartMeasureLifeCycleCallBacks.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppStartMeasureLifeCycleCallBacks$onAppLaunch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f62050a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f62053e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppStartMeasureLifeCycleCallBacks$onAppLaunch$1(Activity activity, b bVar, String str, String str2, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62050a = activity;
        this.b = bVar;
        this.f62051c = str;
        this.f62052d = str2;
        this.f62053e = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppStartMeasureLifeCycleCallBacks$onAppLaunch$1(this.f62050a, this.b, this.f62051c, this.f62052d, this.f62053e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppStartMeasureLifeCycleCallBacks$onAppLaunch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Activity activity = this.f62050a;
        b bVar = this.b;
        String str = this.f62051c;
        String str2 = this.f62052d;
        long j2 = this.f62053e;
        try {
            Object systemService = activity.getSystemService("activity");
            systemService.getClass();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = null;
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 : runningAppProcesses) {
                    if (runningAppProcessInfo2.pid == Process.myPid()) {
                        runningAppProcessInfo = runningAppProcessInfo2;
                    }
                }
            }
            Long l2 = m.p;
            if (l2 != null && j2 > l2.longValue()) {
                b.b(bVar, str, runningAppProcessInfo, str2);
            } else if (runningAppProcessInfo != null && runningAppProcessInfo.importance == 100) {
                b.a(bVar);
            }
        } catch (Throwable th) {
            in.swiggy.android.perfkit.logging.a aVar = new in.swiggy.android.perfkit.logging.a("common", "guarded_operation_failed", PerfkitLogLevel.ERROR, "A guarded PerfKit operation failed", null, th, 16);
            in.swiggy.android.perfkit.utils.b bVar2 = com.facebook.appevents.c.f15951c;
            if (bVar2 != null) {
                bVar2.a(aVar);
            }
        }
        return Unit.f87273a;
    }
}
