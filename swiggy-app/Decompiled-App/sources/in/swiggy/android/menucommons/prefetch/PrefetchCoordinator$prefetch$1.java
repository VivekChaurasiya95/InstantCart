package in.swiggy.android.menucommons.prefetch;

import in.swiggy.android.commons.utils.w;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menucommons.prefetch.PrefetchCoordinator$prefetch$1", f = "PrefetchCoordinator.kt", l = {37}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrefetchCoordinator$prefetch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56135a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f56136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f56137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchCoordinator$prefetch$1(a aVar, String str, j0 j0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f56136c = str;
        this.f56137d = j0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrefetchCoordinator$prefetch$1(this.b, this.f56136c, this.f56137d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrefetchCoordinator$prefetch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56135a;
        int i3 = 1;
        if (i2 == 0) {
            l.b(obj);
            this.f56135a = 1;
            if (n.l(5000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        e eVar = this.b.f56139a;
        eVar.getClass();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ConcurrentHashMap concurrentHashMap = eVar.f56146a;
        j0 j0Var = this.f56137d;
        c cVar = new c(i3, new in.swiggy.android.instamartcommons.fragments.b(i3, j0Var, ref$BooleanRef));
        String str = this.f56136c;
        concurrentHashMap.computeIfPresent(str, cVar);
        if (ref$BooleanRef.f87424a) {
            j0Var.e(null);
        }
        if (ref$BooleanRef.f87424a) {
            w.e("MenuPrefetchStore", "MENU_PREFETCH_STORE key=" + str + " action=ttl_reaped");
        }
        return Unit.f87273a;
    }
}
