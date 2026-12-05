package in.swiggy.android.compose.search.presearch;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.presearch.SearchPreSearchDelegate$launchOwned$2", f = "SearchPreSearchDelegate.kt", l = {271}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchPreSearchDelegate$launchOwned$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36439a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f36440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f36441d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPreSearchDelegate$launchOwned$2(Function2 function2, Ref$ObjectRef ref$ObjectRef, g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = function2;
        this.f36440c = ref$ObjectRef;
        this.f36441d = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchPreSearchDelegate$launchOwned$2(this.b, this.f36440c, this.f36441d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchPreSearchDelegate$launchOwned$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36439a;
        g gVar = this.f36441d;
        Ref$ObjectRef ref$ObjectRef = this.f36440c;
        try {
            if (i2 == 0) {
                l.b(obj);
                Function2 function2 = this.b;
                Object obj2 = ref$ObjectRef.f87429a;
                if (obj2 == null) {
                    Intrinsics.l("job");
                    throw null;
                }
                this.f36439a = 1;
                if (((SearchPreSearchDelegate$startLocalRemoval$1) function2).invoke((g1) obj2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            g1 g1Var = gVar.f36469k;
            Object obj3 = ref$ObjectRef.f87429a;
            if (obj3 == null) {
                Intrinsics.l("job");
                throw null;
            }
            if (g1Var == ((g1) obj3)) {
                gVar.f36469k = null;
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            g1 g1Var2 = gVar.f36469k;
            Object obj4 = ref$ObjectRef.f87429a;
            if (obj4 == null) {
                Intrinsics.l("job");
                throw null;
            }
            if (g1Var2 == ((g1) obj4)) {
                gVar.f36469k = null;
            }
            throw th;
        }
    }
}
