package in.swiggy.android.feature.chatbubble.v2.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.chatbubble.v2.ui.FloatyChatBubbleKt$FloatyChatBubble$2$1", f = "FloatyChatBubble.kt", l = {136, 140, 141, 142}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatyChatBubbleKt$FloatyChatBubble$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47941a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f47942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f47943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f47944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f47945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f47946g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyChatBubbleKt$FloatyChatBubble$2$1(String str, androidx.compose.animation.core.b bVar, h1 h1Var, y2 y2Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47942c = str;
        this.f47943d = bVar;
        this.f47944e = h1Var;
        this.f47945f = y2Var;
        this.f47946g = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatyChatBubbleKt$FloatyChatBubble$2$1(this.f47942c, this.f47943d, this.f47944e, this.f47945f, this.f47946g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatyChatBubbleKt$FloatyChatBubble$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b A[PHI: r1
  0x007b: PHI (r1v7 int) = (r1v4 int), (r1v5 int), (r1v11 int) binds: [B:29:0x0076, B:37:0x00a0, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[PHI: r1
  0x0086: PHI (r1v6 int) = (r1v7 int), (r1v9 int) binds: [B:31:0x0083, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0093 A[PHI: r1
  0x0093: PHI (r1v5 int) = (r1v6 int), (r1v10 int) binds: [B:34:0x0090, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a0 -> B:30:0x007b). Please report as a decompilation issue!!! */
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
            int r1 = r10.b
            r2 = 0
            androidx.compose.runtime.h1 r3 = r10.f47946g
            r4 = 4
            r5 = 3
            r6 = 2
            androidx.compose.animation.core.b r7 = r10.f47943d
            r8 = 1
            if (r1 == 0) goto L37
            if (r1 == r8) goto L31
            if (r1 == r6) goto L2b
            if (r1 == r5) goto L24
            if (r1 != r4) goto L1d
            int r1 = r10.f47941a
            kotlin.l.b(r11)
            goto L7b
        L1d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r10)
            r10 = 0
            return r10
        L24:
            int r1 = r10.f47941a
            kotlin.l.b(r11)
            goto L93
        L2b:
            int r1 = r10.f47941a
            kotlin.l.b(r11)
            goto L86
        L31:
            int r1 = r10.f47941a
            kotlin.l.b(r11)
            goto L74
        L37:
            kotlin.l.b(r11)
            java.lang.String r11 = r10.f47942c
            if (r11 == 0) goto L5d
            androidx.compose.runtime.h1 r11 = r10.f47944e
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L5d
            androidx.compose.runtime.y2 r11 = r10.f47945f
            java.lang.Object r11 = r11.getValue()
            in.swiggy.android.commonsFeature.floatingbubble.b r11 = (in.swiggy.android.commonsFeature.floatingbubble.b) r11
            if (r11 == 0) goto L5b
            boolean r11 = r11.f32070l
            if (r11 != r8) goto L5b
            goto L5d
        L5b:
            r1 = r8
            goto L5f
        L5d:
            r11 = 0
            r1 = r11
        L5f:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r3.setValue(r11)
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r2)
            r10.f47941a = r1
            r10.b = r8
            java.lang.Object r11 = r7.f(r11, r10)
            if (r11 != r0) goto L74
            goto La2
        L74:
            if (r1 == 0) goto La3
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r3.setValue(r11)
        L7b:
            r10.f47941a = r1
            r10.b = r6
            java.lang.Object r11 = in.swiggy.android.feature.chatbubble.v2.ui.c.f(r7, r10)
            if (r11 != r0) goto L86
            goto La2
        L86:
            r10.f47941a = r1
            r10.b = r5
            r8 = 100
            java.lang.Object r11 = kotlinx.coroutines.n.l(r8, r10)
            if (r11 != r0) goto L93
            goto La2
        L93:
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r2)
            r10.f47941a = r1
            r10.b = r4
            java.lang.Object r11 = r7.f(r11, r10)
            if (r11 != r0) goto L7b
        La2:
            return r0
        La3:
            kotlin.Unit r10 = kotlin.Unit.f87273a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.chatbubble.v2.ui.FloatyChatBubbleKt$FloatyChatBubble$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
