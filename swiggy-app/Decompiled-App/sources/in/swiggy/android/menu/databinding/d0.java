package in.swiggy.android.menu.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.menu.header.t A;
    public long B;
    public final View w;
    public final ImageView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.divider, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        View view2 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = view2;
        this.x = imageView;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.B = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.t) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.t tVar) {
        this.A = tVar;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        Drawable drawable;
        String str3;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.menu.header.t tVar = this.A;
        String str4 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = tVar != null ? tVar.C1 : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 28) != 0) {
                if (tVar != null) {
                    drawable = (Drawable) tVar.p1.getF87262a();
                    observableField = tVar.x1;
                } else {
                    drawable = null;
                    observableField = null;
                }
                j3 = 0;
                R(2, observableField);
                str3 = observableField != null ? (String) observableField.e() : null;
            } else {
                j3 = 0;
                str3 = null;
                drawable = null;
            }
            if ((j2 & 26) != j3) {
                ObservableField observableField3 = tVar != null ? tVar.A1 : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.e();
                }
            }
            str = str4;
            str4 = str3;
        } else {
            j3 = 0;
            str = null;
            str2 = null;
            drawable = null;
        }
        if ((j2 & 28) != j3) {
            com.google.android.play.core.splitinstall.l.J(this.x, str4, drawable, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & 25) != j3) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 26) != j3) {
            com.bumptech.glide.d.y0(this.z, str);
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
            this.B = 16L;
        }
        C();
    }
}
