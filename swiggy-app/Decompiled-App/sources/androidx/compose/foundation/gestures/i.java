package androidx.compose.foundation.gestures;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.compose.ui.p implements androidx.compose.ui.node.h, androidx.compose.ui.node.x0 {
    public Orientation o;
    public final j1 p;
    public boolean q;
    public c r;
    public final c1 s;
    public boolean u;
    public boolean w;
    public final androidx.appcompat.app.w t = new androidx.appcompat.app.w(1);
    public long v = -1;

    public i(Orientation orientation, j1 j1Var, boolean z, c cVar, c1 c1Var) {
        this.o = orientation;
        this.p = j1Var;
        this.q = z;
        this.r = cVar;
        this.s = c1Var;
    }

    public static final float a1(i iVar, c cVar, long j2) {
        char c2;
        float f2;
        long j3;
        androidx.compose.ui.geometry.c cVar2;
        int iCompare;
        long j4 = iVar.v;
        androidx.compose.runtime.collection.c cVar3 = (androidx.compose.runtime.collection.c) iVar.t.f330a;
        int i2 = cVar3.f6311c - 1;
        Object[] objArr = cVar3.f6310a;
        if (i2 < objArr.length) {
            cVar2 = null;
            while (true) {
                if (i2 < 0) {
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    j3 = 4294967295L;
                    break;
                }
                androidx.compose.ui.geometry.c cVar4 = (androidx.compose.ui.geometry.c) ((f) objArr[i2]).f3350a.invoke();
                if (cVar4 != null) {
                    long jC = cVar4.c();
                    long jG0 = com.facebook.appevents.cloudbridge.c.g0(iVar.b1());
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    int i3 = g.f3352a[iVar.o.ordinal()];
                    if (i3 == 1) {
                        c2 = SafeJsonPrimitive.NULL_CHAR;
                        j3 = 4294967295L;
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jC & 4294967295L)), Float.intBitsToFloat((int) (jG0 & 4294967295L)));
                    } else {
                        if (i3 != 2) {
                            androidx.work.impl.model.p.j();
                            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        c2 = SafeJsonPrimitive.NULL_CHAR;
                        j3 = 4294967295L;
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jC >> 32)), Float.intBitsToFloat((int) (jG0 >> 32)));
                    }
                    if (iCompare > 0) {
                        if (cVar2 != null) {
                            break;
                        }
                        cVar2 = cVar4;
                        break;
                    }
                    cVar2 = cVar4;
                }
                i2--;
            }
        } else {
            c2 = SafeJsonPrimitive.NULL_CHAR;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            j3 = 4294967295L;
            cVar2 = null;
        }
        if (cVar2 == null) {
            androidx.compose.ui.geometry.c cVar5 = iVar.u ? (androidx.compose.ui.geometry.c) iVar.s.invoke() : null;
            if (cVar5 == null) {
                return f2;
            }
            cVar2 = cVar5;
        }
        long jG1 = com.facebook.appevents.cloudbridge.c.g0(j4);
        int i4 = g.f3352a[iVar.o.ordinal()];
        if (i4 == 1) {
            float f3 = cVar2.b;
            return cVar.a(f3 - ((int) (j2 & j3)), cVar2.f6995d - f3, Float.intBitsToFloat((int) (jG1 & j3)));
        }
        if (i4 == 2) {
            float f4 = cVar2.f6993a;
            return cVar.a(f4 - ((int) (j2 >> c2)), cVar2.f6994c - f4, Float.intBitsToFloat((int) (jG1 >> c2)));
        }
        androidx.work.impl.model.p.j();
        return f2;
    }

    public static boolean c1(i iVar, androidx.compose.ui.geometry.c cVar, long j2, long j3, int i2) {
        if ((i2 & 1) != 0) {
            j2 = iVar.b1();
        }
        long j4 = j2;
        if ((i2 & 2) != 0) {
            j3 = 0;
        }
        long jE1 = iVar.e1(cVar, j4, j3);
        return Math.abs(Float.intBitsToFloat((int) (jE1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jE1 & 4294967295L))) <= 0.5f;
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.x0
    public final void a(long j2) {
        int iF;
        long j3;
        long jB1 = b1();
        this.v = j2;
        int i2 = g.f3352a[this.o.ordinal()];
        if (i2 == 1) {
            iF = Intrinsics.f((int) (j2 & 4294967295L), (int) (jB1 & 4294967295L));
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            iF = Intrinsics.f((int) (j2 >> 32), (int) (jB1 >> 32));
        }
        if (iF >= 0) {
            return;
        }
        if (this.q) {
            j3 = 0;
        } else {
            j3 = this.o == Orientation.Vertical ? ((long) (((int) (jB1 & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L : ((long) (((int) (jB1 >> 32)) - ((int) (j2 >> 32)))) << 32;
        }
        long j4 = j3;
        androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) this.s.invoke();
        if (cVar == null || this.w || this.u || !c1(this, cVar, jB1, 0L, 2) || c1(this, cVar, 0L, j4, 1)) {
            return;
        }
        this.u = true;
        d1(j4);
    }

    public final long b1() {
        long j2 = this.v;
        if (androidx.compose.ui.unit.m.b(j2, -1L)) {
            return 0L;
        }
        return j2;
    }

    public final void d1(long j2) {
        c cVar = this.r;
        if (cVar == null) {
            cVar = (c) androidx.compose.ui.node.c0.a(this, e.f3348a);
        }
        c cVar2 = cVar;
        if (this.w) {
            androidx.compose.foundation.internal.a.c("launchAnimation called when previous animation was running");
        }
        c cVar3 = this.r;
        if (cVar3 == null) {
            cVar3 = (c) androidx.compose.ui.node.c0.a(this, e.f3348a);
        }
        cVar3.getClass();
        c.f3345a.getClass();
        kotlinx.coroutines.n.w(O0(), null, CoroutineStart.UNDISPATCHED, new ContentInViewNode$launchAnimation$2(this, new r1(b.b), cVar2, j2, null), 1);
    }

    public final long e1(androidx.compose.ui.geometry.c cVar, long j2, long j3) {
        long jG0 = com.facebook.appevents.cloudbridge.c.g0(j2);
        int i2 = g.f3352a[this.o.ordinal()];
        if (i2 == 1) {
            c cVar2 = this.r;
            if (cVar2 == null) {
                cVar2 = (c) androidx.compose.ui.node.c0.a(this, e.f3348a);
            }
            float f2 = cVar.b;
            return (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(cVar2.a(f2 - ((int) (j3 & 4294967295L)), cVar.f6995d - f2, Float.intBitsToFloat((int) (jG0 & 4294967295L))))) & 4294967295L);
        }
        if (i2 != 2) {
            androidx.work.impl.model.p.j();
            return 0L;
        }
        c cVar3 = this.r;
        if (cVar3 == null) {
            cVar3 = (c) androidx.compose.ui.node.c0.a(this, e.f3348a);
        }
        float f3 = cVar.f6993a;
        return (((long) Float.floatToRawIntBits(cVar3.a(f3 - ((int) (j3 >> 32)), cVar.f6994c - f3, Float.intBitsToFloat((int) (jG0 >> 32))))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
    }
}
