package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends androidx.databinding.z {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final DlsTextView A;
    public final x B;
    public final ConstraintLayout C;
    public final DlsTextView D;
    public final y E;
    public final ConstraintLayout F;
    public final i0 G;
    public in.swiggy.android.menu.header.a0 H;
    public Boolean I;
    public final ConstraintLayout J;
    public long K;
    public final DlsTextView w;
    public final LinearLayout x;
    public final ImageView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        L = zVar;
        zVar.Q(0, new String[]{"menu_share_button_layout"}, new int[]{9}, new int[]{in.swiggy.android.menu.f.menu_share_button_layout});
        zVar.Q(4, new String[]{"menu_header_ratings_cuisine_info_layout_reviews", "menu_header_ratings_cuisine_info_layout_non_reviews"}, new int[]{10, 11}, new int[]{in.swiggy.android.menu.f.menu_header_ratings_cuisine_info_layout_reviews, in.swiggy.android.menu.f.menu_header_ratings_cuisine_info_layout_non_reviews});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.second_dot_view, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.databinding.g gVar, View view) {
        super(15, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, L, M);
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        x xVar = (x) objArrX[11];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[2];
        y yVar = (y) objArrX[10];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        i0 i0Var = (i0) objArrX[9];
        this.w = dlsTextView;
        this.x = linearLayout;
        this.y = imageView;
        this.z = dlsTextView2;
        this.A = dlsTextView3;
        this.B = xVar;
        this.C = constraintLayout;
        this.D = dlsTextView4;
        this.E = yVar;
        this.F = constraintLayout2;
        this.G = i0Var;
        this.K = -1L;
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[4];
        this.J = constraintLayout3;
        constraintLayout3.setTag(null);
        if (xVar != null) {
            xVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        dlsTextView4.setTag(null);
        if (yVar != null) {
            yVar.f10148k = this;
        }
        constraintLayout2.setTag(null);
        if (i0Var != null) {
            i0Var.f10148k = this;
        }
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
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16384;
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
        this.G.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.menu.header.a0) obj);
            return true;
        }
        if (138 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.K |= 65536;
        }
        c(138);
        C();
    }

    public final void a0(in.swiggy.android.menu.header.a0 a0Var) {
        this.H = a0Var;
        synchronized (this) {
            this.K |= 32768;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:101:0x0187  */
    /* JADX WARN: Code duplicated, block: B:105:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0193  */
    /* JADX WARN: Code duplicated, block: B:108:0x019c  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01db  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:142:0x0205  */
    /* JADX WARN: Code duplicated, block: B:143:0x0209  */
    /* JADX WARN: Code duplicated, block: B:145:0x020d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0210  */
    /* JADX WARN: Code duplicated, block: B:148:0x0214  */
    /* JADX WARN: Code duplicated, block: B:149:0x0217  */
    /* JADX WARN: Code duplicated, block: B:152:0x023c  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:78:0x013b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0144  */
    /* JADX WARN: Code duplicated, block: B:83:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0150  */
    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX WARN: Code duplicated, block: B:89:0x015e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0165  */
    /* JADX WARN: Code duplicated, block: B:94:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0171  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        String str;
        in.swiggy.android.menu.header.w wVar;
        String str2;
        in.swiggy.android.menu.header.w wVar2;
        String str3;
        ObservableArrayList observableArrayList;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        int i5;
        float dimension;
        float f3;
        boolean zH;
        String str9;
        int i6;
        String string;
        String str10;
        String str11;
        String str12;
        float f4;
        boolean z5;
        long j7;
        ObservableBoolean observableBoolean;
        boolean z6;
        long j8;
        int i7;
        int i8;
        long j9;
        ObservableInt observableInt;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        ObservableField observableField2;
        in.swiggy.android.menu.header.m mVarA;
        ObservableField observableField3;
        String str13;
        ObservableInt observableInt2;
        ObservableField observableField4;
        ObservableField observableField5;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.menu.header.a0 a0Var = this.H;
        Boolean bool = this.I;
        if ((195580 & j2) != 0) {
            if ((j2 & 163840) != 0) {
                if (a0Var != null) {
                    str = a0Var.H;
                    z = a0Var.X;
                    j3 = 180224;
                    wVar = a0Var.b0;
                    cVar = a0Var.f55821c;
                    j4 = 172032;
                    wVar2 = a0Var.e0;
                } else {
                    j3 = 180224;
                    j4 = 172032;
                    str = null;
                    wVar = null;
                    cVar = null;
                    wVar2 = null;
                    z = false;
                }
                z2 = !z;
                zH = cVar != null ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).H() : false;
            } else {
                j3 = 180224;
                j4 = 172032;
                str = null;
                wVar = null;
                wVar2 = null;
                z = false;
                zH = false;
                z2 = false;
            }
            if ((j2 & 163844) != 0) {
                j5 = 169984;
                ObservableField observableField6 = a0Var != null ? a0Var.u : null;
                R(2, observableField6);
                if (observableField6 != null) {
                    str7 = (String) observableField6.e();
                }
                if ((j2 & 163848) != 0) {
                    if (a0Var != null) {
                        observableField5 = a0Var.f55831m;
                    } else {
                        observableField5 = null;
                    }
                    j6 = 164352;
                    R(3, observableField5);
                    if (observableField5 != null) {
                        str8 = (String) observableField5.e();
                    }
                    if ((j2 & 163856) == 0) {
                        str9 = null;
                    } else {
                        if (a0Var != null) {
                            observableField4 = a0Var.z;
                        } else {
                            observableField4 = null;
                        }
                        R(4, observableField4);
                        if (observableField4 != null) {
                            str9 = (String) observableField4.e();
                        } else {
                            str9 = null;
                        }
                    }
                    if ((j2 & 163872) == 0) {
                        i6 = 0;
                    } else {
                        if (a0Var != null) {
                            observableInt2 = a0Var.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                            i6 = observableInt2.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j2 & 163904) != 0) {
                        if (a0Var != null) {
                            observableField3 = a0Var.p;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                        String str14 = str13;
                        string = this.A.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str14);
                        str2 = str14;
                    } else {
                        str2 = null;
                        string = null;
                    }
                    if ((j2 & 164096) != 0) {
                        if (a0Var != null) {
                            mVarA = a0Var.a();
                        } else {
                            mVarA = null;
                        }
                        if (mVarA != null) {
                            observableArrayList = mVarA.f55930i;
                        } else {
                            observableArrayList = null;
                        }
                        T(8, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                    if ((j2 & 163968) != 0) {
                        if (a0Var != null) {
                            observableField2 = a0Var.y;
                        } else {
                            observableField2 = null;
                        }
                        str10 = string;
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str11 = (String) observableField2.e();
                        }
                        if ((j2 & j6) != 0) {
                            if (a0Var != null) {
                                observableField = a0Var.A;
                            } else {
                                observableField = null;
                            }
                            str5 = str11;
                            R(9, observableField);
                            if (observableField != null) {
                                str12 = (String) observableField.e();
                            }
                            if ((j2 & j5) != 0) {
                                if (a0Var != null) {
                                    observableBoolean2 = a0Var.w;
                                    observableFloat = a0Var.v;
                                } else {
                                    observableFloat = null;
                                    observableBoolean2 = null;
                                }
                                i5 = i6;
                                R(11, observableBoolean2);
                                R(12, observableFloat);
                                if (observableBoolean2 != null) {
                                    z5 = observableBoolean2.b;
                                } else {
                                    z5 = false;
                                }
                                if (observableFloat != null) {
                                    f4 = observableFloat.b;
                                } else {
                                    f4 = 0.0f;
                                }
                            } else {
                                str12 = str12;
                                i5 = i6;
                                f4 = 0.0f;
                                z5 = false;
                            }
                            if ((j2 & j4) != 0) {
                                if (a0Var != null) {
                                    observableInt = a0Var.x;
                                } else {
                                    observableInt = null;
                                }
                                f2 = f4;
                                R(13, observableInt);
                                int i9 = observableInt != null ? observableInt.b : 0;
                                j7 = j2 & j3;
                                i2 = i9;
                                if (j7 != 0) {
                                    if (a0Var != null) {
                                        observableBoolean = a0Var.E;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    boolean z7 = z5;
                                    R(14, observableBoolean);
                                    if (observableBoolean != null) {
                                        z6 = observableBoolean.b;
                                    } else {
                                        z6 = false;
                                    }
                                    if (j7 != 0) {
                                        if (z6) {
                                            j9 = 41943040;
                                        } else {
                                            j9 = 20971520;
                                        }
                                        j8 = j2 | j9;
                                    } else {
                                        j8 = j2;
                                    }
                                    if (z6) {
                                        i7 = 0;
                                    } else {
                                        i7 = 4;
                                    }
                                    if (z6) {
                                        i8 = 4;
                                    } else {
                                        i8 = 0;
                                    }
                                    i4 = i8;
                                    i3 = i7;
                                    z3 = z7;
                                    j2 = j8;
                                } else {
                                    z3 = z5;
                                    i3 = 0;
                                    i4 = 0;
                                }
                                z4 = zH;
                                str3 = str9;
                                str4 = str10;
                                str6 = str12;
                            } else {
                                f2 = f4;
                            }
                            j7 = j2 & j3;
                            i2 = i9;
                            if (j7 != 0) {
                                if (a0Var != null) {
                                    observableBoolean = a0Var.E;
                                } else {
                                    observableBoolean = null;
                                }
                                boolean z8 = z5;
                                R(14, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j7 != 0) {
                                    if (z6) {
                                        j9 = 41943040;
                                    } else {
                                        j9 = 20971520;
                                    }
                                    j8 = j2 | j9;
                                } else {
                                    j8 = j2;
                                }
                                if (z6) {
                                    i7 = 0;
                                } else {
                                    i7 = 4;
                                }
                                if (z6) {
                                    i8 = 4;
                                } else {
                                    i8 = 0;
                                }
                                i4 = i8;
                                i3 = i7;
                                z3 = z8;
                                j2 = j8;
                            } else {
                                z3 = z5;
                                i3 = 0;
                                i4 = 0;
                            }
                            z4 = zH;
                            str3 = str9;
                            str4 = str10;
                            str6 = str12;
                        } else {
                            str5 = str11;
                        }
                        str12 = null;
                        if ((j2 & j5) != 0) {
                            if (a0Var != null) {
                                observableBoolean2 = a0Var.w;
                                observableFloat = a0Var.v;
                            } else {
                                observableFloat = null;
                                observableBoolean2 = null;
                            }
                            i5 = i6;
                            R(11, observableBoolean2);
                            R(12, observableFloat);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            } else {
                                z5 = false;
                            }
                            if (observableFloat != null) {
                                f4 = observableFloat.b;
                            } else {
                                f4 = 0.0f;
                            }
                        } else {
                            str12 = str12;
                            i5 = i6;
                            f4 = 0.0f;
                            z5 = false;
                        }
                        if ((j2 & j4) != 0) {
                            if (a0Var != null) {
                                observableInt = a0Var.x;
                            } else {
                                observableInt = null;
                            }
                            f2 = f4;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            j7 = j2 & j3;
                            i2 = i9;
                            if (j7 != 0) {
                                if (a0Var != null) {
                                    observableBoolean = a0Var.E;
                                } else {
                                    observableBoolean = null;
                                }
                                boolean z9 = z5;
                                R(14, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j7 != 0) {
                                    if (z6) {
                                        j9 = 41943040;
                                    } else {
                                        j9 = 20971520;
                                    }
                                    j8 = j2 | j9;
                                } else {
                                    j8 = j2;
                                }
                                if (z6) {
                                    i7 = 0;
                                } else {
                                    i7 = 4;
                                }
                                if (z6) {
                                    i8 = 4;
                                } else {
                                    i8 = 0;
                                }
                                i4 = i8;
                                i3 = i7;
                                z3 = z9;
                                j2 = j8;
                            } else {
                                z3 = z5;
                                i3 = 0;
                                i4 = 0;
                            }
                            z4 = zH;
                            str3 = str9;
                            str4 = str10;
                            str6 = str12;
                        } else {
                            f2 = f4;
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z10 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z10;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        str10 = string;
                    }
                    str11 = null;
                    if ((j2 & j6) != 0) {
                        if (a0Var != null) {
                            observableField = a0Var.A;
                        } else {
                            observableField = null;
                        }
                        str5 = str11;
                        R(9, observableField);
                        if (observableField != null) {
                            str12 = (String) observableField.e();
                        }
                        if ((j2 & j5) != 0) {
                            if (a0Var != null) {
                                observableBoolean2 = a0Var.w;
                                observableFloat = a0Var.v;
                            } else {
                                observableFloat = null;
                                observableBoolean2 = null;
                            }
                            i5 = i6;
                            R(11, observableBoolean2);
                            R(12, observableFloat);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            } else {
                                z5 = false;
                            }
                            if (observableFloat != null) {
                                f4 = observableFloat.b;
                            } else {
                                f4 = 0.0f;
                            }
                        } else {
                            str12 = str12;
                            i5 = i6;
                            f4 = 0.0f;
                            z5 = false;
                        }
                        if ((j2 & j4) != 0) {
                            if (a0Var != null) {
                                observableInt = a0Var.x;
                            } else {
                                observableInt = null;
                            }
                            f2 = f4;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            j7 = j2 & j3;
                            i2 = i9;
                            if (j7 != 0) {
                                if (a0Var != null) {
                                    observableBoolean = a0Var.E;
                                } else {
                                    observableBoolean = null;
                                }
                                boolean z11 = z5;
                                R(14, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j7 != 0) {
                                    if (z6) {
                                        j9 = 41943040;
                                    } else {
                                        j9 = 20971520;
                                    }
                                    j8 = j2 | j9;
                                } else {
                                    j8 = j2;
                                }
                                if (z6) {
                                    i7 = 0;
                                } else {
                                    i7 = 4;
                                }
                                if (z6) {
                                    i8 = 4;
                                } else {
                                    i8 = 0;
                                }
                                i4 = i8;
                                i3 = i7;
                                z3 = z11;
                                j2 = j8;
                            } else {
                                z3 = z5;
                                i3 = 0;
                                i4 = 0;
                            }
                            z4 = zH;
                            str3 = str9;
                            str4 = str10;
                            str6 = str12;
                        } else {
                            f2 = f4;
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z12 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z12;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        str5 = str11;
                    }
                    str12 = null;
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableBoolean2 = a0Var.w;
                            observableFloat = a0Var.v;
                        } else {
                            observableFloat = null;
                            observableBoolean2 = null;
                        }
                        i5 = i6;
                        R(11, observableBoolean2);
                        R(12, observableFloat);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        } else {
                            f4 = 0.0f;
                        }
                    } else {
                        str12 = str12;
                        i5 = i6;
                        f4 = 0.0f;
                        z5 = false;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableInt = a0Var.x;
                        } else {
                            observableInt = null;
                        }
                        f2 = f4;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z13 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z13;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        f2 = f4;
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z14 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z14;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    j6 = 164352;
                }
                str8 = null;
                if ((j2 & 163856) == 0) {
                    str9 = null;
                } else {
                    if (a0Var != null) {
                        observableField4 = a0Var.z;
                    } else {
                        observableField4 = null;
                    }
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str9 = (String) observableField4.e();
                    } else {
                        str9 = null;
                    }
                }
                if ((j2 & 163872) == 0) {
                    i6 = 0;
                } else {
                    if (a0Var != null) {
                        observableInt2 = a0Var.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 163904) != 0) {
                    if (a0Var != null) {
                        observableField3 = a0Var.p;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        str13 = (String) observableField3.e();
                    } else {
                        str13 = null;
                    }
                    String str15 = str13;
                    string = this.A.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str15);
                    str2 = str15;
                } else {
                    str2 = null;
                    string = null;
                }
                if ((j2 & 164096) != 0) {
                    if (a0Var != null) {
                        mVarA = a0Var.a();
                    } else {
                        mVarA = null;
                    }
                    if (mVarA != null) {
                        observableArrayList = mVarA.f55930i;
                    } else {
                        observableArrayList = null;
                    }
                    T(8, observableArrayList);
                } else {
                    observableArrayList = null;
                }
                if ((j2 & 163968) != 0) {
                    if (a0Var != null) {
                        observableField2 = a0Var.y;
                    } else {
                        observableField2 = null;
                    }
                    str10 = string;
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str11 = (String) observableField2.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (a0Var != null) {
                            observableField = a0Var.A;
                        } else {
                            observableField = null;
                        }
                        str5 = str11;
                        R(9, observableField);
                        if (observableField != null) {
                            str12 = (String) observableField.e();
                        }
                        if ((j2 & j5) != 0) {
                            if (a0Var != null) {
                                observableBoolean2 = a0Var.w;
                                observableFloat = a0Var.v;
                            } else {
                                observableFloat = null;
                                observableBoolean2 = null;
                            }
                            i5 = i6;
                            R(11, observableBoolean2);
                            R(12, observableFloat);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            } else {
                                z5 = false;
                            }
                            if (observableFloat != null) {
                                f4 = observableFloat.b;
                            } else {
                                f4 = 0.0f;
                            }
                        } else {
                            str12 = str12;
                            i5 = i6;
                            f4 = 0.0f;
                            z5 = false;
                        }
                        if ((j2 & j4) != 0) {
                            if (a0Var != null) {
                                observableInt = a0Var.x;
                            } else {
                                observableInt = null;
                            }
                            f2 = f4;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            j7 = j2 & j3;
                            i2 = i9;
                            if (j7 != 0) {
                                if (a0Var != null) {
                                    observableBoolean = a0Var.E;
                                } else {
                                    observableBoolean = null;
                                }
                                boolean z15 = z5;
                                R(14, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j7 != 0) {
                                    if (z6) {
                                        j9 = 41943040;
                                    } else {
                                        j9 = 20971520;
                                    }
                                    j8 = j2 | j9;
                                } else {
                                    j8 = j2;
                                }
                                if (z6) {
                                    i7 = 0;
                                } else {
                                    i7 = 4;
                                }
                                if (z6) {
                                    i8 = 4;
                                } else {
                                    i8 = 0;
                                }
                                i4 = i8;
                                i3 = i7;
                                z3 = z15;
                                j2 = j8;
                            } else {
                                z3 = z5;
                                i3 = 0;
                                i4 = 0;
                            }
                            z4 = zH;
                            str3 = str9;
                            str4 = str10;
                            str6 = str12;
                        } else {
                            f2 = f4;
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z16 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z16;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        str5 = str11;
                    }
                    str12 = null;
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableBoolean2 = a0Var.w;
                            observableFloat = a0Var.v;
                        } else {
                            observableFloat = null;
                            observableBoolean2 = null;
                        }
                        i5 = i6;
                        R(11, observableBoolean2);
                        R(12, observableFloat);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        } else {
                            f4 = 0.0f;
                        }
                    } else {
                        str12 = str12;
                        i5 = i6;
                        f4 = 0.0f;
                        z5 = false;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableInt = a0Var.x;
                        } else {
                            observableInt = null;
                        }
                        f2 = f4;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z17 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z17;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        f2 = f4;
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z18 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z18;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    str10 = string;
                }
                str11 = null;
                if ((j2 & j6) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.A;
                    } else {
                        observableField = null;
                    }
                    str5 = str11;
                    R(9, observableField);
                    if (observableField != null) {
                        str12 = (String) observableField.e();
                    }
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableBoolean2 = a0Var.w;
                            observableFloat = a0Var.v;
                        } else {
                            observableFloat = null;
                            observableBoolean2 = null;
                        }
                        i5 = i6;
                        R(11, observableBoolean2);
                        R(12, observableFloat);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        } else {
                            f4 = 0.0f;
                        }
                    } else {
                        str12 = str12;
                        i5 = i6;
                        f4 = 0.0f;
                        z5 = false;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableInt = a0Var.x;
                        } else {
                            observableInt = null;
                        }
                        f2 = f4;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z19 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z19;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        f2 = f4;
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z110 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z110;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    str5 = str11;
                }
                str12 = null;
                if ((j2 & j5) != 0) {
                    if (a0Var != null) {
                        observableBoolean2 = a0Var.w;
                        observableFloat = a0Var.v;
                    } else {
                        observableFloat = null;
                        observableBoolean2 = null;
                    }
                    i5 = i6;
                    R(11, observableBoolean2);
                    R(12, observableFloat);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                    if (observableFloat != null) {
                        f4 = observableFloat.b;
                    } else {
                        f4 = 0.0f;
                    }
                } else {
                    str12 = str12;
                    i5 = i6;
                    f4 = 0.0f;
                    z5 = false;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableInt = a0Var.x;
                    } else {
                        observableInt = null;
                    }
                    f2 = f4;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z111 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z111;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    f2 = f4;
                }
                j7 = j2 & j3;
                i2 = i9;
                if (j7 != 0) {
                    if (a0Var != null) {
                        observableBoolean = a0Var.E;
                    } else {
                        observableBoolean = null;
                    }
                    boolean z112 = z5;
                    R(14, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j9 = 41943040;
                        } else {
                            j9 = 20971520;
                        }
                        j8 = j2 | j9;
                    } else {
                        j8 = j2;
                    }
                    if (z6) {
                        i7 = 0;
                    } else {
                        i7 = 4;
                    }
                    if (z6) {
                        i8 = 4;
                    } else {
                        i8 = 0;
                    }
                    i4 = i8;
                    i3 = i7;
                    z3 = z112;
                    j2 = j8;
                } else {
                    z3 = z5;
                    i3 = 0;
                    i4 = 0;
                }
                z4 = zH;
                str3 = str9;
                str4 = str10;
                str6 = str12;
            } else {
                j5 = 169984;
            }
            str7 = null;
            if ((j2 & 163848) != 0) {
                if (a0Var != null) {
                    observableField5 = a0Var.f55831m;
                } else {
                    observableField5 = null;
                }
                j6 = 164352;
                R(3, observableField5);
                if (observableField5 != null) {
                    str8 = (String) observableField5.e();
                }
                if ((j2 & 163856) == 0) {
                    str9 = null;
                } else {
                    if (a0Var != null) {
                        observableField4 = a0Var.z;
                    } else {
                        observableField4 = null;
                    }
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str9 = (String) observableField4.e();
                    } else {
                        str9 = null;
                    }
                }
                if ((j2 & 163872) == 0) {
                    i6 = 0;
                } else {
                    if (a0Var != null) {
                        observableInt2 = a0Var.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 163904) != 0) {
                    if (a0Var != null) {
                        observableField3 = a0Var.p;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        str13 = (String) observableField3.e();
                    } else {
                        str13 = null;
                    }
                    String str16 = str13;
                    string = this.A.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str16);
                    str2 = str16;
                } else {
                    str2 = null;
                    string = null;
                }
                if ((j2 & 164096) != 0) {
                    if (a0Var != null) {
                        mVarA = a0Var.a();
                    } else {
                        mVarA = null;
                    }
                    if (mVarA != null) {
                        observableArrayList = mVarA.f55930i;
                    } else {
                        observableArrayList = null;
                    }
                    T(8, observableArrayList);
                } else {
                    observableArrayList = null;
                }
                if ((j2 & 163968) != 0) {
                    if (a0Var != null) {
                        observableField2 = a0Var.y;
                    } else {
                        observableField2 = null;
                    }
                    str10 = string;
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str11 = (String) observableField2.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (a0Var != null) {
                            observableField = a0Var.A;
                        } else {
                            observableField = null;
                        }
                        str5 = str11;
                        R(9, observableField);
                        if (observableField != null) {
                            str12 = (String) observableField.e();
                        }
                        if ((j2 & j5) != 0) {
                            if (a0Var != null) {
                                observableBoolean2 = a0Var.w;
                                observableFloat = a0Var.v;
                            } else {
                                observableFloat = null;
                                observableBoolean2 = null;
                            }
                            i5 = i6;
                            R(11, observableBoolean2);
                            R(12, observableFloat);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            } else {
                                z5 = false;
                            }
                            if (observableFloat != null) {
                                f4 = observableFloat.b;
                            } else {
                                f4 = 0.0f;
                            }
                        } else {
                            str12 = str12;
                            i5 = i6;
                            f4 = 0.0f;
                            z5 = false;
                        }
                        if ((j2 & j4) != 0) {
                            if (a0Var != null) {
                                observableInt = a0Var.x;
                            } else {
                                observableInt = null;
                            }
                            f2 = f4;
                            R(13, observableInt);
                            if (observableInt != null) {
                            }
                            j7 = j2 & j3;
                            i2 = i9;
                            if (j7 != 0) {
                                if (a0Var != null) {
                                    observableBoolean = a0Var.E;
                                } else {
                                    observableBoolean = null;
                                }
                                boolean z113 = z5;
                                R(14, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j7 != 0) {
                                    if (z6) {
                                        j9 = 41943040;
                                    } else {
                                        j9 = 20971520;
                                    }
                                    j8 = j2 | j9;
                                } else {
                                    j8 = j2;
                                }
                                if (z6) {
                                    i7 = 0;
                                } else {
                                    i7 = 4;
                                }
                                if (z6) {
                                    i8 = 4;
                                } else {
                                    i8 = 0;
                                }
                                i4 = i8;
                                i3 = i7;
                                z3 = z113;
                                j2 = j8;
                            } else {
                                z3 = z5;
                                i3 = 0;
                                i4 = 0;
                            }
                            z4 = zH;
                            str3 = str9;
                            str4 = str10;
                            str6 = str12;
                        } else {
                            f2 = f4;
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z114 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z114;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        str5 = str11;
                    }
                    str12 = null;
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableBoolean2 = a0Var.w;
                            observableFloat = a0Var.v;
                        } else {
                            observableFloat = null;
                            observableBoolean2 = null;
                        }
                        i5 = i6;
                        R(11, observableBoolean2);
                        R(12, observableFloat);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        } else {
                            f4 = 0.0f;
                        }
                    } else {
                        str12 = str12;
                        i5 = i6;
                        f4 = 0.0f;
                        z5 = false;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableInt = a0Var.x;
                        } else {
                            observableInt = null;
                        }
                        f2 = f4;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z115 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z115;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        f2 = f4;
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z116 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z116;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    str10 = string;
                }
                str11 = null;
                if ((j2 & j6) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.A;
                    } else {
                        observableField = null;
                    }
                    str5 = str11;
                    R(9, observableField);
                    if (observableField != null) {
                        str12 = (String) observableField.e();
                    }
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableBoolean2 = a0Var.w;
                            observableFloat = a0Var.v;
                        } else {
                            observableFloat = null;
                            observableBoolean2 = null;
                        }
                        i5 = i6;
                        R(11, observableBoolean2);
                        R(12, observableFloat);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        } else {
                            f4 = 0.0f;
                        }
                    } else {
                        str12 = str12;
                        i5 = i6;
                        f4 = 0.0f;
                        z5 = false;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableInt = a0Var.x;
                        } else {
                            observableInt = null;
                        }
                        f2 = f4;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z117 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z117;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        f2 = f4;
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z118 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z118;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    str5 = str11;
                }
                str12 = null;
                if ((j2 & j5) != 0) {
                    if (a0Var != null) {
                        observableBoolean2 = a0Var.w;
                        observableFloat = a0Var.v;
                    } else {
                        observableFloat = null;
                        observableBoolean2 = null;
                    }
                    i5 = i6;
                    R(11, observableBoolean2);
                    R(12, observableFloat);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                    if (observableFloat != null) {
                        f4 = observableFloat.b;
                    } else {
                        f4 = 0.0f;
                    }
                } else {
                    str12 = str12;
                    i5 = i6;
                    f4 = 0.0f;
                    z5 = false;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableInt = a0Var.x;
                    } else {
                        observableInt = null;
                    }
                    f2 = f4;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z119 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z119;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    f2 = f4;
                }
                j7 = j2 & j3;
                i2 = i9;
                if (j7 != 0) {
                    if (a0Var != null) {
                        observableBoolean = a0Var.E;
                    } else {
                        observableBoolean = null;
                    }
                    boolean z1110 = z5;
                    R(14, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j9 = 41943040;
                        } else {
                            j9 = 20971520;
                        }
                        j8 = j2 | j9;
                    } else {
                        j8 = j2;
                    }
                    if (z6) {
                        i7 = 0;
                    } else {
                        i7 = 4;
                    }
                    if (z6) {
                        i8 = 4;
                    } else {
                        i8 = 0;
                    }
                    i4 = i8;
                    i3 = i7;
                    z3 = z1110;
                    j2 = j8;
                } else {
                    z3 = z5;
                    i3 = 0;
                    i4 = 0;
                }
                z4 = zH;
                str3 = str9;
                str4 = str10;
                str6 = str12;
            } else {
                j6 = 164352;
            }
            str8 = null;
            if ((j2 & 163856) == 0) {
                str9 = null;
            } else {
                if (a0Var != null) {
                    observableField4 = a0Var.z;
                } else {
                    observableField4 = null;
                }
                R(4, observableField4);
                if (observableField4 != null) {
                    str9 = (String) observableField4.e();
                } else {
                    str9 = null;
                }
            }
            if ((j2 & 163872) == 0) {
                i6 = 0;
            } else {
                if (a0Var != null) {
                    observableInt2 = a0Var.n;
                } else {
                    observableInt2 = null;
                }
                R(5, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 163904) != 0) {
                if (a0Var != null) {
                    observableField3 = a0Var.p;
                } else {
                    observableField3 = null;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    str13 = (String) observableField3.e();
                } else {
                    str13 = null;
                }
                String str17 = str13;
                string = this.A.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str17);
                str2 = str17;
            } else {
                str2 = null;
                string = null;
            }
            if ((j2 & 164096) != 0) {
                if (a0Var != null) {
                    mVarA = a0Var.a();
                } else {
                    mVarA = null;
                }
                if (mVarA != null) {
                    observableArrayList = mVarA.f55930i;
                } else {
                    observableArrayList = null;
                }
                T(8, observableArrayList);
            } else {
                observableArrayList = null;
            }
            if ((j2 & 163968) != 0) {
                if (a0Var != null) {
                    observableField2 = a0Var.y;
                } else {
                    observableField2 = null;
                }
                str10 = string;
                R(7, observableField2);
                if (observableField2 != null) {
                    str11 = (String) observableField2.e();
                }
                if ((j2 & j6) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.A;
                    } else {
                        observableField = null;
                    }
                    str5 = str11;
                    R(9, observableField);
                    if (observableField != null) {
                        str12 = (String) observableField.e();
                    }
                    if ((j2 & j5) != 0) {
                        if (a0Var != null) {
                            observableBoolean2 = a0Var.w;
                            observableFloat = a0Var.v;
                        } else {
                            observableFloat = null;
                            observableBoolean2 = null;
                        }
                        i5 = i6;
                        R(11, observableBoolean2);
                        R(12, observableFloat);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                        if (observableFloat != null) {
                            f4 = observableFloat.b;
                        } else {
                            f4 = 0.0f;
                        }
                    } else {
                        str12 = str12;
                        i5 = i6;
                        f4 = 0.0f;
                        z5 = false;
                    }
                    if ((j2 & j4) != 0) {
                        if (a0Var != null) {
                            observableInt = a0Var.x;
                        } else {
                            observableInt = null;
                        }
                        f2 = f4;
                        R(13, observableInt);
                        if (observableInt != null) {
                        }
                        j7 = j2 & j3;
                        i2 = i9;
                        if (j7 != 0) {
                            if (a0Var != null) {
                                observableBoolean = a0Var.E;
                            } else {
                                observableBoolean = null;
                            }
                            boolean z1111 = z5;
                            R(14, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j7 != 0) {
                                if (z6) {
                                    j9 = 41943040;
                                } else {
                                    j9 = 20971520;
                                }
                                j8 = j2 | j9;
                            } else {
                                j8 = j2;
                            }
                            if (z6) {
                                i7 = 0;
                            } else {
                                i7 = 4;
                            }
                            if (z6) {
                                i8 = 4;
                            } else {
                                i8 = 0;
                            }
                            i4 = i8;
                            i3 = i7;
                            z3 = z1111;
                            j2 = j8;
                        } else {
                            z3 = z5;
                            i3 = 0;
                            i4 = 0;
                        }
                        z4 = zH;
                        str3 = str9;
                        str4 = str10;
                        str6 = str12;
                    } else {
                        f2 = f4;
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z1112 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z1112;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    str5 = str11;
                }
                str12 = null;
                if ((j2 & j5) != 0) {
                    if (a0Var != null) {
                        observableBoolean2 = a0Var.w;
                        observableFloat = a0Var.v;
                    } else {
                        observableFloat = null;
                        observableBoolean2 = null;
                    }
                    i5 = i6;
                    R(11, observableBoolean2);
                    R(12, observableFloat);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                    if (observableFloat != null) {
                        f4 = observableFloat.b;
                    } else {
                        f4 = 0.0f;
                    }
                } else {
                    str12 = str12;
                    i5 = i6;
                    f4 = 0.0f;
                    z5 = false;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableInt = a0Var.x;
                    } else {
                        observableInt = null;
                    }
                    f2 = f4;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z1113 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z1113;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    f2 = f4;
                }
                j7 = j2 & j3;
                i2 = i9;
                if (j7 != 0) {
                    if (a0Var != null) {
                        observableBoolean = a0Var.E;
                    } else {
                        observableBoolean = null;
                    }
                    boolean z1114 = z5;
                    R(14, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j9 = 41943040;
                        } else {
                            j9 = 20971520;
                        }
                        j8 = j2 | j9;
                    } else {
                        j8 = j2;
                    }
                    if (z6) {
                        i7 = 0;
                    } else {
                        i7 = 4;
                    }
                    if (z6) {
                        i8 = 4;
                    } else {
                        i8 = 0;
                    }
                    i4 = i8;
                    i3 = i7;
                    z3 = z1114;
                    j2 = j8;
                } else {
                    z3 = z5;
                    i3 = 0;
                    i4 = 0;
                }
                z4 = zH;
                str3 = str9;
                str4 = str10;
                str6 = str12;
            } else {
                str10 = string;
            }
            str11 = null;
            if ((j2 & j6) != 0) {
                if (a0Var != null) {
                    observableField = a0Var.A;
                } else {
                    observableField = null;
                }
                str5 = str11;
                R(9, observableField);
                if (observableField != null) {
                    str12 = (String) observableField.e();
                }
                if ((j2 & j5) != 0) {
                    if (a0Var != null) {
                        observableBoolean2 = a0Var.w;
                        observableFloat = a0Var.v;
                    } else {
                        observableFloat = null;
                        observableBoolean2 = null;
                    }
                    i5 = i6;
                    R(11, observableBoolean2);
                    R(12, observableFloat);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                    if (observableFloat != null) {
                        f4 = observableFloat.b;
                    } else {
                        f4 = 0.0f;
                    }
                } else {
                    str12 = str12;
                    i5 = i6;
                    f4 = 0.0f;
                    z5 = false;
                }
                if ((j2 & j4) != 0) {
                    if (a0Var != null) {
                        observableInt = a0Var.x;
                    } else {
                        observableInt = null;
                    }
                    f2 = f4;
                    R(13, observableInt);
                    if (observableInt != null) {
                    }
                    j7 = j2 & j3;
                    i2 = i9;
                    if (j7 != 0) {
                        if (a0Var != null) {
                            observableBoolean = a0Var.E;
                        } else {
                            observableBoolean = null;
                        }
                        boolean z1115 = z5;
                        R(14, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j7 != 0) {
                            if (z6) {
                                j9 = 41943040;
                            } else {
                                j9 = 20971520;
                            }
                            j8 = j2 | j9;
                        } else {
                            j8 = j2;
                        }
                        if (z6) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                        if (z6) {
                            i8 = 4;
                        } else {
                            i8 = 0;
                        }
                        i4 = i8;
                        i3 = i7;
                        z3 = z1115;
                        j2 = j8;
                    } else {
                        z3 = z5;
                        i3 = 0;
                        i4 = 0;
                    }
                    z4 = zH;
                    str3 = str9;
                    str4 = str10;
                    str6 = str12;
                } else {
                    f2 = f4;
                }
                j7 = j2 & j3;
                i2 = i9;
                if (j7 != 0) {
                    if (a0Var != null) {
                        observableBoolean = a0Var.E;
                    } else {
                        observableBoolean = null;
                    }
                    boolean z1116 = z5;
                    R(14, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j9 = 41943040;
                        } else {
                            j9 = 20971520;
                        }
                        j8 = j2 | j9;
                    } else {
                        j8 = j2;
                    }
                    if (z6) {
                        i7 = 0;
                    } else {
                        i7 = 4;
                    }
                    if (z6) {
                        i8 = 4;
                    } else {
                        i8 = 0;
                    }
                    i4 = i8;
                    i3 = i7;
                    z3 = z1116;
                    j2 = j8;
                } else {
                    z3 = z5;
                    i3 = 0;
                    i4 = 0;
                }
                z4 = zH;
                str3 = str9;
                str4 = str10;
                str6 = str12;
            } else {
                str5 = str11;
            }
            str12 = null;
            if ((j2 & j5) != 0) {
                if (a0Var != null) {
                    observableBoolean2 = a0Var.w;
                    observableFloat = a0Var.v;
                } else {
                    observableFloat = null;
                    observableBoolean2 = null;
                }
                i5 = i6;
                R(11, observableBoolean2);
                R(12, observableFloat);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                } else {
                    z5 = false;
                }
                if (observableFloat != null) {
                    f4 = observableFloat.b;
                } else {
                    f4 = 0.0f;
                }
            } else {
                str12 = str12;
                i5 = i6;
                f4 = 0.0f;
                z5 = false;
            }
            if ((j2 & j4) != 0) {
                if (a0Var != null) {
                    observableInt = a0Var.x;
                } else {
                    observableInt = null;
                }
                f2 = f4;
                R(13, observableInt);
                if (observableInt != null) {
                }
                j7 = j2 & j3;
                i2 = i9;
                if (j7 != 0) {
                    if (a0Var != null) {
                        observableBoolean = a0Var.E;
                    } else {
                        observableBoolean = null;
                    }
                    boolean z1117 = z5;
                    R(14, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j7 != 0) {
                        if (z6) {
                            j9 = 41943040;
                        } else {
                            j9 = 20971520;
                        }
                        j8 = j2 | j9;
                    } else {
                        j8 = j2;
                    }
                    if (z6) {
                        i7 = 0;
                    } else {
                        i7 = 4;
                    }
                    if (z6) {
                        i8 = 4;
                    } else {
                        i8 = 0;
                    }
                    i4 = i8;
                    i3 = i7;
                    z3 = z1117;
                    j2 = j8;
                } else {
                    z3 = z5;
                    i3 = 0;
                    i4 = 0;
                }
                z4 = zH;
                str3 = str9;
                str4 = str10;
                str6 = str12;
            } else {
                f2 = f4;
            }
            j7 = j2 & j3;
            i2 = i9;
            if (j7 != 0) {
                if (a0Var != null) {
                    observableBoolean = a0Var.E;
                } else {
                    observableBoolean = null;
                }
                boolean z1118 = z5;
                R(14, observableBoolean);
                if (observableBoolean != null) {
                    z6 = observableBoolean.b;
                } else {
                    z6 = false;
                }
                if (j7 != 0) {
                    if (z6) {
                        j9 = 41943040;
                    } else {
                        j9 = 20971520;
                    }
                    j8 = j2 | j9;
                } else {
                    j8 = j2;
                }
                if (z6) {
                    i7 = 0;
                } else {
                    i7 = 4;
                }
                if (z6) {
                    i8 = 4;
                } else {
                    i8 = 0;
                }
                i4 = i8;
                i3 = i7;
                z3 = z1118;
                j2 = j8;
            } else {
                z3 = z5;
                i3 = 0;
                i4 = 0;
            }
            z4 = zH;
            str3 = str9;
            str4 = str10;
            str6 = str12;
        } else {
            j2 = j2;
            j3 = 180224;
            j4 = 172032;
            j5 = 169984;
            j6 = 164352;
            f2 = 0.0f;
            str = null;
            wVar = null;
            str2 = null;
            wVar2 = null;
            str3 = null;
            observableArrayList = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            z = false;
            i2 = 0;
            z2 = false;
            z3 = false;
            i3 = 0;
            z4 = false;
            i4 = 0;
            i5 = 0;
        }
        long j10 = j2 & 196608;
        if (j10 != 0) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j10 != 0) {
                j2 |= zG ? 2621440L : 1310720L;
            }
            ImageView imageView = this.y;
            float dimension2 = zG ? imageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_14dp) : imageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            LinearLayout linearLayout = this.x;
            dimension = zG ? linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_14dp) : linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            f3 = dimension2;
        } else {
            str2 = str2;
            dimension = 0.0f;
            f3 = 0.0f;
        }
        long j11 = j2 & 164096;
        String str18 = str4;
        HashMap map = j11 != 0 ? (HashMap) in.swiggy.android.menu.viewprovider.a.f56035a.getF87262a() : null;
        if ((j2 & 163840) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            com.facebook.appevents.c.z0(this.y, z2);
            com.facebook.appevents.c.o0(this.y, wVar2);
            com.facebook.appevents.c.z0(this.J, z2);
            this.B.Z(a0Var);
            com.facebook.appevents.c.z0(this.C, z);
            this.E.Z(a0Var);
            ConstraintLayout constraintLayout = this.F;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            constraintLayout.getClass();
            wVar.getClass();
            if (z4) {
                constraintLayout.setOnClickListener(new in.swiggy.android.dogallery.ui.a(wVar, 16));
            }
            com.facebook.appevents.c.z0(this.G.f10142e, z2);
            this.G.a0(a0Var);
        }
        if ((j2 & 196608) != 0) {
            kotlin.jvm.internal.m.j0(this.x, dimension);
            in.swiggy.android.network.interceptors.v.F(this.y, f3);
            this.G.Z(bool);
        }
        if (j11 != 0) {
            in.swiggy.android.menu.adapter.h.a(this.x, map, observableArrayList);
        }
        if ((j2 & 163856) != 0 && androidx.databinding.z.p >= 4) {
            this.y.setContentDescription(str3);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.i0(this.y, i2);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.d(this.y, f2, z3);
        }
        if ((j2 & 163968) != 0) {
            String str19 = str5;
            com.facebook.appevents.c.W(this.y, str19, null, null, null, null);
            com.facebook.appevents.c.W(this.F, str19, null, null, null, null);
        }
        if ((j2 & 163844) != 0) {
            com.bumptech.glide.d.y0(this.z, str7);
        }
        if ((j2 & 163904) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.A.setContentDescription(str18);
            }
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.B.f10142e, i4);
            kotlin.jvm.internal.m.d(this.E.f10142e, i3);
        }
        if ((j2 & 163872) != 0) {
            kotlin.jvm.internal.m.j0(this.D, i5);
        }
        if ((j2 & 163848) != 0) {
            com.bumptech.glide.d.y0(this.D, str8);
        }
        if ((j2 & j6) != 0 && androidx.databinding.z.p >= 4) {
            this.F.setContentDescription(str6);
        }
        this.G.h();
        this.E.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.G.p() || this.E.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 131072L;
        }
        this.G.t();
        this.E.t();
        this.B.t();
        C();
    }
}
