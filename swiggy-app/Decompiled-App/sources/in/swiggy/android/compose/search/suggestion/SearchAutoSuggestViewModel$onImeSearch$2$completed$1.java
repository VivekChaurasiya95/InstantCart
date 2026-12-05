package in.swiggy.android.compose.search.suggestion;

import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.SearchAutoSuggestViewModel$onImeSearch$2$completed$1", f = "SearchAutoSuggestViewModel.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/compose/search/suggestion/r;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/compose/search/suggestion/r;"}, k = 3, mv = {2, 2, 0})
final class SearchAutoSuggestViewModel$onImeSearch$2$completed$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super r>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37531a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f37532c;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.suggestion.SearchAutoSuggestViewModel$onImeSearch$2$completed$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.SearchAutoSuggestViewModel$onImeSearch$2$completed$1$1", f = "SearchAutoSuggestViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/compose/search/suggestion/r;", Constants.SessionReplay.OFFLINE_KEY_BODY, "", "<anonymous>", "(Lin/swiggy/android/compose/search/suggestion/r;)Z"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<r, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37533a;
        public final /* synthetic */ j b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(j jVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f37533a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((r) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            r rVar = (r) this.f37533a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            q qVar = rVar instanceof q ? (q) rVar : null;
            return Boolean.valueOf((qVar == null || qVar.a() != this.b.f37579d || (rVar instanceof p)) ? false : true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAutoSuggestViewModel$onImeSearch$2$completed$1(k kVar, j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f37532c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchAutoSuggestViewModel$onImeSearch$2$completed$1(this.b, this.f37532c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchAutoSuggestViewModel$onImeSearch$2$completed$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37531a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        e0 e0Var = this.b.u.C;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f37532c, null);
        this.f37531a = 1;
        Object objL = kotlinx.coroutines.flow.i.l(e0Var, anonymousClass1, this);
        return objL == coroutineSingletons ? coroutineSingletons : objL;
    }
}
