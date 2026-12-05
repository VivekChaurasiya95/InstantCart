package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.CurrentSearchResultHostActions$showSnackbar$1", f = "CurrentSearchResultHostActions.kt", l = {287}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CurrentSearchResultHostActions$showSnackbar$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31406a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.helpers.e f31407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f31408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f31409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f31410f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrentSearchResultHostActions$showSnackbar$1(long j2, in.swiggy.dls.componentkit.snackbar.helpers.e eVar, Ref$BooleanRef ref$BooleanRef, Function0 function0, f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f31407c = eVar;
        this.f31408d = ref$BooleanRef;
        this.f31409e = function0;
        this.f31410f = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CurrentSearchResultHostActions$showSnackbar$1(this.b, this.f31407c, this.f31408d, this.f31409e, this.f31410f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CurrentSearchResultHostActions$showSnackbar$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31406a;
        f fVar = this.f31410f;
        Function0 function0 = this.f31409e;
        Ref$BooleanRef ref$BooleanRef = this.f31408d;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.f31407c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                long j2 = this.b;
                this.f31406a = 1;
                if (kotlinx.coroutines.n.l(j2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            eVar.b();
            if (!ref$BooleanRef.f87424a && function0 != null) {
                function0.invoke();
            }
            if (fVar.f31502i == eVar) {
                fVar.f31502i = null;
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            eVar.b();
            if (!ref$BooleanRef.f87424a && function0 != null) {
                function0.invoke();
            }
            if (fVar.f31502i == eVar) {
                fVar.f31502i = null;
            }
            throw th;
        }
    }
}
