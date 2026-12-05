package androidx.compose.runtime.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.n;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.runtime.collection.ScatterSetWrapper$iterator$1", f = "ScatterSetWrapper.kt", l = {31}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlin/sequences/n;", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {2, 1, 0})
final class ScatterSetWrapper$iterator$1 extends RestrictedSuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f6299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f6306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f6307k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScatterSetWrapper$iterator$1(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f6307k = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScatterSetWrapper$iterator$1 scatterSetWrapper$iterator$1 = new ScatterSetWrapper$iterator$1(this.f6307k, dVar);
        scatterSetWrapper$iterator$1.f6306j = obj;
        return scatterSetWrapper$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScatterSetWrapper$iterator$1) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:23:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:14:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006a -> B:20:0x008a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0087 -> B:20:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f6305i
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2b
            if (r2 != r5) goto L24
            int r2 = r0.f6303g
            int r6 = r0.f6302f
            long r7 = r0.f6304h
            int r9 = r0.f6301e
            int r10 = r0.f6300d
            long[] r11 = r0.f6299c
            java.lang.Object[] r12 = r0.b
            java.lang.Object r13 = r0.f6306j
            kotlin.sequences.n r13 = (kotlin.sequences.n) r13
            kotlin.l.b(r21)
            goto L8a
        L24:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r0)
            r0 = 0
            return r0
        L2b:
            kotlin.l.b(r21)
            java.lang.Object r2 = r0.f6306j
            kotlin.sequences.n r2 = (kotlin.sequences.n) r2
            androidx.compose.runtime.collection.e r6 = r0.f6307k
            androidx.collection.q0 r6 = r6.f6312a
            java.lang.Object[] r7 = r6.b
            long[] r6 = r6.f2188a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L98
            r9 = r3
        L40:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L93
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = r3
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L61:
            if (r2 >= r6) goto L8d
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L8a
            int r14 = r9 << 3
            int r14 = r14 + r2
            r14 = r12[r14]
            r0.f6306j = r13
            r0.b = r12
            r0.f6299c = r11
            r0.f6300d = r10
            r0.f6301e = r9
            r0.f6304h = r7
            r0.f6302f = r6
            r0.f6303g = r2
            r0.f6305i = r5
            kotlin.coroutines.intrinsics.CoroutineSingletons r14 = r13.a(r14, r0)
            if (r14 != r1) goto L8a
            return r1
        L8a:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L61
        L8d:
            if (r6 != r4) goto L98
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L93:
            if (r9 == r8) goto L98
            int r9 = r9 + 1
            goto L40
        L98:
            kotlin.Unit r0 = kotlin.Unit.f87273a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.collection.ScatterSetWrapper$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
