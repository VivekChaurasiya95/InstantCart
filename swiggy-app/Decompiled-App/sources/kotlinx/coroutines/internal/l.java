package kotlinx.coroutines.internal;

import in.swiggy.android.dagger.j4;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88121e = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f88122f = AtomicLongFieldUpdater.newUpdater(l.class, "_state$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88123g = new com.google.android.play.core.appupdate.internal.l("REMOVE_FROZEN", 2);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f88124a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f88125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f88126d;

    public l(int i2, boolean z) {
        this.f88124a = i2;
        this.b = z;
        int i3 = i2 - 1;
        this.f88125c = i3;
        this.f88126d = new AtomicReferenceArray(i2);
        if (i3 > 1073741823) {
            defpackage.e.f("Check failed.");
            throw null;
        }
        if ((i2 & i3) == 0) {
            return;
        }
        defpackage.e.f("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f88122f;
            long j2 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j2) != 0) {
                return (2305843009213693952L & j2) != 0 ? 2 : 1;
            }
            int i2 = (int) (1073741823 & j2);
            int i3 = (int) ((1152921503533105152L & j2) >> 30);
            int i4 = this.f88125c;
            if (((i3 + 2) & i4) == (i2 & i4)) {
                return 1;
            }
            boolean z = this.b;
            AtomicReferenceArray atomicReferenceArray = this.f88126d;
            if (z || atomicReferenceArray.get(i3 & i4) == null) {
                l lVar = this;
                if (f88122f.compareAndSet(lVar, j2, ((-1152921503533105153L) & j2) | (((long) ((i3 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i3 & i4, obj);
                    l lVarC = lVar;
                    while ((atomicLongFieldUpdater.get(lVarC) & FileUtils.ONE_EB) != 0) {
                        lVarC = lVarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = lVarC.f88126d;
                        int i5 = lVarC.f88125c & i3;
                        Object obj2 = atomicReferenceArray2.get(i5);
                        if ((obj2 instanceof k) && ((k) obj2).f88120a == i3) {
                            atomicReferenceArray2.set(i5, obj);
                        } else {
                            lVarC = null;
                        }
                        if (lVarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = lVar;
            } else {
                int i6 = this.f88124a;
                if (i6 < 1024 || ((i3 - i2) & 1073741823) > (i6 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f88122f;
            long j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((FileUtils.ONE_EB & j2) != 0) {
                return false;
            }
            l lVar = this;
            if (atomicLongFieldUpdater.compareAndSet(lVar, j2, 2305843009213693952L | j2)) {
                return true;
            }
            this = lVar;
        }
    }

    public final l c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        l lVar;
        while (true) {
            atomicLongFieldUpdater = f88122f;
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & FileUtils.ONE_EB) != 0) {
                lVar = this;
                break;
            }
            long j3 = FileUtils.ONE_EB | j2;
            lVar = this;
            if (atomicLongFieldUpdater.compareAndSet(lVar, j2, j3)) {
                j2 = j3;
                break;
            }
            this = lVar;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88121e;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(lVar);
            if (lVar2 != null) {
                return lVar2;
            }
            l lVar3 = new l(lVar.f88124a * 2, lVar.b);
            int i2 = (int) (1073741823 & j2);
            int i3 = (int) ((1152921503533105152L & j2) >> 30);
            while (true) {
                int i4 = lVar.f88125c;
                int i5 = i2 & i4;
                if (i5 != (i4 & i3)) {
                    Object kVar = lVar.f88126d.get(i5);
                    if (kVar == null) {
                        kVar = new k(i2);
                    }
                    lVar3.f88126d.set(lVar3.f88125c & i2, kVar);
                    i2++;
                }
            }
            atomicLongFieldUpdater.set(lVar3, (-1152921504606846977L) & j2);
            j4.x(atomicReferenceFieldUpdater, lVar, lVar3);
        }
    }

    public final Object d() {
        l lVarC = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f88122f;
            long j2 = atomicLongFieldUpdater.get(lVarC);
            if ((j2 & FileUtils.ONE_EB) != 0) {
                return f88123g;
            }
            int i2 = (int) (j2 & 1073741823);
            int i3 = lVarC.f88125c;
            int i4 = i2 & i3;
            if ((((int) ((1152921503533105152L & j2) >> 30)) & i3) != i4) {
                AtomicReferenceArray atomicReferenceArray = lVarC.f88126d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = lVarC.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof k)) {
                    long j3 = (i2 + 1) & 1073741823;
                    if (f88122f.compareAndSet(lVarC, j2, (j2 & (-1073741824)) | j3)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    lVarC = this;
                    if (z) {
                        while (true) {
                            long j4 = atomicLongFieldUpdater.get(lVarC);
                            int i5 = (int) (j4 & 1073741823);
                            if ((j4 & FileUtils.ONE_EB) != 0) {
                                lVarC = lVarC.c();
                            } else {
                                l lVar = lVarC;
                                if (f88122f.compareAndSet(lVar, j4, (j4 & (-1073741824)) | j3)) {
                                    lVar.f88126d.set(i5 & lVar.f88125c, null);
                                    lVarC = null;
                                } else {
                                    lVarC = lVar;
                                }
                            }
                            if (lVarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
