package androidx.room;

import androidx.lifecycle.LiveData;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends LiveData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f11831a;
    public final androidx.compose.foundation.text.input.internal.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f11832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f11833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f11834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f11835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CoroutineContext f11836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.work.impl.model.v f11837h;

    public o(u uVar, androidx.compose.foundation.text.input.internal.n nVar, String[] strArr, androidx.work.impl.model.v vVar) {
        CoroutineContext coroutineContext;
        nVar.getClass();
        this.f11831a = uVar;
        this.b = nVar;
        this.f11832c = new z(strArr, this);
        this.f11833d = new AtomicBoolean(true);
        this.f11834e = new AtomicBoolean(false);
        this.f11835f = new AtomicBoolean(false);
        if (uVar.p()) {
            coroutineContext = uVar.b;
            if (coroutineContext == null) {
                Intrinsics.l("transactionContext");
                throw null;
            }
        } else {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        this.f11836g = coroutineContext;
        this.f11837h = vVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba A[Catch: all -> 0x002e, Exception -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0031, blocks: (B:12:0x0029, B:44:0x00ba), top: B:65:0x0029, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9 A[LOOP:0: B:42:0x00b2->B:47:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #1 {all -> 0x002e, blocks: (B:12:0x0029, B:42:0x00b2, B:44:0x00ba, B:51:0x00d5, B:48:0x00cb, B:49:0x00d2), top: B:64:0x0021, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.room.o] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v4, types: [androidx.room.o] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.room.o] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.room.o] */
    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.lifecycle.LiveData, androidx.room.o] */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.room.o] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b0 -> B:42:0x00b2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00e4 -> B:56:0x00e5). Please report as a decompilation issue!!! */
    public static final Object a(o oVar, ContinuationImpl continuationImpl) {
        RoomTrackingLiveData$refresh$1 roomTrackingLiveData$refresh$1;
        ?? r2;
        int i2;
        ?? r3;
        if (continuationImpl instanceof RoomTrackingLiveData$refresh$1) {
            roomTrackingLiveData$refresh$1 = (RoomTrackingLiveData$refresh$1) continuationImpl;
            int i3 = roomTrackingLiveData$refresh$1.f11622e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                roomTrackingLiveData$refresh$1.f11622e = i3 - Integer.MIN_VALUE;
            } else {
                roomTrackingLiveData$refresh$1 = new RoomTrackingLiveData$refresh$1(oVar, continuationImpl);
            }
        } else {
            roomTrackingLiveData$refresh$1 = new RoomTrackingLiveData$refresh$1(oVar, continuationImpl);
        }
        Object objCall = roomTrackingLiveData$refresh$1.f11620c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r4 = roomTrackingLiveData$refresh$1.f11622e;
        try {
            if (r4 == 0) {
                kotlin.l.b(objCall);
                if (oVar.f11835f.compareAndSet(false, true)) {
                    i iVarJ = oVar.f11831a.j();
                    z zVar = oVar.f11832c;
                    zVar.getClass();
                    h0 h0Var = new h0(iVarJ, zVar);
                    LinkedHashMap linkedHashMap = iVarJ.f11818c;
                    g0 g0Var = iVarJ.b;
                    Pair pairG = g0Var.g(h0Var.a());
                    String[] strArr = (String[]) pairG.f87263a;
                    int[] iArr = (int[]) pairG.b;
                    m mVar = new m(h0Var, iArr, strArr);
                    ReentrantLock reentrantLock = iVarJ.f11819d;
                    reentrantLock.lock();
                    try {
                        m mVar2 = linkedHashMap.containsKey(h0Var) ? (m) p0.d(linkedHashMap, h0Var) : (m) linkedHashMap.put(h0Var, mVar);
                        reentrantLock.unlock();
                        if (mVar2 == null && g0Var.f11811h.d(iArr)) {
                            androidx.room.coroutines.o.a(new InvalidationTracker$addObserver$1(iVarJ, null));
                        }
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                r2 = oVar;
                if (oVar.f11834e.compareAndSet(false, true)) {
                    objCall = null;
                    i2 = 0;
                    r4 = r2;
                    while (r4.f11833d.compareAndSet(true, false)) {
                        roomTrackingLiveData$refresh$1.f11619a = r4;
                        roomTrackingLiveData$refresh$1.b = 1;
                        roomTrackingLiveData$refresh$1.f11622e = 1;
                        objCall = r4.f11837h.call();
                        if (objCall == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i2 = 1;
                    }
                    if (i2 != 0) {
                        r4.postValue(objCall);
                    }
                    r4.f11834e.set(false);
                    r3 = r4;
                } else {
                    i2 = 0;
                    r3 = r2;
                }
                if (i2 != 0) {
                }
                return Unit.f87273a;
            }
            if (r4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = roomTrackingLiveData$refresh$1.b;
            r4 = roomTrackingLiveData$refresh$1.f11619a;
            try {
                kotlin.l.b(objCall);
                r4 = r4;
                while (r4.f11833d.compareAndSet(true, false)) {
                    roomTrackingLiveData$refresh$1.f11619a = r4;
                    roomTrackingLiveData$refresh$1.b = 1;
                    roomTrackingLiveData$refresh$1.f11622e = 1;
                    objCall = r4.f11837h.call();
                    if (objCall == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i2 = 1;
                }
                if (i2 != 0) {
                    r4.postValue(objCall);
                }
                r4.f11834e.set(false);
                r3 = r4;
                if (i2 != 0 || !r3.f11833d.get()) {
                    return Unit.f87273a;
                }
                oVar = r3;
                r2 = oVar;
                if (oVar.f11834e.compareAndSet(false, true)) {
                    objCall = null;
                    i2 = 0;
                    r4 = r2;
                    while (r4.f11833d.compareAndSet(true, false)) {
                        roomTrackingLiveData$refresh$1.f11619a = r4;
                        roomTrackingLiveData$refresh$1.b = 1;
                        roomTrackingLiveData$refresh$1.f11622e = 1;
                        objCall = r4.f11837h.call();
                        if (objCall == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i2 = 1;
                    }
                    if (i2 != 0) {
                        r4.postValue(objCall);
                    }
                    r4.f11834e.set(false);
                    r3 = r4;
                } else {
                    i2 = 0;
                    r3 = r2;
                }
                if (i2 != 0) {
                }
                return Unit.f87273a;
            } catch (Exception e2) {
                throw new RuntimeException("Exception while computing database live data.", e2);
            }
        } catch (Throwable th2) {
            r4.f11834e.set(false);
            throw th2;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        super.onActive();
        androidx.compose.foundation.text.input.internal.n nVar = this.b;
        nVar.getClass();
        ((Set) nVar.f4810c).add(this);
        kotlinx.coroutines.n.w(this.f11831a.i(), this.f11836g, null, new RoomTrackingLiveData$onActive$1(this, null), 2);
    }

    @Override // androidx.lifecycle.LiveData
    public final void onInactive() {
        super.onInactive();
        androidx.compose.foundation.text.input.internal.n nVar = this.b;
        nVar.getClass();
        ((Set) nVar.f4810c).remove(this);
    }
}
