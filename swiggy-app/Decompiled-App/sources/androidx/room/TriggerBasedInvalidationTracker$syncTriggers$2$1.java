package androidx.room;

import androidx.compose.runtime.t0;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 309}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/d0;", "connection", "", "<anonymous>", "(Landroidx/room/d0;)V"}, k = 3, mv = {2, 0, 0})
final class TriggerBasedInvalidationTracker$syncTriggers$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11664a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f11665c;

    /* JADX INFO: renamed from: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1", f = "InvalidationTracker.kt", l = {313, 314}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/room/c0;", "", "<anonymous>", "(Landroidx/room/c0;)V"}, k = 3, mv = {2, 0, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<c0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ObservedTableStates$ObserveOp[] f11666a;
        public g0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d0 f11667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11670f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11671g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ ObservedTableStates$ObserveOp[] f11672h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ g0 f11673i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ d0 f11674j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ObservedTableStates$ObserveOp[] observedTableStates$ObserveOpArr, g0 g0Var, d0 d0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f11672h = observedTableStates$ObserveOpArr;
            this.f11673i = g0Var;
            this.f11674j = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f11672h, this.f11673i, this.f11674j, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((c0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0033  */
        /* JADX WARN: Code duplicated, block: B:26:0x0077  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:27:0x0078). Please report as a decompilation issue!!! */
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
                int r1 = r12.f11671g
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto Ld
                if (r1 != r3) goto L1d
            Ld:
                int r1 = r12.f11670f
                int r5 = r12.f11669e
                int r6 = r12.f11668d
                androidx.room.d0 r7 = r12.f11667c
                androidx.room.g0 r8 = r12.b
                androidx.room.ObservedTableStates$ObserveOp[] r9 = r12.f11666a
                kotlin.l.b(r13)
                goto L5c
            L1d:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r12)
                return r2
            L23:
                kotlin.l.b(r13)
                androidx.room.ObservedTableStates$ObserveOp[] r13 = r12.f11672h
                int r1 = r13.length
                r5 = 0
                androidx.room.g0 r6 = r12.f11673i
                androidx.room.d0 r7 = r12.f11674j
                r9 = r13
                r13 = r5
                r8 = r6
            L31:
                if (r5 >= r1) goto L7a
                r6 = r9[r5]
                int r10 = r13 + 1
                int[] r11 = androidx.room.f0.f11803a
                int r6 = r6.ordinal()
                r6 = r11[r6]
                if (r6 == r4) goto L77
                if (r6 == r3) goto L62
                r11 = 3
                if (r6 != r11) goto L5e
                r12.f11666a = r9
                r12.b = r8
                r12.f11667c = r7
                r12.f11668d = r10
                r12.f11669e = r5
                r12.f11670f = r1
                r12.f11671g = r3
                java.lang.Object r13 = androidx.room.g0.d(r8, r7, r13, r12)
                if (r13 != r0) goto L5b
                goto L76
            L5b:
                r6 = r10
            L5c:
                r13 = r6
                goto L78
            L5e:
                androidx.work.impl.model.p.j()
                return r2
            L62:
                r12.f11666a = r9
                r12.b = r8
                r12.f11667c = r7
                r12.f11668d = r10
                r12.f11669e = r5
                r12.f11670f = r1
                r12.f11671g = r4
                java.lang.Object r13 = androidx.room.g0.c(r8, r7, r13, r12)
                if (r13 != r0) goto L5b
            L76:
                return r0
            L77:
                r13 = r10
            L78:
                int r5 = r5 + r4
                goto L31
            L7a:
                kotlin.Unit r12 = kotlin.Unit.f87273a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1(g0 g0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f11665c = g0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this.f11665c, dVar);
        triggerBasedInvalidationTracker$syncTriggers$2$1.b = obj;
        return triggerBasedInvalidationTracker$syncTriggers$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a5, code lost:
    
        if (r2.a(r5, r7, r19) == r1) goto L47;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        d0 d0Var;
        Object objC;
        ObservedTableStates$ObserveOp[] observedTableStates$ObserveOpArr;
        ObservedTableStates$ObserveOp observedTableStates$ObserveOp;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f11664a;
        boolean z = true;
        if (i2 == 0) {
            kotlin.l.b(obj);
            d0Var = (d0) this.b;
            this.b = d0Var;
            this.f11664a = 1;
            objC = d0Var.c(this);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            d0Var = (d0) this.b;
            kotlin.l.b(obj);
            objC = obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        if (((Boolean) objC).booleanValue()) {
            return Unit.f87273a;
        }
        g0 g0Var = this.f11665c;
        t0 t0Var = g0Var.f11811h;
        long[] jArr = (long[]) t0Var.f6799c;
        ReentrantLock reentrantLock = (ReentrantLock) t0Var.b;
        reentrantLock.lock();
        try {
            if (t0Var.f6798a) {
                boolean z2 = false;
                t0Var.f6798a = false;
                int length = jArr.length;
                observedTableStates$ObserveOpArr = new ObservedTableStates$ObserveOp[length];
                int i3 = 0;
                boolean z3 = false;
                while (i3 < length) {
                    boolean z4 = jArr[i3] > 0 ? z : z2;
                    boolean[] zArr = (boolean[]) t0Var.f6800d;
                    if (z4 != zArr[i3]) {
                        zArr[i3] = z4;
                        observedTableStates$ObserveOp = z4 ? ObservedTableStates$ObserveOp.ADD : ObservedTableStates$ObserveOp.REMOVE;
                        z3 = true;
                    } else {
                        observedTableStates$ObserveOp = ObservedTableStates$ObserveOp.NO_OP;
                    }
                    observedTableStates$ObserveOpArr[i3] = observedTableStates$ObserveOp;
                    i3++;
                    z = true;
                    z2 = false;
                }
                if (!z3) {
                    observedTableStates$ObserveOpArr = null;
                }
                reentrantLock.unlock();
            } else {
                reentrantLock.unlock();
                observedTableStates$ObserveOpArr = null;
            }
            if (observedTableStates$ObserveOpArr != null) {
                Transactor$SQLiteTransactionType transactor$SQLiteTransactionType = Transactor$SQLiteTransactionType.IMMEDIATE;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(observedTableStates$ObserveOpArr, g0Var, d0Var, null);
                this.b = null;
                this.f11664a = 2;
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
