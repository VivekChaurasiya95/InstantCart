package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mxn.GridWidgetOutline;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends x {
    public static final androidx.work.impl.model.z O;
    public static final SparseIntArray P;
    public final LinearLayout L;
    public y M;
    public long N;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(14);
        O = zVar;
        zVar.Q(5, new String[]{"card_header_dynamic_image_dls", "grid_card_recycler_dls"}, new int[]{10, 11}, new int[]{in.swiggy.android.widget.commons.g.card_header_dynamic_image_dls, in.swiggy.android.mxn.l.grid_card_recycler_dls});
        zVar.Q(6, new String[]{"card_header_dls"}, new int[]{9}, new int[]{in.swiggy.android.widget.commons.g.card_header_dls});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.grid_footer_stub, 12);
        sparseIntArray.put(in.swiggy.android.mxn.k.dineout_foreground_image_stub, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, O, P);
        super(gVar, view, new androidx.compose.runtime.internal.b((ViewStub) objArrX[13]), (ImageView) objArrX[7], new androidx.compose.runtime.internal.b((ViewStub) objArrX[12]), (in.swiggy.android.widget.commons.databinding.c) objArrX[9], (in.swiggy.android.widget.commons.databinding.d) objArrX[10], (u) objArrX[11], (ImageView) objArrX[4], (FrameLayout) objArrX[6], (View) objArrX[8], (View) objArrX[1], (LinearLayout) objArrX[0], (LinearLayout) objArrX[2], (GridWidgetOutline) objArrX[3]);
        this.N = -1L;
        this.w.f6555e = this;
        this.x.setTag(null);
        this.y.f6555e = this;
        in.swiggy.android.widget.commons.databinding.c cVar = this.z;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        in.swiggy.android.widget.commons.databinding.d dVar = this.A;
        if (dVar != null) {
            dVar.f10148k = this;
        }
        u uVar = this.B;
        if (uVar != null) {
            uVar.f10148k = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        this.L = linearLayout;
        linearLayout.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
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
                    this.N |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 256;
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
        this.z.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.nativemxn.u) obj);
        return true;
    }

    @Override // in.swiggy.android.mxn.databinding.x
    public final void Z(in.swiggy.android.mxn.grid.nativemxn.u uVar) {
        this.J = uVar;
        synchronized (this) {
            this.N |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0299  */
    /* JADX WARN: Code duplicated, block: B:101:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02df  */
    /* JADX WARN: Code duplicated, block: B:63:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0236  */
    /* JADX WARN: Code duplicated, block: B:66:0x023b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0243  */
    /* JADX WARN: Code duplicated, block: B:70:0x0246  */
    /* JADX WARN: Code duplicated, block: B:74:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0253  */
    /* JADX WARN: Code duplicated, block: B:76:0x0256  */
    /* JADX WARN: Code duplicated, block: B:78:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x025b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0264  */
    /* JADX WARN: Code duplicated, block: B:82:0x0267  */
    /* JADX WARN: Code duplicated, block: B:85:0x0273 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0275  */
    /* JADX WARN: Code duplicated, block: B:87:0x0278  */
    /* JADX WARN: Code duplicated, block: B:90:0x027f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0282  */
    /* JADX WARN: Code duplicated, block: B:94:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x028b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0292  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int iIntValue;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        int i2;
        boolean z;
        int i3;
        y yVar;
        String str;
        int iIntValue2;
        int i4;
        int i5;
        in.swiggy.android.widget.commons.cardheader.b bVar;
        int i6;
        boolean z2;
        String strD;
        boolean z3;
        boolean z4;
        int i7;
        boolean z5;
        boolean z6;
        ObservableFloat observableFloat;
        int i8;
        int i9;
        boolean z7;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean zBooleanValue;
        int i14;
        boolean z8;
        boolean z9;
        int i15;
        int i16;
        int i17;
        boolean z10;
        int iF;
        in.swiggy.android.mxn.grid.utils.a aVar;
        in.swiggy.android.mxn.grid.basevm.b bVar2;
        in.swiggy.android.mxn.f fVar;
        int iF2;
        int i18;
        in.swiggy.android.mxn.grid.utils.a aVar2;
        y yVar2;
        int iIntValue3;
        boolean z11;
        boolean z12;
        int iIntValue4;
        String str2;
        int iIntValue5;
        boolean z13;
        int i19;
        int iIntValue6;
        int i20;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        in.swiggy.android.widget.commons.cardheader.b bVar3;
        int i21;
        int i22;
        int i23;
        ObservableFloat observableFloat2;
        ObservableFloat observableFloat3;
        boolean z14;
        long j8;
        long j9;
        boolean z15;
        long j10;
        ObservableField observableField;
        Integer num;
        ObservableBoolean observableBoolean;
        boolean z16;
        ObservableInt observableInt;
        in.swiggy.android.widget.commons.cardheader.b bVar4;
        in.swiggy.android.mxn.f fVar2;
        boolean z17;
        synchronized (this) {
            j2 = this.N;
            this.N = 0L;
        }
        in.swiggy.android.mxn.grid.nativemxn.u uVar = this.J;
        if ((2028 & j2) != 0) {
            long j11 = j2 & 1536;
            if (j11 != 0) {
                if (uVar != null) {
                    iIntValue4 = ((Number) uVar.Y.getF87262a()).intValue();
                    j3 = 1664;
                    iIntValue2 = ((Number) uVar.g1.getF87262a()).intValue();
                    aVar = (in.swiggy.android.mxn.grid.utils.a) uVar.P2.getF87262a();
                    j4 = 2048;
                    str2 = (String) uVar.O2.getF87262a();
                    iIntValue5 = ((Number) uVar.c0.getF87262a()).intValue();
                    j5 = 4096;
                    z13 = uVar.r4;
                    z2 = uVar.h2;
                    j6 = 1568;
                    strD = ((in.swiggy.android.mxn.grid.utils.a) uVar.P2.getF87262a()).d();
                    iIntValue3 = ((Number) uVar.W.getF87262a()).intValue();
                    int iIntValue10 = ((Number) uVar.C0.getF87262a()).intValue();
                    z12 = uVar.t4;
                    int iIntValue11 = ((Number) uVar.A0.getF87262a()).intValue();
                    in.swiggy.android.mxn.f fVar3 = uVar.U3;
                    i7 = iIntValue11;
                    iIntValue = ((Number) uVar.c1.getF87262a()).intValue();
                    i19 = uVar.A4;
                    z5 = uVar.s4;
                    iIntValue6 = ((Number) uVar.Z.getF87262a()).intValue();
                    i20 = uVar.B4;
                    bVar2 = uVar.Q2;
                    iIntValue7 = ((Number) uVar.p1.getF87262a()).intValue();
                    iIntValue8 = ((Number) uVar.X.getF87262a()).intValue();
                    i16 = uVar.z4;
                    iIntValue9 = ((Number) uVar.e1.getF87262a()).intValue();
                    bVar3 = uVar.F4;
                    gVar = uVar.Z1;
                    zBooleanValue = ((Boolean) uVar.x1.getF87262a()).booleanValue();
                    BusinessLine businessLine = uVar.r;
                    BusinessLine businessLine2 = BusinessLine.DigitalMenu;
                    i22 = iIntValue10;
                    boolean z18 = businessLine != businessLine2 && uVar.N2;
                    z8 = businessLine == businessLine2 && uVar.N2;
                    int i24 = uVar.y4;
                    int iIntValue12 = ((Number) uVar.p0.getF87262a()).intValue();
                    i17 = i24;
                    bVar4 = uVar.G4;
                    boolean z19 = z18;
                    i23 = iIntValue12;
                    fVar2 = fVar3;
                    z17 = z19;
                } else {
                    j3 = 1664;
                    j4 = 2048;
                    j5 = 4096;
                    j6 = 1568;
                    bVar4 = null;
                    fVar2 = null;
                    i23 = 0;
                    iIntValue3 = 0;
                    z12 = false;
                    iIntValue4 = 0;
                    iIntValue2 = 0;
                    aVar = null;
                    str2 = null;
                    iIntValue5 = 0;
                    z13 = false;
                    z2 = false;
                    strD = null;
                    i7 = 0;
                    iIntValue = 0;
                    i19 = 0;
                    z5 = false;
                    iIntValue6 = 0;
                    i20 = 0;
                    bVar2 = null;
                    iIntValue7 = 0;
                    iIntValue8 = 0;
                    i16 = 0;
                    iIntValue9 = 0;
                    bVar3 = null;
                    gVar = null;
                    zBooleanValue = false;
                    z17 = false;
                    z8 = false;
                    i22 = 0;
                    i17 = 0;
                }
                if (j11 != 0) {
                    j2 |= z17 ? 16384L : 8192L;
                }
                z11 = !z12;
                i21 = z17 ? 0 : 8;
                fVar = fVar2;
                if (bVar4 != null) {
                    y yVar3 = this.M;
                    if (yVar3 == null) {
                        yVar3 = new y(0);
                        this.M = yVar3;
                    }
                    yVar3.b = bVar4;
                    yVar2 = yVar3;
                    j2 = j2;
                } else {
                    i23 = i23;
                    j2 = j2;
                    yVar2 = null;
                }
            } else {
                j3 = 1664;
                j4 = 2048;
                j5 = 4096;
                j6 = 1568;
                yVar2 = null;
                iIntValue3 = 0;
                z11 = false;
                z12 = false;
                iIntValue4 = 0;
                iIntValue2 = 0;
                aVar = null;
                str2 = null;
                iIntValue5 = 0;
                z13 = false;
                z2 = false;
                strD = null;
                i7 = 0;
                iIntValue = 0;
                i19 = 0;
                z5 = false;
                iIntValue6 = 0;
                i20 = 0;
                bVar2 = null;
                iIntValue7 = 0;
                iIntValue8 = 0;
                i16 = 0;
                iIntValue9 = 0;
                bVar3 = null;
                gVar = null;
                zBooleanValue = false;
                i21 = 0;
                z8 = false;
                i22 = 0;
                i17 = 0;
                fVar = null;
                i23 = 0;
            }
            if ((j2 & 1540) != 0) {
                if (uVar != null) {
                    observableFloat2 = uVar.n4;
                    z9 = uVar.q4;
                } else {
                    observableFloat2 = null;
                    z9 = false;
                }
                R(2, observableFloat2);
            } else {
                observableFloat2 = null;
                z9 = false;
            }
            if ((j2 & 1544) != 0) {
                ObservableBoolean observableBoolean2 = uVar != null ? uVar.V : null;
                observableFloat3 = observableFloat2;
                R(3, observableBoolean2);
                z14 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j2 & 1600) != 0) {
                    if (uVar != null) {
                        observableInt = uVar.d2;
                    } else {
                        observableInt = null;
                    }
                    z10 = z14;
                    R(6, observableInt);
                    int i25 = observableInt != null ? observableInt.b : 0;
                    j8 = j2 & j6;
                    i15 = i25;
                    if (j8 != 0) {
                        if (uVar != null) {
                            z16 = uVar.M2;
                        } else {
                            z16 = false;
                        }
                        if (j8 != 0) {
                            if (z16) {
                                j2 |= j5;
                            } else {
                                j2 |= j4;
                            }
                        }
                        long j12 = j2;
                        z15 = z16;
                        j9 = j12;
                    } else {
                        j9 = j2;
                        z15 = false;
                    }
                    j10 = j9;
                    if ((j9 & j3) == 0) {
                        z4 = false;
                    } else {
                        if (uVar != null) {
                            observableBoolean = uVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j10 & 1792) != 0) {
                        if (uVar != null) {
                            observableField = uVar.K2;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    i4 = iIntValue3;
                    i13 = iIntValue5;
                    z = z15;
                    i10 = iIntValue6;
                    i8 = i20;
                    bVar = bVar3;
                    i12 = i23;
                    observableFloat = observableFloat3;
                    z6 = z12;
                    z3 = z13;
                    i6 = i21;
                    yVar = yVar2;
                    i2 = iIntValue7;
                    i14 = iIntValue8;
                    z7 = z11;
                    i9 = i19;
                    i3 = iIntValue9;
                    j7 = j10;
                    i11 = iIntValue4;
                    str = str2;
                    i5 = i22;
                } else {
                    z10 = z14;
                }
                j8 = j2 & j6;
                i15 = i25;
                if (j8 != 0) {
                    if (uVar != null) {
                        z16 = uVar.M2;
                    } else {
                        z16 = false;
                    }
                    if (j8 != 0) {
                        if (z16) {
                            j2 |= j5;
                        } else {
                            j2 |= j4;
                        }
                    }
                    long j13 = j2;
                    z15 = z16;
                    j9 = j13;
                } else {
                    j9 = j2;
                    z15 = false;
                }
                j10 = j9;
                if ((j9 & j3) == 0) {
                    z4 = false;
                } else {
                    if (uVar != null) {
                        observableBoolean = uVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j10 & 1792) != 0) {
                    if (uVar != null) {
                        observableField = uVar.K2;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                i4 = iIntValue3;
                i13 = iIntValue5;
                z = z15;
                i10 = iIntValue6;
                i8 = i20;
                bVar = bVar3;
                i12 = i23;
                observableFloat = observableFloat3;
                z6 = z12;
                z3 = z13;
                i6 = i21;
                yVar = yVar2;
                i2 = iIntValue7;
                i14 = iIntValue8;
                z7 = z11;
                i9 = i19;
                i3 = iIntValue9;
                j7 = j10;
                i11 = iIntValue4;
                str = str2;
                i5 = i22;
            } else {
                observableFloat3 = observableFloat2;
            }
            if ((j2 & 1600) != 0) {
                if (uVar != null) {
                    observableInt = uVar.d2;
                } else {
                    observableInt = null;
                }
                z10 = z14;
                R(6, observableInt);
                if (observableInt != null) {
                }
                j8 = j2 & j6;
                i15 = i25;
                if (j8 != 0) {
                    if (uVar != null) {
                        z16 = uVar.M2;
                    } else {
                        z16 = false;
                    }
                    if (j8 != 0) {
                        if (z16) {
                            j2 |= j5;
                        } else {
                            j2 |= j4;
                        }
                    }
                    long j14 = j2;
                    z15 = z16;
                    j9 = j14;
                } else {
                    j9 = j2;
                    z15 = false;
                }
                j10 = j9;
                if ((j9 & j3) == 0) {
                    z4 = false;
                } else {
                    if (uVar != null) {
                        observableBoolean = uVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
                if ((j10 & 1792) != 0) {
                    if (uVar != null) {
                        observableField = uVar.K2;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                i4 = iIntValue3;
                i13 = iIntValue5;
                z = z15;
                i10 = iIntValue6;
                i8 = i20;
                bVar = bVar3;
                i12 = i23;
                observableFloat = observableFloat3;
                z6 = z12;
                z3 = z13;
                i6 = i21;
                yVar = yVar2;
                i2 = iIntValue7;
                i14 = iIntValue8;
                z7 = z11;
                i9 = i19;
                i3 = iIntValue9;
                j7 = j10;
                i11 = iIntValue4;
                str = str2;
                i5 = i22;
            } else {
                z10 = z14;
            }
            j8 = j2 & j6;
            i15 = i25;
            if (j8 != 0) {
                if (uVar != null) {
                    z16 = uVar.M2;
                } else {
                    z16 = false;
                }
                if (j8 != 0) {
                    if (z16) {
                        j2 |= j5;
                    } else {
                        j2 |= j4;
                    }
                }
                long j15 = j2;
                z15 = z16;
                j9 = j15;
            } else {
                j9 = j2;
                z15 = false;
            }
            j10 = j9;
            if ((j9 & j3) == 0) {
                z4 = false;
            } else {
                if (uVar != null) {
                    observableBoolean = uVar.c2;
                } else {
                    observableBoolean = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
            if ((j10 & 1792) != 0) {
                if (uVar != null) {
                    observableField = uVar.K2;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            i4 = iIntValue3;
            i13 = iIntValue5;
            z = z15;
            i10 = iIntValue6;
            i8 = i20;
            bVar = bVar3;
            i12 = i23;
            observableFloat = observableFloat3;
            z6 = z12;
            z3 = z13;
            i6 = i21;
            yVar = yVar2;
            i2 = iIntValue7;
            i14 = iIntValue8;
            z7 = z11;
            i9 = i19;
            i3 = iIntValue9;
            j7 = j10;
            i11 = iIntValue4;
            str = str2;
            i5 = i22;
        } else {
            j3 = 1664;
            j4 = 2048;
            j5 = 4096;
            j6 = 1568;
            j7 = j2;
            iIntValue = 0;
            gVar = null;
            i2 = 0;
            z = false;
            i3 = 0;
            yVar = null;
            str = null;
            iIntValue2 = 0;
            i4 = 0;
            i5 = 0;
            bVar = null;
            i6 = 0;
            z2 = false;
            strD = null;
            z3 = false;
            z4 = false;
            i7 = 0;
            z5 = false;
            z6 = false;
            observableFloat = null;
            i8 = 0;
            i9 = 0;
            z7 = false;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            zBooleanValue = false;
            i14 = 0;
            z8 = false;
            z9 = false;
            i15 = 0;
            i16 = 0;
            i17 = 0;
            z10 = false;
            iF = 0;
            aVar = null;
            bVar2 = null;
            fVar = null;
        }
        if ((j7 & j4) != 0) {
            ObservableField observableField2 = uVar != null ? uVar.L2 : null;
            R(5, observableField2);
            iF2 = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
        } else {
            iF2 = 0;
        }
        int i26 = ((j7 & j5) > 0L ? 1 : ((j7 & j5) == 0L ? 0 : -1));
        int i27 = ((j7 & j6) > 0L ? 1 : ((j7 & j6) == 0L ? 0 : -1));
        if (i27 == 0 || z) {
            iF2 = 0;
        }
        if ((j7 & 1536) != 0) {
            i18 = i27;
            kotlin.jvm.internal.m.d(this.x, i6);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, strD);
            this.z.Z(bVar);
            this.z.d0(Boolean.valueOf(z6));
            this.z.e0(Boolean.valueOf(z3));
            this.z.f0(gVar);
            this.A.Z(bVar);
            this.A.a0(Boolean.valueOf(z6));
            this.A.c0(Boolean.valueOf(z5));
            this.A.d0(gVar);
            this.B.a0(uVar);
            in.swiggy.android.mxn.bindingadapters.c0.e(this.L, z2, uVar, yVar);
            com.facebook.appevents.c.z0(this.C, z);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.C, str);
            com.facebook.appevents.c.k0(this.E, i5);
            in.swiggy.android.mvvm.bindingadapters.b.A0(this.E, iIntValue2);
            in.swiggy.android.mvvm.bindingadapters.b.z0(this.E, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.T(this.E, iIntValue);
            androidx.compose.foundation.text.contextmenu.internal.z.S(this.E, i3);
            com.facebook.appevents.c.r0(this.E, Boolean.valueOf(zBooleanValue), Integer.valueOf(i7), Integer.valueOf(i5));
            this.F.setBackgroundColor(i4);
            com.facebook.appevents.c.k0(this.F, i14);
            in.swiggy.android.mvvm.bindingadapters.b.A0(this.F, i13);
            in.swiggy.android.mvvm.bindingadapters.b.z0(this.F, i12);
            androidx.compose.foundation.text.contextmenu.internal.z.T(this.F, i11);
            androidx.compose.foundation.text.contextmenu.internal.z.S(this.F, i10);
            com.facebook.appevents.c.Q(this.G, z7);
            in.swiggy.android.network.interceptors.v.E(this.H, i17);
            in.swiggy.android.network.interceptors.v.F(this.H, i16);
            in.swiggy.android.network.interceptors.v.B(this.H, i9);
            in.swiggy.android.network.interceptors.v.A(this.H, i8);
            this.I.setDataModel(fVar);
            GridWidgetOutline gridWidgetOutline = this.I;
            gridWidgetOutline.getClass();
            int i28 = in.swiggy.android.mxn.k.dineout_foreground_image;
            View viewFindViewById = gridWidgetOutline.findViewById(i28);
            ViewStub viewStub = (ViewStub) gridWidgetOutline.findViewById(in.swiggy.android.mxn.k.dineout_foreground_image_stub);
            if (z8 && (aVar2 = aVar) != null) {
                if (viewStub != null) {
                    try {
                        androidx.databinding.z zVarA = androidx.databinding.h.a(viewStub.inflate());
                        if (zVarA != null) {
                            zVarA.N(67, aVar2);
                            zVarA.j();
                        }
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.e("DineoutForeground", "Error inflating: " + e2.getMessage());
                    }
                }
                View viewFindViewById2 = gridWidgetOutline.findViewById(i28);
                in.swiggy.android.mxn.grid.basevm.b bVar5 = bVar2;
                if (bVar5 != null && aVar2.c() != null && viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new in.swiggy.android.dogallery.ui.a(bVar5, 18));
                }
            } else if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        } else {
            i18 = i27;
        }
        if ((j7 & j3) != 0) {
            this.z.c0(Boolean.valueOf(z4));
        }
        if ((j7 & 1600) != 0) {
            this.B.Z(Integer.valueOf(i15));
        }
        if (i18 != 0) {
            this.L.setBackgroundColor(iF2);
        }
        if ((j7 & 1540) != 0) {
            FrameLayout frameLayout = this.D;
            int i29 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            frameLayout.getClass();
            observableFloat.getClass();
            int i30 = in.swiggy.android.mxn.bindingadapters.c0.b;
            Object tag = frameLayout.getTag(i30);
            ObservableFloat observableFloat4 = tag instanceof ObservableFloat ? (ObservableFloat) tag : null;
            int i31 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            Object tag2 = frameLayout.getTag(i31);
            androidx.databinding.m mVar = tag2 instanceof androidx.databinding.m ? (androidx.databinding.m) tag2 : null;
            if (z9) {
                ObservableFloat observableFloat5 = observableFloat;
                if (observableFloat4 != observableFloat5 || mVar == null) {
                    if (mVar != null && observableFloat4 != null) {
                        observableFloat4.y3(mVar);
                    }
                    in.swiggy.android.composer.common.m mVar2 = new in.swiggy.android.composer.common.m(11, frameLayout, observableFloat5);
                    observableFloat5.z(mVar2);
                    frameLayout.setTag(i31, mVar2);
                    frameLayout.setTag(i30, observableFloat5);
                }
                float f2 = observableFloat5.b;
                frameLayout.setAlpha(f2);
                frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
                frameLayout.setVisibility(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : 4);
            } else {
                if (mVar != null && observableFloat4 != null) {
                    observableFloat4.y3(mVar);
                }
                frameLayout.setTag(i31, null);
                frameLayout.setTag(i30, null);
                frameLayout.setAlpha(1.0f);
                frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
                frameLayout.setVisibility(0);
            }
        }
        if ((j7 & 1544) != 0) {
            boolean z20 = z10;
            com.facebook.appevents.c.z0(this.E, z20);
            com.facebook.appevents.c.z0(this.F, z20);
        }
        if ((j7 & 1792) != 0) {
            this.G.setBackgroundColor(iF);
        }
        this.z.h();
        this.A.h();
        this.B.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.N != 0) {
                    return true;
                }
                return this.z.p() || this.A.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.N = FileUtils.ONE_KB;
        }
        this.z.t();
        this.A.t();
        this.B.t();
        C();
    }
}
