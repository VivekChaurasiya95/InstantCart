package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuStandardCartFooterContent$1$1", f = "MenuCartFooter.kt", l = {636}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuStandardCartFooterContent$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.animation.core.b f34201a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f9 f34204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f34205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34206g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuStandardCartFooterContent$1$1(f9 f9Var, float f2, androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34204e = f9Var;
        this.f34205f = f2;
        this.f34206g = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuStandardCartFooterContent$1$1(this.f34204e, this.f34205f, this.f34206g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuStandardCartFooterContent$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:0x008a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0088 -> B:18:0x008b). Please report as a decompilation issue!!! */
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
            int r1 = r12.f34203d
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L19
            int r1 = r12.f34202c
            java.util.Iterator r5 = r12.b
            androidx.compose.animation.core.b r6 = r12.f34201a
            kotlin.l.b(r13)
            r10 = r12
            r13 = r5
            r5 = r6
            goto L8b
        L19:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r12)
            return r4
        L1f:
            kotlin.l.b(r13)
            in.swiggy.android.compose.screen.host.f9 r13 = r12.f34204e
            int r13 = r13.f34924h
            if (r13 != 0) goto L2b
            kotlin.Unit r12 = kotlin.Unit.f87273a
            return r12
        L2b:
            float r13 = r12.f34205f
            float r1 = -r13
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r1)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r13)
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r1)
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r13)
            java.lang.Float r13 = new java.lang.Float
            r8 = 0
            r13.<init>(r8)
            java.lang.Float[] r13 = new java.lang.Float[]{r5, r6, r7, r1, r13}
            java.util.List r13 = kotlin.collections.a0.j(r13)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            androidx.compose.animation.core.b r1 = r12.f34206g
            r5 = r1
            r1 = r3
        L5a:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto L8d
            java.lang.Object r6 = r13.next()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r7 = r6
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r7)
            r7 = 45
            r8 = 6
            androidx.compose.animation.core.w1 r7 = androidx.compose.animation.core.c.i(r7, r3, r4, r8)
            r12.f34201a = r5
            r12.b = r13
            r12.f34202c = r1
            r12.f34203d = r2
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = androidx.compose.animation.core.b.c(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L8b
            return r0
        L8b:
            r12 = r10
            goto L5a
        L8d:
            kotlin.Unit r12 = kotlin.Unit.f87273a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuStandardCartFooterContent$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
