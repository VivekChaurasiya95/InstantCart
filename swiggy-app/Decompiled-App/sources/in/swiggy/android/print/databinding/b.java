package in.swiggy.android.print.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.print.j;
import in.swiggy.android.print.o;
import in.swiggy.android.print.s;
import in.swiggy.android.print.v;
import kotlin.Unit;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z implements in.swiggy.android.print.generated.callback.a {
    public static final SparseIntArray K;
    public final ConstraintLayout A;
    public final DlsTextView B;
    public final DLSLottieAnimationView C;
    public final DlsTextView D;
    public final ProgressBar E;
    public final ConstraintLayout F;
    public final DlsTextView G;
    public o H;
    public final c1 I;
    public long J;
    public final DlsTextView w;
    public final DlsTextView x;
    public final View y;
    public final DLSLottieAnimationView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(s.divider, 11);
        sparseIntArray.put(s.successTitle, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, null, K);
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        View view2 = (View) objArrX[11];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[8];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[10];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[2];
        ProgressBar progressBar = (ProgressBar) objArrX[5];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[6];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = view2;
        this.z = dLSLottieAnimationView;
        this.A = constraintLayout;
        this.B = dlsTextView3;
        this.C = dLSLottieAnimationView2;
        this.D = dlsTextView4;
        this.E = progressBar;
        this.F = constraintLayout2;
        this.G = dlsTextView5;
        this.J = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dLSLottieAnimationView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView3.setTag(null);
        dLSLottieAnimationView2.setTag(null);
        dlsTextView4.setTag(null);
        progressBar.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView5.setTag(null);
        K(view);
        this.I = new c1(this, 18);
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
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 128;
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
        this.H = (o) obj;
        synchronized (this) {
            this.J |= 256;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.print.generated.callback.a
    public final Unit a() {
        o oVar = this.H;
        if (oVar == null) {
            return null;
        }
        oVar.X3(oVar.f62338f.getString(v.cancel_doc));
        oVar.T3();
        oVar.f62344l.setValue(j.f62332a);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:101:0x012d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x013b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x014c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0155  */
    /* JADX WARN: Code duplicated, block: B:114:0x0168  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0103  */
    /* JADX WARN: Code duplicated, block: B:88:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        Drawable drawable;
        String str2;
        String str3;
        String str4;
        in.swiggy.android.print.i iVar;
        String str5;
        int i6;
        String str6;
        int i7;
        String str7;
        in.swiggy.android.print.i iVar2;
        DLSLottieAnimationView dLSLottieAnimationView;
        int i8;
        int i9;
        String str8;
        String str9;
        int i10;
        int i11;
        String str10;
        String str11;
        int iF;
        Drawable drawable2;
        MutableLiveData mutableLiveData;
        Integer num;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        MutableLiveData mutableLiveData2;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        o oVar = this.H;
        if ((1023 & j2) != 0) {
            long j7 = j2 & 769;
            if (j7 != 0) {
                MutableLiveData mutableLiveData3 = oVar != null ? oVar.v : null;
                O(0, mutableLiveData3);
                boolean zG = z.G(mutableLiveData3 != null ? (Boolean) mutableLiveData3.getValue() : null);
                if (j7 != 0) {
                    j2 |= zG ? 10240L : 5120L;
                }
                i8 = 8;
                i9 = zG ? 0 : 8;
                if (!zG) {
                    i8 = 0;
                }
            } else {
                i8 = 0;
                i9 = 0;
            }
            if ((j2 & 770) == 0) {
                str8 = null;
            } else {
                ObservableField observableField4 = oVar != null ? oVar.w : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    str8 = (String) observableField4.e();
                } else {
                    str8 = null;
                }
            }
            if ((j2 & 772) != 0) {
                ObservableField observableField5 = oVar != null ? oVar.x : null;
                j4 = 896;
                R(2, observableField5);
                str9 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j2 & 832) != 0) {
                    if (oVar != null) {
                        i10 = oVar.N;
                        mutableLiveData2 = oVar.M;
                        j5 = 800;
                        i11 = oVar.O;
                    } else {
                        j5 = 800;
                        i10 = 0;
                        mutableLiveData2 = null;
                        i11 = 0;
                    }
                    O(6, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        str2 = (String) mutableLiveData2.getValue();
                    } else {
                        str2 = null;
                    }
                } else {
                    j5 = 800;
                    i10 = 0;
                    str2 = null;
                    i11 = 0;
                }
                if ((j2 & 776) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.y;
                    } else {
                        observableField3 = null;
                    }
                    j6 = 768;
                    R(3, observableField3);
                    str4 = observableField3 != null ? (String) observableField3.e() : null;
                    if ((j2 & 784) == 0) {
                        str10 = null;
                    } else {
                        if (oVar != null) {
                            observableField2 = oVar.R;
                        } else {
                            observableField2 = null;
                        }
                        R(4, observableField2);
                        if (observableField2 != null) {
                            str10 = (String) observableField2.e();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j2 & j6) != 0 || oVar == null) {
                        iVar = null;
                    } else {
                        iVar = oVar.S;
                    }
                    if ((j2 & j5) != 0) {
                        j3 = 784;
                        if (oVar != null) {
                            observableField = oVar.z;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        str11 = observableField != null ? (String) observableField.e() : null;
                        if ((j2 & j4) != 0) {
                            if (oVar != null) {
                                mutableLiveData = oVar.f62343k;
                            } else {
                                mutableLiveData = null;
                            }
                            O(7, mutableLiveData);
                            if (mutableLiveData != null) {
                                num = (Integer) mutableLiveData.getValue();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j2 & 864) != 0) {
                            if (oVar != null) {
                                drawable2 = (Drawable) oVar.P.getF87262a();
                            } else {
                                drawable2 = null;
                            }
                            int i12 = i11;
                            str3 = str9;
                            i3 = i8;
                            i4 = i12;
                            str5 = str8;
                            i6 = iF;
                            i5 = i10;
                            str = str10;
                            str6 = str11;
                            drawable = drawable2;
                            i2 = i9;
                        } else {
                            int i13 = i11;
                            str3 = str9;
                            i3 = i8;
                            i4 = i13;
                            str5 = str8;
                            i6 = iF;
                            i5 = i10;
                            str = str10;
                            str6 = str11;
                            i2 = i9;
                            drawable = null;
                        }
                    } else {
                        j3 = 784;
                    }
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            mutableLiveData = oVar.f62343k;
                        } else {
                            mutableLiveData = null;
                        }
                        O(7, mutableLiveData);
                        if (mutableLiveData != null) {
                            num = (Integer) mutableLiveData.getValue();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j2 & 864) != 0) {
                        if (oVar != null) {
                            drawable2 = (Drawable) oVar.P.getF87262a();
                        } else {
                            drawable2 = null;
                        }
                        int i14 = i11;
                        str3 = str9;
                        i3 = i8;
                        i4 = i14;
                        str5 = str8;
                        i6 = iF;
                        i5 = i10;
                        str = str10;
                        str6 = str11;
                        drawable = drawable2;
                        i2 = i9;
                    } else {
                        int i15 = i11;
                        str3 = str9;
                        i3 = i8;
                        i4 = i15;
                        str5 = str8;
                        i6 = iF;
                        i5 = i10;
                        str = str10;
                        str6 = str11;
                        i2 = i9;
                        drawable = null;
                    }
                } else {
                    j6 = 768;
                }
                if ((j2 & 784) == 0) {
                    str10 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.R;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str10 = (String) observableField2.e();
                    } else {
                        str10 = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    iVar = null;
                } else {
                    iVar = null;
                }
                if ((j2 & j5) != 0) {
                    j3 = 784;
                    if (oVar != null) {
                        observableField = oVar.z;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            mutableLiveData = oVar.f62343k;
                        } else {
                            mutableLiveData = null;
                        }
                        O(7, mutableLiveData);
                        if (mutableLiveData != null) {
                            num = (Integer) mutableLiveData.getValue();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j2 & 864) != 0) {
                        if (oVar != null) {
                            drawable2 = (Drawable) oVar.P.getF87262a();
                        } else {
                            drawable2 = null;
                        }
                        int i16 = i11;
                        str3 = str9;
                        i3 = i8;
                        i4 = i16;
                        str5 = str8;
                        i6 = iF;
                        i5 = i10;
                        str = str10;
                        str6 = str11;
                        drawable = drawable2;
                        i2 = i9;
                    } else {
                        int i17 = i11;
                        str3 = str9;
                        i3 = i8;
                        i4 = i17;
                        str5 = str8;
                        i6 = iF;
                        i5 = i10;
                        str = str10;
                        str6 = str11;
                        i2 = i9;
                        drawable = null;
                    }
                } else {
                    j3 = 784;
                }
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        mutableLiveData = oVar.f62343k;
                    } else {
                        mutableLiveData = null;
                    }
                    O(7, mutableLiveData);
                    if (mutableLiveData != null) {
                        num = (Integer) mutableLiveData.getValue();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & 864) != 0) {
                    if (oVar != null) {
                        drawable2 = (Drawable) oVar.P.getF87262a();
                    } else {
                        drawable2 = null;
                    }
                    int i18 = i11;
                    str3 = str9;
                    i3 = i8;
                    i4 = i18;
                    str5 = str8;
                    i6 = iF;
                    i5 = i10;
                    str = str10;
                    str6 = str11;
                    drawable = drawable2;
                    i2 = i9;
                } else {
                    int i19 = i11;
                    str3 = str9;
                    i3 = i8;
                    i4 = i19;
                    str5 = str8;
                    i6 = iF;
                    i5 = i10;
                    str = str10;
                    str6 = str11;
                    i2 = i9;
                    drawable = null;
                }
            } else {
                j4 = 896;
            }
            if ((j2 & 832) != 0) {
                if (oVar != null) {
                    i10 = oVar.N;
                    mutableLiveData2 = oVar.M;
                    j5 = 800;
                    i11 = oVar.O;
                } else {
                    j5 = 800;
                    i10 = 0;
                    mutableLiveData2 = null;
                    i11 = 0;
                }
                O(6, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str2 = (String) mutableLiveData2.getValue();
                } else {
                    str2 = null;
                }
            } else {
                j5 = 800;
                i10 = 0;
                str2 = null;
                i11 = 0;
            }
            if ((j2 & 776) != 0) {
                if (oVar != null) {
                    observableField3 = oVar.y;
                } else {
                    observableField3 = null;
                }
                j6 = 768;
                R(3, observableField3);
                if (observableField3 != null) {
                }
                if ((j2 & 784) == 0) {
                    str10 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.R;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str10 = (String) observableField2.e();
                    } else {
                        str10 = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    iVar = null;
                } else {
                    iVar = null;
                }
                if ((j2 & j5) != 0) {
                    j3 = 784;
                    if (oVar != null) {
                        observableField = oVar.z;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            mutableLiveData = oVar.f62343k;
                        } else {
                            mutableLiveData = null;
                        }
                        O(7, mutableLiveData);
                        if (mutableLiveData != null) {
                            num = (Integer) mutableLiveData.getValue();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j2 & 864) != 0) {
                        if (oVar != null) {
                            drawable2 = (Drawable) oVar.P.getF87262a();
                        } else {
                            drawable2 = null;
                        }
                        int i110 = i11;
                        str3 = str9;
                        i3 = i8;
                        i4 = i110;
                        str5 = str8;
                        i6 = iF;
                        i5 = i10;
                        str = str10;
                        str6 = str11;
                        drawable = drawable2;
                        i2 = i9;
                    } else {
                        int i111 = i11;
                        str3 = str9;
                        i3 = i8;
                        i4 = i111;
                        str5 = str8;
                        i6 = iF;
                        i5 = i10;
                        str = str10;
                        str6 = str11;
                        i2 = i9;
                        drawable = null;
                    }
                } else {
                    j3 = 784;
                }
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        mutableLiveData = oVar.f62343k;
                    } else {
                        mutableLiveData = null;
                    }
                    O(7, mutableLiveData);
                    if (mutableLiveData != null) {
                        num = (Integer) mutableLiveData.getValue();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & 864) != 0) {
                    if (oVar != null) {
                        drawable2 = (Drawable) oVar.P.getF87262a();
                    } else {
                        drawable2 = null;
                    }
                    int i112 = i11;
                    str3 = str9;
                    i3 = i8;
                    i4 = i112;
                    str5 = str8;
                    i6 = iF;
                    i5 = i10;
                    str = str10;
                    str6 = str11;
                    drawable = drawable2;
                    i2 = i9;
                } else {
                    int i113 = i11;
                    str3 = str9;
                    i3 = i8;
                    i4 = i113;
                    str5 = str8;
                    i6 = iF;
                    i5 = i10;
                    str = str10;
                    str6 = str11;
                    i2 = i9;
                    drawable = null;
                }
            } else {
                j6 = 768;
            }
            if ((j2 & 784) == 0) {
                str10 = null;
            } else {
                if (oVar != null) {
                    observableField2 = oVar.R;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    str10 = (String) observableField2.e();
                } else {
                    str10 = null;
                }
            }
            if ((j2 & j6) != 0) {
                iVar = null;
            } else {
                iVar = null;
            }
            if ((j2 & j5) != 0) {
                j3 = 784;
                if (oVar != null) {
                    observableField = oVar.z;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                }
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        mutableLiveData = oVar.f62343k;
                    } else {
                        mutableLiveData = null;
                    }
                    O(7, mutableLiveData);
                    if (mutableLiveData != null) {
                        num = (Integer) mutableLiveData.getValue();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & 864) != 0) {
                    if (oVar != null) {
                        drawable2 = (Drawable) oVar.P.getF87262a();
                    } else {
                        drawable2 = null;
                    }
                    int i114 = i11;
                    str3 = str9;
                    i3 = i8;
                    i4 = i114;
                    str5 = str8;
                    i6 = iF;
                    i5 = i10;
                    str = str10;
                    str6 = str11;
                    drawable = drawable2;
                    i2 = i9;
                } else {
                    int i115 = i11;
                    str3 = str9;
                    i3 = i8;
                    i4 = i115;
                    str5 = str8;
                    i6 = iF;
                    i5 = i10;
                    str = str10;
                    str6 = str11;
                    i2 = i9;
                    drawable = null;
                }
            } else {
                j3 = 784;
            }
            if ((j2 & j4) != 0) {
                if (oVar != null) {
                    mutableLiveData = oVar.f62343k;
                } else {
                    mutableLiveData = null;
                }
                O(7, mutableLiveData);
                if (mutableLiveData != null) {
                    num = (Integer) mutableLiveData.getValue();
                } else {
                    num = null;
                }
                iF = z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & 864) != 0) {
                if (oVar != null) {
                    drawable2 = (Drawable) oVar.P.getF87262a();
                } else {
                    drawable2 = null;
                }
                int i116 = i11;
                str3 = str9;
                i3 = i8;
                i4 = i116;
                str5 = str8;
                i6 = iF;
                i5 = i10;
                str = str10;
                str6 = str11;
                drawable = drawable2;
                i2 = i9;
            } else {
                int i117 = i11;
                str3 = str9;
                i3 = i8;
                i4 = i117;
                str5 = str8;
                i6 = iF;
                i5 = i10;
                str = str10;
                str6 = str11;
                i2 = i9;
                drawable = null;
            }
        } else {
            j3 = 784;
            j4 = 896;
            j5 = 800;
            j6 = 768;
            i2 = 0;
            i3 = 0;
            str = null;
            i4 = 0;
            i5 = 0;
            drawable = null;
            str2 = null;
            str3 = null;
            str4 = null;
            iVar = null;
            str5 = null;
            i6 = 0;
            str6 = null;
        }
        if ((512 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, this.I);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 776) != 0) {
            com.bumptech.glide.d.y0(this.x, str4);
            com.bumptech.glide.d.y0(this.B, str4);
        }
        if ((j2 & 832) != 0) {
            i7 = i3;
            str7 = str3;
            iVar2 = iVar;
            u.v(this.z, str2, i4, i5, drawable, null, null, null, null, null, null, null);
        } else {
            i7 = i3;
            str7 = str3;
            iVar2 = iVar;
        }
        if ((j2 & 769) != 0) {
            m.d(this.A, i2);
            m.d(this.F, i7);
        }
        if ((j2 & j6) != 0 && (dLSLottieAnimationView = this.C) != null && iVar2 != null) {
            dLSLottieAnimationView.k();
            dLSLottieAnimationView.c(new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(1, iVar2));
        }
        if ((j2 & j5) != 0) {
            u.v(this.C, str6, 0, 0, drawable, null, null, null, null, null, null, null);
        }
        if ((j2 & 770) != 0) {
            com.bumptech.glide.d.y0(this.D, str5);
        }
        if ((j2 & j4) != 0) {
            this.E.setProgress(i6);
        }
        if ((j2 & 772) != 0) {
            com.bumptech.glide.d.y0(this.G, str7);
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
            this.J = 512L;
        }
        C();
    }
}
