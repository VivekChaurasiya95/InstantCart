package androidx.compose.runtime;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f6633a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f6634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f6635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f6637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f6639h = new AtomicReference(PausedCompositionState.InitialPending);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6640i = androidx.compose.runtime.internal.g.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.collection.q0 f6641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.internal.l f6642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e2 f6643l;

    public r1(s sVar, q qVar, i0 i0Var, androidx.collection.r0 r0Var, Function2 function2, boolean z, a aVar, Object obj) {
        this.f6633a = sVar;
        this.b = qVar;
        this.f6634c = i0Var;
        this.f6635d = function2;
        this.f6636e = z;
        this.f6637f = aVar;
        this.f6638g = obj;
        androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
        q0Var.getClass();
        this.f6641j = q0Var;
        androidx.compose.runtime.internal.l lVar = new androidx.compose.runtime.internal.l();
        lVar.g(r0Var, i0Var.G());
        this.f6642k = lVar;
        this.f6643l = new e2(aVar.b);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.f6639h;
        try {
            switch (q1.f6630a[((PausedCompositionState) atomicReference.get()).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    b();
                    PausedCompositionState pausedCompositionState = PausedCompositionState.ApplyPending;
                    PausedCompositionState pausedCompositionState2 = PausedCompositionState.Applied;
                    while (!atomicReference.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
                        if (atomicReference.get() != pausedCompositionState) {
                            s1.b("Unexpected state change from: " + pausedCompositionState + " to: " + pausedCompositionState2 + FilenameUtils.EXTENSION_SEPARATOR);
                            return;
                        }
                    }
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e2) {
            atomicReference.set(PausedCompositionState.Invalid);
            throw e2;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.f6638g) {
                try {
                    this.f6643l.k(this.f6637f, this.f6642k);
                    this.f6642k.c();
                    this.f6642k.d();
                    this.f6642k.b();
                    this.f6633a.q = null;
                } catch (Throwable th) {
                    this.f6642k.b();
                    this.f6633a.q = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final e2 c() {
        return this.f6643l;
    }

    public final androidx.compose.runtime.internal.l d() {
        return this.f6642k;
    }

    public final boolean e() {
        return ((PausedCompositionState) this.f6639h.get()).compareTo(PausedCompositionState.ApplyPending) >= 0;
    }

    public final boolean f() {
        return this.f6639h.get() == PausedCompositionState.Recomposing && this.f6640i == androidx.compose.runtime.internal.g.c();
    }

    public final void g() {
        boolean z;
        PausedCompositionState pausedCompositionState = PausedCompositionState.RecomposePending;
        PausedCompositionState pausedCompositionState2 = PausedCompositionState.ApplyPending;
        while (true) {
            AtomicReference atomicReference = this.f6639h;
            if (atomicReference.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
                z = true;
                break;
            } else if (atomicReference.get() != pausedCompositionState) {
                z = false;
                break;
            }
        }
        if (z) {
            return;
        }
        s1.b("Unexpected state change from: " + pausedCompositionState + " to: " + pausedCompositionState2 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    public final void h() {
        AtomicReference atomicReference;
        PausedCompositionState pausedCompositionState = PausedCompositionState.ApplyPending;
        PausedCompositionState pausedCompositionState2 = PausedCompositionState.RecomposePending;
        do {
            atomicReference = this.f6639h;
            if (atomicReference.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
                return;
            }
        } while (atomicReference.get() == pausedCompositionState);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009a A[Catch: Exception -> 0x0023, TryCatch #2 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x00ff, B:54:0x010e, B:55:0x0111, B:56:0x0115, B:62:0x013d, B:64:0x0145, B:59:0x011c, B:61:0x0122, B:69:0x0150, B:70:0x0153, B:28:0x007f, B:52:0x0104), top: B:77:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: Exception -> 0x0023, TryCatch #2 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x00ff, B:54:0x010e, B:55:0x0111, B:56:0x0115, B:62:0x013d, B:64:0x0145, B:59:0x011c, B:61:0x0122, B:69:0x0150, B:70:0x0153, B:28:0x007f, B:52:0x0104), top: B:77:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0145 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #2 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x00ff, B:54:0x010e, B:55:0x0111, B:56:0x0115, B:62:0x013d, B:64:0x0145, B:59:0x011c, B:61:0x0122, B:69:0x0150, B:70:0x0153, B:28:0x007f, B:52:0x0104), top: B:77:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:1: B:30:0x0093->B:83:?, LOOP_END, SYNTHETIC] */
    public final boolean i(j2 j2Var) throws Exception {
        long j2;
        PausedCompositionState pausedCompositionState;
        PausedCompositionState pausedCompositionState2;
        AtomicReference atomicReference = this.f6639h;
        try {
            int i2 = q1.f6630a[((PausedCompositionState) atomicReference.get()).ordinal()];
            s sVar = this.f6633a;
            q qVar = this.b;
            switch (i2) {
                case 1:
                    i0 i0Var = this.f6634c;
                    boolean z = this.f6636e;
                    if (z) {
                        i0Var.z = 0;
                        i0Var.y = true;
                    }
                    try {
                        this.f6641j = qVar.b(sVar, j2Var, this.f6635d);
                        if (z) {
                            i0Var.x();
                        }
                        PausedCompositionState pausedCompositionState3 = PausedCompositionState.InitialPending;
                        PausedCompositionState pausedCompositionState4 = PausedCompositionState.RecomposePending;
                        while (!atomicReference.compareAndSet(pausedCompositionState3, pausedCompositionState4)) {
                            if (atomicReference.get() != pausedCompositionState3) {
                                s1.b("Unexpected state change from: " + pausedCompositionState3 + " to: " + pausedCompositionState4 + FilenameUtils.EXTENSION_SEPARATOR);
                                if (this.f6641j.g()) {
                                    g();
                                }
                                return e();
                            }
                        }
                        if (this.f6641j.g()) {
                            g();
                        }
                        return e();
                    } catch (Throwable th) {
                        if (z) {
                            i0Var.x();
                        }
                        throw th;
                    }
                case 2:
                    PausedCompositionState pausedCompositionState5 = PausedCompositionState.RecomposePending;
                    PausedCompositionState pausedCompositionState6 = PausedCompositionState.Recomposing;
                    try {
                        while (!atomicReference.compareAndSet(pausedCompositionState5, pausedCompositionState6)) {
                            if (atomicReference.get() != pausedCompositionState5) {
                                s1.b("Unexpected state change from: " + pausedCompositionState5 + " to: " + pausedCompositionState6 + FilenameUtils.EXTENSION_SEPARATOR);
                                j2 = this.f6640i;
                                this.f6640i = androidx.compose.runtime.internal.g.c();
                                this.f6641j = qVar.q(sVar, j2Var, this.f6641j);
                                this.f6640i = j2;
                                pausedCompositionState = PausedCompositionState.Recomposing;
                                pausedCompositionState2 = PausedCompositionState.RecomposePending;
                                while (!atomicReference.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
                                    if (atomicReference.get() != pausedCompositionState) {
                                        s1.b("Unexpected state change from: " + pausedCompositionState + " to: " + pausedCompositionState2 + FilenameUtils.EXTENSION_SEPARATOR);
                                        if (this.f6641j.g()) {
                                            g();
                                        }
                                        return e();
                                    }
                                }
                                if (this.f6641j.g()) {
                                    g();
                                }
                                return e();
                            }
                        }
                        this.f6640i = androidx.compose.runtime.internal.g.c();
                        this.f6641j = qVar.q(sVar, j2Var, this.f6641j);
                        this.f6640i = j2;
                        pausedCompositionState = PausedCompositionState.Recomposing;
                        pausedCompositionState2 = PausedCompositionState.RecomposePending;
                        while (!atomicReference.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
                            if (atomicReference.get() != pausedCompositionState) {
                                s1.b("Unexpected state change from: " + pausedCompositionState + " to: " + pausedCompositionState2 + FilenameUtils.EXTENSION_SEPARATOR);
                                if (this.f6641j.g()) {
                                    g();
                                }
                                return e();
                            }
                        }
                        if (this.f6641j.g()) {
                            g();
                        }
                        return e();
                    } catch (Throwable th2) {
                        this.f6640i = j2;
                        PausedCompositionState pausedCompositionState7 = PausedCompositionState.Recomposing;
                        PausedCompositionState pausedCompositionState8 = PausedCompositionState.RecomposePending;
                        while (!atomicReference.compareAndSet(pausedCompositionState7, pausedCompositionState8)) {
                            if (atomicReference.get() != pausedCompositionState7) {
                                s1.b("Unexpected state change from: " + pausedCompositionState7 + " to: " + pausedCompositionState8 + FilenameUtils.EXTENSION_SEPARATOR);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                    j2 = this.f6640i;
                case 3:
                    o.b("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e2) {
            atomicReference.set(PausedCompositionState.Invalid);
            throw e2;
        }
    }
}
