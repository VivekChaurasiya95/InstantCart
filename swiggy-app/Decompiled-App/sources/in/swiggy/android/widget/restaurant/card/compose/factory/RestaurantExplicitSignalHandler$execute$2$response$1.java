package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.factory.RestaurantExplicitSignalHandler$execute$2$response$1", f = "RestaurantExplicitSignalHandler.kt", l = {175}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class RestaurantExplicitSignalHandler$execute$2$response$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76842a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.menu.explicitsignals.d f76843c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantExplicitSignalHandler$execute$2$response$1(r rVar, in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = rVar;
        this.f76843c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantExplicitSignalHandler$execute$2$response$1(this.b, this.f76843c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantExplicitSignalHandler$execute$2$response$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76842a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.b.f76911e.f76863e;
        iVar.getClass();
        in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar = this.f76843c;
        dVar.getClass();
        kotlinx.coroutines.flow.n nVarA = iVar.b.a(dVar);
        this.f76842a = 1;
        Object objM = kotlinx.coroutines.flow.i.m(nVarA, this);
        return objM == coroutineSingletons ? coroutineSingletons : objM;
    }
}
