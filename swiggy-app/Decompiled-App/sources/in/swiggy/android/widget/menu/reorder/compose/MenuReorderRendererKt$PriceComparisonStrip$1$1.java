package in.swiggy.android.widget.menu.reorder.compose;

import androidx.compose.runtime.g1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.reorder.compose.MenuReorderRendererKt$PriceComparisonStrip$1$1", f = "MenuReorderRenderer.kt", l = {563}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuReorderRendererKt$PriceComparisonStrip$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75706a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f75707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g1 f75708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f75709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f75710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f75711g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuReorderRendererKt$PriceComparisonStrip$1$1(j jVar, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f75710f = jVar;
        this.f75711g = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuReorderRendererKt$PriceComparisonStrip$1$1(this.f75710f, this.f75711g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuReorderRendererKt$PriceComparisonStrip$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004d -> B:21:0x0050). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.f75709e
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L15
            int r1 = r8.b
            int r3 = r8.f75706a
            androidx.compose.runtime.g1 r4 = r8.f75708d
            in.swiggy.android.widget.menu.reorder.compose.j r5 = r8.f75707c
            kotlin.l.b(r9)
            goto L50
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L1c:
            kotlin.l.b(r9)
            in.swiggy.android.widget.menu.reorder.compose.j r9 = r8.f75710f
            boolean r1 = r9.E
            if (r1 == 0) goto L67
            java.util.List r1 = r9.D
            int r1 = r1.size()
            r3 = 2
            if (r1 >= r3) goto L2f
            goto L67
        L2f:
            int r1 = r9.F
            if (r1 >= r2) goto L34
            r1 = r2
        L34:
            r3 = 0
            androidx.compose.runtime.g1 r4 = r8.f75711g
            r5 = r3
            r3 = r1
            r1 = r5
            r5 = r9
        L3b:
            if (r1 >= r3) goto L64
            r8.f75707c = r5
            r8.f75708d = r4
            r8.f75706a = r3
            r8.b = r1
            r8.f75709e = r2
            r6 = 2500(0x9c4, double:1.235E-320)
            java.lang.Object r9 = kotlinx.coroutines.n.l(r6, r8)
            if (r9 != r0) goto L50
            return r0
        L50:
            r9 = r4
            androidx.compose.runtime.s2 r9 = (androidx.compose.runtime.s2) r9
            int r6 = r9.i()
            int r6 = r6 + r2
            java.util.List r7 = r5.D
            int r7 = r7.size()
            int r6 = r6 % r7
            r9.j(r6)
            int r1 = r1 + r2
            goto L3b
        L64:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        L67:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.menu.reorder.compose.MenuReorderRendererKt$PriceComparisonStrip$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
