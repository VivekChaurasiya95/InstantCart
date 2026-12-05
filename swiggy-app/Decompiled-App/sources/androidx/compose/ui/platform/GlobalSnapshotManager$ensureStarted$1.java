package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", f = "GlobalSnapshotManager.android.kt", l = {64}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class GlobalSnapshotManager$ensureStarted$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.channels.e f7956a;
    public kotlinx.coroutines.channels.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.b f7958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalSnapshotManager$ensureStarted$1(kotlinx.coroutines.channels.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f7958d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlobalSnapshotManager$ensureStarted$1(this.f7958d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalSnapshotManager$ensureStarted$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0032, B:19:0x003a, B:20:0x0048, B:26:0x0056, B:14:0x0025, B:28:0x0059, B:30:0x005e, B:31:0x005f, B:13:0x001f, B:21:0x0049, B:23:0x004f), top: B:43:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004f A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #2 {, blocks: (B:21:0x0049, B:23:0x004f), top: B:47:0x0049, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0059 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0032, B:19:0x003a, B:20:0x0048, B:26:0x0056, B:14:0x0025, B:28:0x0059, B:30:0x005e, B:31:0x005f, B:13:0x001f, B:21:0x0049, B:23:0x004f), top: B:43:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002f -> B:17:0x0032). Please report as a decompilation issue!!! */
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
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.f7957c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L14
            kotlinx.coroutines.channels.a r1 = r7.b
            kotlinx.coroutines.channels.e r4 = r7.f7956a
            kotlin.l.b(r8)     // Catch: java.lang.Throwable -> L12
            goto L32
        L12:
            r7 = move-exception
            goto L66
        L14:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r7)
            return r2
        L1a:
            kotlin.l.b(r8)
            kotlinx.coroutines.channels.b r4 = r7.f7958d
            kotlinx.coroutines.channels.a r8 = new kotlinx.coroutines.channels.a     // Catch: java.lang.Throwable -> L12
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L12
            r1 = r8
        L25:
            r7.f7956a = r4     // Catch: java.lang.Throwable -> L12
            r7.b = r1     // Catch: java.lang.Throwable -> L12
            r7.f7957c = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L12
            if (r8 != r0) goto L32
            return r0
        L32:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L60
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L12
            kotlin.Unit r8 = (kotlin.Unit) r8     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicBoolean r8 = androidx.compose.ui.platform.n1.b     // Catch: java.lang.Throwable -> L12
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = androidx.compose.runtime.snapshots.m.f6749c     // Catch: java.lang.Throwable -> L12
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L12
            androidx.compose.runtime.snapshots.a r6 = androidx.compose.runtime.snapshots.m.f6756j     // Catch: java.lang.Throwable -> L5d
            androidx.collection.q0 r6 = r6.f6699h     // Catch: java.lang.Throwable -> L5d
            if (r6 == 0) goto L56
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> L5d
            if (r6 != r3) goto L56
            r5 = r3
        L56:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L25
            androidx.compose.runtime.snapshots.m.a()     // Catch: java.lang.Throwable -> L12
            goto L25
        L5d:
            r7 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            throw r7     // Catch: java.lang.Throwable -> L12
        L60:
            r4.e(r2)
            kotlin.Unit r7 = kotlin.Unit.f87273a
            return r7
        L66:
            throw r7     // Catch: java.lang.Throwable -> L67
        L67:
            r8 = move-exception
            boolean r0 = r7 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto L6f
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L6f:
            if (r2 != 0) goto L77
            java.lang.String r0 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r2 = kotlinx.coroutines.f.a(r0, r7)
        L77:
            r4.e(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
