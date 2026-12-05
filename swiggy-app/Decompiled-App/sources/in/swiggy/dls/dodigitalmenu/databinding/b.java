package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.google.android.material.button.MaterialButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final SparseIntArray C;
    public in.swiggy.android.dodineoutwidgets.databinding.b A;
    public long B;
    public final DlsTextView w;
    public final DlsTextView x;
    public final MaterialButton y;
    public in.swiggy.android.doutils.viewmodels.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.digital_menu_error_image, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = z.y(gVar, viewArr, 5, null, C);
        View view = viewArr[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrY[0];
        DlsTextView dlsTextView = (DlsTextView) objArrY[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[1];
        MaterialButton materialButton = (MaterialButton) objArrY[3];
        super(4, view, gVar);
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = materialButton;
        this.B = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        materialButton.setTag(null);
        L(viewArr);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.doutils.viewmodels.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.z = aVar;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.android.dodineoutwidgets.databinding.b bVar;
        String str;
        String str2;
        int iF;
        String str3;
        in.swiggy.android.dodineoutwidgets.databinding.b bVar2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.doutils.viewmodels.a aVar = this.z;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                ObservableField observableField = aVar != null ? aVar.s : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 50) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = aVar != null ? aVar.q : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 48) == 0 || aVar == null) {
                j3 = 56;
                bVar2 = null;
            } else {
                bVar2 = this.A;
                if (bVar2 == null) {
                    j3 = 56;
                    bVar2 = new in.swiggy.android.dodineoutwidgets.databinding.b(5);
                    this.A = bVar2;
                } else {
                    j3 = 56;
                }
                bVar2.b = aVar;
            }
            if ((j2 & 52) == 0) {
                str3 = null;
            } else {
                ObservableField observableField3 = aVar != null ? aVar.f47375j : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j3) == 0) {
                bVar = bVar2;
                str2 = null;
            } else {
                ObservableField observableField4 = aVar != null ? aVar.f47377l : null;
                R(3, observableField4);
                if (observableField4 != null) {
                    in.swiggy.android.dodineoutwidgets.databinding.b bVar3 = bVar2;
                    str2 = (String) observableField4.e();
                    bVar = bVar3;
                } else {
                    bVar = bVar2;
                    str2 = null;
                }
            }
        } else {
            j3 = 56;
            bVar = null;
            str = null;
            str2 = null;
            iF = 0;
            str3 = null;
        }
        long j4 = j2 & 32;
        int i2 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceButton3 : 0;
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & 52) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if ((49 & j2) != 0) {
            kotlin.jvm.internal.m.Y(this.y, iF);
        }
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.o0(this.y, bVar);
        }
        if ((j2 & 50) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if (j4 != 0) {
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
            this.B = 32L;
        }
        C();
    }
}
