package in.swiggy.android.menu.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menu.header.o0;
import in.swiggy.android.menu.header.q0;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import java.util.HashMap;
import kotlin.Lazy;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends androidx.databinding.z {
    public static final androidx.work.impl.model.z J;
    public final b A;
    public final DlsTextView B;
    public final HorizontalMenuItemRating C;
    public final q D;
    public final DlsTextView E;
    public final u F;
    public final k0 G;
    public in.swiggy.android.menu.header.h0 H;
    public long I;
    public final LinearLayout w;
    public final ConstraintLayout x;
    public final p y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        J = zVar;
        zVar.Q(0, new String[]{"group_order_menu_layout", "menu_header_orderability_info_layout", "menu_header_closing_time_layout", "menu_header_food_delivery_info_layout", "restaurant_swiggy_one_v4"}, new int[]{6, 7, 8, 9, 10}, new int[]{in.swiggy.android.menu.f.group_order_menu_layout, in.swiggy.android.menu.f.menu_header_orderability_info_layout, in.swiggy.android.menu.f.menu_header_closing_time_layout, in.swiggy.android.menu.f.menu_header_food_delivery_info_layout, in.swiggy.android.menu.f.restaurant_swiggy_one_v4});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(16, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, J, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        p pVar = (p) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        b bVar = (b) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) objArrX[1];
        q qVar = (q) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        u uVar = (u) objArrX[7];
        k0 k0Var = (k0) objArrX[10];
        this.w = linearLayout;
        this.x = constraintLayout;
        this.y = pVar;
        this.z = dlsTextView;
        this.A = bVar;
        this.B = dlsTextView2;
        this.C = horizontalMenuItemRating;
        this.D = qVar;
        this.E = dlsTextView3;
        this.F = uVar;
        this.G = k0Var;
        this.I = -1L;
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        if (pVar != null) {
            pVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        dlsTextView2.setTag(null);
        horizontalMenuItemRating.setTag(null);
        if (qVar != null) {
            qVar.f10148k = this;
        }
        dlsTextView3.setTag(null);
        if (uVar != null) {
            uVar.f10148k = this;
        }
        if (k0Var != null) {
            k0Var.f10148k = this;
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32768;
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
        this.A.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (226 != i2) {
                return false;
            }
            return true;
        }
        this.H = (in.swiggy.android.menu.header.h0) obj;
        synchronized (this) {
            this.I |= 65536;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:102:0x0188  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0191  */
    /* JADX WARN: Code duplicated, block: B:108:0x0196  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:131:0x0205  */
    /* JADX WARN: Code duplicated, block: B:132:0x0208  */
    /* JADX WARN: Code duplicated, block: B:134:0x020c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0211  */
    /* JADX WARN: Code duplicated, block: B:138:0x0216 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0218  */
    /* JADX WARN: Code duplicated, block: B:142:0x023c  */
    /* JADX WARN: Code duplicated, block: B:143:0x023f  */
    /* JADX WARN: Code duplicated, block: B:171:0x02e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:177:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:178:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:181:0x0301  */
    /* JADX WARN: Code duplicated, block: B:182:0x030e  */
    /* JADX WARN: Code duplicated, block: B:184:0x031d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0326  */
    /* JADX WARN: Code duplicated, block: B:190:0x0331  */
    /* JADX WARN: Code duplicated, block: B:193:0x033f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0350  */
    /* JADX WARN: Code duplicated, block: B:199:0x035c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0367  */
    /* JADX WARN: Code duplicated, block: B:205:0x0372  */
    /* JADX WARN: Code duplicated, block: B:207:0x0377  */
    /* JADX WARN: Code duplicated, block: B:211:0x0387  */
    /* JADX WARN: Code duplicated, block: B:214:0x0397  */
    /* JADX WARN: Code duplicated, block: B:217:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:220:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:223:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0109  */
    /* JADX WARN: Code duplicated, block: B:64:0x0113  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:68:0x0127  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    /* JADX WARN: Code duplicated, block: B:72:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x013e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0141  */
    /* JADX WARN: Code duplicated, block: B:80:0x0148  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x015e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c  */
    /* JADX WARN: Code duplicated, block: B:92:0x016f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x017a  */
    /* JADX WARN: Code duplicated, block: B:98:0x017d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        in.swiggy.android.menu.header.v vVar;
        in.swiggy.android.menu.header.t tVar;
        o0 o0Var;
        in.swiggy.android.menu.header.f0 f0Var;
        String str;
        q0 q0Var;
        String str2;
        String str3;
        in.swiggy.dls.componentkit.menuitem.z zVar;
        ObservableArrayList observableArrayList;
        ObservableField observableField;
        String str4;
        in.swiggy.android.menu.header.j jVar;
        boolean z;
        int iF;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        o0 o0Var2;
        in.swiggy.android.menu.header.j jVar2;
        boolean z6;
        long j8;
        float dimension;
        long j9;
        LinearLayout linearLayout;
        long j10;
        String string;
        in.swiggy.dls.componentkit.menuitem.z zVar2;
        boolean z7;
        in.swiggy.android.menu.header.t tVar2;
        long j11;
        o0 o0VarW3;
        String str5;
        boolean zIsEmpty;
        Lazy lazy;
        ObservableField observableField2;
        Integer num;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.menu.header.h0 h0Var = this.H;
        if ((351919 & j2) != 0) {
            if ((j2 & 332417) != 0) {
                in.swiggy.android.menu.header.a0 a0VarV3 = h0Var != null ? h0Var.V3() : null;
                if ((j2 & 327681) != 0) {
                    j4 = 524288;
                    ObservableField observableField3 = a0VarV3 != null ? a0VarV3.p : null;
                    R(0, observableField3);
                    str2 = observableField3 != null ? (String) observableField3.e() : null;
                    j5 = 344064;
                    string = this.z.getResources().getString(in.swiggy.android.menu.h.serves_content_description, str2);
                } else {
                    j4 = 524288;
                    j5 = 344064;
                    string = null;
                    str2 = null;
                }
                if ((j2 & 327680) == 0 || a0VarV3 == null) {
                    str3 = null;
                    zVar2 = null;
                } else {
                    str3 = a0VarV3.I;
                    zVar2 = (in.swiggy.dls.componentkit.menuitem.z) a0VarV3.Y.getF87262a();
                }
                if ((j2 & 328192) != 0) {
                    in.swiggy.android.menu.header.m mVarA = a0VarV3 != null ? a0VarV3.a() : null;
                    observableArrayList = mVarA != null ? mVarA.f55930i : null;
                    j6 = 327712;
                    T(9, observableArrayList);
                } else {
                    j6 = 327712;
                    observableArrayList = null;
                }
                if ((j2 & 327808) == 0) {
                    str4 = null;
                } else {
                    ObservableField observableField4 = a0VarV3 != null ? a0VarV3.f55831m : null;
                    R(7, observableField4);
                    if (observableField4 != null) {
                        str4 = (String) observableField4.e();
                    } else {
                        str4 = null;
                    }
                }
                if ((j2 & 331776) != 0) {
                    ObservableInt observableInt = a0VarV3 != null ? a0VarV3.n : null;
                    R(12, observableInt);
                    i2 = observableInt != null ? observableInt.b : 0;
                }
                if ((j2 & 329730) != 0) {
                    if (h0Var != null) {
                        observableBoolean3 = h0Var.X;
                        j7 = 327688;
                        observableBoolean4 = h0Var.A0;
                        f0Var = h0Var.H2;
                    } else {
                        j7 = 327688;
                        observableBoolean3 = null;
                        observableBoolean4 = null;
                        f0Var = null;
                    }
                    R(1, observableBoolean3);
                    R(11, observableBoolean4);
                    if (observableBoolean3 != null) {
                        z3 = observableBoolean3.b;
                    } else {
                        z3 = false;
                    }
                    z = observableBoolean4 != null ? observableBoolean4.b : false;
                    if ((j2 & 327684) != 0) {
                        if (h0Var != null) {
                            observableField = h0Var.a2;
                        } else {
                            observableField = null;
                        }
                        R(2, observableField);
                        if (observableField != null) {
                            jVar = (in.swiggy.android.menu.header.j) observableField.e();
                        } else {
                            jVar = null;
                        }
                    } else {
                        observableField = null;
                        jVar = null;
                    }
                    if ((j2 & j7) != 0) {
                        if (h0Var != null) {
                            observableBoolean2 = h0Var.A1;
                        } else {
                            observableBoolean2 = null;
                        }
                        j3 = j2;
                        R(3, observableBoolean2);
                        boolean z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if ((j3 & j6) == 0) {
                            z7 = false;
                        } else {
                            if (h0Var != null) {
                                observableBoolean = h0Var.K;
                            } else {
                                observableBoolean = null;
                            }
                            R(5, observableBoolean);
                            if (observableBoolean != null) {
                                z7 = observableBoolean.b;
                            } else {
                                z7 = false;
                            }
                        }
                        if ((j3 & j5) != 0) {
                            if (h0Var != null) {
                                observableField2 = h0Var.J;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                                num = (Integer) observableField2.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j3 & 327680) != 0) {
                            if (h0Var != null) {
                                vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                                q0Var = (q0) h0Var.D2.getF87262a();
                                lazy = h0Var.A2;
                            } else {
                                lazy = null;
                                vVar = null;
                                q0Var = null;
                            }
                            if (lazy != null) {
                                tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                            } else {
                                tVar2 = null;
                            }
                        } else {
                            iF = iF;
                            tVar2 = null;
                            vVar = null;
                            q0Var = null;
                        }
                        j11 = j3 & 328708;
                        if (j11 != 0) {
                            if (h0Var != null) {
                                o0VarW3 = h0Var.W3();
                            } else {
                                o0VarW3 = null;
                            }
                            if (o0VarW3 != null) {
                                str5 = o0VarW3.f55962h;
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z5 = !zIsEmpty;
                            if (j11 != 0) {
                                if (zIsEmpty) {
                                    j3 |= j4;
                                } else {
                                    j3 |= FileUtils.ONE_MB;
                                }
                            }
                            zVar = zVar2;
                            tVar = tVar2;
                            o0Var = o0VarW3;
                        } else {
                            zVar = zVar2;
                            tVar = tVar2;
                            z5 = false;
                            o0Var = null;
                        }
                        str = string;
                        z2 = z8;
                        z4 = z7;
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j6) == 0) {
                        z7 = false;
                    } else {
                        if (h0Var != null) {
                            observableBoolean = h0Var.K;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j3 & j5) != 0) {
                        if (h0Var != null) {
                            observableField2 = h0Var.J;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j3 & 327680) != 0) {
                        if (h0Var != null) {
                            vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                            q0Var = (q0) h0Var.D2.getF87262a();
                            lazy = h0Var.A2;
                        } else {
                            lazy = null;
                            vVar = null;
                            q0Var = null;
                        }
                        if (lazy != null) {
                            tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                        } else {
                            tVar2 = null;
                        }
                    } else {
                        iF = iF;
                        tVar2 = null;
                        vVar = null;
                        q0Var = null;
                    }
                    j11 = j3 & 328708;
                    if (j11 != 0) {
                        if (h0Var != null) {
                            o0VarW3 = h0Var.W3();
                        } else {
                            o0VarW3 = null;
                        }
                        if (o0VarW3 != null) {
                            str5 = o0VarW3.f55962h;
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z5 = !zIsEmpty;
                        if (j11 != 0) {
                            if (zIsEmpty) {
                                j3 |= FileUtils.ONE_MB;
                            } else {
                                j3 |= j4;
                            }
                        }
                        zVar = zVar2;
                        tVar = tVar2;
                        o0Var = o0VarW3;
                    } else {
                        zVar = zVar2;
                        tVar = tVar2;
                        z5 = false;
                        o0Var = null;
                    }
                    str = string;
                    z2 = z8;
                    z4 = z7;
                } else {
                    j7 = 327688;
                    f0Var = null;
                    z3 = false;
                }
                if ((j2 & 327684) != 0) {
                    if (h0Var != null) {
                        observableField = h0Var.a2;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        jVar = (in.swiggy.android.menu.header.j) observableField.e();
                    } else {
                        jVar = null;
                    }
                } else {
                    observableField = null;
                    jVar = null;
                }
                if ((j2 & j7) != 0) {
                    if (h0Var != null) {
                        observableBoolean2 = h0Var.A1;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j6) == 0) {
                        z7 = false;
                    } else {
                        if (h0Var != null) {
                            observableBoolean = h0Var.K;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j3 & j5) != 0) {
                        if (h0Var != null) {
                            observableField2 = h0Var.J;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j3 & 327680) != 0) {
                        if (h0Var != null) {
                            vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                            q0Var = (q0) h0Var.D2.getF87262a();
                            lazy = h0Var.A2;
                        } else {
                            lazy = null;
                            vVar = null;
                            q0Var = null;
                        }
                        if (lazy != null) {
                            tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                        } else {
                            tVar2 = null;
                        }
                    } else {
                        iF = iF;
                        tVar2 = null;
                        vVar = null;
                        q0Var = null;
                    }
                    j11 = j3 & 328708;
                    if (j11 != 0) {
                        if (h0Var != null) {
                            o0VarW3 = h0Var.W3();
                        } else {
                            o0VarW3 = null;
                        }
                        if (o0VarW3 != null) {
                            str5 = o0VarW3.f55962h;
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z5 = !zIsEmpty;
                        if (j11 != 0) {
                            if (zIsEmpty) {
                                j3 |= FileUtils.ONE_MB;
                            } else {
                                j3 |= j4;
                            }
                        }
                        zVar = zVar2;
                        tVar = tVar2;
                        o0Var = o0VarW3;
                    } else {
                        zVar = zVar2;
                        tVar = tVar2;
                        z5 = false;
                        o0Var = null;
                    }
                    str = string;
                    z2 = z8;
                    z4 = z7;
                } else {
                    j3 = j2;
                }
                if ((j3 & j6) == 0) {
                    z7 = false;
                } else {
                    if (h0Var != null) {
                        observableBoolean = h0Var.K;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (h0Var != null) {
                        observableField2 = h0Var.J;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j3 & 327680) != 0) {
                    if (h0Var != null) {
                        vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                        q0Var = (q0) h0Var.D2.getF87262a();
                        lazy = h0Var.A2;
                    } else {
                        lazy = null;
                        vVar = null;
                        q0Var = null;
                    }
                    if (lazy != null) {
                        tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                    } else {
                        tVar2 = null;
                    }
                } else {
                    iF = iF;
                    tVar2 = null;
                    vVar = null;
                    q0Var = null;
                }
                j11 = j3 & 328708;
                if (j11 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    if (o0VarW3 != null) {
                        str5 = o0VarW3.f55962h;
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z5 = !zIsEmpty;
                    if (j11 != 0) {
                        if (zIsEmpty) {
                            j3 |= FileUtils.ONE_MB;
                        } else {
                            j3 |= j4;
                        }
                    }
                    zVar = zVar2;
                    tVar = tVar2;
                    o0Var = o0VarW3;
                } else {
                    zVar = zVar2;
                    tVar = tVar2;
                    z5 = false;
                    o0Var = null;
                }
                str = string;
                z2 = z8;
                z4 = z7;
            } else {
                j4 = 524288;
                j5 = 344064;
                j6 = 327712;
                string = null;
                str2 = null;
                str3 = null;
                zVar2 = null;
                observableArrayList = null;
                str4 = null;
            }
            if ((j2 & 329730) != 0) {
                if (h0Var != null) {
                    observableBoolean3 = h0Var.X;
                    j7 = 327688;
                    observableBoolean4 = h0Var.A0;
                    f0Var = h0Var.H2;
                } else {
                    j7 = 327688;
                    observableBoolean3 = null;
                    observableBoolean4 = null;
                    f0Var = null;
                }
                R(1, observableBoolean3);
                R(11, observableBoolean4);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                } else {
                    z3 = false;
                }
                if (observableBoolean4 != null) {
                }
                if ((j2 & 327684) != 0) {
                    if (h0Var != null) {
                        observableField = h0Var.a2;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        jVar = (in.swiggy.android.menu.header.j) observableField.e();
                    } else {
                        jVar = null;
                    }
                } else {
                    observableField = null;
                    jVar = null;
                }
                if ((j2 & j7) != 0) {
                    if (h0Var != null) {
                        observableBoolean2 = h0Var.A1;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j6) == 0) {
                        z7 = false;
                    } else {
                        if (h0Var != null) {
                            observableBoolean = h0Var.K;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j3 & j5) != 0) {
                        if (h0Var != null) {
                            observableField2 = h0Var.J;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j3 & 327680) != 0) {
                        if (h0Var != null) {
                            vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                            q0Var = (q0) h0Var.D2.getF87262a();
                            lazy = h0Var.A2;
                        } else {
                            lazy = null;
                            vVar = null;
                            q0Var = null;
                        }
                        if (lazy != null) {
                            tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                        } else {
                            tVar2 = null;
                        }
                    } else {
                        iF = iF;
                        tVar2 = null;
                        vVar = null;
                        q0Var = null;
                    }
                    j11 = j3 & 328708;
                    if (j11 != 0) {
                        if (h0Var != null) {
                            o0VarW3 = h0Var.W3();
                        } else {
                            o0VarW3 = null;
                        }
                        if (o0VarW3 != null) {
                            str5 = o0VarW3.f55962h;
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z5 = !zIsEmpty;
                        if (j11 != 0) {
                            if (zIsEmpty) {
                                j3 |= FileUtils.ONE_MB;
                            } else {
                                j3 |= j4;
                            }
                        }
                        zVar = zVar2;
                        tVar = tVar2;
                        o0Var = o0VarW3;
                    } else {
                        zVar = zVar2;
                        tVar = tVar2;
                        z5 = false;
                        o0Var = null;
                    }
                    str = string;
                    z2 = z8;
                    z4 = z7;
                } else {
                    j3 = j2;
                }
                if ((j3 & j6) == 0) {
                    z7 = false;
                } else {
                    if (h0Var != null) {
                        observableBoolean = h0Var.K;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (h0Var != null) {
                        observableField2 = h0Var.J;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j3 & 327680) != 0) {
                    if (h0Var != null) {
                        vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                        q0Var = (q0) h0Var.D2.getF87262a();
                        lazy = h0Var.A2;
                    } else {
                        lazy = null;
                        vVar = null;
                        q0Var = null;
                    }
                    if (lazy != null) {
                        tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                    } else {
                        tVar2 = null;
                    }
                } else {
                    iF = iF;
                    tVar2 = null;
                    vVar = null;
                    q0Var = null;
                }
                j11 = j3 & 328708;
                if (j11 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    if (o0VarW3 != null) {
                        str5 = o0VarW3.f55962h;
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z5 = !zIsEmpty;
                    if (j11 != 0) {
                        if (zIsEmpty) {
                            j3 |= FileUtils.ONE_MB;
                        } else {
                            j3 |= j4;
                        }
                    }
                    zVar = zVar2;
                    tVar = tVar2;
                    o0Var = o0VarW3;
                } else {
                    zVar = zVar2;
                    tVar = tVar2;
                    z5 = false;
                    o0Var = null;
                }
                str = string;
                z2 = z8;
                z4 = z7;
            } else {
                j7 = 327688;
                f0Var = null;
                z3 = false;
            }
            if ((j2 & 327684) != 0) {
                if (h0Var != null) {
                    observableField = h0Var.a2;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    jVar = (in.swiggy.android.menu.header.j) observableField.e();
                } else {
                    jVar = null;
                }
            } else {
                observableField = null;
                jVar = null;
            }
            if ((j2 & j7) != 0) {
                if (h0Var != null) {
                    observableBoolean2 = h0Var.A1;
                } else {
                    observableBoolean2 = null;
                }
                j3 = j2;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j3 & j6) == 0) {
                    z7 = false;
                } else {
                    if (h0Var != null) {
                        observableBoolean = h0Var.K;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (h0Var != null) {
                        observableField2 = h0Var.J;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j3 & 327680) != 0) {
                    if (h0Var != null) {
                        vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                        q0Var = (q0) h0Var.D2.getF87262a();
                        lazy = h0Var.A2;
                    } else {
                        lazy = null;
                        vVar = null;
                        q0Var = null;
                    }
                    if (lazy != null) {
                        tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                    } else {
                        tVar2 = null;
                    }
                } else {
                    iF = iF;
                    tVar2 = null;
                    vVar = null;
                    q0Var = null;
                }
                j11 = j3 & 328708;
                if (j11 != 0) {
                    if (h0Var != null) {
                        o0VarW3 = h0Var.W3();
                    } else {
                        o0VarW3 = null;
                    }
                    if (o0VarW3 != null) {
                        str5 = o0VarW3.f55962h;
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z5 = !zIsEmpty;
                    if (j11 != 0) {
                        if (zIsEmpty) {
                            j3 |= FileUtils.ONE_MB;
                        } else {
                            j3 |= j4;
                        }
                    }
                    zVar = zVar2;
                    tVar = tVar2;
                    o0Var = o0VarW3;
                } else {
                    zVar = zVar2;
                    tVar = tVar2;
                    z5 = false;
                    o0Var = null;
                }
                str = string;
                z2 = z8;
                z4 = z7;
            } else {
                j3 = j2;
            }
            if ((j3 & j6) == 0) {
                z7 = false;
            } else {
                if (h0Var != null) {
                    observableBoolean = h0Var.K;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                } else {
                    z7 = false;
                }
            }
            if ((j3 & j5) != 0) {
                if (h0Var != null) {
                    observableField2 = h0Var.J;
                } else {
                    observableField2 = null;
                }
                R(14, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j3 & 327680) != 0) {
                if (h0Var != null) {
                    vVar = (in.swiggy.android.menu.header.v) h0Var.v2.getF87262a();
                    q0Var = (q0) h0Var.D2.getF87262a();
                    lazy = h0Var.A2;
                } else {
                    lazy = null;
                    vVar = null;
                    q0Var = null;
                }
                if (lazy != null) {
                    tVar2 = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                } else {
                    tVar2 = null;
                }
            } else {
                iF = iF;
                tVar2 = null;
                vVar = null;
                q0Var = null;
            }
            j11 = j3 & 328708;
            if (j11 != 0) {
                if (h0Var != null) {
                    o0VarW3 = h0Var.W3();
                } else {
                    o0VarW3 = null;
                }
                if (o0VarW3 != null) {
                    str5 = o0VarW3.f55962h;
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    zIsEmpty = str5.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z5 = !zIsEmpty;
                if (j11 != 0) {
                    if (zIsEmpty) {
                        j3 |= FileUtils.ONE_MB;
                    } else {
                        j3 |= j4;
                    }
                }
                zVar = zVar2;
                tVar = tVar2;
                o0Var = o0VarW3;
            } else {
                zVar = zVar2;
                tVar = tVar2;
                z5 = false;
                o0Var = null;
            }
            str = string;
            z2 = z8;
            z4 = z7;
        } else {
            j3 = j2;
            j4 = 524288;
            j5 = 344064;
            j6 = 327712;
            j7 = 327688;
            vVar = null;
            tVar = null;
            o0Var = null;
            f0Var = null;
            str = null;
            q0Var = null;
            str2 = null;
            str3 = null;
            zVar = null;
            observableArrayList = null;
            observableField = null;
            str4 = null;
            jVar = null;
            z = false;
            iF = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            i2 = 0;
            z5 = false;
        }
        HashMap map = (j3 & 328192) != 0 ? (HashMap) in.swiggy.android.menu.viewprovider.a.f56035a.getF87262a() : null;
        if ((j3 & j4) != 0) {
            ObservableField observableField5 = h0Var != null ? h0Var.a2 : observableField;
            o0Var2 = o0Var;
            R(2, observableField5);
            if (observableField5 != null) {
                jVar = (in.swiggy.android.menu.header.j) observableField5.e();
            }
            in.swiggy.android.menu.header.j jVar3 = jVar;
            ObservableBoolean observableBoolean5 = jVar3 != null ? jVar3.G : null;
            R(10, observableBoolean5);
            if (observableBoolean5 != null) {
                z6 = observableBoolean5.b;
                jVar2 = jVar3;
            } else {
                jVar2 = jVar3;
            }
            j8 = j3 & 328708;
            if (j8 != 0) {
                if (z5) {
                    z6 = true;
                }
                if (j8 != 0) {
                    if (z6) {
                        j10 = 4194304;
                    } else {
                        j10 = 2097152;
                    }
                    j9 = j3 | j10;
                } else {
                    j9 = j3;
                }
                linearLayout = this.w;
                if (z6) {
                    dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                } else {
                    dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                }
                j3 = j9;
            } else {
                tVar = tVar;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j3 & 328708) != 0) {
                kotlin.jvm.internal.m.j0(this.w, dimension);
            }
            if ((j3 & 328192) != 0) {
                in.swiggy.android.menu.adapter.h.a(this.w, map, observableArrayList);
            }
            if ((j3 & 262144) != 0) {
                com.facebook.appevents.c.R(this.x);
                this.D.Z(true);
            }
            if ((j3 & j5) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, iF);
            }
            if ((j3 & 329730) != 0) {
                in.swiggy.android.menu.adapter.h.b(this.x, f0Var, z3, z);
            }
            if ((j3 & 327684) != 0) {
                this.y.Z(jVar2);
            }
            if ((j3 & 327681) != 0) {
                if (androidx.databinding.z.p >= 4) {
                    this.z.setContentDescription(str);
                }
                com.bumptech.glide.d.y0(this.z, str2);
            }
            if ((j3 & j7) != 0) {
                com.facebook.appevents.c.z0(this.z, z2);
                this.D.a0(z2);
            }
            if ((j3 & 327680) != 0) {
                this.A.Z(vVar);
                com.bumptech.glide.d.y0(this.B, str3);
                this.C.setDataModel(zVar);
                in.swiggy.android.menu.header.t tVar3 = tVar;
                this.D.c0(tVar3);
                this.F.a0(o0Var2);
                this.F.Z(tVar3);
                this.G.Z(q0Var);
            }
            if ((j3 & 331776) != 0) {
                kotlin.jvm.internal.m.j0(this.E, i2);
            }
            if ((j3 & 327808) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if ((j3 & j6) != 0) {
                com.facebook.appevents.c.z0(this.G.f10142e, z4);
            }
            this.A.h();
            this.F.h();
            this.y.h();
            this.D.h();
            this.G.h();
        }
        o0Var2 = o0Var;
        jVar2 = jVar;
        z6 = false;
        j8 = j3 & 328708;
        if (j8 != 0) {
            if (z5) {
                z6 = true;
            }
            if (j8 != 0) {
                if (z6) {
                    j10 = 4194304;
                } else {
                    j10 = 2097152;
                }
                j9 = j3 | j10;
            } else {
                j9 = j3;
            }
            linearLayout = this.w;
            if (z6) {
                dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_14dp);
            } else {
                dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            }
            j3 = j9;
        } else {
            tVar = tVar;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j3 & 328708) != 0) {
            kotlin.jvm.internal.m.j0(this.w, dimension);
        }
        if ((j3 & 328192) != 0) {
            in.swiggy.android.menu.adapter.h.a(this.w, map, observableArrayList);
        }
        if ((j3 & 262144) != 0) {
            com.facebook.appevents.c.R(this.x);
            this.D.Z(true);
        }
        if ((j3 & j5) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.x, iF);
        }
        if ((j3 & 329730) != 0) {
            in.swiggy.android.menu.adapter.h.b(this.x, f0Var, z3, z);
        }
        if ((j3 & 327684) != 0) {
            this.y.Z(jVar2);
        }
        if ((j3 & 327681) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str);
            }
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j3 & j7) != 0) {
            com.facebook.appevents.c.z0(this.z, z2);
            this.D.a0(z2);
        }
        if ((j3 & 327680) != 0) {
            this.A.Z(vVar);
            com.bumptech.glide.d.y0(this.B, str3);
            this.C.setDataModel(zVar);
            in.swiggy.android.menu.header.t tVar4 = tVar;
            this.D.c0(tVar4);
            this.F.a0(o0Var2);
            this.F.Z(tVar4);
            this.G.Z(q0Var);
        }
        if ((j3 & 331776) != 0) {
            kotlin.jvm.internal.m.j0(this.E, i2);
        }
        if ((j3 & 327808) != 0) {
            com.bumptech.glide.d.y0(this.E, str4);
        }
        if ((j3 & j6) != 0) {
            com.facebook.appevents.c.z0(this.G.f10142e, z4);
        }
        this.A.h();
        this.F.h();
        this.y.h();
        this.D.h();
        this.G.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.A.p() || this.F.p() || this.y.p() || this.D.p() || this.G.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 262144L;
        }
        this.A.t();
        this.F.t();
        this.y.t();
        this.D.t();
        this.G.t();
        C();
    }
}
