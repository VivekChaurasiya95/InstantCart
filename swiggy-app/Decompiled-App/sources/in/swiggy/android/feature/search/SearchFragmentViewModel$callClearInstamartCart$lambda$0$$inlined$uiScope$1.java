package in.swiggy.android.feature.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.SearchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1", f = "SearchFragmentViewModel.kt", l = {158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SearchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50135a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f50136c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f50136c = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1 searchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1 = new SearchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1(this.f50136c, dVar);
        searchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1.b = obj;
        return searchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50135a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar = this.f50136c.A1;
            if (aVar == null) {
                Intrinsics.l("instamartManager");
                throw null;
            }
            kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n(((in.swiggy.android.tejas.im.feature.g) aVar.get()).a(), in.swiggy.android.commons.utils.f.b().R0()), new SearchFragmentViewModel$callClearInstamartCart$1$1$1(3, null), 1);
            this.b = null;
            this.f50135a = 1;
            if (nVar.collect(s.f50487a, this) == coroutineSingletons) {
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
