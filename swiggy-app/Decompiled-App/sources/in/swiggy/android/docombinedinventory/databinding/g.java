package in.swiggy.android.docombinedinventory.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dash.tracking.m;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l;
import in.swiggy.android.mndutils.k;
import in.swiggy.android.view.DineoutToolbar;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.DineoutProceedWidget;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final DineoutToolbar A;
    public final View B;
    public final ShimmerFrameLayout C;
    public final View D;
    public final ConstraintLayout E;
    public final DineoutProceedWidget F;
    public final androidx.compose.runtime.internal.b G;
    public in.swiggy.android.docombinedinventory.viewmodels.a H;
    public final View I;
    public b J;
    public long K;
    public final c w;
    public final SwiggyCommonRecyclerView x;
    public final d y;
    public final in.swiggy.android.mndutils.databinding.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        L = zVar;
        zVar.Q(0, new String[]{"combined_inventory_error_layout", "dineout_no_internet_error_layout"}, new int[]{7, 8}, new int[]{in.swiggy.android.docombinedinventory.c.combined_inventory_error_layout, k.dineout_no_internet_error_layout});
        zVar.Q(4, new String[]{"combined_inventory_shimmer_v2"}, new int[]{9}, new int[]{in.swiggy.android.docombinedinventory.c.combined_inventory_shimmer_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.docombinedinventory.b.dotted_line, 10);
        sparseIntArray.put(j.snackStub, 11);
    }

    public g(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 12, L, M);
        c cVar = (c) objArrX[7];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        d dVar = (d) objArrX[9];
        in.swiggy.android.mndutils.databinding.b bVar = (in.swiggy.android.mndutils.databinding.b) objArrX[8];
        DineoutToolbar dineoutToolbar = (DineoutToolbar) objArrX[2];
        View view2 = (View) objArrX[10];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[4];
        View view3 = (View) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DineoutProceedWidget dineoutProceedWidget = (DineoutProceedWidget) objArrX[5];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        super(15, view, gVar);
        this.w = cVar;
        this.x = swiggyCommonRecyclerView;
        this.y = dVar;
        this.z = bVar;
        this.A = dineoutToolbar;
        this.B = view2;
        this.C = shimmerFrameLayout;
        this.D = view3;
        this.E = constraintLayout;
        this.F = dineoutProceedWidget;
        this.G = bVar2;
        this.K = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        if (bVar != null) {
            bVar.f10148k = this;
        }
        dineoutToolbar.setTag(null);
        shimmerFrameLayout.setTag(null);
        View view4 = (View) objArrX[1];
        this.I = view4;
        view4.setTag(null);
        view3.setTag(null);
        constraintLayout.setTag(null);
        dineoutProceedWidget.setTag(null);
        bVar2.f6555e = this;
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
        this.w.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.H = (in.swiggy.android.docombinedinventory.viewmodels.a) obj;
        synchronized (this) {
            this.K |= 32768;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0160  */
    /* JADX WARN: Code duplicated, block: B:105:0x0165  */
    /* JADX WARN: Code duplicated, block: B:108:0x016f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0176  */
    /* JADX WARN: Code duplicated, block: B:111:0x017a  */
    /* JADX WARN: Code duplicated, block: B:113:0x017f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0188  */
    /* JADX WARN: Code duplicated, block: B:117:0x018b  */
    /* JADX WARN: Code duplicated, block: B:119:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0190  */
    /* JADX WARN: Code duplicated, block: B:121:0x0193  */
    /* JADX WARN: Code duplicated, block: B:124:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:143:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x021d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0220  */
    /* JADX WARN: Code duplicated, block: B:148:0x0226  */
    /* JADX WARN: Code duplicated, block: B:150:0x022b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0234  */
    /* JADX WARN: Code duplicated, block: B:154:0x0237  */
    /* JADX WARN: Code duplicated, block: B:157:0x0241  */
    /* JADX WARN: Code duplicated, block: B:158:0x024b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0251  */
    /* JADX WARN: Code duplicated, block: B:162:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0261  */
    /* JADX WARN: Code duplicated, block: B:167:0x0265  */
    /* JADX WARN: Code duplicated, block: B:169:0x026a  */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0272 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0275  */
    /* JADX WARN: Code duplicated, block: B:176:0x027e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0283  */
    /* JADX WARN: Code duplicated, block: B:179:0x0294  */
    /* JADX WARN: Code duplicated, block: B:182:0x029c  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:188:0x02de  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:194:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:200:0x030a  */
    /* JADX WARN: Code duplicated, block: B:203:0x031a  */
    /* JADX WARN: Code duplicated, block: B:206:0x0328  */
    /* JADX WARN: Code duplicated, block: B:208:0x038b  */
    /* JADX WARN: Code duplicated, block: B:211:0x0398  */
    /* JADX WARN: Code duplicated, block: B:214:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:75:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:80:0x011b  */
    /* JADX WARN: Code duplicated, block: B:81:0x011e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0136  */
    /* JADX WARN: Code duplicated, block: B:91:0x013d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0149  */
    /* JADX WARN: Code duplicated, block: B:97:0x014c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0154  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        String str;
        q qVar;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.b bVarM0;
        String str2;
        in.swiggy.dls.common_component_kit.util.a aVar;
        m mVar;
        in.swiggy.android.doutils.viewmodels.b bVar;
        b bVar2;
        HashMap map;
        boolean z;
        int i2;
        boolean z2;
        int iF;
        boolean z3;
        boolean z4;
        in.swiggy.android.doutils.viewmodels.b bVar3;
        boolean z5;
        boolean z6;
        in.swiggy.android.doutils.viewmodels.b bVar4;
        boolean z7;
        boolean z8;
        long j9;
        boolean z9;
        long j10;
        boolean z10;
        z zVar;
        in.swiggy.android.doutils.viewmodels.b bVar5;
        ObservableBoolean observableBoolean;
        in.swiggy.android.doutils.viewmodels.b bVar6;
        boolean z11;
        String str3;
        long j11;
        long j12;
        String str4;
        q qVar2;
        long j13;
        ObservableField observableField;
        q qVar3;
        l lVar;
        ObservableBoolean observableBoolean2;
        boolean z12;
        ObservableField observableField2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableField observableField3;
        Integer num;
        ObservableBoolean observableBoolean5;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.docombinedinventory.viewmodels.a aVar2 = this.H;
        int i3 = 1;
        if ((126970 & j2) != 0) {
            if ((j2 & 98306) == 0) {
                str3 = null;
            } else {
                ObservableField observableField4 = aVar2 != null ? aVar2.N : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 98312) != 0) {
                j3 = 114688;
                ObservableInt observableInt = aVar2 != null ? aVar2.U : null;
                R(3, observableInt);
                int i4 = observableInt != null ? observableInt.b : 0;
                if ((j2 & 98336) != 0) {
                    if (aVar2 != null) {
                        observableBoolean5 = aVar2.I;
                    } else {
                        observableBoolean5 = null;
                    }
                    j4 = FileUtils.ONE_MB;
                    R(5, observableBoolean5);
                    boolean z13 = observableBoolean5 != null ? observableBoolean5.b : false;
                    if ((j2 & 98304) != 0 || aVar2 == null) {
                        j5 = 114832;
                        j6 = 106496;
                        map = null;
                        aVar = null;
                        mVar = null;
                        bVar = null;
                        bVar2 = null;
                    } else {
                        map = aVar2.c0;
                        aVar = aVar2.p0;
                        j5 = 114832;
                        mVar = aVar2.c1;
                        bVar = aVar2.K;
                        j6 = 106496;
                        bVar2 = this.J;
                        if (bVar2 == null) {
                            bVar2 = new b(i3);
                            this.J = bVar2;
                        }
                        bVar2.b = aVar2;
                    }
                    if ((j2 & 98560) != 0) {
                        if (aVar2 != null) {
                            observableField3 = aVar2.A0;
                        } else {
                            observableField3 = null;
                        }
                        j7 = 100352;
                        R(8, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        j7 = 100352;
                        iF = 0;
                    }
                    j11 = j2 & 98880;
                    if (j11 != 0) {
                        if (aVar2 != null) {
                            observableBoolean4 = aVar2.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z3 = observableBoolean4.b;
                        } else {
                            z3 = false;
                        }
                        if (j11 != 0) {
                            if (z3) {
                                j2 |= 4456448;
                            } else {
                                j2 |= 2228224;
                            }
                        }
                    } else {
                        z3 = false;
                    }
                    if ((j2 & 99328) == 0) {
                        z = false;
                    } else {
                        if (aVar2 != null) {
                            observableBoolean3 = aVar2.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z = observableBoolean3.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j2 & j7) != 0) {
                        if (aVar2 != null) {
                            observableField2 = aVar2.O;
                        } else {
                            observableField2 = null;
                        }
                        j12 = j2;
                        R(11, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        }
                        if ((j12 & j6) != 0) {
                            if (aVar2 != null) {
                                qVar2 = aVar2.W;
                            } else {
                                qVar2 = null;
                            }
                            T(13, qVar2);
                        } else {
                            qVar2 = null;
                        }
                        j13 = j12 & j5;
                        str = str4;
                        if (j13 != 0) {
                            if (aVar2 != null) {
                                observableField = aVar2.X;
                            } else {
                                observableField = null;
                            }
                            qVar3 = qVar2;
                            R(14, observableField);
                            if (observableField != null) {
                                lVar = (l) observableField.e();
                            } else {
                                lVar = null;
                            }
                            if (lVar != null) {
                                observableBoolean2 = lVar.f45822i;
                            } else {
                                observableBoolean2 = null;
                            }
                            l lVar2 = lVar;
                            R(7, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z12 = observableBoolean2.b;
                            } else {
                                z12 = false;
                            }
                            if (j13 != 0) {
                                if (z12) {
                                    j12 |= j4;
                                } else {
                                    j12 |= 524288;
                                }
                            }
                            if ((j12 & j3) != 0 || lVar2 == null) {
                                j8 = j12;
                                z4 = z12;
                                qVar = qVar3;
                            } else {
                                z3 = z3;
                                j8 = j12;
                                str = str;
                                z4 = z12;
                                z = z;
                                map = map;
                                qVar = qVar3;
                                z2 = z13;
                                i2 = i4;
                                str2 = str3;
                                bVarM0 = lVar2.M0();
                            }
                        } else {
                            j8 = j12;
                            qVar = qVar2;
                            z4 = false;
                        }
                        z2 = z13;
                        i2 = i4;
                        str2 = str3;
                        bVarM0 = null;
                    } else {
                        j12 = j2;
                    }
                    str4 = null;
                    if ((j12 & j6) != 0) {
                        if (aVar2 != null) {
                            qVar2 = aVar2.W;
                        } else {
                            qVar2 = null;
                        }
                        T(13, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    j13 = j12 & j5;
                    str = str4;
                    if (j13 != 0) {
                        if (aVar2 != null) {
                            observableField = aVar2.X;
                        } else {
                            observableField = null;
                        }
                        qVar3 = qVar2;
                        R(14, observableField);
                        if (observableField != null) {
                            lVar = (l) observableField.e();
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            observableBoolean2 = lVar.f45822i;
                        } else {
                            observableBoolean2 = null;
                        }
                        l lVar3 = lVar;
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z12 = observableBoolean2.b;
                        } else {
                            z12 = false;
                        }
                        if (j13 != 0) {
                            if (z12) {
                                j12 |= j4;
                            } else {
                                j12 |= 524288;
                            }
                        }
                        if ((j12 & j3) != 0) {
                        }
                        j8 = j12;
                        z4 = z12;
                        qVar = qVar3;
                    } else {
                        j8 = j12;
                        qVar = qVar2;
                        z4 = false;
                    }
                    z2 = z13;
                    i2 = i4;
                    str2 = str3;
                    bVarM0 = null;
                } else {
                    j4 = FileUtils.ONE_MB;
                }
                if ((j2 & 98304) != 0) {
                    j5 = 114832;
                    j6 = 106496;
                    map = null;
                    aVar = null;
                    mVar = null;
                    bVar = null;
                    bVar2 = null;
                } else {
                    j5 = 114832;
                    j6 = 106496;
                    map = null;
                    aVar = null;
                    mVar = null;
                    bVar = null;
                    bVar2 = null;
                }
                if ((j2 & 98560) != 0) {
                    if (aVar2 != null) {
                        observableField3 = aVar2.A0;
                    } else {
                        observableField3 = null;
                    }
                    j7 = 100352;
                    R(8, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    j7 = 100352;
                    iF = 0;
                }
                j11 = j2 & 98880;
                if (j11 != 0) {
                    if (aVar2 != null) {
                        observableBoolean4 = aVar2.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z3 = observableBoolean4.b;
                    } else {
                        z3 = false;
                    }
                    if (j11 != 0) {
                        if (z3) {
                            j2 |= 4456448;
                        } else {
                            j2 |= 2228224;
                        }
                    }
                } else {
                    z3 = false;
                }
                if ((j2 & 99328) == 0) {
                    z = false;
                } else {
                    if (aVar2 != null) {
                        observableBoolean3 = aVar2.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z = observableBoolean3.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (aVar2 != null) {
                        observableField2 = aVar2.O;
                    } else {
                        observableField2 = null;
                    }
                    j12 = j2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    }
                    if ((j12 & j6) != 0) {
                        if (aVar2 != null) {
                            qVar2 = aVar2.W;
                        } else {
                            qVar2 = null;
                        }
                        T(13, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    j13 = j12 & j5;
                    str = str4;
                    if (j13 != 0) {
                        if (aVar2 != null) {
                            observableField = aVar2.X;
                        } else {
                            observableField = null;
                        }
                        qVar3 = qVar2;
                        R(14, observableField);
                        if (observableField != null) {
                            lVar = (l) observableField.e();
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            observableBoolean2 = lVar.f45822i;
                        } else {
                            observableBoolean2 = null;
                        }
                        l lVar4 = lVar;
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z12 = observableBoolean2.b;
                        } else {
                            z12 = false;
                        }
                        if (j13 != 0) {
                            if (z12) {
                                j12 |= j4;
                            } else {
                                j12 |= 524288;
                            }
                        }
                        if ((j12 & j3) != 0) {
                        }
                        j8 = j12;
                        z4 = z12;
                        qVar = qVar3;
                    } else {
                        j8 = j12;
                        qVar = qVar2;
                        z4 = false;
                    }
                    z2 = z13;
                    i2 = i4;
                    str2 = str3;
                    bVarM0 = null;
                } else {
                    j12 = j2;
                }
                str4 = null;
                if ((j12 & j6) != 0) {
                    if (aVar2 != null) {
                        qVar2 = aVar2.W;
                    } else {
                        qVar2 = null;
                    }
                    T(13, qVar2);
                } else {
                    qVar2 = null;
                }
                j13 = j12 & j5;
                str = str4;
                if (j13 != 0) {
                    if (aVar2 != null) {
                        observableField = aVar2.X;
                    } else {
                        observableField = null;
                    }
                    qVar3 = qVar2;
                    R(14, observableField);
                    if (observableField != null) {
                        lVar = (l) observableField.e();
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        observableBoolean2 = lVar.f45822i;
                    } else {
                        observableBoolean2 = null;
                    }
                    l lVar5 = lVar;
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z12 = observableBoolean2.b;
                    } else {
                        z12 = false;
                    }
                    if (j13 != 0) {
                        if (z12) {
                            j12 |= j4;
                        } else {
                            j12 |= 524288;
                        }
                    }
                    if ((j12 & j3) != 0) {
                    }
                    j8 = j12;
                    z4 = z12;
                    qVar = qVar3;
                } else {
                    j8 = j12;
                    qVar = qVar2;
                    z4 = false;
                }
                z2 = z13;
                i2 = i4;
                str2 = str3;
                bVarM0 = null;
            } else {
                j3 = 114688;
            }
            if ((j2 & 98336) != 0) {
                if (aVar2 != null) {
                    observableBoolean5 = aVar2.I;
                } else {
                    observableBoolean5 = null;
                }
                j4 = FileUtils.ONE_MB;
                R(5, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j2 & 98304) != 0) {
                    j5 = 114832;
                    j6 = 106496;
                    map = null;
                    aVar = null;
                    mVar = null;
                    bVar = null;
                    bVar2 = null;
                } else {
                    j5 = 114832;
                    j6 = 106496;
                    map = null;
                    aVar = null;
                    mVar = null;
                    bVar = null;
                    bVar2 = null;
                }
                if ((j2 & 98560) != 0) {
                    if (aVar2 != null) {
                        observableField3 = aVar2.A0;
                    } else {
                        observableField3 = null;
                    }
                    j7 = 100352;
                    R(8, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    j7 = 100352;
                    iF = 0;
                }
                j11 = j2 & 98880;
                if (j11 != 0) {
                    if (aVar2 != null) {
                        observableBoolean4 = aVar2.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z3 = observableBoolean4.b;
                    } else {
                        z3 = false;
                    }
                    if (j11 != 0) {
                        if (z3) {
                            j2 |= 4456448;
                        } else {
                            j2 |= 2228224;
                        }
                    }
                } else {
                    z3 = false;
                }
                if ((j2 & 99328) == 0) {
                    z = false;
                } else {
                    if (aVar2 != null) {
                        observableBoolean3 = aVar2.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z = observableBoolean3.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (aVar2 != null) {
                        observableField2 = aVar2.O;
                    } else {
                        observableField2 = null;
                    }
                    j12 = j2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    }
                    if ((j12 & j6) != 0) {
                        if (aVar2 != null) {
                            qVar2 = aVar2.W;
                        } else {
                            qVar2 = null;
                        }
                        T(13, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    j13 = j12 & j5;
                    str = str4;
                    if (j13 != 0) {
                        if (aVar2 != null) {
                            observableField = aVar2.X;
                        } else {
                            observableField = null;
                        }
                        qVar3 = qVar2;
                        R(14, observableField);
                        if (observableField != null) {
                            lVar = (l) observableField.e();
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            observableBoolean2 = lVar.f45822i;
                        } else {
                            observableBoolean2 = null;
                        }
                        l lVar6 = lVar;
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z12 = observableBoolean2.b;
                        } else {
                            z12 = false;
                        }
                        if (j13 != 0) {
                            if (z12) {
                                j12 |= j4;
                            } else {
                                j12 |= 524288;
                            }
                        }
                        if ((j12 & j3) != 0) {
                        }
                        j8 = j12;
                        z4 = z12;
                        qVar = qVar3;
                    } else {
                        j8 = j12;
                        qVar = qVar2;
                        z4 = false;
                    }
                    z2 = z13;
                    i2 = i4;
                    str2 = str3;
                    bVarM0 = null;
                } else {
                    j12 = j2;
                }
                str4 = null;
                if ((j12 & j6) != 0) {
                    if (aVar2 != null) {
                        qVar2 = aVar2.W;
                    } else {
                        qVar2 = null;
                    }
                    T(13, qVar2);
                } else {
                    qVar2 = null;
                }
                j13 = j12 & j5;
                str = str4;
                if (j13 != 0) {
                    if (aVar2 != null) {
                        observableField = aVar2.X;
                    } else {
                        observableField = null;
                    }
                    qVar3 = qVar2;
                    R(14, observableField);
                    if (observableField != null) {
                        lVar = (l) observableField.e();
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        observableBoolean2 = lVar.f45822i;
                    } else {
                        observableBoolean2 = null;
                    }
                    l lVar7 = lVar;
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z12 = observableBoolean2.b;
                    } else {
                        z12 = false;
                    }
                    if (j13 != 0) {
                        if (z12) {
                            j12 |= j4;
                        } else {
                            j12 |= 524288;
                        }
                    }
                    if ((j12 & j3) != 0) {
                    }
                    j8 = j12;
                    z4 = z12;
                    qVar = qVar3;
                } else {
                    j8 = j12;
                    qVar = qVar2;
                    z4 = false;
                }
                z2 = z13;
                i2 = i4;
                str2 = str3;
                bVarM0 = null;
            } else {
                j4 = FileUtils.ONE_MB;
            }
            if ((j2 & 98304) != 0) {
                j5 = 114832;
                j6 = 106496;
                map = null;
                aVar = null;
                mVar = null;
                bVar = null;
                bVar2 = null;
            } else {
                j5 = 114832;
                j6 = 106496;
                map = null;
                aVar = null;
                mVar = null;
                bVar = null;
                bVar2 = null;
            }
            if ((j2 & 98560) != 0) {
                if (aVar2 != null) {
                    observableField3 = aVar2.A0;
                } else {
                    observableField3 = null;
                }
                j7 = 100352;
                R(8, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF = z.F(num);
            } else {
                j7 = 100352;
                iF = 0;
            }
            j11 = j2 & 98880;
            if (j11 != 0) {
                if (aVar2 != null) {
                    observableBoolean4 = aVar2.J;
                } else {
                    observableBoolean4 = null;
                }
                R(9, observableBoolean4);
                if (observableBoolean4 != null) {
                    z3 = observableBoolean4.b;
                } else {
                    z3 = false;
                }
                if (j11 != 0) {
                    if (z3) {
                        j2 |= 4456448;
                    } else {
                        j2 |= 2228224;
                    }
                }
            } else {
                z3 = false;
            }
            if ((j2 & 99328) == 0) {
                z = false;
            } else {
                if (aVar2 != null) {
                    observableBoolean3 = aVar2.L;
                } else {
                    observableBoolean3 = null;
                }
                R(10, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & j7) != 0) {
                if (aVar2 != null) {
                    observableField2 = aVar2.O;
                } else {
                    observableField2 = null;
                }
                j12 = j2;
                R(11, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                }
                if ((j12 & j6) != 0) {
                    if (aVar2 != null) {
                        qVar2 = aVar2.W;
                    } else {
                        qVar2 = null;
                    }
                    T(13, qVar2);
                } else {
                    qVar2 = null;
                }
                j13 = j12 & j5;
                str = str4;
                if (j13 != 0) {
                    if (aVar2 != null) {
                        observableField = aVar2.X;
                    } else {
                        observableField = null;
                    }
                    qVar3 = qVar2;
                    R(14, observableField);
                    if (observableField != null) {
                        lVar = (l) observableField.e();
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        observableBoolean2 = lVar.f45822i;
                    } else {
                        observableBoolean2 = null;
                    }
                    l lVar8 = lVar;
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z12 = observableBoolean2.b;
                    } else {
                        z12 = false;
                    }
                    if (j13 != 0) {
                        if (z12) {
                            j12 |= j4;
                        } else {
                            j12 |= 524288;
                        }
                    }
                    if ((j12 & j3) != 0) {
                    }
                    j8 = j12;
                    z4 = z12;
                    qVar = qVar3;
                } else {
                    j8 = j12;
                    qVar = qVar2;
                    z4 = false;
                }
                z2 = z13;
                i2 = i4;
                str2 = str3;
                bVarM0 = null;
            } else {
                j12 = j2;
            }
            str4 = null;
            if ((j12 & j6) != 0) {
                if (aVar2 != null) {
                    qVar2 = aVar2.W;
                } else {
                    qVar2 = null;
                }
                T(13, qVar2);
            } else {
                qVar2 = null;
            }
            j13 = j12 & j5;
            str = str4;
            if (j13 != 0) {
                if (aVar2 != null) {
                    observableField = aVar2.X;
                } else {
                    observableField = null;
                }
                qVar3 = qVar2;
                R(14, observableField);
                if (observableField != null) {
                    lVar = (l) observableField.e();
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    observableBoolean2 = lVar.f45822i;
                } else {
                    observableBoolean2 = null;
                }
                l lVar9 = lVar;
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                    z12 = observableBoolean2.b;
                } else {
                    z12 = false;
                }
                if (j13 != 0) {
                    if (z12) {
                        j12 |= j4;
                    } else {
                        j12 |= 524288;
                    }
                }
                if ((j12 & j3) != 0) {
                }
                j8 = j12;
                z4 = z12;
                qVar = qVar3;
            } else {
                j8 = j12;
                qVar = qVar2;
                z4 = false;
            }
            z2 = z13;
            i2 = i4;
            str2 = str3;
            bVarM0 = null;
        } else {
            j3 = 114688;
            j4 = FileUtils.ONE_MB;
            j5 = 114832;
            j6 = 106496;
            j7 = 100352;
            j8 = j2;
            str = null;
            qVar = null;
            bVarM0 = null;
            str2 = null;
            aVar = null;
            mVar = null;
            bVar = null;
            bVar2 = null;
            map = null;
            z = false;
            i2 = 0;
            z2 = false;
            iF = 0;
            z3 = false;
            z4 = false;
        }
        if ((j8 & j4) != 0) {
            ObservableBoolean observableBoolean6 = aVar2 != null ? aVar2.V : null;
            bVar3 = bVar;
            R(4, observableBoolean6);
            z5 = observableBoolean6 != null ? observableBoolean6.b : false;
            if ((j8 & 4456448) != 0) {
                if (aVar2 != null) {
                    bVar5 = aVar2.K;
                } else {
                    bVar5 = bVar3;
                }
                z6 = z5;
                if (bVar5 != null) {
                    observableBoolean = bVar5.f47379d;
                } else {
                    observableBoolean = null;
                }
                bVar6 = bVar5;
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z11 = observableBoolean.b;
                } else {
                    z11 = false;
                }
                if ((j8 & 262144) != 0) {
                    z8 = z11;
                    z7 = !z11;
                    bVar4 = bVar6;
                } else {
                    bVar4 = bVar6;
                    z8 = z11;
                    z7 = false;
                }
            } else {
                z6 = z5;
                bVar4 = bVar3;
                z7 = false;
                z8 = false;
            }
            j9 = j8 & 98880;
            if (j9 != 0) {
                if (!z3) {
                    z7 = false;
                }
                if (!z3) {
                    z8 = false;
                }
                z9 = z8;
            } else {
                z7 = false;
                z9 = false;
            }
            j10 = j8 & j5;
            if (j10 != 0) {
                if (!z4) {
                    z6 = false;
                }
                z10 = z6;
            } else {
                z10 = false;
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.w.f10142e, z7);
                com.facebook.appevents.c.z0(this.z.f10142e, z9);
            }
            if ((j8 & 98304) != 0) {
                this.w.Z(aVar2);
                _COROUTINE.a.E(this.x, aVar);
                com.facebook.appevents.c.q0(this.x, mVar);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
                this.z.Z(bVar4);
                this.F.f82602a = bVar2;
            }
            if ((j8 & 98336) != 0) {
                com.facebook.appevents.c.z0(this.x, z2);
            }
            if ((j8 & 98312) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.B0(this.x, i2);
            }
            if ((j8 & j6) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
            }
            if ((j8 & 98306) != 0) {
                this.A.setTitle(str2);
            }
            if ((j8 & j7) != 0) {
                this.A.setSubtitle(str);
            }
            if ((j8 & 99328) != 0) {
                com.facebook.appevents.c.z0(this.C, z);
                in.swiggy.android.discovery.b.S(this.C, z);
            }
            if ((j8 & 98560) != 0) {
                kotlin.jvm.internal.m.Y(this.I, iF);
            }
            if ((j8 & 65536) != 0) {
                com.bumptech.glide.d.v0(this.D);
                ConstraintLayout constraintLayout = this.E;
                constraintLayout.getClass();
                com.phonepe.intent.sdk.api.c cVar = new com.phonepe.intent.sdk.api.c(15, new in.swiggy.dls.common_component_kit.util.bindingadapters.b(true, false, constraintLayout, 0), new in.swiggy.dls.common_component_kit.util.bindingadapters.a(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom()));
                WeakHashMap weakHashMap = x0.f10008a;
                o0.m(constraintLayout, cVar);
                com.bumptech.glide.d.s0(constraintLayout);
                DineoutProceedWidget dineoutProceedWidget = this.F;
                dineoutProceedWidget.getClass();
                o0.m(dineoutProceedWidget, new com.phonepe.intent.sdk.api.c(15, new in.swiggy.dls.common_component_kit.util.bindingadapters.b(false, true, dineoutProceedWidget, 0), new in.swiggy.dls.common_component_kit.util.bindingadapters.a(dineoutProceedWidget.getPaddingLeft(), dineoutProceedWidget.getPaddingTop(), dineoutProceedWidget.getPaddingRight(), dineoutProceedWidget.getPaddingBottom())));
                com.bumptech.glide.d.s0(dineoutProceedWidget);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.F, z10);
            }
            if ((j8 & j3) != 0) {
                this.F.setDataModel(bVarM0);
            }
            this.w.h();
            this.z.h();
            this.y.h();
            zVar = (z) this.G.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        bVar3 = bVar;
        if ((j8 & 4456448) != 0) {
            if (aVar2 != null) {
                bVar5 = aVar2.K;
            } else {
                bVar5 = bVar3;
            }
            z6 = z5;
            if (bVar5 != null) {
                observableBoolean = bVar5.f47379d;
            } else {
                observableBoolean = null;
            }
            bVar6 = bVar5;
            R(6, observableBoolean);
            if (observableBoolean != null) {
                z11 = observableBoolean.b;
            } else {
                z11 = false;
            }
            if ((j8 & 262144) != 0) {
                z8 = z11;
                z7 = !z11;
                bVar4 = bVar6;
            } else {
                bVar4 = bVar6;
                z8 = z11;
                z7 = false;
            }
        } else {
            z6 = z5;
            bVar4 = bVar3;
            z7 = false;
            z8 = false;
        }
        j9 = j8 & 98880;
        if (j9 != 0) {
            if (!z3) {
                z7 = false;
            }
            if (!z3) {
                z8 = false;
            }
            z9 = z8;
        } else {
            z7 = false;
            z9 = false;
        }
        j10 = j8 & j5;
        if (j10 != 0) {
            if (!z4) {
                z6 = false;
            }
            z10 = z6;
        } else {
            z10 = false;
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z7);
            com.facebook.appevents.c.z0(this.z.f10142e, z9);
        }
        if ((j8 & 98304) != 0) {
            this.w.Z(aVar2);
            _COROUTINE.a.E(this.x, aVar);
            com.facebook.appevents.c.q0(this.x, mVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
            this.z.Z(bVar4);
            this.F.f82602a = bVar2;
        }
        if ((j8 & 98336) != 0) {
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((j8 & 98312) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0(this.x, i2);
        }
        if ((j8 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
        }
        if ((j8 & 98306) != 0) {
            this.A.setTitle(str2);
        }
        if ((j8 & j7) != 0) {
            this.A.setSubtitle(str);
        }
        if ((j8 & 99328) != 0) {
            com.facebook.appevents.c.z0(this.C, z);
            in.swiggy.android.discovery.b.S(this.C, z);
        }
        if ((j8 & 98560) != 0) {
            kotlin.jvm.internal.m.Y(this.I, iF);
        }
        if ((j8 & 65536) != 0) {
            com.bumptech.glide.d.v0(this.D);
            ConstraintLayout constraintLayout2 = this.E;
            constraintLayout2.getClass();
            com.phonepe.intent.sdk.api.c cVar2 = new com.phonepe.intent.sdk.api.c(15, new in.swiggy.dls.common_component_kit.util.bindingadapters.b(true, false, constraintLayout2, 0), new in.swiggy.dls.common_component_kit.util.bindingadapters.a(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), constraintLayout2.getPaddingBottom()));
            WeakHashMap weakHashMap2 = x0.f10008a;
            o0.m(constraintLayout2, cVar2);
            com.bumptech.glide.d.s0(constraintLayout2);
            DineoutProceedWidget dineoutProceedWidget2 = this.F;
            dineoutProceedWidget2.getClass();
            o0.m(dineoutProceedWidget2, new com.phonepe.intent.sdk.api.c(15, new in.swiggy.dls.common_component_kit.util.bindingadapters.b(false, true, dineoutProceedWidget2, 0), new in.swiggy.dls.common_component_kit.util.bindingadapters.a(dineoutProceedWidget2.getPaddingLeft(), dineoutProceedWidget2.getPaddingTop(), dineoutProceedWidget2.getPaddingRight(), dineoutProceedWidget2.getPaddingBottom())));
            com.bumptech.glide.d.s0(dineoutProceedWidget2);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.F, z10);
        }
        if ((j8 & j3) != 0) {
            this.F.setDataModel(bVarM0);
        }
        this.w.h();
        this.z.h();
        this.y.h();
        zVar = (z) this.G.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.w.p() || this.z.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 65536L;
        }
        this.w.t();
        this.z.t();
        this.y.t();
        C();
    }
}
