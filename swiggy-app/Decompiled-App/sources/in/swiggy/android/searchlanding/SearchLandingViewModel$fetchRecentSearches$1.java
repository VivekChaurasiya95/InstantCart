package in.swiggy.android.searchlanding;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingViewModel$fetchRecentSearches$1", f = "SearchLandingViewModel.kt", l = {453}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingViewModel$fetchRecentSearches$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63657a;
    public final /* synthetic */ BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f63658c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingViewModel$fetchRecentSearches$1(BusinessLine businessLine, y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = businessLine;
        this.f63658c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingViewModel$fetchRecentSearches$1(this.b, this.f63658c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingViewModel$fetchRecentSearches$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63657a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            BusinessLine businessLine = this.b;
            BusinessLine businessLine2 = BusinessLine.Instamart;
            y yVar = this.f63658c;
            if (businessLine == businessLine2 && !yVar.f63783m) {
                return Unit.f87273a;
            }
            u uVarP4 = yVar.p4();
            SearchEntryPoint searchEntryPoint = yVar.v;
            AppType appType = yVar.A;
            this.f63657a = 1;
            if (u.d(uVarP4, searchEntryPoint, this.b, appType, this, 8) == coroutineSingletons) {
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
