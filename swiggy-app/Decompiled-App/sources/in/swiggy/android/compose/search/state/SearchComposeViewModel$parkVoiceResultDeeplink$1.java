package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.state.SearchComposeViewModel$parkVoiceResultDeeplink$1", f = "SearchComposeViewModel.kt", l = {1352}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchComposeViewModel$parkVoiceResultDeeplink$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37487a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SearchResultDeeplinkData f37488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f37489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchRoute f37490e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchComposeViewModel$parkVoiceResultDeeplink$1(SearchResultDeeplinkData searchResultDeeplinkData, l lVar, SearchRoute searchRoute, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37488c = searchResultDeeplinkData;
        this.f37489d = lVar;
        this.f37490e = searchRoute;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchComposeViewModel$parkVoiceResultDeeplink$1(this.f37488c, this.f37489d, this.f37490e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchComposeViewModel$parkVoiceResultDeeplink$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        String str;
        l lVar = this.f37489d;
        q0 q0Var = lVar.Z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        SearchResultDeeplinkData searchResultDeeplinkData = this.f37488c;
        SearchRoute searchRoute = this.f37490e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String strJ4 = searchResultDeeplinkData.f34571a;
            if (strJ4 == null) {
                strJ4 = l.j4();
            }
            in.swiggy.android.compose.search.suggestion.d0 d0Var = lVar.W;
            String string = StringsKt.u0(searchRoute.f34585a).toString();
            String str2 = searchRoute.f34596m;
            this.f37487a = strJ4;
            this.b = 1;
            objA = d0Var.a(string, strJ4, str2, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            str = strJ4;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = this.f37487a;
            kotlin.l.b(obj);
            objA = obj;
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        lVar.U = null;
        SearchRoute searchRoute2 = lVar.V;
        boolean zE = Intrinsics.e(searchRoute2 != null ? searchRoute2.f34590g : null, searchRoute.f34590g);
        lVar.V = null;
        if (((f1) q0Var.getValue()).o) {
            f1 f1VarA = f1.a((f1) q0Var.getValue(), null, null, false, null, null, null, null, null, null, 0L, null, null, false, 16383);
            q0Var.getClass();
            q0Var.l(null, f1VarA);
        }
        if (!zE) {
            return Unit.f87273a;
        }
        String str3 = searchResultDeeplinkData.f34571a;
        if (str3 != null) {
            str = str3;
        }
        lVar.c4(SearchRoute.a(this.f37490e, SearchResultDeeplinkData.a(searchResultDeeplinkData, str, zBooleanValue, 3070), null, null, null, 16351), true);
        return Unit.f87273a;
    }
}
