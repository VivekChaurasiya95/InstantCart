package in.swiggy.android.searchresults.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.searchresults.j;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends z {
    public static final SparseIntArray D;
    public final ConstraintLayout A;
    public c1 B;
    public long C;
    public final DlsTextView w;
    public final ImageCard x;
    public final DlsTextView y;
    public in.swiggy.android.searchresults.instamartfeedback.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(j.f64067arrow, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        ImageCard imageCard = (ImageCard) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.x = imageCard;
        this.y = dlsTextView2;
        this.C = -1L;
        dlsTextView.setTag(null);
        imageCard.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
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
                this.C |= 1;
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
            this.C |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.searchresults.instamartfeedback.b) obj;
        synchronized (this) {
            this.C |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        h hVar;
        String str2;
        c1 c1Var;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.searchresults.instamartfeedback.b bVar = this.z;
        String str3 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || bVar == null) {
                j3 = 0;
                hVar = null;
                str2 = null;
                c1Var = null;
            } else {
                hVar = (h) bVar.o.getF87262a();
                str2 = bVar.p;
                c1Var = this.B;
                if (c1Var == null) {
                    c1Var = new c1(27);
                    this.B = c1Var;
                }
                c1Var.b = bVar;
            }
            if ((j2 & 13) == j3) {
                str = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.f64045m : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 14) != j3) {
                ObservableField observableField2 = bVar != null ? bVar.n : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                }
            }
        } else {
            j3 = 0;
            str = null;
            hVar = null;
            str2 = null;
            c1Var = null;
        }
        if ((14 & j2) != j3) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j2 & 12) != j3) {
            u.f(this.x, str2, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.facebook.appevents.c.o0(this.A, c1Var);
        }
        if ((j2 & 13) != j3) {
            com.bumptech.glide.d.y0(this.y, str);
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
            this.C = 8L;
        }
        C();
    }
}
