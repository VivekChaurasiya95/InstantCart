package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.u;
import androidx.compose.foundation.lazy.v;
import androidx.compose.runtime.w2;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f3453a;
    public final /* synthetic */ j b;

    public c(d0 d0Var, j jVar) {
        this.f3453a = d0Var;
        this.b = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    @Override // androidx.compose.foundation.gestures.snapping.i
    public final float a(float f2) {
        d0 d0Var = this.f3453a;
        List list = d0Var.i().f4270k;
        int size = list.size();
        float f3 = Float.POSITIVE_INFINITY;
        float f4 = Float.NEGATIVE_INFINITY;
        for (int i2 = 0; i2 < size; i2++) {
            v vVar = (v) list.get(i2);
            v vVar2 = vVar != null ? vVar : null;
            if (vVar2 == null || !vVar2.s) {
                int iE = h.e(d0Var.i());
                int i3 = -d0Var.i().f4271l;
                int i4 = d0Var.i().p;
                int i5 = vVar.p;
                int i6 = vVar.o;
                int i7 = d0Var.i().n;
                float fA = i6 - this.b.a(iE, i5, i3, i4);
                if (fA <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fA > f4) {
                    f4 = fA;
                }
                if (fA >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fA < f3) {
                    f3 = fA;
                }
            }
        }
        char c2 = Math.abs(f2) >= ((u) ((w2) d0Var.f3760f).getValue()).f4268i.v0(400.0f) ? f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (char) 1 : (char) 2 : (char) 0;
        if (c2 == 0) {
            if (Math.abs(f3) <= Math.abs(f4)) {
                f4 = f3;
            }
        } else if (c2 == 1) {
            f4 = f3;
        } else if (c2 != 2) {
            f4 = 0.0f;
        }
        return (f4 == Float.POSITIVE_INFINITY || f4 == Float.NEGATIVE_INFINITY) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f4;
    }

    @Override // androidx.compose.foundation.gestures.snapping.i
    public final float b(float f2, float f3) {
        float fAbs = Math.abs(f3);
        List list = this.f3453a.i().f4270k;
        int i2 = 0;
        if (!list.isEmpty()) {
            int size = list.size();
            int size2 = list.size();
            int i3 = 0;
            while (i2 < size2) {
                i3 += ((v) list.get(i2)).p;
                i2++;
            }
            i2 = i3 / size;
        }
        float f4 = fAbs - i2;
        if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 = 0.0f;
        }
        return Math.signum(f3) * f4;
    }
}
