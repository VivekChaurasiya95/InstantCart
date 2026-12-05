package in.swiggy.android.discovery.pageviewmodels;

import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.mndutils.navigation.m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1", f = "DiscoveryViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42082a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f42083c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42083c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1 discoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1 = new DiscoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1(this.f42083c, dVar);
        discoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1.b = obj;
        return discoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42082a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f42082a = 1;
            if (kotlinx.coroutines.n.l(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        final k kVar = this.f42083c;
        final e eVar = new e(kVar, 11);
        kVar.F3.setValue(new in.swiggy.android.commons.utils.l(new m0(new Function1() { // from class: in.swiggy.android.discovery.pageviewmodels.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                e eVar2 = eVar;
                if (zBooleanValue) {
                    eVar2.invoke(Boolean.FALSE);
                } else {
                    kVar.y3.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.h(new t(eVar2, 14))));
                }
                return Unit.f87273a;
            }
        })));
        return Unit.f87273a;
    }
}
