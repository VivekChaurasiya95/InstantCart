package in.swiggy.android.instamartcommons.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.instamartcommons.imReels.model.ReelItemState;
import in.swiggy.android.instamartcommons.imReels.view.ImReelItemView;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public static final /* synthetic */ int z = 0;
    public in.swiggy.android.instamartcommons.imReels.model.a w;
    public final ImReelItemView x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 1, null, null);
        this.y = -1L;
        ImReelItemView imReelItemView = (ImReelItemView) objArrX[0];
        this.x = imReelItemView;
        imReelItemView.setTag(null);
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
        if (111 != i2) {
            return false;
        }
        Z((in.swiggy.android.instamartcommons.imReels.model.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamartcommons.imReels.model.a aVar) {
        this.w = aVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(111);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamartcommons.imReels.model.a aVar = this.w;
        long j3 = j2 & 7;
        ReelItemState reelItemState = null;
        if (j3 != 0) {
            ObservableField observableField = aVar != null ? aVar.f55180e : null;
            R(0, observableField);
            if (observableField != null) {
                reelItemState = (ReelItemState) observableField.e();
            }
        }
        if (j3 != 0) {
            this.x.setReelItemState(reelItemState);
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
