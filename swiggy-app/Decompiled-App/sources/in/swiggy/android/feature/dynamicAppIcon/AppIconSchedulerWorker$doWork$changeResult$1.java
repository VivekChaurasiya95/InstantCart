package in.swiggy.android.feature.dynamicAppIcon;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dynamicAppIcon.AppIconSchedulerWorker$doWork$changeResult$1", f = "AppIconSchedulerWorker.kt", l = {194}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/feature/dynamicAppIcon/k;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/feature/dynamicAppIcon/k;"}, k = 3, mv = {2, 2, 0})
final class AppIconSchedulerWorker$doWork$changeResult$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super k>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48614a;
    public final /* synthetic */ AppIconSchedulerWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f48615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f48616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconSchedulerWorker$doWork$changeResult$1(AppIconSchedulerWorker appIconSchedulerWorker, String str, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = appIconSchedulerWorker;
        this.f48615c = str;
        this.f48616d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppIconSchedulerWorker$doWork$changeResult$1(this.b, this.f48615c, this.f48616d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconSchedulerWorker$doWork$changeResult$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48614a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        d dVar = this.b.f48611h;
        this.f48614a = 1;
        Object objK = dVar.k(this.f48615c, this.f48616d, this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}
