package in.swiggy.android.widget.restaurant.card.compose;

import android.view.accessibility.AccessibilityManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.RestaurantCardRenderer$ImageCarousel$1$1", f = "RestaurantCardRenderer.kt", l = {384, 387}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RestaurantCardRenderer$ImageCarousel$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76787a;
    public final /* synthetic */ AccessibilityManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.pager.c f76788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f76789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f76790e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantCardRenderer$ImageCarousel$1$1(AccessibilityManager accessibilityManager, androidx.compose.foundation.pager.c cVar, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = accessibilityManager;
        this.f76788c = cVar;
        this.f76789d = h1Var;
        this.f76790e = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantCardRenderer$ImageCarousel$1$1(this.b, this.f76788c, this.f76789d, this.f76790e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantCardRenderer$ImageCarousel$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Path cross not found for [B:19:0x0047, B:28:0x0078], limit reached: 35 */
    /* JADX WARN: Path cross not found for [B:19:0x0047, B:31:0x0085], limit reached: 35 */
    /* JADX WARN: Path cross not found for [B:28:0x0078, B:19:0x0047], limit reached: 35 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0076 -> B:19:0x0047). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0082 -> B:19:0x0047). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0093 -> B:19:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.f76787a
            r2 = 0
            androidx.compose.runtime.h1 r3 = r9.f76790e
            r4 = 2
            androidx.compose.runtime.h1 r5 = r9.f76789d
            r6 = 1
            if (r1 == 0) goto L1f
            if (r1 == r6) goto L1b
            if (r1 != r4) goto L15
            kotlin.l.b(r10)
            goto L47
        L15:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r9)
            return r2
        L1b:
            kotlin.l.b(r10)
            goto L60
        L1f:
            kotlin.l.b(r10)
            float r10 = in.swiggy.android.widget.restaurant.card.compose.u0.f77103c
            java.lang.Object r10 = r5.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L99
            java.lang.Object r10 = r3.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L99
            android.view.accessibility.AccessibilityManager r10 = r9.b
            if (r10 == 0) goto L47
            boolean r10 = r10.isTouchExplorationEnabled()
            if (r10 != r6) goto L47
            goto L99
        L47:
            float r10 = in.swiggy.android.widget.restaurant.card.compose.u0.f77103c
            java.lang.Object r10 = r5.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L96
            r9.f76787a = r6
            r7 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r10 = kotlinx.coroutines.n.l(r7, r9)
            if (r10 != r0) goto L60
            goto L95
        L60:
            float r10 = in.swiggy.android.widget.restaurant.card.compose.u0.f77103c
            java.lang.Object r10 = r5.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L96
            androidx.compose.foundation.pager.c r10 = r9.f76788c
            androidx.compose.foundation.gestures.l r1 = r10.f4377k
            boolean r1 = r1.a()
            if (r1 != 0) goto L47
            java.lang.Object r1 = r3.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L85
            goto L47
        L85:
            androidx.camera.view.c r1 = r10.f4370d
            int r1 = r1.d()
            int r1 = r1 + r6
            r9.f76787a = r4
            r7 = 6
            java.lang.Object r10 = androidx.compose.foundation.pager.f0.g(r10, r1, r2, r9, r7)
            if (r10 != r0) goto L47
        L95:
            return r0
        L96:
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        L99:
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.restaurant.card.compose.RestaurantCardRenderer$ImageCarousel$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
