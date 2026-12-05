package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.commonapp.search.compose.suggestion.e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.SearchSuggestionDelegate$requestSuggestions$2", f = "SearchSuggestionDelegate.kt", l = {377}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/compose/search/suggestion/y;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/compose/search/suggestion/y;"}, k = 3, mv = {2, 2, 0})
final class SearchSuggestionDelegate$requestSuggestions$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super y>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37545a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f37546c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionDelegate$requestSuggestions$2(u uVar, c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = uVar;
        this.f37546c = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchSuggestionDelegate$requestSuggestions$2(this.b, this.f37546c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchSuggestionDelegate$requestSuggestions$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37545a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        e0 e0Var = this.b.b;
        this.f37545a = 1;
        Object objA = e0Var.a(this.f37546c, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
