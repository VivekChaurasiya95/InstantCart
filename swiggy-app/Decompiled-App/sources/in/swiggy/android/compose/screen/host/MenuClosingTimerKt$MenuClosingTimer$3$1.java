package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuClosingTimerKt$MenuClosingTimer$3$1", f = "MenuClosingTimer.kt", l = {88, 89, 94}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuClosingTimerKt$MenuClosingTimer$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34223a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.animation.core.b f34226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.header.compose.kit.o1 f34228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34229h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuClosingTimerKt$MenuClosingTimer$3$1(in.swiggy.android.widget.menu.header.compose.kit.o1 o1Var, androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34228g = o1Var;
        this.f34229h = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuClosingTimerKt$MenuClosingTimer$3$1(this.f34228g, this.f34229h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuClosingTimerKt$MenuClosingTimer$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0092 -> B:26:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r5 = r16
            androidx.compose.animation.core.x r7 = in.swiggy.android.compose.screen.host.s0.f35543d
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r5.f34227f
            r9 = 3
            r10 = 0
            r11 = 1
            r12 = 0
            r13 = 2
            if (r0 == 0) goto L3d
            if (r0 == r11) goto L2d
            if (r0 == r13) goto L20
            if (r0 != r9) goto L1a
            kotlin.l.b(r17)
            goto Lb5
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r0)
            return r10
        L20:
            int r0 = r5.b
            int r1 = r5.f34223a
            androidx.compose.animation.core.b r2 = r5.f34226e
            kotlin.l.b(r17)
            r15 = r1
            r4 = r2
            goto L94
        L2d:
            int r0 = r5.f34225d
            int r1 = r5.f34224c
            int r2 = r5.b
            int r3 = r5.f34223a
            androidx.compose.animation.core.b r4 = r5.f34226e
            kotlin.l.b(r17)
            r14 = r2
            r15 = r3
            goto L6b
        L3d:
            kotlin.l.b(r17)
            in.swiggy.android.widget.menu.header.compose.kit.o1 r0 = r5.f34228g
            if (r0 == 0) goto L47
            kotlin.Unit r0 = kotlin.Unit.f87273a
            return r0
        L47:
            r0 = 4
            androidx.compose.animation.core.b r1 = r5.f34229h
            r4 = r1
            r1 = r12
        L4c:
            if (r1 >= r0) goto L98
            java.lang.Float r2 = new java.lang.Float
            r3 = -1056964608(0xffffffffc1000000, float:-8.0)
            r2.<init>(r3)
            r5.f34226e = r4
            r5.f34223a = r0
            r5.b = r1
            r5.f34224c = r1
            r5.f34225d = r12
            r5.f34227f = r11
            java.lang.Object r2 = r4.f(r2, r5)
            if (r2 != r8) goto L68
            goto Lb4
        L68:
            r15 = r0
            r14 = r1
            r0 = r12
        L6b:
            java.lang.Float r2 = new java.lang.Float
            r3 = 1090519040(0x41000000, float:8.0)
            r2.<init>(r3)
            r3 = 100
            androidx.compose.animation.core.w1 r3 = androidx.compose.animation.core.c.i(r3, r12, r7, r13)
            r5.f34226e = r4
            r5.f34223a = r15
            r5.b = r14
            r5.f34224c = r1
            r5.f34225d = r0
            r5.f34227f = r13
            r1 = r2
            r2 = r3
            r3 = 0
            r0 = r4
            r4 = 0
            r6 = 12
            java.lang.Object r1 = androidx.compose.animation.core.b.c(r0, r1, r2, r3, r4, r5, r6)
            if (r1 != r8) goto L92
            goto Lb4
        L92:
            r4 = r0
            r0 = r14
        L94:
            int r1 = r0 + 1
            r0 = r15
            goto L4c
        L98:
            java.lang.Float r1 = new java.lang.Float
            r0 = 0
            r1.<init>(r0)
            r0 = 50
            androidx.compose.animation.core.w1 r2 = androidx.compose.animation.core.c.i(r0, r12, r7, r13)
            r5.f34226e = r10
            r5.f34227f = r9
            androidx.compose.animation.core.b r0 = r5.f34229h
            r3 = 0
            r4 = 0
            r6 = 12
            java.lang.Object r0 = androidx.compose.animation.core.b.c(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto Lb5
        Lb4:
            return r8
        Lb5:
            kotlin.Unit r0 = kotlin.Unit.f87273a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.MenuClosingTimerKt$MenuClosingTimer$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
