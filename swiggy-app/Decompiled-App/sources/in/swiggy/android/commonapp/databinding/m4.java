package in.swiggy.android.commonapp.databinding;

import android.text.Spannable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class m4 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final AppCompatTextView A;
    public final AppCompatTextView B;
    public final AppCompatTextView C;
    public final AppCompatTextView D;
    public in.swiggy.android.feature.landing.viewmodel.n0 E;
    public long F;
    public final ConstraintLayout w;
    public final AppCompatImageView x;
    public final AppCompatCheckBox y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.rlPlanData, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(androidx.databinding.g gVar, View view) {
        super(11, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, G);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        CardView cardView = (CardView) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[8];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX[2];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrX[4];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrX[7];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrX[5];
        this.w = constraintLayout;
        this.x = appCompatImageView;
        this.y = appCompatCheckBox;
        this.z = appCompatTextView;
        this.A = appCompatTextView2;
        this.B = appCompatTextView3;
        this.C = appCompatTextView4;
        this.D = appCompatTextView5;
        this.F = -1L;
        constraintLayout.setTag(null);
        cardView.setTag(null);
        appCompatImageView.setTag(null);
        appCompatCheckBox.setTag(null);
        appCompatTextView.setTag(null);
        appCompatTextView2.setTag(null);
        appCompatTextView3.setTag(null);
        appCompatTextView4.setTag(null);
        appCompatTextView5.setTag(null);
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
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= FileUtils.ONE_KB;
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
        this.E = (in.swiggy.android.feature.landing.viewmodel.n0) obj;
        synchronized (this) {
            this.F |= 2048;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0138  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0153  */
    /* JADX WARN: Code duplicated, block: B:115:0x0156  */
    /* JADX WARN: Code duplicated, block: B:118:0x015e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0163  */
    /* JADX WARN: Code duplicated, block: B:122:0x016b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0177  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x011d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0124  */
    /* JADX WARN: Code duplicated, block: B:99:0x012a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        int i2;
        int iF;
        String str;
        String str2;
        int i3;
        in.swiggy.android.feature.landing.viewmodel.i iVar;
        String str3;
        int iF2;
        Spannable spannable;
        int iF3;
        String str4;
        boolean z2;
        int i4;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableField observableField2;
        Integer num;
        ObservableField observableField3;
        ObservableField observableField4;
        Integer num2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.feature.landing.viewmodel.n0 n0Var = this.E;
        if ((8191 & j2) != 0) {
            if ((j2 & 6145) == 0) {
                str = null;
            } else {
                ObservableField observableField5 = n0Var != null ? n0Var.f49421g : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    str = (String) observableField5.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 6146) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = n0Var != null ? n0Var.n : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 6148) != 0) {
                ObservableField observableField6 = n0Var != null ? n0Var.f49423i : null;
                j4 = 6144;
                R(2, observableField6);
                iF = androidx.databinding.z.F(observableField6 != null ? (Integer) observableField6.e() : null);
            } else {
                j4 = 6144;
                iF = 0;
            }
            if ((j2 & 6152) == 0) {
                str2 = null;
            } else {
                ObservableField observableField7 = n0Var != null ? n0Var.f49417c : null;
                R(3, observableField7);
                if (observableField7 != null) {
                    str2 = (String) observableField7.e();
                } else {
                    str2 = null;
                }
            }
            j5 = 7168;
            if ((j2 & 6160) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = n0Var != null ? n0Var.f49426l : null;
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 6176) != 0) {
                ObservableField observableField8 = n0Var != null ? n0Var.f49418d : null;
                j6 = 6656;
                R(5, observableField8);
                str3 = observableField8 != null ? (String) observableField8.e() : null;
                if ((j2 & 6208) != 0) {
                    if (n0Var != null) {
                        observableField4 = n0Var.f49422h;
                    } else {
                        observableField4 = null;
                    }
                    R(6, observableField4);
                    if (observableField4 != null) {
                        num2 = (Integer) observableField4.e();
                    } else {
                        num2 = null;
                    }
                    iF2 = androidx.databinding.z.F(num2);
                } else {
                    iF2 = 0;
                }
                if ((j2 & 6272) != 0) {
                    if (n0Var != null) {
                        observableField3 = n0Var.f49420f;
                    } else {
                        observableField3 = null;
                    }
                    j7 = 6400;
                    R(7, observableField3);
                    spannable = observableField3 != null ? (Spannable) observableField3.e() : null;
                    if ((j2 & j7) != 0) {
                        if (n0Var != null) {
                            observableField2 = n0Var.f49424j;
                        } else {
                            observableField2 = null;
                        }
                        R(8, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF3 = androidx.databinding.z.F(num);
                    } else {
                        iF3 = 0;
                    }
                    if ((j2 & j6) != 0) {
                        if (n0Var != null) {
                            observableField = n0Var.f49419e;
                        } else {
                            observableField = null;
                        }
                        j3 = 6272;
                        R(9, observableField);
                        str4 = observableField != null ? (String) observableField.e() : null;
                        if ((j2 & 7168) == 0) {
                            i4 = 0;
                        } else {
                            if (n0Var != null) {
                                observableInt = n0Var.f49427m;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                i4 = observableInt.b;
                            } else {
                                i4 = 0;
                            }
                        }
                        if ((j2 & j4) != 0 || n0Var == null) {
                            z = z2;
                            i2 = i4;
                            iVar = null;
                        } else {
                            iVar = new in.swiggy.android.feature.landing.viewmodel.i(n0Var, 4);
                            z = z2;
                            i2 = i4;
                        }
                    } else {
                        j3 = 6272;
                    }
                    if ((j2 & 7168) == 0) {
                        i4 = 0;
                    } else {
                        if (n0Var != null) {
                            observableInt = n0Var.f49427m;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i4 = observableInt.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        z = z2;
                        i2 = i4;
                        iVar = null;
                    } else {
                        z = z2;
                        i2 = i4;
                        iVar = null;
                    }
                } else {
                    j7 = 6400;
                }
                if ((j2 & j7) != 0) {
                    if (n0Var != null) {
                        observableField2 = n0Var.f49424j;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF3 = androidx.databinding.z.F(num);
                } else {
                    iF3 = 0;
                }
                if ((j2 & j6) != 0) {
                    if (n0Var != null) {
                        observableField = n0Var.f49419e;
                    } else {
                        observableField = null;
                    }
                    j3 = 6272;
                    R(9, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & 7168) == 0) {
                        i4 = 0;
                    } else {
                        if (n0Var != null) {
                            observableInt = n0Var.f49427m;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i4 = observableInt.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        z = z2;
                        i2 = i4;
                        iVar = null;
                    } else {
                        z = z2;
                        i2 = i4;
                        iVar = null;
                    }
                } else {
                    j3 = 6272;
                }
                if ((j2 & 7168) == 0) {
                    i4 = 0;
                } else {
                    if (n0Var != null) {
                        observableInt = n0Var.f49427m;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    z = z2;
                    i2 = i4;
                    iVar = null;
                } else {
                    z = z2;
                    i2 = i4;
                    iVar = null;
                }
            } else {
                j6 = 6656;
            }
            if ((j2 & 6208) != 0) {
                if (n0Var != null) {
                    observableField4 = n0Var.f49422h;
                } else {
                    observableField4 = null;
                }
                R(6, observableField4);
                if (observableField4 != null) {
                    num2 = (Integer) observableField4.e();
                } else {
                    num2 = null;
                }
                iF2 = androidx.databinding.z.F(num2);
            } else {
                iF2 = 0;
            }
            if ((j2 & 6272) != 0) {
                if (n0Var != null) {
                    observableField3 = n0Var.f49420f;
                } else {
                    observableField3 = null;
                }
                j7 = 6400;
                R(7, observableField3);
                if (observableField3 != null) {
                }
                if ((j2 & j7) != 0) {
                    if (n0Var != null) {
                        observableField2 = n0Var.f49424j;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF3 = androidx.databinding.z.F(num);
                } else {
                    iF3 = 0;
                }
                if ((j2 & j6) != 0) {
                    if (n0Var != null) {
                        observableField = n0Var.f49419e;
                    } else {
                        observableField = null;
                    }
                    j3 = 6272;
                    R(9, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & 7168) == 0) {
                        i4 = 0;
                    } else {
                        if (n0Var != null) {
                            observableInt = n0Var.f49427m;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i4 = observableInt.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        z = z2;
                        i2 = i4;
                        iVar = null;
                    } else {
                        z = z2;
                        i2 = i4;
                        iVar = null;
                    }
                } else {
                    j3 = 6272;
                }
                if ((j2 & 7168) == 0) {
                    i4 = 0;
                } else {
                    if (n0Var != null) {
                        observableInt = n0Var.f49427m;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    z = z2;
                    i2 = i4;
                    iVar = null;
                } else {
                    z = z2;
                    i2 = i4;
                    iVar = null;
                }
            } else {
                j7 = 6400;
            }
            if ((j2 & j7) != 0) {
                if (n0Var != null) {
                    observableField2 = n0Var.f49424j;
                } else {
                    observableField2 = null;
                }
                R(8, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF3 = androidx.databinding.z.F(num);
            } else {
                iF3 = 0;
            }
            if ((j2 & j6) != 0) {
                if (n0Var != null) {
                    observableField = n0Var.f49419e;
                } else {
                    observableField = null;
                }
                j3 = 6272;
                R(9, observableField);
                if (observableField != null) {
                }
                if ((j2 & 7168) == 0) {
                    i4 = 0;
                } else {
                    if (n0Var != null) {
                        observableInt = n0Var.f49427m;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    z = z2;
                    i2 = i4;
                    iVar = null;
                } else {
                    z = z2;
                    i2 = i4;
                    iVar = null;
                }
            } else {
                j3 = 6272;
            }
            if ((j2 & 7168) == 0) {
                i4 = 0;
            } else {
                if (n0Var != null) {
                    observableInt = n0Var.f49427m;
                } else {
                    observableInt = null;
                }
                R(10, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j4) != 0) {
                z = z2;
                i2 = i4;
                iVar = null;
            } else {
                z = z2;
                i2 = i4;
                iVar = null;
            }
        } else {
            j3 = 6272;
            j4 = 6144;
            j5 = 7168;
            j6 = 6656;
            j7 = 6400;
            z = false;
            i2 = 0;
            iF = 0;
            str = null;
            str2 = null;
            i3 = 0;
            iVar = null;
            str3 = null;
            iF2 = 0;
            spannable = null;
            iF3 = 0;
            str4 = null;
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.X(this.w, i2);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0(this.w, iVar);
        }
        if ((j2 & j7) != 0) {
            kotlin.jvm.internal.m.d(this.x, iF3);
        }
        if ((j2 & 6146) != 0) {
            in.swiggy.android.discovery.b.P(this.y, z);
        }
        if ((j2 & 6152) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j2 & 6160) != 0) {
            kotlin.jvm.internal.m.X(this.A, i3);
        }
        if ((j2 & 6145) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j2 & 6208) != 0) {
            kotlin.jvm.internal.m.d(this.A, iF2);
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0(this.B, str4);
        }
        if ((j2 & 6176) != 0) {
            com.bumptech.glide.d.y0(this.C, str3);
        }
        if ((j2 & 6148) != 0) {
            kotlin.jvm.internal.m.d(this.C, iF);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.D, spannable);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 4096L;
        }
        C();
    }
}
