package in.swiggy.android.widget.menu.header.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.header.compose.MenuHeaderRendererKt$OfferCarousel$3$1", f = "MenuHeaderRenderer.kt", l = {3325, 3328, 3330}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHeaderRendererKt$OfferCarousel$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75366a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f75367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f75368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f75369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f75370f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderRendererKt$OfferCarousel$3$1(boolean z, androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, h1 h1Var2, y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f75367c = d0Var;
        this.f75368d = h1Var;
        this.f75369e = h1Var2;
        this.f75370f = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHeaderRendererKt$OfferCarousel$3$1(this.b, this.f75367c, this.f75368d, this.f75369e, this.f75370f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderRendererKt$OfferCarousel$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0079 -> B:22:0x0050). Please report as a decompilation issue!!! */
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
            int r1 = r8.f75366a
            r2 = 4000(0xfa0, double:1.9763E-320)
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L21
            if (r1 == r6) goto L1d
            if (r1 == r5) goto L19
            if (r1 != r4) goto L12
            goto L1d
        L12:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L19:
            kotlin.l.b(r9)
            goto L73
        L1d:
            kotlin.l.b(r9)
            goto L50
        L21:
            kotlin.l.b(r9)
            boolean r9 = r8.b
            if (r9 == 0) goto L7c
            java.util.List r9 = in.swiggy.android.widget.menu.header.compose.h0.f75457a
            androidx.compose.runtime.h1 r9 = r8.f75368d
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L7c
            androidx.compose.runtime.h1 r9 = r8.f75369e
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L47
            goto L7c
        L47:
            r8.f75366a = r6
            java.lang.Object r9 = kotlinx.coroutines.n.l(r2, r8)
            if (r9 != r0) goto L50
            goto L7b
        L50:
            androidx.compose.foundation.lazy.d0 r9 = r8.f75367c
            androidx.compose.foundation.gestures.l r1 = r9.f3764j
            boolean r1 = r1.a()
            if (r1 != 0) goto L73
            java.util.List r1 = in.swiggy.android.widget.menu.header.compose.h0.f75457a
            androidx.compose.runtime.y2 r1 = r8.f75370f
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + r6
            r8.f75366a = r5
            r7 = 0
            java.lang.Object r9 = r9.f(r1, r7, r8)
            if (r9 != r0) goto L73
            goto L7b
        L73:
            r8.f75366a = r4
            java.lang.Object r9 = kotlinx.coroutines.n.l(r2, r8)
            if (r9 != r0) goto L50
        L7b:
            return r0
        L7c:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.menu.header.compose.MenuHeaderRendererKt$OfferCarousel$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
