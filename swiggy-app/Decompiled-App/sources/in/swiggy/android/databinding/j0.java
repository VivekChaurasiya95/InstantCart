package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.view.SwiggySwipeRefreshLayout;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.discovery.pageviewmodels.c0 A;
    public long B;
    public final FrameLayout w;
    public final androidx.compose.runtime.internal.b x;
    public final SwiggyCommonRecyclerView y;
    public final SwiggySwipeRefreshLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.home_error_layout_stub, 4);
    }

    public j0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        SwiggySwipeRefreshLayout swiggySwipeRefreshLayout = (SwiggySwipeRefreshLayout) objArrX[1];
        super(14, view, gVar);
        this.w = frameLayout;
        this.x = bVar;
        this.y = swiggyCommonRecyclerView;
        this.z = swiggySwipeRefreshLayout;
        this.B = -1L;
        constraintLayout.setTag(null);
        frameLayout.setTag(null);
        bVar.f6555e = this;
        swiggyCommonRecyclerView.setTag(null);
        swiggySwipeRefreshLayout.setTag(null);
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
                    this.B |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8192;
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
        Z((in.swiggy.android.discovery.pageviewmodels.c0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.pageviewmodels.c0 c0Var) {
        this.A = c0Var;
        synchronized (this) {
            this.B |= 16384;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0186  */
    /* JADX WARN: Code duplicated, block: B:102:0x018b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0190  */
    /* JADX WARN: Code duplicated, block: B:107:0x0197  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x01af  */
    /* JADX WARN: Code duplicated, block: B:118:0x01bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01de  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:144:0x0213  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:166:0x02be  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:170:0x0309  */
    /* JADX WARN: Code duplicated, block: B:172:0x030d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0316  */
    /* JADX WARN: Code duplicated, block: B:178:0x0321  */
    /* JADX WARN: Code duplicated, block: B:181:0x0333  */
    /* JADX WARN: Code duplicated, block: B:184:0x0340  */
    /* JADX WARN: Code duplicated, block: B:187:0x034d  */
    /* JADX WARN: Code duplicated, block: B:190:0x035c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0369  */
    /* JADX WARN: Code duplicated, block: B:196:0x0376  */
    /* JADX WARN: Code duplicated, block: B:199:0x0387  */
    /* JADX WARN: Code duplicated, block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:73:0x012e  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x013d  */
    /* JADX WARN: Code duplicated, block: B:78:0x013f  */
    /* JADX WARN: Code duplicated, block: B:81:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x014d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0158  */
    /* JADX WARN: Code duplicated, block: B:86:0x015f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x016a  */
    /* JADX WARN: Code duplicated, block: B:92:0x016f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0178  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b  */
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
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        androidx.databinding.n nVar;
        boolean zBooleanValue;
        in.swiggy.android.listingkit.f fVar;
        androidx.recyclerview.widget.u uVar;
        HashMap map;
        in.swiggy.android.viewutils.b bVar;
        in.swiggy.android.listingkit.c cVar;
        in.swiggy.android.discovery.pageviewmodels.y yVar;
        in.swiggy.android.commonsui.utils.a aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i5;
        int i6;
        in.swiggy.android.mxn.grid.helpers.f fVar2;
        androidx.databinding.q qVar;
        in.swiggy.android.discovery.pageviewmodels.y yVar2;
        int i7;
        androidx.databinding.z zVar;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        int i8;
        androidx.recyclerview.widget.u uVar2;
        in.swiggy.android.discovery.pageviewmodels.y yVar3;
        boolean z8;
        boolean z9;
        boolean z10;
        androidx.databinding.n nVar2;
        androidx.databinding.n nVar3;
        boolean z11;
        int i9;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.clusterwidget.usecase.a aVarD4;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.c0 c0Var = this.A;
        if ((65535 & j2) != 0) {
            if ((j2 & 49153) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt5 = c0Var != null ? c0Var.w3 : null;
                R(0, observableInt5);
                if (observableInt5 != null) {
                    i2 = observableInt5.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 49668) != 0) {
                if (c0Var != null) {
                    observableInt3 = c0Var.x3;
                    observableInt4 = c0Var.y3;
                } else {
                    observableInt3 = null;
                    observableInt4 = null;
                }
                j3 = 57344;
                R(2, observableInt3);
                R(9, observableInt4);
                i8 = observableInt3 != null ? observableInt3.b : 0;
                i3 = observableInt4 != null ? observableInt4.b : 0;
                if ((j2 & 49152) != 0 || c0Var == null) {
                    j4 = 53248;
                    j5 = 50176;
                    j6 = 49162;
                    j7 = 49408;
                    uVar2 = null;
                    fVar = null;
                    zBooleanValue = false;
                    map = null;
                    bVar = null;
                    cVar = null;
                    yVar = null;
                    aVar = null;
                } else {
                    uVar2 = new androidx.recyclerview.widget.u(c0Var, 6);
                    j4 = 53248;
                    fVar = c0Var.B3;
                    zBooleanValue = ((Boolean) c0Var.q4.getF87262a()).booleanValue();
                    j5 = 50176;
                    map = (HashMap) c0Var.r4.getF87262a();
                    bVar = c0Var.c3;
                    j6 = 49162;
                    cVar = c0Var.A3;
                    yVar = new in.swiggy.android.discovery.pageviewmodels.y(c0Var);
                    j7 = 49408;
                    aVar = c0Var.t4;
                }
                if ((j2 & 49168) != 0) {
                    if (c0Var != null) {
                        observableBoolean7 = c0Var.O3;
                        yVar3 = new in.swiggy.android.discovery.pageviewmodels.y(c0Var);
                    } else {
                        yVar3 = null;
                        observableBoolean7 = null;
                    }
                    R(4, observableBoolean7);
                    z8 = observableBoolean7 != null ? observableBoolean7.b : false;
                    if ((j2 & 49184) != 0) {
                        if (c0Var != null) {
                            observableBoolean6 = c0Var.F3;
                        } else {
                            observableBoolean6 = null;
                        }
                        yVar2 = yVar3;
                        R(5, observableBoolean6);
                        z9 = observableBoolean6 != null ? observableBoolean6.b : false;
                        if ((j2 & 49216) != 0) {
                            if (c0Var != null) {
                                observableBoolean5 = c0Var.S2;
                            } else {
                                observableBoolean5 = null;
                            }
                            z4 = z9;
                            R(6, observableBoolean5);
                            z6 = observableBoolean5 != null ? observableBoolean5.b : false;
                            if ((j2 & 51200) != 0) {
                                if (c0Var != null) {
                                    fVar2 = c0Var.C3;
                                    observableBoolean4 = c0Var.D3;
                                } else {
                                    observableBoolean4 = null;
                                    fVar2 = null;
                                }
                                z7 = z8;
                                R(11, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z10 = observableBoolean4.b;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z6 = z6;
                                z7 = z8;
                                z10 = false;
                                fVar2 = null;
                            }
                            if ((j2 & 49280) != 0) {
                                if (c0Var != null) {
                                    nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                                } else {
                                    nVar2 = null;
                                }
                                R(7, nVar2);
                            } else {
                                nVar2 = null;
                            }
                            if ((j2 & j7) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.Y2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                nVar3 = nVar2;
                                R(8, observableBoolean3);
                                z11 = observableBoolean3 != null ? observableBoolean3.b : false;
                                if ((j2 & j6) != 0) {
                                    if (c0Var != null) {
                                        aVarD4 = c0Var.d4();
                                    } else {
                                        aVarD4 = null;
                                    }
                                    z3 = z11;
                                    if (aVarD4 != null) {
                                        observableInt = aVarD4.f31291a;
                                        observableInt2 = aVarD4.b;
                                    } else {
                                        observableInt = null;
                                        observableInt2 = null;
                                    }
                                    i5 = i8;
                                    R(1, observableInt);
                                    R(3, observableInt2);
                                    if (observableInt != null) {
                                        i9 = observableInt.b;
                                    } else {
                                        i9 = 0;
                                    }
                                    int i10 = observableInt2 != null ? observableInt2.b : 0;
                                    if ((j2 & j5) != 0) {
                                        if (c0Var != null) {
                                            observableBoolean2 = c0Var.b3;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        i6 = i9;
                                        R(10, observableBoolean2);
                                        z = observableBoolean2 != null ? observableBoolean2.b : false;
                                        if ((j2 & j4) != 0) {
                                            if (c0Var != null) {
                                                qVar = c0Var.h3;
                                            } else {
                                                qVar = null;
                                            }
                                            T(12, qVar);
                                        } else {
                                            qVar = null;
                                        }
                                        if ((j2 & j3) == 0) {
                                            z5 = false;
                                        } else {
                                            if (c0Var != null) {
                                                observableBoolean = c0Var.a3;
                                            } else {
                                                observableBoolean = null;
                                            }
                                            R(13, observableBoolean);
                                            if (observableBoolean != null) {
                                                z5 = observableBoolean.b;
                                            } else {
                                                z5 = false;
                                            }
                                        }
                                        i4 = i10;
                                        uVar = uVar2;
                                        z2 = z10;
                                        nVar = nVar3;
                                    } else {
                                        i6 = i9;
                                    }
                                    if ((j2 & j4) != 0) {
                                        if (c0Var != null) {
                                            qVar = c0Var.h3;
                                        } else {
                                            qVar = null;
                                        }
                                        T(12, qVar);
                                    } else {
                                        qVar = null;
                                    }
                                    if ((j2 & j3) == 0) {
                                        z5 = false;
                                    } else {
                                        if (c0Var != null) {
                                            observableBoolean = c0Var.a3;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(13, observableBoolean);
                                        if (observableBoolean != null) {
                                            z5 = observableBoolean.b;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                    i4 = i10;
                                    uVar = uVar2;
                                    z2 = z10;
                                    nVar = nVar3;
                                } else {
                                    z3 = z11;
                                    i5 = i8;
                                    i9 = 0;
                                }
                                if ((j2 & j5) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean2 = c0Var.b3;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i6 = i9;
                                    R(10, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j2 & j4) != 0) {
                                        if (c0Var != null) {
                                            qVar = c0Var.h3;
                                        } else {
                                            qVar = null;
                                        }
                                        T(12, qVar);
                                    } else {
                                        qVar = null;
                                    }
                                    if ((j2 & j3) == 0) {
                                        z5 = false;
                                    } else {
                                        if (c0Var != null) {
                                            observableBoolean = c0Var.a3;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(13, observableBoolean);
                                        if (observableBoolean != null) {
                                            z5 = observableBoolean.b;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                    i4 = i10;
                                    uVar = uVar2;
                                    z2 = z10;
                                    nVar = nVar3;
                                } else {
                                    i6 = i9;
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                nVar3 = nVar2;
                            }
                            if ((j2 & j6) != 0) {
                                if (c0Var != null) {
                                    aVarD4 = c0Var.d4();
                                } else {
                                    aVarD4 = null;
                                }
                                z3 = z11;
                                if (aVarD4 != null) {
                                    observableInt = aVarD4.f31291a;
                                    observableInt2 = aVarD4.b;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                i5 = i8;
                                R(1, observableInt);
                                R(3, observableInt2);
                                if (observableInt != null) {
                                    i9 = observableInt.b;
                                } else {
                                    i9 = 0;
                                }
                                if (observableInt2 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean2 = c0Var.b3;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i6 = i9;
                                    R(10, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j2 & j4) != 0) {
                                        if (c0Var != null) {
                                            qVar = c0Var.h3;
                                        } else {
                                            qVar = null;
                                        }
                                        T(12, qVar);
                                    } else {
                                        qVar = null;
                                    }
                                    if ((j2 & j3) == 0) {
                                        z5 = false;
                                    } else {
                                        if (c0Var != null) {
                                            observableBoolean = c0Var.a3;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(13, observableBoolean);
                                        if (observableBoolean != null) {
                                            z5 = observableBoolean.b;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                    i4 = i10;
                                    uVar = uVar2;
                                    z2 = z10;
                                    nVar = nVar3;
                                } else {
                                    i6 = i9;
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                z3 = z11;
                                i5 = i8;
                                i9 = 0;
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z4 = z9;
                        }
                        if ((j2 & 51200) != 0) {
                            if (c0Var != null) {
                                fVar2 = c0Var.C3;
                                observableBoolean4 = c0Var.D3;
                            } else {
                                observableBoolean4 = null;
                                fVar2 = null;
                            }
                            z7 = z8;
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z10 = observableBoolean4.b;
                            } else {
                                z10 = false;
                            }
                        } else {
                            z6 = z6;
                            z7 = z8;
                            z10 = false;
                            fVar2 = null;
                        }
                        if ((j2 & 49280) != 0) {
                            if (c0Var != null) {
                                nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                            } else {
                                nVar2 = null;
                            }
                            R(7, nVar2);
                        } else {
                            nVar2 = null;
                        }
                        if ((j2 & j7) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.Y2;
                            } else {
                                observableBoolean3 = null;
                            }
                            nVar3 = nVar2;
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (c0Var != null) {
                                    aVarD4 = c0Var.d4();
                                } else {
                                    aVarD4 = null;
                                }
                                z3 = z11;
                                if (aVarD4 != null) {
                                    observableInt = aVarD4.f31291a;
                                    observableInt2 = aVarD4.b;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                i5 = i8;
                                R(1, observableInt);
                                R(3, observableInt2);
                                if (observableInt != null) {
                                    i9 = observableInt.b;
                                } else {
                                    i9 = 0;
                                }
                                if (observableInt2 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean2 = c0Var.b3;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i6 = i9;
                                    R(10, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j2 & j4) != 0) {
                                        if (c0Var != null) {
                                            qVar = c0Var.h3;
                                        } else {
                                            qVar = null;
                                        }
                                        T(12, qVar);
                                    } else {
                                        qVar = null;
                                    }
                                    if ((j2 & j3) == 0) {
                                        z5 = false;
                                    } else {
                                        if (c0Var != null) {
                                            observableBoolean = c0Var.a3;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(13, observableBoolean);
                                        if (observableBoolean != null) {
                                            z5 = observableBoolean.b;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                    i4 = i10;
                                    uVar = uVar2;
                                    z2 = z10;
                                    nVar = nVar3;
                                } else {
                                    i6 = i9;
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                z3 = z11;
                                i5 = i8;
                                i9 = 0;
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            nVar3 = nVar2;
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        yVar2 = yVar3;
                    }
                    if ((j2 & 49216) != 0) {
                        if (c0Var != null) {
                            observableBoolean5 = c0Var.S2;
                        } else {
                            observableBoolean5 = null;
                        }
                        z4 = z9;
                        R(6, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j2 & 51200) != 0) {
                            if (c0Var != null) {
                                fVar2 = c0Var.C3;
                                observableBoolean4 = c0Var.D3;
                            } else {
                                observableBoolean4 = null;
                                fVar2 = null;
                            }
                            z7 = z8;
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z10 = observableBoolean4.b;
                            } else {
                                z10 = false;
                            }
                        } else {
                            z6 = z6;
                            z7 = z8;
                            z10 = false;
                            fVar2 = null;
                        }
                        if ((j2 & 49280) != 0) {
                            if (c0Var != null) {
                                nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                            } else {
                                nVar2 = null;
                            }
                            R(7, nVar2);
                        } else {
                            nVar2 = null;
                        }
                        if ((j2 & j7) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.Y2;
                            } else {
                                observableBoolean3 = null;
                            }
                            nVar3 = nVar2;
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (c0Var != null) {
                                    aVarD4 = c0Var.d4();
                                } else {
                                    aVarD4 = null;
                                }
                                z3 = z11;
                                if (aVarD4 != null) {
                                    observableInt = aVarD4.f31291a;
                                    observableInt2 = aVarD4.b;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                i5 = i8;
                                R(1, observableInt);
                                R(3, observableInt2);
                                if (observableInt != null) {
                                    i9 = observableInt.b;
                                } else {
                                    i9 = 0;
                                }
                                if (observableInt2 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean2 = c0Var.b3;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i6 = i9;
                                    R(10, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j2 & j4) != 0) {
                                        if (c0Var != null) {
                                            qVar = c0Var.h3;
                                        } else {
                                            qVar = null;
                                        }
                                        T(12, qVar);
                                    } else {
                                        qVar = null;
                                    }
                                    if ((j2 & j3) == 0) {
                                        z5 = false;
                                    } else {
                                        if (c0Var != null) {
                                            observableBoolean = c0Var.a3;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(13, observableBoolean);
                                        if (observableBoolean != null) {
                                            z5 = observableBoolean.b;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                    i4 = i10;
                                    uVar = uVar2;
                                    z2 = z10;
                                    nVar = nVar3;
                                } else {
                                    i6 = i9;
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                z3 = z11;
                                i5 = i8;
                                i9 = 0;
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            nVar3 = nVar2;
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z4 = z9;
                    }
                    if ((j2 & 51200) != 0) {
                        if (c0Var != null) {
                            fVar2 = c0Var.C3;
                            observableBoolean4 = c0Var.D3;
                        } else {
                            observableBoolean4 = null;
                            fVar2 = null;
                        }
                        z7 = z8;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z6 = z6;
                        z7 = z8;
                        z10 = false;
                        fVar2 = null;
                    }
                    if ((j2 & 49280) != 0) {
                        if (c0Var != null) {
                            nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                        } else {
                            nVar2 = null;
                        }
                        R(7, nVar2);
                    } else {
                        nVar2 = null;
                    }
                    if ((j2 & j7) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.Y2;
                        } else {
                            observableBoolean3 = null;
                        }
                        nVar3 = nVar2;
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        nVar3 = nVar2;
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    j2 = j2;
                    yVar3 = null;
                }
                if ((j2 & 49184) != 0) {
                    if (c0Var != null) {
                        observableBoolean6 = c0Var.F3;
                    } else {
                        observableBoolean6 = null;
                    }
                    yVar2 = yVar3;
                    R(5, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j2 & 49216) != 0) {
                        if (c0Var != null) {
                            observableBoolean5 = c0Var.S2;
                        } else {
                            observableBoolean5 = null;
                        }
                        z4 = z9;
                        R(6, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j2 & 51200) != 0) {
                            if (c0Var != null) {
                                fVar2 = c0Var.C3;
                                observableBoolean4 = c0Var.D3;
                            } else {
                                observableBoolean4 = null;
                                fVar2 = null;
                            }
                            z7 = z8;
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z10 = observableBoolean4.b;
                            } else {
                                z10 = false;
                            }
                        } else {
                            z6 = z6;
                            z7 = z8;
                            z10 = false;
                            fVar2 = null;
                        }
                        if ((j2 & 49280) != 0) {
                            if (c0Var != null) {
                                nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                            } else {
                                nVar2 = null;
                            }
                            R(7, nVar2);
                        } else {
                            nVar2 = null;
                        }
                        if ((j2 & j7) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.Y2;
                            } else {
                                observableBoolean3 = null;
                            }
                            nVar3 = nVar2;
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (c0Var != null) {
                                    aVarD4 = c0Var.d4();
                                } else {
                                    aVarD4 = null;
                                }
                                z3 = z11;
                                if (aVarD4 != null) {
                                    observableInt = aVarD4.f31291a;
                                    observableInt2 = aVarD4.b;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                i5 = i8;
                                R(1, observableInt);
                                R(3, observableInt2);
                                if (observableInt != null) {
                                    i9 = observableInt.b;
                                } else {
                                    i9 = 0;
                                }
                                if (observableInt2 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean2 = c0Var.b3;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i6 = i9;
                                    R(10, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j2 & j4) != 0) {
                                        if (c0Var != null) {
                                            qVar = c0Var.h3;
                                        } else {
                                            qVar = null;
                                        }
                                        T(12, qVar);
                                    } else {
                                        qVar = null;
                                    }
                                    if ((j2 & j3) == 0) {
                                        z5 = false;
                                    } else {
                                        if (c0Var != null) {
                                            observableBoolean = c0Var.a3;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(13, observableBoolean);
                                        if (observableBoolean != null) {
                                            z5 = observableBoolean.b;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                    i4 = i10;
                                    uVar = uVar2;
                                    z2 = z10;
                                    nVar = nVar3;
                                } else {
                                    i6 = i9;
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                z3 = z11;
                                i5 = i8;
                                i9 = 0;
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            nVar3 = nVar2;
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z4 = z9;
                    }
                    if ((j2 & 51200) != 0) {
                        if (c0Var != null) {
                            fVar2 = c0Var.C3;
                            observableBoolean4 = c0Var.D3;
                        } else {
                            observableBoolean4 = null;
                            fVar2 = null;
                        }
                        z7 = z8;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z6 = z6;
                        z7 = z8;
                        z10 = false;
                        fVar2 = null;
                    }
                    if ((j2 & 49280) != 0) {
                        if (c0Var != null) {
                            nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                        } else {
                            nVar2 = null;
                        }
                        R(7, nVar2);
                    } else {
                        nVar2 = null;
                    }
                    if ((j2 & j7) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.Y2;
                        } else {
                            observableBoolean3 = null;
                        }
                        nVar3 = nVar2;
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        nVar3 = nVar2;
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    yVar2 = yVar3;
                }
                if ((j2 & 49216) != 0) {
                    if (c0Var != null) {
                        observableBoolean5 = c0Var.S2;
                    } else {
                        observableBoolean5 = null;
                    }
                    z4 = z9;
                    R(6, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j2 & 51200) != 0) {
                        if (c0Var != null) {
                            fVar2 = c0Var.C3;
                            observableBoolean4 = c0Var.D3;
                        } else {
                            observableBoolean4 = null;
                            fVar2 = null;
                        }
                        z7 = z8;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z6 = z6;
                        z7 = z8;
                        z10 = false;
                        fVar2 = null;
                    }
                    if ((j2 & 49280) != 0) {
                        if (c0Var != null) {
                            nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                        } else {
                            nVar2 = null;
                        }
                        R(7, nVar2);
                    } else {
                        nVar2 = null;
                    }
                    if ((j2 & j7) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.Y2;
                        } else {
                            observableBoolean3 = null;
                        }
                        nVar3 = nVar2;
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        nVar3 = nVar2;
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z4 = z9;
                }
                if ((j2 & 51200) != 0) {
                    if (c0Var != null) {
                        fVar2 = c0Var.C3;
                        observableBoolean4 = c0Var.D3;
                    } else {
                        observableBoolean4 = null;
                        fVar2 = null;
                    }
                    z7 = z8;
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z10 = observableBoolean4.b;
                    } else {
                        z10 = false;
                    }
                } else {
                    z6 = z6;
                    z7 = z8;
                    z10 = false;
                    fVar2 = null;
                }
                if ((j2 & 49280) != 0) {
                    if (c0Var != null) {
                        nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                    } else {
                        nVar2 = null;
                    }
                    R(7, nVar2);
                } else {
                    nVar2 = null;
                }
                if ((j2 & j7) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.Y2;
                    } else {
                        observableBoolean3 = null;
                    }
                    nVar3 = nVar2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    nVar3 = nVar2;
                }
                if ((j2 & j6) != 0) {
                    if (c0Var != null) {
                        aVarD4 = c0Var.d4();
                    } else {
                        aVarD4 = null;
                    }
                    z3 = z11;
                    if (aVarD4 != null) {
                        observableInt = aVarD4.f31291a;
                        observableInt2 = aVarD4.b;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    i5 = i8;
                    R(1, observableInt);
                    R(3, observableInt2);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z3 = z11;
                    i5 = i8;
                    i9 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (c0Var != null) {
                        observableBoolean2 = c0Var.b3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i6 = i9;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    i6 = i9;
                }
                if ((j2 & j4) != 0) {
                    if (c0Var != null) {
                        qVar = c0Var.h3;
                    } else {
                        qVar = null;
                    }
                    T(12, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) == 0) {
                    z5 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.a3;
                    } else {
                        observableBoolean = null;
                    }
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                i4 = i10;
                uVar = uVar2;
                z2 = z10;
                nVar = nVar3;
            } else {
                j3 = 57344;
                i8 = 0;
            }
            if ((j2 & 49152) != 0) {
                j4 = 53248;
                j5 = 50176;
                j6 = 49162;
                j7 = 49408;
                uVar2 = null;
                fVar = null;
                zBooleanValue = false;
                map = null;
                bVar = null;
                cVar = null;
                yVar = null;
                aVar = null;
            } else {
                j4 = 53248;
                j5 = 50176;
                j6 = 49162;
                j7 = 49408;
                uVar2 = null;
                fVar = null;
                zBooleanValue = false;
                map = null;
                bVar = null;
                cVar = null;
                yVar = null;
                aVar = null;
            }
            if ((j2 & 49168) != 0) {
                if (c0Var != null) {
                    observableBoolean7 = c0Var.O3;
                    yVar3 = new in.swiggy.android.discovery.pageviewmodels.y(c0Var);
                } else {
                    yVar3 = null;
                    observableBoolean7 = null;
                }
                R(4, observableBoolean7);
                if (observableBoolean7 != null) {
                }
                if ((j2 & 49184) != 0) {
                    if (c0Var != null) {
                        observableBoolean6 = c0Var.F3;
                    } else {
                        observableBoolean6 = null;
                    }
                    yVar2 = yVar3;
                    R(5, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j2 & 49216) != 0) {
                        if (c0Var != null) {
                            observableBoolean5 = c0Var.S2;
                        } else {
                            observableBoolean5 = null;
                        }
                        z4 = z9;
                        R(6, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j2 & 51200) != 0) {
                            if (c0Var != null) {
                                fVar2 = c0Var.C3;
                                observableBoolean4 = c0Var.D3;
                            } else {
                                observableBoolean4 = null;
                                fVar2 = null;
                            }
                            z7 = z8;
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z10 = observableBoolean4.b;
                            } else {
                                z10 = false;
                            }
                        } else {
                            z6 = z6;
                            z7 = z8;
                            z10 = false;
                            fVar2 = null;
                        }
                        if ((j2 & 49280) != 0) {
                            if (c0Var != null) {
                                nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                            } else {
                                nVar2 = null;
                            }
                            R(7, nVar2);
                        } else {
                            nVar2 = null;
                        }
                        if ((j2 & j7) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.Y2;
                            } else {
                                observableBoolean3 = null;
                            }
                            nVar3 = nVar2;
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j2 & j6) != 0) {
                                if (c0Var != null) {
                                    aVarD4 = c0Var.d4();
                                } else {
                                    aVarD4 = null;
                                }
                                z3 = z11;
                                if (aVarD4 != null) {
                                    observableInt = aVarD4.f31291a;
                                    observableInt2 = aVarD4.b;
                                } else {
                                    observableInt = null;
                                    observableInt2 = null;
                                }
                                i5 = i8;
                                R(1, observableInt);
                                R(3, observableInt2);
                                if (observableInt != null) {
                                    i9 = observableInt.b;
                                } else {
                                    i9 = 0;
                                }
                                if (observableInt2 != null) {
                                }
                                if ((j2 & j5) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean2 = c0Var.b3;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i6 = i9;
                                    R(10, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j2 & j4) != 0) {
                                        if (c0Var != null) {
                                            qVar = c0Var.h3;
                                        } else {
                                            qVar = null;
                                        }
                                        T(12, qVar);
                                    } else {
                                        qVar = null;
                                    }
                                    if ((j2 & j3) == 0) {
                                        z5 = false;
                                    } else {
                                        if (c0Var != null) {
                                            observableBoolean = c0Var.a3;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(13, observableBoolean);
                                        if (observableBoolean != null) {
                                            z5 = observableBoolean.b;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                    i4 = i10;
                                    uVar = uVar2;
                                    z2 = z10;
                                    nVar = nVar3;
                                } else {
                                    i6 = i9;
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                z3 = z11;
                                i5 = i8;
                                i9 = 0;
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            nVar3 = nVar2;
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z4 = z9;
                    }
                    if ((j2 & 51200) != 0) {
                        if (c0Var != null) {
                            fVar2 = c0Var.C3;
                            observableBoolean4 = c0Var.D3;
                        } else {
                            observableBoolean4 = null;
                            fVar2 = null;
                        }
                        z7 = z8;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z6 = z6;
                        z7 = z8;
                        z10 = false;
                        fVar2 = null;
                    }
                    if ((j2 & 49280) != 0) {
                        if (c0Var != null) {
                            nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                        } else {
                            nVar2 = null;
                        }
                        R(7, nVar2);
                    } else {
                        nVar2 = null;
                    }
                    if ((j2 & j7) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.Y2;
                        } else {
                            observableBoolean3 = null;
                        }
                        nVar3 = nVar2;
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        nVar3 = nVar2;
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    yVar2 = yVar3;
                }
                if ((j2 & 49216) != 0) {
                    if (c0Var != null) {
                        observableBoolean5 = c0Var.S2;
                    } else {
                        observableBoolean5 = null;
                    }
                    z4 = z9;
                    R(6, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j2 & 51200) != 0) {
                        if (c0Var != null) {
                            fVar2 = c0Var.C3;
                            observableBoolean4 = c0Var.D3;
                        } else {
                            observableBoolean4 = null;
                            fVar2 = null;
                        }
                        z7 = z8;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z6 = z6;
                        z7 = z8;
                        z10 = false;
                        fVar2 = null;
                    }
                    if ((j2 & 49280) != 0) {
                        if (c0Var != null) {
                            nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                        } else {
                            nVar2 = null;
                        }
                        R(7, nVar2);
                    } else {
                        nVar2 = null;
                    }
                    if ((j2 & j7) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.Y2;
                        } else {
                            observableBoolean3 = null;
                        }
                        nVar3 = nVar2;
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        nVar3 = nVar2;
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z4 = z9;
                }
                if ((j2 & 51200) != 0) {
                    if (c0Var != null) {
                        fVar2 = c0Var.C3;
                        observableBoolean4 = c0Var.D3;
                    } else {
                        observableBoolean4 = null;
                        fVar2 = null;
                    }
                    z7 = z8;
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z10 = observableBoolean4.b;
                    } else {
                        z10 = false;
                    }
                } else {
                    z6 = z6;
                    z7 = z8;
                    z10 = false;
                    fVar2 = null;
                }
                if ((j2 & 49280) != 0) {
                    if (c0Var != null) {
                        nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                    } else {
                        nVar2 = null;
                    }
                    R(7, nVar2);
                } else {
                    nVar2 = null;
                }
                if ((j2 & j7) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.Y2;
                    } else {
                        observableBoolean3 = null;
                    }
                    nVar3 = nVar2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    nVar3 = nVar2;
                }
                if ((j2 & j6) != 0) {
                    if (c0Var != null) {
                        aVarD4 = c0Var.d4();
                    } else {
                        aVarD4 = null;
                    }
                    z3 = z11;
                    if (aVarD4 != null) {
                        observableInt = aVarD4.f31291a;
                        observableInt2 = aVarD4.b;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    i5 = i8;
                    R(1, observableInt);
                    R(3, observableInt2);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z3 = z11;
                    i5 = i8;
                    i9 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (c0Var != null) {
                        observableBoolean2 = c0Var.b3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i6 = i9;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    i6 = i9;
                }
                if ((j2 & j4) != 0) {
                    if (c0Var != null) {
                        qVar = c0Var.h3;
                    } else {
                        qVar = null;
                    }
                    T(12, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) == 0) {
                    z5 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.a3;
                    } else {
                        observableBoolean = null;
                    }
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                i4 = i10;
                uVar = uVar2;
                z2 = z10;
                nVar = nVar3;
            } else {
                j2 = j2;
                yVar3 = null;
            }
            if ((j2 & 49184) != 0) {
                if (c0Var != null) {
                    observableBoolean6 = c0Var.F3;
                } else {
                    observableBoolean6 = null;
                }
                yVar2 = yVar3;
                R(5, observableBoolean6);
                if (observableBoolean6 != null) {
                }
                if ((j2 & 49216) != 0) {
                    if (c0Var != null) {
                        observableBoolean5 = c0Var.S2;
                    } else {
                        observableBoolean5 = null;
                    }
                    z4 = z9;
                    R(6, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j2 & 51200) != 0) {
                        if (c0Var != null) {
                            fVar2 = c0Var.C3;
                            observableBoolean4 = c0Var.D3;
                        } else {
                            observableBoolean4 = null;
                            fVar2 = null;
                        }
                        z7 = z8;
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z6 = z6;
                        z7 = z8;
                        z10 = false;
                        fVar2 = null;
                    }
                    if ((j2 & 49280) != 0) {
                        if (c0Var != null) {
                            nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                        } else {
                            nVar2 = null;
                        }
                        R(7, nVar2);
                    } else {
                        nVar2 = null;
                    }
                    if ((j2 & j7) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.Y2;
                        } else {
                            observableBoolean3 = null;
                        }
                        nVar3 = nVar2;
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j2 & j6) != 0) {
                            if (c0Var != null) {
                                aVarD4 = c0Var.d4();
                            } else {
                                aVarD4 = null;
                            }
                            z3 = z11;
                            if (aVarD4 != null) {
                                observableInt = aVarD4.f31291a;
                                observableInt2 = aVarD4.b;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            i5 = i8;
                            R(1, observableInt);
                            R(3, observableInt2);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableInt2 != null) {
                            }
                            if ((j2 & j5) != 0) {
                                if (c0Var != null) {
                                    observableBoolean2 = c0Var.b3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i6 = i9;
                                R(10, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j2 & j4) != 0) {
                                    if (c0Var != null) {
                                        qVar = c0Var.h3;
                                    } else {
                                        qVar = null;
                                    }
                                    T(12, qVar);
                                } else {
                                    qVar = null;
                                }
                                if ((j2 & j3) == 0) {
                                    z5 = false;
                                } else {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.a3;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(13, observableBoolean);
                                    if (observableBoolean != null) {
                                        z5 = observableBoolean.b;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                i4 = i10;
                                uVar = uVar2;
                                z2 = z10;
                                nVar = nVar3;
                            } else {
                                i6 = i9;
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            z3 = z11;
                            i5 = i8;
                            i9 = 0;
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        nVar3 = nVar2;
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z4 = z9;
                }
                if ((j2 & 51200) != 0) {
                    if (c0Var != null) {
                        fVar2 = c0Var.C3;
                        observableBoolean4 = c0Var.D3;
                    } else {
                        observableBoolean4 = null;
                        fVar2 = null;
                    }
                    z7 = z8;
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z10 = observableBoolean4.b;
                    } else {
                        z10 = false;
                    }
                } else {
                    z6 = z6;
                    z7 = z8;
                    z10 = false;
                    fVar2 = null;
                }
                if ((j2 & 49280) != 0) {
                    if (c0Var != null) {
                        nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                    } else {
                        nVar2 = null;
                    }
                    R(7, nVar2);
                } else {
                    nVar2 = null;
                }
                if ((j2 & j7) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.Y2;
                    } else {
                        observableBoolean3 = null;
                    }
                    nVar3 = nVar2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    nVar3 = nVar2;
                }
                if ((j2 & j6) != 0) {
                    if (c0Var != null) {
                        aVarD4 = c0Var.d4();
                    } else {
                        aVarD4 = null;
                    }
                    z3 = z11;
                    if (aVarD4 != null) {
                        observableInt = aVarD4.f31291a;
                        observableInt2 = aVarD4.b;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    i5 = i8;
                    R(1, observableInt);
                    R(3, observableInt2);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z3 = z11;
                    i5 = i8;
                    i9 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (c0Var != null) {
                        observableBoolean2 = c0Var.b3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i6 = i9;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    i6 = i9;
                }
                if ((j2 & j4) != 0) {
                    if (c0Var != null) {
                        qVar = c0Var.h3;
                    } else {
                        qVar = null;
                    }
                    T(12, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) == 0) {
                    z5 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.a3;
                    } else {
                        observableBoolean = null;
                    }
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                i4 = i10;
                uVar = uVar2;
                z2 = z10;
                nVar = nVar3;
            } else {
                yVar2 = yVar3;
            }
            if ((j2 & 49216) != 0) {
                if (c0Var != null) {
                    observableBoolean5 = c0Var.S2;
                } else {
                    observableBoolean5 = null;
                }
                z4 = z9;
                R(6, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j2 & 51200) != 0) {
                    if (c0Var != null) {
                        fVar2 = c0Var.C3;
                        observableBoolean4 = c0Var.D3;
                    } else {
                        observableBoolean4 = null;
                        fVar2 = null;
                    }
                    z7 = z8;
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z10 = observableBoolean4.b;
                    } else {
                        z10 = false;
                    }
                } else {
                    z6 = z6;
                    z7 = z8;
                    z10 = false;
                    fVar2 = null;
                }
                if ((j2 & 49280) != 0) {
                    if (c0Var != null) {
                        nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                    } else {
                        nVar2 = null;
                    }
                    R(7, nVar2);
                } else {
                    nVar2 = null;
                }
                if ((j2 & j7) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.Y2;
                    } else {
                        observableBoolean3 = null;
                    }
                    nVar3 = nVar2;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (c0Var != null) {
                            aVarD4 = c0Var.d4();
                        } else {
                            aVarD4 = null;
                        }
                        z3 = z11;
                        if (aVarD4 != null) {
                            observableInt = aVarD4.f31291a;
                            observableInt2 = aVarD4.b;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(1, observableInt);
                        R(3, observableInt2);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableInt2 != null) {
                        }
                        if ((j2 & j5) != 0) {
                            if (c0Var != null) {
                                observableBoolean2 = c0Var.b3;
                            } else {
                                observableBoolean2 = null;
                            }
                            i6 = i9;
                            R(10, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j2 & j4) != 0) {
                                if (c0Var != null) {
                                    qVar = c0Var.h3;
                                } else {
                                    qVar = null;
                                }
                                T(12, qVar);
                            } else {
                                qVar = null;
                            }
                            if ((j2 & j3) == 0) {
                                z5 = false;
                            } else {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.a3;
                                } else {
                                    observableBoolean = null;
                                }
                                R(13, observableBoolean);
                                if (observableBoolean != null) {
                                    z5 = observableBoolean.b;
                                } else {
                                    z5 = false;
                                }
                            }
                            i4 = i10;
                            uVar = uVar2;
                            z2 = z10;
                            nVar = nVar3;
                        } else {
                            i6 = i9;
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        z3 = z11;
                        i5 = i8;
                        i9 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    nVar3 = nVar2;
                }
                if ((j2 & j6) != 0) {
                    if (c0Var != null) {
                        aVarD4 = c0Var.d4();
                    } else {
                        aVarD4 = null;
                    }
                    z3 = z11;
                    if (aVarD4 != null) {
                        observableInt = aVarD4.f31291a;
                        observableInt2 = aVarD4.b;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    i5 = i8;
                    R(1, observableInt);
                    R(3, observableInt2);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z3 = z11;
                    i5 = i8;
                    i9 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (c0Var != null) {
                        observableBoolean2 = c0Var.b3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i6 = i9;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    i6 = i9;
                }
                if ((j2 & j4) != 0) {
                    if (c0Var != null) {
                        qVar = c0Var.h3;
                    } else {
                        qVar = null;
                    }
                    T(12, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) == 0) {
                    z5 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.a3;
                    } else {
                        observableBoolean = null;
                    }
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                i4 = i10;
                uVar = uVar2;
                z2 = z10;
                nVar = nVar3;
            } else {
                z4 = z9;
            }
            if ((j2 & 51200) != 0) {
                if (c0Var != null) {
                    fVar2 = c0Var.C3;
                    observableBoolean4 = c0Var.D3;
                } else {
                    observableBoolean4 = null;
                    fVar2 = null;
                }
                z7 = z8;
                R(11, observableBoolean4);
                if (observableBoolean4 != null) {
                    z10 = observableBoolean4.b;
                } else {
                    z10 = false;
                }
            } else {
                z6 = z6;
                z7 = z8;
                z10 = false;
                fVar2 = null;
            }
            if ((j2 & 49280) != 0) {
                if (c0Var != null) {
                    nVar2 = (in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a();
                } else {
                    nVar2 = null;
                }
                R(7, nVar2);
            } else {
                nVar2 = null;
            }
            if ((j2 & j7) != 0) {
                if (c0Var != null) {
                    observableBoolean3 = c0Var.Y2;
                } else {
                    observableBoolean3 = null;
                }
                nVar3 = nVar2;
                R(8, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (c0Var != null) {
                        aVarD4 = c0Var.d4();
                    } else {
                        aVarD4 = null;
                    }
                    z3 = z11;
                    if (aVarD4 != null) {
                        observableInt = aVarD4.f31291a;
                        observableInt2 = aVarD4.b;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    i5 = i8;
                    R(1, observableInt);
                    R(3, observableInt2);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (c0Var != null) {
                            observableBoolean2 = c0Var.b3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i6 = i9;
                        R(10, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j2 & j4) != 0) {
                            if (c0Var != null) {
                                qVar = c0Var.h3;
                            } else {
                                qVar = null;
                            }
                            T(12, qVar);
                        } else {
                            qVar = null;
                        }
                        if ((j2 & j3) == 0) {
                            z5 = false;
                        } else {
                            if (c0Var != null) {
                                observableBoolean = c0Var.a3;
                            } else {
                                observableBoolean = null;
                            }
                            R(13, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                        }
                        i4 = i10;
                        uVar = uVar2;
                        z2 = z10;
                        nVar = nVar3;
                    } else {
                        i6 = i9;
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    z3 = z11;
                    i5 = i8;
                    i9 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (c0Var != null) {
                        observableBoolean2 = c0Var.b3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i6 = i9;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    i6 = i9;
                }
                if ((j2 & j4) != 0) {
                    if (c0Var != null) {
                        qVar = c0Var.h3;
                    } else {
                        qVar = null;
                    }
                    T(12, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) == 0) {
                    z5 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.a3;
                    } else {
                        observableBoolean = null;
                    }
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                i4 = i10;
                uVar = uVar2;
                z2 = z10;
                nVar = nVar3;
            } else {
                nVar3 = nVar2;
            }
            if ((j2 & j6) != 0) {
                if (c0Var != null) {
                    aVarD4 = c0Var.d4();
                } else {
                    aVarD4 = null;
                }
                z3 = z11;
                if (aVarD4 != null) {
                    observableInt = aVarD4.f31291a;
                    observableInt2 = aVarD4.b;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                i5 = i8;
                R(1, observableInt);
                R(3, observableInt2);
                if (observableInt != null) {
                    i9 = observableInt.b;
                } else {
                    i9 = 0;
                }
                if (observableInt2 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (c0Var != null) {
                        observableBoolean2 = c0Var.b3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i6 = i9;
                    R(10, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (c0Var != null) {
                            qVar = c0Var.h3;
                        } else {
                            qVar = null;
                        }
                        T(12, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j2 & j3) == 0) {
                        z5 = false;
                    } else {
                        if (c0Var != null) {
                            observableBoolean = c0Var.a3;
                        } else {
                            observableBoolean = null;
                        }
                        R(13, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                    }
                    i4 = i10;
                    uVar = uVar2;
                    z2 = z10;
                    nVar = nVar3;
                } else {
                    i6 = i9;
                }
                if ((j2 & j4) != 0) {
                    if (c0Var != null) {
                        qVar = c0Var.h3;
                    } else {
                        qVar = null;
                    }
                    T(12, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) == 0) {
                    z5 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.a3;
                    } else {
                        observableBoolean = null;
                    }
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                i4 = i10;
                uVar = uVar2;
                z2 = z10;
                nVar = nVar3;
            } else {
                z3 = z11;
                i5 = i8;
                i9 = 0;
            }
            if ((j2 & j5) != 0) {
                if (c0Var != null) {
                    observableBoolean2 = c0Var.b3;
                } else {
                    observableBoolean2 = null;
                }
                i6 = i9;
                R(10, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j4) != 0) {
                    if (c0Var != null) {
                        qVar = c0Var.h3;
                    } else {
                        qVar = null;
                    }
                    T(12, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & j3) == 0) {
                    z5 = false;
                } else {
                    if (c0Var != null) {
                        observableBoolean = c0Var.a3;
                    } else {
                        observableBoolean = null;
                    }
                    R(13, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    } else {
                        z5 = false;
                    }
                }
                i4 = i10;
                uVar = uVar2;
                z2 = z10;
                nVar = nVar3;
            } else {
                i6 = i9;
            }
            if ((j2 & j4) != 0) {
                if (c0Var != null) {
                    qVar = c0Var.h3;
                } else {
                    qVar = null;
                }
                T(12, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j3) == 0) {
                z5 = false;
            } else {
                if (c0Var != null) {
                    observableBoolean = c0Var.a3;
                } else {
                    observableBoolean = null;
                }
                R(13, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                } else {
                    z5 = false;
                }
            }
            i4 = i10;
            uVar = uVar2;
            z2 = z10;
            nVar = nVar3;
        } else {
            j2 = j2;
            j3 = 57344;
            j4 = 53248;
            j5 = 50176;
            j6 = 49162;
            j7 = 49408;
            z = false;
            i2 = 0;
            z2 = false;
            z3 = false;
            i3 = 0;
            i4 = 0;
            nVar = null;
            zBooleanValue = false;
            fVar = null;
            uVar = null;
            map = null;
            bVar = null;
            cVar = null;
            yVar = null;
            aVar = null;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            i5 = 0;
            i6 = 0;
            fVar2 = null;
            qVar = null;
            yVar2 = null;
        }
        if ((j2 & j7) != 0) {
            i7 = i3;
            com.facebook.appevents.c.z0(this.w, z3);
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z3);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(96, Boolean.valueOf(z3));
            }
            if ((j2 & 49280) != 0 && this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, nVar);
            }
            if ((j2 & j5) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.o0(this.y, z);
            }
            if ((j2 & 49152) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.y, fVar);
                in.swiggy.android.mvvm.bindingadapters.b.C0(this.y, uVar);
                in.swiggy.android.mvvm.bindingadapters.b.x0(this.y, cVar);
                in.swiggy.android.mvvm.bindingadapters.b.F0(this.y, bVar);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, zBooleanValue, aVar, null, 0, 0, null, false, null);
                in.swiggy.android.menu.header.s.I(this.z, yVar);
            }
            if ((j2 & j3) != 0) {
                swiggyCommonRecyclerView = this.y;
                if (z5) {
                    swiggyCommonRecyclerView.C0();
                }
            }
            if ((j2 & 49153) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.B0(this.y, i2);
            }
            if ((j2 & 51200) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.q0(this.y, z2);
                in.swiggy.android.mxn.bindingadapters.w.u(this.y, fVar2, z2);
            }
            if ((j2 & j4) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
            }
            if ((j2 & 49168) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.t0(this.y, yVar2, z7);
            }
            if ((j2 & 49668) != 0) {
                in.swiggy.android.foodcartcommons.services.c.R(this.y, i5, i7);
            }
            if ((j2 & 49184) != 0) {
                in.swiggy.android.menu.header.s.J(this.z, z4);
            }
            if ((j2 & 49216) != 0) {
                com.facebook.appevents.c.z0(this.z, z6);
            }
            if ((j2 & j6) != 0) {
                com.facebook.appevents.c.p0(this.z, i6, i4);
            }
            zVar = (androidx.databinding.z) this.x.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        i7 = i3;
        if ((j2 & 49280) != 0) {
            ((androidx.databinding.z) this.x.b).N(225, nVar);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.o0(this.y, z);
        }
        if ((j2 & 49152) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.y, fVar);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.y, uVar);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.y, cVar);
            in.swiggy.android.mvvm.bindingadapters.b.F0(this.y, bVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, zBooleanValue, aVar, null, 0, 0, null, false, null);
            in.swiggy.android.menu.header.s.I(this.z, yVar);
        }
        if ((j2 & j3) != 0) {
            swiggyCommonRecyclerView = this.y;
            if (z5) {
                swiggyCommonRecyclerView.C0();
            }
        }
        if ((j2 & 49153) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0(this.y, i2);
        }
        if ((j2 & 51200) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.y, z2);
            in.swiggy.android.mxn.bindingadapters.w.u(this.y, fVar2, z2);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if ((j2 & 49168) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.t0(this.y, yVar2, z7);
        }
        if ((j2 & 49668) != 0) {
            in.swiggy.android.foodcartcommons.services.c.R(this.y, i5, i7);
        }
        if ((j2 & 49184) != 0) {
            in.swiggy.android.menu.header.s.J(this.z, z4);
        }
        if ((j2 & 49216) != 0) {
            com.facebook.appevents.c.z0(this.z, z6);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.p0(this.z, i6, i4);
        }
        zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 32768L;
        }
        C();
    }
}
