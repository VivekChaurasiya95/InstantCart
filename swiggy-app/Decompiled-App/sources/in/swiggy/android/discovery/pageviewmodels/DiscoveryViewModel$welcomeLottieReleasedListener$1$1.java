package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$welcomeLottieReleasedListener$1$1", f = "DiscoveryViewModel.kt", l = {921}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryViewModel$welcomeLottieReleasedListener$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42113a;
    public final /* synthetic */ k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryViewModel$welcomeLottieReleasedListener$1$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryViewModel$welcomeLottieReleasedListener$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryViewModel$welcomeLottieReleasedListener$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        in.swiggy.android.feature.header.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42113a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.feature.header.e eVarA4 = this.b.A4();
            this.f42113a = 1;
            in.swiggy.android.feature.header.d dVar = eVarA4.f48918a;
            if (dVar.f48914j != BusinessLine.Dineout || dVar.f48909e || dVar.f48910f || dVar.f48911g || (aVar = (in.swiggy.android.feature.header.a) dVar.f48915k.get(dVar.f48914j)) == null) {
                objJ = Unit.f87273a;
            } else if (aVar.b == null || !dVar.f48912h) {
                in.swiggy.android.tejas.feature.header.model.d dVar2 = dVar.c() ? null : aVar.f48902a;
                if ((dVar2 != null ? dVar2.e() : null) == null || dVar.f48913i || (objJ = dVar.j(dVar.f48914j, false, this)) != coroutineSingletons) {
                    objJ = Unit.f87273a;
                }
            } else {
                objJ = dVar.h(this);
                if (objJ != coroutineSingletons) {
                    objJ = Unit.f87273a;
                }
            }
            if (objJ != coroutineSingletons) {
                objJ = Unit.f87273a;
            }
            if (objJ == coroutineSingletons) {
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
