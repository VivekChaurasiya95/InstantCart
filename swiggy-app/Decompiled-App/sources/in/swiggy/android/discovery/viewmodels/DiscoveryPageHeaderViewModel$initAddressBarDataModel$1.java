package in.swiggy.android.discovery.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.viewmodels.DiscoveryPageHeaderViewModel$initAddressBarDataModel$1", f = "DiscoveryPageHeaderViewModel.kt", l = {1120}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryPageHeaderViewModel$initAddressBarDataModel$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43237a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.addressSelector.datamodel.a f43238c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryPageHeaderViewModel$initAddressBarDataModel$1(i iVar, in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f43238c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryPageHeaderViewModel$initAddressBarDataModel$1(this.b, this.f43238c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryPageHeaderViewModel$initAddressBarDataModel$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f43237a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            q0 q0Var = this.b.o0;
            in.swiggy.dls.componentkit.addressSelector.datamodel.n nVar = this.f43238c.f79938d;
            this.f43237a = 1;
            q0Var.getClass();
            q0Var.l(null, nVar);
            if (Unit.f87273a == coroutineSingletons) {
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
