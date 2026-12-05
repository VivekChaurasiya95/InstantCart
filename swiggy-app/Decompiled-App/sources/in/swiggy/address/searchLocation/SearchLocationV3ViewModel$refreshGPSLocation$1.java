package in.swiggy.address.searchLocation;

import com.payu.threedsui.constants.UIConstant;
import defpackage.e;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.core.dataModels.i;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.searchLocation.SearchLocationV3ViewModel$refreshGPSLocation$1", f = "SearchLocationV3ViewModel.kt", l = {850}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLocationV3ViewModel$refreshGPSLocation$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28457a;
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLocationV3ViewModel$refreshGPSLocation$1(c cVar, d dVar) {
        super(2, dVar);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new SearchLocationV3ViewModel$refreshGPSLocation$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLocationV3ViewModel$refreshGPSLocation$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i iVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28457a;
        c cVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.koordinates.compass.core.b bVar = cVar.f28482i;
                in.swiggy.koordinates.compass.core.dataModels.b bVar2 = new in.swiggy.koordinates.compass.core.dataModels.b(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 0, 300000L, 500.0d);
                this.f28457a = 1;
                obj = ((in.swiggy.koordinates.compass.impl.c) bVar).b(bVar2, true, true, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            iVar = (i) obj;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            iVar = null;
        }
        if (iVar instanceof f) {
            in.swiggy.koordinates.core.e eVar = ((f) iVar).f84861a.f84847a;
            q0 q0Var = cVar.J;
            q0Var.getClass();
            q0Var.l(null, eVar);
        } else {
            cVar.J.k(null);
        }
        return Unit.f87273a;
    }
}
