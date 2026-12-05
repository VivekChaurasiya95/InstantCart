package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1", f = "SnapshotFlow.kt", l = {476, 479, 484}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 1, 0})
final class SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.v f6267a;
    public kotlinx.coroutines.channels.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f6270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f6271f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1(Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f6271f = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1 snapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1(this.f6271f, dVar);
        snapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1.f6270e = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078 A[Catch: all -> 0x0020, PHI: r1 r5 r7 r8
  0x0078: PHI (r1v3 java.lang.Object) = (r1v2 java.lang.Object), (r1v7 java.lang.Object) binds: [B:23:0x0075, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0078: PHI (r5v7 ??) = (r5v10 ??), (r5v11 ??) binds: [B:23:0x0075, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0078: PHI (r7v4 ??) = (r7v7 ??), (r7v8 ??) binds: [B:23:0x0075, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0078: PHI (r8v3 kotlinx.coroutines.flow.h) = (r8v2 kotlinx.coroutines.flow.h), (r8v7 kotlinx.coroutines.flow.h) binds: [B:23:0x0075, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0020, blocks: (B:15:0x0033, B:25:0x0078, B:22:0x0067, B:27:0x0082, B:8:0x001c), top: B:42:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:15:0x0033, B:25:0x0078, B:22:0x0067, B:27:0x0082, B:8:0x001c), top: B:42:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0093  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.runtime.m2] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.channels.e] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlinx.coroutines.channels.e] */
    /* JADX WARN: Type inference failed for: r5v7, types: [kotlinx.coroutines.channels.e] */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.appcompat.app.v] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.appcompat.app.v] */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.appcompat.app.v] */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.appcompat.app.v] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0080 -> B:22:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0093 -> B:22:0x0067). Please report as a decompilation issue!!! */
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
            int r1 = r10.f6269d
            kotlin.jvm.functions.Function0 r2 = r10.f6271f
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L37
            if (r1 == r5) goto L12
            if (r1 == r4) goto L29
            if (r1 != r3) goto L23
        L12:
            java.lang.Object r1 = r10.f6268c
            kotlinx.coroutines.channels.e r5 = r10.b
            androidx.appcompat.app.v r7 = r10.f6267a
            java.lang.Object r8 = r10.f6270e
            kotlinx.coroutines.flow.h r8 = (kotlinx.coroutines.flow.h) r8
            kotlin.l.b(r11)     // Catch: java.lang.Throwable -> L20
            goto L67
        L20:
            r10 = move-exception
            goto L97
        L23:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r10)
            return r6
        L29:
            java.lang.Object r1 = r10.f6268c
            kotlinx.coroutines.channels.e r5 = r10.b
            androidx.appcompat.app.v r7 = r10.f6267a
            java.lang.Object r8 = r10.f6270e
            kotlinx.coroutines.flow.h r8 = (kotlinx.coroutines.flow.h) r8
            kotlin.l.b(r11)     // Catch: java.lang.Throwable -> L20
            goto L78
        L37:
            kotlin.l.b(r11)
            java.lang.Object r11 = r10.f6270e
            r8 = r11
            kotlinx.coroutines.flow.h r8 = (kotlinx.coroutines.flow.h) r8
            androidx.appcompat.app.v r7 = new androidx.appcompat.app.v
            r11 = 0
            r7.<init>(r3, r11)
            androidx.compose.runtime.k2 r11 = new androidx.compose.runtime.k2
            r11.<init>()
            r7.b = r11
            r11 = 6
            kotlinx.coroutines.channels.b r11 = kotlinx.coroutines.channels.l.a(r5, r11, r6)
            java.lang.Object r1 = r7.w(r11, r2)     // Catch: java.lang.Throwable -> L95
            r10.f6270e = r8     // Catch: java.lang.Throwable -> L95
            r10.f6267a = r7     // Catch: java.lang.Throwable -> L95
            r10.b = r11     // Catch: java.lang.Throwable -> L95
            r10.f6268c = r1     // Catch: java.lang.Throwable -> L95
            r10.f6269d = r5     // Catch: java.lang.Throwable -> L95
            java.lang.Object r5 = r8.emit(r1, r10)     // Catch: java.lang.Throwable -> L95
            if (r5 != r0) goto L66
            goto L92
        L66:
            r5 = r11
        L67:
            r10.f6270e = r8     // Catch: java.lang.Throwable -> L20
            r10.f6267a = r7     // Catch: java.lang.Throwable -> L20
            r10.b = r5     // Catch: java.lang.Throwable -> L20
            r10.f6268c = r1     // Catch: java.lang.Throwable -> L20
            r10.f6269d = r4     // Catch: java.lang.Throwable -> L20
            java.lang.Object r11 = r5.l(r10)     // Catch: java.lang.Throwable -> L20
            if (r11 != r0) goto L78
            goto L92
        L78:
            java.lang.Object r11 = r7.w(r5, r2)     // Catch: java.lang.Throwable -> L20
            boolean r9 = kotlin.jvm.internal.Intrinsics.e(r11, r1)     // Catch: java.lang.Throwable -> L20
            if (r9 != 0) goto L67
            r10.f6270e = r8     // Catch: java.lang.Throwable -> L20
            r10.f6267a = r7     // Catch: java.lang.Throwable -> L20
            r10.b = r5     // Catch: java.lang.Throwable -> L20
            r10.f6268c = r11     // Catch: java.lang.Throwable -> L20
            r10.f6269d = r3     // Catch: java.lang.Throwable -> L20
            java.lang.Object r1 = r8.emit(r11, r10)     // Catch: java.lang.Throwable -> L20
            if (r1 != r0) goto L93
        L92:
            return r0
        L93:
            r1 = r11
            goto L67
        L95:
            r10 = move-exception
            r5 = r11
        L97:
            java.lang.Object r11 = r7.b
            androidx.compose.runtime.m2 r11 = (androidx.compose.runtime.m2) r11
            if (r11 == 0) goto La0
            r11.e(r5)
        La0:
            java.lang.Object r11 = r7.b
            androidx.compose.runtime.m2 r11 = (androidx.compose.runtime.m2) r11
            if (r11 == 0) goto La7
            goto Lac
        La7:
            java.lang.String r0 = "Called dispose on a manager that has been disposed of"
            androidx.compose.runtime.s1.b(r0)
        Lac:
            r11.c()
            r7.b = r6
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
