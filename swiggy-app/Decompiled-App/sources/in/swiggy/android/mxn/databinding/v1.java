package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final AppCompatTextView A;
    public final AppCompatTextView B;
    public long C;
    public final View w;
    public final View x;
    public final AppCompatImageView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.background_view, 5);
        sparseIntArray.put(in.swiggy.android.mxn.k.gradient_divider, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        View view2 = (View) objArrX[5];
        View view3 = (View) objArrX[6];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = view2;
        this.x = view3;
        this.y = appCompatImageView;
        this.z = linearLayout;
        this.A = appCompatTextView;
        this.B = appCompatTextView2;
        this.C = -1L;
        appCompatImageView.setTag(null);
        linearLayout.setTag(null);
        appCompatTextView.setTag(null);
        appCompatTextView2.setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        if (obj != null) {
            defpackage.e.c();
            return false;
        }
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        if ((j2 & 3) != 0) {
            com.facebook.appevents.c.z0(this.y, false);
            androidx.compose.foundation.text.contextmenu.internal.z.P(this.y, null, 0);
            com.facebook.appevents.c.z0(this.z, false);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.A, null);
            com.bumptech.glide.d.y0(this.A, null);
            this.A.setTextColor(0);
            this.A.setTextSize(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            com.facebook.appevents.c.z0(this.A, false);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.B, null);
            com.bumptech.glide.d.y0(this.B, null);
            this.B.setTextSize(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            com.facebook.appevents.c.z0(this.B, false);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2L;
        }
        C();
    }
}
