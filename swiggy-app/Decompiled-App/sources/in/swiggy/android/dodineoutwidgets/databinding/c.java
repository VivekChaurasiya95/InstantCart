package in.swiggy.android.dodineoutwidgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.google.android.material.button.MaterialButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends androidx.databinding.z {
    public static final SparseIntArray C;
    public b A;
    public long B;
    public final DlsTextView w;
    public final DlsTextView x;
    public final MaterialButton y;
    public in.swiggy.android.doutils.viewmodels.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.buy_deal_error_image, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 5, null, C);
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

    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        String str3;
        int iF;
        b bVar;
        String str4;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.doutils.viewmodels.a aVar = this.z;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                ObservableField observableField3 = aVar != null ? aVar.s : null;
                R(0, observableField3);
                iF = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 50) != 0) {
                ObservableField observableField4 = aVar != null ? aVar.q : null;
                j3 = 56;
                R(1, observableField4);
                str4 = observableField4 != null ? (String) observableField4.e() : null;
                if ((j2 & 48) != 0 || aVar == null) {
                    bVar = null;
                } else {
                    bVar = this.A;
                    if (bVar == null) {
                        bVar = new b(0);
                        this.A = bVar;
                    }
                    bVar.b = aVar;
                }
                if ((j2 & 52) == 0) {
                    str2 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.f47375j;
                    } else {
                        observableField2 = null;
                    }
                    R(2, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j3) == 0) {
                    str = str4;
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f47377l;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        String str5 = str4;
                        str3 = (String) observableField.e();
                        str = str5;
                    } else {
                        str = str4;
                        str3 = null;
                    }
                }
            } else {
                j3 = 56;
            }
            if ((j2 & 48) != 0) {
                bVar = null;
            } else {
                bVar = null;
            }
            if ((j2 & 52) == 0) {
                str2 = null;
            } else {
                if (aVar != null) {
                    observableField2 = aVar.f47375j;
                } else {
                    observableField2 = null;
                }
                R(2, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j3) == 0) {
                str = str4;
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f47377l;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    String str6 = str4;
                    str3 = (String) observableField.e();
                    str = str6;
                } else {
                    str = str4;
                    str3 = null;
                }
            }
        } else {
            j3 = 56;
            str = null;
            str2 = null;
            str3 = null;
            iF = 0;
            bVar = null;
        }
        long j4 = j2 & 32;
        int i2 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceButton3 : 0;
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j2 & 52) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j2 & 49) != 0) {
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
