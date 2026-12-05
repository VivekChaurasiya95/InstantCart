package io.ktor.utils.io.pool;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f86414e = AtomicLongFieldUpdater.newUpdater(b.class, ComposeSessionReplayConstants.CSS.TOP);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86415a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceArray f86416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f86417d;

    @NotNull
    private volatile /* synthetic */ long top;

    public b(int i2) {
        if (i2 <= 0) {
            kotlinx.io.a.q(l.i(i2, "capacity should be positive but it is "));
            throw null;
        }
        if (i2 > 536870911) {
            kotlinx.io.a.q(l.i(i2, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i2 * 4) - 1) * 2;
        this.f86415a = iHighestOneBit;
        this.b = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i3 = iHighestOneBit + 1;
        this.f86416c = new AtomicReferenceArray(i3);
        this.f86417d = new int[i3];
    }

    public Object a(Object obj) {
        return obj;
    }

    public abstract Object d();

    @Override // io.ktor.utils.io.pool.c
    public final void dispose() {
        while (e() != null) {
        }
    }

    public final Object e() {
        int i2;
        b bVar;
        while (true) {
            long j2 = this.top;
            if (j2 != 0) {
                long j3 = ((j2 >> 32) & 4294967295L) + 1;
                i2 = (int) (4294967295L & j2);
                if (i2 != 0) {
                    bVar = this;
                    if (f86414e.compareAndSet(bVar, j2, (j3 << 32) | ((long) this.f86417d[i2]))) {
                        break;
                    }
                    this = bVar;
                }
            }
            i2 = 0;
            bVar = this;
            break;
        }
        if (i2 == 0) {
            return null;
        }
        return bVar.f86416c.getAndSet(i2, null);
    }

    @Override // io.ktor.utils.io.pool.c
    public final void k1(Object obj) {
        b bVar;
        obj.getClass();
        obj.getClass();
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.b) + 1;
        int i2 = 0;
        while (i2 < 8) {
            AtomicReferenceArray atomicReferenceArray = this.f86416c;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    bVar = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = bVar;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        com.google.gson.internal.c.t("index should be positive");
                        return;
                    }
                    while (true) {
                        long j2 = this.top;
                        long j3 = ((((j2 >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.f86417d[iIdentityHashCode] = (int) (4294967295L & j2);
                        b bVar2 = this;
                        if (f86414e.compareAndSet(bVar2, j2, j3)) {
                            return;
                        } else {
                            this = bVar2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = bVar.f86415a;
            }
            i2++;
            this = bVar;
        }
    }

    @Override // io.ktor.utils.io.pool.c
    public final Object t0() {
        Object objA;
        Object objE = e();
        return (objE == null || (objA = a(objE)) == null) ? d() : objA;
    }
}
