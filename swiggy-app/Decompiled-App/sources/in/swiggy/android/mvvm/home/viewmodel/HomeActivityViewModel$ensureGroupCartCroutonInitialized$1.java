package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.overlays.groupOrderCrouton.store.GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$ensureGroupCartCroutonInitialized$1", f = "HomeActivityViewModel.kt", l = {893}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$ensureGroupCartCroutonInitialized$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57710a;
    public final /* synthetic */ in.swiggy.android.feature.groupcart.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$ensureGroupCartCroutonInitialized$1(in.swiggy.android.feature.groupcart.c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$ensureGroupCartCroutonInitialized$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$ensureGroupCartCroutonInitialized$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57710a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f57710a = 1;
            in.swiggy.android.feature.groupcart.c cVar = this.b;
            in.swiggy.android.overlays.groupOrderCrouton.store.b bVar = (in.swiggy.android.overlays.groupOrderCrouton.store.b) cVar.f48858c;
            Object objCollect = kotlinx.coroutines.flow.i.n(kotlinx.coroutines.flow.i.i(new f0(new GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1(((in.swiggy.android.overlays.impl.a) bVar.f61359a).f61425c, null, bVar))), cVar.f48864i).collect(new in.swiggy.android.feature.groupcart.b(cVar, 0), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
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
