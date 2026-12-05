package kotlinx.coroutines;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {1003, RibbonData.CONTENT_MODE_IMAGE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/n;", "Lkotlinx/coroutines/g1;", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {2, 2, 0})
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.n, kotlin.coroutines.d<? super Unit>, Object> {
    public p1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f87698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f87702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m1 f87703h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(kotlin.coroutines.d dVar, m1 m1Var) {
        super(2, dVar);
        this.f87703h = m1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(dVar, this.f87703h);
        jobSupport$children$1.f87702g = obj;
        return jobSupport$children$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JobSupport$children$1) create((kotlin.sequences.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0068 -> B:27:0x0082). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:27:0x0082). Please report as a decompilation issue!!! */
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
            java.lang.Object r0 = r8.f87702g
            kotlin.sequences.n r0 = (kotlin.sequences.n) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.f87701f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L27
            if (r2 == r4) goto L23
            if (r2 != r3) goto L1d
            int r2 = r8.f87700e
            int r4 = r8.f87699d
            kotlinx.coroutines.r r5 = r8.f87698c
            kotlinx.coroutines.p1 r6 = r8.b
            kotlin.l.b(r9)
            goto L82
        L1d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            return r5
        L23:
            kotlin.l.b(r9)
            goto L87
        L27:
            kotlin.l.b(r9)
            kotlinx.coroutines.m1 r9 = r8.f87703h
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.m1.f88162a
            java.lang.Object r9 = r2.get(r9)
            boolean r2 = r9 instanceof kotlinx.coroutines.r
            if (r2 == 0) goto L45
            kotlinx.coroutines.r r9 = (kotlinx.coroutines.r) r9
            kotlinx.coroutines.m1 r9 = r9.f88181e
            r8.f87702g = r5
            r8.f87701f = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = r0.a(r9, r8)
            if (r8 != r1) goto L87
            goto L81
        L45:
            boolean r2 = r9 instanceof kotlinx.coroutines.d1
            if (r2 == 0) goto L87
            kotlinx.coroutines.d1 r9 = (kotlinx.coroutines.d1) r9
            kotlinx.coroutines.p1 r9 = r9.c()
            if (r9 == 0) goto L87
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.internal.i.f88117a
            java.lang.Object r2 = r2.get(r9)
            r2.getClass()
            kotlinx.coroutines.internal.i r2 = (kotlinx.coroutines.internal.i) r2
            r4 = 0
            r6 = r9
            r5 = r2
            r2 = r4
        L60:
            boolean r9 = r5.equals(r6)
            if (r9 != 0) goto L87
            boolean r9 = r5 instanceof kotlinx.coroutines.r
            if (r9 == 0) goto L82
            r9 = r5
            kotlinx.coroutines.r r9 = (kotlinx.coroutines.r) r9
            kotlinx.coroutines.m1 r7 = r9.f88181e
            r8.f87702g = r0
            r8.b = r6
            r8.f87698c = r9
            r8.f87699d = r4
            r8.f87700e = r2
            r8.f87701f = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = r0.a(r7, r8)
            if (r9 != r1) goto L82
        L81:
            return r1
        L82:
            kotlinx.coroutines.internal.i r5 = r5.g()
            goto L60
        L87:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
