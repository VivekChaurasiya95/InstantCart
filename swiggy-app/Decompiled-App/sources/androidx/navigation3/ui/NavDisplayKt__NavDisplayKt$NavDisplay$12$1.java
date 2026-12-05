package androidx.navigation3.ui;

import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u0;
import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.w2;
import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.navigation3.ui.NavDisplayKt__NavDisplayKt$NavDisplay$12$1", f = "NavDisplay.kt", l = {778, 798}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class NavDisplayKt__NavDisplayKt$NavDisplay$12$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11155a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f11156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.scene.b f11157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f11158e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavDisplayKt__NavDisplayKt$NavDisplay$12$1(u0 u0Var, androidx.navigation3.scene.b bVar, q1 q1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f11156c = u0Var;
        this.f11157d = bVar;
        this.f11158e = q1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        NavDisplayKt__NavDisplayKt$NavDisplay$12$1 navDisplayKt__NavDisplayKt$NavDisplay$12$1 = new NavDisplayKt__NavDisplayKt$NavDisplay$12$1(this.f11156c, this.f11157d, this.f11158e, dVar);
        navDisplayKt__NavDisplayKt$NavDisplay$12$1.b = obj;
        return navDisplayKt__NavDisplayKt$NavDisplay$12$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NavDisplayKt__NavDisplayKt$NavDisplay$12$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (androidx.compose.animation.core.u0.B(r1, r7, r14) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b6, code lost:
    
        if (androidx.compose.animation.core.r.d(r8, r9, r10, r11, r14, 4) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b8, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f11155a;
        if (i2 == 0) {
            l.b(obj);
            final d0 d0Var = (d0) this.b;
            final u0 u0Var = this.f11156c;
            h1 h1Var = u0Var.f2675d;
            q2 q2Var = u0Var.f2681j;
            Object value = ((w2) h1Var).getValue();
            final androidx.navigation3.scene.b bVar = this.f11157d;
            if (Intrinsics.e(value, bVar)) {
                q1 q1Var = this.f11158e;
                long jLongValue = ((Number) q1Var.f2640l.getValue()).longValue() / Constants.Network.MAX_PAYLOAD_SIZE;
                Pair pair = Intrinsics.e(((w2) q1Var.f2632d).getValue(), bVar) ? new Pair(new Float(1.0f), new Integer((int) ((1.0f - q2Var.i()) * jLongValue))) : new Pair(new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new Integer((int) (q2Var.i() * jLongValue)));
                final float fFloatValue = ((Number) pair.f87263a).floatValue();
                int iIntValue = ((Number) pair.b).intValue();
                float fI = q2Var.i();
                w1 w1VarI = androidx.compose.animation.core.c.i(iIntValue, 0, null, 6);
                Function2 function2 = new Function2() { // from class: androidx.navigation3.ui.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        float fFloatValue2 = ((Float) obj2).floatValue();
                        ((Float) obj3).getClass();
                        n.w(d0Var, null, null, new NavDisplayKt__NavDisplayKt$NavDisplay$12$1$1$1(fFloatValue2, fFloatValue, u0Var, bVar, null), 3);
                        return Unit.f87273a;
                    }
                };
                this.f11155a = 2;
            } else {
                this.f11155a = 1;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
