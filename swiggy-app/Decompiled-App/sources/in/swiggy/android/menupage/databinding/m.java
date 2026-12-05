package in.swiggy.android.menupage.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final LinearLayout x;
    public final ImageView y;
    public in.swiggy.android.mxn.feature.home.offer.e z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.habit_milestone_info_subcontainer, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        this.w = dlsTextView;
        this.x = linearLayout;
        this.y = imageView;
        this.A = -1L;
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
        imageView.setTag(null);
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
        Z((in.swiggy.android.mxn.feature.home.offer.e) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.home.offer.e eVar) {
        this.z = eVar;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        Spanned spanned;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mxn.feature.home.offer.e eVar = this.z;
        boolean z = false;
        CharSequence charSequence = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                spanned = null;
            } else {
                ObservableField observableField = eVar != null ? eVar.f58996e : null;
                R(0, observableField);
                if (observableField != null) {
                    spanned = (Spanned) observableField.e();
                } else {
                    spanned = null;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableBoolean observableBoolean = eVar != null ? eVar.f58995d : null;
                j3 = 0;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            } else {
                j3 = 0;
            }
            if ((j2 & 28) != j3) {
                ObservableField observableField2 = eVar != null ? eVar.f58997f : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    charSequence = (String) observableField2.e();
                }
            }
            str = charSequence;
            charSequence = spanned;
        } else {
            j3 = 0;
            str = 0;
        }
        if ((j2 & 25) != j3) {
            com.bumptech.glide.d.y0(this.w, charSequence);
        }
        if ((j2 & 26) != j3) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 28) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str);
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
