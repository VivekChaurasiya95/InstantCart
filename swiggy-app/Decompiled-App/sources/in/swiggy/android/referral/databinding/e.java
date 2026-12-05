package in.swiggy.android.referral.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.referral.xml.views.VerticalDottedDividerView;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final androidx.work.impl.model.z A;
    public static final SparseIntArray B;
    public final VerticalDottedDividerView w;
    public final d x;
    public final d y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        A = zVar;
        int i2 = in.swiggy.android.referral.f.item_compact_tracker_item;
        zVar.Q(0, new String[]{"item_compact_tracker_item", "item_compact_tracker_item"}, new int[]{1, 2}, new int[]{i2, i2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.referral.e.trackerDivider, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, A, B);
        VerticalDottedDividerView verticalDottedDividerView = (VerticalDottedDividerView) objArrX[3];
        d dVar = (d) objArrX[1];
        d dVar2 = (d) objArrX[2];
        this.w = verticalDottedDividerView;
        this.x = dVar;
        this.y = dVar2;
        this.z = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        if (dVar2 != null) {
            dVar2.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.z = 0L;
        }
        this.x.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.x.p() || this.y.p();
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
        this.x.t();
        this.y.t();
        C();
    }
}
