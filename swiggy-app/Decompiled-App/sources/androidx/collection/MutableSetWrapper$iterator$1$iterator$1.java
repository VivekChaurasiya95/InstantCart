package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", l = {1188}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlin/sequences/n;", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {1, 9, 0})
final class MutableSetWrapper$iterator$1$iterator$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.n, kotlin.coroutines.d<? super Unit>, Object> {
    public n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f2077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f2078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f2085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r0 f2086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ n0 f2087m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableSetWrapper$iterator$1$iterator$1(r0 r0Var, n0 n0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2086l = r0Var;
        this.f2087m = n0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MutableSetWrapper$iterator$1$iterator$1 mutableSetWrapper$iterator$1$iterator$1 = new MutableSetWrapper$iterator$1$iterator$1(this.f2086l, this.f2087m, dVar);
        mutableSetWrapper$iterator$1$iterator$1.f2085k = obj;
        return mutableSetWrapper$iterator$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutableSetWrapper$iterator$1$iterator$1) create((kotlin.sequences.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:23:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:20:0x0096). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0093 -> B:20:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f2084j
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2d
            if (r2 != r5) goto L26
            int r2 = r0.f2082h
            int r6 = r0.f2081g
            long r7 = r0.f2083i
            int r9 = r0.f2080f
            int r10 = r0.f2079e
            long[] r11 = r0.f2078d
            androidx.collection.r0 r12 = r0.f2077c
            androidx.collection.n0 r13 = r0.b
            java.lang.Object r14 = r0.f2085k
            kotlin.sequences.n r14 = (kotlin.sequences.n) r14
            kotlin.l.b(r22)
            goto L96
        L26:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r0)
            r0 = 0
            return r0
        L2d:
            kotlin.l.b(r22)
            java.lang.Object r2 = r0.f2085k
            kotlin.sequences.n r2 = (kotlin.sequences.n) r2
            androidx.collection.r0 r6 = r0.f2086l
            androidx.collection.q0 r7 = r6.b
            long[] r7 = r7.f2188a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La6
            androidx.collection.n0 r9 = r0.f2087m
            r10 = 0
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto La1
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = 0
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r2 >= r6) goto L99
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L96
            int r15 = r9 << 3
            int r15 = r15 + r2
            r13.b = r15
            androidx.collection.q0 r3 = r12.b
            java.lang.Object[] r3 = r3.b
            r3 = r3[r15]
            r0.f2085k = r14
            r0.b = r13
            r0.f2077c = r12
            r0.f2078d = r11
            r0.f2079e = r10
            r0.f2080f = r9
            r0.f2083i = r7
            r0.f2081g = r6
            r0.f2082h = r2
            r0.f2084j = r5
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = r14.a(r3, r0)
            if (r3 != r1) goto L96
            return r1
        L96:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L65
        L99:
            if (r6 != r4) goto La6
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        La1:
            if (r10 == r8) goto La6
            int r10 = r10 + 1
            goto L42
        La6:
            kotlin.Unit r0 = kotlin.Unit.f87273a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableSetWrapper$iterator$1$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
