package in.swiggy.android.feature.filters.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.filters.viewmodel.FiltersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1", f = "FiltersActivityViewModelV3.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class FiltersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48779a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f48780c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FiltersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1(kotlin.coroutines.d dVar, h hVar, List list) {
        super(2, dVar);
        this.b = hVar;
        this.f48780c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FiltersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1 filtersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1 = new FiltersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1(dVar, this.b, this.f48780c);
        filtersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1.f48779a = obj;
        return filtersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FiltersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h hVar = this.b;
        hVar.N.clear();
        List list = this.f48780c;
        if (list.isEmpty()) {
            hVar.p4();
        } else {
            hVar.N.addAll(list);
        }
        hVar.x4();
        return Unit.f87273a;
    }
}
