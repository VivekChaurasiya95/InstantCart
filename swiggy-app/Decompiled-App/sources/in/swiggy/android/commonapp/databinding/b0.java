package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.view.SwiggyImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends androidx.databinding.z {
    public final SwiggyImageView w;
    public in.swiggy.android.feature.collection.viewmodel.b x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        this.w = swiggyImageView;
        this.y = -1L;
        constraintLayout.setTag(null);
        swiggyImageView.setTag(null);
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
        Z((in.swiggy.android.feature.collection.viewmodel.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.collection.viewmodel.b bVar) {
        this.x = bVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableField observableField;
        int i2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.collection.viewmodel.b bVar = this.x;
        long j3 = j2 & 7;
        String str = null;
        int i3 = 0;
        if (j3 != 0) {
            if (bVar != null) {
                i2 = bVar.f48262m;
                observableField = bVar.f48261l;
            } else {
                observableField = null;
                i2 = 0;
            }
            R(0, observableField);
            str = observableField != null ? (String) observableField.e() : null;
            i3 = i2;
        }
        if (j3 != 0) {
            com.google.android.play.core.splitinstall.l.H(this.w, str, i3, BucketKey$BucketKeyValue.MODERATE_LOW);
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
