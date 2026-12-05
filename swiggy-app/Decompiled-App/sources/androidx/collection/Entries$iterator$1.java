package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.collection.Entries$iterator$1", f = "ScatterMap.kt", l = {1414}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"K", "V", "Lkotlin/sequences/n;", "", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {1, 9, 0})
final class Entries$iterator$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.n, kotlin.coroutines.d<? super Unit>, Object> {
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f2052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2058i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2059j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f2060k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Entries$iterator$1(j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2060k = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        Entries$iterator$1 entries$iterator$1 = new Entries$iterator$1(this.f2060k, dVar);
        entries$iterator$1.f2059j = obj;
        return entries$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Entries$iterator$1) create((kotlin.sequences.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006a -> B:20:0x009a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0097 -> B:21:0x009d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b0 -> B:26:0x00b5). Please report as a decompilation issue!!! */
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
            int r2 = r0.f2058i
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2c
            if (r2 != r5) goto L25
            int r2 = r0.f2056g
            int r6 = r0.f2055f
            long r7 = r0.f2057h
            int r9 = r0.f2054e
            int r10 = r0.f2053d
            long[] r11 = r0.f2052c
            androidx.collection.j r12 = r0.b
            java.lang.Object r13 = r0.f2059j
            kotlin.sequences.n r13 = (kotlin.sequences.n) r13
            kotlin.l.b(r21)
            goto L9a
        L25:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r0)
            r0 = 0
            return r0
        L2c:
            kotlin.l.b(r21)
            java.lang.Object r2 = r0.f2059j
            kotlin.sequences.n r2 = (kotlin.sequences.n) r2
            androidx.collection.j r6 = r0.f2060k
            androidx.collection.p0 r7 = r6.b
            long[] r7 = r7.f2182a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto Lbf
            r9 = r3
        L3f:
            r10 = r7[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto Lb0
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r12
            r12 = r6
            r6 = r13
            r13 = r2
            r2 = r3
            r18 = r10
            r11 = r7
            r10 = r8
            r7 = r18
        L61:
            if (r2 >= r6) goto La4
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L9a
            int r14 = r9 << 3
            int r14 = r14 + r2
            androidx.collection.x r15 = new androidx.collection.x
            r16 = r4
            androidx.collection.p0 r4 = r12.b
            java.lang.Object[] r5 = r4.b
            r5 = r5[r14]
            java.lang.Object[] r4 = r4.f2183c
            r4 = r4[r14]
            r15.<init>(r3, r5, r4)
            r0.f2059j = r13
            r0.b = r12
            r0.f2052c = r11
            r0.f2053d = r10
            r0.f2054e = r9
            r0.f2057h = r7
            r0.f2055f = r6
            r0.f2056g = r2
            r4 = 1
            r0.f2058i = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = r13.a(r15, r0)
            if (r5 != r1) goto L9d
            return r1
        L9a:
            r16 = r4
            r4 = r5
        L9d:
            long r7 = r7 >> r16
            int r2 = r2 + r4
            r5 = r4
            r4 = r16
            goto L61
        La4:
            r18 = r5
            r5 = r4
            r4 = r18
            if (r6 != r5) goto Lbf
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r13
            goto Lb5
        Lb0:
            r18 = r5
            r5 = r4
            r4 = r18
        Lb5:
            if (r9 == r8) goto Lbf
            int r9 = r9 + 1
            r18 = r5
            r5 = r4
            r4 = r18
            goto L3f
        Lbf:
            kotlin.Unit r0 = kotlin.Unit.f87273a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.Entries$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
