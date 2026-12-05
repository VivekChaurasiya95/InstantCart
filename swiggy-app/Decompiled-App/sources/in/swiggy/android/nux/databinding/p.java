package in.swiggy.android.nux.databinding;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.databinding.c1;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends androidx.databinding.z {
    public static final SparseIntArray M;
    public final ComposeView A;
    public final ComposeView B;
    public final ComposeView C;
    public final ConstraintLayout D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final DlsTextView H;
    public in.swiggy.android.nux.loginsignup.ui.otp.f I;
    public final View J;
    public c1 K;
    public long L;
    public final LinearLayout w;
    public final DlsIcon x;
    public final ConstraintLayout y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.otpView, 10);
        sparseIntArray.put(in.swiggy.android.nux.f.scrollview, 11);
        sparseIntArray.put(in.swiggy.android.nux.f.bottom_ll, 12);
        sparseIntArray.put(in.swiggy.android.nux.f.horizontal_ll, 13);
        sparseIntArray.put(in.swiggy.android.nux.f.otpRetryOptions, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, null, M);
        LinearLayout linearLayout = (LinearLayout) objArrX[12];
        DlsIcon dlsIcon = (DlsIcon) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        ImageView imageView = (ImageView) objArrX[1];
        ComposeView composeView = (ComposeView) objArrX[14];
        ComposeView composeView2 = (ComposeView) objArrX[7];
        ComposeView composeView3 = (ComposeView) objArrX[10];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[4];
        this.w = linearLayout;
        this.x = dlsIcon;
        this.y = constraintLayout;
        this.z = imageView;
        this.A = composeView;
        this.B = composeView2;
        this.C = composeView3;
        this.D = constraintLayout2;
        this.E = dlsTextView;
        this.F = dlsTextView2;
        this.G = dlsTextView3;
        this.H = dlsTextView4;
        this.L = -1L;
        dlsIcon.setTag(null);
        constraintLayout.setTag(null);
        imageView.setTag(null);
        View view2 = (View) objArrX[2];
        this.J = view2;
        view2.setTag(null);
        composeView2.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 512;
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
        this.I = (in.swiggy.android.nux.loginsignup.ui.otp.f) obj;
        synchronized (this) {
            this.L |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0181  */
    /* JADX WARN: Code duplicated, block: B:109:0x0188  */
    /* JADX WARN: Code duplicated, block: B:110:0x018f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0198  */
    /* JADX WARN: Code duplicated, block: B:116:0x019d  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01be  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x010a  */
    /* JADX WARN: Code duplicated, block: B:65:0x010d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0114  */
    /* JADX WARN: Code duplicated, block: B:69:0x011b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x012a  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137  */
    /* JADX WARN: Code duplicated, block: B:81:0x013e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0149  */
    /* JADX WARN: Code duplicated, block: B:86:0x014c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    /* JADX WARN: Code duplicated, block: B:90:0x015a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0163  */
    /* JADX WARN: Code duplicated, block: B:96:0x0168  */
    /* JADX WARN: Code duplicated, block: B:99:0x0170  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i2;
        int iF;
        String str;
        String str2;
        c1 c1Var;
        int iF2;
        int iT;
        boolean z;
        String str3;
        int iF3;
        ObservableField observableField;
        String str4;
        boolean z2;
        c1 c1Var2;
        int iF4;
        ObservableField observableField2;
        ObservableField observableField3;
        Integer num;
        ObservableField observableField4;
        ObservableBoolean observableBoolean;
        ObservableField observableField5;
        ObservableField observableField6;
        Integer num2;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.nux.loginsignup.ui.otp.f fVar = this.I;
        if ((4095 & j2) != 0) {
            if ((j2 & 3073) != 0) {
                ObservableField observableField7 = fVar != null ? fVar.y2 : null;
                R(0, observableField7);
                iF2 = androidx.databinding.z.F(observableField7 != null ? (Integer) observableField7.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 3072) == 0 || fVar == null) {
                j4 = 3584;
                j5 = 3328;
                iT = 0;
                z = false;
                c1Var2 = null;
            } else {
                j4 = 3584;
                in.swiggy.android.mvvm.services.k kVarD4 = fVar.d4();
                int i3 = in.swiggy.android.dls.f.colorPrimary;
                j5 = 3328;
                in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) fVar.v2;
                iT = kVarD4.t(i3, in.swiggy.android.apputils.c.d(dVar.a(), 1));
                int iA = com.bumptech.glide.d.Z(dVar.a()) ? fVar.d4().a(in.swiggy.dls.componentkit.d.dls_ck_dineout_default) : fVar.d4().a(in.swiggy.dls.componentkit.d.dls_ck_primary);
                AppType appTypeA = dVar.a();
                appTypeA.getClass();
                if (!com.bumptech.glide.d.c0(appTypeA) && !com.bumptech.glide.d.g0(appTypeA) && !com.bumptech.glide.d.h0(appTypeA)) {
                    iT = iA;
                }
                c1Var2 = this.K;
                if (c1Var2 == null) {
                    c1Var2 = new c1(12);
                    this.K = c1Var2;
                }
                c1Var2.b = fVar;
                z = !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) fVar.v2).a());
            }
            if ((j2 & 3074) != 0) {
                ObservableField observableField8 = fVar != null ? fVar.S : null;
                R(1, observableField8);
                iF4 = androidx.databinding.z.F(observableField8 != null ? (Integer) observableField8.e() : null);
            } else {
                iF4 = 0;
            }
            if ((j2 & 3076) != 0) {
                ObservableField observableField9 = fVar != null ? fVar.A2 : null;
                j6 = 3200;
                R(2, observableField9);
                str3 = observableField9 != null ? (String) observableField9.e() : null;
                if ((j2 & 3080) != 0) {
                    if (fVar != null) {
                        observableField6 = fVar.x2;
                    } else {
                        observableField6 = null;
                    }
                    R(3, observableField6);
                    if (observableField6 != null) {
                        num2 = (Integer) observableField6.e();
                    } else {
                        num2 = null;
                    }
                    iF3 = androidx.databinding.z.F(num2);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 3088) != 0) {
                    if (fVar != null) {
                        observableField = fVar.R;
                    } else {
                        observableField = null;
                    }
                    j7 = 3136;
                    R(4, observableField);
                    if (observableField != null) {
                    }
                } else {
                    j7 = 3136;
                    observableField = null;
                }
                if ((j2 & 3104) == 0) {
                    str4 = null;
                } else {
                    if (fVar != null) {
                        observableField5 = fVar.Q;
                    } else {
                        observableField5 = null;
                    }
                    R(5, observableField5);
                    if (observableField5 != null) {
                        str4 = (String) observableField5.e();
                    } else {
                        str4 = null;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (fVar != null) {
                        observableBoolean = fVar.g2;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 3104;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    }
                    if ((j2 & j6) == 0) {
                        str2 = null;
                    } else {
                        if (fVar != null) {
                            observableField4 = fVar.P;
                        } else {
                            observableField4 = null;
                        }
                        R(7, observableField4);
                        if (observableField4 != null) {
                            str2 = (String) observableField4.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (fVar != null) {
                            observableField3 = fVar.z2;
                        } else {
                            observableField3 = null;
                        }
                        R(8, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j2 & j4) == 0) {
                        i2 = iF4;
                        c1Var = c1Var2;
                        str = null;
                    } else {
                        if (fVar != null) {
                            observableField2 = fVar.w2;
                        } else {
                            observableField2 = null;
                        }
                        R(9, observableField2);
                        if (observableField2 != null) {
                            str = (String) observableField2.e();
                            i2 = iF4;
                            c1Var = c1Var2;
                        } else {
                            i2 = iF4;
                            c1Var = c1Var2;
                            str = null;
                        }
                    }
                } else {
                    j3 = 3104;
                }
                z2 = false;
                if ((j2 & j6) == 0) {
                    str2 = null;
                } else {
                    if (fVar != null) {
                        observableField4 = fVar.P;
                    } else {
                        observableField4 = null;
                    }
                    R(7, observableField4);
                    if (observableField4 != null) {
                        str2 = (String) observableField4.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (fVar != null) {
                        observableField3 = fVar.z2;
                    } else {
                        observableField3 = null;
                    }
                    R(8, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & j4) == 0) {
                    i2 = iF4;
                    c1Var = c1Var2;
                    str = null;
                } else {
                    if (fVar != null) {
                        observableField2 = fVar.w2;
                    } else {
                        observableField2 = null;
                    }
                    R(9, observableField2);
                    if (observableField2 != null) {
                        str = (String) observableField2.e();
                        i2 = iF4;
                        c1Var = c1Var2;
                    } else {
                        i2 = iF4;
                        c1Var = c1Var2;
                        str = null;
                    }
                }
            } else {
                j6 = 3200;
            }
            if ((j2 & 3080) != 0) {
                if (fVar != null) {
                    observableField6 = fVar.x2;
                } else {
                    observableField6 = null;
                }
                R(3, observableField6);
                if (observableField6 != null) {
                    num2 = (Integer) observableField6.e();
                } else {
                    num2 = null;
                }
                iF3 = androidx.databinding.z.F(num2);
            } else {
                iF3 = 0;
            }
            if ((j2 & 3088) != 0) {
                if (fVar != null) {
                    observableField = fVar.R;
                } else {
                    observableField = null;
                }
                j7 = 3136;
                R(4, observableField);
                if (observableField != null) {
                }
            } else {
                j7 = 3136;
                observableField = null;
            }
            if ((j2 & 3104) == 0) {
                str4 = null;
            } else {
                if (fVar != null) {
                    observableField5 = fVar.Q;
                } else {
                    observableField5 = null;
                }
                R(5, observableField5);
                if (observableField5 != null) {
                    str4 = (String) observableField5.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & j7) != 0) {
                if (fVar != null) {
                    observableBoolean = fVar.g2;
                } else {
                    observableBoolean = null;
                }
                j3 = 3104;
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                }
                if ((j2 & j6) == 0) {
                    str2 = null;
                } else {
                    if (fVar != null) {
                        observableField4 = fVar.P;
                    } else {
                        observableField4 = null;
                    }
                    R(7, observableField4);
                    if (observableField4 != null) {
                        str2 = (String) observableField4.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (fVar != null) {
                        observableField3 = fVar.z2;
                    } else {
                        observableField3 = null;
                    }
                    R(8, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & j4) == 0) {
                    i2 = iF4;
                    c1Var = c1Var2;
                    str = null;
                } else {
                    if (fVar != null) {
                        observableField2 = fVar.w2;
                    } else {
                        observableField2 = null;
                    }
                    R(9, observableField2);
                    if (observableField2 != null) {
                        str = (String) observableField2.e();
                        i2 = iF4;
                        c1Var = c1Var2;
                    } else {
                        i2 = iF4;
                        c1Var = c1Var2;
                        str = null;
                    }
                }
            } else {
                j3 = 3104;
            }
            z2 = false;
            if ((j2 & j6) == 0) {
                str2 = null;
            } else {
                if (fVar != null) {
                    observableField4 = fVar.P;
                } else {
                    observableField4 = null;
                }
                R(7, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (fVar != null) {
                    observableField3 = fVar.z2;
                } else {
                    observableField3 = null;
                }
                R(8, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & j4) == 0) {
                i2 = iF4;
                c1Var = c1Var2;
                str = null;
            } else {
                if (fVar != null) {
                    observableField2 = fVar.w2;
                } else {
                    observableField2 = null;
                }
                R(9, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                    i2 = iF4;
                    c1Var = c1Var2;
                } else {
                    i2 = iF4;
                    c1Var = c1Var2;
                    str = null;
                }
            }
        } else {
            j2 = j2;
            j3 = 3104;
            j4 = 3584;
            j5 = 3328;
            j6 = 3200;
            j7 = 3136;
            i2 = 0;
            iF = 0;
            str = null;
            str2 = null;
            c1Var = null;
            iF2 = 0;
            iT = 0;
            z = false;
            str3 = null;
            iF3 = 0;
            observableField = null;
            str4 = null;
            z2 = false;
        }
        if ((j2 & 3072) != 0) {
            com.facebook.appevents.c.o0(this.x, c1Var);
            kotlin.jvm.internal.u.h(this.D, z, false, false);
            if (androidx.databinding.z.p >= 16) {
                this.D.setBackground(new ColorDrawable(iT));
            }
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.j0(this.y, iF);
            com.facebook.appevents.c.k0(this.J, iF);
        }
        if ((j2 & 3080) != 0) {
            com.google.android.play.core.splitinstall.l.D(this.z, iF3);
        }
        if ((j2 & 3073) != 0) {
            com.facebook.appevents.c.k0(this.z, iF2);
        }
        if ((j2 & j7) != 0) {
            com.facebook.appevents.c.z0(this.B, z2);
        }
        if ((j2 & 3074) != 0 && androidx.databinding.z.p >= 16) {
            this.E.setImportantForAccessibility(i2);
            this.F.setImportantForAccessibility(i2);
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0(this.E, str2);
        }
        if ((j2 & 3088) != 0) {
            com.facebook.appevents.c.D(this.E, observableField);
            com.facebook.appevents.c.D(this.F, observableField);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.F, str4);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.G, str);
        }
        if ((j2 & 3076) != 0) {
            com.bumptech.glide.d.y0(this.H, str3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 2048L;
        }
        C();
    }
}
