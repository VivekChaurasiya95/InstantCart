package in.swiggy.android.widget.commons.databinding;

import android.view.View;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.widget.commons.i;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends z {
    public i w;
    public final View x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 1, null, null);
        this.y = -1L;
        View view2 = (View) objArrX[0];
        this.x = view2;
        view2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((i) obj);
        return true;
    }

    public final void Z(i iVar) {
        this.w = iVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        float f5;
        int i4;
        boolean z;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        i iVar = this.w;
        long j4 = j2 & 7;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i5 = 0;
        if (j4 != 0) {
            long j5 = j2 & 6;
            if (j5 != 0) {
                if (iVar != null) {
                    f6 = iVar.f69586g;
                    f3 = iVar.f69588i;
                    f4 = iVar.f69587h;
                    i4 = iVar.f69583d;
                    f5 = iVar.f69585f;
                    z = iVar.f69582c;
                } else {
                    f5 = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                    z = false;
                    i4 = 0;
                }
                if (j5 != 0) {
                    j2 |= z ? 16L : 8L;
                }
                i3 = z ? 0 : 8;
            } else {
                j3 = 0;
                f5 = 0.0f;
                f3 = 0.0f;
                f4 = 0.0f;
                i3 = 0;
                i4 = 0;
            }
            ObservableInt observableInt = iVar != null ? iVar.f69584e : null;
            R(0, observableInt);
            i5 = observableInt != null ? observableInt.b : 0;
            f2 = f6;
            f6 = f5;
            i2 = i5;
            i5 = i4;
        } else {
            j3 = 0;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            i2 = 0;
            i3 = 0;
        }
        if ((j2 & 6) != j3) {
            this.x.setBackgroundColor(i5);
            m.d(this.x, i3);
            m.j0(this.x, f6);
            m.e0(this.x, f2);
            m.g0(this.x, f4);
            m.h0(this.x, f3);
        }
        if ((j2 & 7) != j3) {
            com.facebook.appevents.c.k0(this.x, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 4L;
        }
        C();
    }
}
