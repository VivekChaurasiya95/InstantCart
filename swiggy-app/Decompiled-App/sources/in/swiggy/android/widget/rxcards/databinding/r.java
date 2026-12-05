package in.swiggy.android.widget.rxcards.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends z {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.widget.rxcards.viewmodels.item.v z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.benefits_sub_layout, 4);
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.back_img, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, B);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.A = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
        Z((in.swiggy.android.widget.rxcards.viewmodels.item.v) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.rxcards.viewmodels.item.v vVar) {
        this.z = vVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        boolean z;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.item.v vVar = this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || vVar == null) {
            str = null;
            z = false;
            str2 = null;
            str3 = null;
        } else {
            str = vVar.b;
            z = vVar.f77979g;
            str2 = vVar.f77976d;
            str3 = vVar.f77977e;
        }
        if (j3 != 0) {
            com.google.android.play.core.splitinstall.l.K(this.w, str, BucketKey$BucketKeyValue.PASSIVE);
            com.bumptech.glide.d.y0(this.x, str2);
            com.bumptech.glide.d.y0(this.y, str3);
            com.facebook.appevents.c.z0(this.y, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 2L;
        }
        C();
    }
}
