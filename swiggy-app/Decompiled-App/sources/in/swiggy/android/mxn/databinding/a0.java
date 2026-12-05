package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.mxn.GridWidgetOutline;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public final View A;
    public final View B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final GridWidgetOutline E;
    public in.swiggy.android.mxn.grid.nativemxn.x F;
    public final LinearLayout G;
    public long H;
    public final in.swiggy.android.widget.commons.databinding.c w;
    public final in.swiggy.android.widget.commons.databinding.d x;
    public final v y;
    public final ImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        I = zVar;
        zVar.Q(5, new String[]{"card_header_dls", "card_header_dynamic_image_dls", "grid_card_viewpager_dls"}, new int[]{7, 8, 9}, new int[]{in.swiggy.android.widget.commons.g.card_header_dls, in.swiggy.android.widget.commons.g.card_header_dynamic_image_dls, in.swiggy.android.mxn.l.grid_card_viewpager_dls});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, I, null);
        in.swiggy.android.widget.commons.databinding.c cVar = (in.swiggy.android.widget.commons.databinding.c) objArrX[7];
        in.swiggy.android.widget.commons.databinding.d dVar = (in.swiggy.android.widget.commons.databinding.d) objArrX[8];
        v vVar = (v) objArrX[9];
        ImageView imageView = (ImageView) objArrX[4];
        View view2 = (View) objArrX[6];
        View view3 = (View) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[2];
        GridWidgetOutline gridWidgetOutline = (GridWidgetOutline) objArrX[3];
        this.w = cVar;
        this.x = dVar;
        this.y = vVar;
        this.z = imageView;
        this.A = view2;
        this.B = view3;
        this.C = linearLayout;
        this.D = linearLayout2;
        this.E = gridWidgetOutline;
        this.H = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (dVar != null) {
            dVar.f10148k = this;
        }
        if (vVar != null) {
            vVar.f10148k = this;
        }
        LinearLayout linearLayout3 = (LinearLayout) objArrX[5];
        this.G = linearLayout3;
        linearLayout3.setTag(null);
        imageView.setTag(null);
        view2.setTag(null);
        view3.setTag(null);
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
        gridWidgetOutline.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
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
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.mxn.grid.nativemxn.x) obj;
        synchronized (this) {
            this.H |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0194  */
    /* JADX WARN: Code duplicated, block: B:32:0x0199  */
    /* JADX WARN: Code duplicated, block: B:35:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0203  */
    /* JADX WARN: Code duplicated, block: B:70:0x023f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        in.swiggy.android.widget.commons.cardheader.b bVar;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        String str;
        in.swiggy.android.mxn.f fVar;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int iIntValue;
        int i7;
        int i8;
        int iIntValue2;
        int i9;
        boolean z2;
        boolean z3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z4;
        boolean z5;
        int i16;
        boolean z6;
        long j9;
        int iF;
        boolean z7;
        int iF2;
        String str2;
        in.swiggy.android.widget.commons.cardheader.b bVar2;
        in.swiggy.android.widget.commons.cardheader.g gVar2;
        boolean z8;
        int iIntValue3;
        int i17;
        int iIntValue4;
        int iIntValue5;
        boolean z9;
        int i18;
        boolean z10;
        int i19;
        long j10;
        long j11;
        boolean z11;
        long j12;
        ObservableField observableField;
        Integer num;
        ObservableBoolean observableBoolean;
        boolean z12;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.H;
            j3 = 0;
            this.H = 0L;
        }
        in.swiggy.android.mxn.grid.nativemxn.x xVar = this.F;
        int i20 = 0;
        if ((1012 & j2) != 0) {
            if ((j2 & 768) != 0) {
                if (xVar != null) {
                    int i21 = xVar.w2;
                    int iIntValue6 = ((Number) xVar.Y.getF87262a()).intValue();
                    int iIntValue7 = ((Number) xVar.g1.getF87262a()).intValue();
                    j4 = 896;
                    int i22 = xVar.v2;
                    String str3 = (String) xVar.O2.getF87262a();
                    j5 = 832;
                    int iIntValue8 = ((Number) xVar.c0.getF87262a()).intValue();
                    int i23 = xVar.x2;
                    j6 = FileUtils.ONE_KB;
                    int iIntValue9 = ((Number) xVar.W.getF87262a()).intValue();
                    int iIntValue10 = ((Number) xVar.C0.getF87262a()).intValue();
                    j7 = 2048;
                    int iIntValue11 = ((Number) xVar.A0.getF87262a()).intValue();
                    boolean z13 = xVar.f2;
                    j8 = 784;
                    in.swiggy.android.mxn.f fVar2 = xVar.U3;
                    int iIntValue12 = ((Number) xVar.c1.getF87262a()).intValue();
                    int i24 = xVar.y2;
                    i4 = iIntValue12;
                    iIntValue4 = ((Number) xVar.Z.getF87262a()).intValue();
                    boolean z14 = xVar.g2;
                    iIntValue2 = ((Number) xVar.p1.getF87262a()).intValue();
                    iIntValue = ((Number) xVar.X.getF87262a()).intValue();
                    iIntValue5 = ((Number) xVar.e1.getF87262a()).intValue();
                    bVar2 = xVar.F4;
                    gVar2 = xVar.Z1;
                    z9 = xVar.e2;
                    iIntValue3 = ((Number) xVar.p0.getF87262a()).intValue();
                    z8 = z14;
                    fVar = fVar2;
                    z2 = z13;
                    i3 = iIntValue11;
                    i2 = iIntValue10;
                    i9 = iIntValue9;
                    i11 = i23;
                    i8 = iIntValue8;
                    str2 = str3;
                    i13 = i22;
                    i12 = i21;
                    i17 = iIntValue7;
                    i15 = iIntValue6;
                    i10 = i24;
                } else {
                    j4 = 896;
                    j5 = 832;
                    j6 = FileUtils.ONE_KB;
                    j7 = 2048;
                    j8 = 784;
                    str2 = null;
                    fVar = null;
                    bVar2 = null;
                    gVar2 = null;
                    z8 = false;
                    iIntValue3 = 0;
                    i10 = 0;
                    i15 = 0;
                    i17 = 0;
                    i12 = 0;
                    i13 = 0;
                    i8 = 0;
                    i11 = 0;
                    i9 = 0;
                    i2 = 0;
                    i3 = 0;
                    z2 = false;
                    i4 = 0;
                    iIntValue4 = 0;
                    iIntValue2 = 0;
                    iIntValue = 0;
                    iIntValue5 = 0;
                    z9 = false;
                }
                z6 = !z8;
            } else {
                j2 = j2;
                j3 = 0;
                j4 = 896;
                j5 = 832;
                j6 = FileUtils.ONE_KB;
                j7 = 2048;
                j8 = 784;
                str2 = null;
                fVar = null;
                bVar2 = null;
                gVar2 = null;
                z8 = false;
                iIntValue3 = 0;
                i10 = 0;
                i15 = 0;
                i17 = 0;
                i12 = 0;
                i13 = 0;
                i8 = 0;
                i11 = 0;
                i9 = 0;
                i2 = 0;
                i3 = 0;
                z2 = false;
                i4 = 0;
                iIntValue4 = 0;
                iIntValue2 = 0;
                iIntValue = 0;
                iIntValue5 = 0;
                z9 = false;
                z6 = false;
            }
            if ((j2 & 772) != j3) {
                z4 = z8;
                ObservableBoolean observableBoolean2 = xVar != null ? xVar.V : null;
                i18 = iIntValue3;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z10 = observableBoolean2.b;
                }
                if ((j2 & 800) != j3) {
                    if (xVar != null) {
                        observableInt = xVar.d2;
                    } else {
                        observableInt = null;
                    }
                    z3 = z10;
                    R(5, observableInt);
                    if (observableInt != null) {
                        i19 = observableInt.b;
                    }
                    j10 = j2 & j8;
                    i16 = i19;
                    if (j10 != j3) {
                        if (xVar != null) {
                            z12 = xVar.M2;
                        } else {
                            z12 = false;
                        }
                        if (j10 != j3) {
                            if (z12) {
                                j2 |= j7;
                            } else {
                                j2 |= j6;
                            }
                        }
                        long j13 = j2;
                        z11 = z12;
                        j11 = j13;
                    } else {
                        j11 = j2;
                        z11 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) == j3) {
                        z7 = false;
                    } else {
                        if (xVar != null) {
                            observableBoolean = xVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z7 = observableBoolean.b;
                        } else {
                            z7 = false;
                        }
                    }
                    if ((j12 & j4) != j3) {
                        if (xVar != null) {
                            observableField = xVar.K2;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        boolean z15 = z11;
                        iF = androidx.databinding.z.F(num);
                        z = z15;
                        bVar = bVar2;
                        gVar = gVar2;
                        i7 = iIntValue5;
                    } else {
                        bVar = bVar2;
                        gVar = gVar2;
                        i7 = iIntValue5;
                        z = z11;
                        iF = 0;
                    }
                    str = str2;
                    i6 = i17;
                    i5 = i18;
                    z5 = z9;
                    i14 = iIntValue4;
                    j9 = j12;
                } else {
                    z3 = z10;
                }
                i19 = 0;
                j10 = j2 & j8;
                i16 = i19;
                if (j10 != j3) {
                    if (xVar != null) {
                        z12 = xVar.M2;
                    } else {
                        z12 = false;
                    }
                    if (j10 != j3) {
                        if (z12) {
                            j2 |= j7;
                        } else {
                            j2 |= j6;
                        }
                    }
                    long j14 = j2;
                    z11 = z12;
                    j11 = j14;
                } else {
                    j11 = j2;
                    z11 = false;
                }
                j12 = j11;
                if ((j11 & j5) == j3) {
                    z7 = false;
                } else {
                    if (xVar != null) {
                        observableBoolean = xVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j12 & j4) != j3) {
                    if (xVar != null) {
                        observableField = xVar.K2;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    boolean z16 = z11;
                    iF = androidx.databinding.z.F(num);
                    z = z16;
                    bVar = bVar2;
                    gVar = gVar2;
                    i7 = iIntValue5;
                } else {
                    bVar = bVar2;
                    gVar = gVar2;
                    i7 = iIntValue5;
                    z = z11;
                    iF = 0;
                }
                str = str2;
                i6 = i17;
                i5 = i18;
                z5 = z9;
                i14 = iIntValue4;
                j9 = j12;
            } else {
                z4 = z8;
                i18 = iIntValue3;
            }
            z10 = false;
            if ((j2 & 800) != j3) {
                if (xVar != null) {
                    observableInt = xVar.d2;
                } else {
                    observableInt = null;
                }
                z3 = z10;
                R(5, observableInt);
                if (observableInt != null) {
                    i19 = observableInt.b;
                }
                j10 = j2 & j8;
                i16 = i19;
                if (j10 != j3) {
                    if (xVar != null) {
                        z12 = xVar.M2;
                    } else {
                        z12 = false;
                    }
                    if (j10 != j3) {
                        if (z12) {
                            j2 |= j7;
                        } else {
                            j2 |= j6;
                        }
                    }
                    long j15 = j2;
                    z11 = z12;
                    j11 = j15;
                } else {
                    j11 = j2;
                    z11 = false;
                }
                j12 = j11;
                if ((j11 & j5) == j3) {
                    z7 = false;
                } else {
                    if (xVar != null) {
                        observableBoolean = xVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z7 = observableBoolean.b;
                    } else {
                        z7 = false;
                    }
                }
                if ((j12 & j4) != j3) {
                    if (xVar != null) {
                        observableField = xVar.K2;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    boolean z17 = z11;
                    iF = androidx.databinding.z.F(num);
                    z = z17;
                    bVar = bVar2;
                    gVar = gVar2;
                    i7 = iIntValue5;
                } else {
                    bVar = bVar2;
                    gVar = gVar2;
                    i7 = iIntValue5;
                    z = z11;
                    iF = 0;
                }
                str = str2;
                i6 = i17;
                i5 = i18;
                z5 = z9;
                i14 = iIntValue4;
                j9 = j12;
            } else {
                z3 = z10;
            }
            i19 = 0;
            j10 = j2 & j8;
            i16 = i19;
            if (j10 != j3) {
                if (xVar != null) {
                    z12 = xVar.M2;
                } else {
                    z12 = false;
                }
                if (j10 != j3) {
                    if (z12) {
                        j2 |= j7;
                    } else {
                        j2 |= j6;
                    }
                }
                long j16 = j2;
                z11 = z12;
                j11 = j16;
            } else {
                j11 = j2;
                z11 = false;
            }
            j12 = j11;
            if ((j11 & j5) == j3) {
                z7 = false;
            } else {
                if (xVar != null) {
                    observableBoolean = xVar.c2;
                } else {
                    observableBoolean = null;
                }
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                } else {
                    z7 = false;
                }
            }
            if ((j12 & j4) != j3) {
                if (xVar != null) {
                    observableField = xVar.K2;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                boolean z18 = z11;
                iF = androidx.databinding.z.F(num);
                z = z18;
                bVar = bVar2;
                gVar = gVar2;
                i7 = iIntValue5;
            } else {
                bVar = bVar2;
                gVar = gVar2;
                i7 = iIntValue5;
                z = z11;
                iF = 0;
            }
            str = str2;
            i6 = i17;
            i5 = i18;
            z5 = z9;
            i14 = iIntValue4;
            j9 = j12;
        } else {
            j3 = 0;
            j4 = 896;
            j5 = 832;
            j6 = FileUtils.ONE_KB;
            j7 = 2048;
            j8 = 784;
            bVar = null;
            gVar = null;
            str = null;
            fVar = null;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            iIntValue = 0;
            i7 = 0;
            i8 = 0;
            iIntValue2 = 0;
            i9 = 0;
            z2 = false;
            z3 = false;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            z4 = false;
            z5 = false;
            i16 = 0;
            z6 = false;
            j9 = j2;
            iF = 0;
            z7 = false;
        }
        if ((j9 & j6) != j3) {
            ObservableField observableField2 = xVar != null ? xVar.L2 : null;
            R(4, observableField2);
            iF2 = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
        } else {
            iF2 = 0;
        }
        int i25 = ((j9 & j7) > j3 ? 1 : ((j9 & j7) == j3 ? 0 : -1));
        long j17 = j9 & j8;
        if (j17 != j3 && !z) {
            i20 = iF2;
        }
        int i26 = i20;
        if ((j9 & 768) != j3) {
            this.w.Z(bVar);
            this.w.d0(Boolean.valueOf(z4));
            this.w.e0(Boolean.valueOf(z2));
            this.w.f0(gVar);
            this.x.Z(bVar);
            this.x.a0(Boolean.valueOf(z4));
            this.x.c0(Boolean.valueOf(z5));
            this.x.d0(gVar);
            this.y.a0(xVar);
            com.facebook.appevents.c.z0(this.z, z);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str);
            this.A.setBackgroundColor(i3);
            com.facebook.appevents.c.k0(this.A, i2);
            in.swiggy.android.mvvm.bindingadapters.b.A0(this.A, i6);
            in.swiggy.android.mvvm.bindingadapters.b.z0(this.A, iIntValue2);
            androidx.compose.foundation.text.contextmenu.internal.z.T(this.A, i4);
            androidx.compose.foundation.text.contextmenu.internal.z.S(this.A, i7);
            this.B.setBackgroundColor(i9);
            com.facebook.appevents.c.k0(this.B, iIntValue);
            in.swiggy.android.mvvm.bindingadapters.b.A0(this.B, i8);
            in.swiggy.android.mvvm.bindingadapters.b.z0(this.B, i5);
            androidx.compose.foundation.text.contextmenu.internal.z.T(this.B, i15);
            androidx.compose.foundation.text.contextmenu.internal.z.S(this.B, i14);
            com.facebook.appevents.c.Q(this.C, z6);
            in.swiggy.android.network.interceptors.v.E(this.D, i13);
            in.swiggy.android.network.interceptors.v.F(this.D, i12);
            in.swiggy.android.network.interceptors.v.B(this.D, i11);
            in.swiggy.android.network.interceptors.v.A(this.D, i10);
            this.E.setDataModel(fVar);
        }
        if ((j9 & j5) != j3) {
            this.w.c0(Boolean.valueOf(z7));
        }
        if ((j9 & 800) != j3) {
            this.y.Z(Integer.valueOf(i16));
        }
        if (j17 != j3) {
            this.G.setBackgroundColor(i26);
        }
        if ((j9 & 772) != j3) {
            boolean z19 = z3;
            com.facebook.appevents.c.z0(this.A, z19);
            com.facebook.appevents.c.z0(this.B, z19);
        }
        if ((j9 & j4) != j3) {
            this.C.setBackgroundColor(iF);
        }
        this.w.h();
        this.x.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.w.p() || this.x.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 512L;
        }
        this.w.t();
        this.x.t();
        this.y.t();
        C();
    }
}
