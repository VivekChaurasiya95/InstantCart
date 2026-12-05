package com.mixpanel.android.sessionreplay.services;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "com.mixpanel.android.sessionreplay.services.FlushService$start$1", f = "FlushService.kt", l = {58, 175, 61}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class FlushService$start$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f23752a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f23754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f23755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlushService$start$1(a aVar, d dVar) {
        super(2, dVar);
        this.f23755e = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        FlushService$start$1 flushService$start$1 = new FlushService$start$1(this.f23755e, dVar);
        flushService$start$1.f23754d = obj;
        return flushService$start$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlushService$start$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c A[PHI: r1
  0x005c: PHI (r1v7 kotlinx.coroutines.d0) = (r1v9 kotlinx.coroutines.d0), (r1v13 kotlinx.coroutines.d0) binds: [B:20:0x0059, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0064 -> B:17:0x0044). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0089 -> B:34:0x008a). Please report as a decompilation issue!!! */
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
            int r1 = r11.f23753c
            com.mixpanel.android.sessionreplay.services.a r2 = r11.f23755e
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L34
            if (r1 == r4) goto L26
            if (r1 != r3) goto L20
            kotlinx.coroutines.sync.a r1 = r11.f23752a
            java.lang.Object r7 = r11.f23754d
            kotlinx.coroutines.d0 r7 = (kotlinx.coroutines.d0) r7
            kotlin.l.b(r12)     // Catch: java.lang.Throwable -> L1d
            goto L8a
        L1d:
            r11 = move-exception
            goto L91
        L20:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r11)
            return r6
        L26:
            com.mixpanel.android.sessionreplay.services.a r1 = r11.b
            kotlinx.coroutines.sync.a r7 = r11.f23752a
            java.lang.Object r8 = r11.f23754d
            kotlinx.coroutines.d0 r8 = (kotlinx.coroutines.d0) r8
            kotlin.l.b(r12)
            r12 = r7
            r7 = r8
            goto L79
        L34:
            java.lang.Object r1 = r11.f23754d
            kotlinx.coroutines.d0 r1 = (kotlinx.coroutines.d0) r1
            kotlin.l.b(r12)
            goto L5c
        L3c:
            kotlin.l.b(r12)
            java.lang.Object r12 = r11.f23754d
            kotlinx.coroutines.d0 r12 = (kotlinx.coroutines.d0) r12
            r1 = r12
        L44:
            boolean r12 = kotlinx.coroutines.n.u(r1)
            if (r12 == 0) goto L95
            long r7 = r2.f23768f
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r9
            r11.f23754d = r1
            r11.f23752a = r6
            r11.f23753c = r5
            java.lang.Object r12 = kotlinx.coroutines.n.l(r7, r11)
            if (r12 != r0) goto L5c
            goto L88
        L5c:
            boolean r12 = r2.f23764a
            if (r12 == 0) goto L66
            com.bumptech.glide.manager.a r12 = r2.b
            boolean r12 = r12.b
            if (r12 == 0) goto L44
        L66:
            kotlinx.coroutines.sync.c r12 = r2.f23774l
            r11.f23754d = r1
            r11.f23752a = r12
            r11.b = r2
            r11.f23753c = r4
            java.lang.Object r7 = r12.a(r11)
            if (r7 != r0) goto L77
            goto L88
        L77:
            r7 = r1
            r1 = r2
        L79:
            r11.f23754d = r7     // Catch: java.lang.Throwable -> L8f
            r11.f23752a = r12     // Catch: java.lang.Throwable -> L8f
            r11.b = r6     // Catch: java.lang.Throwable -> L8f
            r11.f23753c = r3     // Catch: java.lang.Throwable -> L8f
            r8 = 0
            java.lang.Object r1 = com.mixpanel.android.sessionreplay.services.a.a(r1, r8, r11)     // Catch: java.lang.Throwable -> L8f
            if (r1 != r0) goto L89
        L88:
            return r0
        L89:
            r1 = r12
        L8a:
            r1.e(r6)
            r1 = r7
            goto L44
        L8f:
            r11 = move-exception
            r1 = r12
        L91:
            r1.e(r6)
            throw r11
        L95:
            kotlin.Unit r11 = kotlin.Unit.f87273a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.sessionreplay.services.FlushService$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
