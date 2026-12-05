package in.swiggy.android.feature.homevideopopup.ui;

import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$checkIfVideoHeaderChangesAreEnabled$1", f = "FloatingVideoFragment.kt", l = {467}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatingVideoFragment$checkIfVideoHeaderChangesAreEnabled$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49153a;
    public final /* synthetic */ FloatingVideoFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingVideoFragment$checkIfVideoHeaderChangesAreEnabled$1(FloatingVideoFragment floatingVideoFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = floatingVideoFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatingVideoFragment$checkIfVideoHeaderChangesAreEnabled$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingVideoFragment$checkIfVideoHeaderChangesAreEnabled$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49153a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f49153a = 1;
            if (n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        FloatingVideoFragment floatingVideoFragment = this.b;
        String string = floatingVideoFragment.F1().getString("android_enable_video_header_changes", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        if (com.facebook.appevents.j.O(string, false)) {
            floatingVideoFragment.T1();
            floatingVideoFragment.I1().f49123h.f(true);
            ((w1) floatingVideoFragment.t1()).j();
            floatingVideoFragment.A1 = true;
        } else {
            FloatingVideoFragment.x1(floatingVideoFragment);
        }
        return Unit.f87273a;
    }
}
