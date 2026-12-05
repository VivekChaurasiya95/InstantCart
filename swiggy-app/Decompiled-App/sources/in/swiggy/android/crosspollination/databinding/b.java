package in.swiggy.android.crosspollination.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.crosspollination.feature.bottommediasheet.view.BottomMediaSheet;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends z {
    public final BottomMediaSheet w;
    public final FrameLayout x;
    public in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        BottomMediaSheet bottomMediaSheet = (BottomMediaSheet) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = bottomMediaSheet;
        this.x = frameLayout;
        this.z = -1L;
        bottomMediaSheet.setTag(null);
        frameLayout.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (126 != i2) {
            return false;
        }
        Z((in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b bVar) {
        this.y = bVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(126);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b bVar = this.y;
        long j3 = j2 & 7;
        in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar = null;
        if (j3 != 0) {
            ObservableField observableFieldK1 = bVar != null ? bVar.k1() : null;
            R(0, observableFieldK1);
            if (observableFieldK1 != null) {
                aVar = (in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a) observableFieldK1.e();
            }
        }
        if (j3 != 0) {
            BottomMediaSheet bottomMediaSheet = this.w;
            bottomMediaSheet.getClass();
            if (aVar == null) {
                bottomMediaSheet.a();
            } else {
                bottomMediaSheet.setDataModel(aVar);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
