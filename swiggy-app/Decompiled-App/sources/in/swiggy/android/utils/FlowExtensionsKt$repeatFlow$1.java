package in.swiggy.android.utils;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.FlowExtensionsKt$repeatFlow$1", f = "FlowExtensions.kt", l = {20, 22}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/n;", "", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {2, 2, 0})
final class FlowExtensionsKt$repeatFlow$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67961a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f67962c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtensionsKt$repeatFlow$1(TimeUnit timeUnit, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67962c = timeUnit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FlowExtensionsKt$repeatFlow$1 flowExtensionsKt$repeatFlow$1 = new FlowExtensionsKt$repeatFlow$1(this.f67962c, dVar);
        flowExtensionsKt$repeatFlow$1.b = obj;
        return flowExtensionsKt$repeatFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlowExtensionsKt$repeatFlow$1) create((kotlinx.coroutines.channels.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004c -> B:11:0x001f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.b
            kotlinx.coroutines.channels.n r0 = (kotlinx.coroutines.channels.n) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r7.f67961a
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1c
            if (r2 == r4) goto L18
            if (r2 != r3) goto L11
            goto L1c
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r7)
            r7 = 0
            return r7
        L18:
            kotlin.l.b(r8)
            goto L3c
        L1c:
            kotlin.l.b(r8)
        L1f:
            r8 = r0
            kotlinx.coroutines.channels.m r8 = (kotlinx.coroutines.channels.m) r8
            kotlinx.coroutines.channels.b r8 = r8.f87766d
            boolean r8 = r8.y()
            if (r8 != 0) goto L4f
            r7.b = r0
            r7.f67961a = r4
            r8 = r0
            kotlinx.coroutines.channels.m r8 = (kotlinx.coroutines.channels.m) r8
            kotlinx.coroutines.channels.b r8 = r8.f87766d
            java.lang.String r2 = ""
            java.lang.Object r8 = r8.n(r2, r7)
            if (r8 != r1) goto L3c
            goto L4e
        L3c:
            r5 = 4000(0xfa0, double:1.9763E-320)
            java.util.concurrent.TimeUnit r8 = r7.f67962c
            long r5 = r8.toMillis(r5)
            r7.b = r0
            r7.f67961a = r3
            java.lang.Object r8 = kotlinx.coroutines.n.l(r5, r7)
            if (r8 != r1) goto L1f
        L4e:
            return r1
        L4f:
            kotlin.Unit r7 = kotlin.Unit.f87273a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.utils.FlowExtensionsKt$repeatFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
