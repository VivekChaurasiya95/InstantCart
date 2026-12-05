package in.swiggy.android.docombinedinventory.viewmodels;

import in.swiggy.android.tejas.g;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.docombinedinventory.viewmodels.CombinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1", f = "CombinedInventoryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class CombinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45741a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f45742c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1(d dVar, g gVar, a aVar) {
        super(2, dVar);
        this.b = gVar;
        this.f45742c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        CombinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1 combinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1 = new CombinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1(dVar, this.b, this.f45742c);
        combinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1.f45741a = obj;
        return combinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombinedInventoryViewModel$handleFailureResponse$$inlined$uiScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        g gVar = this.b;
        Integer numC = gVar.c();
        a aVar = this.f45742c;
        LinkedHashMap linkedHashMapT3 = aVar.T3();
        linkedHashMapT3.put("httpStatusCode", String.valueOf(numC));
        aVar.X3(gVar, linkedHashMapT3);
        return Unit.f87273a;
    }
}
