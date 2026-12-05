package in.swiggy.android.nudge.callout.compose;

import androidx.compose.animation.core.w1;
import com.google.mlkit.common.MlKitException;
import defpackage.e;
import in.swiggy.dls.common_component_kit.model.NudgeVariant;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nudge.callout.compose.NudgeCallOutKt$NudgeCallOutBody$1$1", f = "NudgeCallOut.kt", l = {92, 93}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NudgeCallOutKt$NudgeCallOutBody$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60461a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f60462c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NudgeCallOutKt$NudgeCallOutBody$1$1(k kVar, androidx.compose.animation.core.b bVar, d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f60462c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new NudgeCallOutKt$NudgeCallOutBody$1$1(this.b, this.f60462c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NudgeCallOutKt$NudgeCallOutBody$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (androidx.compose.animation.core.b.c(r11.f60462c, r5, r6, null, null, r11, 12) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60461a;
        if (i2 == 0) {
            l.b(obj);
            if (this.b.v == NudgeVariant.NUDGE_CALLOUT_VARIANT_V2) {
                this.f60461a = 1;
                if (n.l(200L, this) != coroutineSingletons) {
                    Float f2 = new Float(1.0f);
                    w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                    this.f60461a = 2;
                }
                return coroutineSingletons;
            }
            return Unit.f87273a;
        }
        if (i2 == 1) {
            l.b(obj);
            Float f3 = new Float(1.0f);
            w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
            this.f60461a = 2;
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
