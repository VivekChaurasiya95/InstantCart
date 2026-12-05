package in.swiggy.android.searchcommons.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public long A;
    public final DlsTextView w;
    public final ImageView x;
    public final DlsTextView y;
    public in.swiggy.android.searchcommons.error.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.x = imageView;
        this.y = dlsTextView2;
        this.A = -1L;
        dlsTextView.setTag(null);
        imageView.setTag(null);
        dlsTextView2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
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
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.searchcommons.error.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.searchcommons.error.b bVar) {
        this.z = bVar;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.searchcommons.error.b bVar = this.z;
        int iF = 0;
        String str2 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField = bVar != null ? bVar.f63497c : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            }
            if ((j2 & 26) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = bVar != null ? bVar.f63496a : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 28) != 0) {
                ObservableField observableField3 = bVar != null ? bVar.b : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.e();
                }
            }
        } else {
            str = null;
        }
        if ((28 & j2) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & 25) != 0) {
            this.x.setImageResource(iF);
        }
        if ((j2 & 26) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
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
            this.A = 16L;
        }
        C();
    }
}
