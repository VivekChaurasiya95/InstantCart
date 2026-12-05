package in.swiggy.android.nudge.callout.compose;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import com.google.mlkit.common.MlKitException;
import defpackage.e;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nudge.callout.compose.NudgeCallOutKt$NudgeCallOutBody$2$1", f = "NudgeCallOut.kt", l = {100, 101}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NudgeCallOutKt$NudgeCallOutBody$2$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60463a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f60464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f60465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NudgeCallOutKt$NudgeCallOutBody$2$1(k kVar, androidx.compose.animation.core.b bVar, h1 h1Var, d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f60464c = bVar;
        this.f60465d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new NudgeCallOutKt$NudgeCallOutBody$2$1(this.b, this.f60464c, this.f60465d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NudgeCallOutKt$NudgeCallOutBody$2$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (androidx.compose.animation.core.b.c(r12.f60464c, r6, r7, null, null, r10, 12) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        NudgeCallOutKt$NudgeCallOutBody$2$1 nudgeCallOutKt$NudgeCallOutBody$2$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f60463a;
        if (i3 != 0) {
            if (i3 == 1) {
                l.b(obj);
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                nudgeCallOutKt$NudgeCallOutBody$2$1 = this;
            }
            nudgeCallOutKt$NudgeCallOutBody$2$1.f60465d.setValue(Boolean.FALSE);
            return Unit.f87273a;
        }
        l.b(obj);
        in.swiggy.dls.common_component_kit.model.a aVar = this.b.x;
        if (aVar != null && aVar.f79610a && (i2 = aVar.b) > 0) {
            this.f60463a = 1;
            if (n.l(i2, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
        Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
        this.f60463a = 2;
        nudgeCallOutKt$NudgeCallOutBody$2$1 = this;
    }
}
