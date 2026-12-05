package in.swiggy.android.widget.discovery.card.compose;

import androidx.compose.runtime.u2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.card.compose.DiscoveryCardRendererKt$DiscoveryCountdown$1$1", f = "DiscoveryCardRenderer.kt", l = {777}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryCardRendererKt$DiscoveryCountdown$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70306a;
    public final /* synthetic */ in.swiggy.android.widget.discovery.card.compose.kit.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u2 f70307c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryCardRendererKt$DiscoveryCountdown$1$1(in.swiggy.android.widget.discovery.card.compose.kit.n nVar, u2 u2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = nVar;
        this.f70307c = u2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryCardRendererKt$DiscoveryCountdown$1$1(this.b, this.f70307c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryCardRendererKt$DiscoveryCountdown$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002f -> B:14:0x0032). Please report as a decompilation issue!!! */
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
            int r1 = r10.f70306a
            r2 = 1000(0x3e8, double:4.94E-321)
            androidx.compose.runtime.u2 r4 = r10.f70307c
            r5 = 1
            if (r1 == 0) goto L18
            if (r1 != r5) goto L11
            kotlin.l.b(r11)
            goto L32
        L11:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r10)
            r10 = 0
            return r10
        L18:
            kotlin.l.b(r11)
        L1b:
            int r11 = in.swiggy.android.widget.discovery.card.compose.k.f70407h
            long r6 = r4.i()
            in.swiggy.android.widget.discovery.card.compose.kit.n r11 = r10.b
            long r8 = r11.f70449a
            int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r11 >= 0) goto L3d
            r10.f70306a = r5
            java.lang.Object r11 = kotlinx.coroutines.n.l(r2, r10)
            if (r11 != r0) goto L32
            return r0
        L32:
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 / r2
            int r11 = in.swiggy.android.widget.discovery.card.compose.k.f70407h
            r4.j(r6)
            goto L1b
        L3d:
            kotlin.Unit r10 = kotlin.Unit.f87273a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.discovery.card.compose.DiscoveryCardRendererKt$DiscoveryCountdown$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
