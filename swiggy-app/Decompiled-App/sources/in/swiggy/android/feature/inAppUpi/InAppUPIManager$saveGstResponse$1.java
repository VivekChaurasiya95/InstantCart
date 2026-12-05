package in.swiggy.android.feature.inAppUpi;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.internal.r;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.inAppUpi.InAppUPIManager$saveGstResponse$1", f = "InAppUPIManager.kt", l = {102}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InAppUPIManager$saveGstResponse$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49187a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.inappupi.b f49188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppUPIManager$saveGstResponse$1(e eVar, in.swiggy.android.tejas.feature.inappupi.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f49188c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InAppUPIManager$saveGstResponse$1(this.b, this.f49188c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InAppUPIManager$saveGstResponse$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49187a;
        if (i2 == 0) {
            l.b(obj);
            this.f49187a = 1;
            kotlin.properties.a.f87470a.getClass();
            kotlin.properties.b bVar = new kotlin.properties.b();
            e eVar = this.b;
            in.swiggy.android.tejas.feature.inappupi.usecase.b bVar2 = eVar.f49202c;
            in.swiggy.android.tejas.feature.inappupi.b bVar3 = this.f49188c;
            Object objCollect = new n(new n(new q(bVar2.b(bVar3), new InAppUPIManager$saveGstResponseHandling$2(eVar, bVar3, null), 3), new InAppUPIManager$saveGstResponseHandling$3(eVar, bVar, null), 2), new InAppUPIManager$saveGstResponseHandling$4(3, null), 1).collect(r.f88037a, this);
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
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
