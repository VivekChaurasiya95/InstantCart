package in.swiggy.android.feature.home.recordpermission;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.WithLifecycleStateKt;
import com.google.android.gms.ads.internal.client.b2;
import in.swiggy.address.v5.ui.map.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.home.recordpermission.RecordAudioPermissionDelegate$runPermissionCallbackIfCurrent$1", f = "RecordAudioPermissionDelegate.kt", l = {285}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RecordAudioPermissionDelegate$runPermissionCallbackIfCurrent$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49051a;
    public final /* synthetic */ b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f49052c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordAudioPermissionDelegate$runPermissionCallbackIfCurrent$1(b2 b2Var, j jVar, d dVar) {
        super(2, dVar);
        this.b = b2Var;
        this.f49052c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RecordAudioPermissionDelegate$runPermissionCallbackIfCurrent$1(this.b, this.f49052c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RecordAudioPermissionDelegate$runPermissionCallbackIfCurrent$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b bVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49051a;
        if (i2 == 0) {
            l.b(obj);
            b2 b2Var = this.b;
            Lifecycle lifecycle = ((AppCompatActivity) b2Var.f20062d).getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a.f87714d;
            boolean zIsDispatchNeeded = dVar.isDispatchNeeded(getContext());
            j jVar = this.f49052c;
            if (zIsDispatchNeeded) {
                bVar = new b(b2Var, jVar);
                this.f49051a = 1;
                if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar, bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                }
                if (lifecycle.getState().compareTo(state) < 0) {
                    bVar = new b(b2Var, jVar);
                    this.f49051a = 1;
                    if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar, bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (((Boolean) ((Function0) b2Var.f20071m).invoke()).booleanValue()) {
                    jVar.invoke();
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
