package in.swiggy.android.nux.databinding;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends androidx.databinding.z {
    public final ImageView A;
    public long B;
    public final DlsTextView w;
    public boolean x;
    public String y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.B = -1L;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArrX[2];
        this.A = imageView;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (204 == i2) {
            this.y = (String) obj;
            synchronized (this) {
                this.B |= 1;
            }
            c(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS);
            C();
            return true;
        }
        if (14 == i2) {
            this.x = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.B |= 2;
            }
            c(14);
            C();
            return true;
        }
        if (48 != i2) {
            return false;
        }
        this.z = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.B |= 4;
        }
        c(48);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float dimension;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        String str = this.y;
        boolean z = this.x;
        boolean z2 = this.z;
        long j3 = j2 & 10;
        if (j3 != 0) {
            if (j3 != 0) {
                j2 |= z ? 128L : 64L;
            }
            DlsTextView dlsTextView = this.w;
            if (z) {
                resources = dlsTextView.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_6dp;
            } else {
                resources = dlsTextView.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            }
            dimension = resources.getDimension(i2);
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j4 = j2 & 12;
        int i3 = 0;
        if (j4 != 0) {
            if (j4 != 0) {
                j2 |= z2 ? 32L : 16L;
            }
            if (!z2) {
                i3 = 8;
            }
        }
        if ((12 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.A, i3);
        }
        if ((j2 & 10) != 0) {
            kotlin.jvm.internal.m.i0(this.w, dimension);
        }
        if ((j2 & 9) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 8L;
        }
        C();
    }
}
