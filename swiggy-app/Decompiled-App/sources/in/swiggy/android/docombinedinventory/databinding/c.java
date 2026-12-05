package in.swiggy.android.docombinedinventory.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.google.android.material.button.MaterialButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final SparseIntArray C;
    public b A;
    public long B;
    public final DlsTextView w;
    public final DlsTextView x;
    public final MaterialButton y;
    public in.swiggy.android.docombinedinventory.viewmodels.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.docombinedinventory.b.inner_layout, 4);
        sparseIntArray.put(in.swiggy.android.docombinedinventory.b.buy_deal_error_image, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, C);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        MaterialButton materialButton = (MaterialButton) objArrX[3];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = materialButton;
        this.B = -1L;
        relativeLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        materialButton.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.docombinedinventory.viewmodels.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.docombinedinventory.viewmodels.a aVar) {
        this.z = aVar;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        b bVar;
        String str;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.docombinedinventory.viewmodels.a aVar = this.z;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || aVar == null) {
                bVar = null;
            } else {
                bVar = this.A;
                if (bVar == null) {
                    bVar = new b(0);
                    this.A = bVar;
                }
                bVar.b = aVar;
            }
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.S : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = aVar != null ? aVar.T : null;
                j3 = 0;
                R(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
            } else {
                j3 = 0;
            }
        } else {
            j3 = 0;
            bVar = null;
            str = null;
        }
        long j4 = 8 & j2;
        int i2 = j4 != j3 ? in.swiggy.android.dls.f.textAppearanceButton3 : 0;
        if ((j2 & 14) != j3) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & 13) != j3) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0(this.y, bVar);
        }
        if (j4 != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i2);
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
