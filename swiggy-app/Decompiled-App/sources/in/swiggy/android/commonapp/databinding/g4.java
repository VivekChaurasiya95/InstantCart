package in.swiggy.android.commonapp.databinding;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.view.NeonCometBorderView;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class g4 extends androidx.databinding.z {
    public static final SparseIntArray O;
    public final View A;
    public final DlsIcon B;
    public final NeonCometBorderView C;
    public final ShimmerFrameLayout D;
    public final SearchQueryHintLayout E;
    public final DlsIcon F;
    public final FrameLayout G;
    public final AppCompatImageView H;
    public in.swiggy.android.searchpagecommons.o I;
    public d4 J;
    public d4 K;
    public d4 L;
    public final com.google.android.exoplayer2.text.pgs.c M;
    public long N;
    public final AppCompatImageView w;
    public final SwiggyEditTextView x;
    public final LinearLayout y;
    public final CardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_query_container, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_icon_iv, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(androidx.databinding.g gVar, View view) {
        super(17, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, O);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        SwiggyEditTextView swiggyEditTextView = (SwiggyEditTextView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        CardView cardView = (CardView) objArrX[0];
        View view2 = (View) objArrX[6];
        DlsIcon dlsIcon = (DlsIcon) objArrX[7];
        NeonCometBorderView neonCometBorderView = (NeonCometBorderView) objArrX[9];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[8];
        SearchQueryHintLayout searchQueryHintLayout = (SearchQueryHintLayout) objArrX[3];
        DlsIcon dlsIcon2 = (DlsIcon) objArrX[11];
        FrameLayout frameLayout = (FrameLayout) objArrX[10];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        this.w = appCompatImageView;
        this.x = swiggyEditTextView;
        this.y = linearLayout;
        this.z = cardView;
        this.A = view2;
        this.B = dlsIcon;
        this.C = neonCometBorderView;
        this.D = shimmerFrameLayout;
        this.E = searchQueryHintLayout;
        this.F = dlsIcon2;
        this.G = frameLayout;
        this.H = appCompatImageView2;
        this.M = new com.google.android.exoplayer2.text.pgs.c(this, 21);
        this.N = -1L;
        appCompatImageView.setTag(null);
        swiggyEditTextView.setTag(null);
        linearLayout.setTag(null);
        cardView.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
        neonCometBorderView.setTag(null);
        shimmerFrameLayout.setTag(null);
        searchQueryHintLayout.setTag(null);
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
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 65536;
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
        Z((in.swiggy.android.searchpagecommons.o) obj);
        return true;
    }

    public final void Z(in.swiggy.android.searchpagecommons.o oVar) {
        this.I = oVar;
        synchronized (this) {
            this.N |= 131072;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01be  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:123:0x0204  */
    /* JADX WARN: Code duplicated, block: B:124:0x0207  */
    /* JADX WARN: Code duplicated, block: B:127:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0215  */
    /* JADX WARN: Code duplicated, block: B:130:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0223  */
    /* JADX WARN: Code duplicated, block: B:134:0x022a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0230  */
    /* JADX WARN: Code duplicated, block: B:139:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x023e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0243  */
    /* JADX WARN: Code duplicated, block: B:145:0x024c  */
    /* JADX WARN: Code duplicated, block: B:146:0x024f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x025a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0263  */
    /* JADX WARN: Code duplicated, block: B:156:0x0274  */
    /* JADX WARN: Code duplicated, block: B:157:0x027b  */
    /* JADX WARN: Code duplicated, block: B:159:0x027e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0285  */
    /* JADX WARN: Code duplicated, block: B:162:0x028f  */
    /* JADX WARN: Code duplicated, block: B:165:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x029d  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:186:0x02db  */
    /* JADX WARN: Code duplicated, block: B:187:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:196:0x02f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:198:0x0301  */
    /* JADX WARN: Code duplicated, block: B:201:0x0309  */
    /* JADX WARN: Code duplicated, block: B:203:0x030f  */
    /* JADX WARN: Code duplicated, block: B:205:0x031c  */
    /* JADX WARN: Code duplicated, block: B:207:0x032c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0335  */
    /* JADX WARN: Code duplicated, block: B:211:0x0348 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x034a  */
    /* JADX WARN: Code duplicated, block: B:213:0x034d  */
    /* JADX WARN: Code duplicated, block: B:216:0x0355  */
    /* JADX WARN: Code duplicated, block: B:217:0x0358  */
    /* JADX WARN: Code duplicated, block: B:220:0x035f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0361  */
    /* JADX WARN: Code duplicated, block: B:223:0x0368  */
    /* JADX WARN: Code duplicated, block: B:226:0x036f  */
    /* JADX WARN: Code duplicated, block: B:227:0x0372  */
    /* JADX WARN: Code duplicated, block: B:231:0x037b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x037d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0382  */
    /* JADX WARN: Code duplicated, block: B:237:0x038b  */
    /* JADX WARN: Code duplicated, block: B:239:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:250:0x0443  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float fFloatValue;
        long j6;
        boolean z;
        int i2;
        d4 d4Var;
        int iN;
        in.swiggy.android.searchpagecommons.j jVar;
        in.swiggy.android.searchpagecommons.j jVar2;
        in.swiggy.android.searchpagecommons.j jVar3;
        d4 d4Var2;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar;
        in.swiggy.android.searchpagecommons.j jVar4;
        d4 d4Var3;
        int i3;
        boolean zIsEmpty;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        Boolean bool;
        boolean z4;
        int i6;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        boolean z7;
        String str;
        boolean z8;
        int i9;
        boolean zG;
        String str2;
        String string;
        int i10;
        float f3;
        long j7;
        long j8;
        Boolean bool2;
        int iF;
        int i11;
        int i12;
        int iF2;
        boolean zG2;
        long j9;
        String string2;
        String str3;
        long j10;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField;
        String str4;
        SwiggyEditTextView swiggyEditTextView;
        Resources resources;
        int i13;
        long j11;
        ObservableField observableField2;
        Boolean bool3;
        ObservableField observableField3;
        ObservableField observableField4;
        Boolean bool4;
        Integer num;
        ObservableInt observableInt;
        ObservableField observableField5;
        Integer num2;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean4;
        int i14;
        ObservableBoolean observableBoolean5;
        long j12;
        boolean z13;
        in.swiggy.android.searchpagecommons.j jVar5;
        d4 d4Var4;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar2;
        synchronized (this) {
            j2 = this.N;
            this.N = 0L;
        }
        in.swiggy.android.searchpagecommons.o oVar = this.I;
        long j13 = 524287 & j2;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j13 != 0) {
            long j14 = j2 & 393216;
            j3 = 409600;
            int i15 = 7;
            int i16 = 6;
            j4 = 401408;
            int i17 = 8;
            if (j14 != 0) {
                if (oVar != null) {
                    d4Var = this.J;
                    if (d4Var == null) {
                        d4Var = new d4(i17);
                        this.J = d4Var;
                    }
                    d4Var.b = oVar;
                    j5 = 33554432;
                    jVar4 = oVar.N0;
                    d4Var2 = this.K;
                    if (d4Var2 == null) {
                        d4Var2 = new d4(i16);
                        this.K = d4Var2;
                    }
                    d4Var2.b = oVar;
                    i2 = oVar.v;
                    jVar2 = oVar.H0;
                    i3 = oVar.u;
                    jVar5 = oVar.M0;
                    d4Var4 = this.L;
                    if (d4Var4 == null) {
                        d4Var4 = new d4(i15);
                        this.L = d4Var4;
                    }
                    d4Var4.b = oVar;
                    z = oVar.O;
                    fFloatValue = ((Number) oVar.t0.getF87262a()).floatValue();
                    bVar2 = oVar.s0;
                    jVar3 = oVar.G0;
                    z13 = oVar.P;
                } else {
                    j5 = 33554432;
                    fFloatValue = 0.0f;
                    jVar3 = null;
                    z13 = false;
                    jVar5 = null;
                    d4Var4 = null;
                    i2 = 0;
                    bVar2 = null;
                    d4Var2 = null;
                    z = false;
                    i3 = 0;
                    jVar2 = null;
                    d4Var = null;
                    jVar4 = null;
                }
                if (j14 != 0) {
                    j2 |= z13 ? 1090519040L : 545259520L;
                }
                AppCompatImageView appCompatImageView = this.H;
                float dimension = z13 ? appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp) : appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                jVar = jVar5;
                f3 = dimension;
                d4 d4Var5 = d4Var4;
                iN = androidx.databinding.z.n(this.z, z13 ? in.swiggy.android.dls.g.slate05 : in.swiggy.android.grouporder.b.white);
                j2 = j2;
                bVar = bVar2;
                d4Var3 = d4Var5;
            } else {
                j5 = 33554432;
                f3 = 0.0f;
                fFloatValue = 0.0f;
                iN = 0;
                jVar = null;
                i2 = 0;
                d4Var3 = null;
                d4Var2 = null;
                z = false;
                i3 = 0;
                jVar2 = null;
                d4Var = null;
                jVar4 = null;
                bVar = null;
                jVar3 = null;
            }
            long j15 = j2;
            if ((j2 & 393217) != 0) {
                ObservableFloat observableFloat = oVar != null ? oVar.c0 : null;
                R(0, observableFloat);
                if (observableFloat != null) {
                    f4 = observableFloat.b;
                }
            }
            long j16 = j15 & 393220;
            if (j16 != 0) {
                ObservableBoolean observableBoolean6 = oVar != null ? oVar.A0 : null;
                R(2, observableBoolean6);
                boolean z14 = observableBoolean6 != null ? observableBoolean6.b : false;
                if (j16 != 0) {
                    j15 |= z14 ? 4194304L : 2097152L;
                }
                i4 = z14 ? 0 : 8;
                long j17 = j15;
                z3 = z14;
                j7 = j17;
            } else {
                j7 = j15;
                i4 = 0;
                z3 = false;
            }
            long j18 = j7 & 393224;
            long j19 = j7;
            if (j18 != 0) {
                ObservableBoolean observableBoolean7 = oVar != null ? oVar.B0 : null;
                R(3, observableBoolean7);
                boolean z15 = observableBoolean7 != null ? observableBoolean7.b : false;
                if (j18 != 0) {
                    j12 = j19 | (z15 ? 268435456L : 134217728L);
                } else {
                    j12 = j19;
                }
                long j20 = j12;
                i5 = z15 ? 0 : 8;
                j7 = j20;
            } else {
                i5 = 0;
            }
            if ((j7 & 393232) != 0) {
                j8 = j7;
                ObservableField observableField6 = oVar != null ? oVar.J0 : null;
                R(4, observableField6);
                bool2 = observableField6 != null ? (Boolean) observableField6.e() : null;
                if ((j8 & 393248) != 0) {
                    if (oVar != null) {
                        observableBoolean5 = oVar.W;
                    } else {
                        observableBoolean5 = null;
                    }
                    bool = bool2;
                    R(5, observableBoolean5);
                    z7 = observableBoolean5 != null ? observableBoolean5.b : false;
                    if ((j8 & 393408) != 0) {
                        if (oVar != null) {
                            ObservableInt observableInt3 = oVar.Y;
                            observableBoolean4 = oVar.X;
                            observableInt2 = observableInt3;
                        } else {
                            observableInt2 = null;
                            observableBoolean4 = null;
                        }
                        f2 = f3;
                        R(6, observableInt2);
                        R(7, observableBoolean4);
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        if (observableBoolean4 != null) {
                            boolean z16 = observableBoolean4.b;
                            i8 = i14;
                            z5 = z16;
                        } else {
                            i8 = i14;
                            z5 = false;
                        }
                    } else {
                        z7 = z7;
                        f2 = f3;
                        z5 = false;
                        i8 = 0;
                    }
                    if ((j8 & 393472) != 0) {
                        if (oVar != null) {
                            observableField5 = oVar.k0;
                        } else {
                            observableField5 = null;
                        }
                        R(8, observableField5);
                        if (observableField5 != null) {
                            num2 = (Integer) observableField5.e();
                        } else {
                            num2 = null;
                        }
                        iF = androidx.databinding.z.F(num2);
                    } else {
                        iF = 0;
                    }
                    if ((j8 & 462336) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i11 = iF;
                        R(9, observableInt);
                        i12 = observableInt != null ? observableInt.b : 0;
                        if ((j8 & 460288) != 0) {
                            if (oVar != null) {
                                observableField4 = oVar.d0;
                                observableField3 = oVar.e0;
                            } else {
                                observableField3 = null;
                                observableField4 = null;
                            }
                            R(10, observableField4);
                            R(16, observableField3);
                            if (observableField4 != null) {
                                bool4 = (Boolean) observableField4.e();
                            } else {
                                bool4 = null;
                            }
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            zG = androidx.databinding.z.G(bool4);
                            iF2 = androidx.databinding.z.F(num);
                        } else {
                            i12 = i12;
                            iF2 = 0;
                            zG = false;
                        }
                        if ((j8 & 395776) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.f0;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool3 = (Boolean) observableField2.e();
                            } else {
                                bool3 = null;
                            }
                            zG2 = androidx.databinding.z.G(bool3);
                        } else {
                            zG2 = false;
                        }
                        if ((j8 & 397314) != 0) {
                            if (oVar != null) {
                                observableField = oVar.V;
                            } else {
                                observableField = null;
                            }
                            z8 = zG2;
                            R(12, observableField);
                            if (observableField != null) {
                                str4 = (String) observableField.e();
                            } else {
                                str4 = null;
                            }
                            if (str4 != null) {
                                zIsEmpty = str4.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j8 & 397312) != 0) {
                                if (zIsEmpty) {
                                    j11 = FileUtils.ONE_MB;
                                } else {
                                    j11 = 524288;
                                }
                                j8 |= j11;
                            }
                            if ((j8 & 397314) != 0) {
                                if (zIsEmpty) {
                                    j8 |= 67108864;
                                } else {
                                    j8 |= j5;
                                }
                            }
                            if ((j8 & 397312) != 0) {
                                str3 = str4;
                                swiggyEditTextView = this.x;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i13 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                long j21 = j8;
                                string2 = resources.getString(i13);
                                j9 = j21;
                            } else {
                                str3 = str4;
                                zG = zG;
                                j9 = j8;
                                string2 = null;
                            }
                        } else {
                            z8 = zG2;
                            zG = zG;
                            j9 = j8;
                            zIsEmpty = false;
                            string2 = null;
                            str3 = null;
                        }
                        j10 = j9;
                        if ((j9 & 401408) == 0) {
                            z9 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(13, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z9 = observableBoolean3.b;
                            } else {
                                z9 = false;
                            }
                        }
                        if ((j10 & 409600) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z9;
                            R(14, observableBoolean2);
                            z11 = observableBoolean2 != null ? observableBoolean2.b : false;
                            if ((j10 & 425984) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z12 = z11;
                                R(15, observableBoolean);
                                z4 = observableBoolean != null ? observableBoolean.b : false;
                                j6 = j10;
                                str2 = string2;
                                i6 = i12;
                                z6 = z10;
                                i7 = iF2;
                                str = str3;
                                i9 = i11;
                                z2 = z12;
                            } else {
                                z12 = z11;
                            }
                            j6 = j10;
                            str2 = string2;
                            i6 = i12;
                            z6 = z10;
                            i7 = iF2;
                            str = str3;
                            i9 = i11;
                            z2 = z12;
                        } else {
                            z10 = z9;
                        }
                        if ((j10 & 425984) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z12 = z11;
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            j6 = j10;
                            str2 = string2;
                            i6 = i12;
                            z6 = z10;
                            i7 = iF2;
                            str = str3;
                            i9 = i11;
                            z2 = z12;
                        } else {
                            z12 = z11;
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        i11 = iF;
                    }
                    if ((j8 & 460288) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.d0;
                            observableField3 = oVar.e0;
                        } else {
                            observableField3 = null;
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        R(16, observableField3);
                        if (observableField4 != null) {
                            bool4 = (Boolean) observableField4.e();
                        } else {
                            bool4 = null;
                        }
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        zG = androidx.databinding.z.G(bool4);
                        iF2 = androidx.databinding.z.F(num);
                    } else {
                        i12 = i12;
                        iF2 = 0;
                        zG = false;
                    }
                    if ((j8 & 395776) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.f0;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool3 = (Boolean) observableField2.e();
                        } else {
                            bool3 = null;
                        }
                        zG2 = androidx.databinding.z.G(bool3);
                    } else {
                        zG2 = false;
                    }
                    if ((j8 & 397314) != 0) {
                        if (oVar != null) {
                            observableField = oVar.V;
                        } else {
                            observableField = null;
                        }
                        z8 = zG2;
                        R(12, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            zIsEmpty = str4.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j8 & 397312) != 0) {
                            if (zIsEmpty) {
                                j11 = FileUtils.ONE_MB;
                            } else {
                                j11 = 524288;
                            }
                            j8 |= j11;
                        }
                        if ((j8 & 397314) != 0) {
                            if (zIsEmpty) {
                                j8 |= 67108864;
                            } else {
                                j8 |= j5;
                            }
                        }
                        if ((j8 & 397312) != 0) {
                            str3 = str4;
                            swiggyEditTextView = this.x;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i13 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            long j22 = j8;
                            string2 = resources.getString(i13);
                            j9 = j22;
                        } else {
                            str3 = str4;
                            zG = zG;
                            j9 = j8;
                            string2 = null;
                        }
                    } else {
                        z8 = zG2;
                        zG = zG;
                        j9 = j8;
                        zIsEmpty = false;
                        string2 = null;
                        str3 = null;
                    }
                    j10 = j9;
                    if ((j9 & 401408) == 0) {
                        z9 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(13, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z9 = observableBoolean3.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j10 & 409600) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z9;
                        R(14, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j10 & 425984) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z12 = z11;
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            j6 = j10;
                            str2 = string2;
                            i6 = i12;
                            z6 = z10;
                            i7 = iF2;
                            str = str3;
                            i9 = i11;
                            z2 = z12;
                        } else {
                            z12 = z11;
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z10 = z9;
                    }
                    if ((j10 & 425984) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z12 = z11;
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z12 = z11;
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    bool = bool2;
                }
                if ((j8 & 393408) != 0) {
                    if (oVar != null) {
                        ObservableInt observableInt4 = oVar.Y;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt4;
                    } else {
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    f2 = f3;
                    R(6, observableInt2);
                    R(7, observableBoolean4);
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z17 = observableBoolean4.b;
                        i8 = i14;
                        z5 = z17;
                    } else {
                        i8 = i14;
                        z5 = false;
                    }
                } else {
                    z7 = z7;
                    f2 = f3;
                    z5 = false;
                    i8 = 0;
                }
                if ((j8 & 393472) != 0) {
                    if (oVar != null) {
                        observableField5 = oVar.k0;
                    } else {
                        observableField5 = null;
                    }
                    R(8, observableField5);
                    if (observableField5 != null) {
                        num2 = (Integer) observableField5.e();
                    } else {
                        num2 = null;
                    }
                    iF = androidx.databinding.z.F(num2);
                } else {
                    iF = 0;
                }
                if ((j8 & 462336) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i11 = iF;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j8 & 460288) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.d0;
                            observableField3 = oVar.e0;
                        } else {
                            observableField3 = null;
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        R(16, observableField3);
                        if (observableField4 != null) {
                            bool4 = (Boolean) observableField4.e();
                        } else {
                            bool4 = null;
                        }
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        zG = androidx.databinding.z.G(bool4);
                        iF2 = androidx.databinding.z.F(num);
                    } else {
                        i12 = i12;
                        iF2 = 0;
                        zG = false;
                    }
                    if ((j8 & 395776) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.f0;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool3 = (Boolean) observableField2.e();
                        } else {
                            bool3 = null;
                        }
                        zG2 = androidx.databinding.z.G(bool3);
                    } else {
                        zG2 = false;
                    }
                    if ((j8 & 397314) != 0) {
                        if (oVar != null) {
                            observableField = oVar.V;
                        } else {
                            observableField = null;
                        }
                        z8 = zG2;
                        R(12, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            zIsEmpty = str4.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j8 & 397312) != 0) {
                            if (zIsEmpty) {
                                j11 = FileUtils.ONE_MB;
                            } else {
                                j11 = 524288;
                            }
                            j8 |= j11;
                        }
                        if ((j8 & 397314) != 0) {
                            if (zIsEmpty) {
                                j8 |= 67108864;
                            } else {
                                j8 |= j5;
                            }
                        }
                        if ((j8 & 397312) != 0) {
                            str3 = str4;
                            swiggyEditTextView = this.x;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i13 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            long j23 = j8;
                            string2 = resources.getString(i13);
                            j9 = j23;
                        } else {
                            str3 = str4;
                            zG = zG;
                            j9 = j8;
                            string2 = null;
                        }
                    } else {
                        z8 = zG2;
                        zG = zG;
                        j9 = j8;
                        zIsEmpty = false;
                        string2 = null;
                        str3 = null;
                    }
                    j10 = j9;
                    if ((j9 & 401408) == 0) {
                        z9 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(13, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z9 = observableBoolean3.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j10 & 409600) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z9;
                        R(14, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j10 & 425984) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z12 = z11;
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            j6 = j10;
                            str2 = string2;
                            i6 = i12;
                            z6 = z10;
                            i7 = iF2;
                            str = str3;
                            i9 = i11;
                            z2 = z12;
                        } else {
                            z12 = z11;
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z10 = z9;
                    }
                    if ((j10 & 425984) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z12 = z11;
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z12 = z11;
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    i11 = iF;
                }
                if ((j8 & 460288) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.d0;
                        observableField3 = oVar.e0;
                    } else {
                        observableField3 = null;
                        observableField4 = null;
                    }
                    R(10, observableField4);
                    R(16, observableField3);
                    if (observableField4 != null) {
                        bool4 = (Boolean) observableField4.e();
                    } else {
                        bool4 = null;
                    }
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    zG = androidx.databinding.z.G(bool4);
                    iF2 = androidx.databinding.z.F(num);
                } else {
                    i12 = i12;
                    iF2 = 0;
                    zG = false;
                }
                if ((j8 & 395776) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.f0;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool3 = (Boolean) observableField2.e();
                    } else {
                        bool3 = null;
                    }
                    zG2 = androidx.databinding.z.G(bool3);
                } else {
                    zG2 = false;
                }
                if ((j8 & 397314) != 0) {
                    if (oVar != null) {
                        observableField = oVar.V;
                    } else {
                        observableField = null;
                    }
                    z8 = zG2;
                    R(12, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        zIsEmpty = str4.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j8 & 397312) != 0) {
                        if (zIsEmpty) {
                            j11 = FileUtils.ONE_MB;
                        } else {
                            j11 = 524288;
                        }
                        j8 |= j11;
                    }
                    if ((j8 & 397314) != 0) {
                        if (zIsEmpty) {
                            j8 |= 67108864;
                        } else {
                            j8 |= j5;
                        }
                    }
                    if ((j8 & 397312) != 0) {
                        str3 = str4;
                        swiggyEditTextView = this.x;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i13 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        long j24 = j8;
                        string2 = resources.getString(i13);
                        j9 = j24;
                    } else {
                        str3 = str4;
                        zG = zG;
                        j9 = j8;
                        string2 = null;
                    }
                } else {
                    z8 = zG2;
                    zG = zG;
                    j9 = j8;
                    zIsEmpty = false;
                    string2 = null;
                    str3 = null;
                }
                j10 = j9;
                if ((j9 & 401408) == 0) {
                    z9 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(13, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z9 = observableBoolean3.b;
                    } else {
                        z9 = false;
                    }
                }
                if ((j10 & 409600) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z9;
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j10 & 425984) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z12 = z11;
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z12 = z11;
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    z10 = z9;
                }
                if ((j10 & 425984) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z12 = z11;
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    z12 = z11;
                }
                j6 = j10;
                str2 = string2;
                i6 = i12;
                z6 = z10;
                i7 = iF2;
                str = str3;
                i9 = i11;
                z2 = z12;
            } else {
                j8 = j7;
            }
            if ((j8 & 393248) != 0) {
                if (oVar != null) {
                    observableBoolean5 = oVar.W;
                } else {
                    observableBoolean5 = null;
                }
                bool = bool2;
                R(5, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j8 & 393408) != 0) {
                    if (oVar != null) {
                        ObservableInt observableInt5 = oVar.Y;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt5;
                    } else {
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    f2 = f3;
                    R(6, observableInt2);
                    R(7, observableBoolean4);
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z18 = observableBoolean4.b;
                        i8 = i14;
                        z5 = z18;
                    } else {
                        i8 = i14;
                        z5 = false;
                    }
                } else {
                    z7 = z7;
                    f2 = f3;
                    z5 = false;
                    i8 = 0;
                }
                if ((j8 & 393472) != 0) {
                    if (oVar != null) {
                        observableField5 = oVar.k0;
                    } else {
                        observableField5 = null;
                    }
                    R(8, observableField5);
                    if (observableField5 != null) {
                        num2 = (Integer) observableField5.e();
                    } else {
                        num2 = null;
                    }
                    iF = androidx.databinding.z.F(num2);
                } else {
                    iF = 0;
                }
                if ((j8 & 462336) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i11 = iF;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j8 & 460288) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.d0;
                            observableField3 = oVar.e0;
                        } else {
                            observableField3 = null;
                            observableField4 = null;
                        }
                        R(10, observableField4);
                        R(16, observableField3);
                        if (observableField4 != null) {
                            bool4 = (Boolean) observableField4.e();
                        } else {
                            bool4 = null;
                        }
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        zG = androidx.databinding.z.G(bool4);
                        iF2 = androidx.databinding.z.F(num);
                    } else {
                        i12 = i12;
                        iF2 = 0;
                        zG = false;
                    }
                    if ((j8 & 395776) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.f0;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool3 = (Boolean) observableField2.e();
                        } else {
                            bool3 = null;
                        }
                        zG2 = androidx.databinding.z.G(bool3);
                    } else {
                        zG2 = false;
                    }
                    if ((j8 & 397314) != 0) {
                        if (oVar != null) {
                            observableField = oVar.V;
                        } else {
                            observableField = null;
                        }
                        z8 = zG2;
                        R(12, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            zIsEmpty = str4.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j8 & 397312) != 0) {
                            if (zIsEmpty) {
                                j11 = FileUtils.ONE_MB;
                            } else {
                                j11 = 524288;
                            }
                            j8 |= j11;
                        }
                        if ((j8 & 397314) != 0) {
                            if (zIsEmpty) {
                                j8 |= 67108864;
                            } else {
                                j8 |= j5;
                            }
                        }
                        if ((j8 & 397312) != 0) {
                            str3 = str4;
                            swiggyEditTextView = this.x;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i13 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            long j25 = j8;
                            string2 = resources.getString(i13);
                            j9 = j25;
                        } else {
                            str3 = str4;
                            zG = zG;
                            j9 = j8;
                            string2 = null;
                        }
                    } else {
                        z8 = zG2;
                        zG = zG;
                        j9 = j8;
                        zIsEmpty = false;
                        string2 = null;
                        str3 = null;
                    }
                    j10 = j9;
                    if ((j9 & 401408) == 0) {
                        z9 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(13, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z9 = observableBoolean3.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j10 & 409600) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z9;
                        R(14, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j10 & 425984) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z12 = z11;
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            j6 = j10;
                            str2 = string2;
                            i6 = i12;
                            z6 = z10;
                            i7 = iF2;
                            str = str3;
                            i9 = i11;
                            z2 = z12;
                        } else {
                            z12 = z11;
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z10 = z9;
                    }
                    if ((j10 & 425984) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z12 = z11;
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z12 = z11;
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    i11 = iF;
                }
                if ((j8 & 460288) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.d0;
                        observableField3 = oVar.e0;
                    } else {
                        observableField3 = null;
                        observableField4 = null;
                    }
                    R(10, observableField4);
                    R(16, observableField3);
                    if (observableField4 != null) {
                        bool4 = (Boolean) observableField4.e();
                    } else {
                        bool4 = null;
                    }
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    zG = androidx.databinding.z.G(bool4);
                    iF2 = androidx.databinding.z.F(num);
                } else {
                    i12 = i12;
                    iF2 = 0;
                    zG = false;
                }
                if ((j8 & 395776) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.f0;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool3 = (Boolean) observableField2.e();
                    } else {
                        bool3 = null;
                    }
                    zG2 = androidx.databinding.z.G(bool3);
                } else {
                    zG2 = false;
                }
                if ((j8 & 397314) != 0) {
                    if (oVar != null) {
                        observableField = oVar.V;
                    } else {
                        observableField = null;
                    }
                    z8 = zG2;
                    R(12, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        zIsEmpty = str4.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j8 & 397312) != 0) {
                        if (zIsEmpty) {
                            j11 = FileUtils.ONE_MB;
                        } else {
                            j11 = 524288;
                        }
                        j8 |= j11;
                    }
                    if ((j8 & 397314) != 0) {
                        if (zIsEmpty) {
                            j8 |= 67108864;
                        } else {
                            j8 |= j5;
                        }
                    }
                    if ((j8 & 397312) != 0) {
                        str3 = str4;
                        swiggyEditTextView = this.x;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i13 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        long j26 = j8;
                        string2 = resources.getString(i13);
                        j9 = j26;
                    } else {
                        str3 = str4;
                        zG = zG;
                        j9 = j8;
                        string2 = null;
                    }
                } else {
                    z8 = zG2;
                    zG = zG;
                    j9 = j8;
                    zIsEmpty = false;
                    string2 = null;
                    str3 = null;
                }
                j10 = j9;
                if ((j9 & 401408) == 0) {
                    z9 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(13, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z9 = observableBoolean3.b;
                    } else {
                        z9 = false;
                    }
                }
                if ((j10 & 409600) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z9;
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j10 & 425984) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z12 = z11;
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z12 = z11;
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    z10 = z9;
                }
                if ((j10 & 425984) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z12 = z11;
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    z12 = z11;
                }
                j6 = j10;
                str2 = string2;
                i6 = i12;
                z6 = z10;
                i7 = iF2;
                str = str3;
                i9 = i11;
                z2 = z12;
            } else {
                bool = bool2;
            }
            if ((j8 & 393408) != 0) {
                if (oVar != null) {
                    ObservableInt observableInt6 = oVar.Y;
                    observableBoolean4 = oVar.X;
                    observableInt2 = observableInt6;
                } else {
                    observableInt2 = null;
                    observableBoolean4 = null;
                }
                f2 = f3;
                R(6, observableInt2);
                R(7, observableBoolean4);
                if (observableInt2 != null) {
                    i14 = observableInt2.b;
                } else {
                    i14 = 0;
                }
                if (observableBoolean4 != null) {
                    boolean z19 = observableBoolean4.b;
                    i8 = i14;
                    z5 = z19;
                } else {
                    i8 = i14;
                    z5 = false;
                }
            } else {
                z7 = z7;
                f2 = f3;
                z5 = false;
                i8 = 0;
            }
            if ((j8 & 393472) != 0) {
                if (oVar != null) {
                    observableField5 = oVar.k0;
                } else {
                    observableField5 = null;
                }
                R(8, observableField5);
                if (observableField5 != null) {
                    num2 = (Integer) observableField5.e();
                } else {
                    num2 = null;
                }
                iF = androidx.databinding.z.F(num2);
            } else {
                iF = 0;
            }
            if ((j8 & 462336) != 0) {
                if (oVar != null) {
                    observableInt = oVar.R;
                } else {
                    observableInt = null;
                }
                i11 = iF;
                R(9, observableInt);
                if (observableInt != null) {
                }
                if ((j8 & 460288) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.d0;
                        observableField3 = oVar.e0;
                    } else {
                        observableField3 = null;
                        observableField4 = null;
                    }
                    R(10, observableField4);
                    R(16, observableField3);
                    if (observableField4 != null) {
                        bool4 = (Boolean) observableField4.e();
                    } else {
                        bool4 = null;
                    }
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    zG = androidx.databinding.z.G(bool4);
                    iF2 = androidx.databinding.z.F(num);
                } else {
                    i12 = i12;
                    iF2 = 0;
                    zG = false;
                }
                if ((j8 & 395776) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.f0;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool3 = (Boolean) observableField2.e();
                    } else {
                        bool3 = null;
                    }
                    zG2 = androidx.databinding.z.G(bool3);
                } else {
                    zG2 = false;
                }
                if ((j8 & 397314) != 0) {
                    if (oVar != null) {
                        observableField = oVar.V;
                    } else {
                        observableField = null;
                    }
                    z8 = zG2;
                    R(12, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        zIsEmpty = str4.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j8 & 397312) != 0) {
                        if (zIsEmpty) {
                            j11 = FileUtils.ONE_MB;
                        } else {
                            j11 = 524288;
                        }
                        j8 |= j11;
                    }
                    if ((j8 & 397314) != 0) {
                        if (zIsEmpty) {
                            j8 |= 67108864;
                        } else {
                            j8 |= j5;
                        }
                    }
                    if ((j8 & 397312) != 0) {
                        str3 = str4;
                        swiggyEditTextView = this.x;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i13 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        long j27 = j8;
                        string2 = resources.getString(i13);
                        j9 = j27;
                    } else {
                        str3 = str4;
                        zG = zG;
                        j9 = j8;
                        string2 = null;
                    }
                } else {
                    z8 = zG2;
                    zG = zG;
                    j9 = j8;
                    zIsEmpty = false;
                    string2 = null;
                    str3 = null;
                }
                j10 = j9;
                if ((j9 & 401408) == 0) {
                    z9 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(13, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z9 = observableBoolean3.b;
                    } else {
                        z9 = false;
                    }
                }
                if ((j10 & 409600) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z9;
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j10 & 425984) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z12 = z11;
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        j6 = j10;
                        str2 = string2;
                        i6 = i12;
                        z6 = z10;
                        i7 = iF2;
                        str = str3;
                        i9 = i11;
                        z2 = z12;
                    } else {
                        z12 = z11;
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    z10 = z9;
                }
                if ((j10 & 425984) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z12 = z11;
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    z12 = z11;
                }
                j6 = j10;
                str2 = string2;
                i6 = i12;
                z6 = z10;
                i7 = iF2;
                str = str3;
                i9 = i11;
                z2 = z12;
            } else {
                i11 = iF;
            }
            if ((j8 & 460288) != 0) {
                if (oVar != null) {
                    observableField4 = oVar.d0;
                    observableField3 = oVar.e0;
                } else {
                    observableField3 = null;
                    observableField4 = null;
                }
                R(10, observableField4);
                R(16, observableField3);
                if (observableField4 != null) {
                    bool4 = (Boolean) observableField4.e();
                } else {
                    bool4 = null;
                }
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                zG = androidx.databinding.z.G(bool4);
                iF2 = androidx.databinding.z.F(num);
            } else {
                i12 = i12;
                iF2 = 0;
                zG = false;
            }
            if ((j8 & 395776) != 0) {
                if (oVar != null) {
                    observableField2 = oVar.f0;
                } else {
                    observableField2 = null;
                }
                R(11, observableField2);
                if (observableField2 != null) {
                    bool3 = (Boolean) observableField2.e();
                } else {
                    bool3 = null;
                }
                zG2 = androidx.databinding.z.G(bool3);
            } else {
                zG2 = false;
            }
            if ((j8 & 397314) != 0) {
                if (oVar != null) {
                    observableField = oVar.V;
                } else {
                    observableField = null;
                }
                z8 = zG2;
                R(12, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    zIsEmpty = str4.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if ((j8 & 397312) != 0) {
                    if (zIsEmpty) {
                        j11 = FileUtils.ONE_MB;
                    } else {
                        j11 = 524288;
                    }
                    j8 |= j11;
                }
                if ((j8 & 397314) != 0) {
                    if (zIsEmpty) {
                        j8 |= 67108864;
                    } else {
                        j8 |= j5;
                    }
                }
                if ((j8 & 397312) != 0) {
                    str3 = str4;
                    swiggyEditTextView = this.x;
                    if (zIsEmpty) {
                        resources = swiggyEditTextView.getResources();
                        i13 = in.swiggy.android.searchsuggestion.l.action_search;
                    } else {
                        resources = swiggyEditTextView.getResources();
                        i13 = in.swiggy.android.searchpagecommons.f.action_edit;
                    }
                    long j28 = j8;
                    string2 = resources.getString(i13);
                    j9 = j28;
                } else {
                    str3 = str4;
                    zG = zG;
                    j9 = j8;
                    string2 = null;
                }
            } else {
                z8 = zG2;
                zG = zG;
                j9 = j8;
                zIsEmpty = false;
                string2 = null;
                str3 = null;
            }
            j10 = j9;
            if ((j9 & 401408) == 0) {
                z9 = false;
            } else {
                if (oVar != null) {
                    observableBoolean3 = oVar.T;
                } else {
                    observableBoolean3 = null;
                }
                R(13, observableBoolean3);
                if (observableBoolean3 != null) {
                    z9 = observableBoolean3.b;
                } else {
                    z9 = false;
                }
            }
            if ((j10 & 409600) != 0) {
                if (oVar != null) {
                    observableBoolean2 = oVar.I0;
                } else {
                    observableBoolean2 = null;
                }
                z10 = z9;
                R(14, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j10 & 425984) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z12 = z11;
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    j6 = j10;
                    str2 = string2;
                    i6 = i12;
                    z6 = z10;
                    i7 = iF2;
                    str = str3;
                    i9 = i11;
                    z2 = z12;
                } else {
                    z12 = z11;
                }
                j6 = j10;
                str2 = string2;
                i6 = i12;
                z6 = z10;
                i7 = iF2;
                str = str3;
                i9 = i11;
                z2 = z12;
            } else {
                z10 = z9;
            }
            if ((j10 & 425984) != 0) {
                if (oVar != null) {
                    observableBoolean = oVar.n0;
                } else {
                    observableBoolean = null;
                }
                z12 = z11;
                R(15, observableBoolean);
                if (observableBoolean != null) {
                }
                j6 = j10;
                str2 = string2;
                i6 = i12;
                z6 = z10;
                i7 = iF2;
                str = str3;
                i9 = i11;
                z2 = z12;
            } else {
                z12 = z11;
            }
            j6 = j10;
            str2 = string2;
            i6 = i12;
            z6 = z10;
            i7 = iF2;
            str = str3;
            i9 = i11;
            z2 = z12;
        } else {
            j3 = 409600;
            j4 = 401408;
            j5 = 33554432;
            f2 = 0.0f;
            fFloatValue = 0.0f;
            f4 = 0.0f;
            j6 = j2;
            z = false;
            i2 = 0;
            d4Var = null;
            iN = 0;
            jVar = null;
            jVar2 = null;
            jVar3 = null;
            d4Var2 = null;
            bVar = null;
            jVar4 = null;
            d4Var3 = null;
            i3 = 0;
            zIsEmpty = false;
            z2 = false;
            z3 = false;
            i4 = 0;
            i5 = 0;
            bool = null;
            z4 = false;
            i6 = 0;
            i7 = 0;
            z5 = false;
            i8 = 0;
            z6 = false;
            z7 = false;
            str = null;
            z8 = false;
            i9 = 0;
            zG = false;
            str2 = null;
        }
        float f5 = f2;
        if ((j6 & j5) == 0) {
            string = null;
        } else {
            ObservableField observableField7 = oVar != null ? oVar.U : null;
            R(1, observableField7);
            if (observableField7 != null) {
                string = (String) observableField7.e();
            } else {
                string = null;
            }
        }
        long j29 = j6 & 397314;
        if (j29 == 0) {
            string = null;
        } else if (zIsEmpty) {
            string = this.x.getResources().getString(in.swiggy.android.commonapp.m.search_bar_content_desc_new);
        }
        if ((j6 & 393216) != 0) {
            com.facebook.appevents.c.o0(this.w, jVar4);
            com.facebook.appevents.c.z0(this.w, z);
            kotlin.jvm.internal.m.i0(this.x, fFloatValue);
            com.facebook.appevents.c.o0(this.x, jVar2);
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.x, jVar3);
            in.swiggy.android.widget.grid.rxcards.view.di.b.e0(this.x, d4Var2, d4Var);
            this.z.setCardBackgroundColor(iN);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.z, i3, i2);
            com.facebook.appevents.c.o0(this.B, d4Var3);
            this.E.setDataModel(bVar);
            com.facebook.appevents.c.o0(this.H, jVar);
            in.swiggy.android.network.interceptors.v.B(this.H, f5);
        }
        if (j29 != 0 && androidx.databinding.z.p >= 4) {
            this.x.setContentDescription(string);
        }
        if ((j6 & 393472) != 0 && androidx.databinding.z.p >= 3) {
            this.x.setImeOptions(i9);
        }
        if ((j6 & 397312) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            com.facebook.appevents.c.W(this.x, str2, null, null, null, null);
        }
        if ((j6 & 393248) != 0) {
            in.swiggy.android.discovery.b.I(this.x, z7);
        }
        if ((j6 & j4) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.P(this.x, z6);
        }
        if ((j6 & 262144) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.b0(this.x);
            com.bumptech.glide.d.z0(this.x, null, this.M);
            DlsIcon dlsIcon = this.B;
            com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.B.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView2 = this.H;
            com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.android.commonapp.m.action_clear_edit_box), this.H.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
        }
        if ((j6 & 393408) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.n.c(this.x, z5, i8);
        }
        if ((j6 & 460288) != 0) {
            LinearLayout linearLayout = this.y;
            linearLayout.getClass();
            Object tag = linearLayout.getTag(in.swiggy.android.searchcommons.j.progress_animator_tag);
            ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
            if (zG && valueAnimator == null) {
                linearLayout.clearAnimation();
                Context context = linearLayout.getContext();
                context.getClass();
                in.swiggy.android.commonsui.ui.view.n nVar = new in.swiggy.android.commonsui.ui.view.n(context);
                linearLayout.setBackground(nVar);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimatorOfFloat.setDuration(i7);
                valueAnimatorOfFloat.addUpdateListener(new androidx.camera.view.l(nVar, 19));
                i10 = i6;
                valueAnimatorOfFloat.addListener(new in.swiggy.android.searchcommons.b(linearLayout, i10, 1));
                linearLayout.setTag(in.swiggy.android.searchcommons.j.progress_animator_tag, valueAnimatorOfFloat);
                valueAnimatorOfFloat.start();
            } else {
                i10 = i6;
                if (valueAnimator == null) {
                    if (i10 != 0) {
                        linearLayout.setBackground(linearLayout.getContext().getDrawable(i10));
                    }
                    linearLayout.setTag(in.swiggy.android.searchcommons.j.progress_animator_tag, null);
                } else if (valueAnimator.isRunning()) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    animatedValue.getClass();
                    float fFloatValue2 = ((Float) animatedValue).floatValue();
                    long duration = valueAnimator.getDuration();
                    valueAnimator.cancel();
                    float f6 = 1.0f - fFloatValue2;
                    Number numberValueOf = f6 > 0.3f ? Double.valueOf(((double) (f6 * duration)) / 1.5d) : Float.valueOf(f6 * duration);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fFloatValue2, 1.0f);
                    valueAnimatorOfFloat2.setDuration(numberValueOf.longValue());
                    valueAnimatorOfFloat2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(linearLayout, 24));
                    valueAnimatorOfFloat2.addListener(new in.swiggy.android.searchcommons.b(linearLayout, i10, 0));
                    linearLayout.setTag(in.swiggy.android.searchcommons.j.progress_animator_tag, valueAnimatorOfFloat2);
                    valueAnimatorOfFloat2.start();
                } else {
                    if (i10 != 0) {
                        linearLayout.setBackground(linearLayout.getContext().getDrawable(i10));
                    }
                    linearLayout.setTag(in.swiggy.android.searchcommons.j.progress_animator_tag, null);
                }
            }
        } else {
            i10 = i6;
        }
        if ((j6 & 395776) != 0) {
            LinearLayout linearLayout2 = this.y;
            linearLayout2.getClass();
            if (z8) {
                Object tag2 = linearLayout2.getTag(in.swiggy.android.searchcommons.j.progress_animator_tag);
                ValueAnimator valueAnimator2 = tag2 instanceof ValueAnimator ? (ValueAnimator) tag2 : null;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                if (i10 != 0) {
                    linearLayout2.setBackground(linearLayout2.getContext().getDrawable(i10));
                }
                linearLayout2.setTag(in.swiggy.android.searchcommons.j.progress_animator_tag, null);
                linearLayout2.setTag(in.swiggy.android.searchcommons.j.ai_progress_animator_tag, Boolean.TRUE);
                Context context2 = linearLayout2.getContext();
                context2.getClass();
                in.swiggy.android.commonsui.ui.view.d dVar = new in.swiggy.android.commonsui.ui.view.d(context2);
                linearLayout2.setBackground(dVar);
                dVar.b();
            } else {
                Object tag3 = linearLayout2.getTag(in.swiggy.android.searchcommons.j.ai_progress_animator_tag);
                if (Intrinsics.e(tag3 instanceof Boolean ? (Boolean) tag3 : null, Boolean.TRUE)) {
                    linearLayout2.setTag(in.swiggy.android.searchcommons.j.ai_progress_animator_tag, Boolean.FALSE);
                    Drawable background = linearLayout2.getBackground();
                    in.swiggy.android.commonsui.ui.view.d dVar2 = background instanceof in.swiggy.android.commonsui.ui.view.d ? (in.swiggy.android.commonsui.ui.view.d) background : null;
                    if (dVar2 != null) {
                        dVar2.d(new androidx.compose.foundation.pager.h0(linearLayout2, i10, 14));
                    }
                }
            }
        }
        if ((j6 & 393217) != 0) {
            this.z.setCardElevation(f4);
        }
        if ((j6 & 425984) != 0) {
            boolean z20 = z4;
            com.facebook.appevents.c.z0(this.A, z20);
            com.facebook.appevents.c.z0(this.B, z20);
        }
        if ((j6 & 393232) != 0) {
            Boolean bool5 = bool;
            com.facebook.appevents.ml.g.p(this.A, bool5);
            com.facebook.appevents.ml.g.p(this.H, bool5);
        }
        if ((j6 & 393224) != 0) {
            kotlin.jvm.internal.m.d(this.C, i5);
        }
        if ((j6 & 393220) != 0) {
            kotlin.jvm.internal.m.d(this.D, i4);
            com.facebook.appevents.c.s0(this.D, z3);
        }
        if ((j6 & j3) != 0) {
            com.facebook.appevents.c.z0(this.H, z2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.N = 262144L;
        }
        C();
    }
}
