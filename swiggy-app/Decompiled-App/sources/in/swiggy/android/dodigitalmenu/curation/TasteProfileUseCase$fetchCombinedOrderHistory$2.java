package in.swiggy.android.dodigitalmenu.curation;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.TasteProfileUseCase$fetchCombinedOrderHistory$2", f = "TasteProfileUseCase.kt", l = {112, 113}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/ondevicellm/food/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class TasteProfileUseCase$fetchCombinedOrderHistory$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.ondevicellm.food.b>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j0 f45866a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f45868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f45869e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TasteProfileUseCase$fetchCombinedOrderHistory$2(r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45869e = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TasteProfileUseCase$fetchCombinedOrderHistory$2 tasteProfileUseCase$fetchCombinedOrderHistory$2 = new TasteProfileUseCase$fetchCombinedOrderHistory$2(this.f45869e, dVar);
        tasteProfileUseCase$fetchCombinedOrderHistory$2.f45868d = obj;
        return tasteProfileUseCase$fetchCombinedOrderHistory$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TasteProfileUseCase$fetchCombinedOrderHistory$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        j0 j0VarE;
        Object obj2;
        Object obj3;
        EmptyList emptyList;
        boolean z;
        Object obj4;
        List list;
        List list2;
        Throwable thA;
        d0 d0Var = (d0) this.f45868d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45867c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            r rVar = this.f45869e;
            j0 j0VarE2 = kotlinx.coroutines.n.e(d0Var, null, null, new TasteProfileUseCase$fetchCombinedOrderHistory$2$foodDeferred$1(rVar, null), 3);
            j0VarE = kotlinx.coroutines.n.e(d0Var, null, null, new TasteProfileUseCase$fetchCombinedOrderHistory$2$dmDeferred$1(rVar, null), 3);
            this.f45868d = null;
            this.f45866a = j0VarE;
            this.f45867c = 1;
            obj = j0VarE2.w(this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            j0VarE = this.f45866a;
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.b;
            kotlin.l.b(obj);
        }
        obj3 = ((Result) obj).f87264a;
        emptyList = EmptyList.f87280a;
        z = obj2 instanceof Result.Failure;
        if (z) {
            obj4 = emptyList;
        } else {
            obj4 = obj2;
        }
        list = (List) obj4;
        if (obj3 instanceof Result.Failure) {
            obj3 = emptyList;
        }
        list2 = (List) obj3;
        if (!z) {
            return CollectionsKt.j0(list2, list);
        }
        if (!list2.isEmpty()) {
            return list2;
        }
        thA = Result.a(obj2);
        if (thA == null) {
            throw new OrderHistoryUnavailableException();
        }
        throw thA;
        Object obj5 = ((Result) obj).f87264a;
        this.f45868d = null;
        this.f45866a = null;
        this.b = obj5;
        this.f45867c = 2;
        Object objS = j0VarE.s(this);
        if (objS != coroutineSingletons) {
            obj = objS;
            obj2 = obj5;
            obj3 = ((Result) obj).f87264a;
            emptyList = EmptyList.f87280a;
            z = obj2 instanceof Result.Failure;
            if (z) {
                obj4 = emptyList;
            } else {
                obj4 = obj2;
            }
            list = (List) obj4;
            if (obj3 instanceof Result.Failure) {
                obj3 = emptyList;
            }
            list2 = (List) obj3;
            if (!z) {
                return CollectionsKt.j0(list2, list);
            }
            if (!list2.isEmpty()) {
                return list2;
            }
            thA = Result.a(obj2);
            if (thA == null) {
                throw new OrderHistoryUnavailableException();
            }
            throw thA;
        }
        return coroutineSingletons;
    }
}
