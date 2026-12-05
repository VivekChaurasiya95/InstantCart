package in.swiggy.android;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.CommonAppApplication$onBecameForeground$1", f = "CommonAppApplication.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CommonAppApplication$onBecameForeground$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonAppApplication f29235a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAppApplication$onBecameForeground$1(CommonAppApplication commonAppApplication, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29235a = commonAppApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CommonAppApplication$onBecameForeground$1(this.f29235a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommonAppApplication$onBecameForeground$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommonAppApplication commonAppApplication = this.f29235a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        try {
            commonAppApplication.r();
            dagger.a aVar = commonAppApplication.n;
            if (aVar != null) {
                ((in.swiggy.android.imCart.y) aVar.get()).B();
                return Unit.f87273a;
            }
            Intrinsics.l("instamartCart");
            throw null;
        } catch (Exception e2) {
            String str = CommonAppApplication.c0;
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", e2);
        }
    }
}
