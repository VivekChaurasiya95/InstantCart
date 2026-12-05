package in.swiggy.android.menupage.databinding;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends androidx.databinding.z {
    public static final SparseIntArray P;
    public final DlsIcon A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final AppCompatImageView E;
    public final AppCompatImageView F;
    public final DlsTextView G;
    public final AppCompatImageView H;
    public in.swiggy.android.menupage.viewmodel.z I;
    public boolean J;
    public boolean K;
    public final LinearLayout L;
    public y0 M;
    public y0 N;
    public long O;
    public final AppCompatImageView w;
    public final MaterialCardView x;
    public final ConstraintLayout y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.layout_search_query, 13);
        sparseIntArray.put(in.swiggy.android.menupage.i.search_ic, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, null, P);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[10];
        DlsIcon dlsIcon = (DlsIcon) objArrX[11];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[12];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[5];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[9];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[8];
        this.w = appCompatImageView;
        this.x = materialCardView;
        this.y = constraintLayout;
        this.z = view2;
        this.A = dlsIcon;
        this.B = dlsTextView;
        this.C = dlsTextView2;
        this.D = dlsTextView3;
        this.E = appCompatImageView2;
        this.F = appCompatImageView3;
        this.G = dlsTextView4;
        this.H = appCompatImageView4;
        this.O = -1L;
        appCompatImageView.setTag(null);
        materialCardView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[6];
        this.L = linearLayout;
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        dlsTextView4.setTag(null);
        appCompatImageView4.setTag(null);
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
                    this.O |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2048;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            c0((in.swiggy.android.menupage.viewmodel.z) obj);
            return true;
        }
        if (133 == i2) {
            a0(((Boolean) obj).booleanValue());
            return true;
        }
        if (100 != i2) {
            return false;
        }
        Z(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z) {
        this.J = z;
        synchronized (this) {
            this.O |= 16384;
        }
        c(100);
        C();
    }

    public final void a0(boolean z) {
        this.K = z;
        synchronized (this) {
            this.O |= 8192;
        }
        c(133);
        C();
    }

    public final void c0(in.swiggy.android.menupage.viewmodel.z zVar) {
        this.I = zVar;
        synchronized (this) {
            this.O |= 4096;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:103:0x0188  */
    /* JADX WARN: Code duplicated, block: B:104:0x018f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0198  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:123:0x01cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:129:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:134:0x01eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:145:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x0209  */
    /* JADX WARN: Code duplicated, block: B:148:0x0210  */
    /* JADX WARN: Code duplicated, block: B:151:0x0217  */
    /* JADX WARN: Code duplicated, block: B:152:0x021a  */
    /* JADX WARN: Code duplicated, block: B:154:0x021e  */
    /* JADX WARN: Code duplicated, block: B:157:0x022a  */
    /* JADX WARN: Code duplicated, block: B:159:0x022e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0233  */
    /* JADX WARN: Code duplicated, block: B:164:0x023c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0269  */
    /* JADX WARN: Code duplicated, block: B:197:0x031c A[PHI: r54
  0x031c: PHI (r54v3 long) = (r54v2 long), (r54v27 long) binds: [B:177:0x02de, B:190:0x030a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:227:0x0376  */
    /* JADX WARN: Code duplicated, block: B:311:0x047f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x0481  */
    /* JADX WARN: Code duplicated, block: B:313:0x0484  */
    /* JADX WARN: Code duplicated, block: B:315:0x0488 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x048a  */
    /* JADX WARN: Code duplicated, block: B:318:0x0492  */
    /* JADX WARN: Code duplicated, block: B:320:0x049a  */
    /* JADX WARN: Code duplicated, block: B:321:0x049d  */
    /* JADX WARN: Code duplicated, block: B:323:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:326:0x04a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:327:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:328:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:330:0x04b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:333:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:335:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:336:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:338:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:341:0x04d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:343:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:345:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:348:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:349:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:352:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:353:0x053c  */
    /* JADX WARN: Code duplicated, block: B:356:0x0544  */
    /* JADX WARN: Code duplicated, block: B:359:0x054f  */
    /* JADX WARN: Code duplicated, block: B:362:0x055a  */
    /* JADX WARN: Code duplicated, block: B:364:0x0563 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:365:0x0565  */
    /* JADX WARN: Code duplicated, block: B:366:0x0567  */
    /* JADX WARN: Code duplicated, block: B:368:0x056e  */
    /* JADX WARN: Code duplicated, block: B:373:0x05c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:374:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:379:0x0624  */
    /* JADX WARN: Code duplicated, block: B:382:0x0634  */
    /* JADX WARN: Code duplicated, block: B:385:0x0647  */
    /* JADX WARN: Code duplicated, block: B:388:0x0689  */
    /* JADX WARN: Code duplicated, block: B:390:0x0692  */
    /* JADX WARN: Code duplicated, block: B:393:0x069f  */
    /* JADX WARN: Code duplicated, block: B:396:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:399:0x06be  */
    /* JADX WARN: Code duplicated, block: B:402:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:405:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:408:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:411:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:418:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x011f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:70:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0140  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:82:0x014e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x015a  */
    /* JADX WARN: Code duplicated, block: B:89:0x015f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0167  */
    /* JADX WARN: Code duplicated, block: B:93:0x016e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x017b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        float dimension;
        CharSequence charSequence;
        String str;
        y0 y0Var;
        int iIntValue;
        TextColor textColor;
        TextStyle textStyle;
        int i3;
        boolean z;
        in.swiggy.android.menupage.viewmodel.i iVar;
        in.swiggy.android.menupage.viewmodel.i iVar2;
        y0 y0Var2;
        int i4;
        ObservableBoolean observableBoolean;
        String str2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ObservableBoolean observableBoolean2;
        boolean z8;
        TextColor textColor2;
        boolean z9;
        boolean z10;
        boolean z11;
        int i5;
        boolean z12;
        boolean z13;
        boolean z14;
        String str3;
        boolean z15;
        long j6;
        int i6;
        long j7;
        int i7;
        long j8;
        boolean z16;
        LinearLayout linearLayout;
        int i8;
        boolean z17;
        int i9;
        long j9;
        boolean z18;
        int i10;
        long j10;
        int iN;
        boolean z19;
        long j11;
        TextStyle textStyle2;
        int i11;
        String str4;
        long j12;
        long j13;
        boolean z20;
        long j14;
        String str5;
        boolean z21;
        boolean z22;
        ObservableBoolean observableBoolean3;
        ObservableField observableField;
        ObservableBoolean observableBoolean4;
        ObservableBoolean observableBoolean5;
        ObservableField observableField2;
        ObservableField observableField3;
        Boolean bool;
        boolean zG;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableInt observableInt;
        boolean zC;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.menupage.viewmodel.z zVar = this.I;
        boolean z23 = this.K;
        boolean z24 = this.J;
        if ((40955 & j2) != 0) {
            long j15 = j2 & 36864;
            j3 = 37376;
            if (j15 != 0) {
                if (zVar != null) {
                    y0Var = this.M;
                    if (y0Var == null) {
                        y0Var = new y0(1);
                        this.M = y0Var;
                    }
                    y0Var.b = zVar;
                    iIntValue = ((Number) zVar.D.getF87262a()).intValue();
                    zC = zVar.c();
                    j4 = 37120;
                    iVar = zVar.f56958f;
                    iVar2 = zVar.f56959g;
                    y0Var2 = this.N;
                    if (y0Var2 == null) {
                        y0Var2 = new y0(0);
                        this.N = y0Var2;
                    }
                    y0Var2.b = zVar;
                    i2 = zVar.C;
                } else {
                    j4 = 37120;
                    i2 = 0;
                    iIntValue = 0;
                    zC = false;
                    iVar2 = null;
                    y0Var2 = null;
                    y0Var = null;
                    iVar = null;
                }
                if (j15 != 0) {
                    j2 |= zC ? 524288L : 262144L;
                }
                iN = androidx.databinding.z.n(this.x, zC ? in.swiggy.android.menupage.f.grey_5_percent : in.swiggy.android.orderdetails.c.transparent);
            } else {
                j4 = 37120;
                iN = 0;
                i2 = 0;
                iIntValue = 0;
                iVar2 = null;
                y0Var2 = null;
                y0Var = null;
                iVar = null;
            }
            long j16 = j2 & 36865;
            if (j16 != 0) {
                observableBoolean = zVar != null ? zVar.u : null;
                R(0, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                if (j16 != 0) {
                    j2 = z2 ? j2 | 137438953472L : j2 | 68719476736L;
                }
                boolean z25 = !z2;
                long j17 = j2;
                dimension = this.y.getResources().getDimension(z2 ? in.swiggy.android.dls.h.spacing_small : in.swiggy.android.dls.h.spacing_x_small);
                j2 = j17;
                z19 = z25;
            } else {
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                observableBoolean = null;
                z2 = false;
                z19 = false;
            }
            if ((j2 & 36866) != 0) {
                j11 = j2;
                ObservableField observableField6 = zVar != null ? zVar.r : null;
                R(1, observableField6);
                textStyle2 = observableField6 != null ? (TextStyle) observableField6.e() : null;
                if ((j11 & 36872) != 0) {
                    if (zVar != null) {
                        observableInt = zVar.E;
                    } else {
                        observableInt = null;
                    }
                    textStyle = textStyle2;
                    R(3, observableInt);
                    i11 = observableInt != null ? observableInt.b : 0;
                    if ((j11 & 36880) != 0) {
                        if (zVar != null) {
                            observableField5 = zVar.s;
                        } else {
                            observableField5 = null;
                        }
                        i3 = i11;
                        R(4, observableField5);
                        str4 = observableField5 != null ? (String) observableField5.e() : null;
                        if ((j11 & 36896) != 0) {
                            if (zVar != null) {
                                observableField4 = zVar.o;
                            } else {
                                observableField4 = null;
                            }
                            str2 = str4;
                            R(5, observableField4);
                            CharSequence charSequence2 = observableField4 != null ? (CharSequence) observableField4.e() : null;
                            j12 = j11 & 37953;
                            charSequence = charSequence2;
                            if (j12 != 0) {
                                if (zVar != null) {
                                    observableField3 = zVar.p;
                                } else {
                                    observableField3 = null;
                                }
                                R(6, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                } else {
                                    bool = null;
                                }
                                zG = androidx.databinding.z.G(bool);
                                if (j12 != 0) {
                                    if (zG) {
                                        j11 |= 131072;
                                    } else {
                                        j11 |= 65536;
                                    }
                                }
                                long j18 = j11;
                                z20 = zG;
                                j13 = j18;
                            } else {
                                j13 = j11;
                                z20 = false;
                            }
                            j14 = j13;
                            if ((j13 & 36992) == 0) {
                                str5 = null;
                            } else {
                                if (zVar != null) {
                                    observableField2 = zVar.n;
                                } else {
                                    observableField2 = null;
                                }
                                R(7, observableField2);
                                if (observableField2 != null) {
                                    str5 = (String) observableField2.e();
                                } else {
                                    str5 = null;
                                }
                            }
                            if ((j14 & j4) != 0) {
                                if (zVar != null) {
                                    observableBoolean5 = zVar.v;
                                } else {
                                    observableBoolean5 = null;
                                }
                                str = str5;
                                R(8, observableBoolean5);
                                z21 = observableBoolean5 != null ? observableBoolean5.b : false;
                                if ((j14 & 37376) != 0) {
                                    if (zVar != null) {
                                        observableBoolean4 = zVar.z;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    z = z21;
                                    R(9, observableBoolean4);
                                    z5 = observableBoolean4 != null ? observableBoolean4.b : false;
                                    if ((j14 & 37888) != 0) {
                                        if (zVar != null) {
                                            observableBoolean3 = zVar.A;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(10, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z22 = observableBoolean3.b;
                                        } else {
                                            z22 = false;
                                        }
                                        z6 = !z22;
                                    } else {
                                        z22 = false;
                                        observableBoolean3 = null;
                                        z6 = false;
                                    }
                                    if ((j14 & 38912) != 0) {
                                        z7 = z22;
                                        if (zVar != null) {
                                            observableField = zVar.q;
                                        } else {
                                            observableField = null;
                                        }
                                        observableBoolean2 = observableBoolean3;
                                        R(11, observableField);
                                        if (observableField != null) {
                                            int i12 = iN;
                                            textColor = (TextColor) observableField.e();
                                            i4 = i12;
                                        }
                                        z3 = z19;
                                        z4 = z20;
                                        j5 = j14;
                                    } else {
                                        z7 = z22;
                                        observableBoolean2 = observableBoolean3;
                                    }
                                    i4 = iN;
                                    textColor = null;
                                    z3 = z19;
                                    z4 = z20;
                                    j5 = j14;
                                } else {
                                    z = z21;
                                }
                                if ((j14 & 37888) != 0) {
                                    if (zVar != null) {
                                        observableBoolean3 = zVar.A;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(10, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z22 = observableBoolean3.b;
                                    } else {
                                        z22 = false;
                                    }
                                    z6 = !z22;
                                } else {
                                    z22 = false;
                                    observableBoolean3 = null;
                                    z6 = false;
                                }
                                if ((j14 & 38912) != 0) {
                                    z7 = z22;
                                    if (zVar != null) {
                                        observableField = zVar.q;
                                    } else {
                                        observableField = null;
                                    }
                                    observableBoolean2 = observableBoolean3;
                                    R(11, observableField);
                                    if (observableField != null) {
                                        int i13 = iN;
                                        textColor = (TextColor) observableField.e();
                                        i4 = i13;
                                    }
                                    z3 = z19;
                                    z4 = z20;
                                    j5 = j14;
                                } else {
                                    z7 = z22;
                                    observableBoolean2 = observableBoolean3;
                                }
                                i4 = iN;
                                textColor = null;
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                str = str5;
                            }
                            if ((j14 & 37376) != 0) {
                                if (zVar != null) {
                                    observableBoolean4 = zVar.z;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z = z21;
                                R(9, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                if ((j14 & 37888) != 0) {
                                    if (zVar != null) {
                                        observableBoolean3 = zVar.A;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(10, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z22 = observableBoolean3.b;
                                    } else {
                                        z22 = false;
                                    }
                                    z6 = !z22;
                                } else {
                                    z22 = false;
                                    observableBoolean3 = null;
                                    z6 = false;
                                }
                                if ((j14 & 38912) != 0) {
                                    z7 = z22;
                                    if (zVar != null) {
                                        observableField = zVar.q;
                                    } else {
                                        observableField = null;
                                    }
                                    observableBoolean2 = observableBoolean3;
                                    R(11, observableField);
                                    if (observableField != null) {
                                        int i14 = iN;
                                        textColor = (TextColor) observableField.e();
                                        i4 = i14;
                                    }
                                    z3 = z19;
                                    z4 = z20;
                                    j5 = j14;
                                } else {
                                    z7 = z22;
                                    observableBoolean2 = observableBoolean3;
                                }
                                i4 = iN;
                                textColor = null;
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z = z21;
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i15 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i15;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            str2 = str4;
                        }
                        j12 = j11 & 37953;
                        charSequence = charSequence2;
                        if (j12 != 0) {
                            if (zVar != null) {
                                observableField3 = zVar.p;
                            } else {
                                observableField3 = null;
                            }
                            R(6, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                            if (j12 != 0) {
                                if (zG) {
                                    j11 |= 131072;
                                } else {
                                    j11 |= 65536;
                                }
                            }
                            long j19 = j11;
                            z20 = zG;
                            j13 = j19;
                        } else {
                            j13 = j11;
                            z20 = false;
                        }
                        j14 = j13;
                        if ((j13 & 36992) == 0) {
                            str5 = null;
                        } else {
                            if (zVar != null) {
                                observableField2 = zVar.n;
                            } else {
                                observableField2 = null;
                            }
                            R(7, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                        }
                        if ((j14 & j4) != 0) {
                            if (zVar != null) {
                                observableBoolean5 = zVar.v;
                            } else {
                                observableBoolean5 = null;
                            }
                            str = str5;
                            R(8, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j14 & 37376) != 0) {
                                if (zVar != null) {
                                    observableBoolean4 = zVar.z;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z = z21;
                                R(9, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                if ((j14 & 37888) != 0) {
                                    if (zVar != null) {
                                        observableBoolean3 = zVar.A;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(10, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z22 = observableBoolean3.b;
                                    } else {
                                        z22 = false;
                                    }
                                    z6 = !z22;
                                } else {
                                    z22 = false;
                                    observableBoolean3 = null;
                                    z6 = false;
                                }
                                if ((j14 & 38912) != 0) {
                                    z7 = z22;
                                    if (zVar != null) {
                                        observableField = zVar.q;
                                    } else {
                                        observableField = null;
                                    }
                                    observableBoolean2 = observableBoolean3;
                                    R(11, observableField);
                                    if (observableField != null) {
                                        int i16 = iN;
                                        textColor = (TextColor) observableField.e();
                                        i4 = i16;
                                    }
                                    z3 = z19;
                                    z4 = z20;
                                    j5 = j14;
                                } else {
                                    z7 = z22;
                                    observableBoolean2 = observableBoolean3;
                                }
                                i4 = iN;
                                textColor = null;
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z = z21;
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i17 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i17;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            str = str5;
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i18 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i18;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i19 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i19;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        i3 = i11;
                    }
                    if ((j11 & 36896) != 0) {
                        if (zVar != null) {
                            observableField4 = zVar.o;
                        } else {
                            observableField4 = null;
                        }
                        str2 = str4;
                        R(5, observableField4);
                        if (observableField4 != null) {
                        }
                        j12 = j11 & 37953;
                        charSequence = charSequence2;
                        if (j12 != 0) {
                            if (zVar != null) {
                                observableField3 = zVar.p;
                            } else {
                                observableField3 = null;
                            }
                            R(6, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                            if (j12 != 0) {
                                if (zG) {
                                    j11 |= 131072;
                                } else {
                                    j11 |= 65536;
                                }
                            }
                            long j110 = j11;
                            z20 = zG;
                            j13 = j110;
                        } else {
                            j13 = j11;
                            z20 = false;
                        }
                        j14 = j13;
                        if ((j13 & 36992) == 0) {
                            str5 = null;
                        } else {
                            if (zVar != null) {
                                observableField2 = zVar.n;
                            } else {
                                observableField2 = null;
                            }
                            R(7, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                        }
                        if ((j14 & j4) != 0) {
                            if (zVar != null) {
                                observableBoolean5 = zVar.v;
                            } else {
                                observableBoolean5 = null;
                            }
                            str = str5;
                            R(8, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j14 & 37376) != 0) {
                                if (zVar != null) {
                                    observableBoolean4 = zVar.z;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z = z21;
                                R(9, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                if ((j14 & 37888) != 0) {
                                    if (zVar != null) {
                                        observableBoolean3 = zVar.A;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(10, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z22 = observableBoolean3.b;
                                    } else {
                                        z22 = false;
                                    }
                                    z6 = !z22;
                                } else {
                                    z22 = false;
                                    observableBoolean3 = null;
                                    z6 = false;
                                }
                                if ((j14 & 38912) != 0) {
                                    z7 = z22;
                                    if (zVar != null) {
                                        observableField = zVar.q;
                                    } else {
                                        observableField = null;
                                    }
                                    observableBoolean2 = observableBoolean3;
                                    R(11, observableField);
                                    if (observableField != null) {
                                        int i110 = iN;
                                        textColor = (TextColor) observableField.e();
                                        i4 = i110;
                                    }
                                    z3 = z19;
                                    z4 = z20;
                                    j5 = j14;
                                } else {
                                    z7 = z22;
                                    observableBoolean2 = observableBoolean3;
                                }
                                i4 = iN;
                                textColor = null;
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z = z21;
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i111 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i111;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            str = str5;
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i112 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i112;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i113 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i113;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str2 = str4;
                    }
                    j12 = j11 & 37953;
                    charSequence = charSequence2;
                    if (j12 != 0) {
                        if (zVar != null) {
                            observableField3 = zVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                        if (j12 != 0) {
                            if (zG) {
                                j11 |= 131072;
                            } else {
                                j11 |= 65536;
                            }
                        }
                        long j111 = j11;
                        z20 = zG;
                        j13 = j111;
                    } else {
                        j13 = j11;
                        z20 = false;
                    }
                    j14 = j13;
                    if ((j13 & 36992) == 0) {
                        str5 = null;
                    } else {
                        if (zVar != null) {
                            observableField2 = zVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j14 & j4) != 0) {
                        if (zVar != null) {
                            observableBoolean5 = zVar.v;
                        } else {
                            observableBoolean5 = null;
                        }
                        str = str5;
                        R(8, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i114 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i114;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i115 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i115;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str = str5;
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i116 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i116;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i117 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i117;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    textStyle = textStyle2;
                }
                if ((j11 & 36880) != 0) {
                    if (zVar != null) {
                        observableField5 = zVar.s;
                    } else {
                        observableField5 = null;
                    }
                    i3 = i11;
                    R(4, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j11 & 36896) != 0) {
                        if (zVar != null) {
                            observableField4 = zVar.o;
                        } else {
                            observableField4 = null;
                        }
                        str2 = str4;
                        R(5, observableField4);
                        if (observableField4 != null) {
                        }
                        j12 = j11 & 37953;
                        charSequence = charSequence2;
                        if (j12 != 0) {
                            if (zVar != null) {
                                observableField3 = zVar.p;
                            } else {
                                observableField3 = null;
                            }
                            R(6, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                            if (j12 != 0) {
                                if (zG) {
                                    j11 |= 131072;
                                } else {
                                    j11 |= 65536;
                                }
                            }
                            long j112 = j11;
                            z20 = zG;
                            j13 = j112;
                        } else {
                            j13 = j11;
                            z20 = false;
                        }
                        j14 = j13;
                        if ((j13 & 36992) == 0) {
                            str5 = null;
                        } else {
                            if (zVar != null) {
                                observableField2 = zVar.n;
                            } else {
                                observableField2 = null;
                            }
                            R(7, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                        }
                        if ((j14 & j4) != 0) {
                            if (zVar != null) {
                                observableBoolean5 = zVar.v;
                            } else {
                                observableBoolean5 = null;
                            }
                            str = str5;
                            R(8, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j14 & 37376) != 0) {
                                if (zVar != null) {
                                    observableBoolean4 = zVar.z;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z = z21;
                                R(9, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                if ((j14 & 37888) != 0) {
                                    if (zVar != null) {
                                        observableBoolean3 = zVar.A;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(10, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z22 = observableBoolean3.b;
                                    } else {
                                        z22 = false;
                                    }
                                    z6 = !z22;
                                } else {
                                    z22 = false;
                                    observableBoolean3 = null;
                                    z6 = false;
                                }
                                if ((j14 & 38912) != 0) {
                                    z7 = z22;
                                    if (zVar != null) {
                                        observableField = zVar.q;
                                    } else {
                                        observableField = null;
                                    }
                                    observableBoolean2 = observableBoolean3;
                                    R(11, observableField);
                                    if (observableField != null) {
                                        int i118 = iN;
                                        textColor = (TextColor) observableField.e();
                                        i4 = i118;
                                    }
                                    z3 = z19;
                                    z4 = z20;
                                    j5 = j14;
                                } else {
                                    z7 = z22;
                                    observableBoolean2 = observableBoolean3;
                                }
                                i4 = iN;
                                textColor = null;
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z = z21;
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i119 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i119;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            str = str5;
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i1110 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i1110;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1111 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1111;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str2 = str4;
                    }
                    j12 = j11 & 37953;
                    charSequence = charSequence2;
                    if (j12 != 0) {
                        if (zVar != null) {
                            observableField3 = zVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                        if (j12 != 0) {
                            if (zG) {
                                j11 |= 131072;
                            } else {
                                j11 |= 65536;
                            }
                        }
                        long j113 = j11;
                        z20 = zG;
                        j13 = j113;
                    } else {
                        j13 = j11;
                        z20 = false;
                    }
                    j14 = j13;
                    if ((j13 & 36992) == 0) {
                        str5 = null;
                    } else {
                        if (zVar != null) {
                            observableField2 = zVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j14 & j4) != 0) {
                        if (zVar != null) {
                            observableBoolean5 = zVar.v;
                        } else {
                            observableBoolean5 = null;
                        }
                        str = str5;
                        R(8, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i1112 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i1112;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1113 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1113;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str = str5;
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1114 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1114;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i1115 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i1115;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    i3 = i11;
                }
                if ((j11 & 36896) != 0) {
                    if (zVar != null) {
                        observableField4 = zVar.o;
                    } else {
                        observableField4 = null;
                    }
                    str2 = str4;
                    R(5, observableField4);
                    if (observableField4 != null) {
                    }
                    j12 = j11 & 37953;
                    charSequence = charSequence2;
                    if (j12 != 0) {
                        if (zVar != null) {
                            observableField3 = zVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                        if (j12 != 0) {
                            if (zG) {
                                j11 |= 131072;
                            } else {
                                j11 |= 65536;
                            }
                        }
                        long j114 = j11;
                        z20 = zG;
                        j13 = j114;
                    } else {
                        j13 = j11;
                        z20 = false;
                    }
                    j14 = j13;
                    if ((j13 & 36992) == 0) {
                        str5 = null;
                    } else {
                        if (zVar != null) {
                            observableField2 = zVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j14 & j4) != 0) {
                        if (zVar != null) {
                            observableBoolean5 = zVar.v;
                        } else {
                            observableBoolean5 = null;
                        }
                        str = str5;
                        R(8, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i1116 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i1116;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1117 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1117;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str = str5;
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1118 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1118;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i1119 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i1119;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    str2 = str4;
                }
                j12 = j11 & 37953;
                charSequence = charSequence2;
                if (j12 != 0) {
                    if (zVar != null) {
                        observableField3 = zVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                    if (j12 != 0) {
                        if (zG) {
                            j11 |= 131072;
                        } else {
                            j11 |= 65536;
                        }
                    }
                    long j115 = j11;
                    z20 = zG;
                    j13 = j115;
                } else {
                    j13 = j11;
                    z20 = false;
                }
                j14 = j13;
                if ((j13 & 36992) == 0) {
                    str5 = null;
                } else {
                    if (zVar != null) {
                        observableField2 = zVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j14 & j4) != 0) {
                    if (zVar != null) {
                        observableBoolean5 = zVar.v;
                    } else {
                        observableBoolean5 = null;
                    }
                    str = str5;
                    R(8, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i11110 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i11110;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i11111 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i11111;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    str = str5;
                }
                if ((j14 & 37376) != 0) {
                    if (zVar != null) {
                        observableBoolean4 = zVar.z;
                    } else {
                        observableBoolean4 = null;
                    }
                    z = z21;
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i11112 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i11112;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z = z21;
                }
                if ((j14 & 37888) != 0) {
                    if (zVar != null) {
                        observableBoolean3 = zVar.A;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    z6 = !z22;
                } else {
                    z22 = false;
                    observableBoolean3 = null;
                    z6 = false;
                }
                if ((j14 & 38912) != 0) {
                    z7 = z22;
                    if (zVar != null) {
                        observableField = zVar.q;
                    } else {
                        observableField = null;
                    }
                    observableBoolean2 = observableBoolean3;
                    R(11, observableField);
                    if (observableField != null) {
                        int i11113 = iN;
                        textColor = (TextColor) observableField.e();
                        i4 = i11113;
                    }
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z7 = z22;
                    observableBoolean2 = observableBoolean3;
                }
                i4 = iN;
                textColor = null;
                z3 = z19;
                z4 = z20;
                j5 = j14;
            } else {
                j11 = j2;
            }
            if ((j11 & 36872) != 0) {
                if (zVar != null) {
                    observableInt = zVar.E;
                } else {
                    observableInt = null;
                }
                textStyle = textStyle2;
                R(3, observableInt);
                if (observableInt != null) {
                }
                if ((j11 & 36880) != 0) {
                    if (zVar != null) {
                        observableField5 = zVar.s;
                    } else {
                        observableField5 = null;
                    }
                    i3 = i11;
                    R(4, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j11 & 36896) != 0) {
                        if (zVar != null) {
                            observableField4 = zVar.o;
                        } else {
                            observableField4 = null;
                        }
                        str2 = str4;
                        R(5, observableField4);
                        if (observableField4 != null) {
                        }
                        j12 = j11 & 37953;
                        charSequence = charSequence2;
                        if (j12 != 0) {
                            if (zVar != null) {
                                observableField3 = zVar.p;
                            } else {
                                observableField3 = null;
                            }
                            R(6, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                            if (j12 != 0) {
                                if (zG) {
                                    j11 |= 131072;
                                } else {
                                    j11 |= 65536;
                                }
                            }
                            long j116 = j11;
                            z20 = zG;
                            j13 = j116;
                        } else {
                            j13 = j11;
                            z20 = false;
                        }
                        j14 = j13;
                        if ((j13 & 36992) == 0) {
                            str5 = null;
                        } else {
                            if (zVar != null) {
                                observableField2 = zVar.n;
                            } else {
                                observableField2 = null;
                            }
                            R(7, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                        }
                        if ((j14 & j4) != 0) {
                            if (zVar != null) {
                                observableBoolean5 = zVar.v;
                            } else {
                                observableBoolean5 = null;
                            }
                            str = str5;
                            R(8, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j14 & 37376) != 0) {
                                if (zVar != null) {
                                    observableBoolean4 = zVar.z;
                                } else {
                                    observableBoolean4 = null;
                                }
                                z = z21;
                                R(9, observableBoolean4);
                                if (observableBoolean4 != null) {
                                }
                                if ((j14 & 37888) != 0) {
                                    if (zVar != null) {
                                        observableBoolean3 = zVar.A;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(10, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z22 = observableBoolean3.b;
                                    } else {
                                        z22 = false;
                                    }
                                    z6 = !z22;
                                } else {
                                    z22 = false;
                                    observableBoolean3 = null;
                                    z6 = false;
                                }
                                if ((j14 & 38912) != 0) {
                                    z7 = z22;
                                    if (zVar != null) {
                                        observableField = zVar.q;
                                    } else {
                                        observableField = null;
                                    }
                                    observableBoolean2 = observableBoolean3;
                                    R(11, observableField);
                                    if (observableField != null) {
                                        int i11114 = iN;
                                        textColor = (TextColor) observableField.e();
                                        i4 = i11114;
                                    }
                                    z3 = z19;
                                    z4 = z20;
                                    j5 = j14;
                                } else {
                                    z7 = z22;
                                    observableBoolean2 = observableBoolean3;
                                }
                                i4 = iN;
                                textColor = null;
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z = z21;
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i11115 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i11115;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            str = str5;
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i11116 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i11116;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i11117 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i11117;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str2 = str4;
                    }
                    j12 = j11 & 37953;
                    charSequence = charSequence2;
                    if (j12 != 0) {
                        if (zVar != null) {
                            observableField3 = zVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                        if (j12 != 0) {
                            if (zG) {
                                j11 |= 131072;
                            } else {
                                j11 |= 65536;
                            }
                        }
                        long j117 = j11;
                        z20 = zG;
                        j13 = j117;
                    } else {
                        j13 = j11;
                        z20 = false;
                    }
                    j14 = j13;
                    if ((j13 & 36992) == 0) {
                        str5 = null;
                    } else {
                        if (zVar != null) {
                            observableField2 = zVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j14 & j4) != 0) {
                        if (zVar != null) {
                            observableBoolean5 = zVar.v;
                        } else {
                            observableBoolean5 = null;
                        }
                        str = str5;
                        R(8, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i11118 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i11118;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i11119 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i11119;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str = str5;
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i111110 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i111110;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i111111 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i111111;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    i3 = i11;
                }
                if ((j11 & 36896) != 0) {
                    if (zVar != null) {
                        observableField4 = zVar.o;
                    } else {
                        observableField4 = null;
                    }
                    str2 = str4;
                    R(5, observableField4);
                    if (observableField4 != null) {
                    }
                    j12 = j11 & 37953;
                    charSequence = charSequence2;
                    if (j12 != 0) {
                        if (zVar != null) {
                            observableField3 = zVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                        if (j12 != 0) {
                            if (zG) {
                                j11 |= 131072;
                            } else {
                                j11 |= 65536;
                            }
                        }
                        long j118 = j11;
                        z20 = zG;
                        j13 = j118;
                    } else {
                        j13 = j11;
                        z20 = false;
                    }
                    j14 = j13;
                    if ((j13 & 36992) == 0) {
                        str5 = null;
                    } else {
                        if (zVar != null) {
                            observableField2 = zVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j14 & j4) != 0) {
                        if (zVar != null) {
                            observableBoolean5 = zVar.v;
                        } else {
                            observableBoolean5 = null;
                        }
                        str = str5;
                        R(8, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i111112 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i111112;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i111113 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i111113;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str = str5;
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i111114 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i111114;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i111115 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i111115;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    str2 = str4;
                }
                j12 = j11 & 37953;
                charSequence = charSequence2;
                if (j12 != 0) {
                    if (zVar != null) {
                        observableField3 = zVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                    if (j12 != 0) {
                        if (zG) {
                            j11 |= 131072;
                        } else {
                            j11 |= 65536;
                        }
                    }
                    long j119 = j11;
                    z20 = zG;
                    j13 = j119;
                } else {
                    j13 = j11;
                    z20 = false;
                }
                j14 = j13;
                if ((j13 & 36992) == 0) {
                    str5 = null;
                } else {
                    if (zVar != null) {
                        observableField2 = zVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j14 & j4) != 0) {
                    if (zVar != null) {
                        observableBoolean5 = zVar.v;
                    } else {
                        observableBoolean5 = null;
                    }
                    str = str5;
                    R(8, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i111116 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i111116;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i111117 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i111117;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    str = str5;
                }
                if ((j14 & 37376) != 0) {
                    if (zVar != null) {
                        observableBoolean4 = zVar.z;
                    } else {
                        observableBoolean4 = null;
                    }
                    z = z21;
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i111118 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i111118;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z = z21;
                }
                if ((j14 & 37888) != 0) {
                    if (zVar != null) {
                        observableBoolean3 = zVar.A;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    z6 = !z22;
                } else {
                    z22 = false;
                    observableBoolean3 = null;
                    z6 = false;
                }
                if ((j14 & 38912) != 0) {
                    z7 = z22;
                    if (zVar != null) {
                        observableField = zVar.q;
                    } else {
                        observableField = null;
                    }
                    observableBoolean2 = observableBoolean3;
                    R(11, observableField);
                    if (observableField != null) {
                        int i111119 = iN;
                        textColor = (TextColor) observableField.e();
                        i4 = i111119;
                    }
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z7 = z22;
                    observableBoolean2 = observableBoolean3;
                }
                i4 = iN;
                textColor = null;
                z3 = z19;
                z4 = z20;
                j5 = j14;
            } else {
                textStyle = textStyle2;
            }
            if ((j11 & 36880) != 0) {
                if (zVar != null) {
                    observableField5 = zVar.s;
                } else {
                    observableField5 = null;
                }
                i3 = i11;
                R(4, observableField5);
                if (observableField5 != null) {
                }
                if ((j11 & 36896) != 0) {
                    if (zVar != null) {
                        observableField4 = zVar.o;
                    } else {
                        observableField4 = null;
                    }
                    str2 = str4;
                    R(5, observableField4);
                    if (observableField4 != null) {
                    }
                    j12 = j11 & 37953;
                    charSequence = charSequence2;
                    if (j12 != 0) {
                        if (zVar != null) {
                            observableField3 = zVar.p;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                        if (j12 != 0) {
                            if (zG) {
                                j11 |= 131072;
                            } else {
                                j11 |= 65536;
                            }
                        }
                        long j1110 = j11;
                        z20 = zG;
                        j13 = j1110;
                    } else {
                        j13 = j11;
                        z20 = false;
                    }
                    j14 = j13;
                    if ((j13 & 36992) == 0) {
                        str5 = null;
                    } else {
                        if (zVar != null) {
                            observableField2 = zVar.n;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j14 & j4) != 0) {
                        if (zVar != null) {
                            observableBoolean5 = zVar.v;
                        } else {
                            observableBoolean5 = null;
                        }
                        str = str5;
                        R(8, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j14 & 37376) != 0) {
                            if (zVar != null) {
                                observableBoolean4 = zVar.z;
                            } else {
                                observableBoolean4 = null;
                            }
                            z = z21;
                            R(9, observableBoolean4);
                            if (observableBoolean4 != null) {
                            }
                            if ((j14 & 37888) != 0) {
                                if (zVar != null) {
                                    observableBoolean3 = zVar.A;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                z6 = !z22;
                            } else {
                                z22 = false;
                                observableBoolean3 = null;
                                z6 = false;
                            }
                            if ((j14 & 38912) != 0) {
                                z7 = z22;
                                if (zVar != null) {
                                    observableField = zVar.q;
                                } else {
                                    observableField = null;
                                }
                                observableBoolean2 = observableBoolean3;
                                R(11, observableField);
                                if (observableField != null) {
                                    int i1111110 = iN;
                                    textColor = (TextColor) observableField.e();
                                    i4 = i1111110;
                                }
                                z3 = z19;
                                z4 = z20;
                                j5 = j14;
                            } else {
                                z7 = z22;
                                observableBoolean2 = observableBoolean3;
                            }
                            i4 = iN;
                            textColor = null;
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z = z21;
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1111111 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1111111;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        str = str5;
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1111112 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1111112;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i1111113 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i1111113;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    str2 = str4;
                }
                j12 = j11 & 37953;
                charSequence = charSequence2;
                if (j12 != 0) {
                    if (zVar != null) {
                        observableField3 = zVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                    if (j12 != 0) {
                        if (zG) {
                            j11 |= 131072;
                        } else {
                            j11 |= 65536;
                        }
                    }
                    long j1111 = j11;
                    z20 = zG;
                    j13 = j1111;
                } else {
                    j13 = j11;
                    z20 = false;
                }
                j14 = j13;
                if ((j13 & 36992) == 0) {
                    str5 = null;
                } else {
                    if (zVar != null) {
                        observableField2 = zVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j14 & j4) != 0) {
                    if (zVar != null) {
                        observableBoolean5 = zVar.v;
                    } else {
                        observableBoolean5 = null;
                    }
                    str = str5;
                    R(8, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1111114 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1111114;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i1111115 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i1111115;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    str = str5;
                }
                if ((j14 & 37376) != 0) {
                    if (zVar != null) {
                        observableBoolean4 = zVar.z;
                    } else {
                        observableBoolean4 = null;
                    }
                    z = z21;
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i1111116 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i1111116;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z = z21;
                }
                if ((j14 & 37888) != 0) {
                    if (zVar != null) {
                        observableBoolean3 = zVar.A;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    z6 = !z22;
                } else {
                    z22 = false;
                    observableBoolean3 = null;
                    z6 = false;
                }
                if ((j14 & 38912) != 0) {
                    z7 = z22;
                    if (zVar != null) {
                        observableField = zVar.q;
                    } else {
                        observableField = null;
                    }
                    observableBoolean2 = observableBoolean3;
                    R(11, observableField);
                    if (observableField != null) {
                        int i1111117 = iN;
                        textColor = (TextColor) observableField.e();
                        i4 = i1111117;
                    }
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z7 = z22;
                    observableBoolean2 = observableBoolean3;
                }
                i4 = iN;
                textColor = null;
                z3 = z19;
                z4 = z20;
                j5 = j14;
            } else {
                i3 = i11;
            }
            if ((j11 & 36896) != 0) {
                if (zVar != null) {
                    observableField4 = zVar.o;
                } else {
                    observableField4 = null;
                }
                str2 = str4;
                R(5, observableField4);
                if (observableField4 != null) {
                }
                j12 = j11 & 37953;
                charSequence = charSequence2;
                if (j12 != 0) {
                    if (zVar != null) {
                        observableField3 = zVar.p;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                    if (j12 != 0) {
                        if (zG) {
                            j11 |= 131072;
                        } else {
                            j11 |= 65536;
                        }
                    }
                    long j1112 = j11;
                    z20 = zG;
                    j13 = j1112;
                } else {
                    j13 = j11;
                    z20 = false;
                }
                j14 = j13;
                if ((j13 & 36992) == 0) {
                    str5 = null;
                } else {
                    if (zVar != null) {
                        observableField2 = zVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                }
                if ((j14 & j4) != 0) {
                    if (zVar != null) {
                        observableBoolean5 = zVar.v;
                    } else {
                        observableBoolean5 = null;
                    }
                    str = str5;
                    R(8, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j14 & 37376) != 0) {
                        if (zVar != null) {
                            observableBoolean4 = zVar.z;
                        } else {
                            observableBoolean4 = null;
                        }
                        z = z21;
                        R(9, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        if ((j14 & 37888) != 0) {
                            if (zVar != null) {
                                observableBoolean3 = zVar.A;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            z6 = !z22;
                        } else {
                            z22 = false;
                            observableBoolean3 = null;
                            z6 = false;
                        }
                        if ((j14 & 38912) != 0) {
                            z7 = z22;
                            if (zVar != null) {
                                observableField = zVar.q;
                            } else {
                                observableField = null;
                            }
                            observableBoolean2 = observableBoolean3;
                            R(11, observableField);
                            if (observableField != null) {
                                int i1111118 = iN;
                                textColor = (TextColor) observableField.e();
                                i4 = i1111118;
                            }
                            z3 = z19;
                            z4 = z20;
                            j5 = j14;
                        } else {
                            z7 = z22;
                            observableBoolean2 = observableBoolean3;
                        }
                        i4 = iN;
                        textColor = null;
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z = z21;
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i1111119 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i1111119;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    str = str5;
                }
                if ((j14 & 37376) != 0) {
                    if (zVar != null) {
                        observableBoolean4 = zVar.z;
                    } else {
                        observableBoolean4 = null;
                    }
                    z = z21;
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i11111110 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i11111110;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z = z21;
                }
                if ((j14 & 37888) != 0) {
                    if (zVar != null) {
                        observableBoolean3 = zVar.A;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    z6 = !z22;
                } else {
                    z22 = false;
                    observableBoolean3 = null;
                    z6 = false;
                }
                if ((j14 & 38912) != 0) {
                    z7 = z22;
                    if (zVar != null) {
                        observableField = zVar.q;
                    } else {
                        observableField = null;
                    }
                    observableBoolean2 = observableBoolean3;
                    R(11, observableField);
                    if (observableField != null) {
                        int i11111111 = iN;
                        textColor = (TextColor) observableField.e();
                        i4 = i11111111;
                    }
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z7 = z22;
                    observableBoolean2 = observableBoolean3;
                }
                i4 = iN;
                textColor = null;
                z3 = z19;
                z4 = z20;
                j5 = j14;
            } else {
                str2 = str4;
            }
            j12 = j11 & 37953;
            charSequence = charSequence2;
            if (j12 != 0) {
                if (zVar != null) {
                    observableField3 = zVar.p;
                } else {
                    observableField3 = null;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    bool = (Boolean) observableField3.e();
                } else {
                    bool = null;
                }
                zG = androidx.databinding.z.G(bool);
                if (j12 != 0) {
                    if (zG) {
                        j11 |= 131072;
                    } else {
                        j11 |= 65536;
                    }
                }
                long j1113 = j11;
                z20 = zG;
                j13 = j1113;
            } else {
                j13 = j11;
                z20 = false;
            }
            j14 = j13;
            if ((j13 & 36992) == 0) {
                str5 = null;
            } else {
                if (zVar != null) {
                    observableField2 = zVar.n;
                } else {
                    observableField2 = null;
                }
                R(7, observableField2);
                if (observableField2 != null) {
                    str5 = (String) observableField2.e();
                } else {
                    str5 = null;
                }
            }
            if ((j14 & j4) != 0) {
                if (zVar != null) {
                    observableBoolean5 = zVar.v;
                } else {
                    observableBoolean5 = null;
                }
                str = str5;
                R(8, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j14 & 37376) != 0) {
                    if (zVar != null) {
                        observableBoolean4 = zVar.z;
                    } else {
                        observableBoolean4 = null;
                    }
                    z = z21;
                    R(9, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    if ((j14 & 37888) != 0) {
                        if (zVar != null) {
                            observableBoolean3 = zVar.A;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        z6 = !z22;
                    } else {
                        z22 = false;
                        observableBoolean3 = null;
                        z6 = false;
                    }
                    if ((j14 & 38912) != 0) {
                        z7 = z22;
                        if (zVar != null) {
                            observableField = zVar.q;
                        } else {
                            observableField = null;
                        }
                        observableBoolean2 = observableBoolean3;
                        R(11, observableField);
                        if (observableField != null) {
                            int i11111112 = iN;
                            textColor = (TextColor) observableField.e();
                            i4 = i11111112;
                        }
                        z3 = z19;
                        z4 = z20;
                        j5 = j14;
                    } else {
                        z7 = z22;
                        observableBoolean2 = observableBoolean3;
                    }
                    i4 = iN;
                    textColor = null;
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z = z21;
                }
                if ((j14 & 37888) != 0) {
                    if (zVar != null) {
                        observableBoolean3 = zVar.A;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    z6 = !z22;
                } else {
                    z22 = false;
                    observableBoolean3 = null;
                    z6 = false;
                }
                if ((j14 & 38912) != 0) {
                    z7 = z22;
                    if (zVar != null) {
                        observableField = zVar.q;
                    } else {
                        observableField = null;
                    }
                    observableBoolean2 = observableBoolean3;
                    R(11, observableField);
                    if (observableField != null) {
                        int i11111113 = iN;
                        textColor = (TextColor) observableField.e();
                        i4 = i11111113;
                    }
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z7 = z22;
                    observableBoolean2 = observableBoolean3;
                }
                i4 = iN;
                textColor = null;
                z3 = z19;
                z4 = z20;
                j5 = j14;
            } else {
                str = str5;
            }
            if ((j14 & 37376) != 0) {
                if (zVar != null) {
                    observableBoolean4 = zVar.z;
                } else {
                    observableBoolean4 = null;
                }
                z = z21;
                R(9, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                if ((j14 & 37888) != 0) {
                    if (zVar != null) {
                        observableBoolean3 = zVar.A;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    z6 = !z22;
                } else {
                    z22 = false;
                    observableBoolean3 = null;
                    z6 = false;
                }
                if ((j14 & 38912) != 0) {
                    z7 = z22;
                    if (zVar != null) {
                        observableField = zVar.q;
                    } else {
                        observableField = null;
                    }
                    observableBoolean2 = observableBoolean3;
                    R(11, observableField);
                    if (observableField != null) {
                        int i11111114 = iN;
                        textColor = (TextColor) observableField.e();
                        i4 = i11111114;
                    }
                    z3 = z19;
                    z4 = z20;
                    j5 = j14;
                } else {
                    z7 = z22;
                    observableBoolean2 = observableBoolean3;
                }
                i4 = iN;
                textColor = null;
                z3 = z19;
                z4 = z20;
                j5 = j14;
            } else {
                z = z21;
            }
            if ((j14 & 37888) != 0) {
                if (zVar != null) {
                    observableBoolean3 = zVar.A;
                } else {
                    observableBoolean3 = null;
                }
                R(10, observableBoolean3);
                if (observableBoolean3 != null) {
                    z22 = observableBoolean3.b;
                } else {
                    z22 = false;
                }
                z6 = !z22;
            } else {
                z22 = false;
                observableBoolean3 = null;
                z6 = false;
            }
            if ((j14 & 38912) != 0) {
                z7 = z22;
                if (zVar != null) {
                    observableField = zVar.q;
                } else {
                    observableField = null;
                }
                observableBoolean2 = observableBoolean3;
                R(11, observableField);
                if (observableField != null) {
                    int i11111115 = iN;
                    textColor = (TextColor) observableField.e();
                    i4 = i11111115;
                }
                z3 = z19;
                z4 = z20;
                j5 = j14;
            } else {
                z7 = z22;
                observableBoolean2 = observableBoolean3;
            }
            i4 = iN;
            textColor = null;
            z3 = z19;
            z4 = z20;
            j5 = j14;
        } else {
            j3 = 37376;
            j4 = 37120;
            j5 = j2;
            z23 = z23;
            z24 = z24;
            i2 = 0;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            charSequence = null;
            str = null;
            y0Var = null;
            iIntValue = 0;
            textColor = null;
            textStyle = null;
            i3 = 0;
            z = false;
            iVar = null;
            iVar2 = null;
            y0Var2 = null;
            i4 = 0;
            observableBoolean = null;
            str2 = null;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            observableBoolean2 = null;
        }
        long j20 = j5 & 62464;
        if (j20 != 0 && j20 != 0) {
            j5 |= z23 ? 8388608L : 4194304L;
        }
        if ((j5 & 62469) == 0) {
            z8 = false;
        } else {
            if ((j5 & 54276) != 0) {
                j5 = z24 ? j5 | 33554432 : j5 | 16777216;
            }
            if ((j5 & 62464) != 0) {
                j5 |= z24 ? 8589934592L : 4294967296L;
            }
            long j21 = j5 & 54273;
            if (j21 != 0) {
                z8 = !z24;
                if (j21 != 0) {
                    j5 |= !z24 ? 2097152L : FileUtils.ONE_MB;
                }
            } else {
                z8 = false;
            }
        }
        TextStyle textStyle3 = textStyle;
        if ((j5 & 8617328640L) != 0) {
            if ((j5 & 2228224) != 0) {
                ObservableBoolean observableBoolean6 = zVar != null ? zVar.u : observableBoolean;
                textColor2 = textColor;
                R(0, observableBoolean6);
                if (observableBoolean6 != null) {
                    z2 = observableBoolean6.b;
                }
                if ((j5 & 36865) != 0) {
                    j5 = z2 ? j5 | 137438953472L : j5 | 68719476736L;
                }
                if ((j5 & 131072) != 0) {
                    z3 = !z2;
                }
            } else {
                textColor2 = textColor;
            }
            if ((j5 & 16777216) == 0) {
                z10 = false;
            } else {
                ObservableBoolean observableBoolean7 = zVar != null ? zVar.y : null;
                R(2, observableBoolean7);
                if (observableBoolean7 != null) {
                    z10 = observableBoolean7.b;
                } else {
                    z10 = false;
                }
            }
            if ((j5 & 8598323200L) != 0) {
                ObservableBoolean observableBoolean8 = zVar != null ? zVar.A : observableBoolean2;
                R(10, observableBoolean8);
                if (observableBoolean8 != null) {
                    z7 = observableBoolean8.b;
                }
                z6 = !z7;
                observableBoolean2 = observableBoolean8;
            }
            z9 = z3;
        } else {
            textColor2 = textColor;
            z9 = z3;
            z10 = false;
        }
        long j22 = j5 & 37953;
        if (j22 != 0) {
            z11 = z4 ? z9 : false;
            if (j22 != 0) {
                j5 |= z11 ? 34359738368L : 17179869184L;
            }
        } else {
            z11 = false;
        }
        long j23 = j5 & 54273;
        if (j23 != 0) {
            if (!z8) {
                z2 = false;
            }
            if (j23 != 0) {
                j5 |= z2 ? 2147483648L : FileUtils.ONE_GB;
            }
        } else {
            z2 = false;
        }
        if ((j5 & 62464) != 0) {
            boolean z26 = z23 ? z6 : false;
            z12 = z24 ? z6 : false;
            if ((j5 & 54272) != 0) {
                j5 |= z12 ? 536870912L : 268435456L;
            }
            if ((j5 & 54272) != 0) {
                z13 = z26;
                i5 = z12 ? 4 : 0;
            } else {
                z13 = z26;
                i5 = 0;
            }
        } else {
            i5 = 0;
            z12 = false;
            z13 = false;
        }
        long j24 = j5 & 54276;
        if (j24 != 0) {
            if (z24) {
                z10 = true;
            }
            z14 = !z10;
            if (j24 != 0) {
                j5 = !z10 ? j5 | 134217728 : j5 | 67108864;
            }
        } else {
            z14 = false;
        }
        if ((j5 & 35567697920L) != 0) {
            ObservableBoolean observableBoolean9 = zVar != null ? zVar.A : observableBoolean2;
            str3 = str;
            R(10, observableBoolean9);
            if (observableBoolean9 != null) {
                z7 = observableBoolean9.b;
            }
            if ((j5 & 134217728) != 0) {
                z15 = !z7;
            }
            j6 = j5 & 54276;
            if (j6 != 0) {
                if (z14) {
                    z18 = z15;
                } else {
                    z18 = false;
                }
                if (j6 != 0) {
                    if (z18) {
                        j10 = 2199023255552L;
                    } else {
                        j10 = FileUtils.ONE_TB;
                    }
                    j5 |= j10;
                }
                if (z18) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                i6 = i10;
            } else {
                i6 = 0;
            }
            j7 = j5 & 54273;
            if (j7 != 0) {
                if (z2) {
                    z17 = true;
                } else {
                    z17 = z7;
                }
                if (j7 != 0) {
                    if (z17) {
                        j9 = 549755813888L;
                    } else {
                        j9 = 274877906944L;
                    }
                    j5 |= j9;
                }
                if (z17) {
                    i9 = 0;
                } else {
                    i9 = 8;
                }
                i7 = i9;
            } else {
                i7 = 0;
            }
            j8 = j5 & 37953;
            if (j8 != 0) {
                if (!z11) {
                    z7 = false;
                }
                z16 = z7;
            } else {
                z16 = false;
            }
            if ((j5 & 54272) != 0) {
                kotlin.jvm.internal.m.d(this.w, i5);
            }
            if ((j5 & 36864) != 0) {
                AppCompatImageView appCompatImageView = this.w;
                Haptic haptic = Haptic.Weak;
                androidx.transition.h.S(appCompatImageView, haptic, iVar);
                MaterialCardView materialCardView = this.x;
                materialCardView.getClass();
                Context context = materialCardView.getContext();
                context.getClass();
                materialCardView.setRadius(kotlin.jvm.internal.m.T(context, i2));
                in.swiggy.android.swiggylynx.utils.f.M(this.x, iIntValue);
                this.x.setStrokeColor(i4);
                androidx.transition.h.S(this.x, haptic, y0Var2);
                androidx.transition.h.S(this.A, haptic, y0Var);
                androidx.transition.h.S(this.E, haptic, iVar2);
                androidx.transition.h.S(this.F, haptic, y0Var2);
                androidx.transition.h.S(this.H, haptic, iVar);
            }
            if ((j5 & 36872) != 0) {
                this.x.setCardBackgroundColor(i3);
            }
            if ((j5 & 37888) != 0) {
                com.facebook.appevents.c.z0(this.L, z15);
            }
            if ((j5 & 62464) != 0) {
                linearLayout = this.L;
                PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
                linearLayout.getClass();
                if (z13) {
                    linearLayout.clearAnimation();
                    if (!z12 && linearLayout.getVisibility() != 0) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_X, 0.1f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_Y, 0.1f, 1.0f);
                        objectAnimatorOfFloat.setDuration(160L);
                        objectAnimatorOfFloat2.setDuration(20L);
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth());
                        linearLayout.setPivotY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        objectAnimatorOfFloat.setStartDelay(20L);
                        objectAnimatorOfFloat.addListener(new in.swiggy.android.food.utils.c(linearLayout, 1));
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.start();
                    } else if (!z12 && linearLayout.getVisibility() == 0) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_X, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_Y, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        objectAnimatorOfFloat3.setDuration(160L);
                        objectAnimatorOfFloat4.setDuration(20L);
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth());
                        linearLayout.setPivotY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        objectAnimatorOfFloat4.setStartDelay(110L);
                        objectAnimatorOfFloat3.setStartDelay(20L);
                        objectAnimatorOfFloat3.addListener(new in.swiggy.android.food.utils.c(linearLayout, 2));
                        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                        animatorSet2.start();
                    }
                } else {
                    if (z12) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                    linearLayout.setVisibility(i8);
                }
            }
            if ((j5 & 36865) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.y, dimension);
                com.facebook.appevents.c.z0(this.C, z9);
            }
            if ((j5 & j4) != 0) {
                com.facebook.appevents.c.z0(this.z, z);
                com.facebook.appevents.c.z0(this.A, z);
            }
            if ((j5 & 32768) != 0) {
                DlsIcon dlsIcon = this.A;
                com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.A.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
                AppCompatImageView appCompatImageView2 = this.H;
                com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.android.menupage.k.action_go_to_search_content_description), this.H.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
            }
            if ((j5 & 36896) != 0) {
                com.bumptech.glide.d.y0(this.B, charSequence);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.B, z16);
            }
            if ((j5 & 36992) != 0) {
                String str6 = str3;
                com.bumptech.glide.d.y0(this.C, str6);
                com.bumptech.glide.d.y0(this.D, str6);
            }
            if ((j5 & 38912) != 0) {
                com.facebook.appevents.c.e0(this.C, textColor2);
            }
            if ((j5 & 36866) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.o(this.C, textStyle3);
            }
            if ((j5 & 54273) != 0) {
                kotlin.jvm.internal.m.d(this.D, i7);
            }
            if ((j5 & j3) != 0) {
                com.facebook.appevents.c.z0(this.E, z5);
            }
            if ((j5 & 54276) != 0) {
                kotlin.jvm.internal.m.d(this.F, i6);
            }
            if ((j5 & 36880) != 0) {
                com.bumptech.glide.d.y0(this.G, str2);
            }
        }
        str3 = str;
        z15 = z6;
        j6 = j5 & 54276;
        if (j6 != 0) {
            if (z14) {
                z18 = z15;
            } else {
                z18 = false;
            }
            if (j6 != 0) {
                if (z18) {
                    j10 = 2199023255552L;
                } else {
                    j10 = FileUtils.ONE_TB;
                }
                j5 |= j10;
            }
            if (z18) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            i6 = i10;
        } else {
            i6 = 0;
        }
        j7 = j5 & 54273;
        if (j7 != 0) {
            if (z2) {
                z17 = true;
            } else {
                z17 = z7;
            }
            if (j7 != 0) {
                if (z17) {
                    j9 = 549755813888L;
                } else {
                    j9 = 274877906944L;
                }
                j5 |= j9;
            }
            if (z17) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            i7 = i9;
        } else {
            i7 = 0;
        }
        j8 = j5 & 37953;
        if (j8 != 0) {
            if (!z11) {
                z7 = false;
            }
            z16 = z7;
        } else {
            z16 = false;
        }
        if ((j5 & 54272) != 0) {
            kotlin.jvm.internal.m.d(this.w, i5);
        }
        if ((j5 & 36864) != 0) {
            AppCompatImageView appCompatImageView3 = this.w;
            Haptic haptic2 = Haptic.Weak;
            androidx.transition.h.S(appCompatImageView3, haptic2, iVar);
            MaterialCardView materialCardView2 = this.x;
            materialCardView2.getClass();
            Context context2 = materialCardView2.getContext();
            context2.getClass();
            materialCardView2.setRadius(kotlin.jvm.internal.m.T(context2, i2));
            in.swiggy.android.swiggylynx.utils.f.M(this.x, iIntValue);
            this.x.setStrokeColor(i4);
            androidx.transition.h.S(this.x, haptic2, y0Var2);
            androidx.transition.h.S(this.A, haptic2, y0Var);
            androidx.transition.h.S(this.E, haptic2, iVar2);
            androidx.transition.h.S(this.F, haptic2, y0Var2);
            androidx.transition.h.S(this.H, haptic2, iVar);
        }
        if ((j5 & 36872) != 0) {
            this.x.setCardBackgroundColor(i3);
        }
        if ((j5 & 37888) != 0) {
            com.facebook.appevents.c.z0(this.L, z15);
        }
        if ((j5 & 62464) != 0) {
            linearLayout = this.L;
            PopupWindow popupWindow2 = in.swiggy.android.menu.adapter.h.f55660a;
            linearLayout.getClass();
            if (z13) {
                if (z12) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                linearLayout.setVisibility(i8);
            } else {
                linearLayout.clearAnimation();
                if (!z12) {
                    if (!z12) {
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_X, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_Y, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        objectAnimatorOfFloat5.setDuration(160L);
                        objectAnimatorOfFloat6.setDuration(20L);
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth());
                        linearLayout.setPivotY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        objectAnimatorOfFloat6.setStartDelay(110L);
                        objectAnimatorOfFloat5.setStartDelay(20L);
                        objectAnimatorOfFloat5.addListener(new in.swiggy.android.food.utils.c(linearLayout, 2));
                        animatorSet3.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                        animatorSet3.start();
                    }
                } else if (!z12) {
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_X, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.SCALE_Y, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat7.setDuration(160L);
                    objectAnimatorOfFloat8.setDuration(20L);
                    linearLayout.setPivotX(linearLayout.getMeasuredWidth());
                    linearLayout.setPivotY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat8.setStartDelay(110L);
                    objectAnimatorOfFloat7.setStartDelay(20L);
                    objectAnimatorOfFloat7.addListener(new in.swiggy.android.food.utils.c(linearLayout, 2));
                    animatorSet4.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8);
                    animatorSet4.start();
                }
            }
        }
        if ((j5 & 36865) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.y, dimension);
            com.facebook.appevents.c.z0(this.C, z9);
        }
        if ((j5 & j4) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j5 & 32768) != 0) {
            DlsIcon dlsIcon2 = this.A;
            com.facebook.appevents.c.W(dlsIcon2, dlsIcon2.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.A.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView4 = this.H;
            com.facebook.appevents.c.W(appCompatImageView4, appCompatImageView4.getResources().getString(in.swiggy.android.menupage.k.action_go_to_search_content_description), this.H.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
        }
        if ((j5 & 36896) != 0) {
            com.bumptech.glide.d.y0(this.B, charSequence);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.B, z16);
        }
        if ((j5 & 36992) != 0) {
            String str7 = str3;
            com.bumptech.glide.d.y0(this.C, str7);
            com.bumptech.glide.d.y0(this.D, str7);
        }
        if ((j5 & 38912) != 0) {
            com.facebook.appevents.c.e0(this.C, textColor2);
        }
        if ((j5 & 36866) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.o(this.C, textStyle3);
        }
        if ((j5 & 54273) != 0) {
            kotlin.jvm.internal.m.d(this.D, i7);
        }
        if ((j5 & j3) != 0) {
            com.facebook.appevents.c.z0(this.E, z5);
        }
        if ((j5 & 54276) != 0) {
            kotlin.jvm.internal.m.d(this.F, i6);
        }
        if ((j5 & 36880) != 0) {
            com.bumptech.glide.d.y0(this.G, str2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 32768L;
        }
        C();
    }
}
