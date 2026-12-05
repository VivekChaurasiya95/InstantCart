package org.mobilenativefoundation.store.cache5;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.cache5.LocalCache$AccessQueue$iterator$1", f = "LocalCache.kt", l = {1739}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "K", "V", "Lkotlin/sequences/n;", "Lorg/mobilenativefoundation/store/cache5/m;", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {2, 0, 0})
final class LocalCache$AccessQueue$iterator$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.n, kotlin.coroutines.d<? super Unit>, Object> {
    public m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f90383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f90384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f90385e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalCache$AccessQueue$iterator$1(c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f90385e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LocalCache$AccessQueue$iterator$1 localCache$AccessQueue$iterator$1 = new LocalCache$AccessQueue$iterator$1(this.f90385e, dVar);
        localCache$AccessQueue$iterator$1.f90384d = obj;
        return localCache$AccessQueue$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalCache$AccessQueue$iterator$1) create((kotlin.sequences.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0039 -> B:16:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            org.mobilenativefoundation.store.cache5.c r0 = r6.f90385e
            org.mobilenativefoundation.store.cache5.m r0 = r0.b
            org.mobilenativefoundation.store.cache5.b r0 = (org.mobilenativefoundation.store.cache5.b) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.f90383c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L20
            if (r2 != r4) goto L1a
            org.mobilenativefoundation.store.cache5.m r2 = r6.b
            java.lang.Object r5 = r6.f90384d
            kotlin.sequences.n r5 = (kotlin.sequences.n) r5
            kotlin.l.b(r7)
            goto L3c
        L1a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r6)
            return r3
        L20:
            kotlin.l.b(r7)
            java.lang.Object r7 = r6.f90384d
            kotlin.sequences.n r7 = (kotlin.sequences.n) r7
            org.mobilenativefoundation.store.cache5.m r2 = r0.b
            if (r2 != r0) goto L2c
            r2 = r3
        L2c:
            r5 = r7
        L2d:
            if (r2 == 0) goto L46
            r6.f90384d = r5
            r6.b = r2
            r6.f90383c = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r5.a(r2, r6)
            if (r7 != r1) goto L3c
            return r1
        L3c:
            org.mobilenativefoundation.store.cache5.m r7 = r2.g()
            if (r7 != r0) goto L44
            r2 = r3
            goto L2d
        L44:
            r2 = r7
            goto L2d
        L46:
            kotlin.Unit r6 = kotlin.Unit.f87273a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mobilenativefoundation.store.cache5.LocalCache$AccessQueue$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
