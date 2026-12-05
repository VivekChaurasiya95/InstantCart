package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends z {
    public static final SparseIntArray K;
    public final AppCompatTextView A;
    public final ConstraintLayout B;
    public final DlsTextView C;
    public final View D;
    public final DlsTextView E;
    public final DlsTextView F;
    public in.swiggy.android.dodigitalmenu.lda.d G;
    public r H;
    public r I;
    public long J;
    public final FullWidthButton w;
    public final View x;
    public final FullWidthButton y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.lda_content_scroll, 7);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.lda_age_circle, 8);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.lda_divider, 9);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.agree_button_overlay, 10);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.decline_button_overlay, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, null, K);
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[5];
        View view2 = (View) objArrX[10];
        FullWidthButton fullWidthButton2 = (FullWidthButton) objArrX[6];
        View view3 = (View) objArrX[11];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        View view4 = (View) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
        this.w = fullWidthButton;
        this.x = view2;
        this.y = fullWidthButton2;
        this.z = view3;
        this.A = appCompatTextView;
        this.B = constraintLayout;
        this.C = dlsTextView;
        this.D = view4;
        this.E = dlsTextView2;
        this.F = dlsTextView3;
        this.J = -1L;
        fullWidthButton.setTag(null);
        fullWidthButton2.setTag(null);
        appCompatTextView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
                this.J |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 16;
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
            this.J |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodigitalmenu.lda.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodigitalmenu.lda.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.J |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        ObservableField observableField;
        ObservableField observableField2;
        r rVar;
        String str2;
        r rVar2;
        String str3;
        String str4;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.dodigitalmenu.lda.d dVar = this.G;
        String str5 = null;
        if ((255 & j2) != 0) {
            j3 = 0;
            if ((j2 & 193) != 0) {
                observableField2 = dVar != null ? dVar.f45925i : null;
                R(0, observableField2);
                if (observableField2 != null) {
                }
            } else {
                observableField2 = null;
            }
            j5 = 224;
            if ((j2 & 192) == 0 || dVar == null) {
                rVar = null;
                rVar2 = null;
            } else {
                rVar = this.H;
                if (rVar == null) {
                    rVar = new r(1);
                    this.H = rVar;
                }
                rVar.b = dVar;
                rVar2 = this.I;
                if (rVar2 == null) {
                    rVar2 = new r(0);
                    this.I = rVar2;
                }
                rVar2.b = dVar;
            }
            if ((j2 & 194) != 0) {
                observableField = dVar != null ? dVar.f45926j : null;
                R(1, observableField);
                if (observableField != null) {
                }
            } else {
                observableField = null;
            }
            if ((j2 & 196) != 0) {
                ObservableField observableField6 = dVar != null ? dVar.f45922f : null;
                j6 = 208;
                R(2, observableField6);
                if (observableField6 != null) {
                    str2 = (String) observableField6.e();
                }
                if ((j2 & 200) == 0) {
                    str3 = null;
                } else {
                    if (dVar != null) {
                        observableField5 = dVar.f45924h;
                    } else {
                        observableField5 = null;
                    }
                    R(3, observableField5);
                    if (observableField5 != null) {
                        str3 = (String) observableField5.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.f45921e;
                    } else {
                        observableField4 = null;
                    }
                    j4 = 200;
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str4 = (String) observableField4.e();
                    }
                    if ((j2 & 224) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f45923g;
                        } else {
                            observableField3 = null;
                        }
                        R(5, observableField3);
                        if (observableField3 != null) {
                            str5 = (String) observableField3.e();
                        }
                    }
                    str = str5;
                } else {
                    j4 = 200;
                }
                str4 = null;
                if ((j2 & 224) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f45923g;
                    } else {
                        observableField3 = null;
                    }
                    R(5, observableField3);
                    if (observableField3 != null) {
                        str5 = (String) observableField3.e();
                    }
                }
                str = str5;
            } else {
                j6 = 208;
            }
            str2 = null;
            if ((j2 & 200) == 0) {
                str3 = null;
            } else {
                if (dVar != null) {
                    observableField5 = dVar.f45924h;
                } else {
                    observableField5 = null;
                }
                R(3, observableField5);
                if (observableField5 != null) {
                    str3 = (String) observableField5.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j6) != 0) {
                if (dVar != null) {
                    observableField4 = dVar.f45921e;
                } else {
                    observableField4 = null;
                }
                j4 = 200;
                R(4, observableField4);
                if (observableField4 != null) {
                    str4 = (String) observableField4.e();
                }
                if ((j2 & 224) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f45923g;
                    } else {
                        observableField3 = null;
                    }
                    R(5, observableField3);
                    if (observableField3 != null) {
                        str5 = (String) observableField3.e();
                    }
                }
                str = str5;
            } else {
                j4 = 200;
            }
            str4 = null;
            if ((j2 & 224) != 0) {
                if (dVar != null) {
                    observableField3 = dVar.f45923g;
                } else {
                    observableField3 = null;
                }
                R(5, observableField3);
                if (observableField3 != null) {
                    str5 = (String) observableField3.e();
                }
            }
            str = str5;
        } else {
            j3 = 0;
            j4 = 200;
            j5 = 224;
            j6 = 208;
            str = null;
            observableField = null;
            observableField2 = null;
            rVar = null;
            str2 = null;
            rVar2 = null;
            str3 = null;
            str4 = null;
        }
        if ((j2 & 192) != j3) {
            com.facebook.appevents.c.o0(this.w, rVar);
            com.facebook.appevents.c.o0(this.y, rVar2);
        }
        if ((j2 & 193) != j3) {
            androidx.camera.core.impl.utils.p.q(this.w, observableField2, this.x);
        }
        if ((j2 & 194) != j3) {
            androidx.camera.core.impl.utils.p.q(this.y, observableField, this.z);
        }
        if ((j2 & 196) != j3) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.C, str3);
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.E, str);
        }
        if ((j2 & j6) != j3) {
            com.bumptech.glide.d.y0(this.F, str4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 128L;
        }
        C();
    }
}
