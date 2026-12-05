package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigRestaurantCardRendererKt$RestaurantCardPager$3$1", f = "RigRestaurantCardRenderer.kt", l = {478, 483}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigRestaurantCardRendererKt$RestaurantCardPager$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77369a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f77370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.pager.f0 f77371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f77372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77373f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigRestaurantCardRendererKt$RestaurantCardPager$3$1(in.swiggy.android.widget.rig.compose.kit.a0 a0Var, y2 y2Var, androidx.compose.foundation.pager.f0 f0Var, int i2, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = a0Var;
        this.f77370c = y2Var;
        this.f77371d = f0Var;
        this.f77372e = i2;
        this.f77373f = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigRestaurantCardRendererKt$RestaurantCardPager$3$1(this.b, this.f77370c, this.f77371d, this.f77372e, this.f77373f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigRestaurantCardRendererKt$RestaurantCardPager$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Path cross not found for [B:24:0x0058, B:11:0x001d], limit reached: 27 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0056 -> B:11:0x001d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:11:0x001d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.f77369a
            r2 = 0
            androidx.compose.runtime.y2 r3 = r10.f77370c
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1a
            if (r1 == r5) goto L16
            if (r1 != r4) goto L10
            goto L1a
        L10:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r10)
            return r2
        L16:
            kotlin.l.b(r11)
            goto L42
        L1a:
            kotlin.l.b(r11)
        L1d:
            in.swiggy.android.widget.rig.compose.kit.a0 r11 = r10.b
            boolean r1 = r11.f77635e
            if (r1 == 0) goto L80
            java.util.List r11 = r11.f77632a
            int r11 = r11.size()
            if (r11 <= r5) goto L80
            java.lang.Object r11 = r3.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L80
            r10.f77369a = r5
            r6 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r11 = kotlinx.coroutines.n.l(r6, r10)
            if (r11 != r0) goto L42
            goto L7f
        L42:
            java.lang.Object r11 = r3.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L80
            androidx.compose.foundation.pager.f0 r11 = r10.f77371d
            androidx.compose.foundation.gestures.l r1 = r11.f4377k
            boolean r1 = r1.a()
            if (r1 != 0) goto L1d
            androidx.camera.view.c r1 = r11.f4370d
            int r1 = r1.d()
            int r1 = r1 + r5
            int r6 = r10.f77372e
            int r7 = r1 % r6
            r8 = r7 ^ r6
            int r9 = -r7
            r9 = r9 | r7
            r8 = r8 & r9
            int r8 = r8 >> 31
            r6 = r6 & r8
            int r7 = r7 + r6
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r7)
            androidx.compose.runtime.h1 r7 = r10.f77373f
            r7.setValue(r6)
            r10.f77369a = r4
            r6 = 6
            java.lang.Object r11 = androidx.compose.foundation.pager.f0.g(r11, r1, r2, r10, r6)
            if (r11 != r0) goto L1d
        L7f:
            return r0
        L80:
            kotlin.Unit r10 = kotlin.Unit.f87273a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.rig.compose.RigRestaurantCardRendererKt$RestaurantCardPager$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
