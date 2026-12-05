package in.swiggy.android.foodcartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.network.interceptors.v;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final SparseIntArray C;
    public b A;
    public long B;
    public final CardView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public k0 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.checkoutText, 3);
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.barrier, 4);
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.cartIconImage, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, C);
        CardView cardView = (CardView) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = cardView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.B = -1L;
        cardView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((k0) obj);
        return true;
    }

    public final void Z(k0 k0Var) {
        this.z = k0Var;
        synchronized (this) {
            this.B |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00df  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int iF;
        int i2;
        int iF2;
        String str;
        b bVar;
        String str2;
        int iF3;
        int iF4;
        String str3;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        Integer num2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        k0 k0Var = this.z;
        if ((255 & j2) != 0) {
            if ((j2 & 193) != 0) {
                ObservableField observableField3 = k0Var != null ? k0Var.W1 : null;
                R(0, observableField3);
                iF4 = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF4 = 0;
            }
            if ((j2 & 194) != 0) {
                ObservableField observableField4 = k0Var != null ? k0Var.G2 : null;
                j3 = 224;
                R(1, observableField4);
                iF2 = z.F(observableField4 != null ? (Integer) observableField4.e() : null);
            } else {
                j3 = 224;
                iF2 = 0;
            }
            if ((j2 & 192) == 0 || k0Var == null) {
                bVar = null;
            } else {
                bVar = this.A;
                if (bVar == null) {
                    bVar = new b(0);
                    this.A = bVar;
                }
                bVar.b = k0Var;
            }
            if ((j2 & 196) == 0) {
                str3 = null;
            } else {
                ObservableField observableField5 = k0Var != null ? k0Var.o2 : null;
                R(2, observableField5);
                if (observableField5 != null) {
                    str3 = (String) observableField5.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 200) != 0) {
                ObservableField observableField6 = k0Var != null ? k0Var.d2 : null;
                j4 = 208;
                R(3, observableField6);
                str2 = observableField6 != null ? (String) observableField6.e() : null;
                if ((j2 & j4) != 0) {
                    if (k0Var != null) {
                        observableField2 = k0Var.F2;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & j3) != 0) {
                    if (k0Var != null) {
                        observableField = k0Var.E2;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                    int i3 = iF4;
                    str = str3;
                    i2 = i3;
                } else {
                    int i4 = iF4;
                    str = str3;
                    i2 = i4;
                    iF = 0;
                }
            } else {
                j4 = 208;
            }
            if ((j2 & j4) != 0) {
                if (k0Var != null) {
                    observableField2 = k0Var.F2;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    num2 = (Integer) observableField2.e();
                } else {
                    num2 = null;
                }
                iF3 = z.F(num2);
            } else {
                iF3 = 0;
            }
            if ((j2 & j3) != 0) {
                if (k0Var != null) {
                    observableField = k0Var.E2;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = z.F(num);
                int i5 = iF4;
                str = str3;
                i2 = i5;
            } else {
                int i6 = iF4;
                str = str3;
                i2 = i6;
                iF = 0;
            }
        } else {
            j3 = 224;
            j4 = 208;
            iF = 0;
            i2 = 0;
            iF2 = 0;
            str = null;
            bVar = null;
            str2 = null;
            iF3 = 0;
        }
        if ((196 & j2) != 0 && z.p >= 4) {
            this.w.setContentDescription(str);
        }
        if ((j2 & 193) != 0) {
            this.w.setRadius(i2);
        }
        if ((j2 & 192) != 0) {
            androidx.transition.h.S(this.w, Haptic.Weak, bVar);
        }
        if ((128 & j2) != 0) {
            CardView cardView = this.w;
            com.facebook.appevents.c.W(cardView, cardView.getResources().getString(in.swiggy.android.foodcartcommons.f.accessibility_go_to_cart_page), null, null, null, null);
        }
        if ((j2 & j3) != 0) {
            this.x.setMinWidth(iF);
        }
        if ((j2 & j4) != 0) {
            v.E(this.x, iF3);
        }
        if ((j2 & 194) != 0) {
            v.B(this.x, iF2);
        }
        if ((j2 & 200) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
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
            this.B = 128L;
        }
        C();
    }
}
