package in.swiggy.android.searchsuggestion;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchsuggestion.SearchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1", f = "SearchSuggestionsViewModel.kt", l = {in.swiggy.android.tejas.r.ERROR_CODE_BAD_GATEWAY}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class SearchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64152a;
    public final /* synthetic */ g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f64153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f64155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f64156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f64157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f64158h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1(g0 g0Var, in.swiggy.koordinates.core.e eVar, String str, String str2, String str3, String str4, String str5, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = g0Var;
        this.f64153c = eVar;
        this.f64154d = str;
        this.f64155e = str2;
        this.f64156f = str3;
        this.f64157g = str4;
        this.f64158h = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1(this.b, this.f64153c, this.f64154d, this.f64155e, this.f64156f, this.f64157g, this.f64158h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.feature.search.models.b bVarA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64152a;
        String strA = null;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        g0 g0Var = this.b;
        in.swiggy.android.instamart.repository.h hVar = g0Var.B;
        if (hVar == null) {
            Intrinsics.l("instamartSearchRepository");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar = this.f64153c;
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        dagger.a aVar = g0Var.A0;
        if (aVar == null) {
            Intrinsics.l("searchParameterProvider");
            throw null;
        }
        in.swiggy.android.tejas.feature.search.d dVar = (in.swiggy.android.tejas.feature.search.d) aVar.get();
        if (dVar != null && (bVarA = dVar.a()) != null) {
            strA = bVarA.a();
        }
        kotlinx.coroutines.flow.n nVarA = hVar.a(d2, d3, this.f64154d, this.f64155e, this.f64156f, strA, this.f64157g, this.f64158h, "store-menu-search-suggestion-instamart", null);
        this.f64152a = 1;
        Object objK = kotlinx.coroutines.flow.i.k(nVarA, this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}
