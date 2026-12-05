package in.swiggy.android.nux.databinding;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.button.FullWidthButton;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final FullWidthButton A;
    public in.swiggy.android.nux.loginsignup.ui.username.f B;
    public final View C;
    public long D;
    public final ConstraintLayout w;
    public final ImageView x;
    public final ConstraintLayout y;
    public final ComposeView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.tv_user_name, 5);
        sparseIntArray.put(in.swiggy.android.nux.f.nameField, 6);
        sparseIntArray.put(in.swiggy.android.nux.f.scrollview, 7);
        sparseIntArray.put(in.swiggy.android.nux.f.bottom_ll, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        ComposeView composeView = (ComposeView) objArrX[6];
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[4];
        this.w = constraintLayout;
        this.x = imageView;
        this.y = constraintLayout2;
        this.z = composeView;
        this.A = fullWidthButton;
        this.D = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        constraintLayout2.setTag(null);
        View view2 = (View) objArrX[2];
        this.C = view2;
        view2.setTag(null);
        fullWidthButton.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.nux.loginsignup.ui.username.f) obj;
        synchronized (this) {
            this.D |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:84:0x0112  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        int iIntValue;
        int iF;
        in.swiggy.android.nux.onboarding.viewmodel.a aVar;
        int i4;
        String str;
        in.swiggy.android.dls.button.c cVar;
        Boolean bool;
        int iF2;
        Boolean bool2;
        int iF3;
        ObservableField observableField;
        ObservableField observableField2;
        Integer num;
        ObservableField observableField3;
        ObservableField observableField4;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.nux.loginsignup.ui.username.f fVar = this.B;
        long j5 = 400;
        int i5 = 0;
        if ((511 & j2) != 0) {
            if ((j2 & 385) != 0) {
                ObservableField observableField5 = fVar != null ? fVar.A0 : null;
                R(0, observableField5);
                iF = androidx.databinding.z.F(observableField5 != null ? (Integer) observableField5.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 384) == 0 || fVar == null) {
                j3 = 448;
                iIntValue = 0;
                aVar = null;
            } else {
                iIntValue = ((Number) fVar.g1.getF87262a()).intValue();
                j3 = 448;
                aVar = new in.swiggy.android.nux.onboarding.viewmodel.a(fVar, i5);
            }
            if ((j2 & 386) != 0) {
                ObservableField observableField6 = fVar != null ? fVar.C0 : null;
                R(1, observableField6);
                iF2 = androidx.databinding.z.F(observableField6 != null ? (Integer) observableField6.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 388) != 0) {
                ObservableInt observableInt = fVar != null ? fVar.e1 : null;
                j4 = 416;
                R(2, observableInt);
                i4 = observableInt != null ? observableInt.b : 0;
                if ((j2 & 392) == 0) {
                    str = null;
                } else {
                    if (fVar != null) {
                        observableField4 = fVar.F;
                    } else {
                        observableField4 = null;
                    }
                    R(3, observableField4);
                    if (observableField4 != null) {
                        str = (String) observableField4.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & 400) == 0) {
                    bool2 = null;
                } else {
                    if (fVar != null) {
                        observableField3 = fVar.H;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        bool2 = (Boolean) observableField3.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        observableField2 = fVar.c1;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF3 = androidx.databinding.z.F(num);
                } else {
                    iF3 = 0;
                }
                if ((j2 & j3) == 0) {
                    i2 = iF2;
                    bool = bool2;
                    i3 = iF3;
                    cVar = null;
                } else {
                    if (fVar != null) {
                        observableField = fVar.c0;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bool = bool2;
                        cVar = (in.swiggy.android.dls.button.c) observableField.e();
                        i2 = iF2;
                        i3 = iF3;
                    } else {
                        i2 = iF2;
                        bool = bool2;
                        i3 = iF3;
                        cVar = null;
                    }
                }
            } else {
                j4 = 416;
            }
            if ((j2 & 392) == 0) {
                str = null;
            } else {
                if (fVar != null) {
                    observableField4 = fVar.F;
                } else {
                    observableField4 = null;
                }
                R(3, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 400) == 0) {
                bool2 = null;
            } else {
                if (fVar != null) {
                    observableField3 = fVar.H;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    bool2 = (Boolean) observableField3.e();
                } else {
                    bool2 = null;
                }
            }
            if ((j2 & j4) != 0) {
                if (fVar != null) {
                    observableField2 = fVar.c1;
                } else {
                    observableField2 = null;
                }
                R(5, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF3 = androidx.databinding.z.F(num);
            } else {
                iF3 = 0;
            }
            if ((j2 & j3) == 0) {
                i2 = iF2;
                bool = bool2;
                i3 = iF3;
                cVar = null;
            } else {
                if (fVar != null) {
                    observableField = fVar.c0;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    bool = bool2;
                    cVar = (in.swiggy.android.dls.button.c) observableField.e();
                    i2 = iF2;
                    i3 = iF3;
                } else {
                    i2 = iF2;
                    bool = bool2;
                    i3 = iF3;
                    cVar = null;
                }
            }
        } else {
            j5 = 400;
            j3 = 448;
            j4 = 416;
            i2 = 0;
            i3 = 0;
            iIntValue = 0;
            iF = 0;
            aVar = null;
            i4 = 0;
            str = null;
            cVar = null;
            bool = null;
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.j0(this.w, i3);
            com.facebook.appevents.c.k0(this.C, i3);
        }
        if ((j2 & 386) != 0) {
            this.x.setImageResource(i2);
        }
        if ((j2 & 385) != 0) {
            com.facebook.appevents.c.k0(this.x, iF);
        }
        if ((j2 & 384) != 0) {
            if (androidx.databinding.z.p >= 16) {
                this.y.setBackground(new ColorDrawable(iIntValue));
            }
            com.facebook.appevents.c.o0(this.A, aVar);
        }
        if ((j2 & 388) != 0) {
            kotlin.jvm.internal.m.X(this.A, i4);
        }
        if ((j2 & 392) != 0 && androidx.databinding.z.p >= 4) {
            this.A.setContentDescription(str);
        }
        if ((j2 & j3) != 0) {
            this.A.setDataModel(cVar);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.W(this.A, null, null, null, bool, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 256L;
        }
        C();
    }
}
