package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModelHelperKt$observeBottomBarStateForHeader$1", f = "HomeActivityViewModelHelper.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/discovery/pageskeleton/datamanager/e;", "state", "", "<anonymous>", "(Lin/swiggy/android/discovery/pageskeleton/datamanager/e;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModelHelperKt$observeBottomBarStateForHeader$1 extends SuspendLambda implements Function2<in.swiggy.android.discovery.pageskeleton.datamanager.e, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57809a;
    public final /* synthetic */ w b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModelHelperKt$observeBottomBarStateForHeader$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityViewModelHelperKt$observeBottomBarStateForHeader$1 homeActivityViewModelHelperKt$observeBottomBarStateForHeader$1 = new HomeActivityViewModelHelperKt$observeBottomBarStateForHeader$1(this.b, dVar);
        homeActivityViewModelHelperKt$observeBottomBarStateForHeader$1.f57809a = obj;
        return homeActivityViewModelHelperKt$observeBottomBarStateForHeader$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModelHelperKt$observeBottomBarStateForHeader$1) create((in.swiggy.android.discovery.pageskeleton.datamanager.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.discovery.pageskeleton.datamanager.e eVar = (in.swiggy.android.discovery.pageskeleton.datamanager.e) this.f57809a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (eVar instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c) {
            this.b.Q4().a();
        }
        return Unit.f87273a;
    }
}
