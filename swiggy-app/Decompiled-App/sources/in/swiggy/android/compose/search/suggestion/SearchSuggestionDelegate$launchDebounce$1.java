package in.swiggy.android.compose.search.suggestion;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.SearchSuggestionDelegate$launchDebounce$1", f = "SearchSuggestionDelegate.kt", l = {186}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchSuggestionDelegate$launchDebounce$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37534a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f37535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionDelegate$launchDebounce$1(u uVar, Ref$ObjectRef ref$ObjectRef, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = uVar;
        this.f37535c = ref$ObjectRef;
        this.f37536d = str;
        this.f37537e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchSuggestionDelegate$launchDebounce$1(this.b, this.f37535c, this.f37536d, this.f37537e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchSuggestionDelegate$launchDebounce$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = this.f37536d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37534a;
        Ref$ObjectRef ref$ObjectRef = this.f37535c;
        u uVar = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f37534a = 1;
                if (kotlinx.coroutines.n.l(300L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            g1 g1Var = uVar.r;
            Object obj2 = ref$ObjectRef.f87429a;
            if (obj2 == null) {
                Intrinsics.l("job");
                throw null;
            }
            if (g1Var == ((g1) obj2) && !uVar.A) {
                if (str.length() > 0 && uVar.f37604d.a(str)) {
                    String str2 = this.f37537e;
                    uVar.t = str;
                    uVar.u = str2;
                    uVar.b(str, str2, null, true, SearchSuggestionRequestOrigin.Query);
                }
                g1 g1Var2 = uVar.r;
                Object obj3 = ref$ObjectRef.f87429a;
                if (obj3 == null) {
                    Intrinsics.l("job");
                    throw null;
                }
                if (g1Var2 == ((g1) obj3) && !uVar.A) {
                    uVar.n.invoke(str);
                }
                g1 g1Var3 = uVar.r;
                Object obj4 = ref$ObjectRef.f87429a;
                if (obj4 == null) {
                    Intrinsics.l("job");
                    throw null;
                }
                if (g1Var3 == ((g1) obj4)) {
                    uVar.r = null;
                }
                return Unit.f87273a;
            }
            Unit unit = Unit.f87273a;
            if (g1Var == ((g1) obj2)) {
                uVar.r = null;
            }
            return unit;
        } catch (Throwable th) {
            g1 g1Var4 = uVar.r;
            Object obj5 = ref$ObjectRef.f87429a;
            if (obj5 == null) {
                Intrinsics.l("job");
                throw null;
            }
            if (g1Var4 != ((g1) obj5)) {
                throw th;
            }
            uVar.r = null;
            throw th;
        }
    }
}
