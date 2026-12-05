package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.ExcludeSpacingTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g A;
    public long B;
    public final NormalButton w;
    public final DlsTextView x;
    public final ExcludeSpacingTextView y;
    public in.swiggy.android.menupage.widgetviewmodel.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.empty_filter_icon, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        NormalButton normalButton = (NormalButton) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ExcludeSpacingTextView excludeSpacingTextView = (ExcludeSpacingTextView) objArrX[1];
        this.w = normalButton;
        this.x = dlsTextView;
        this.y = excludeSpacingTextView;
        this.B = -1L;
        constraintLayout.setTag(null);
        normalButton.setTag(null);
        dlsTextView.setTag(null);
        excludeSpacingTextView.setTag(null);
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
        this.z = (in.swiggy.android.menupage.widgetviewmodel.f) obj;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        boolean z;
        String str2;
        String str3;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.menupage.widgetviewmodel.f fVar = this.z;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = fVar != null ? fVar.f57011c : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 50) != 0) {
                ObservableBoolean observableBoolean = fVar != null ? fVar.f57014f : null;
                R(1, observableBoolean);
                z = !(observableBoolean != null ? observableBoolean.b : false);
            } else {
                z = false;
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField3 = fVar != null ? fVar.f57013e : null;
                j3 = 56;
                R(2, observableField3);
                str2 = observableField3 != null ? (String) observableField3.e() : null;
                if ((j2 & 48) != 0 || fVar == null) {
                    gVar = null;
                } else {
                    gVar = this.A;
                    if (gVar == null) {
                        gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(15);
                        this.A = gVar;
                    }
                    gVar.b = fVar;
                }
                if ((j2 & j3) == 0) {
                    str = null;
                } else {
                    if (fVar != null) {
                        observableField = fVar.f57012d;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
            } else {
                j3 = 56;
            }
            if ((j2 & 48) != 0) {
                gVar = null;
            } else {
                gVar = null;
            }
            if ((j2 & j3) == 0) {
                str = null;
            } else {
                if (fVar != null) {
                    observableField = fVar.f57012d;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
        } else {
            j3 = 56;
            str = null;
            z = false;
            str2 = null;
            str3 = null;
            gVar = null;
        }
        long j4 = j2 & 32;
        int i2 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceHeader5 : 0;
        if ((j2 & 52) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if (j4 != 0) {
            this.w.setButtonType(ButtonType.Tertiary);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i2);
        }
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.o0(this.w, gVar);
        }
        if ((j2 & 50) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 49) != 0) {
            com.bumptech.glide.d.y0(this.y, str3);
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
