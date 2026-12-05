package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.expirytimer.ui.ExpiryTimerView;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.ReminderWidgetV2DataModel$ViewType;

/* JADX INFO: loaded from: classes8.dex */
public final class z1 extends androidx.databinding.z {
    public static final SparseIntArray K;
    public final ExpiryTimerView A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final ConstraintLayout D;
    public final ConstraintLayout E;
    public final DlsTextView F;
    public final AppCompatImageView G;
    public final DlsTextView H;
    public in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d I;
    public long J;
    public final MaterialCardView w;
    public final ImageView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.layout, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.textContent, 3);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.horizontal_container, 4);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.header_image, 5);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.heading, 6);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.chevron, 7);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.subTitle, 8);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.leftCtaLayout, 9);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.leftCta_textview, 10);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.ctaMetaImageView, 11);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.productImageView, 12);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.ctaImgView, 13);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.barrier, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, null, K);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        ImageView imageView = (ImageView) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[13];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[11];
        ExpiryTimerView expiryTimerView = (ExpiryTimerView) objArrX[1];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[10];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[12];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        this.w = materialCardView;
        this.x = imageView;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = expiryTimerView;
        this.B = appCompatImageView3;
        this.C = dlsTextView;
        this.D = constraintLayout;
        this.E = constraintLayout2;
        this.F = dlsTextView2;
        this.G = appCompatImageView4;
        this.H = dlsTextView3;
        this.J = -1L;
        materialCardView.setTag(null);
        expiryTimerView.setTag(null);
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
        this.I = (in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d) obj;
        synchronized (this) {
            this.J |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d dVar = this.I;
        long j3 = j2 & 3;
        int i2 = 0;
        if (j3 != 0) {
            z = dVar != null && dVar.f81743k == ReminderWidgetV2DataModel$ViewType.VIEW_TYPE_COMPACT;
            if (j3 != 0) {
                j2 = z ? j2 | 8 : j2 | 4;
            }
        } else {
            z = false;
        }
        if ((4 & j2) == 0) {
            z2 = false;
        } else {
            if ((dVar != null ? dVar.f81742j : null) == null) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        long j4 = j2 & 3;
        if (j4 != 0) {
            boolean z3 = z ? true : z2;
            if (j4 != 0) {
                j2 |= z3 ? 32L : 16L;
            }
            if (z3) {
                i2 = 8;
            }
        }
        if ((j2 & 3) != 0) {
            this.A.setVisibility(i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 2L;
        }
        C();
    }
}
