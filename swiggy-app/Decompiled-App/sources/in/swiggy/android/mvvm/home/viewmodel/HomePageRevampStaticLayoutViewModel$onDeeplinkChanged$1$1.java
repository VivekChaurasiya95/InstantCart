package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomePageRevampStaticLayoutViewModel$onDeeplinkChanged$1$1", f = "HomePageRevampStaticLayoutViewModel.kt", l = {564}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomePageRevampStaticLayoutViewModel$onDeeplinkChanged$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57813a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f57814c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomePageRevampStaticLayoutViewModel$onDeeplinkChanged$1$1(c0 c0Var, BusinessLine businessLine, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f57814c = businessLine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomePageRevampStaticLayoutViewModel$onDeeplinkChanged$1$1(this.b, this.f57814c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomePageRevampStaticLayoutViewModel$onDeeplinkChanged$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57813a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.feature.header.e eVar = this.b.f57827k;
            this.f57813a = 1;
            if (eVar.b() || (objE = eVar.f48918a.e(this.f57814c, this)) != coroutineSingletons) {
                objE = Unit.f87273a;
            }
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
