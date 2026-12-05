package in.swiggy.android.screenshotcapture.internal.upload;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.newrelic.agent.android.payload.PayloadController;
import com.swiggy.android.dw.renderer.compose.view.w;
import in.swiggy.android.compose.screen.host.k7;
import in.swiggy.android.screenshotcapture.kit.FlushOutcome;
import in.swiggy.android.screenshotcapture.kit.FlushReason;
import in.swiggy.android.screenshotcapture.kit.d0;
import in.swiggy.android.screenshotcapture.kit.e0;
import in.swiggy.android.screenshotcapture.kit.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements in.swiggy.android.screenshotcapture.kit.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.store.i f63300a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.screenshotcapture.internal.config.a f63301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f63302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f63303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f63304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f63305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f63306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f63307i;

    public n(b bVar, in.swiggy.android.screenshotcapture.internal.store.i iVar, p pVar, in.swiggy.android.screenshotcapture.internal.config.a aVar, s sVar, dagger.a aVar2) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        pVar.getClass();
        aVar2.getClass();
        this.f63300a = iVar;
        this.b = pVar;
        this.f63301c = aVar;
        this.f63302d = sVar;
        this.f63303e = aVar2;
        this.f63304f = kotlinx.coroutines.sync.d.a();
        this.f63306h = new Object();
        l lVar = new l(this, 0);
        l lVar2 = new l(this, 1);
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = bVar.f63287a;
        if (looperMyLooper == handler.getLooper()) {
            ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new a(lVar, lVar2));
        } else {
            handler.post(new in.swiggy.android.imPdp.views.g(bVar, lVar, lVar2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d A[PHI: r6
  0x004d: PHI (r6v2 java.lang.Object) = (r6v10 java.lang.Object), (r6v1 java.lang.Object) binds: [B:20:0x004a, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r6 == r1) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005d -> B:27:0x0060). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(n nVar, ContinuationImpl continuationImpl) {
        ScreenshotFlushManager$drainPending$1 screenshotFlushManager$drainPending$1;
        if (continuationImpl instanceof ScreenshotFlushManager$drainPending$1) {
            screenshotFlushManager$drainPending$1 = (ScreenshotFlushManager$drainPending$1) continuationImpl;
            int i2 = screenshotFlushManager$drainPending$1.f63228c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotFlushManager$drainPending$1.f63228c = i2 - Integer.MIN_VALUE;
            } else {
                screenshotFlushManager$drainPending$1 = new ScreenshotFlushManager$drainPending$1(nVar, continuationImpl);
            }
        } else {
            screenshotFlushManager$drainPending$1 = new ScreenshotFlushManager$drainPending$1(nVar, continuationImpl);
        }
        Object objC = screenshotFlushManager$drainPending$1.f63227a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotFlushManager$drainPending$1.f63228c;
        if (i3 == 0) {
            kotlin.l.b(objC);
            if (kotlinx.coroutines.n.t(screenshotFlushManager$drainPending$1.getContext())) {
                in.swiggy.android.screenshotcapture.internal.store.i iVar = nVar.f63300a;
                screenshotFlushManager$drainPending$1.f63228c = 1;
                objC = iVar.g(screenshotFlushManager$drainPending$1);
                if (objC != obj) {
                    if (((Number) objC).intValue() > 0) {
                        FlushReason flushReason = FlushReason.INTERVAL;
                        screenshotFlushManager$drainPending$1.f63228c = 2;
                        objC = nVar.c(flushReason, screenshotFlushManager$drainPending$1);
                    }
                }
                return obj;
            }
            return Unit.f87273a;
        }
        if (i3 == 1) {
            kotlin.l.b(objC);
            if (((Number) objC).intValue() > 0) {
                FlushReason flushReason2 = FlushReason.INTERVAL;
                screenshotFlushManager$drainPending$1.f63228c = 2;
                objC = nVar.c(flushReason2, screenshotFlushManager$drainPending$1);
            }
            return Unit.f87273a;
        }
        if (i3 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(objC);
        if (((in.swiggy.android.screenshotcapture.kit.h) objC).b == FlushOutcome.COMPLETED) {
            if (kotlinx.coroutines.n.t(screenshotFlushManager$drainPending$1.getContext())) {
                in.swiggy.android.screenshotcapture.internal.store.i iVar2 = nVar.f63300a;
                screenshotFlushManager$drainPending$1.f63228c = 1;
                objC = iVar2.g(screenshotFlushManager$drainPending$1);
                if (objC != obj) {
                    if (((Number) objC).intValue() > 0) {
                        FlushReason flushReason3 = FlushReason.INTERVAL;
                        screenshotFlushManager$drainPending$1.f63228c = 2;
                        objC = nVar.c(flushReason3, screenshotFlushManager$drainPending$1);
                    }
                }
                return obj;
            }
        }
        return Unit.f87273a;
    }

    public final void b() {
        synchronized (this.f63306h) {
            u1 u1Var = this.f63307i;
            if (u1Var == null || !u1Var.a()) {
                this.f63307i = kotlinx.coroutines.n.w(in.swiggy.android.commons.utils.f.a(), null, null, new ScreenshotFlushManager$ensureFlushLoopRunning$1$1(this, null), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(FlushReason flushReason, ContinuationImpl continuationImpl) {
        ScreenshotFlushManager$flush$1 screenshotFlushManager$flush$1;
        FlushReason flushReason2;
        FlushReason flushReason3;
        if (continuationImpl instanceof ScreenshotFlushManager$flush$1) {
            screenshotFlushManager$flush$1 = (ScreenshotFlushManager$flush$1) continuationImpl;
            int i2 = screenshotFlushManager$flush$1.f63233d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotFlushManager$flush$1.f63233d = i2 - Integer.MIN_VALUE;
            } else {
                screenshotFlushManager$flush$1 = new ScreenshotFlushManager$flush$1(this, continuationImpl);
            }
        } else {
            screenshotFlushManager$flush$1 = new ScreenshotFlushManager$flush$1(this, continuationImpl);
        }
        Object obj = screenshotFlushManager$flush$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotFlushManager$flush$1.f63233d;
        kotlinx.coroutines.sync.c cVar = this.f63304f;
        try {
            try {
                if (i3 == 0) {
                    kotlin.l.b(obj);
                    if (!cVar.g()) {
                        return new in.swiggy.android.screenshotcapture.kit.h(flushReason, FlushOutcome.ALREADY_RUNNING, 0, 0, 0, 0, 0, null, 0L, 1020);
                    }
                    try {
                        screenshotFlushManager$flush$1.f63231a = flushReason;
                        screenshotFlushManager$flush$1.f63233d = 1;
                        Object objD = d(flushReason, screenshotFlushManager$flush$1);
                        if (objD == obj2) {
                            return obj2;
                        }
                        obj = objD;
                        flushReason3 = flushReason;
                    } catch (Exception unused) {
                        flushReason2 = flushReason;
                        in.swiggy.android.screenshotcapture.kit.h hVar = new in.swiggy.android.screenshotcapture.kit.h(flushReason2, FlushOutcome.ERROR, 0, 0, 0, 0, 0, null, 0L, 1020);
                        cVar.e(null);
                        return hVar;
                    }
                } else {
                    if (i3 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    flushReason3 = screenshotFlushManager$flush$1.f63231a;
                    try {
                        kotlin.l.b(obj);
                    } catch (Exception unused2) {
                        flushReason2 = flushReason3;
                        in.swiggy.android.screenshotcapture.kit.h hVar2 = new in.swiggy.android.screenshotcapture.kit.h(flushReason2, FlushOutcome.ERROR, 0, 0, 0, 0, 0, null, 0L, 1020);
                        cVar.e(null);
                        return hVar2;
                    }
                }
                in.swiggy.android.screenshotcapture.kit.h hVar3 = (in.swiggy.android.screenshotcapture.kit.h) obj;
                cVar.e(null);
                return hVar3;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x0130  */
    /* JADX WARN: Code duplicated, block: B:44:0x0133  */
    /* JADX WARN: Code duplicated, block: B:47:0x0164  */
    /* JADX WARN: Code duplicated, block: B:50:0x0169  */
    /* JADX WARN: Code duplicated, block: B:53:0x016f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0196 A[PHI: r1 r2 r4 r5 r8 r10
  0x0196: PHI (r1v13 java.lang.Object) = (r1v12 java.lang.Object), (r1v1 java.lang.Object) binds: [B:55:0x0193, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r2v13 long) = (r2v11 long), (r2v16 long) binds: [B:55:0x0193, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r4v5 in.swiggy.android.screenshotcapture.kit.l) = (r4v3 in.swiggy.android.screenshotcapture.kit.l), (r4v9 in.swiggy.android.screenshotcapture.kit.l) binds: [B:55:0x0193, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r5v5 in.swiggy.android.screenshotcapture.internal.upload.m) = 
  (r5v3 in.swiggy.android.screenshotcapture.internal.upload.m)
  (r5v8 in.swiggy.android.screenshotcapture.internal.upload.m)
 binds: [B:55:0x0193, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r8v7 in.swiggy.android.screenshotcapture.kit.a) = (r8v5 in.swiggy.android.screenshotcapture.kit.a), (r8v9 in.swiggy.android.screenshotcapture.kit.a) binds: [B:55:0x0193, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r10v11 in.swiggy.android.screenshotcapture.kit.FlushReason) = 
  (r10v9 in.swiggy.android.screenshotcapture.kit.FlushReason)
  (r10v12 in.swiggy.android.screenshotcapture.kit.FlushReason)
 binds: [B:55:0x0193, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x019c  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object d(FlushReason flushReason, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotFlushManager$flushInternal$1 screenshotFlushManager$flushInternal$1;
        long jCurrentTimeMillis;
        FlushReason flushReason2;
        in.swiggy.android.screenshotcapture.kit.a aVar;
        FlushReason flushReason3;
        long j2;
        m mVar;
        in.swiggy.android.screenshotcapture.kit.l lVar;
        long j3;
        ArrayList arrayListA;
        Object objF;
        m mVar2;
        in.swiggy.android.screenshotcapture.kit.l lVar2;
        FlushReason flushReason4;
        in.swiggy.android.screenshotcapture.kit.a aVar2;
        long j4;
        f0 f0Var;
        long j5;
        in.swiggy.android.screenshotcapture.kit.l lVar3;
        m mVar3;
        Object objF2;
        Object objE;
        in.swiggy.android.screenshotcapture.internal.store.db.c cVar = this.f63300a.f63220a;
        if (continuationImpl instanceof ScreenshotFlushManager$flushInternal$1) {
            screenshotFlushManager$flushInternal$1 = (ScreenshotFlushManager$flushInternal$1) continuationImpl;
            int i2 = screenshotFlushManager$flushInternal$1.f63240h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotFlushManager$flushInternal$1.f63240h = i2 - Integer.MIN_VALUE;
            } else {
                screenshotFlushManager$flushInternal$1 = new ScreenshotFlushManager$flushInternal$1(this, continuationImpl);
            }
        } else {
            screenshotFlushManager$flushInternal$1 = new ScreenshotFlushManager$flushInternal$1(this, continuationImpl);
        }
        ScreenshotFlushManager$flushInternal$1 screenshotFlushManager$flushInternal$2 = screenshotFlushManager$flushInternal$1;
        Object objG = screenshotFlushManager$flushInternal$2.f63238f;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (screenshotFlushManager$flushInternal$2.f63240h) {
            case 0:
                kotlin.l.b(objG);
                jCurrentTimeMillis = System.currentTimeMillis();
                in.swiggy.android.screenshotcapture.kit.a aVarA = this.f63301c.a();
                if (!aVarA.f63315a) {
                    return new in.swiggy.android.screenshotcapture.kit.h(flushReason, FlushOutcome.DISABLED, 0, 0, 0, 0, 0, null, 0L, 1020);
                }
                if (System.currentTimeMillis() < this.f63302d.b) {
                    return new in.swiggy.android.screenshotcapture.kit.h(flushReason, FlushOutcome.BACKOFF, 0, 0, 0, 0, 0, null, 0L, 1020);
                }
                flushReason2 = flushReason;
                screenshotFlushManager$flushInternal$2.f63234a = flushReason2;
                screenshotFlushManager$flushInternal$2.b = aVarA;
                screenshotFlushManager$flushInternal$2.f63237e = jCurrentTimeMillis;
                screenshotFlushManager$flushInternal$2.f63240h = 1;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (androidx.room.util.a.f(cVar.f63195a, screenshotFlushManager$flushInternal$2, new k7(2, jCurrentTimeMillis2, jCurrentTimeMillis2 - PayloadController.PAYLOAD_REQUEUE_PERIOD_MS), false, true) != obj) {
                    aVar = aVarA;
                    screenshotFlushManager$flushInternal$2.f63234a = flushReason2;
                    screenshotFlushManager$flushInternal$2.b = aVar;
                    screenshotFlushManager$flushInternal$2.f63237e = jCurrentTimeMillis;
                    screenshotFlushManager$flushInternal$2.f63240h = 2;
                    objG = g(aVar, screenshotFlushManager$flushInternal$2);
                    if (objG != obj) {
                        flushReason3 = flushReason2;
                        j2 = jCurrentTimeMillis;
                        mVar = (m) objG;
                        lVar = mVar.f63299a;
                        if (lVar == null) {
                            return new in.swiggy.android.screenshotcapture.kit.h(flushReason3, FlushOutcome.NOTHING_PENDING, 0, 0, 0, 0, mVar.b, null, System.currentTimeMillis() - j2, 444);
                        }
                        j3 = j2;
                        arrayListA = lVar.a();
                        screenshotFlushManager$flushInternal$2.f63234a = flushReason3;
                        screenshotFlushManager$flushInternal$2.b = aVar;
                        screenshotFlushManager$flushInternal$2.f63235c = mVar;
                        screenshotFlushManager$flushInternal$2.f63236d = lVar;
                        screenshotFlushManager$flushInternal$2.f63237e = j3;
                        screenshotFlushManager$flushInternal$2.f63240h = 3;
                        if (arrayListA.isEmpty()) {
                            objF = Unit.f87273a;
                        } else {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            cVar.getClass();
                            StringBuilder sb = new StringBuilder();
                            sb.append("UPDATE screenshot_queue SET state = ?, updatedAtMs = ? WHERE id IN (");
                            coil3.svg.internal.a.f(arrayListA.size(), sb);
                            sb.append(")");
                            objF = androidx.room.util.a.f(cVar.f63195a, screenshotFlushManager$flushInternal$2, new w(sb.toString(), jCurrentTimeMillis3, arrayListA, 6), false, true);
                            if (objF != obj) {
                                objF = Unit.f87273a;
                            }
                            if (objF != obj) {
                                objF = Unit.f87273a;
                            }
                        }
                        if (objF != obj) {
                            mVar2 = mVar;
                            lVar2 = lVar;
                            flushReason4 = flushReason3;
                            aVar2 = aVar;
                            j4 = j3;
                            screenshotFlushManager$flushInternal$2.f63234a = flushReason4;
                            screenshotFlushManager$flushInternal$2.b = aVar2;
                            screenshotFlushManager$flushInternal$2.f63235c = mVar2;
                            screenshotFlushManager$flushInternal$2.f63236d = lVar2;
                            screenshotFlushManager$flushInternal$2.f63237e = j4;
                            screenshotFlushManager$flushInternal$2.f63240h = 4;
                            p pVar = this.b;
                            pVar.getClass();
                            in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
                            objG = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.e.f31962c, new ScreenshotUploadClient$upload$2(lVar2, pVar, null), screenshotFlushManager$flushInternal$2);
                            if (objG != obj) {
                                f0Var = (f0) objG;
                                if (f0Var instanceof e0) {
                                    e0 e0Var = (e0) f0Var;
                                    screenshotFlushManager$flushInternal$2.f63234a = null;
                                    screenshotFlushManager$flushInternal$2.b = null;
                                    screenshotFlushManager$flushInternal$2.f63235c = null;
                                    screenshotFlushManager$flushInternal$2.f63236d = null;
                                    screenshotFlushManager$flushInternal$2.f63237e = j4;
                                    screenshotFlushManager$flushInternal$2.f63240h = 5;
                                    long j6 = j4;
                                    FlushReason flushReason5 = flushReason4;
                                    objE = e(flushReason5, lVar2, mVar2, e0Var, j6, screenshotFlushManager$flushInternal$2);
                                    if (objE != obj) {
                                        return objE;
                                    }
                                } else {
                                    j5 = j4;
                                    lVar3 = lVar2;
                                    mVar3 = mVar2;
                                    if (!(f0Var instanceof d0)) {
                                        androidx.work.impl.model.p.j();
                                        return null;
                                    }
                                    screenshotFlushManager$flushInternal$2.f63234a = null;
                                    screenshotFlushManager$flushInternal$2.b = null;
                                    screenshotFlushManager$flushInternal$2.f63235c = null;
                                    screenshotFlushManager$flushInternal$2.f63236d = null;
                                    screenshotFlushManager$flushInternal$2.f63237e = j5;
                                    screenshotFlushManager$flushInternal$2.f63240h = 6;
                                    objF2 = f(flushReason4, lVar3, mVar3, (d0) f0Var, aVar2, j5, screenshotFlushManager$flushInternal$2);
                                    if (objF2 != obj) {
                                        return objF2;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj;
            case 1:
                jCurrentTimeMillis = screenshotFlushManager$flushInternal$2.f63237e;
                aVar = screenshotFlushManager$flushInternal$2.b;
                FlushReason flushReason6 = screenshotFlushManager$flushInternal$2.f63234a;
                kotlin.l.b(objG);
                flushReason2 = flushReason6;
                screenshotFlushManager$flushInternal$2.f63234a = flushReason2;
                screenshotFlushManager$flushInternal$2.b = aVar;
                screenshotFlushManager$flushInternal$2.f63237e = jCurrentTimeMillis;
                screenshotFlushManager$flushInternal$2.f63240h = 2;
                objG = g(aVar, screenshotFlushManager$flushInternal$2);
                if (objG != obj) {
                    flushReason3 = flushReason2;
                    j2 = jCurrentTimeMillis;
                    mVar = (m) objG;
                    lVar = mVar.f63299a;
                    if (lVar == null) {
                        return new in.swiggy.android.screenshotcapture.kit.h(flushReason3, FlushOutcome.NOTHING_PENDING, 0, 0, 0, 0, mVar.b, null, System.currentTimeMillis() - j2, 444);
                    }
                    j3 = j2;
                    arrayListA = lVar.a();
                    screenshotFlushManager$flushInternal$2.f63234a = flushReason3;
                    screenshotFlushManager$flushInternal$2.b = aVar;
                    screenshotFlushManager$flushInternal$2.f63235c = mVar;
                    screenshotFlushManager$flushInternal$2.f63236d = lVar;
                    screenshotFlushManager$flushInternal$2.f63237e = j3;
                    screenshotFlushManager$flushInternal$2.f63240h = 3;
                    if (arrayListA.isEmpty()) {
                        objF = Unit.f87273a;
                    } else {
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        cVar.getClass();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("UPDATE screenshot_queue SET state = ?, updatedAtMs = ? WHERE id IN (");
                        coil3.svg.internal.a.f(arrayListA.size(), sb2);
                        sb2.append(")");
                        objF = androidx.room.util.a.f(cVar.f63195a, screenshotFlushManager$flushInternal$2, new w(sb2.toString(), jCurrentTimeMillis4, arrayListA, 6), false, true);
                        if (objF != obj) {
                            objF = Unit.f87273a;
                        }
                        if (objF != obj) {
                            objF = Unit.f87273a;
                        }
                    }
                    if (objF != obj) {
                        mVar2 = mVar;
                        lVar2 = lVar;
                        flushReason4 = flushReason3;
                        aVar2 = aVar;
                        j4 = j3;
                        screenshotFlushManager$flushInternal$2.f63234a = flushReason4;
                        screenshotFlushManager$flushInternal$2.b = aVar2;
                        screenshotFlushManager$flushInternal$2.f63235c = mVar2;
                        screenshotFlushManager$flushInternal$2.f63236d = lVar2;
                        screenshotFlushManager$flushInternal$2.f63237e = j4;
                        screenshotFlushManager$flushInternal$2.f63240h = 4;
                        p pVar2 = this.b;
                        pVar2.getClass();
                        in.swiggy.android.commons.utils.e eVar2 = in.swiggy.android.commons.utils.e.f31961a;
                        objG = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.e.f31962c, new ScreenshotUploadClient$upload$2(lVar2, pVar2, null), screenshotFlushManager$flushInternal$2);
                        if (objG != obj) {
                            f0Var = (f0) objG;
                            if (f0Var instanceof e0) {
                                e0 e0Var2 = (e0) f0Var;
                                screenshotFlushManager$flushInternal$2.f63234a = null;
                                screenshotFlushManager$flushInternal$2.b = null;
                                screenshotFlushManager$flushInternal$2.f63235c = null;
                                screenshotFlushManager$flushInternal$2.f63236d = null;
                                screenshotFlushManager$flushInternal$2.f63237e = j4;
                                screenshotFlushManager$flushInternal$2.f63240h = 5;
                                long j7 = j4;
                                FlushReason flushReason7 = flushReason4;
                                objE = e(flushReason7, lVar2, mVar2, e0Var2, j7, screenshotFlushManager$flushInternal$2);
                                if (objE != obj) {
                                    return objE;
                                }
                            } else {
                                j5 = j4;
                                lVar3 = lVar2;
                                mVar3 = mVar2;
                                if (!(f0Var instanceof d0)) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                screenshotFlushManager$flushInternal$2.f63234a = null;
                                screenshotFlushManager$flushInternal$2.b = null;
                                screenshotFlushManager$flushInternal$2.f63235c = null;
                                screenshotFlushManager$flushInternal$2.f63236d = null;
                                screenshotFlushManager$flushInternal$2.f63237e = j5;
                                screenshotFlushManager$flushInternal$2.f63240h = 6;
                                objF2 = f(flushReason4, lVar3, mVar3, (d0) f0Var, aVar2, j5, screenshotFlushManager$flushInternal$2);
                                if (objF2 != obj) {
                                    return objF2;
                                }
                            }
                        }
                    }
                }
                return obj;
            case 2:
                long j8 = screenshotFlushManager$flushInternal$2.f63237e;
                aVar = screenshotFlushManager$flushInternal$2.b;
                FlushReason flushReason8 = screenshotFlushManager$flushInternal$2.f63234a;
                kotlin.l.b(objG);
                j2 = j8;
                flushReason3 = flushReason8;
                mVar = (m) objG;
                lVar = mVar.f63299a;
                if (lVar == null) {
                    return new in.swiggy.android.screenshotcapture.kit.h(flushReason3, FlushOutcome.NOTHING_PENDING, 0, 0, 0, 0, mVar.b, null, System.currentTimeMillis() - j2, 444);
                }
                j3 = j2;
                arrayListA = lVar.a();
                screenshotFlushManager$flushInternal$2.f63234a = flushReason3;
                screenshotFlushManager$flushInternal$2.b = aVar;
                screenshotFlushManager$flushInternal$2.f63235c = mVar;
                screenshotFlushManager$flushInternal$2.f63236d = lVar;
                screenshotFlushManager$flushInternal$2.f63237e = j3;
                screenshotFlushManager$flushInternal$2.f63240h = 3;
                if (arrayListA.isEmpty()) {
                    objF = Unit.f87273a;
                } else {
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    cVar.getClass();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("UPDATE screenshot_queue SET state = ?, updatedAtMs = ? WHERE id IN (");
                    coil3.svg.internal.a.f(arrayListA.size(), sb3);
                    sb3.append(")");
                    objF = androidx.room.util.a.f(cVar.f63195a, screenshotFlushManager$flushInternal$2, new w(sb3.toString(), jCurrentTimeMillis5, arrayListA, 6), false, true);
                    if (objF != obj) {
                        objF = Unit.f87273a;
                    }
                    if (objF != obj) {
                        objF = Unit.f87273a;
                    }
                }
                if (objF != obj) {
                    mVar2 = mVar;
                    lVar2 = lVar;
                    flushReason4 = flushReason3;
                    aVar2 = aVar;
                    j4 = j3;
                    screenshotFlushManager$flushInternal$2.f63234a = flushReason4;
                    screenshotFlushManager$flushInternal$2.b = aVar2;
                    screenshotFlushManager$flushInternal$2.f63235c = mVar2;
                    screenshotFlushManager$flushInternal$2.f63236d = lVar2;
                    screenshotFlushManager$flushInternal$2.f63237e = j4;
                    screenshotFlushManager$flushInternal$2.f63240h = 4;
                    p pVar3 = this.b;
                    pVar3.getClass();
                    in.swiggy.android.commons.utils.e eVar3 = in.swiggy.android.commons.utils.e.f31961a;
                    objG = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.e.f31962c, new ScreenshotUploadClient$upload$2(lVar2, pVar3, null), screenshotFlushManager$flushInternal$2);
                    if (objG != obj) {
                        f0Var = (f0) objG;
                        if (f0Var instanceof e0) {
                            e0 e0Var3 = (e0) f0Var;
                            screenshotFlushManager$flushInternal$2.f63234a = null;
                            screenshotFlushManager$flushInternal$2.b = null;
                            screenshotFlushManager$flushInternal$2.f63235c = null;
                            screenshotFlushManager$flushInternal$2.f63236d = null;
                            screenshotFlushManager$flushInternal$2.f63237e = j4;
                            screenshotFlushManager$flushInternal$2.f63240h = 5;
                            long j9 = j4;
                            FlushReason flushReason9 = flushReason4;
                            objE = e(flushReason9, lVar2, mVar2, e0Var3, j9, screenshotFlushManager$flushInternal$2);
                            if (objE != obj) {
                                return objE;
                            }
                        } else {
                            j5 = j4;
                            lVar3 = lVar2;
                            mVar3 = mVar2;
                            if (!(f0Var instanceof d0)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            screenshotFlushManager$flushInternal$2.f63234a = null;
                            screenshotFlushManager$flushInternal$2.b = null;
                            screenshotFlushManager$flushInternal$2.f63235c = null;
                            screenshotFlushManager$flushInternal$2.f63236d = null;
                            screenshotFlushManager$flushInternal$2.f63237e = j5;
                            screenshotFlushManager$flushInternal$2.f63240h = 6;
                            objF2 = f(flushReason4, lVar3, mVar3, (d0) f0Var, aVar2, j5, screenshotFlushManager$flushInternal$2);
                            if (objF2 != obj) {
                                return objF2;
                            }
                        }
                    }
                }
                return obj;
            case 3:
                j4 = screenshotFlushManager$flushInternal$2.f63237e;
                lVar2 = screenshotFlushManager$flushInternal$2.f63236d;
                mVar2 = screenshotFlushManager$flushInternal$2.f63235c;
                aVar2 = screenshotFlushManager$flushInternal$2.b;
                flushReason4 = screenshotFlushManager$flushInternal$2.f63234a;
                kotlin.l.b(objG);
                screenshotFlushManager$flushInternal$2.f63234a = flushReason4;
                screenshotFlushManager$flushInternal$2.b = aVar2;
                screenshotFlushManager$flushInternal$2.f63235c = mVar2;
                screenshotFlushManager$flushInternal$2.f63236d = lVar2;
                screenshotFlushManager$flushInternal$2.f63237e = j4;
                screenshotFlushManager$flushInternal$2.f63240h = 4;
                p pVar4 = this.b;
                pVar4.getClass();
                in.swiggy.android.commons.utils.e eVar4 = in.swiggy.android.commons.utils.e.f31961a;
                objG = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.e.f31962c, new ScreenshotUploadClient$upload$2(lVar2, pVar4, null), screenshotFlushManager$flushInternal$2);
                if (objG != obj) {
                    f0Var = (f0) objG;
                    if (f0Var instanceof e0) {
                        e0 e0Var4 = (e0) f0Var;
                        screenshotFlushManager$flushInternal$2.f63234a = null;
                        screenshotFlushManager$flushInternal$2.b = null;
                        screenshotFlushManager$flushInternal$2.f63235c = null;
                        screenshotFlushManager$flushInternal$2.f63236d = null;
                        screenshotFlushManager$flushInternal$2.f63237e = j4;
                        screenshotFlushManager$flushInternal$2.f63240h = 5;
                        long j10 = j4;
                        FlushReason flushReason10 = flushReason4;
                        objE = e(flushReason10, lVar2, mVar2, e0Var4, j10, screenshotFlushManager$flushInternal$2);
                        if (objE != obj) {
                            return objE;
                        }
                    } else {
                        j5 = j4;
                        lVar3 = lVar2;
                        mVar3 = mVar2;
                        if (!(f0Var instanceof d0)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        screenshotFlushManager$flushInternal$2.f63234a = null;
                        screenshotFlushManager$flushInternal$2.b = null;
                        screenshotFlushManager$flushInternal$2.f63235c = null;
                        screenshotFlushManager$flushInternal$2.f63236d = null;
                        screenshotFlushManager$flushInternal$2.f63237e = j5;
                        screenshotFlushManager$flushInternal$2.f63240h = 6;
                        objF2 = f(flushReason4, lVar3, mVar3, (d0) f0Var, aVar2, j5, screenshotFlushManager$flushInternal$2);
                        if (objF2 != obj) {
                            return objF2;
                        }
                    }
                }
                return obj;
            case 4:
                j4 = screenshotFlushManager$flushInternal$2.f63237e;
                lVar2 = screenshotFlushManager$flushInternal$2.f63236d;
                mVar2 = screenshotFlushManager$flushInternal$2.f63235c;
                aVar2 = screenshotFlushManager$flushInternal$2.b;
                flushReason4 = screenshotFlushManager$flushInternal$2.f63234a;
                kotlin.l.b(objG);
                f0Var = (f0) objG;
                if (f0Var instanceof e0) {
                    e0 e0Var5 = (e0) f0Var;
                    screenshotFlushManager$flushInternal$2.f63234a = null;
                    screenshotFlushManager$flushInternal$2.b = null;
                    screenshotFlushManager$flushInternal$2.f63235c = null;
                    screenshotFlushManager$flushInternal$2.f63236d = null;
                    screenshotFlushManager$flushInternal$2.f63237e = j4;
                    screenshotFlushManager$flushInternal$2.f63240h = 5;
                    long j11 = j4;
                    FlushReason flushReason11 = flushReason4;
                    objE = e(flushReason11, lVar2, mVar2, e0Var5, j11, screenshotFlushManager$flushInternal$2);
                    if (objE != obj) {
                        return objE;
                    }
                } else {
                    j5 = j4;
                    lVar3 = lVar2;
                    mVar3 = mVar2;
                    if (!(f0Var instanceof d0)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    screenshotFlushManager$flushInternal$2.f63234a = null;
                    screenshotFlushManager$flushInternal$2.b = null;
                    screenshotFlushManager$flushInternal$2.f63235c = null;
                    screenshotFlushManager$flushInternal$2.f63236d = null;
                    screenshotFlushManager$flushInternal$2.f63237e = j5;
                    screenshotFlushManager$flushInternal$2.f63240h = 6;
                    objF2 = f(flushReason4, lVar3, mVar3, (d0) f0Var, aVar2, j5, screenshotFlushManager$flushInternal$2);
                    if (objF2 != obj) {
                        return objF2;
                    }
                }
                return obj;
            case 5:
                kotlin.l.b(objG);
                return objG;
            case 6:
                kotlin.l.b(objG);
                return objG;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00be, code lost:
    
        if (r2 == r4) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(FlushReason flushReason, in.swiggy.android.screenshotcapture.kit.l lVar, m mVar, e0 e0Var, long j2, ContinuationImpl continuationImpl) {
        ScreenshotFlushManager$onBatchAccepted$1 screenshotFlushManager$onBatchAccepted$1;
        FlushReason flushReason2;
        in.swiggy.android.screenshotcapture.kit.l lVar2;
        m mVar2;
        long j3;
        long j4;
        FlushReason flushReason3;
        e0 e0Var2;
        in.swiggy.android.screenshotcapture.kit.l lVar3;
        FlushReason flushReason4;
        long j5;
        m mVar3;
        m mVar4;
        FlushReason flushReason5;
        List list;
        Object objB;
        e0 e0Var3;
        in.swiggy.android.screenshotcapture.kit.l lVar4;
        FlushReason flushReason6;
        m mVar5;
        e0 e0Var4 = e0Var;
        if (continuationImpl instanceof ScreenshotFlushManager$onBatchAccepted$1) {
            screenshotFlushManager$onBatchAccepted$1 = (ScreenshotFlushManager$onBatchAccepted$1) continuationImpl;
            int i2 = screenshotFlushManager$onBatchAccepted$1.f63249h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotFlushManager$onBatchAccepted$1.f63249h = i2 - Integer.MIN_VALUE;
            } else {
                screenshotFlushManager$onBatchAccepted$1 = new ScreenshotFlushManager$onBatchAccepted$1(this, continuationImpl);
            }
        } else {
            screenshotFlushManager$onBatchAccepted$1 = new ScreenshotFlushManager$onBatchAccepted$1(this, continuationImpl);
        }
        Object obj = screenshotFlushManager$onBatchAccepted$1.f63247f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotFlushManager$onBatchAccepted$1.f63249h;
        in.swiggy.android.screenshotcapture.internal.store.i iVar = this.f63300a;
        if (i3 != 0) {
            if (i3 == 1) {
                long j6 = screenshotFlushManager$onBatchAccepted$1.f63246e;
                e0Var4 = screenshotFlushManager$onBatchAccepted$1.f63245d;
                m mVar6 = screenshotFlushManager$onBatchAccepted$1.f63244c;
                in.swiggy.android.screenshotcapture.kit.l lVar5 = screenshotFlushManager$onBatchAccepted$1.b;
                flushReason3 = screenshotFlushManager$onBatchAccepted$1.f63243a;
                kotlin.l.b(obj);
                j4 = j6;
                lVar2 = lVar5;
                mVar2 = mVar6;
            } else {
                if (i3 == 2) {
                    j5 = screenshotFlushManager$onBatchAccepted$1.f63246e;
                    e0Var2 = screenshotFlushManager$onBatchAccepted$1.f63245d;
                    mVar3 = screenshotFlushManager$onBatchAccepted$1.f63244c;
                    lVar3 = screenshotFlushManager$onBatchAccepted$1.b;
                    flushReason4 = screenshotFlushManager$onBatchAccepted$1.f63243a;
                    kotlin.l.b(obj);
                    mVar2 = mVar3;
                    if (!e0Var2.f63338c.isEmpty()) {
                        list = e0Var2.f63338c;
                        screenshotFlushManager$onBatchAccepted$1.f63243a = flushReason4;
                        screenshotFlushManager$onBatchAccepted$1.b = lVar3;
                        screenshotFlushManager$onBatchAccepted$1.f63244c = mVar2;
                        screenshotFlushManager$onBatchAccepted$1.f63245d = e0Var2;
                        screenshotFlushManager$onBatchAccepted$1.f63246e = j5;
                        screenshotFlushManager$onBatchAccepted$1.f63249h = 3;
                        if (list.isEmpty() || (objB = iVar.b(list, screenshotFlushManager$onBatchAccepted$1)) != coroutineSingletons) {
                            objB = Unit.f87273a;
                        }
                        if (objB != coroutineSingletons) {
                            e0Var3 = e0Var2;
                            lVar4 = lVar3;
                            flushReason6 = flushReason4;
                            mVar5 = mVar2;
                        }
                        return coroutineSingletons;
                    }
                    mVar4 = mVar2;
                    flushReason5 = flushReason4;
                    int size = e0Var2.f63337a.size();
                    int size2 = e0Var2.b.size();
                    int size3 = e0Var2.f63338c.size();
                    return new in.swiggy.android.screenshotcapture.kit.h(flushReason5, FlushOutcome.COMPLETED, size + size2 + size3, size, size2, size3, mVar4.b, new Integer(lVar3.b), System.currentTimeMillis() - j5, 128);
                }
                if (i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j5 = screenshotFlushManager$onBatchAccepted$1.f63246e;
                e0Var3 = screenshotFlushManager$onBatchAccepted$1.f63245d;
                mVar5 = screenshotFlushManager$onBatchAccepted$1.f63244c;
                lVar4 = screenshotFlushManager$onBatchAccepted$1.b;
                flushReason6 = screenshotFlushManager$onBatchAccepted$1.f63243a;
                kotlin.l.b(obj);
            }
            flushReason5 = flushReason6;
            mVar4 = mVar5;
            lVar3 = lVar4;
            e0Var2 = e0Var3;
            int size4 = e0Var2.f63337a.size();
            int size5 = e0Var2.b.size();
            int size6 = e0Var2.f63338c.size();
            return new in.swiggy.android.screenshotcapture.kit.h(flushReason5, FlushOutcome.COMPLETED, size4 + size5 + size6, size4, size5, size6, mVar4.b, new Integer(lVar3.b), System.currentTimeMillis() - j5, 128);
        }
        kotlin.l.b(obj);
        List list2 = e0Var4.f63337a;
        boolean zIsEmpty = list2.isEmpty();
        s sVar = this.f63302d;
        if (zIsEmpty && !e0Var4.b.isEmpty()) {
            s.a(sVar);
        } else if (sVar.f63314a != 0) {
            sVar.f63314a = 0;
            sVar.b = 0L;
        }
        if (list2.isEmpty()) {
            flushReason2 = flushReason;
            lVar2 = lVar;
            mVar2 = mVar;
            j3 = j2;
        } else {
            flushReason2 = flushReason;
            screenshotFlushManager$onBatchAccepted$1.f63243a = flushReason2;
            lVar2 = lVar;
            screenshotFlushManager$onBatchAccepted$1.b = lVar2;
            mVar2 = mVar;
            screenshotFlushManager$onBatchAccepted$1.f63244c = mVar2;
            screenshotFlushManager$onBatchAccepted$1.f63245d = e0Var4;
            j3 = j2;
            screenshotFlushManager$onBatchAccepted$1.f63246e = j3;
            screenshotFlushManager$onBatchAccepted$1.f63249h = 1;
            if (list2.isEmpty() || (objB = iVar.b(list2, screenshotFlushManager$onBatchAccepted$1)) != coroutineSingletons) {
                Object objB2 = Unit.f87273a;
            }
        }
        j4 = j3;
        flushReason3 = flushReason2;
        if (e0Var4.b.isEmpty()) {
            e0Var2 = e0Var4;
            lVar3 = lVar2;
            flushReason4 = flushReason3;
            j5 = j4;
            if (!e0Var2.f63338c.isEmpty()) {
                list = e0Var2.f63338c;
                screenshotFlushManager$onBatchAccepted$1.f63243a = flushReason4;
                screenshotFlushManager$onBatchAccepted$1.b = lVar3;
                screenshotFlushManager$onBatchAccepted$1.f63244c = mVar2;
                screenshotFlushManager$onBatchAccepted$1.f63245d = e0Var2;
                screenshotFlushManager$onBatchAccepted$1.f63246e = j5;
                screenshotFlushManager$onBatchAccepted$1.f63249h = 3;
                if (list.isEmpty()) {
                    objB = Unit.f87273a;
                } else {
                    objB = Unit.f87273a;
                }
                if (objB != coroutineSingletons) {
                    e0Var3 = e0Var2;
                    lVar4 = lVar3;
                    flushReason6 = flushReason4;
                    mVar5 = mVar2;
                    flushReason5 = flushReason6;
                    mVar4 = mVar5;
                    lVar3 = lVar4;
                    e0Var2 = e0Var3;
                }
            } else {
                mVar4 = mVar2;
                flushReason5 = flushReason4;
            }
            int size7 = e0Var2.f63337a.size();
            int size8 = e0Var2.b.size();
            int size9 = e0Var2.f63338c.size();
            return new in.swiggy.android.screenshotcapture.kit.h(flushReason5, FlushOutcome.COMPLETED, size7 + size8 + size9, size7, size8, size9, mVar4.b, new Integer(lVar3.b), System.currentTimeMillis() - j5, 128);
        }
        List list3 = e0Var4.b;
        int i4 = this.f63301c.a().n;
        screenshotFlushManager$onBatchAccepted$1.f63243a = flushReason3;
        screenshotFlushManager$onBatchAccepted$1.b = lVar2;
        screenshotFlushManager$onBatchAccepted$1.f63244c = mVar2;
        screenshotFlushManager$onBatchAccepted$1.f63245d = e0Var4;
        screenshotFlushManager$onBatchAccepted$1.f63246e = j4;
        screenshotFlushManager$onBatchAccepted$1.f63249h = 2;
        if (iVar.e(i4, list3, screenshotFlushManager$onBatchAccepted$1, true) != coroutineSingletons) {
            e0Var2 = e0Var4;
            lVar3 = lVar2;
            mVar3 = mVar2;
            flushReason4 = flushReason3;
            j5 = j4;
            mVar2 = mVar3;
            if (!e0Var2.f63338c.isEmpty()) {
                list = e0Var2.f63338c;
                screenshotFlushManager$onBatchAccepted$1.f63243a = flushReason4;
                screenshotFlushManager$onBatchAccepted$1.b = lVar3;
                screenshotFlushManager$onBatchAccepted$1.f63244c = mVar2;
                screenshotFlushManager$onBatchAccepted$1.f63245d = e0Var2;
                screenshotFlushManager$onBatchAccepted$1.f63246e = j5;
                screenshotFlushManager$onBatchAccepted$1.f63249h = 3;
                if (list.isEmpty()) {
                    objB = Unit.f87273a;
                } else {
                    objB = Unit.f87273a;
                }
                if (objB != coroutineSingletons) {
                    e0Var3 = e0Var2;
                    lVar4 = lVar3;
                    flushReason6 = flushReason4;
                    mVar5 = mVar2;
                    flushReason5 = flushReason6;
                    mVar4 = mVar5;
                    lVar3 = lVar4;
                    e0Var2 = e0Var3;
                }
            } else {
                mVar4 = mVar2;
                flushReason5 = flushReason4;
            }
            int size10 = e0Var2.f63337a.size();
            int size11 = e0Var2.b.size();
            int size12 = e0Var2.f63338c.size();
            return new in.swiggy.android.screenshotcapture.kit.h(flushReason5, FlushOutcome.COMPLETED, size10 + size11 + size12, size10, size11, size12, mVar4.b, new Integer(lVar3.b), System.currentTimeMillis() - j5, 128);
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(FlushReason flushReason, in.swiggy.android.screenshotcapture.kit.l lVar, m mVar, d0 d0Var, in.swiggy.android.screenshotcapture.kit.a aVar, long j2, ContinuationImpl continuationImpl) {
        ScreenshotFlushManager$onBatchRejected$1 screenshotFlushManager$onBatchRejected$1;
        in.swiggy.android.screenshotcapture.kit.l lVar2;
        m mVar2;
        long j3;
        FlushReason flushReason2;
        if (continuationImpl instanceof ScreenshotFlushManager$onBatchRejected$1) {
            screenshotFlushManager$onBatchRejected$1 = (ScreenshotFlushManager$onBatchRejected$1) continuationImpl;
            int i2 = screenshotFlushManager$onBatchRejected$1.f63255g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotFlushManager$onBatchRejected$1.f63255g = i2 - Integer.MIN_VALUE;
            } else {
                screenshotFlushManager$onBatchRejected$1 = new ScreenshotFlushManager$onBatchRejected$1(this, continuationImpl);
            }
        } else {
            screenshotFlushManager$onBatchRejected$1 = new ScreenshotFlushManager$onBatchRejected$1(this, continuationImpl);
        }
        Object objE = screenshotFlushManager$onBatchRejected$1.f63253e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotFlushManager$onBatchRejected$1.f63255g;
        if (i3 == 0) {
            kotlin.l.b(objE);
            d0Var.getClass();
            s.a(this.f63302d);
            ArrayList arrayListA = lVar.a();
            int i4 = aVar.n;
            screenshotFlushManager$onBatchRejected$1.f63250a = flushReason;
            lVar2 = lVar;
            screenshotFlushManager$onBatchRejected$1.b = lVar2;
            mVar2 = mVar;
            screenshotFlushManager$onBatchRejected$1.f63251c = mVar2;
            j3 = j2;
            screenshotFlushManager$onBatchRejected$1.f63252d = j3;
            screenshotFlushManager$onBatchRejected$1.f63255g = 1;
            objE = this.f63300a.e(i4, arrayListA, screenshotFlushManager$onBatchRejected$1, true);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            flushReason2 = flushReason;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j4 = screenshotFlushManager$onBatchRejected$1.f63252d;
            m mVar3 = screenshotFlushManager$onBatchRejected$1.f63251c;
            in.swiggy.android.screenshotcapture.kit.l lVar3 = screenshotFlushManager$onBatchRejected$1.b;
            FlushReason flushReason3 = screenshotFlushManager$onBatchRejected$1.f63250a;
            kotlin.l.b(objE);
            mVar2 = mVar3;
            j3 = j4;
            lVar2 = lVar3;
            flushReason2 = flushReason3;
        }
        int iIntValue = ((Number) objE).intValue();
        return new in.swiggy.android.screenshotcapture.kit.h(flushReason2, FlushOutcome.COMPLETED, lVar2.f63358d.size(), 0, lVar2.f63358d.size() - iIntValue, iIntValue, mVar2.b, new Integer(lVar2.b), System.currentTimeMillis() - j3, 136);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2 A[LOOP:6: B:31:0x00ac->B:33:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126 A[LOOP:0: B:50:0x010e->B:55:0x0126, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x013b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0147  */
    /* JADX WARN: Code duplicated, block: B:66:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x017a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:89:0x012a A[EDGE_INSN: B:89:0x012a->B:56:0x012a BREAK  A[LOOP:0: B:50:0x010e->B:55:0x0126], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x014d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0189 A[EDGE_INSN: B:94:0x0189->B:73:0x0189 BREAK  A[LOOP:2: B:67:0x0172->B:95:?, LOOP_LABEL: LOOP:2: B:67:0x0172->B:95:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:4: B:76:0x019d->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[LOOP:5: B:77:0x019f->B:99:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object g(in.swiggy.android.screenshotcapture.kit.a aVar, ContinuationImpl continuationImpl) throws Throwable {
        ScreenshotFlushManager$selectBatch$1 screenshotFlushManager$selectBatch$1;
        List list;
        List list2;
        ArrayList arrayList;
        Iterator it;
        Object objB;
        in.swiggy.android.screenshotcapture.kit.a aVar2;
        List list3;
        List list4;
        String str;
        ArrayList<in.swiggy.android.screenshotcapture.kit.k> arrayList2;
        ArrayList arrayList3;
        long j2;
        String strG;
        int i2;
        Iterator it2;
        long j3;
        long j4;
        Iterator it3;
        long j5;
        long j6;
        in.swiggy.android.screenshotcapture.kit.a aVar3 = aVar;
        if (continuationImpl instanceof ScreenshotFlushManager$selectBatch$1) {
            screenshotFlushManager$selectBatch$1 = (ScreenshotFlushManager$selectBatch$1) continuationImpl;
            int i3 = screenshotFlushManager$selectBatch$1.f63260f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                screenshotFlushManager$selectBatch$1.f63260f = i3 - Integer.MIN_VALUE;
            } else {
                screenshotFlushManager$selectBatch$1 = new ScreenshotFlushManager$selectBatch$1(this, continuationImpl);
            }
        } else {
            screenshotFlushManager$selectBatch$1 = new ScreenshotFlushManager$selectBatch$1(this, continuationImpl);
        }
        Object objF = screenshotFlushManager$selectBatch$1.f63258d;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = screenshotFlushManager$selectBatch$1.f63260f;
        in.swiggy.android.screenshotcapture.internal.store.i iVar = this.f63300a;
        if (i4 == 0) {
            kotlin.l.b(objF);
            int i5 = aVar3.q;
            screenshotFlushManager$selectBatch$1.f63256a = aVar3;
            screenshotFlushManager$selectBatch$1.f63260f = 1;
            objF = iVar.f(i5, screenshotFlushManager$selectBatch$1);
            if (objF != obj) {
            }
            return obj;
        }
        if (i4 == 1) {
            aVar3 = screenshotFlushManager$selectBatch$1.f63256a;
            kotlin.l.b(objF);
        } else {
            if (i4 == 2) {
                aVar3 = screenshotFlushManager$selectBatch$1.f63256a;
                kotlin.l.b(objF);
                Pair pair = (Pair) objF;
                list = (List) pair.f87263a;
                list2 = (List) pair.b;
                if (!list2.isEmpty()) {
                    List list5 = list2;
                    arrayList = new ArrayList(b0.q(list5, 10));
                    it = list5.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((in.swiggy.android.screenshotcapture.kit.k) it.next()).f63349a);
                    }
                    screenshotFlushManager$selectBatch$1.f63256a = aVar3;
                    screenshotFlushManager$selectBatch$1.b = list;
                    screenshotFlushManager$selectBatch$1.f63257c = list2;
                    screenshotFlushManager$selectBatch$1.f63260f = 3;
                    if (!arrayList.isEmpty() || (objB = iVar.b(arrayList, screenshotFlushManager$selectBatch$1)) != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    }
                    if (objB != obj) {
                        aVar2 = aVar3;
                        list3 = list2;
                        list4 = list;
                    }
                    return obj;
                }
                if (list.isEmpty()) {
                    return new m(null, list2.size());
                }
                str = ((in.swiggy.android.screenshotcapture.kit.k) CollectionsKt.U(list)).f63355h.f63366f;
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!Intrinsics.e(((in.swiggy.android.screenshotcapture.kit.k) obj2).f63355h.f63366f, str)) {
                        break;
                    }
                    arrayList2.add(obj2);
                }
                arrayList3 = new ArrayList();
                j2 = aVar3.r;
                for (in.swiggy.android.screenshotcapture.kit.k kVar : arrayList2) {
                    if (arrayList3.isEmpty() && kVar.f63350c > j2) {
                        break;
                    }
                    arrayList3.add(kVar);
                    j2 -= kVar.f63350c;
                }
                strG = androidx.compose.ui.unit.a.g();
                i2 = this.f63305g;
                this.f63305g = i2 + 1;
                it2 = arrayList3.iterator();
                if (!it2.hasNext()) {
                    retrofit2.b.a();
                    return null;
                }
                j3 = ((in.swiggy.android.screenshotcapture.kit.k) it2.next()).f63355h.b;
                loop2: while (true) {
                    j4 = j3;
                    do {
                        if (!it2.hasNext()) {
                            break loop2;
                        }
                        j3 = ((in.swiggy.android.screenshotcapture.kit.k) it2.next()).f63355h.b;
                    } while (j4 <= j3);
                }
                it3 = arrayList3.iterator();
                if (!it3.hasNext()) {
                    retrofit2.b.a();
                    return null;
                }
                j5 = ((in.swiggy.android.screenshotcapture.kit.k) it3.next()).f63355h.b;
                while (true) {
                    j6 = j5;
                    while (it3.hasNext()) {
                        j5 = ((in.swiggy.android.screenshotcapture.kit.k) it3.next()).f63355h.b;
                        if (j6 < j5) {
                        }
                    }
                    return new m(new in.swiggy.android.screenshotcapture.kit.l(strG, i2, str, arrayList3, j4, j6), list2.size());
                }
            }
            if (i4 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list3 = screenshotFlushManager$selectBatch$1.f63257c;
            list4 = screenshotFlushManager$selectBatch$1.b;
            aVar2 = screenshotFlushManager$selectBatch$1.f63256a;
            kotlin.l.b(objF);
        }
        list2 = list3;
        aVar3 = aVar2;
        list = list4;
        if (list.isEmpty()) {
            return new m(null, list2.size());
        }
        str = ((in.swiggy.android.screenshotcapture.kit.k) CollectionsKt.U(list)).f63355h.f63366f;
        arrayList2 = new ArrayList();
        while (r4.hasNext()) {
            if (!Intrinsics.e(((in.swiggy.android.screenshotcapture.kit.k) obj2).f63355h.f63366f, str)) {
                break;
                break;
            }
            arrayList2.add(obj2);
        }
        arrayList3 = new ArrayList();
        j2 = aVar3.r;
        while (r1.hasNext()) {
            if (arrayList3.isEmpty()) {
            }
            arrayList3.add(kVar);
            j2 -= kVar.f63350c;
        }
        strG = androidx.compose.ui.unit.a.g();
        i2 = this.f63305g;
        this.f63305g = i2 + 1;
        it2 = arrayList3.iterator();
        if (!it2.hasNext()) {
            retrofit2.b.a();
            return null;
        }
        j3 = ((in.swiggy.android.screenshotcapture.kit.k) it2.next()).f63355h.b;
        loop2: while (true) {
            j4 = j3;
            do {
                if (!it2.hasNext()) {
                    break loop2;
                    break loop2;
                }
                j3 = ((in.swiggy.android.screenshotcapture.kit.k) it2.next()).f63355h.b;
            } while (j4 <= j3);
        }
        it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            retrofit2.b.a();
            return null;
        }
        j5 = ((in.swiggy.android.screenshotcapture.kit.k) it3.next()).f63355h.b;
        while (true) {
            j6 = j5;
            while (it3.hasNext()) {
                j5 = ((in.swiggy.android.screenshotcapture.kit.k) it3.next()).f63355h.b;
                if (j6 < j5) {
                }
            }
            return new m(new in.swiggy.android.screenshotcapture.kit.l(strG, i2, str, arrayList3, j4, j6), list2.size());
        }
        List list6 = (List) objF;
        if (list6.isEmpty()) {
            return new m(null, 0);
        }
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        kotlinx.coroutines.scheduling.d dVar = in.swiggy.android.commons.utils.e.f31962c;
        ScreenshotFlushManager$selectBatch$2 screenshotFlushManager$selectBatch$2 = new ScreenshotFlushManager$selectBatch$2(list6, null);
        screenshotFlushManager$selectBatch$1.f63256a = aVar3;
        screenshotFlushManager$selectBatch$1.f63260f = 2;
        objF = kotlinx.coroutines.n.D(dVar, screenshotFlushManager$selectBatch$2, screenshotFlushManager$selectBatch$1);
        if (objF != obj) {
            Pair pair2 = (Pair) objF;
            list = (List) pair2.f87263a;
            list2 = (List) pair2.b;
            if (!list2.isEmpty()) {
                List list7 = list2;
                arrayList = new ArrayList(b0.q(list7, 10));
                it = list7.iterator();
                while (it.hasNext()) {
                    arrayList.add(((in.swiggy.android.screenshotcapture.kit.k) it.next()).f63349a);
                }
                screenshotFlushManager$selectBatch$1.f63256a = aVar3;
                screenshotFlushManager$selectBatch$1.b = list;
                screenshotFlushManager$selectBatch$1.f63257c = list2;
                screenshotFlushManager$selectBatch$1.f63260f = 3;
                objB = !arrayList.isEmpty() ? Unit.f87273a : Unit.f87273a;
                if (objB != obj) {
                    aVar2 = aVar3;
                    list3 = list2;
                    list4 = list;
                    list2 = list3;
                    aVar3 = aVar2;
                    list = list4;
                }
            }
            if (list.isEmpty()) {
                return new m(null, list2.size());
            }
            str = ((in.swiggy.android.screenshotcapture.kit.k) CollectionsKt.U(list)).f63355h.f63366f;
            arrayList2 = new ArrayList();
            while (r4.hasNext()) {
                if (!Intrinsics.e(((in.swiggy.android.screenshotcapture.kit.k) obj2).f63355h.f63366f, str)) {
                    break;
                    break;
                }
                arrayList2.add(obj2);
            }
            arrayList3 = new ArrayList();
            j2 = aVar3.r;
            while (r1.hasNext()) {
                if (arrayList3.isEmpty()) {
                }
                arrayList3.add(kVar);
                j2 -= kVar.f63350c;
            }
            strG = androidx.compose.ui.unit.a.g();
            i2 = this.f63305g;
            this.f63305g = i2 + 1;
            it2 = arrayList3.iterator();
            if (!it2.hasNext()) {
                retrofit2.b.a();
                return null;
            }
            j3 = ((in.swiggy.android.screenshotcapture.kit.k) it2.next()).f63355h.b;
            loop2: while (true) {
                j4 = j3;
                do {
                    if (!it2.hasNext()) {
                        break loop2;
                        break loop2;
                    }
                    j3 = ((in.swiggy.android.screenshotcapture.kit.k) it2.next()).f63355h.b;
                } while (j4 <= j3);
            }
            it3 = arrayList3.iterator();
            if (!it3.hasNext()) {
                retrofit2.b.a();
                return null;
            }
            j5 = ((in.swiggy.android.screenshotcapture.kit.k) it3.next()).f63355h.b;
            while (true) {
                j6 = j5;
                while (it3.hasNext()) {
                    j5 = ((in.swiggy.android.screenshotcapture.kit.k) it3.next()).f63355h.b;
                    if (j6 < j5) {
                    }
                }
                return new m(new in.swiggy.android.screenshotcapture.kit.l(strG, i2, str, arrayList3, j4, j6), list2.size());
            }
        }
        return obj;
    }
}
