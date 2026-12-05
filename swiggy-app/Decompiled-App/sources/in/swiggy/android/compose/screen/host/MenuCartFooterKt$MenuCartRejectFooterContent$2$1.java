package in.swiggy.android.compose.screen.host;

import android.view.View;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuCartRejectFooterContent$2$1", f = "MenuCartFooter.kt", l = {1902}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuCartRejectFooterContent$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.animation.core.b f34137a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g9 f34140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f34141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34142g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuCartRejectFooterContent$2$1(g9 g9Var, View view, androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34140e = g9Var;
        this.f34141f = view;
        this.f34142g = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuCartRejectFooterContent$2$1(this.f34140e, this.f34141f, this.f34142g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuCartRejectFooterContent$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    /* JADX WARN: Code duplicated, block: B:17:0x0092 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0090 -> B:18:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.f34139d
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L19
            int r1 = r12.f34138c
            java.util.Iterator r5 = r12.b
            androidx.compose.animation.core.b r6 = r12.f34137a
            kotlin.l.b(r13)
            r10 = r12
            r13 = r5
            r5 = r6
            goto L93
        L19:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r12)
            return r4
        L1f:
            kotlin.l.b(r13)
            in.swiggy.android.compose.screen.host.g9 r13 = r12.f34140e
            int r13 = r13.f34972c
            if (r13 > 0) goto L2b
            kotlin.Unit r12 = kotlin.Unit.f87273a
            return r12
        L2b:
            android.view.View r13 = r12.f34141f
            in.swiggy.android.dls.haptics.Haptic r1 = in.swiggy.android.dls.haptics.Haptic.Weak
            in.swiggy.android.widget.grid.meals.view.di.a.C(r13, r1)
            java.lang.Float r13 = new java.lang.Float
            r1 = 1092616192(0x41200000, float:10.0)
            r13.<init>(r1)
            java.lang.Float r5 = new java.lang.Float
            r6 = -1054867456(0xffffffffc1200000, float:-10.0)
            r5.<init>(r6)
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r1)
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r6)
            java.lang.Float r6 = new java.lang.Float
            r8 = 0
            r6.<init>(r8)
            java.lang.Float[] r13 = new java.lang.Float[]{r13, r5, r7, r1, r6}
            java.util.List r13 = kotlin.collections.a0.j(r13)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            androidx.compose.animation.core.b r1 = r12.f34142g
            r5 = r1
            r1 = r3
        L62:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto L95
            java.lang.Object r6 = r13.next()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r7 = r6
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r7)
            r7 = 80
            r8 = 6
            androidx.compose.animation.core.w1 r7 = androidx.compose.animation.core.c.i(r7, r3, r4, r8)
            r12.f34137a = r5
            r12.b = r13
            r12.f34138c = r1
            r12.f34139d = r2
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = androidx.compose.animation.core.b.c(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L93
            return r0
        L93:
            r12 = r10
            goto L62
        L95:
            kotlin.Unit r12 = kotlin.Unit.f87273a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuCartRejectFooterContent$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
