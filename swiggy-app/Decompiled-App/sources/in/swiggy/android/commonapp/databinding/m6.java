package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class m6 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z N;
    public static final SparseIntArray O;
    public final SwiggyImageView A;
    public final TextInputLayout B;
    public final TextInputLayout C;
    public final FullWidthButton D;
    public final ConstraintLayout E;
    public final q6 F;
    public final DlsTextView G;
    public in.swiggy.android.mvvm.viewmodels.f0 H;
    public final TextInputEditText I;
    public final TextInputEditText J;
    public final com.google.android.gms.dynamic.d K;
    public final com.google.android.exoplayer2.text.pgs.c L;
    public long M;
    public final FullWidthButton w;
    public final View x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(14);
        N = zVar;
        zVar.Q(0, new String[]{"shimmer_save_recipient_details_btm_dg_fragment"}, new int[]{12}, new int[]{in.swiggy.android.commonapp.i.shimmer_save_recipient_details_btm_dg_fragment});
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.h_divider, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, N, O);
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[11];
        View view2 = (View) objArrX[13];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[9];
        TextInputLayout textInputLayout = (TextInputLayout) objArrX[5];
        TextInputLayout textInputLayout2 = (TextInputLayout) objArrX[7];
        FullWidthButton fullWidthButton2 = (FullWidthButton) objArrX[10];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        q6 q6Var = (q6) objArrX[12];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        this.w = fullWidthButton;
        this.x = view2;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = swiggyImageView;
        this.B = textInputLayout;
        this.C = textInputLayout2;
        this.D = fullWidthButton2;
        this.E = constraintLayout;
        this.F = q6Var;
        this.G = dlsTextView3;
        this.K = new com.google.android.gms.dynamic.d(this, 16);
        this.L = new com.google.android.exoplayer2.text.pgs.c(this, 22);
        this.M = -1L;
        fullWidthButton.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        TextInputEditText textInputEditText = (TextInputEditText) objArrX[6];
        this.I = textInputEditText;
        textInputEditText.setTag(null);
        TextInputEditText textInputEditText2 = (TextInputEditText) objArrX[8];
        this.J = textInputEditText2;
        textInputEditText2.setTag(null);
        swiggyImageView.setTag(null);
        textInputLayout.setTag(null);
        textInputLayout2.setTag(null);
        fullWidthButton2.setTag(null);
        constraintLayout.setTag(null);
        frameLayout.setTag(null);
        if (q6Var != null) {
            q6Var.f10148k = this;
        }
        dlsTextView3.setTag(null);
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
                    this.M |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4096;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.H = (in.swiggy.android.mvvm.viewmodels.f0) obj;
        synchronized (this) {
            this.M |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:125:0x01af  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:153:0x0205 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0207  */
    /* JADX WARN: Code duplicated, block: B:155:0x0210  */
    /* JADX WARN: Code duplicated, block: B:158:0x0218  */
    /* JADX WARN: Code duplicated, block: B:160:0x0240  */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        boolean z;
        in.swiggy.android.mvvm.viewmodels.d0 d0Var;
        Drawable drawable;
        String str;
        String str2;
        String str3;
        boolean z2;
        boolean z3;
        Boolean bool;
        in.swiggy.android.mvvm.viewmodels.d0 d0Var2;
        boolean z4;
        boolean z5;
        in.swiggy.android.dls.button.c cVar;
        in.swiggy.android.mvvm.viewmodels.d0 d0Var3;
        String str4;
        int i2;
        in.swiggy.android.dls.button.c cVar2;
        boolean z6;
        int i3;
        in.swiggy.android.mvvm.viewmodels.d0 d0Var4;
        in.swiggy.android.mvvm.viewmodels.d0 d0Var5;
        in.swiggy.android.mvvm.viewmodels.d0 d0Var6;
        int iF;
        boolean zG;
        boolean zG2;
        boolean zG3;
        Boolean bool2;
        boolean zG4;
        in.swiggy.android.dls.button.c cVar3;
        String str5;
        long j7;
        String str6;
        String str7;
        String str8;
        String str9;
        boolean zG5;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Boolean bool3;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.f0 f0Var = this.H;
        long j8 = 32766 & j2;
        char c2 = 3;
        char c3 = 2;
        int i4 = 1;
        int i5 = 0;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            j3 = 25600;
            int i6 = 6;
            if ((j2 & 24576) == 0 || f0Var == null) {
                j4 = 25088;
                d0Var4 = null;
                d0Var5 = null;
                drawable = null;
                d0Var6 = null;
            } else {
                d0Var4 = new in.swiggy.android.mvvm.viewmodels.d0(f0Var, i4);
                fFloatValue = ((Number) f0Var.L.getF87262a()).floatValue();
                d0Var5 = new in.swiggy.android.mvvm.viewmodels.d0(f0Var, i6);
                j4 = 25088;
                drawable = (Drawable) f0Var.K.getF87262a();
                d0Var6 = new in.swiggy.android.mvvm.viewmodels.d0(f0Var, i5);
            }
            long j9 = j2 & 24578;
            j5 = 24832;
            if (j9 != 0) {
                MutableLiveData mutableLiveData5 = f0Var != null ? f0Var.C : null;
                O(1, mutableLiveData5);
                iF = androidx.databinding.z.F(mutableLiveData5 != null ? (Integer) mutableLiveData5.getValue() : null);
                boolean z7 = iF == 8;
                if (j9 != 0) {
                    j2 |= z7 ? 65536L : 32768L;
                }
                i3 = z7 ? 0 : 8;
            } else {
                iF = 0;
                i3 = 0;
            }
            if ((j2 & 24580) != 0) {
                MutableLiveData mutableLiveData6 = f0Var != null ? f0Var.x : null;
                O(2, mutableLiveData6);
                zG = androidx.databinding.z.G(mutableLiveData6 != null ? (Boolean) mutableLiveData6.getValue() : null);
            } else {
                zG = false;
            }
            if ((j2 & 24584) != 0) {
                MutableLiveData mutableLiveData7 = f0Var != null ? f0Var.u : null;
                O(3, mutableLiveData7);
                zG2 = androidx.databinding.z.G(mutableLiveData7 != null ? (Boolean) mutableLiveData7.getValue() : null);
            } else {
                zG2 = false;
            }
            if ((j2 & 24592) != 0) {
                MutableLiveData mutableLiveData8 = f0Var != null ? f0Var.p : null;
                O(4, mutableLiveData8);
                bool2 = mutableLiveData8 != null ? (Boolean) mutableLiveData8.getValue() : null;
                zG3 = androidx.databinding.z.G(bool2);
            } else {
                zG3 = false;
                bool2 = null;
            }
            if ((j2 & 24608) != 0) {
                MutableLiveData mutableLiveData9 = f0Var != null ? f0Var.s : null;
                O(5, mutableLiveData9);
                zG4 = androidx.databinding.z.G(mutableLiveData9 != null ? (Boolean) mutableLiveData9.getValue() : null);
            } else {
                zG4 = false;
            }
            if ((j2 & 24640) == 0) {
                cVar3 = null;
            } else {
                MutableLiveData mutableLiveData10 = f0Var != null ? (MutableLiveData) f0Var.o.getF87262a() : null;
                O(6, mutableLiveData10);
                if (mutableLiveData10 != null) {
                    cVar3 = (in.swiggy.android.dls.button.c) mutableLiveData10.getValue();
                } else {
                    cVar3 = null;
                }
            }
            if ((j2 & 24704) != 0) {
                MutableLiveData mutableLiveData11 = f0Var != null ? f0Var.f58116m : null;
                O(7, mutableLiveData11);
                str5 = mutableLiveData11 != null ? (String) mutableLiveData11.getValue() : null;
                z6 = !(str5 != null ? str5.isEmpty() : false);
            } else {
                str5 = null;
                z6 = false;
            }
            if ((j2 & 24832) != 0) {
                j7 = j2;
                MutableLiveData mutableLiveData12 = f0Var != null ? f0Var.q : null;
                O(8, mutableLiveData12);
                str6 = mutableLiveData12 != null ? (String) mutableLiveData12.getValue() : null;
                if ((j7 & j4) != 0) {
                    if (f0Var != null) {
                        mutableLiveData4 = f0Var.v;
                    } else {
                        mutableLiveData4 = null;
                    }
                    str7 = str6;
                    O(9, mutableLiveData4);
                    str8 = mutableLiveData4 != null ? (String) mutableLiveData4.getValue() : null;
                    if ((j7 & 25600) != 0) {
                        if (f0Var != null) {
                            mutableLiveData3 = f0Var.f58115l;
                        } else {
                            mutableLiveData3 = null;
                        }
                        str9 = str8;
                        O(10, mutableLiveData3);
                        String str10 = mutableLiveData3 != null ? (String) mutableLiveData3.getValue() : null;
                        if ((j7 & 26624) != 0) {
                            if (f0Var != null) {
                                mutableLiveData2 = f0Var.y;
                            } else {
                                mutableLiveData2 = null;
                            }
                            O(11, mutableLiveData2);
                            if (mutableLiveData2 != null) {
                                bool3 = (Boolean) mutableLiveData2.getValue();
                            } else {
                                bool3 = null;
                            }
                            zG5 = androidx.databinding.z.G(bool3);
                        } else {
                            zG5 = false;
                        }
                        if ((j7 & 28672) == 0) {
                            z = zG3;
                            cVar2 = null;
                        } else {
                            if (f0Var != null) {
                                mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                            } else {
                                mutableLiveData = null;
                            }
                            O(12, mutableLiveData);
                            if (mutableLiveData != null) {
                                boolean z8 = zG3;
                                cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                                z = z8;
                            } else {
                                z = zG3;
                                cVar2 = null;
                            }
                        }
                        cVar = cVar3;
                        i2 = iF;
                        d0Var3 = d0Var6;
                        f2 = fFloatValue;
                        bool = bool2;
                        d0Var2 = d0Var4;
                        str4 = str5;
                        str2 = str7;
                        j6 = j7;
                        str3 = str9;
                        z4 = zG2;
                        z2 = zG5;
                        d0Var = d0Var5;
                        z5 = zG;
                        z3 = zG4;
                        str = str10;
                    } else {
                        str9 = str8;
                    }
                    if ((j7 & 26624) != 0) {
                        if (f0Var != null) {
                            mutableLiveData2 = f0Var.y;
                        } else {
                            mutableLiveData2 = null;
                        }
                        O(11, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            bool3 = (Boolean) mutableLiveData2.getValue();
                        } else {
                            bool3 = null;
                        }
                        zG5 = androidx.databinding.z.G(bool3);
                    } else {
                        zG5 = false;
                    }
                    if ((j7 & 28672) == 0) {
                        z = zG3;
                        cVar2 = null;
                    } else {
                        if (f0Var != null) {
                            mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                        } else {
                            mutableLiveData = null;
                        }
                        O(12, mutableLiveData);
                        if (mutableLiveData != null) {
                            boolean z9 = zG3;
                            cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                            z = z9;
                        } else {
                            z = zG3;
                            cVar2 = null;
                        }
                    }
                    cVar = cVar3;
                    i2 = iF;
                    d0Var3 = d0Var6;
                    f2 = fFloatValue;
                    bool = bool2;
                    d0Var2 = d0Var4;
                    str4 = str5;
                    str2 = str7;
                    j6 = j7;
                    str3 = str9;
                    z4 = zG2;
                    z2 = zG5;
                    d0Var = d0Var5;
                    z5 = zG;
                    z3 = zG4;
                    str = str10;
                } else {
                    str7 = str6;
                }
                if ((j7 & 25600) != 0) {
                    if (f0Var != null) {
                        mutableLiveData3 = f0Var.f58115l;
                    } else {
                        mutableLiveData3 = null;
                    }
                    str9 = str8;
                    O(10, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                    }
                    if ((j7 & 26624) != 0) {
                        if (f0Var != null) {
                            mutableLiveData2 = f0Var.y;
                        } else {
                            mutableLiveData2 = null;
                        }
                        O(11, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            bool3 = (Boolean) mutableLiveData2.getValue();
                        } else {
                            bool3 = null;
                        }
                        zG5 = androidx.databinding.z.G(bool3);
                    } else {
                        zG5 = false;
                    }
                    if ((j7 & 28672) == 0) {
                        z = zG3;
                        cVar2 = null;
                    } else {
                        if (f0Var != null) {
                            mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                        } else {
                            mutableLiveData = null;
                        }
                        O(12, mutableLiveData);
                        if (mutableLiveData != null) {
                            boolean z10 = zG3;
                            cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                            z = z10;
                        } else {
                            z = zG3;
                            cVar2 = null;
                        }
                    }
                    cVar = cVar3;
                    i2 = iF;
                    d0Var3 = d0Var6;
                    f2 = fFloatValue;
                    bool = bool2;
                    d0Var2 = d0Var4;
                    str4 = str5;
                    str2 = str7;
                    j6 = j7;
                    str3 = str9;
                    z4 = zG2;
                    z2 = zG5;
                    d0Var = d0Var5;
                    z5 = zG;
                    z3 = zG4;
                    str = str10;
                } else {
                    str9 = str8;
                }
                if ((j7 & 26624) != 0) {
                    if (f0Var != null) {
                        mutableLiveData2 = f0Var.y;
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(11, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool3 = (Boolean) mutableLiveData2.getValue();
                    } else {
                        bool3 = null;
                    }
                    zG5 = androidx.databinding.z.G(bool3);
                } else {
                    zG5 = false;
                }
                if ((j7 & 28672) == 0) {
                    z = zG3;
                    cVar2 = null;
                } else {
                    if (f0Var != null) {
                        mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                    } else {
                        mutableLiveData = null;
                    }
                    O(12, mutableLiveData);
                    if (mutableLiveData != null) {
                        boolean z11 = zG3;
                        cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                        z = z11;
                    } else {
                        z = zG3;
                        cVar2 = null;
                    }
                }
                cVar = cVar3;
                i2 = iF;
                d0Var3 = d0Var6;
                f2 = fFloatValue;
                bool = bool2;
                d0Var2 = d0Var4;
                str4 = str5;
                str2 = str7;
                j6 = j7;
                str3 = str9;
                z4 = zG2;
                z2 = zG5;
                d0Var = d0Var5;
                z5 = zG;
                z3 = zG4;
                str = str10;
            } else {
                j7 = j2;
            }
            if ((j7 & j4) != 0) {
                if (f0Var != null) {
                    mutableLiveData4 = f0Var.v;
                } else {
                    mutableLiveData4 = null;
                }
                str7 = str6;
                O(9, mutableLiveData4);
                if (mutableLiveData4 != null) {
                }
                if ((j7 & 25600) != 0) {
                    if (f0Var != null) {
                        mutableLiveData3 = f0Var.f58115l;
                    } else {
                        mutableLiveData3 = null;
                    }
                    str9 = str8;
                    O(10, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                    }
                    if ((j7 & 26624) != 0) {
                        if (f0Var != null) {
                            mutableLiveData2 = f0Var.y;
                        } else {
                            mutableLiveData2 = null;
                        }
                        O(11, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            bool3 = (Boolean) mutableLiveData2.getValue();
                        } else {
                            bool3 = null;
                        }
                        zG5 = androidx.databinding.z.G(bool3);
                    } else {
                        zG5 = false;
                    }
                    if ((j7 & 28672) == 0) {
                        z = zG3;
                        cVar2 = null;
                    } else {
                        if (f0Var != null) {
                            mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                        } else {
                            mutableLiveData = null;
                        }
                        O(12, mutableLiveData);
                        if (mutableLiveData != null) {
                            boolean z12 = zG3;
                            cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                            z = z12;
                        } else {
                            z = zG3;
                            cVar2 = null;
                        }
                    }
                    cVar = cVar3;
                    i2 = iF;
                    d0Var3 = d0Var6;
                    f2 = fFloatValue;
                    bool = bool2;
                    d0Var2 = d0Var4;
                    str4 = str5;
                    str2 = str7;
                    j6 = j7;
                    str3 = str9;
                    z4 = zG2;
                    z2 = zG5;
                    d0Var = d0Var5;
                    z5 = zG;
                    z3 = zG4;
                    str = str10;
                } else {
                    str9 = str8;
                }
                if ((j7 & 26624) != 0) {
                    if (f0Var != null) {
                        mutableLiveData2 = f0Var.y;
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(11, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool3 = (Boolean) mutableLiveData2.getValue();
                    } else {
                        bool3 = null;
                    }
                    zG5 = androidx.databinding.z.G(bool3);
                } else {
                    zG5 = false;
                }
                if ((j7 & 28672) == 0) {
                    z = zG3;
                    cVar2 = null;
                } else {
                    if (f0Var != null) {
                        mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                    } else {
                        mutableLiveData = null;
                    }
                    O(12, mutableLiveData);
                    if (mutableLiveData != null) {
                        boolean z13 = zG3;
                        cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                        z = z13;
                    } else {
                        z = zG3;
                        cVar2 = null;
                    }
                }
                cVar = cVar3;
                i2 = iF;
                d0Var3 = d0Var6;
                f2 = fFloatValue;
                bool = bool2;
                d0Var2 = d0Var4;
                str4 = str5;
                str2 = str7;
                j6 = j7;
                str3 = str9;
                z4 = zG2;
                z2 = zG5;
                d0Var = d0Var5;
                z5 = zG;
                z3 = zG4;
                str = str10;
            } else {
                str7 = str6;
            }
            if ((j7 & 25600) != 0) {
                if (f0Var != null) {
                    mutableLiveData3 = f0Var.f58115l;
                } else {
                    mutableLiveData3 = null;
                }
                str9 = str8;
                O(10, mutableLiveData3);
                if (mutableLiveData3 != null) {
                }
                if ((j7 & 26624) != 0) {
                    if (f0Var != null) {
                        mutableLiveData2 = f0Var.y;
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(11, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool3 = (Boolean) mutableLiveData2.getValue();
                    } else {
                        bool3 = null;
                    }
                    zG5 = androidx.databinding.z.G(bool3);
                } else {
                    zG5 = false;
                }
                if ((j7 & 28672) == 0) {
                    z = zG3;
                    cVar2 = null;
                } else {
                    if (f0Var != null) {
                        mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                    } else {
                        mutableLiveData = null;
                    }
                    O(12, mutableLiveData);
                    if (mutableLiveData != null) {
                        boolean z14 = zG3;
                        cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                        z = z14;
                    } else {
                        z = zG3;
                        cVar2 = null;
                    }
                }
                cVar = cVar3;
                i2 = iF;
                d0Var3 = d0Var6;
                f2 = fFloatValue;
                bool = bool2;
                d0Var2 = d0Var4;
                str4 = str5;
                str2 = str7;
                j6 = j7;
                str3 = str9;
                z4 = zG2;
                z2 = zG5;
                d0Var = d0Var5;
                z5 = zG;
                z3 = zG4;
                str = str10;
            } else {
                str9 = str8;
            }
            if ((j7 & 26624) != 0) {
                if (f0Var != null) {
                    mutableLiveData2 = f0Var.y;
                } else {
                    mutableLiveData2 = null;
                }
                O(11, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    bool3 = (Boolean) mutableLiveData2.getValue();
                } else {
                    bool3 = null;
                }
                zG5 = androidx.databinding.z.G(bool3);
            } else {
                zG5 = false;
            }
            if ((j7 & 28672) == 0) {
                z = zG3;
                cVar2 = null;
            } else {
                if (f0Var != null) {
                    mutableLiveData = (MutableLiveData) f0Var.n.getF87262a();
                } else {
                    mutableLiveData = null;
                }
                O(12, mutableLiveData);
                if (mutableLiveData != null) {
                    boolean z15 = zG3;
                    cVar2 = (in.swiggy.android.dls.button.c) mutableLiveData.getValue();
                    z = z15;
                } else {
                    z = zG3;
                    cVar2 = null;
                }
            }
            cVar = cVar3;
            i2 = iF;
            d0Var3 = d0Var6;
            f2 = fFloatValue;
            bool = bool2;
            d0Var2 = d0Var4;
            str4 = str5;
            str2 = str7;
            j6 = j7;
            str3 = str9;
            z4 = zG2;
            z2 = zG5;
            d0Var = d0Var5;
            z5 = zG;
            z3 = zG4;
            str = str10;
        } else {
            c2 = 3;
            c3 = 2;
            i4 = 1;
            j3 = 25600;
            j4 = 25088;
            j5 = 24832;
            j6 = j2;
            f2 = 0.0f;
            z = false;
            d0Var = null;
            drawable = null;
            str = null;
            str2 = null;
            str3 = null;
            z2 = false;
            z3 = false;
            bool = null;
            d0Var2 = null;
            z4 = false;
            z5 = false;
            cVar = null;
            d0Var3 = null;
            str4 = null;
            i2 = 0;
            cVar2 = null;
            z6 = false;
            i3 = 0;
        }
        if ((j6 & 24576) != 0) {
            com.facebook.appevents.c.o0(this.w, d0Var2);
            DlsTextView dlsTextView = this.z;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            Drawable[] compoundDrawablesRelative = dlsTextView.getCompoundDrawablesRelative();
            dlsTextView.setCompoundDrawablesRelative(drawable, compoundDrawablesRelative[i4], compoundDrawablesRelative[c3], compoundDrawablesRelative[c2]);
            com.facebook.appevents.c.o0(this.A, d0Var);
            TextInputLayout textInputLayout = this.B;
            textInputLayout.getClass();
            textInputLayout.setBoxCornerRadii(textInputLayout.getBoxCornerRadiusTopStart(), textInputLayout.getBoxCornerRadiusTopEnd(), f2, textInputLayout.getBoxCornerRadiusBottomStart());
            TextInputLayout textInputLayout2 = this.B;
            textInputLayout2.getClass();
            textInputLayout2.setBoxCornerRadii(textInputLayout2.getBoxCornerRadiusTopStart(), textInputLayout2.getBoxCornerRadiusTopEnd(), textInputLayout2.getBoxCornerRadiusBottomEnd(), f2);
            TextInputLayout textInputLayout3 = this.B;
            textInputLayout3.getClass();
            textInputLayout3.setBoxCornerRadii(textInputLayout3.getBoxCornerRadiusTopStart(), f2, textInputLayout3.getBoxCornerRadiusBottomEnd(), textInputLayout3.getBoxCornerRadiusBottomStart());
            TextInputLayout textInputLayout4 = this.B;
            textInputLayout4.getClass();
            textInputLayout4.setBoxCornerRadii(f2, textInputLayout4.getBoxCornerRadiusTopEnd(), textInputLayout4.getBoxCornerRadiusBottomEnd(), textInputLayout4.getBoxCornerRadiusBottomStart());
            TextInputLayout textInputLayout5 = this.C;
            textInputLayout5.getClass();
            textInputLayout5.setBoxCornerRadii(textInputLayout5.getBoxCornerRadiusTopStart(), textInputLayout5.getBoxCornerRadiusTopEnd(), f2, textInputLayout5.getBoxCornerRadiusBottomStart());
            TextInputLayout textInputLayout6 = this.C;
            textInputLayout6.getClass();
            textInputLayout6.setBoxCornerRadii(textInputLayout6.getBoxCornerRadiusTopStart(), textInputLayout6.getBoxCornerRadiusTopEnd(), textInputLayout6.getBoxCornerRadiusBottomEnd(), f2);
            TextInputLayout textInputLayout7 = this.C;
            textInputLayout7.getClass();
            textInputLayout7.setBoxCornerRadii(textInputLayout7.getBoxCornerRadiusTopStart(), f2, textInputLayout7.getBoxCornerRadiusBottomEnd(), textInputLayout7.getBoxCornerRadiusBottomStart());
            TextInputLayout textInputLayout8 = this.C;
            textInputLayout8.getClass();
            textInputLayout8.setBoxCornerRadii(f2, textInputLayout8.getBoxCornerRadiusTopEnd(), textInputLayout8.getBoxCornerRadiusBottomEnd(), textInputLayout8.getBoxCornerRadiusBottomStart());
            com.facebook.appevents.c.o0(this.D, d0Var3);
        } else {
            str3 = str3;
            z2 = z2;
        }
        if ((j6 & 24592) != 0) {
            kotlin.jvm.internal.m.e(this.w, bool);
            this.F.Z(z);
        }
        if ((j6 & 24640) != 0) {
            this.w.setDataModel(cVar);
        }
        if ((j6 & j3) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j6 & j5) != 0) {
            com.bumptech.glide.d.y0(this.I, str2);
        }
        if ((j6 & 24584) != 0) {
            in.swiggy.android.instamart_widgets.di.a.v(this.I, z4);
        }
        if ((j6 & 24608) != 0) {
            com.facebook.appevents.c.t0(this.I, z3);
        }
        if ((j6 & 16384) != 0) {
            com.bumptech.glide.d.z0(this.I, null, this.K);
            com.bumptech.glide.d.z0(this.J, null, this.L);
            SwiggyImageView swiggyImageView = this.A;
            com.facebook.appevents.c.W(swiggyImageView, swiggyImageView.getResources().getString(in.swiggy.android.commonapp.m.select_contact), null, null, null, null);
            if (androidx.databinding.z.p >= 4) {
                SwiggyImageView swiggyImageView2 = this.A;
                swiggyImageView2.setContentDescription(swiggyImageView2.getResources().getString(in.swiggy.android.commonapp.m.select_contact_from_address_book));
            }
        }
        if ((j6 & j4) != 0) {
            com.bumptech.glide.d.y0(this.J, str3);
        }
        if ((j6 & 26624) != 0) {
            in.swiggy.android.instamart_widgets.di.a.v(this.J, z2);
        }
        if ((j6 & 24580) != 0) {
            com.facebook.appevents.c.t0(this.J, z5);
        }
        if ((j6 & 28672) != 0) {
            this.D.setDataModel(cVar2);
        }
        if ((j6 & 24578) != 0) {
            kotlin.jvm.internal.m.d(this.E, i3);
            int i7 = i2;
            kotlin.jvm.internal.m.d(this.F.f10142e, i7);
            this.F.a0(i7);
        }
        if ((j6 & 24704) != 0) {
            boolean z16 = z6;
            this.F.c0(z16);
            com.bumptech.glide.d.y0(this.G, str4);
            com.facebook.appevents.c.z0(this.G, z16);
        }
        this.F.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.M != 0) {
                    return true;
                }
                return this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 16384L;
        }
        this.F.t();
        C();
    }
}
