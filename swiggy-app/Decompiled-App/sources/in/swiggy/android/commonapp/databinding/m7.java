package in.swiggy.android.commonapp.databinding;

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.view.SwiggyRecyclerView;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class m7 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final AppCompatTextView A;
    public final AppCompatTextView B;
    public final AppCompatTextView C;
    public final AppCompatTextView D;
    public final View E;
    public in.swiggy.android.feature.landing.viewmodel.z F;
    public long G;
    public final RelativeLayout w;
    public final ComposeView x;
    public final SwiggyRecyclerView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.rlOfferHeaderContainer, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.planOfferTextComposeView, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.vGap, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, H);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[5];
        ComposeView composeView = (ComposeView) objArrX[9];
        SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) objArrX[4];
        RelativeLayout relativeLayout2 = (RelativeLayout) objArrX[0];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX[3];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrX[7];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrX[2];
        View view2 = (View) objArrX[10];
        this.w = relativeLayout;
        this.x = composeView;
        this.y = swiggyRecyclerView;
        this.z = linearLayout;
        this.A = appCompatTextView;
        this.B = appCompatTextView2;
        this.C = appCompatTextView3;
        this.D = appCompatTextView4;
        this.E = view2;
        this.G = -1L;
        relativeLayout.setTag(null);
        swiggyRecyclerView.setTag(null);
        relativeLayout2.setTag(null);
        linearLayout.setTag(null);
        appCompatTextView.setTag(null);
        appCompatTextView2.setTag(null);
        appCompatTextView3.setTag(null);
        appCompatTextView4.setTag(null);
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
                    this.G |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2048;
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
        Z((in.swiggy.android.feature.landing.viewmodel.z) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.landing.viewmodel.z zVar) {
        this.F = zVar;
        synchronized (this) {
            this.G |= 4096;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0144  */
    /* JADX WARN: Code duplicated, block: B:102:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:107:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x015e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0161  */
    /* JADX WARN: Code duplicated, block: B:112:0x016a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x0178  */
    /* JADX WARN: Code duplicated, block: B:118:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0181  */
    /* JADX WARN: Code duplicated, block: B:121:0x0186  */
    /* JADX WARN: Code duplicated, block: B:124:0x0190  */
    /* JADX WARN: Code duplicated, block: B:125:0x0197  */
    /* JADX WARN: Code duplicated, block: B:127:0x019e  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01be  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x0106  */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0116  */
    /* JADX WARN: Code duplicated, block: B:87:0x011d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133  */
    /* JADX WARN: Code duplicated, block: B:96:0x013a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142 A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        in.swiggy.android.feature.landing.viewmodel.i iVar;
        SpannableStringBuilder spannableStringBuilder;
        String str2;
        String str3;
        androidx.databinding.q qVar;
        int iF;
        int i2;
        int iF2;
        int i3;
        int i4;
        int iF3;
        int iF4;
        int iF5;
        int iF6;
        ObservableField observableField;
        ObservableField observableField2;
        Integer num;
        ObservableField observableField3;
        Integer num2;
        ObservableField observableField4;
        ObservableField observableField5;
        Integer num3;
        ObservableField observableField6;
        ObservableField observableField7;
        Integer num4;
        ObservableField observableField8;
        Integer num5;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.feature.landing.viewmodel.z zVar = this.F;
        long j7 = 12416;
        if ((16383 & j2) != 0) {
            j3 = 14336;
            iVar = ((j2 & 12288) == 0 || zVar == null) ? null : new in.swiggy.android.feature.landing.viewmodel.i(zVar, 2);
            if ((j2 & 12289) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt = zVar != null ? zVar.A : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 12290) != 0) {
                ObservableField observableField9 = zVar != null ? zVar.y : null;
                R(1, observableField9);
                iF5 = androidx.databinding.z.F(observableField9 != null ? (Integer) observableField9.e() : null);
            } else {
                iF5 = 0;
            }
            if ((j2 & 12292) != 0) {
                j4 = 13312;
                ObservableField observableField10 = zVar != null ? zVar.f49473l : null;
                R(2, observableField10);
                if (observableField10 != null) {
                    spannableStringBuilder = (SpannableStringBuilder) observableField10.e();
                }
                if ((j2 & 12296) != 0) {
                    if (zVar != null) {
                        observableField8 = zVar.C;
                    } else {
                        observableField8 = null;
                    }
                    R(3, observableField8);
                    if (observableField8 != null) {
                        num5 = (Integer) observableField8.e();
                    } else {
                        num5 = null;
                    }
                    iF3 = androidx.databinding.z.F(num5);
                } else {
                    iF3 = 0;
                }
                if ((j2 & 12304) != 0) {
                    if (zVar != null) {
                        observableField7 = zVar.F;
                    } else {
                        observableField7 = null;
                    }
                    j5 = 12800;
                    R(4, observableField7);
                    if (observableField7 != null) {
                        num4 = (Integer) observableField7.e();
                    } else {
                        num4 = null;
                    }
                    iF4 = androidx.databinding.z.F(num4);
                } else {
                    j5 = 12800;
                    iF4 = 0;
                }
                if ((j2 & 12320) == 0) {
                    str2 = null;
                } else {
                    if (zVar != null) {
                        observableField6 = zVar.x;
                    } else {
                        observableField6 = null;
                    }
                    R(5, observableField6);
                    if (observableField6 != null) {
                        str2 = (String) observableField6.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 12352) != 0) {
                    if (zVar != null) {
                        observableField5 = zVar.H;
                    } else {
                        observableField5 = null;
                    }
                    j6 = 12544;
                    R(6, observableField5);
                    if (observableField5 != null) {
                        num3 = (Integer) observableField5.e();
                    } else {
                        num3 = null;
                    }
                    iF6 = androidx.databinding.z.F(num3);
                } else {
                    j6 = 12544;
                    iF6 = 0;
                }
                if ((j2 & 12416) == 0) {
                    str3 = null;
                } else {
                    if (zVar != null) {
                        observableField4 = zVar.f49474m;
                    } else {
                        observableField4 = null;
                    }
                    R(7, observableField4);
                    if (observableField4 != null) {
                        str3 = (String) observableField4.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (zVar != null) {
                        qVar = zVar.G;
                    } else {
                        qVar = null;
                    }
                    T(8, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (zVar != null) {
                        observableField3 = zVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF2 = androidx.databinding.z.F(num2);
                } else {
                    iF2 = 0;
                }
                if ((j2 & j4) != 0) {
                    if (zVar != null) {
                        observableField2 = zVar.B;
                    } else {
                        observableField2 = null;
                    }
                    R(10, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & 14336) == 0) {
                    i2 = iF5;
                    i3 = iF6;
                    str = null;
                } else {
                    if (zVar != null) {
                        observableField = zVar.w;
                    } else {
                        observableField = null;
                    }
                    R(11, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        i2 = iF5;
                        i3 = iF6;
                    } else {
                        i2 = iF5;
                        i3 = iF6;
                        str = null;
                    }
                }
            } else {
                j4 = 13312;
            }
            spannableStringBuilder = null;
            if ((j2 & 12296) != 0) {
                if (zVar != null) {
                    observableField8 = zVar.C;
                } else {
                    observableField8 = null;
                }
                R(3, observableField8);
                if (observableField8 != null) {
                    num5 = (Integer) observableField8.e();
                } else {
                    num5 = null;
                }
                iF3 = androidx.databinding.z.F(num5);
            } else {
                iF3 = 0;
            }
            if ((j2 & 12304) != 0) {
                if (zVar != null) {
                    observableField7 = zVar.F;
                } else {
                    observableField7 = null;
                }
                j5 = 12800;
                R(4, observableField7);
                if (observableField7 != null) {
                    num4 = (Integer) observableField7.e();
                } else {
                    num4 = null;
                }
                iF4 = androidx.databinding.z.F(num4);
            } else {
                j5 = 12800;
                iF4 = 0;
            }
            if ((j2 & 12320) == 0) {
                str2 = null;
            } else {
                if (zVar != null) {
                    observableField6 = zVar.x;
                } else {
                    observableField6 = null;
                }
                R(5, observableField6);
                if (observableField6 != null) {
                    str2 = (String) observableField6.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 12352) != 0) {
                if (zVar != null) {
                    observableField5 = zVar.H;
                } else {
                    observableField5 = null;
                }
                j6 = 12544;
                R(6, observableField5);
                if (observableField5 != null) {
                    num3 = (Integer) observableField5.e();
                } else {
                    num3 = null;
                }
                iF6 = androidx.databinding.z.F(num3);
            } else {
                j6 = 12544;
                iF6 = 0;
            }
            if ((j2 & 12416) == 0) {
                str3 = null;
            } else {
                if (zVar != null) {
                    observableField4 = zVar.f49474m;
                } else {
                    observableField4 = null;
                }
                R(7, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j6) != 0) {
                if (zVar != null) {
                    qVar = zVar.G;
                } else {
                    qVar = null;
                }
                T(8, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j5) != 0) {
                if (zVar != null) {
                    observableField3 = zVar.z;
                } else {
                    observableField3 = null;
                }
                R(9, observableField3);
                if (observableField3 != null) {
                    num2 = (Integer) observableField3.e();
                } else {
                    num2 = null;
                }
                iF2 = androidx.databinding.z.F(num2);
            } else {
                iF2 = 0;
            }
            if ((j2 & j4) != 0) {
                if (zVar != null) {
                    observableField2 = zVar.B;
                } else {
                    observableField2 = null;
                }
                R(10, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & 14336) == 0) {
                i2 = iF5;
                i3 = iF6;
                str = null;
            } else {
                if (zVar != null) {
                    observableField = zVar.w;
                } else {
                    observableField = null;
                }
                R(11, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                    i2 = iF5;
                    i3 = iF6;
                } else {
                    i2 = iF5;
                    i3 = iF6;
                    str = null;
                }
            }
        } else {
            j2 = j2;
            j7 = 12416;
            j3 = 14336;
            j4 = 13312;
            j5 = 12800;
            j6 = 12544;
            str = null;
            iVar = null;
            spannableStringBuilder = null;
            str2 = null;
            str3 = null;
            qVar = null;
            iF = 0;
            i2 = 0;
            iF2 = 0;
            i3 = 0;
            i4 = 0;
            iF3 = 0;
            iF4 = 0;
        }
        long j8 = j2 & 8192;
        HashMap map = j8 != 0 ? (HashMap) in.swiggy.android.commonapp.b.f31308a.getF87262a() : null;
        if ((j2 & 12288) != 0) {
            com.facebook.appevents.c.o0(this.w, iVar);
        }
        if ((j2 & 12352) != 0) {
            kotlin.jvm.internal.m.j0(this.y, i3);
        }
        if (j8 != 0) {
            in.swiggy.android.g.a(this.y);
            com.facebook.appevents.c.n0(this.y, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j2 & 12296) != 0) {
            kotlin.jvm.internal.m.j0(this.z, iF3);
        }
        if ((j2 & 12292) != 0) {
            com.bumptech.glide.d.y0(this.A, spannableStringBuilder);
        }
        if ((j2 & 12304) != 0) {
            AppCompatTextView appCompatTextView = this.B;
            appCompatTextView.getClass();
            appCompatTextView.setTextAppearance(iF4);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.B, str);
        }
        if ((j2 & 12289) != 0) {
            this.B.setTextColor(i4);
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.B, iF2);
        }
        if ((j2 & j7) != 0) {
            com.bumptech.glide.d.y0(this.C, str3);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.C, iF);
        }
        if ((j2 & 12320) != 0) {
            com.bumptech.glide.d.y0(this.D, str2);
        }
        if ((j2 & 12290) != 0) {
            kotlin.jvm.internal.m.d(this.D, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 8192L;
        }
        C();
    }
}
