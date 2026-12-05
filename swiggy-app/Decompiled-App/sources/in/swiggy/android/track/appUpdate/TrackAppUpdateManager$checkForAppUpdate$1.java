package in.swiggy.android.track.appUpdate;

import androidx.work.impl.model.p;
import in.swiggy.android.apputils.appUpdate.e;
import in.swiggy.android.track.v4.fragment.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.appUpdate.TrackAppUpdateManager$checkForAppUpdate$1", f = "TrackAppUpdateManager.kt", l = {50}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackAppUpdateManager$checkForAppUpdate$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66252a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f66253c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAppUpdateManager$checkForAppUpdate$1(a aVar, j jVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f66253c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new TrackAppUpdateManager$checkForAppUpdate$1(this.b, this.f66253c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackAppUpdateManager$checkForAppUpdate$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66252a;
        if (i2 == 0) {
            l.b(obj);
            a aVar = this.b;
            kotlinx.coroutines.flow.d0 d0Var = ((e) aVar.b.get()).f30286d;
            com.bureau.base.extensions.a aVar2 = new com.bureau.base.extensions.a(24, aVar, this.f66253c);
            this.f66252a = 1;
            if (d0Var.f87958a.collect(aVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}
