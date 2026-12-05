package in.swiggy.android.widget.discovery.card.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.card.compose.DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1", f = "DiscoveryCardRenderer.kt", l = {380, 383, 385}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f70271a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.card.compose.kit.k f70272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f70273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f70274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f70275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f70276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f70277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f70278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f70279j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1(in.swiggy.android.widget.discovery.card.compose.kit.k kVar, List list, androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, h1 h1Var2, y2 y2Var, h1 h1Var3, h1 h1Var4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70272c = kVar;
        this.f70273d = list;
        this.f70274e = d0Var;
        this.f70275f = h1Var;
        this.f70276g = h1Var2;
        this.f70277h = y2Var;
        this.f70278i = h1Var3;
        this.f70279j = h1Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1(this.f70272c, this.f70273d, this.f70274e, this.f70275f, this.f70276g, this.f70277h, this.f70278i, this.f70279j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[PHI: r7
  0x0093: PHI (r7v2 long) = (r7v1 long), (r7v1 long), (r7v3 long), (r7v4 long) binds: [B:26:0x0085, B:28:0x0090, B:34:0x00b7, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0 A[PHI: r7
  0x00a0: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:31:0x009d, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b7 -> B:30:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.b
            java.util.List r2 = r11.f70273d
            r3 = 3
            in.swiggy.android.widget.discovery.card.compose.kit.k r4 = r11.f70272c
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L22
            if (r1 == r5) goto L1b
            if (r1 != r3) goto L14
            goto L22
        L14:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r11)
            r11 = 0
            return r11
        L1b:
            long r7 = r11.f70271a
            kotlin.l.b(r12)
            goto La0
        L22:
            long r7 = r11.f70271a
            kotlin.l.b(r12)
            goto L93
        L28:
            kotlin.l.b(r12)
            boolean r12 = r4.o
            if (r12 == 0) goto Lba
            int r12 = in.swiggy.android.widget.discovery.card.compose.k.f70407h
            androidx.compose.runtime.h1 r12 = r11.f70275f
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lba
            androidx.compose.runtime.h1 r12 = r11.f70276g
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lba
            androidx.compose.runtime.y2 r12 = r11.f70277h
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lba
            androidx.compose.runtime.h1 r12 = r11.f70278i
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto Lba
            int r12 = r2.size()
            if (r12 >= r5) goto L70
            goto Lba
        L70:
            long r7 = java.lang.System.currentTimeMillis()
            androidx.compose.runtime.h1 r12 = r11.f70279j
            java.lang.Object r12 = r12.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            long r9 = r12.longValue()
            long r7 = r7 - r9
            long r9 = r4.q
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 >= 0) goto L93
            long r9 = r9 - r7
            r11.f70271a = r7
            r11.b = r6
            java.lang.Object r12 = kotlinx.coroutines.n.l(r9, r11)
            if (r12 != r0) goto L93
            goto Lb9
        L93:
            long r9 = r4.p
            r11.f70271a = r7
            r11.b = r5
            java.lang.Object r12 = kotlinx.coroutines.n.l(r9, r11)
            if (r12 != r0) goto La0
            goto Lb9
        La0:
            androidx.compose.foundation.lazy.d0 r12 = r11.f70274e
            androidx.compose.foundation.lazy.z r1 = r12.f3759e
            int r1 = r1.a()
            int r1 = r1 + r6
            int r9 = r2.size()
            int r1 = r1 % r9
            r11.f70271a = r7
            r11.b = r3
            r9 = 0
            java.lang.Object r12 = r12.f(r1, r9, r11)
            if (r12 != r0) goto L93
        Lb9:
            return r0
        Lba:
            kotlin.Unit r11 = kotlin.Unit.f87273a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.discovery.card.compose.DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
