package in.swiggy.android.feature.home;

import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.perfmetrics.startup.StartupConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeActivityViewModelExtensionsKt$saveStartUpTrackerFlag$2", f = "HomeActivityViewModelExtensions.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModelExtensionsKt$saveStartUpTrackerFlag$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f48935a;
    public final /* synthetic */ Map b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModelExtensionsKt$saveStartUpTrackerFlag$2(w wVar, Map map, d dVar) {
        super(2, dVar);
        this.f48935a = wVar;
        this.b = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new HomeActivityViewModelExtensionsKt$saveStartUpTrackerFlag$2(this.f48935a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModelExtensionsKt$saveStartUpTrackerFlag$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        StartupConfig startupConfig = (StartupConfig) this.f48935a.f57867m.get();
        Map map = this.b;
        if (map == null || (str = (String) map.get("android_startup_tracker_kill_switch_v4")) == null) {
            str = "true";
        }
        startupConfig.setValue("android_startup_tracker_kill_switch_v4", str);
        return Unit.f87273a;
    }
}
