package in.swiggy.android.suggesterpage.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.d;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonapp.databinding.d4;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.android.restaurantlistingpage.repeatitems.e;
import in.swiggy.android.searchpagecommons.j;
import in.swiggy.android.searchpagecommons.o;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends z {
    public static final SparseIntArray L;
    public final DlsIcon A;
    public final ShimmerFrameLayout B;
    public final DlsTextView C;
    public final AppCompatImageView D;
    public final AppCompatImageView E;
    public o F;
    public d4 G;
    public d4 H;
    public d4 I;
    public final f J;
    public long K;
    public final SwiggyEditTextView w;
    public final LinearLayout x;
    public final CardView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.search_query_container, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, L);
        SwiggyEditTextView swiggyEditTextView = (SwiggyEditTextView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        CardView cardView = (CardView) objArrX[0];
        View view2 = (View) objArrX[6];
        DlsIcon dlsIcon = (DlsIcon) objArrX[7];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        this.w = swiggyEditTextView;
        this.x = linearLayout;
        this.y = cardView;
        this.z = view2;
        this.A = dlsIcon;
        this.B = shimmerFrameLayout;
        this.C = dlsTextView;
        this.D = appCompatImageView;
        this.E = appCompatImageView2;
        this.J = new f(this, 12);
        this.K = -1L;
        swiggyEditTextView.setTag(null);
        linearLayout.setTag(null);
        cardView.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
        shimmerFrameLayout.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((o) obj);
        return true;
    }

    public final void Z(o oVar) {
        this.F = oVar;
        synchronized (this) {
            this.K |= 4096;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0162  */
    /* JADX WARN: Code duplicated, block: B:103:0x0165  */
    /* JADX WARN: Code duplicated, block: B:106:0x016c  */
    /* JADX WARN: Code duplicated, block: B:107:0x016f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0178  */
    /* JADX WARN: Code duplicated, block: B:113:0x017d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0185  */
    /* JADX WARN: Code duplicated, block: B:117:0x018c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:122:0x019c  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x01be  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01da  */
    /* JADX WARN: Code duplicated, block: B:148:0x01df  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:152:0x020c  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0115  */
    /* JADX WARN: Code duplicated, block: B:77:0x0118  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0125  */
    /* JADX WARN: Code duplicated, block: B:84:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Code duplicated, block: B:90:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0145  */
    /* JADX WARN: Code duplicated, block: B:96:0x0147  */
    /* JADX WARN: Code duplicated, block: B:98:0x0151  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        j jVar;
        d4 d4Var;
        j jVar2;
        int i2;
        String str;
        boolean z;
        boolean z2;
        j jVar3;
        d4 d4Var2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        d4 d4Var3;
        boolean z5;
        String str2;
        boolean z6;
        boolean z7;
        float f2;
        int i6;
        int i7;
        j jVar4;
        int i8;
        String str3;
        d4 d4Var4;
        j jVar5;
        d4 d4Var5;
        int i9;
        int i10;
        j jVar6;
        d4 d4Var6;
        j jVar7;
        boolean z8;
        int i11;
        int iF;
        int i12;
        long j8;
        int i13;
        long j9;
        boolean z9;
        int i14;
        long j10;
        boolean z10;
        String str4;
        boolean zIsEmpty;
        String str5;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        boolean z15;
        int i15;
        long j11;
        ObservableInt observableInt;
        ObservableFloat observableFloat;
        ObservableField observableField2;
        Integer num;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean6;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        o oVar = this.F;
        if ((16383 & j2) != 0) {
            if ((j2 & 12289) == 0) {
                str3 = null;
            } else {
                ObservableField observableField3 = oVar != null ? oVar.q0 : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
            }
            int i16 = 11;
            if ((j2 & 12288) == 0 || oVar == null) {
                j4 = 12800;
                j5 = 12544;
                j6 = 12416;
                j7 = 12352;
                d4Var4 = null;
                jVar5 = null;
                d4Var5 = null;
                i9 = 0;
                i10 = 0;
                jVar6 = null;
                d4Var6 = null;
                jVar7 = null;
            } else {
                d4Var4 = this.G;
                if (d4Var4 == null) {
                    j4 = 12800;
                    d4Var4 = new d4(13);
                    this.G = d4Var4;
                } else {
                    j4 = 12800;
                }
                d4Var4.b = oVar;
                jVar5 = oVar.N0;
                d4Var5 = this.H;
                if (d4Var5 == null) {
                    d4Var5 = new d4(i16);
                    this.H = d4Var5;
                }
                d4Var5.b = oVar;
                j5 = 12544;
                i9 = oVar.v;
                i10 = oVar.u;
                j6 = 12416;
                jVar6 = oVar.M0;
                d4Var6 = this.I;
                if (d4Var6 == null) {
                    j7 = 12352;
                    d4Var6 = new d4(12);
                    this.I = d4Var6;
                } else {
                    j7 = 12352;
                }
                d4Var6.b = oVar;
                jVar7 = oVar.G0;
            }
            if ((j2 & 13314) != 0) {
                if (oVar != null) {
                    observableBoolean6 = oVar.X;
                    observableInt2 = oVar.Y;
                } else {
                    observableInt2 = null;
                    observableBoolean6 = null;
                }
                R(1, observableBoolean6);
                R(10, observableInt2);
                z8 = observableBoolean6 != null ? observableBoolean6.b : false;
                i11 = observableInt2 != null ? observableInt2.b : 0;
                if ((j2 & 12292) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.k0;
                    } else {
                        observableField2 = null;
                    }
                    R(2, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & 12296) == 0) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    if (oVar != null) {
                        observableFloat = oVar.c0;
                    } else {
                        observableFloat = null;
                    }
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                }
                if ((j2 & 12304) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i12 = iF;
                    R(4, observableInt);
                    int i17 = observableInt != null ? observableInt.b : 0;
                    j8 = j2 & 12320;
                    i13 = i17;
                    if (j8 != 0) {
                        if (oVar != null) {
                            observableBoolean5 = oVar.A0;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(5, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z15 = observableBoolean5.b;
                        } else {
                            z15 = false;
                        }
                        if (j8 != 0) {
                            if (z15) {
                                j11 = 32768;
                            } else {
                                j11 = 16384;
                            }
                            j2 |= j11;
                        }
                        if (z15) {
                            i15 = 0;
                        } else {
                            i15 = 8;
                        }
                        z9 = z15;
                        long j12 = j2;
                        i14 = i15;
                        j9 = j12;
                    } else {
                        j9 = j2;
                        z9 = false;
                        i14 = 0;
                    }
                    j10 = j9;
                    if ((j9 & j7) == 0) {
                        z10 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean4 = oVar.W;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(6, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    }
                    if ((j10 & j6) != 0) {
                        if (oVar != null) {
                            observableField = oVar.V;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        } else {
                            str4 = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str4);
                    } else {
                        str4 = null;
                        zIsEmpty = false;
                    }
                    if ((j10 & j5) != 0) {
                        str5 = str4;
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        z11 = zIsEmpty;
                        R(8, observableBoolean3);
                        z12 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if ((j10 & j4) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z13 = z12;
                            R(9, observableBoolean2);
                            z14 = observableBoolean2 != null ? observableBoolean2.b : false;
                            if ((j10 & 14336) == 0) {
                                j jVar8 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar8;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                jVar = jVar6;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = false;
                                i4 = i9;
                                i6 = i13;
                                z5 = z14;
                                z4 = z8;
                                d4Var = d4Var6;
                                i2 = i12;
                                z6 = z9;
                                i5 = i10;
                                z2 = z13;
                                i3 = i11;
                                str = str5;
                            } else {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                R(11, observableBoolean);
                                if (observableBoolean != null) {
                                    j jVar9 = jVar7;
                                    d4Var3 = d4Var4;
                                    jVar3 = jVar9;
                                    str2 = str3;
                                    jVar2 = jVar5;
                                    d4Var2 = d4Var5;
                                    i7 = i14;
                                    z = z10;
                                    z3 = z11;
                                    j3 = j10;
                                    z7 = observableBoolean.b;
                                    jVar = jVar6;
                                    i6 = i13;
                                    z5 = z14;
                                    i4 = i9;
                                    d4Var = d4Var6;
                                    z4 = z8;
                                    i5 = i10;
                                    i2 = i12;
                                    i3 = i11;
                                    z6 = z9;
                                    str = str5;
                                    z2 = z13;
                                } else {
                                    j jVar10 = jVar7;
                                    d4Var3 = d4Var4;
                                    jVar3 = jVar10;
                                    str2 = str3;
                                    jVar2 = jVar5;
                                    d4Var2 = d4Var5;
                                    jVar = jVar6;
                                    i7 = i14;
                                    z = z10;
                                    z3 = z11;
                                    j3 = j10;
                                    z7 = false;
                                    i4 = i9;
                                    i6 = i13;
                                    z5 = z14;
                                    z4 = z8;
                                    d4Var = d4Var6;
                                    i2 = i12;
                                    z6 = z9;
                                    i5 = i10;
                                    z2 = z13;
                                    i3 = i11;
                                    str = str5;
                                }
                            }
                        } else {
                            z13 = z12;
                        }
                        if ((j10 & 14336) == 0) {
                            j jVar11 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar11;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        } else {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                                j jVar12 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar12;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = observableBoolean.b;
                                jVar = jVar6;
                                i6 = i13;
                                z5 = z14;
                                i4 = i9;
                                d4Var = d4Var6;
                                z4 = z8;
                                i5 = i10;
                                i2 = i12;
                                i3 = i11;
                                z6 = z9;
                                str = str5;
                                z2 = z13;
                            } else {
                                j jVar13 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar13;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                jVar = jVar6;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = false;
                                i4 = i9;
                                i6 = i13;
                                z5 = z14;
                                z4 = z8;
                                d4Var = d4Var6;
                                i2 = i12;
                                z6 = z9;
                                i5 = i10;
                                z2 = z13;
                                i3 = i11;
                                str = str5;
                            }
                        }
                    } else {
                        str5 = str4;
                        z11 = zIsEmpty;
                    }
                    if ((j10 & j4) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z13 = z12;
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j10 & 14336) == 0) {
                            j jVar14 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar14;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        } else {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                                j jVar15 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar15;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = observableBoolean.b;
                                jVar = jVar6;
                                i6 = i13;
                                z5 = z14;
                                i4 = i9;
                                d4Var = d4Var6;
                                z4 = z8;
                                i5 = i10;
                                i2 = i12;
                                i3 = i11;
                                z6 = z9;
                                str = str5;
                                z2 = z13;
                            } else {
                                j jVar16 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar16;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                jVar = jVar6;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = false;
                                i4 = i9;
                                i6 = i13;
                                z5 = z14;
                                z4 = z8;
                                d4Var = d4Var6;
                                i2 = i12;
                                z6 = z9;
                                i5 = i10;
                                z2 = z13;
                                i3 = i11;
                                str = str5;
                            }
                        }
                    } else {
                        z13 = z12;
                    }
                    if ((j10 & 14336) == 0) {
                        j jVar17 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar17;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    } else {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                            j jVar18 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar18;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = observableBoolean.b;
                            jVar = jVar6;
                            i6 = i13;
                            z5 = z14;
                            i4 = i9;
                            d4Var = d4Var6;
                            z4 = z8;
                            i5 = i10;
                            i2 = i12;
                            i3 = i11;
                            z6 = z9;
                            str = str5;
                            z2 = z13;
                        } else {
                            j jVar19 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar19;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        }
                    }
                } else {
                    i12 = iF;
                }
                j8 = j2 & 12320;
                i13 = i17;
                if (j8 != 0) {
                    if (oVar != null) {
                        observableBoolean5 = oVar.A0;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(5, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z15 = observableBoolean5.b;
                    } else {
                        z15 = false;
                    }
                    if (j8 != 0) {
                        if (z15) {
                            j11 = 32768;
                        } else {
                            j11 = 16384;
                        }
                        j2 |= j11;
                    }
                    if (z15) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                    z9 = z15;
                    long j13 = j2;
                    i14 = i15;
                    j9 = j13;
                } else {
                    j9 = j2;
                    z9 = false;
                    i14 = 0;
                }
                j10 = j9;
                if ((j9 & j7) == 0) {
                    z10 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean4 = oVar.W;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(6, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z10 = observableBoolean4.b;
                    } else {
                        z10 = false;
                    }
                }
                if ((j10 & j6) != 0) {
                    if (oVar != null) {
                        observableField = oVar.V;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    } else {
                        str4 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str4);
                } else {
                    str4 = null;
                    zIsEmpty = false;
                }
                if ((j10 & j5) != 0) {
                    str5 = str4;
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    z11 = zIsEmpty;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j10 & j4) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z13 = z12;
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j10 & 14336) == 0) {
                            j jVar110 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar110;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        } else {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                                j jVar111 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar111;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = observableBoolean.b;
                                jVar = jVar6;
                                i6 = i13;
                                z5 = z14;
                                i4 = i9;
                                d4Var = d4Var6;
                                z4 = z8;
                                i5 = i10;
                                i2 = i12;
                                i3 = i11;
                                z6 = z9;
                                str = str5;
                                z2 = z13;
                            } else {
                                j jVar112 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar112;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                jVar = jVar6;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = false;
                                i4 = i9;
                                i6 = i13;
                                z5 = z14;
                                z4 = z8;
                                d4Var = d4Var6;
                                i2 = i12;
                                z6 = z9;
                                i5 = i10;
                                z2 = z13;
                                i3 = i11;
                                str = str5;
                            }
                        }
                    } else {
                        z13 = z12;
                    }
                    if ((j10 & 14336) == 0) {
                        j jVar113 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar113;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    } else {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                            j jVar114 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar114;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = observableBoolean.b;
                            jVar = jVar6;
                            i6 = i13;
                            z5 = z14;
                            i4 = i9;
                            d4Var = d4Var6;
                            z4 = z8;
                            i5 = i10;
                            i2 = i12;
                            i3 = i11;
                            z6 = z9;
                            str = str5;
                            z2 = z13;
                        } else {
                            j jVar115 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar115;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        }
                    }
                } else {
                    str5 = str4;
                    z11 = zIsEmpty;
                }
                if ((j10 & j4) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z13 = z12;
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j10 & 14336) == 0) {
                        j jVar116 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar116;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    } else {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                            j jVar117 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar117;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = observableBoolean.b;
                            jVar = jVar6;
                            i6 = i13;
                            z5 = z14;
                            i4 = i9;
                            d4Var = d4Var6;
                            z4 = z8;
                            i5 = i10;
                            i2 = i12;
                            i3 = i11;
                            z6 = z9;
                            str = str5;
                            z2 = z13;
                        } else {
                            j jVar118 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar118;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        }
                    }
                } else {
                    z13 = z12;
                }
                if ((j10 & 14336) == 0) {
                    j jVar119 = jVar7;
                    d4Var3 = d4Var4;
                    jVar3 = jVar119;
                    str2 = str3;
                    jVar2 = jVar5;
                    d4Var2 = d4Var5;
                    jVar = jVar6;
                    i7 = i14;
                    z = z10;
                    z3 = z11;
                    j3 = j10;
                    z7 = false;
                    i4 = i9;
                    i6 = i13;
                    z5 = z14;
                    z4 = z8;
                    d4Var = d4Var6;
                    i2 = i12;
                    z6 = z9;
                    i5 = i10;
                    z2 = z13;
                    i3 = i11;
                    str = str5;
                } else {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                        j jVar1110 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar1110;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = observableBoolean.b;
                        jVar = jVar6;
                        i6 = i13;
                        z5 = z14;
                        i4 = i9;
                        d4Var = d4Var6;
                        z4 = z8;
                        i5 = i10;
                        i2 = i12;
                        i3 = i11;
                        z6 = z9;
                        str = str5;
                        z2 = z13;
                    } else {
                        j jVar1111 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar1111;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    }
                }
            } else {
                z8 = false;
            }
            if ((j2 & 12292) != 0) {
                if (oVar != null) {
                    observableField2 = oVar.k0;
                } else {
                    observableField2 = null;
                }
                R(2, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF = z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & 12296) == 0) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (oVar != null) {
                    observableFloat = oVar.c0;
                } else {
                    observableFloat = null;
                }
                R(3, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            if ((j2 & 12304) != 0) {
                if (oVar != null) {
                    observableInt = oVar.R;
                } else {
                    observableInt = null;
                }
                i12 = iF;
                R(4, observableInt);
                if (observableInt != null) {
                }
                j8 = j2 & 12320;
                i13 = i17;
                if (j8 != 0) {
                    if (oVar != null) {
                        observableBoolean5 = oVar.A0;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(5, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z15 = observableBoolean5.b;
                    } else {
                        z15 = false;
                    }
                    if (j8 != 0) {
                        if (z15) {
                            j11 = 32768;
                        } else {
                            j11 = 16384;
                        }
                        j2 |= j11;
                    }
                    if (z15) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                    z9 = z15;
                    long j14 = j2;
                    i14 = i15;
                    j9 = j14;
                } else {
                    j9 = j2;
                    z9 = false;
                    i14 = 0;
                }
                j10 = j9;
                if ((j9 & j7) == 0) {
                    z10 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean4 = oVar.W;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(6, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z10 = observableBoolean4.b;
                    } else {
                        z10 = false;
                    }
                }
                if ((j10 & j6) != 0) {
                    if (oVar != null) {
                        observableField = oVar.V;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    } else {
                        str4 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str4);
                } else {
                    str4 = null;
                    zIsEmpty = false;
                }
                if ((j10 & j5) != 0) {
                    str5 = str4;
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    z11 = zIsEmpty;
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j10 & j4) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z13 = z12;
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j10 & 14336) == 0) {
                            j jVar1112 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar1112;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        } else {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            R(11, observableBoolean);
                            if (observableBoolean != null) {
                                j jVar1113 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar1113;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = observableBoolean.b;
                                jVar = jVar6;
                                i6 = i13;
                                z5 = z14;
                                i4 = i9;
                                d4Var = d4Var6;
                                z4 = z8;
                                i5 = i10;
                                i2 = i12;
                                i3 = i11;
                                z6 = z9;
                                str = str5;
                                z2 = z13;
                            } else {
                                j jVar1114 = jVar7;
                                d4Var3 = d4Var4;
                                jVar3 = jVar1114;
                                str2 = str3;
                                jVar2 = jVar5;
                                d4Var2 = d4Var5;
                                jVar = jVar6;
                                i7 = i14;
                                z = z10;
                                z3 = z11;
                                j3 = j10;
                                z7 = false;
                                i4 = i9;
                                i6 = i13;
                                z5 = z14;
                                z4 = z8;
                                d4Var = d4Var6;
                                i2 = i12;
                                z6 = z9;
                                i5 = i10;
                                z2 = z13;
                                i3 = i11;
                                str = str5;
                            }
                        }
                    } else {
                        z13 = z12;
                    }
                    if ((j10 & 14336) == 0) {
                        j jVar1115 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar1115;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    } else {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                            j jVar1116 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar1116;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = observableBoolean.b;
                            jVar = jVar6;
                            i6 = i13;
                            z5 = z14;
                            i4 = i9;
                            d4Var = d4Var6;
                            z4 = z8;
                            i5 = i10;
                            i2 = i12;
                            i3 = i11;
                            z6 = z9;
                            str = str5;
                            z2 = z13;
                        } else {
                            j jVar1117 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar1117;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        }
                    }
                } else {
                    str5 = str4;
                    z11 = zIsEmpty;
                }
                if ((j10 & j4) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z13 = z12;
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j10 & 14336) == 0) {
                        j jVar1118 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar1118;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    } else {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                            j jVar1119 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar1119;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = observableBoolean.b;
                            jVar = jVar6;
                            i6 = i13;
                            z5 = z14;
                            i4 = i9;
                            d4Var = d4Var6;
                            z4 = z8;
                            i5 = i10;
                            i2 = i12;
                            i3 = i11;
                            z6 = z9;
                            str = str5;
                            z2 = z13;
                        } else {
                            j jVar11110 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar11110;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        }
                    }
                } else {
                    z13 = z12;
                }
                if ((j10 & 14336) == 0) {
                    j jVar11111 = jVar7;
                    d4Var3 = d4Var4;
                    jVar3 = jVar11111;
                    str2 = str3;
                    jVar2 = jVar5;
                    d4Var2 = d4Var5;
                    jVar = jVar6;
                    i7 = i14;
                    z = z10;
                    z3 = z11;
                    j3 = j10;
                    z7 = false;
                    i4 = i9;
                    i6 = i13;
                    z5 = z14;
                    z4 = z8;
                    d4Var = d4Var6;
                    i2 = i12;
                    z6 = z9;
                    i5 = i10;
                    z2 = z13;
                    i3 = i11;
                    str = str5;
                } else {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                        j jVar11112 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar11112;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = observableBoolean.b;
                        jVar = jVar6;
                        i6 = i13;
                        z5 = z14;
                        i4 = i9;
                        d4Var = d4Var6;
                        z4 = z8;
                        i5 = i10;
                        i2 = i12;
                        i3 = i11;
                        z6 = z9;
                        str = str5;
                        z2 = z13;
                    } else {
                        j jVar11113 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar11113;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    }
                }
            } else {
                i12 = iF;
            }
            j8 = j2 & 12320;
            i13 = i17;
            if (j8 != 0) {
                if (oVar != null) {
                    observableBoolean5 = oVar.A0;
                } else {
                    observableBoolean5 = null;
                }
                R(5, observableBoolean5);
                if (observableBoolean5 != null) {
                    z15 = observableBoolean5.b;
                } else {
                    z15 = false;
                }
                if (j8 != 0) {
                    if (z15) {
                        j11 = 32768;
                    } else {
                        j11 = 16384;
                    }
                    j2 |= j11;
                }
                if (z15) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
                z9 = z15;
                long j15 = j2;
                i14 = i15;
                j9 = j15;
            } else {
                j9 = j2;
                z9 = false;
                i14 = 0;
            }
            j10 = j9;
            if ((j9 & j7) == 0) {
                z10 = false;
            } else {
                if (oVar != null) {
                    observableBoolean4 = oVar.W;
                } else {
                    observableBoolean4 = null;
                }
                R(6, observableBoolean4);
                if (observableBoolean4 != null) {
                    z10 = observableBoolean4.b;
                } else {
                    z10 = false;
                }
            }
            if ((j10 & j6) != 0) {
                if (oVar != null) {
                    observableField = oVar.V;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                } else {
                    str4 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str4);
            } else {
                str4 = null;
                zIsEmpty = false;
            }
            if ((j10 & j5) != 0) {
                str5 = str4;
                if (oVar != null) {
                    observableBoolean3 = oVar.T;
                } else {
                    observableBoolean3 = null;
                }
                z11 = zIsEmpty;
                R(8, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j10 & j4) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z13 = z12;
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j10 & 14336) == 0) {
                        j jVar11114 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar11114;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    } else {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        R(11, observableBoolean);
                        if (observableBoolean != null) {
                            j jVar11115 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar11115;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = observableBoolean.b;
                            jVar = jVar6;
                            i6 = i13;
                            z5 = z14;
                            i4 = i9;
                            d4Var = d4Var6;
                            z4 = z8;
                            i5 = i10;
                            i2 = i12;
                            i3 = i11;
                            z6 = z9;
                            str = str5;
                            z2 = z13;
                        } else {
                            j jVar11116 = jVar7;
                            d4Var3 = d4Var4;
                            jVar3 = jVar11116;
                            str2 = str3;
                            jVar2 = jVar5;
                            d4Var2 = d4Var5;
                            jVar = jVar6;
                            i7 = i14;
                            z = z10;
                            z3 = z11;
                            j3 = j10;
                            z7 = false;
                            i4 = i9;
                            i6 = i13;
                            z5 = z14;
                            z4 = z8;
                            d4Var = d4Var6;
                            i2 = i12;
                            z6 = z9;
                            i5 = i10;
                            z2 = z13;
                            i3 = i11;
                            str = str5;
                        }
                    }
                } else {
                    z13 = z12;
                }
                if ((j10 & 14336) == 0) {
                    j jVar11117 = jVar7;
                    d4Var3 = d4Var4;
                    jVar3 = jVar11117;
                    str2 = str3;
                    jVar2 = jVar5;
                    d4Var2 = d4Var5;
                    jVar = jVar6;
                    i7 = i14;
                    z = z10;
                    z3 = z11;
                    j3 = j10;
                    z7 = false;
                    i4 = i9;
                    i6 = i13;
                    z5 = z14;
                    z4 = z8;
                    d4Var = d4Var6;
                    i2 = i12;
                    z6 = z9;
                    i5 = i10;
                    z2 = z13;
                    i3 = i11;
                    str = str5;
                } else {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                        j jVar11118 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar11118;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = observableBoolean.b;
                        jVar = jVar6;
                        i6 = i13;
                        z5 = z14;
                        i4 = i9;
                        d4Var = d4Var6;
                        z4 = z8;
                        i5 = i10;
                        i2 = i12;
                        i3 = i11;
                        z6 = z9;
                        str = str5;
                        z2 = z13;
                    } else {
                        j jVar11119 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar11119;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    }
                }
            } else {
                str5 = str4;
                z11 = zIsEmpty;
            }
            if ((j10 & j4) != 0) {
                if (oVar != null) {
                    observableBoolean2 = oVar.I0;
                } else {
                    observableBoolean2 = null;
                }
                z13 = z12;
                R(9, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j10 & 14336) == 0) {
                    j jVar111110 = jVar7;
                    d4Var3 = d4Var4;
                    jVar3 = jVar111110;
                    str2 = str3;
                    jVar2 = jVar5;
                    d4Var2 = d4Var5;
                    jVar = jVar6;
                    i7 = i14;
                    z = z10;
                    z3 = z11;
                    j3 = j10;
                    z7 = false;
                    i4 = i9;
                    i6 = i13;
                    z5 = z14;
                    z4 = z8;
                    d4Var = d4Var6;
                    i2 = i12;
                    z6 = z9;
                    i5 = i10;
                    z2 = z13;
                    i3 = i11;
                    str = str5;
                } else {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    R(11, observableBoolean);
                    if (observableBoolean != null) {
                        j jVar111111 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar111111;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = observableBoolean.b;
                        jVar = jVar6;
                        i6 = i13;
                        z5 = z14;
                        i4 = i9;
                        d4Var = d4Var6;
                        z4 = z8;
                        i5 = i10;
                        i2 = i12;
                        i3 = i11;
                        z6 = z9;
                        str = str5;
                        z2 = z13;
                    } else {
                        j jVar111112 = jVar7;
                        d4Var3 = d4Var4;
                        jVar3 = jVar111112;
                        str2 = str3;
                        jVar2 = jVar5;
                        d4Var2 = d4Var5;
                        jVar = jVar6;
                        i7 = i14;
                        z = z10;
                        z3 = z11;
                        j3 = j10;
                        z7 = false;
                        i4 = i9;
                        i6 = i13;
                        z5 = z14;
                        z4 = z8;
                        d4Var = d4Var6;
                        i2 = i12;
                        z6 = z9;
                        i5 = i10;
                        z2 = z13;
                        i3 = i11;
                        str = str5;
                    }
                }
            } else {
                z13 = z12;
            }
            if ((j10 & 14336) == 0) {
                j jVar111113 = jVar7;
                d4Var3 = d4Var4;
                jVar3 = jVar111113;
                str2 = str3;
                jVar2 = jVar5;
                d4Var2 = d4Var5;
                jVar = jVar6;
                i7 = i14;
                z = z10;
                z3 = z11;
                j3 = j10;
                z7 = false;
                i4 = i9;
                i6 = i13;
                z5 = z14;
                z4 = z8;
                d4Var = d4Var6;
                i2 = i12;
                z6 = z9;
                i5 = i10;
                z2 = z13;
                i3 = i11;
                str = str5;
            } else {
                if (oVar != null) {
                    observableBoolean = oVar.n0;
                } else {
                    observableBoolean = null;
                }
                R(11, observableBoolean);
                if (observableBoolean != null) {
                    j jVar111114 = jVar7;
                    d4Var3 = d4Var4;
                    jVar3 = jVar111114;
                    str2 = str3;
                    jVar2 = jVar5;
                    d4Var2 = d4Var5;
                    i7 = i14;
                    z = z10;
                    z3 = z11;
                    j3 = j10;
                    z7 = observableBoolean.b;
                    jVar = jVar6;
                    i6 = i13;
                    z5 = z14;
                    i4 = i9;
                    d4Var = d4Var6;
                    z4 = z8;
                    i5 = i10;
                    i2 = i12;
                    i3 = i11;
                    z6 = z9;
                    str = str5;
                    z2 = z13;
                } else {
                    j jVar111115 = jVar7;
                    d4Var3 = d4Var4;
                    jVar3 = jVar111115;
                    str2 = str3;
                    jVar2 = jVar5;
                    d4Var2 = d4Var5;
                    jVar = jVar6;
                    i7 = i14;
                    z = z10;
                    z3 = z11;
                    j3 = j10;
                    z7 = false;
                    i4 = i9;
                    i6 = i13;
                    z5 = z14;
                    z4 = z8;
                    d4Var = d4Var6;
                    i2 = i12;
                    z6 = z9;
                    i5 = i10;
                    z2 = z13;
                    i3 = i11;
                    str = str5;
                }
            }
        } else {
            j3 = j2;
            j4 = 12800;
            j5 = 12544;
            j6 = 12416;
            j7 = 12352;
            jVar = null;
            d4Var = null;
            jVar2 = null;
            i2 = 0;
            str = null;
            z = false;
            z2 = false;
            jVar3 = null;
            d4Var2 = null;
            z3 = false;
            z4 = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            d4Var3 = null;
            z5 = false;
            str2 = null;
            z6 = false;
            z7 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i6 = 0;
            i7 = 0;
        }
        long j16 = j3 & 8192;
        int i18 = j16 != 0 ? in.swiggy.android.dls.f.textAppearanceHeader5 : 0;
        if ((j3 & 12292) != 0) {
            i8 = i3;
            jVar4 = jVar;
            if (z.p >= 3) {
                this.w.setImeOptions(i2);
            }
        } else {
            jVar4 = jVar;
            i8 = i3;
        }
        if ((j3 & j6) != 0) {
            d.y0(this.w, str);
            com.facebook.appevents.c.z0(this.C, z3);
        }
        if (j16 != 0) {
            e.y(this.w, i18);
            in.swiggy.android.widget.grid.rxcards.view.di.b.b0(this.w);
            d.z0(this.w, null, this.J);
            DlsIcon dlsIcon = this.A;
            com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.suggesterpage.d.action_go_to_voice_search_content_description), this.A.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView = this.D;
            com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.android.suggesterpage.d.action_go_to_search_content_description), this.D.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView2 = this.E;
            com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.android.suggesterpage.d.action_clear_edit_box), this.E.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
        }
        if ((j3 & j7) != 0) {
            in.swiggy.android.instamart_widgets.di.a.v(this.w, z);
        }
        if ((j3 & j5) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.P(this.w, z2);
        }
        if ((j3 & 12288) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.w, jVar3);
            in.swiggy.android.widget.grid.rxcards.view.di.b.e0(this.w, d4Var2, d4Var3);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.y, i5, i4);
            com.facebook.appevents.c.o0(this.A, d4Var);
            com.facebook.appevents.c.o0(this.D, jVar2);
            com.facebook.appevents.c.o0(this.E, jVar4);
        }
        if ((j3 & 13314) != 0) {
            e.J(this.w, z4, i8);
        }
        if ((j3 & 12304) != 0) {
            com.facebook.appevents.c.Z(this.x, i6);
        }
        if ((j3 & 12296) != 0) {
            this.y.setCardElevation(f2);
        }
        if ((j3 & 14336) != 0) {
            boolean z16 = z7;
            com.facebook.appevents.c.z0(this.z, z16);
            com.facebook.appevents.c.z0(this.A, z16);
        }
        if ((j3 & 12320) != 0) {
            m.d(this.B, i7);
            com.facebook.appevents.c.s0(this.B, z6);
        }
        if ((j3 & 12289) != 0) {
            d.y0(this.C, str2);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.E, z5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 8192L;
        }
        C();
    }
}
