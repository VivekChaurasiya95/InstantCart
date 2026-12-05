package in.swiggy.android.feature.collection.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.compose.LandingCollectionHostActions$showSnackbar$1", f = "LandingCollectionHostActions.kt", l = {347}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionHostActions$showSnackbar$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48008a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.helpers.e f48009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f48010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f48011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f48012f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionHostActions$showSnackbar$1(long j2, in.swiggy.dls.componentkit.snackbar.helpers.e eVar, Ref$BooleanRef ref$BooleanRef, Function0 function0, c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f48009c = eVar;
        this.f48010d = ref$BooleanRef;
        this.f48011e = function0;
        this.f48012f = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionHostActions$showSnackbar$1(this.b, this.f48009c, this.f48010d, this.f48011e, this.f48012f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionHostActions$showSnackbar$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48008a;
        c cVar = this.f48012f;
        Function0 function0 = this.f48011e;
        Ref$BooleanRef ref$BooleanRef = this.f48010d;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.f48009c;
        try {
            if (i2 == 0) {
                l.b(obj);
                long j2 = this.b;
                this.f48008a = 1;
                if (n.l(j2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            eVar.b();
            if (!ref$BooleanRef.f87424a && function0 != null) {
                function0.invoke();
            }
            if (cVar.f48023h == eVar) {
                cVar.f48023h = null;
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            eVar.b();
            if (!ref$BooleanRef.f87424a && function0 != null) {
                function0.invoke();
            }
            if (cVar.f48023h == eVar) {
                cVar.f48023h = null;
            }
            throw th;
        }
    }
}
