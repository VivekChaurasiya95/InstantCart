package in.swiggy.android.searchresults;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1", f = "SearchResultVMProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63902a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.l f63903c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1(kotlin.coroutines.d dVar, o0 o0Var, in.swiggy.android.tejas.feature.listing.l lVar) {
        super(2, dVar);
        this.b = o0Var;
        this.f63903c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1 searchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1 = new SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1(dVar, this.b, this.f63903c);
        searchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1.f63902a = obj;
        return searchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$handleSuccessResponse$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.feature.listing.l lVar;
        in.swiggy.android.tejas.feature.home.model.m mVarG;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o0 o0Var = this.b;
        if (o0Var.a3 && (mVarG = (lVar = this.f63903c).g()) != null) {
            o0Var.N4().d(mVarG, lVar.i(), true);
        }
        return Unit.f87273a;
    }
}
