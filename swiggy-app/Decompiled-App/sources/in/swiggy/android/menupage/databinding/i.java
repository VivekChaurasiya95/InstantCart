package in.swiggy.android.menupage.databinding;

import android.content.res.Resources;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends androidx.databinding.z {
    public static final SparseIntArray Q;
    public final DlsTextView A;
    public final DlsTextView B;
    public final AppCompatImageView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final ConstraintLayout G;
    public final MaterialCardView H;
    public final DlsTextView I;
    public final DlsTextView J;
    public final DlsTextView K;
    public final DlsTextView L;
    public in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a M;
    public h N;
    public h O;
    public long P;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final FullWidthButton y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.center_guide, 17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, null, Q);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[8];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[3];
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[16];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[13];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[14];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[15];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[5];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[4];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView8 = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView9 = (DlsTextView) objArrX[11];
        DlsTextView dlsTextView10 = (DlsTextView) objArrX[12];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = fullWidthButton;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = appCompatImageView3;
        this.D = dlsTextView4;
        this.E = dlsTextView5;
        this.F = dlsTextView6;
        this.G = constraintLayout2;
        this.H = materialCardView;
        this.I = dlsTextView7;
        this.J = dlsTextView8;
        this.K = dlsTextView9;
        this.L = dlsTextView10;
        this.P = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        fullWidthButton.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        constraintLayout2.setTag(null);
        materialCardView.setTag(null);
        dlsTextView7.setTag(null);
        dlsTextView8.setTag(null);
        dlsTextView9.setTag(null);
        dlsTextView10.setTag(null);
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
                    this.P |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4096;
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
        this.M = (in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a) obj;
        synchronized (this) {
            this.P |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x016a  */
    /* JADX WARN: Code duplicated, block: B:104:0x016f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0178  */
    /* JADX WARN: Code duplicated, block: B:108:0x017f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x018b  */
    /* JADX WARN: Code duplicated, block: B:114:0x018e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0196  */
    /* JADX WARN: Code duplicated, block: B:118:0x019d  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01df  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:150:0x0201  */
    /* JADX WARN: Code duplicated, block: B:154:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x020d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0212  */
    /* JADX WARN: Code duplicated, block: B:160:0x021c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0223  */
    /* JADX WARN: Code duplicated, block: B:165:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x022f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0232  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:170:0x023b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0259  */
    /* JADX WARN: Code duplicated, block: B:78:0x0123  */
    /* JADX WARN: Code duplicated, block: B:92:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x014e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    /* JADX WARN: Code duplicated, block: B:97:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x0160  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        h hVar;
        h hVar2;
        in.swiggy.android.dls.button.c cVar;
        String str;
        String str2;
        TextColor textColor;
        String str3;
        ObservableField observableField;
        TextStyle textStyle;
        String str4;
        SpannableString spannableString;
        float f2;
        float f3;
        boolean z;
        int i2;
        float dimension;
        boolean z2;
        long j8;
        String str5;
        String str6;
        TextStyle textStyle2;
        float f4;
        boolean z3;
        float f5;
        ObservableField observableField2;
        String str7;
        String str8;
        SpannableString spannableString2;
        long j9;
        String str9;
        String str10;
        String str11;
        TextColor textColor2;
        TextColor textColor3;
        String str12;
        String str13;
        in.swiggy.android.dls.button.c cVar2;
        in.swiggy.android.dls.button.c cVar3;
        String str14;
        ObservableInt observableInt;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableField observableField7;
        ObservableField observableField8;
        ObservableField observableField9;
        Resources resources;
        int i3;
        synchronized (this) {
            j2 = this.P;
            this.P = 0L;
        }
        in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a aVar = this.M;
        int i4 = 1;
        int i5 = 0;
        if ((32767 & j2) != 0) {
            if ((j2 & 24577) == 0) {
                textStyle2 = null;
            } else {
                ObservableField observableField10 = aVar != null ? aVar.w : null;
                R(0, observableField10);
                if (observableField10 != null) {
                    textStyle2 = (TextStyle) observableField10.e();
                } else {
                    textStyle2 = null;
                }
            }
            if ((j2 & 24576) == 0 || aVar == null) {
                j3 = 28672;
                hVar = null;
                hVar2 = null;
            } else {
                j3 = 28672;
                hVar = this.N;
                if (hVar == null) {
                    hVar = new h(i4);
                    this.N = hVar;
                }
                hVar.b = aVar;
                hVar2 = this.O;
                if (hVar2 == null) {
                    hVar2 = new h(i5);
                    this.O = hVar2;
                }
                hVar2.b = aVar;
            }
            long j10 = j2 & 24578;
            if (j10 != 0) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.p : null;
                R(1, observableBoolean);
                boolean z4 = observableBoolean != null ? observableBoolean.b : false;
                if (j10 != 0) {
                    j2 |= z4 ? 1376256L : 688128L;
                }
                j4 = 26624;
                float dimension2 = this.J.getResources().getDimension(z4 ? in.swiggy.android.commonsui.ui.g.dimension_40dp : in.swiggy.android.dls.h.spacing_large);
                DlsTextView dlsTextView = this.J;
                if (z4) {
                    resources = dlsTextView.getResources();
                    j5 = 25600;
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                } else {
                    j5 = 25600;
                    resources = dlsTextView.getResources();
                    i3 = in.swiggy.android.dls.h.spacing_x_large;
                }
                float dimension3 = resources.getDimension(i3);
                dimension = this.G.getResources().getDimension(z4 ? in.swiggy.android.commonsui.ui.g.dimen_20dp : in.swiggy.android.commonsui.ui.g.dimen_18dp);
                z2 = !z4;
                z3 = z4;
                f4 = dimension2;
                f5 = dimension3;
            } else {
                j4 = 26624;
                j5 = 25600;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z3 = false;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z2 = false;
                f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 24580) != 0) {
                observableField2 = aVar != null ? aVar.v : null;
                j6 = 25088;
                R(2, observableField2);
                if (observableField2 != null) {
                }
            } else {
                j6 = 25088;
                observableField2 = null;
            }
            if ((j2 & 24584) == 0) {
                str7 = null;
            } else {
                ObservableField observableField11 = aVar != null ? aVar.f56607l : null;
                R(3, observableField11);
                if (observableField11 != null) {
                    str7 = (String) observableField11.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 24592) != 0) {
                ObservableField observableField12 = aVar != null ? aVar.f56604i : null;
                j7 = 24832;
                R(4, observableField12);
                if (observableField12 != null) {
                    str8 = (String) observableField12.e();
                }
                if ((j2 & 24608) == 0) {
                    spannableString2 = null;
                } else {
                    if (aVar != null) {
                        observableField9 = aVar.f56603h;
                    } else {
                        observableField9 = null;
                    }
                    R(5, observableField9);
                    if (observableField9 != null) {
                        spannableString2 = (SpannableString) observableField9.e();
                    } else {
                        spannableString2 = null;
                    }
                }
                if ((j2 & 24640) != 0) {
                    if (aVar != null) {
                        observableField8 = aVar.f56606k;
                    } else {
                        observableField8 = null;
                    }
                    j9 = j2;
                    R(6, observableField8);
                    if (observableField8 != null) {
                        str9 = (String) observableField8.e();
                    }
                    if ((j9 & 24704) == 0) {
                        str10 = null;
                    } else {
                        if (aVar != null) {
                            observableField7 = aVar.q;
                        } else {
                            observableField7 = null;
                        }
                        R(7, observableField7);
                        if (observableField7 != null) {
                            str10 = (String) observableField7.e();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j9 & j7) != 0) {
                        if (aVar != null) {
                            observableField6 = aVar.r;
                        } else {
                            observableField6 = null;
                        }
                        str11 = str9;
                        R(8, observableField6);
                        if (observableField6 != null) {
                            textColor2 = (TextColor) observableField6.e();
                        }
                        if ((j9 & j6) != 0) {
                            if (aVar != null) {
                                observableField5 = aVar.f56608m;
                            } else {
                                observableField5 = null;
                            }
                            textColor3 = textColor2;
                            R(9, observableField5);
                            if (observableField5 != null) {
                                str12 = (String) observableField5.e();
                            }
                            if ((j9 & j5) != 0) {
                                if (aVar != null) {
                                    observableField4 = aVar.t;
                                } else {
                                    observableField4 = null;
                                }
                                str13 = str12;
                                R(10, observableField4);
                                if (observableField4 != null) {
                                    cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                                }
                                if ((j9 & j4) != 0) {
                                    if (aVar != null) {
                                        observableField3 = aVar.f56605j;
                                    } else {
                                        observableField3 = null;
                                    }
                                    cVar3 = cVar2;
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        str14 = (String) observableField3.e();
                                    }
                                    if ((j9 & j3) == 0) {
                                        ObservableField observableField13 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField13;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        f2 = f5;
                                        j8 = j9;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = 0;
                                    } else {
                                        if (aVar != null) {
                                            observableInt = aVar.s;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(12, observableInt);
                                        if (observableInt != null) {
                                            ObservableField observableField14 = observableField2;
                                            str = str14;
                                            str5 = str7;
                                            str2 = str11;
                                            observableField = observableField14;
                                            str3 = str10;
                                            spannableString = spannableString2;
                                            f3 = f4;
                                            textStyle = textStyle2;
                                            z = z3;
                                            str4 = str8;
                                            textColor = textColor3;
                                            str6 = str13;
                                            cVar = cVar3;
                                            i2 = observableInt.b;
                                            f2 = f5;
                                            j8 = j9;
                                        } else {
                                            ObservableField observableField15 = observableField2;
                                            str = str14;
                                            str5 = str7;
                                            str2 = str11;
                                            observableField = observableField15;
                                            str3 = str10;
                                            spannableString = spannableString2;
                                            f3 = f4;
                                            textStyle = textStyle2;
                                            z = z3;
                                            str4 = str8;
                                            f2 = f5;
                                            j8 = j9;
                                            textColor = textColor3;
                                            str6 = str13;
                                            cVar = cVar3;
                                            i2 = 0;
                                        }
                                    }
                                } else {
                                    cVar3 = cVar2;
                                }
                                str14 = null;
                                if ((j9 & j3) == 0) {
                                    ObservableField observableField16 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField16;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                } else {
                                    if (aVar != null) {
                                        observableInt = aVar.s;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(12, observableInt);
                                    if (observableInt != null) {
                                        ObservableField observableField17 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField17;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = observableInt.b;
                                        f2 = f5;
                                        j8 = j9;
                                    } else {
                                        ObservableField observableField18 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField18;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        f2 = f5;
                                        j8 = j9;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = 0;
                                    }
                                }
                            } else {
                                str13 = str12;
                            }
                            cVar2 = null;
                            if ((j9 & j4) != 0) {
                                if (aVar != null) {
                                    observableField3 = aVar.f56605j;
                                } else {
                                    observableField3 = null;
                                }
                                cVar3 = cVar2;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str14 = (String) observableField3.e();
                                }
                                if ((j9 & j3) == 0) {
                                    ObservableField observableField19 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField19;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                } else {
                                    if (aVar != null) {
                                        observableInt = aVar.s;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(12, observableInt);
                                    if (observableInt != null) {
                                        ObservableField observableField110 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField110;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = observableInt.b;
                                        f2 = f5;
                                        j8 = j9;
                                    } else {
                                        ObservableField observableField111 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField111;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        f2 = f5;
                                        j8 = j9;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = 0;
                                    }
                                }
                            } else {
                                cVar3 = cVar2;
                            }
                            str14 = null;
                            if ((j9 & j3) == 0) {
                                ObservableField observableField112 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField112;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField113 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField113;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField114 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField114;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            textColor3 = textColor2;
                        }
                        str12 = null;
                        if ((j9 & j5) != 0) {
                            if (aVar != null) {
                                observableField4 = aVar.t;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                                cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (aVar != null) {
                                    observableField3 = aVar.f56605j;
                                } else {
                                    observableField3 = null;
                                }
                                cVar3 = cVar2;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str14 = (String) observableField3.e();
                                }
                                if ((j9 & j3) == 0) {
                                    ObservableField observableField115 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField115;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                } else {
                                    if (aVar != null) {
                                        observableInt = aVar.s;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(12, observableInt);
                                    if (observableInt != null) {
                                        ObservableField observableField116 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField116;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = observableInt.b;
                                        f2 = f5;
                                        j8 = j9;
                                    } else {
                                        ObservableField observableField117 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField117;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        f2 = f5;
                                        j8 = j9;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = 0;
                                    }
                                }
                            } else {
                                cVar3 = cVar2;
                            }
                            str14 = null;
                            if ((j9 & j3) == 0) {
                                ObservableField observableField118 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField118;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField119 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField119;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField1110 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1110;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            str13 = str12;
                        }
                        cVar2 = null;
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField1111 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField1112 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1112;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField1113 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1113;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField1114 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1114;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField1115 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1115;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1116 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1116;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        str11 = str9;
                    }
                    textColor2 = null;
                    if ((j9 & j6) != 0) {
                        if (aVar != null) {
                            observableField5 = aVar.f56608m;
                        } else {
                            observableField5 = null;
                        }
                        textColor3 = textColor2;
                        R(9, observableField5);
                        if (observableField5 != null) {
                            str12 = (String) observableField5.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (aVar != null) {
                                observableField4 = aVar.t;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                                cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (aVar != null) {
                                    observableField3 = aVar.f56605j;
                                } else {
                                    observableField3 = null;
                                }
                                cVar3 = cVar2;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str14 = (String) observableField3.e();
                                }
                                if ((j9 & j3) == 0) {
                                    ObservableField observableField1117 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1117;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                } else {
                                    if (aVar != null) {
                                        observableInt = aVar.s;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(12, observableInt);
                                    if (observableInt != null) {
                                        ObservableField observableField1118 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField1118;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = observableInt.b;
                                        f2 = f5;
                                        j8 = j9;
                                    } else {
                                        ObservableField observableField1119 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField1119;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        f2 = f5;
                                        j8 = j9;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = 0;
                                    }
                                }
                            } else {
                                cVar3 = cVar2;
                            }
                            str14 = null;
                            if ((j9 & j3) == 0) {
                                ObservableField observableField11110 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11110;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField11111 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11111;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField11112 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11112;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            str13 = str12;
                        }
                        cVar2 = null;
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField11113 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11113;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField11114 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11114;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField11115 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11115;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11116 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11116;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField11117 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11117;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField11118 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11118;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        textColor3 = textColor2;
                    }
                    str12 = null;
                    if ((j9 & j5) != 0) {
                        if (aVar != null) {
                            observableField4 = aVar.t;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                            cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField11119 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11119;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField111110 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111110;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField111111 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111111;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField111112 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111112;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111113 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111113;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField111114 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111114;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        str13 = str12;
                    }
                    cVar2 = null;
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField111115 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111115;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111116 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111116;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField111117 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111117;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField111118 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111118;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField111119 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111119;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField1111110 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111110;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    j9 = j2;
                }
                str9 = null;
                if ((j9 & 24704) == 0) {
                    str10 = null;
                } else {
                    if (aVar != null) {
                        observableField7 = aVar.q;
                    } else {
                        observableField7 = null;
                    }
                    R(7, observableField7);
                    if (observableField7 != null) {
                        str10 = (String) observableField7.e();
                    } else {
                        str10 = null;
                    }
                }
                if ((j9 & j7) != 0) {
                    if (aVar != null) {
                        observableField6 = aVar.r;
                    } else {
                        observableField6 = null;
                    }
                    str11 = str9;
                    R(8, observableField6);
                    if (observableField6 != null) {
                        textColor2 = (TextColor) observableField6.e();
                    }
                    if ((j9 & j6) != 0) {
                        if (aVar != null) {
                            observableField5 = aVar.f56608m;
                        } else {
                            observableField5 = null;
                        }
                        textColor3 = textColor2;
                        R(9, observableField5);
                        if (observableField5 != null) {
                            str12 = (String) observableField5.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (aVar != null) {
                                observableField4 = aVar.t;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                                cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (aVar != null) {
                                    observableField3 = aVar.f56605j;
                                } else {
                                    observableField3 = null;
                                }
                                cVar3 = cVar2;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str14 = (String) observableField3.e();
                                }
                                if ((j9 & j3) == 0) {
                                    ObservableField observableField1111111 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111111;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                } else {
                                    if (aVar != null) {
                                        observableInt = aVar.s;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(12, observableInt);
                                    if (observableInt != null) {
                                        ObservableField observableField1111112 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField1111112;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = observableInt.b;
                                        f2 = f5;
                                        j8 = j9;
                                    } else {
                                        ObservableField observableField1111113 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField1111113;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        f2 = f5;
                                        j8 = j9;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = 0;
                                    }
                                }
                            } else {
                                cVar3 = cVar2;
                            }
                            str14 = null;
                            if ((j9 & j3) == 0) {
                                ObservableField observableField1111114 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111114;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField1111115 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111115;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField1111116 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111116;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            str13 = str12;
                        }
                        cVar2 = null;
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField1111117 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111117;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField1111118 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111118;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField1111119 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111119;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111110 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111110;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField11111111 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField11111112 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111112;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        textColor3 = textColor2;
                    }
                    str12 = null;
                    if ((j9 & j5) != 0) {
                        if (aVar != null) {
                            observableField4 = aVar.t;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                            cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField11111113 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111113;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField11111114 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11111114;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField11111115 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11111115;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111116 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111116;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField11111117 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111117;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField11111118 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111118;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        str13 = str12;
                    }
                    cVar2 = null;
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111119 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111119;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111111110 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111110;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField111111111 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField111111112 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111112;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField111111113 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111113;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField111111114 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111114;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    str11 = str9;
                }
                textColor2 = null;
                if ((j9 & j6) != 0) {
                    if (aVar != null) {
                        observableField5 = aVar.f56608m;
                    } else {
                        observableField5 = null;
                    }
                    textColor3 = textColor2;
                    R(9, observableField5);
                    if (observableField5 != null) {
                        str12 = (String) observableField5.e();
                    }
                    if ((j9 & j5) != 0) {
                        if (aVar != null) {
                            observableField4 = aVar.t;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                            cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField111111115 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111115;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField111111116 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111111116;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField111111117 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111111117;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField111111118 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111118;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111111119 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111119;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1111111110 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111110;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        str13 = str12;
                    }
                    cVar2 = null;
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField1111111111 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField1111111112 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111112;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1111111113 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111113;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField1111111114 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField1111111114;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField1111111115 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111115;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField1111111116 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111116;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    textColor3 = textColor2;
                }
                str12 = null;
                if ((j9 & j5) != 0) {
                    if (aVar != null) {
                        observableField4 = aVar.t;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                        cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField1111111117 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111117;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField1111111118 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111118;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1111111119 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111119;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField11111111110 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111110;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField11111111111 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField11111111112 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111112;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    str13 = str12;
                }
                cVar2 = null;
                if ((j9 & j4) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.f56605j;
                    } else {
                        observableField3 = null;
                    }
                    cVar3 = cVar2;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str14 = (String) observableField3.e();
                    }
                    if ((j9 & j3) == 0) {
                        ObservableField observableField11111111113 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111113;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField11111111114 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111114;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField11111111115 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111115;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    cVar3 = cVar2;
                }
                str14 = null;
                if ((j9 & j3) == 0) {
                    ObservableField observableField11111111116 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField11111111116;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    f2 = f5;
                    j8 = j9;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.s;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        ObservableField observableField11111111117 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111117;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = observableInt.b;
                        f2 = f5;
                        j8 = j9;
                    } else {
                        ObservableField observableField11111111118 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111118;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    }
                }
            } else {
                j7 = 24832;
            }
            str8 = null;
            if ((j2 & 24608) == 0) {
                spannableString2 = null;
            } else {
                if (aVar != null) {
                    observableField9 = aVar.f56603h;
                } else {
                    observableField9 = null;
                }
                R(5, observableField9);
                if (observableField9 != null) {
                    spannableString2 = (SpannableString) observableField9.e();
                } else {
                    spannableString2 = null;
                }
            }
            if ((j2 & 24640) != 0) {
                if (aVar != null) {
                    observableField8 = aVar.f56606k;
                } else {
                    observableField8 = null;
                }
                j9 = j2;
                R(6, observableField8);
                if (observableField8 != null) {
                    str9 = (String) observableField8.e();
                }
                if ((j9 & 24704) == 0) {
                    str10 = null;
                } else {
                    if (aVar != null) {
                        observableField7 = aVar.q;
                    } else {
                        observableField7 = null;
                    }
                    R(7, observableField7);
                    if (observableField7 != null) {
                        str10 = (String) observableField7.e();
                    } else {
                        str10 = null;
                    }
                }
                if ((j9 & j7) != 0) {
                    if (aVar != null) {
                        observableField6 = aVar.r;
                    } else {
                        observableField6 = null;
                    }
                    str11 = str9;
                    R(8, observableField6);
                    if (observableField6 != null) {
                        textColor2 = (TextColor) observableField6.e();
                    }
                    if ((j9 & j6) != 0) {
                        if (aVar != null) {
                            observableField5 = aVar.f56608m;
                        } else {
                            observableField5 = null;
                        }
                        textColor3 = textColor2;
                        R(9, observableField5);
                        if (observableField5 != null) {
                            str12 = (String) observableField5.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (aVar != null) {
                                observableField4 = aVar.t;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                                cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (aVar != null) {
                                    observableField3 = aVar.f56605j;
                                } else {
                                    observableField3 = null;
                                }
                                cVar3 = cVar2;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    str14 = (String) observableField3.e();
                                }
                                if ((j9 & j3) == 0) {
                                    ObservableField observableField11111111119 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11111111119;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                } else {
                                    if (aVar != null) {
                                        observableInt = aVar.s;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(12, observableInt);
                                    if (observableInt != null) {
                                        ObservableField observableField111111111110 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField111111111110;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = observableInt.b;
                                        f2 = f5;
                                        j8 = j9;
                                    } else {
                                        ObservableField observableField111111111111 = observableField2;
                                        str = str14;
                                        str5 = str7;
                                        str2 = str11;
                                        observableField = observableField111111111111;
                                        str3 = str10;
                                        spannableString = spannableString2;
                                        f3 = f4;
                                        textStyle = textStyle2;
                                        z = z3;
                                        str4 = str8;
                                        f2 = f5;
                                        j8 = j9;
                                        textColor = textColor3;
                                        str6 = str13;
                                        cVar = cVar3;
                                        i2 = 0;
                                    }
                                }
                            } else {
                                cVar3 = cVar2;
                            }
                            str14 = null;
                            if ((j9 & j3) == 0) {
                                ObservableField observableField111111111112 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111112;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField111111111113 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111111111113;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField111111111114 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111111111114;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            str13 = str12;
                        }
                        cVar2 = null;
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField111111111115 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111115;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField111111111116 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111111111116;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField111111111117 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField111111111117;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField111111111118 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111118;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111111111119 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111119;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1111111111110 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111110;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        textColor3 = textColor2;
                    }
                    str12 = null;
                    if ((j9 & j5) != 0) {
                        if (aVar != null) {
                            observableField4 = aVar.t;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                            cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField1111111111111 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111111;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField1111111111112 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111111111112;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField1111111111113 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111111111113;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField1111111111114 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111114;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField1111111111115 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111115;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1111111111116 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111116;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        str13 = str12;
                    }
                    cVar2 = null;
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField1111111111117 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111117;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField1111111111118 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111118;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1111111111119 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111119;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField11111111111110 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111111110;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField11111111111111 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField11111111111112 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111112;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    str11 = str9;
                }
                textColor2 = null;
                if ((j9 & j6) != 0) {
                    if (aVar != null) {
                        observableField5 = aVar.f56608m;
                    } else {
                        observableField5 = null;
                    }
                    textColor3 = textColor2;
                    R(9, observableField5);
                    if (observableField5 != null) {
                        str12 = (String) observableField5.e();
                    }
                    if ((j9 & j5) != 0) {
                        if (aVar != null) {
                            observableField4 = aVar.t;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                            cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField11111111111113 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111111113;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField11111111111114 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11111111111114;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField11111111111115 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField11111111111115;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111111111116 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111116;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField11111111111117 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111111117;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField11111111111118 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111111118;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        str13 = str12;
                    }
                    cVar2 = null;
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111111111119 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111119;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111111111111110 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111111110;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField111111111111111 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111111111;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField111111111111112 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111111111112;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField111111111111113 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111113;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField111111111111114 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111114;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    textColor3 = textColor2;
                }
                str12 = null;
                if ((j9 & j5) != 0) {
                    if (aVar != null) {
                        observableField4 = aVar.t;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                        cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField111111111111115 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111115;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111111111111116 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111111116;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField111111111111117 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111111117;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField111111111111118 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111111111118;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField111111111111119 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111119;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField1111111111111110 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111110;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    str13 = str12;
                }
                cVar2 = null;
                if ((j9 & j4) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.f56605j;
                    } else {
                        observableField3 = null;
                    }
                    cVar3 = cVar2;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str14 = (String) observableField3.e();
                    }
                    if ((j9 & j3) == 0) {
                        ObservableField observableField1111111111111111 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField1111111111111111;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField1111111111111112 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111112;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField1111111111111113 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111113;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    cVar3 = cVar2;
                }
                str14 = null;
                if ((j9 & j3) == 0) {
                    ObservableField observableField1111111111111114 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField1111111111111114;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    f2 = f5;
                    j8 = j9;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.s;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        ObservableField observableField1111111111111115 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField1111111111111115;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = observableInt.b;
                        f2 = f5;
                        j8 = j9;
                    } else {
                        ObservableField observableField1111111111111116 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField1111111111111116;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    }
                }
            } else {
                j9 = j2;
            }
            str9 = null;
            if ((j9 & 24704) == 0) {
                str10 = null;
            } else {
                if (aVar != null) {
                    observableField7 = aVar.q;
                } else {
                    observableField7 = null;
                }
                R(7, observableField7);
                if (observableField7 != null) {
                    str10 = (String) observableField7.e();
                } else {
                    str10 = null;
                }
            }
            if ((j9 & j7) != 0) {
                if (aVar != null) {
                    observableField6 = aVar.r;
                } else {
                    observableField6 = null;
                }
                str11 = str9;
                R(8, observableField6);
                if (observableField6 != null) {
                    textColor2 = (TextColor) observableField6.e();
                }
                if ((j9 & j6) != 0) {
                    if (aVar != null) {
                        observableField5 = aVar.f56608m;
                    } else {
                        observableField5 = null;
                    }
                    textColor3 = textColor2;
                    R(9, observableField5);
                    if (observableField5 != null) {
                        str12 = (String) observableField5.e();
                    }
                    if ((j9 & j5) != 0) {
                        if (aVar != null) {
                            observableField4 = aVar.t;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                            cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (aVar != null) {
                                observableField3 = aVar.f56605j;
                            } else {
                                observableField3 = null;
                            }
                            cVar3 = cVar2;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                str14 = (String) observableField3.e();
                            }
                            if ((j9 & j3) == 0) {
                                ObservableField observableField1111111111111117 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111111117;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            } else {
                                if (aVar != null) {
                                    observableInt = aVar.s;
                                } else {
                                    observableInt = null;
                                }
                                R(12, observableInt);
                                if (observableInt != null) {
                                    ObservableField observableField1111111111111118 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111111111111118;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = observableInt.b;
                                    f2 = f5;
                                    j8 = j9;
                                } else {
                                    ObservableField observableField1111111111111119 = observableField2;
                                    str = str14;
                                    str5 = str7;
                                    str2 = str11;
                                    observableField = observableField1111111111111119;
                                    str3 = str10;
                                    spannableString = spannableString2;
                                    f3 = f4;
                                    textStyle = textStyle2;
                                    z = z3;
                                    str4 = str8;
                                    f2 = f5;
                                    j8 = j9;
                                    textColor = textColor3;
                                    str6 = str13;
                                    cVar = cVar3;
                                    i2 = 0;
                                }
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        str14 = null;
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111111111111110 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111110;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField11111111111111111 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111111111111;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField11111111111111112 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111111111112;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        str13 = str12;
                    }
                    cVar2 = null;
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111111111111113 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111113;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField11111111111111114 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111111111114;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField11111111111111115 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField11111111111111115;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField11111111111111116 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111111111116;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField11111111111111117 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111117;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField11111111111111118 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111118;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    textColor3 = textColor2;
                }
                str12 = null;
                if ((j9 & j5) != 0) {
                    if (aVar != null) {
                        observableField4 = aVar.t;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                        cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField11111111111111119 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111119;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField111111111111111110 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111111111110;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField111111111111111111 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField111111111111111111;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField111111111111111112 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111111111111112;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField111111111111111113 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111111113;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField111111111111111114 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111111114;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    str13 = str12;
                }
                cVar2 = null;
                if ((j9 & j4) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.f56605j;
                    } else {
                        observableField3 = null;
                    }
                    cVar3 = cVar2;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str14 = (String) observableField3.e();
                    }
                    if ((j9 & j3) == 0) {
                        ObservableField observableField111111111111111115 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111111111111115;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField111111111111111116 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111111116;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField111111111111111117 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField111111111111111117;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    cVar3 = cVar2;
                }
                str14 = null;
                if ((j9 & j3) == 0) {
                    ObservableField observableField111111111111111118 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField111111111111111118;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    f2 = f5;
                    j8 = j9;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.s;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        ObservableField observableField111111111111111119 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111111111111119;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = observableInt.b;
                        f2 = f5;
                        j8 = j9;
                    } else {
                        ObservableField observableField1111111111111111110 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField1111111111111111110;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    }
                }
            } else {
                str11 = str9;
            }
            textColor2 = null;
            if ((j9 & j6) != 0) {
                if (aVar != null) {
                    observableField5 = aVar.f56608m;
                } else {
                    observableField5 = null;
                }
                textColor3 = textColor2;
                R(9, observableField5);
                if (observableField5 != null) {
                    str12 = (String) observableField5.e();
                }
                if ((j9 & j5) != 0) {
                    if (aVar != null) {
                        observableField4 = aVar.t;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                        cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (aVar != null) {
                            observableField3 = aVar.f56605j;
                        } else {
                            observableField3 = null;
                        }
                        cVar3 = cVar2;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            str14 = (String) observableField3.e();
                        }
                        if ((j9 & j3) == 0) {
                            ObservableField observableField1111111111111111111 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111111111;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.s;
                            } else {
                                observableInt = null;
                            }
                            R(12, observableInt);
                            if (observableInt != null) {
                                ObservableField observableField1111111111111111112 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111111111112;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = observableInt.b;
                                f2 = f5;
                                j8 = j9;
                            } else {
                                ObservableField observableField1111111111111111113 = observableField2;
                                str = str14;
                                str5 = str7;
                                str2 = str11;
                                observableField = observableField1111111111111111113;
                                str3 = str10;
                                spannableString = spannableString2;
                                f3 = f4;
                                textStyle = textStyle2;
                                z = z3;
                                str4 = str8;
                                f2 = f5;
                                j8 = j9;
                                textColor = textColor3;
                                str6 = str13;
                                cVar = cVar3;
                                i2 = 0;
                            }
                        }
                    } else {
                        cVar3 = cVar2;
                    }
                    str14 = null;
                    if ((j9 & j3) == 0) {
                        ObservableField observableField1111111111111111114 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField1111111111111111114;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField1111111111111111115 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111111115;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField1111111111111111116 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111111116;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    str13 = str12;
                }
                cVar2 = null;
                if ((j9 & j4) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.f56605j;
                    } else {
                        observableField3 = null;
                    }
                    cVar3 = cVar2;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str14 = (String) observableField3.e();
                    }
                    if ((j9 & j3) == 0) {
                        ObservableField observableField1111111111111111117 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField1111111111111111117;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField1111111111111111118 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111111118;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField1111111111111111119 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField1111111111111111119;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    cVar3 = cVar2;
                }
                str14 = null;
                if ((j9 & j3) == 0) {
                    ObservableField observableField11111111111111111110 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField11111111111111111110;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    f2 = f5;
                    j8 = j9;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.s;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        ObservableField observableField11111111111111111111 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111111111111111;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = observableInt.b;
                        f2 = f5;
                        j8 = j9;
                    } else {
                        ObservableField observableField11111111111111111112 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111111111111112;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    }
                }
            } else {
                textColor3 = textColor2;
            }
            str12 = null;
            if ((j9 & j5) != 0) {
                if (aVar != null) {
                    observableField4 = aVar.t;
                } else {
                    observableField4 = null;
                }
                str13 = str12;
                R(10, observableField4);
                if (observableField4 != null) {
                    cVar2 = (in.swiggy.android.dls.button.c) observableField4.e();
                }
                if ((j9 & j4) != 0) {
                    if (aVar != null) {
                        observableField3 = aVar.f56605j;
                    } else {
                        observableField3 = null;
                    }
                    cVar3 = cVar2;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        str14 = (String) observableField3.e();
                    }
                    if ((j9 & j3) == 0) {
                        ObservableField observableField11111111111111111113 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111111111111113;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.s;
                        } else {
                            observableInt = null;
                        }
                        R(12, observableInt);
                        if (observableInt != null) {
                            ObservableField observableField11111111111111111114 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111111114;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = observableInt.b;
                            f2 = f5;
                            j8 = j9;
                        } else {
                            ObservableField observableField11111111111111111115 = observableField2;
                            str = str14;
                            str5 = str7;
                            str2 = str11;
                            observableField = observableField11111111111111111115;
                            str3 = str10;
                            spannableString = spannableString2;
                            f3 = f4;
                            textStyle = textStyle2;
                            z = z3;
                            str4 = str8;
                            f2 = f5;
                            j8 = j9;
                            textColor = textColor3;
                            str6 = str13;
                            cVar = cVar3;
                            i2 = 0;
                        }
                    }
                } else {
                    cVar3 = cVar2;
                }
                str14 = null;
                if ((j9 & j3) == 0) {
                    ObservableField observableField11111111111111111116 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField11111111111111111116;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    f2 = f5;
                    j8 = j9;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.s;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        ObservableField observableField11111111111111111117 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111111111111117;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = observableInt.b;
                        f2 = f5;
                        j8 = j9;
                    } else {
                        ObservableField observableField11111111111111111118 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField11111111111111111118;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    }
                }
            } else {
                str13 = str12;
            }
            cVar2 = null;
            if ((j9 & j4) != 0) {
                if (aVar != null) {
                    observableField3 = aVar.f56605j;
                } else {
                    observableField3 = null;
                }
                cVar3 = cVar2;
                R(11, observableField3);
                if (observableField3 != null) {
                    str14 = (String) observableField3.e();
                }
                if ((j9 & j3) == 0) {
                    ObservableField observableField11111111111111111119 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField11111111111111111119;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    f2 = f5;
                    j8 = j9;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.s;
                    } else {
                        observableInt = null;
                    }
                    R(12, observableInt);
                    if (observableInt != null) {
                        ObservableField observableField111111111111111111110 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111111111111111110;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = observableInt.b;
                        f2 = f5;
                        j8 = j9;
                    } else {
                        ObservableField observableField111111111111111111111 = observableField2;
                        str = str14;
                        str5 = str7;
                        str2 = str11;
                        observableField = observableField111111111111111111111;
                        str3 = str10;
                        spannableString = spannableString2;
                        f3 = f4;
                        textStyle = textStyle2;
                        z = z3;
                        str4 = str8;
                        f2 = f5;
                        j8 = j9;
                        textColor = textColor3;
                        str6 = str13;
                        cVar = cVar3;
                        i2 = 0;
                    }
                }
            } else {
                cVar3 = cVar2;
            }
            str14 = null;
            if ((j9 & j3) == 0) {
                ObservableField observableField111111111111111111112 = observableField2;
                str = str14;
                str5 = str7;
                str2 = str11;
                observableField = observableField111111111111111111112;
                str3 = str10;
                spannableString = spannableString2;
                f3 = f4;
                textStyle = textStyle2;
                z = z3;
                str4 = str8;
                f2 = f5;
                j8 = j9;
                textColor = textColor3;
                str6 = str13;
                cVar = cVar3;
                i2 = 0;
            } else {
                if (aVar != null) {
                    observableInt = aVar.s;
                } else {
                    observableInt = null;
                }
                R(12, observableInt);
                if (observableInt != null) {
                    ObservableField observableField111111111111111111113 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField111111111111111111113;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = observableInt.b;
                    f2 = f5;
                    j8 = j9;
                } else {
                    ObservableField observableField111111111111111111114 = observableField2;
                    str = str14;
                    str5 = str7;
                    str2 = str11;
                    observableField = observableField111111111111111111114;
                    str3 = str10;
                    spannableString = spannableString2;
                    f3 = f4;
                    textStyle = textStyle2;
                    z = z3;
                    str4 = str8;
                    f2 = f5;
                    j8 = j9;
                    textColor = textColor3;
                    str6 = str13;
                    cVar = cVar3;
                    i2 = 0;
                }
            }
        } else {
            j3 = 28672;
            j4 = 26624;
            j5 = 25600;
            j6 = 25088;
            j7 = 24832;
            hVar = null;
            hVar2 = null;
            cVar = null;
            str = null;
            str2 = null;
            textColor = null;
            str3 = null;
            observableField = null;
            textStyle = null;
            str4 = null;
            spannableString = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            i2 = 0;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z2 = false;
            j8 = j2;
            str5 = null;
            str6 = null;
        }
        if ((j8 & 24578) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.z0(this.A, z);
            com.facebook.appevents.c.z0(this.C, z);
            com.facebook.appevents.c.z0(this.D, z);
            com.facebook.appevents.c.z0(this.E, z);
            com.facebook.appevents.c.z0(this.F, z);
            in.swiggy.android.network.interceptors.v.F(this.G, dimension);
            in.swiggy.android.network.interceptors.v.A(this.G, dimension);
            com.facebook.appevents.c.z0(this.I, z2);
            in.swiggy.android.network.interceptors.v.B(this.J, f2);
            kotlin.jvm.internal.m.j0(this.J, f3);
            com.facebook.appevents.c.z0(this.K, z2);
            com.facebook.appevents.c.z0(this.L, z2);
        }
        if ((j8 & 24576) != 0) {
            com.facebook.appevents.c.o0(this.x, hVar2);
            com.facebook.appevents.c.o0(this.y, hVar);
        }
        if ((j8 & j5) != 0) {
            this.y.setDataModel(cVar);
        }
        if ((j8 & j4) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j8 & 24640) != 0) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j8 & j3) != 0) {
            kotlin.jvm.internal.m.i0(this.B, i2);
        }
        if ((j8 & j7) != 0) {
            DlsTextView dlsTextView2 = this.B;
            if (textColor != null && dlsTextView2 != null) {
                dlsTextView2.setTextColor(textColor);
            }
        }
        if ((j8 & 24704) != 0) {
            com.bumptech.glide.d.y0(this.B, str3);
        }
        if ((j8 & 24584) != 0) {
            com.bumptech.glide.d.y0(this.D, str5);
            com.bumptech.glide.d.y0(this.K, str5);
        }
        if ((j8 & j6) != 0) {
            String str15 = str6;
            com.bumptech.glide.d.y0(this.E, str15);
            com.bumptech.glide.d.y0(this.L, str15);
        }
        if ((j8 & 24580) != 0) {
            MaterialCardView materialCardView = this.H;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            materialCardView.getClass();
            observableField.getClass();
            androidx.core.view.x0.o(materialCardView, new in.swiggy.android.commonsui.bindingadapters.m(observableField, 1));
        }
        if ((j8 & 24592) != 0) {
            com.bumptech.glide.d.y0(this.I, str4);
        }
        if ((j8 & 24577) != 0) {
            DlsTextView dlsTextView3 = this.J;
            dlsTextView3.getClass();
            textStyle.getClass();
            dlsTextView3.setTextStyle(textStyle);
        }
        if ((j8 & 24608) != 0) {
            com.bumptech.glide.d.y0(this.J, spannableString);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.P = 16384L;
        }
        C();
    }
}
