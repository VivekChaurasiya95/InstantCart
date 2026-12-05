package in.swiggy.android.compose.search.result;

import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.SearchResultDelegate$startCachedGuidedRefresh$1", f = "SearchResultDelegate.kt", l = {1537}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultDelegate$startCachedGuidedRefresh$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.compose.search.result.loading.g f36522a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f36523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f36524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f36525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultDelegate$startCachedGuidedRefresh$1(m mVar, h hVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36523c = mVar;
        this.f36524d = hVar;
        this.f36525e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultDelegate$startCachedGuidedRefresh$1(this.f36523c, this.f36524d, this.f36525e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultDelegate$startCachedGuidedRefresh$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.compose.search.result.loading.g gVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        in.swiggy.android.compose.search.result.loading.g gVarA = null;
        m mVar = this.f36523c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            try {
                gVarA = mVar.f36923i.a(true);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "cached guided loader", e2);
            }
            mVar.a0.k(gVarA);
            this.f36522a = gVarA;
            this.b = 1;
            if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            gVar = gVarA;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gVar = this.f36522a;
            kotlin.l.b(obj);
        }
        f1 f1Var = (f1) mVar.b.getValue();
        mVar.f(gVar);
        mVar.R(f1Var, this.f36524d, this.f36525e);
        return Unit.f87273a;
    }
}
