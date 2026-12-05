package in.swiggy.android.dorestaurantdetail.viewmodels;

import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.address.requestAddress.ui.g;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1", f = "DineoutRestaurantDetailViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47243a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f47244c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1(d dVar, c cVar, f fVar) {
        super(2, dVar);
        this.b = cVar;
        this.f47244c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        DineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1 dineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1 = new DineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f47244c);
        dineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1.f47243a = obj;
        return dineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        c cVar = this.b;
        cVar.T1.f(false);
        f fVar = this.f47244c;
        if (fVar instanceof h) {
            cVar.Y3((h) fVar, c.c4(cVar), new g(4, cVar, fVar));
            str = "success";
        } else {
            if (fVar instanceof in.swiggy.android.tejas.g) {
                cVar.W3((in.swiggy.android.tejas.g) fVar, c.c4(cVar));
            }
            str = LoggingConstants.FAILURE;
        }
        cVar.R3(str, cVar.z);
        return Unit.f87273a;
    }
}
