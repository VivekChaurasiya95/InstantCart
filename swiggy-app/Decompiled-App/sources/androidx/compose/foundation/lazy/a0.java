package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.f1;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.runtime.w2;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3730a;
    public final /* synthetic */ v0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f3731c;

    public /* synthetic */ a0(v0 v0Var, f1 f1Var, int i2) {
        this.f3730a = i2;
        this.f3731c = f1Var;
        this.b = v0Var;
    }

    @Override // androidx.compose.foundation.gestures.v0
    public final float a(float f2) {
        switch (this.f3730a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.a(f2);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010a  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public final int b(int i2) {
        v vVar;
        Object obj;
        int i3 = this.f3730a;
        Object obj2 = null;
        numValueOf = null;
        Integer numValueOf = null;
        f1 f1Var = this.f3731c;
        switch (i3) {
            case 0:
                u uVarI = ((d0) f1Var).i();
                if (uVarI.f4270k.isEmpty()) {
                    return 0;
                }
                int iC = c();
                if (i2 > e() || iC > i2) {
                    return ((i2 - c()) * in.swiggy.android.orderdetails.utils.b.o0(uVarI)) - d();
                }
                List list = uVarI.f4270k;
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj3 = list.get(i4);
                    if (((v) obj3).f4273a == i2) {
                        obj2 = obj3;
                        vVar = (v) obj2;
                        if (vVar != null) {
                            return vVar.o;
                        }
                        return 0;
                    }
                }
                vVar = (v) obj2;
                if (vVar != null) {
                    return vVar.o;
                }
                return 0;
            case 1:
                androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) f1Var;
                androidx.compose.foundation.lazy.grid.p pVarH = yVar.h();
                if (pVarH.f3849m.isEmpty()) {
                    return 0;
                }
                int iC2 = c();
                if (i2 > e() || iC2 > i2) {
                    int i5 = ((androidx.compose.foundation.lazy.grid.p) ((w2) yVar.f3883e).getValue()).f3846j;
                    return (((((i5 - 1) * (i2 < c() ? -1 : 1)) + (i2 - c())) / i5) * in.swiggy.android.widget.list.expandable.cta.di.a.S(pVarH)) - d();
                }
                List list2 = pVarH.f3849m;
                int size2 = list2.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        obj = list2.get(i6);
                        if (((androidx.compose.foundation.lazy.grid.q) obj).f3850a != i2) {
                            i6++;
                        }
                    } else {
                        obj = null;
                    }
                }
                androidx.compose.foundation.lazy.grid.q qVar = (androidx.compose.foundation.lazy.grid.q) obj;
                if (pVarH.q == Orientation.Vertical) {
                    if (qVar != null) {
                        numValueOf = Integer.valueOf((int) (qVar.t & 4294967295L));
                    }
                } else if (qVar != null) {
                    numValueOf = Integer.valueOf((int) (qVar.t >> 32));
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            default:
                androidx.compose.foundation.pager.f0 f0Var = (androidx.compose.foundation.pager.f0) f1Var;
                return (int) (kotlin.ranges.r.f(in.swiggy.android.widgetlist.menufooter.di.a.l(f0Var) + ((long) kotlin.math.c.b(((f0Var.p() * (i2 - f0Var.f4370d.d())) - (f0Var.k() * f0Var.p())) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), f0Var.f4374h, f0Var.f4373g) - in.swiggy.android.widgetlist.menufooter.di.a.l(f0Var));
        }
    }

    public final int c() {
        int i2 = this.f3730a;
        f1 f1Var = this.f3731c;
        switch (i2) {
            case 0:
                return ((d0) f1Var).f3759e.a();
            case 1:
                return ((androidx.compose.foundation.lazy.grid.y) f1Var).f3882d.a();
            default:
                return ((androidx.compose.foundation.pager.f0) f1Var).f4371e;
        }
    }

    public final int d() {
        int i2 = this.f3730a;
        f1 f1Var = this.f3731c;
        switch (i2) {
            case 0:
                return ((d0) f1Var).f3759e.b();
            case 1:
                return ((androidx.compose.foundation.lazy.grid.y) f1Var).f3882d.b();
            default:
                return ((androidx.compose.foundation.pager.f0) f1Var).f4372f;
        }
    }

    public final int e() {
        int i2 = this.f3730a;
        f1 f1Var = this.f3731c;
        switch (i2) {
            case 0:
                v vVar = (v) CollectionsKt.d0(((d0) f1Var).i().f4270k);
                if (vVar != null) {
                    return vVar.f4273a;
                }
                return 0;
            case 1:
                androidx.compose.foundation.lazy.grid.q qVar = (androidx.compose.foundation.lazy.grid.q) CollectionsKt.d0(((androidx.compose.foundation.lazy.grid.y) f1Var).h().f3849m);
                if (qVar != null) {
                    return qVar.f3850a;
                }
                return 0;
            default:
                return ((androidx.compose.foundation.pager.i) CollectionsKt.c0(((androidx.compose.foundation.pager.f0) f1Var).m().f4439a)).f4384a;
        }
    }

    public final void f(int i2, int i3) {
        int i4 = this.f3730a;
        f1 f1Var = this.f3731c;
        switch (i4) {
            case 0:
                ((d0) f1Var).l(i2, i3, true);
                break;
            case 1:
                ((androidx.compose.foundation.lazy.grid.y) f1Var).k(i2, i3, true);
                break;
            default:
                androidx.compose.foundation.pager.f0 f0Var = (androidx.compose.foundation.pager.f0) f1Var;
                float fP = f0Var.p();
                float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (fP != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = i3 / fP;
                }
                f0Var.v(i2, f2, true);
                break;
        }
    }
}
