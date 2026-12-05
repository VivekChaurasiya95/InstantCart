package in.swiggy.android.mxn.databinding;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 extends androidx.databinding.z {
    public final DlsTextView A;
    public final DlsTextView B;
    public final TextSwitcher C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final View G;
    public in.swiggy.android.mxn.feature.habitforming.m H;
    public final ConstraintLayout I;
    public c1 J;
    public long K;
    public final DlsTextView w;
    public final DlsIcon x;
    public final ImageView y;
    public final TextSwitcher z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(androidx.databinding.g gVar, View view) {
        super(14, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        DlsIcon dlsIcon = (DlsIcon) objArrX[11];
        ImageView imageView = (ImageView) objArrX[1];
        TextSwitcher textSwitcher = (TextSwitcher) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        TextSwitcher textSwitcher2 = (TextSwitcher) objArrX[2];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[5];
        View view2 = (View) objArrX[9];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = imageView;
        this.z = textSwitcher;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = textSwitcher2;
        this.D = dlsTextView4;
        this.E = dlsTextView5;
        this.F = dlsTextView6;
        this.G = view2;
        this.K = -1L;
        dlsTextView.setTag(null);
        dlsIcon.setTag(null);
        imageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        textSwitcher.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        textSwitcher2.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        view2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.feature.habitforming.m) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.habitforming.m mVar) {
        this.H = mVar;
        synchronized (this) {
            this.K |= 16384;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0183  */
    /* JADX WARN: Code duplicated, block: B:104:0x018a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0193 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0195  */
    /* JADX WARN: Code duplicated, block: B:110:0x0198  */
    /* JADX WARN: Code duplicated, block: B:113:0x019f  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:148:0x0202  */
    /* JADX WARN: Code duplicated, block: B:151:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x020d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0212  */
    /* JADX WARN: Code duplicated, block: B:157:0x021b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0222  */
    /* JADX WARN: Code duplicated, block: B:160:0x0228  */
    /* JADX WARN: Code duplicated, block: B:163:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0233  */
    /* JADX WARN: Code duplicated, block: B:166:0x0238  */
    /* JADX WARN: Code duplicated, block: B:169:0x0241  */
    /* JADX WARN: Code duplicated, block: B:170:0x0244  */
    /* JADX WARN: Code duplicated, block: B:174:0x024d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x024f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0254  */
    /* JADX WARN: Code duplicated, block: B:180:0x025d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0280  */
    /* JADX WARN: Code duplicated, block: B:222:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0117  */
    /* JADX WARN: Code duplicated, block: B:74:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x012d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0142  */
    /* JADX WARN: Code duplicated, block: B:81:0x0145  */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x015c  */
    /* JADX WARN: Code duplicated, block: B:90:0x015f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0166  */
    /* JADX WARN: Code duplicated, block: B:94:0x016d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0176  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        String str;
        TextColor textColor;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        c1 c1Var;
        String str2;
        float f2;
        float f3;
        boolean z;
        boolean z2;
        in.swiggy.android.mxn.bindingadapters.x xVar;
        String str3;
        float dimension;
        boolean z3;
        boolean z4;
        String str4;
        int i2;
        String str5;
        int i3;
        TextStyleV2 textStyleV4;
        androidx.constraintlayout.widget.e eVar;
        TextColor textColor2;
        String str6;
        int i4;
        TextStyleV2 textStyleV5;
        String str7;
        long j8;
        float f4;
        c1 c1Var2;
        in.swiggy.android.mxn.bindingadapters.x xVar2;
        float dimension2;
        String str8;
        String str9;
        String str10;
        boolean z5;
        String str11;
        TextStyleV2 textStyleV6;
        TextStyleV2 textStyleV7;
        int i5;
        int iF;
        boolean zG;
        boolean z6;
        boolean z7;
        boolean z8;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        Boolean bool;
        ObservableField observableField3;
        Integer num;
        ObservableInt observableInt;
        ObservableField observableField4;
        ObservableBoolean observableBoolean2;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableField observableField7;
        boolean z9;
        int i6;
        ConstraintLayout constraintLayout;
        Resources resources;
        int i7;
        TextSwitcher textSwitcher;
        Resources resources2;
        int i8;
        long j9;
        long j10;
        ObservableField observableField8;
        ObservableField observableField9;
        ObservableField observableField10;
        ObservableField observableField11;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.mxn.feature.habitforming.m mVar = this.H;
        if ((65535 & j2) != 0) {
            if ((j2 & 49169) != 0) {
                if (mVar != null) {
                    observableField10 = mVar.t;
                    observableField11 = mVar.s;
                } else {
                    observableField10 = null;
                    observableField11 = null;
                }
                R(0, observableField10);
                R(4, observableField11);
                textColor2 = observableField10 != null ? (TextColor) observableField10.e() : null;
                str6 = observableField11 != null ? (String) observableField11.e() : null;
                i4 = 1;
                j3 = 53248;
                if ((j2 & 49154) == 0) {
                    textStyleV5 = null;
                } else {
                    if (mVar != null) {
                        observableField9 = mVar.n;
                    } else {
                        observableField9 = null;
                    }
                    R(1, observableField9);
                    if (observableField9 != null) {
                        textStyleV5 = (TextStyleV2) observableField9.e();
                    } else {
                        textStyleV5 = null;
                    }
                }
                if ((j2 & 49156) != 0) {
                    if (mVar != null) {
                        observableField8 = mVar.u;
                    } else {
                        observableField8 = null;
                    }
                    j4 = 51200;
                    R(2, observableField8);
                    str7 = observableField8 != null ? (String) observableField8.e() : null;
                    j8 = j2 & 49152;
                    if (j8 != 0) {
                        if (mVar != null) {
                            c1Var2 = this.J;
                            if (c1Var2 == null) {
                                c1Var2 = new c1(i4);
                                this.J = c1Var2;
                            }
                            c1Var2.b = mVar;
                            z9 = mVar.f58911f;
                            j5 = 50176;
                            xVar2 = mVar.y;
                        } else {
                            j5 = 50176;
                            z9 = false;
                            c1Var2 = null;
                            xVar2 = null;
                        }
                        if (j8 != 0) {
                            if (z9) {
                                j10 = 2228224;
                            } else {
                                j10 = 1114112;
                            }
                            j2 |= j10;
                        }
                        Resources resources3 = this.I.getResources();
                        if (z9) {
                            i6 = in.swiggy.android.dls.h.spacing_small;
                        } else {
                            i6 = in.swiggy.android.commonsui.ui.g.dimen_14dp;
                        }
                        float dimension3 = resources3.getDimension(i6);
                        constraintLayout = this.I;
                        if (z9) {
                            resources = constraintLayout.getResources();
                            j6 = 49664;
                            i7 = in.swiggy.android.dls.h.spacing_x_small;
                        } else {
                            j6 = 49664;
                            resources = constraintLayout.getResources();
                            i7 = in.swiggy.android.dls.h.spacing_medium;
                        }
                        dimension = resources.getDimension(i7);
                        z3 = !z9;
                        if ((j2 & 49152) != 0) {
                            if (z9) {
                                j9 = 262144;
                            } else {
                                j9 = 524288;
                            }
                            j2 |= j9;
                        }
                        textSwitcher = this.z;
                        if (z9) {
                            resources2 = textSwitcher.getResources();
                            i8 = in.swiggy.android.dls.h.spacing_xxx_small;
                        } else {
                            resources2 = textSwitcher.getResources();
                            i8 = in.swiggy.android.dls.h.spacing_xx_small;
                        }
                        dimension2 = resources2.getDimension(i8);
                        f4 = dimension3;
                    } else {
                        j5 = 50176;
                        j6 = 49664;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        c1Var2 = null;
                        xVar2 = null;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z3 = false;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j2 & 49160) == 0) {
                        str8 = null;
                    } else {
                        if (mVar != null) {
                            observableField7 = mVar.r;
                        } else {
                            observableField7 = null;
                        }
                        R(3, observableField7);
                        if (observableField7 != null) {
                            str8 = (String) observableField7.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j2 & 49184) == 0) {
                        str9 = null;
                    } else {
                        if (mVar != null) {
                            observableField6 = mVar.x;
                        } else {
                            observableField6 = null;
                        }
                        R(5, observableField6);
                        if (observableField6 != null) {
                            str9 = (String) observableField6.e();
                        } else {
                            str9 = null;
                        }
                    }
                    if ((j2 & 49216) != 0) {
                        if (mVar != null) {
                            observableField5 = mVar.f58915j;
                        } else {
                            observableField5 = null;
                        }
                        j7 = j2;
                        R(6, observableField5);
                        str10 = observableField5 != null ? (String) observableField5.e() : null;
                        if ((j7 & 49280) == 0) {
                            z5 = false;
                        } else {
                            if (mVar != null) {
                                observableBoolean2 = mVar.q;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(7, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            } else {
                                z5 = false;
                            }
                        }
                        if ((j7 & 49408) != 0) {
                            if (mVar != null) {
                                observableField4 = mVar.o;
                            } else {
                                observableField4 = null;
                            }
                            str11 = str10;
                            R(8, observableField4);
                            textStyleV6 = observableField4 != null ? (TextStyleV2) observableField4.e() : null;
                            if ((j7 & j6) != 0) {
                                if (mVar != null) {
                                    observableInt = mVar.f58916k;
                                } else {
                                    observableInt = null;
                                }
                                textStyleV7 = textStyleV6;
                                R(9, observableInt);
                                i5 = observableInt != null ? observableInt.b : 0;
                                if ((j7 & j5) != 0) {
                                    if (mVar != null) {
                                        observableField3 = mVar.z;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(10, observableField3);
                                    if (observableField3 != null) {
                                        num = (Integer) observableField3.e();
                                    } else {
                                        num = null;
                                    }
                                    iF = androidx.databinding.z.F(num);
                                } else {
                                    iF = 0;
                                }
                                if ((j7 & j4) != 0) {
                                    if (mVar != null) {
                                        observableField2 = mVar.A;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(11, observableField2);
                                    if (observableField2 != null) {
                                        bool = (Boolean) observableField2.e();
                                    } else {
                                        bool = null;
                                    }
                                    zG = androidx.databinding.z.G(bool);
                                } else {
                                    zG = false;
                                }
                                if ((j7 & 53248) != 0) {
                                    if (mVar != null) {
                                        observableBoolean = mVar.f58914i;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z6 = zG;
                                    R(12, observableBoolean);
                                    z7 = observableBoolean != null ? observableBoolean.b : false;
                                    if ((j7 & 57344) != 0) {
                                        if (mVar != null) {
                                            observableField = mVar.p;
                                        } else {
                                            observableField = null;
                                        }
                                        z8 = z7;
                                        R(13, observableField);
                                        if (observableField != null) {
                                            TextStyleV2 textStyleV8 = (TextStyleV2) observableField.e();
                                            textStyleV4 = textStyleV5;
                                            f3 = dimension2;
                                            z2 = z6;
                                            z4 = z5;
                                            textColor = textColor2;
                                            c1Var = c1Var2;
                                            xVar = xVar2;
                                            str3 = str7;
                                            z = z8;
                                            str4 = str8;
                                            str2 = str9;
                                            textStyleV2 = textStyleV8;
                                            str = str6;
                                            f2 = f4;
                                            textStyleV3 = textStyleV7;
                                            str5 = str11;
                                            i2 = i5;
                                            i3 = iF;
                                        }
                                    } else {
                                        z8 = z7;
                                    }
                                    str = str6;
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    f2 = f4;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    textStyleV3 = textStyleV7;
                                    str3 = str7;
                                    z = z8;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = null;
                                } else {
                                    z6 = zG;
                                }
                                if ((j7 & 57344) != 0) {
                                    if (mVar != null) {
                                        observableField = mVar.p;
                                    } else {
                                        observableField = null;
                                    }
                                    z8 = z7;
                                    R(13, observableField);
                                    if (observableField != null) {
                                        TextStyleV2 textStyleV9 = (TextStyleV2) observableField.e();
                                        textStyleV4 = textStyleV5;
                                        f3 = dimension2;
                                        z2 = z6;
                                        z4 = z5;
                                        textColor = textColor2;
                                        c1Var = c1Var2;
                                        xVar = xVar2;
                                        str3 = str7;
                                        z = z8;
                                        str4 = str8;
                                        str2 = str9;
                                        textStyleV2 = textStyleV9;
                                        str = str6;
                                        f2 = f4;
                                        textStyleV3 = textStyleV7;
                                        str5 = str11;
                                        i2 = i5;
                                        i3 = iF;
                                    }
                                } else {
                                    z8 = z7;
                                }
                                str = str6;
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                f2 = f4;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                textStyleV3 = textStyleV7;
                                str3 = str7;
                                z = z8;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = null;
                            } else {
                                textStyleV7 = textStyleV6;
                            }
                            if ((j7 & j5) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.z;
                                } else {
                                    observableField3 = null;
                                }
                                R(10, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = androidx.databinding.z.F(num);
                            } else {
                                iF = 0;
                            }
                            if ((j7 & j4) != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.A;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    bool = (Boolean) observableField2.e();
                                } else {
                                    bool = null;
                                }
                                zG = androidx.databinding.z.G(bool);
                            } else {
                                zG = false;
                            }
                            if ((j7 & 53248) != 0) {
                                if (mVar != null) {
                                    observableBoolean = mVar.f58914i;
                                } else {
                                    observableBoolean = null;
                                }
                                z6 = zG;
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j7 & 57344) != 0) {
                                    if (mVar != null) {
                                        observableField = mVar.p;
                                    } else {
                                        observableField = null;
                                    }
                                    z8 = z7;
                                    R(13, observableField);
                                    if (observableField != null) {
                                        TextStyleV2 textStyleV10 = (TextStyleV2) observableField.e();
                                        textStyleV4 = textStyleV5;
                                        f3 = dimension2;
                                        z2 = z6;
                                        z4 = z5;
                                        textColor = textColor2;
                                        c1Var = c1Var2;
                                        xVar = xVar2;
                                        str3 = str7;
                                        z = z8;
                                        str4 = str8;
                                        str2 = str9;
                                        textStyleV2 = textStyleV10;
                                        str = str6;
                                        f2 = f4;
                                        textStyleV3 = textStyleV7;
                                        str5 = str11;
                                        i2 = i5;
                                        i3 = iF;
                                    }
                                } else {
                                    z8 = z7;
                                }
                                str = str6;
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                f2 = f4;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                textStyleV3 = textStyleV7;
                                str3 = str7;
                                z = z8;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = null;
                            } else {
                                z6 = zG;
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV11 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV11;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            str11 = str10;
                        }
                        if ((j7 & j6) != 0) {
                            if (mVar != null) {
                                observableInt = mVar.f58916k;
                            } else {
                                observableInt = null;
                            }
                            textStyleV7 = textStyleV6;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j7 & j5) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.z;
                                } else {
                                    observableField3 = null;
                                }
                                R(10, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = androidx.databinding.z.F(num);
                            } else {
                                iF = 0;
                            }
                            if ((j7 & j4) != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.A;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    bool = (Boolean) observableField2.e();
                                } else {
                                    bool = null;
                                }
                                zG = androidx.databinding.z.G(bool);
                            } else {
                                zG = false;
                            }
                            if ((j7 & 53248) != 0) {
                                if (mVar != null) {
                                    observableBoolean = mVar.f58914i;
                                } else {
                                    observableBoolean = null;
                                }
                                z6 = zG;
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j7 & 57344) != 0) {
                                    if (mVar != null) {
                                        observableField = mVar.p;
                                    } else {
                                        observableField = null;
                                    }
                                    z8 = z7;
                                    R(13, observableField);
                                    if (observableField != null) {
                                        TextStyleV2 textStyleV12 = (TextStyleV2) observableField.e();
                                        textStyleV4 = textStyleV5;
                                        f3 = dimension2;
                                        z2 = z6;
                                        z4 = z5;
                                        textColor = textColor2;
                                        c1Var = c1Var2;
                                        xVar = xVar2;
                                        str3 = str7;
                                        z = z8;
                                        str4 = str8;
                                        str2 = str9;
                                        textStyleV2 = textStyleV12;
                                        str = str6;
                                        f2 = f4;
                                        textStyleV3 = textStyleV7;
                                        str5 = str11;
                                        i2 = i5;
                                        i3 = iF;
                                    }
                                } else {
                                    z8 = z7;
                                }
                                str = str6;
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                f2 = f4;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                textStyleV3 = textStyleV7;
                                str3 = str7;
                                z = z8;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = null;
                            } else {
                                z6 = zG;
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV13 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV13;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            textStyleV7 = textStyleV6;
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV14 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV14;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV15 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV15;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        j7 = j2;
                    }
                    if ((j7 & 49280) == 0) {
                        z5 = false;
                    } else {
                        if (mVar != null) {
                            observableBoolean2 = mVar.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j7 & 49408) != 0) {
                        if (mVar != null) {
                            observableField4 = mVar.o;
                        } else {
                            observableField4 = null;
                        }
                        str11 = str10;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j7 & j6) != 0) {
                            if (mVar != null) {
                                observableInt = mVar.f58916k;
                            } else {
                                observableInt = null;
                            }
                            textStyleV7 = textStyleV6;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j7 & j5) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.z;
                                } else {
                                    observableField3 = null;
                                }
                                R(10, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = androidx.databinding.z.F(num);
                            } else {
                                iF = 0;
                            }
                            if ((j7 & j4) != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.A;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    bool = (Boolean) observableField2.e();
                                } else {
                                    bool = null;
                                }
                                zG = androidx.databinding.z.G(bool);
                            } else {
                                zG = false;
                            }
                            if ((j7 & 53248) != 0) {
                                if (mVar != null) {
                                    observableBoolean = mVar.f58914i;
                                } else {
                                    observableBoolean = null;
                                }
                                z6 = zG;
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j7 & 57344) != 0) {
                                    if (mVar != null) {
                                        observableField = mVar.p;
                                    } else {
                                        observableField = null;
                                    }
                                    z8 = z7;
                                    R(13, observableField);
                                    if (observableField != null) {
                                        TextStyleV2 textStyleV16 = (TextStyleV2) observableField.e();
                                        textStyleV4 = textStyleV5;
                                        f3 = dimension2;
                                        z2 = z6;
                                        z4 = z5;
                                        textColor = textColor2;
                                        c1Var = c1Var2;
                                        xVar = xVar2;
                                        str3 = str7;
                                        z = z8;
                                        str4 = str8;
                                        str2 = str9;
                                        textStyleV2 = textStyleV16;
                                        str = str6;
                                        f2 = f4;
                                        textStyleV3 = textStyleV7;
                                        str5 = str11;
                                        i2 = i5;
                                        i3 = iF;
                                    }
                                } else {
                                    z8 = z7;
                                }
                                str = str6;
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                f2 = f4;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                textStyleV3 = textStyleV7;
                                str3 = str7;
                                z = z8;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = null;
                            } else {
                                z6 = zG;
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV17 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV17;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            textStyleV7 = textStyleV6;
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV18 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV18;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV19 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV19;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        str11 = str10;
                    }
                    if ((j7 & j6) != 0) {
                        if (mVar != null) {
                            observableInt = mVar.f58916k;
                        } else {
                            observableInt = null;
                        }
                        textStyleV7 = textStyleV6;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV110 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV110;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV111 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV111;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        textStyleV7 = textStyleV6;
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV112 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV112;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV113 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV113;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    j4 = 51200;
                }
                j8 = j2 & 49152;
                if (j8 != 0) {
                    if (mVar != null) {
                        c1Var2 = this.J;
                        if (c1Var2 == null) {
                            c1Var2 = new c1(i4);
                            this.J = c1Var2;
                        }
                        c1Var2.b = mVar;
                        z9 = mVar.f58911f;
                        j5 = 50176;
                        xVar2 = mVar.y;
                    } else {
                        j5 = 50176;
                        z9 = false;
                        c1Var2 = null;
                        xVar2 = null;
                    }
                    if (j8 != 0) {
                        if (z9) {
                            j10 = 2228224;
                        } else {
                            j10 = 1114112;
                        }
                        j2 |= j10;
                    }
                    Resources resources4 = this.I.getResources();
                    if (z9) {
                        i6 = in.swiggy.android.dls.h.spacing_small;
                    } else {
                        i6 = in.swiggy.android.commonsui.ui.g.dimen_14dp;
                    }
                    float dimension4 = resources4.getDimension(i6);
                    constraintLayout = this.I;
                    if (z9) {
                        resources = constraintLayout.getResources();
                        j6 = 49664;
                        i7 = in.swiggy.android.dls.h.spacing_x_small;
                    } else {
                        j6 = 49664;
                        resources = constraintLayout.getResources();
                        i7 = in.swiggy.android.dls.h.spacing_medium;
                    }
                    dimension = resources.getDimension(i7);
                    z3 = !z9;
                    if ((j2 & 49152) != 0) {
                        if (z9) {
                            j9 = 524288;
                        } else {
                            j9 = 262144;
                        }
                        j2 |= j9;
                    }
                    textSwitcher = this.z;
                    if (z9) {
                        resources2 = textSwitcher.getResources();
                        i8 = in.swiggy.android.dls.h.spacing_xx_small;
                    } else {
                        resources2 = textSwitcher.getResources();
                        i8 = in.swiggy.android.dls.h.spacing_xxx_small;
                    }
                    dimension2 = resources2.getDimension(i8);
                    f4 = dimension4;
                } else {
                    j5 = 50176;
                    j6 = 49664;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    c1Var2 = null;
                    xVar2 = null;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z3 = false;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 49160) == 0) {
                    str8 = null;
                } else {
                    if (mVar != null) {
                        observableField7 = mVar.r;
                    } else {
                        observableField7 = null;
                    }
                    R(3, observableField7);
                    if (observableField7 != null) {
                        str8 = (String) observableField7.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j2 & 49184) == 0) {
                    str9 = null;
                } else {
                    if (mVar != null) {
                        observableField6 = mVar.x;
                    } else {
                        observableField6 = null;
                    }
                    R(5, observableField6);
                    if (observableField6 != null) {
                        str9 = (String) observableField6.e();
                    } else {
                        str9 = null;
                    }
                }
                if ((j2 & 49216) != 0) {
                    if (mVar != null) {
                        observableField5 = mVar.f58915j;
                    } else {
                        observableField5 = null;
                    }
                    j7 = j2;
                    R(6, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j7 & 49280) == 0) {
                        z5 = false;
                    } else {
                        if (mVar != null) {
                            observableBoolean2 = mVar.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j7 & 49408) != 0) {
                        if (mVar != null) {
                            observableField4 = mVar.o;
                        } else {
                            observableField4 = null;
                        }
                        str11 = str10;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j7 & j6) != 0) {
                            if (mVar != null) {
                                observableInt = mVar.f58916k;
                            } else {
                                observableInt = null;
                            }
                            textStyleV7 = textStyleV6;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j7 & j5) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.z;
                                } else {
                                    observableField3 = null;
                                }
                                R(10, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = androidx.databinding.z.F(num);
                            } else {
                                iF = 0;
                            }
                            if ((j7 & j4) != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.A;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    bool = (Boolean) observableField2.e();
                                } else {
                                    bool = null;
                                }
                                zG = androidx.databinding.z.G(bool);
                            } else {
                                zG = false;
                            }
                            if ((j7 & 53248) != 0) {
                                if (mVar != null) {
                                    observableBoolean = mVar.f58914i;
                                } else {
                                    observableBoolean = null;
                                }
                                z6 = zG;
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j7 & 57344) != 0) {
                                    if (mVar != null) {
                                        observableField = mVar.p;
                                    } else {
                                        observableField = null;
                                    }
                                    z8 = z7;
                                    R(13, observableField);
                                    if (observableField != null) {
                                        TextStyleV2 textStyleV114 = (TextStyleV2) observableField.e();
                                        textStyleV4 = textStyleV5;
                                        f3 = dimension2;
                                        z2 = z6;
                                        z4 = z5;
                                        textColor = textColor2;
                                        c1Var = c1Var2;
                                        xVar = xVar2;
                                        str3 = str7;
                                        z = z8;
                                        str4 = str8;
                                        str2 = str9;
                                        textStyleV2 = textStyleV114;
                                        str = str6;
                                        f2 = f4;
                                        textStyleV3 = textStyleV7;
                                        str5 = str11;
                                        i2 = i5;
                                        i3 = iF;
                                    }
                                } else {
                                    z8 = z7;
                                }
                                str = str6;
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                f2 = f4;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                textStyleV3 = textStyleV7;
                                str3 = str7;
                                z = z8;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = null;
                            } else {
                                z6 = zG;
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV115 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV115;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            textStyleV7 = textStyleV6;
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV116 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV116;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV117 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV117;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        str11 = str10;
                    }
                    if ((j7 & j6) != 0) {
                        if (mVar != null) {
                            observableInt = mVar.f58916k;
                        } else {
                            observableInt = null;
                        }
                        textStyleV7 = textStyleV6;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV118 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV118;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV119 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV119;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        textStyleV7 = textStyleV6;
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV1110 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV1110;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1111 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1111;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    j7 = j2;
                }
                if ((j7 & 49280) == 0) {
                    z5 = false;
                } else {
                    if (mVar != null) {
                        observableBoolean2 = mVar.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j7 & 49408) != 0) {
                    if (mVar != null) {
                        observableField4 = mVar.o;
                    } else {
                        observableField4 = null;
                    }
                    str11 = str10;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j7 & j6) != 0) {
                        if (mVar != null) {
                            observableInt = mVar.f58916k;
                        } else {
                            observableInt = null;
                        }
                        textStyleV7 = textStyleV6;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV1112 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV1112;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV1113 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV1113;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        textStyleV7 = textStyleV6;
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV1114 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV1114;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1115 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1115;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    str11 = str10;
                }
                if ((j7 & j6) != 0) {
                    if (mVar != null) {
                        observableInt = mVar.f58916k;
                    } else {
                        observableInt = null;
                    }
                    textStyleV7 = textStyleV6;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV1116 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV1116;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1117 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1117;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    textStyleV7 = textStyleV6;
                }
                if ((j7 & j5) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j7 & j4) != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.A;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool = (Boolean) observableField2.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                } else {
                    zG = false;
                }
                if ((j7 & 53248) != 0) {
                    if (mVar != null) {
                        observableBoolean = mVar.f58914i;
                    } else {
                        observableBoolean = null;
                    }
                    z6 = zG;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1118 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1118;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    z6 = zG;
                }
                if ((j7 & 57344) != 0) {
                    if (mVar != null) {
                        observableField = mVar.p;
                    } else {
                        observableField = null;
                    }
                    z8 = z7;
                    R(13, observableField);
                    if (observableField != null) {
                        TextStyleV2 textStyleV1119 = (TextStyleV2) observableField.e();
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        str3 = str7;
                        z = z8;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = textStyleV1119;
                        str = str6;
                        f2 = f4;
                        textStyleV3 = textStyleV7;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                    }
                } else {
                    z8 = z7;
                }
                str = str6;
                textStyleV4 = textStyleV5;
                f3 = dimension2;
                z2 = z6;
                z4 = z5;
                f2 = f4;
                textColor = textColor2;
                c1Var = c1Var2;
                xVar = xVar2;
                textStyleV3 = textStyleV7;
                str3 = str7;
                z = z8;
                str5 = str11;
                i2 = i5;
                i3 = iF;
                str4 = str8;
                str2 = str9;
                textStyleV2 = null;
            } else {
                textColor2 = null;
            }
            i4 = 1;
            j3 = 53248;
            if ((j2 & 49154) == 0) {
                textStyleV5 = null;
            } else {
                if (mVar != null) {
                    observableField9 = mVar.n;
                } else {
                    observableField9 = null;
                }
                R(1, observableField9);
                if (observableField9 != null) {
                    textStyleV5 = (TextStyleV2) observableField9.e();
                } else {
                    textStyleV5 = null;
                }
            }
            if ((j2 & 49156) != 0) {
                if (mVar != null) {
                    observableField8 = mVar.u;
                } else {
                    observableField8 = null;
                }
                j4 = 51200;
                R(2, observableField8);
                if (observableField8 != null) {
                }
                j8 = j2 & 49152;
                if (j8 != 0) {
                    if (mVar != null) {
                        c1Var2 = this.J;
                        if (c1Var2 == null) {
                            c1Var2 = new c1(i4);
                            this.J = c1Var2;
                        }
                        c1Var2.b = mVar;
                        z9 = mVar.f58911f;
                        j5 = 50176;
                        xVar2 = mVar.y;
                    } else {
                        j5 = 50176;
                        z9 = false;
                        c1Var2 = null;
                        xVar2 = null;
                    }
                    if (j8 != 0) {
                        if (z9) {
                            j10 = 2228224;
                        } else {
                            j10 = 1114112;
                        }
                        j2 |= j10;
                    }
                    Resources resources5 = this.I.getResources();
                    if (z9) {
                        i6 = in.swiggy.android.dls.h.spacing_small;
                    } else {
                        i6 = in.swiggy.android.commonsui.ui.g.dimen_14dp;
                    }
                    float dimension5 = resources5.getDimension(i6);
                    constraintLayout = this.I;
                    if (z9) {
                        resources = constraintLayout.getResources();
                        j6 = 49664;
                        i7 = in.swiggy.android.dls.h.spacing_x_small;
                    } else {
                        j6 = 49664;
                        resources = constraintLayout.getResources();
                        i7 = in.swiggy.android.dls.h.spacing_medium;
                    }
                    dimension = resources.getDimension(i7);
                    z3 = !z9;
                    if ((j2 & 49152) != 0) {
                        if (z9) {
                            j9 = 524288;
                        } else {
                            j9 = 262144;
                        }
                        j2 |= j9;
                    }
                    textSwitcher = this.z;
                    if (z9) {
                        resources2 = textSwitcher.getResources();
                        i8 = in.swiggy.android.dls.h.spacing_xx_small;
                    } else {
                        resources2 = textSwitcher.getResources();
                        i8 = in.swiggy.android.dls.h.spacing_xxx_small;
                    }
                    dimension2 = resources2.getDimension(i8);
                    f4 = dimension5;
                } else {
                    j5 = 50176;
                    j6 = 49664;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    c1Var2 = null;
                    xVar2 = null;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z3 = false;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 49160) == 0) {
                    str8 = null;
                } else {
                    if (mVar != null) {
                        observableField7 = mVar.r;
                    } else {
                        observableField7 = null;
                    }
                    R(3, observableField7);
                    if (observableField7 != null) {
                        str8 = (String) observableField7.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j2 & 49184) == 0) {
                    str9 = null;
                } else {
                    if (mVar != null) {
                        observableField6 = mVar.x;
                    } else {
                        observableField6 = null;
                    }
                    R(5, observableField6);
                    if (observableField6 != null) {
                        str9 = (String) observableField6.e();
                    } else {
                        str9 = null;
                    }
                }
                if ((j2 & 49216) != 0) {
                    if (mVar != null) {
                        observableField5 = mVar.f58915j;
                    } else {
                        observableField5 = null;
                    }
                    j7 = j2;
                    R(6, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j7 & 49280) == 0) {
                        z5 = false;
                    } else {
                        if (mVar != null) {
                            observableBoolean2 = mVar.q;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        } else {
                            z5 = false;
                        }
                    }
                    if ((j7 & 49408) != 0) {
                        if (mVar != null) {
                            observableField4 = mVar.o;
                        } else {
                            observableField4 = null;
                        }
                        str11 = str10;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j7 & j6) != 0) {
                            if (mVar != null) {
                                observableInt = mVar.f58916k;
                            } else {
                                observableInt = null;
                            }
                            textStyleV7 = textStyleV6;
                            R(9, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j7 & j5) != 0) {
                                if (mVar != null) {
                                    observableField3 = mVar.z;
                                } else {
                                    observableField3 = null;
                                }
                                R(10, observableField3);
                                if (observableField3 != null) {
                                    num = (Integer) observableField3.e();
                                } else {
                                    num = null;
                                }
                                iF = androidx.databinding.z.F(num);
                            } else {
                                iF = 0;
                            }
                            if ((j7 & j4) != 0) {
                                if (mVar != null) {
                                    observableField2 = mVar.A;
                                } else {
                                    observableField2 = null;
                                }
                                R(11, observableField2);
                                if (observableField2 != null) {
                                    bool = (Boolean) observableField2.e();
                                } else {
                                    bool = null;
                                }
                                zG = androidx.databinding.z.G(bool);
                            } else {
                                zG = false;
                            }
                            if ((j7 & 53248) != 0) {
                                if (mVar != null) {
                                    observableBoolean = mVar.f58914i;
                                } else {
                                    observableBoolean = null;
                                }
                                z6 = zG;
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j7 & 57344) != 0) {
                                    if (mVar != null) {
                                        observableField = mVar.p;
                                    } else {
                                        observableField = null;
                                    }
                                    z8 = z7;
                                    R(13, observableField);
                                    if (observableField != null) {
                                        TextStyleV2 textStyleV11110 = (TextStyleV2) observableField.e();
                                        textStyleV4 = textStyleV5;
                                        f3 = dimension2;
                                        z2 = z6;
                                        z4 = z5;
                                        textColor = textColor2;
                                        c1Var = c1Var2;
                                        xVar = xVar2;
                                        str3 = str7;
                                        z = z8;
                                        str4 = str8;
                                        str2 = str9;
                                        textStyleV2 = textStyleV11110;
                                        str = str6;
                                        f2 = f4;
                                        textStyleV3 = textStyleV7;
                                        str5 = str11;
                                        i2 = i5;
                                        i3 = iF;
                                    }
                                } else {
                                    z8 = z7;
                                }
                                str = str6;
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                f2 = f4;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                textStyleV3 = textStyleV7;
                                str3 = str7;
                                z = z8;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = null;
                            } else {
                                z6 = zG;
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV11111 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV11111;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            textStyleV7 = textStyleV6;
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV11112 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV11112;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV11113 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV11113;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        str11 = str10;
                    }
                    if ((j7 & j6) != 0) {
                        if (mVar != null) {
                            observableInt = mVar.f58916k;
                        } else {
                            observableInt = null;
                        }
                        textStyleV7 = textStyleV6;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV11114 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV11114;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV11115 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV11115;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        textStyleV7 = textStyleV6;
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV11116 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV11116;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV11117 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV11117;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    j7 = j2;
                }
                if ((j7 & 49280) == 0) {
                    z5 = false;
                } else {
                    if (mVar != null) {
                        observableBoolean2 = mVar.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j7 & 49408) != 0) {
                    if (mVar != null) {
                        observableField4 = mVar.o;
                    } else {
                        observableField4 = null;
                    }
                    str11 = str10;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j7 & j6) != 0) {
                        if (mVar != null) {
                            observableInt = mVar.f58916k;
                        } else {
                            observableInt = null;
                        }
                        textStyleV7 = textStyleV6;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV11118 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV11118;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV11119 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV11119;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        textStyleV7 = textStyleV6;
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV111110 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV111110;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV111111 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV111111;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    str11 = str10;
                }
                if ((j7 & j6) != 0) {
                    if (mVar != null) {
                        observableInt = mVar.f58916k;
                    } else {
                        observableInt = null;
                    }
                    textStyleV7 = textStyleV6;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV111112 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV111112;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV111113 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV111113;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    textStyleV7 = textStyleV6;
                }
                if ((j7 & j5) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j7 & j4) != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.A;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool = (Boolean) observableField2.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                } else {
                    zG = false;
                }
                if ((j7 & 53248) != 0) {
                    if (mVar != null) {
                        observableBoolean = mVar.f58914i;
                    } else {
                        observableBoolean = null;
                    }
                    z6 = zG;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV111114 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV111114;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    z6 = zG;
                }
                if ((j7 & 57344) != 0) {
                    if (mVar != null) {
                        observableField = mVar.p;
                    } else {
                        observableField = null;
                    }
                    z8 = z7;
                    R(13, observableField);
                    if (observableField != null) {
                        TextStyleV2 textStyleV111115 = (TextStyleV2) observableField.e();
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        str3 = str7;
                        z = z8;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = textStyleV111115;
                        str = str6;
                        f2 = f4;
                        textStyleV3 = textStyleV7;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                    }
                } else {
                    z8 = z7;
                }
                str = str6;
                textStyleV4 = textStyleV5;
                f3 = dimension2;
                z2 = z6;
                z4 = z5;
                f2 = f4;
                textColor = textColor2;
                c1Var = c1Var2;
                xVar = xVar2;
                textStyleV3 = textStyleV7;
                str3 = str7;
                z = z8;
                str5 = str11;
                i2 = i5;
                i3 = iF;
                str4 = str8;
                str2 = str9;
                textStyleV2 = null;
            } else {
                j4 = 51200;
            }
            j8 = j2 & 49152;
            if (j8 != 0) {
                if (mVar != null) {
                    c1Var2 = this.J;
                    if (c1Var2 == null) {
                        c1Var2 = new c1(i4);
                        this.J = c1Var2;
                    }
                    c1Var2.b = mVar;
                    z9 = mVar.f58911f;
                    j5 = 50176;
                    xVar2 = mVar.y;
                } else {
                    j5 = 50176;
                    z9 = false;
                    c1Var2 = null;
                    xVar2 = null;
                }
                if (j8 != 0) {
                    if (z9) {
                        j10 = 2228224;
                    } else {
                        j10 = 1114112;
                    }
                    j2 |= j10;
                }
                Resources resources6 = this.I.getResources();
                if (z9) {
                    i6 = in.swiggy.android.dls.h.spacing_small;
                } else {
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_14dp;
                }
                float dimension6 = resources6.getDimension(i6);
                constraintLayout = this.I;
                if (z9) {
                    resources = constraintLayout.getResources();
                    j6 = 49664;
                    i7 = in.swiggy.android.dls.h.spacing_x_small;
                } else {
                    j6 = 49664;
                    resources = constraintLayout.getResources();
                    i7 = in.swiggy.android.dls.h.spacing_medium;
                }
                dimension = resources.getDimension(i7);
                z3 = !z9;
                if ((j2 & 49152) != 0) {
                    if (z9) {
                        j9 = 524288;
                    } else {
                        j9 = 262144;
                    }
                    j2 |= j9;
                }
                textSwitcher = this.z;
                if (z9) {
                    resources2 = textSwitcher.getResources();
                    i8 = in.swiggy.android.dls.h.spacing_xx_small;
                } else {
                    resources2 = textSwitcher.getResources();
                    i8 = in.swiggy.android.dls.h.spacing_xxx_small;
                }
                dimension2 = resources2.getDimension(i8);
                f4 = dimension6;
            } else {
                j5 = 50176;
                j6 = 49664;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c1Var2 = null;
                xVar2 = null;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z3 = false;
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 49160) == 0) {
                str8 = null;
            } else {
                if (mVar != null) {
                    observableField7 = mVar.r;
                } else {
                    observableField7 = null;
                }
                R(3, observableField7);
                if (observableField7 != null) {
                    str8 = (String) observableField7.e();
                } else {
                    str8 = null;
                }
            }
            if ((j2 & 49184) == 0) {
                str9 = null;
            } else {
                if (mVar != null) {
                    observableField6 = mVar.x;
                } else {
                    observableField6 = null;
                }
                R(5, observableField6);
                if (observableField6 != null) {
                    str9 = (String) observableField6.e();
                } else {
                    str9 = null;
                }
            }
            if ((j2 & 49216) != 0) {
                if (mVar != null) {
                    observableField5 = mVar.f58915j;
                } else {
                    observableField5 = null;
                }
                j7 = j2;
                R(6, observableField5);
                if (observableField5 != null) {
                }
                if ((j7 & 49280) == 0) {
                    z5 = false;
                } else {
                    if (mVar != null) {
                        observableBoolean2 = mVar.q;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j7 & 49408) != 0) {
                    if (mVar != null) {
                        observableField4 = mVar.o;
                    } else {
                        observableField4 = null;
                    }
                    str11 = str10;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j7 & j6) != 0) {
                        if (mVar != null) {
                            observableInt = mVar.f58916k;
                        } else {
                            observableInt = null;
                        }
                        textStyleV7 = textStyleV6;
                        R(9, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j7 & j5) != 0) {
                            if (mVar != null) {
                                observableField3 = mVar.z;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                num = (Integer) observableField3.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                        } else {
                            iF = 0;
                        }
                        if ((j7 & j4) != 0) {
                            if (mVar != null) {
                                observableField2 = mVar.A;
                            } else {
                                observableField2 = null;
                            }
                            R(11, observableField2);
                            if (observableField2 != null) {
                                bool = (Boolean) observableField2.e();
                            } else {
                                bool = null;
                            }
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((j7 & 53248) != 0) {
                            if (mVar != null) {
                                observableBoolean = mVar.f58914i;
                            } else {
                                observableBoolean = null;
                            }
                            z6 = zG;
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j7 & 57344) != 0) {
                                if (mVar != null) {
                                    observableField = mVar.p;
                                } else {
                                    observableField = null;
                                }
                                z8 = z7;
                                R(13, observableField);
                                if (observableField != null) {
                                    TextStyleV2 textStyleV111116 = (TextStyleV2) observableField.e();
                                    textStyleV4 = textStyleV5;
                                    f3 = dimension2;
                                    z2 = z6;
                                    z4 = z5;
                                    textColor = textColor2;
                                    c1Var = c1Var2;
                                    xVar = xVar2;
                                    str3 = str7;
                                    z = z8;
                                    str4 = str8;
                                    str2 = str9;
                                    textStyleV2 = textStyleV111116;
                                    str = str6;
                                    f2 = f4;
                                    textStyleV3 = textStyleV7;
                                    str5 = str11;
                                    i2 = i5;
                                    i3 = iF;
                                }
                            } else {
                                z8 = z7;
                            }
                            str = str6;
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            f2 = f4;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            textStyleV3 = textStyleV7;
                            str3 = str7;
                            z = z8;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = null;
                        } else {
                            z6 = zG;
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV111117 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV111117;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        textStyleV7 = textStyleV6;
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV111118 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV111118;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV111119 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV111119;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    str11 = str10;
                }
                if ((j7 & j6) != 0) {
                    if (mVar != null) {
                        observableInt = mVar.f58916k;
                    } else {
                        observableInt = null;
                    }
                    textStyleV7 = textStyleV6;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV1111110 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV1111110;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1111111 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1111111;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    textStyleV7 = textStyleV6;
                }
                if ((j7 & j5) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j7 & j4) != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.A;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool = (Boolean) observableField2.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                } else {
                    zG = false;
                }
                if ((j7 & 53248) != 0) {
                    if (mVar != null) {
                        observableBoolean = mVar.f58914i;
                    } else {
                        observableBoolean = null;
                    }
                    z6 = zG;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1111112 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1111112;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    z6 = zG;
                }
                if ((j7 & 57344) != 0) {
                    if (mVar != null) {
                        observableField = mVar.p;
                    } else {
                        observableField = null;
                    }
                    z8 = z7;
                    R(13, observableField);
                    if (observableField != null) {
                        TextStyleV2 textStyleV1111113 = (TextStyleV2) observableField.e();
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        str3 = str7;
                        z = z8;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = textStyleV1111113;
                        str = str6;
                        f2 = f4;
                        textStyleV3 = textStyleV7;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                    }
                } else {
                    z8 = z7;
                }
                str = str6;
                textStyleV4 = textStyleV5;
                f3 = dimension2;
                z2 = z6;
                z4 = z5;
                f2 = f4;
                textColor = textColor2;
                c1Var = c1Var2;
                xVar = xVar2;
                textStyleV3 = textStyleV7;
                str3 = str7;
                z = z8;
                str5 = str11;
                i2 = i5;
                i3 = iF;
                str4 = str8;
                str2 = str9;
                textStyleV2 = null;
            } else {
                j7 = j2;
            }
            if ((j7 & 49280) == 0) {
                z5 = false;
            } else {
                if (mVar != null) {
                    observableBoolean2 = mVar.q;
                } else {
                    observableBoolean2 = null;
                }
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                } else {
                    z5 = false;
                }
            }
            if ((j7 & 49408) != 0) {
                if (mVar != null) {
                    observableField4 = mVar.o;
                } else {
                    observableField4 = null;
                }
                str11 = str10;
                R(8, observableField4);
                if (observableField4 != null) {
                }
                if ((j7 & j6) != 0) {
                    if (mVar != null) {
                        observableInt = mVar.f58916k;
                    } else {
                        observableInt = null;
                    }
                    textStyleV7 = textStyleV6;
                    R(9, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j7 & j5) != 0) {
                        if (mVar != null) {
                            observableField3 = mVar.z;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            num = (Integer) observableField3.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                    } else {
                        iF = 0;
                    }
                    if ((j7 & j4) != 0) {
                        if (mVar != null) {
                            observableField2 = mVar.A;
                        } else {
                            observableField2 = null;
                        }
                        R(11, observableField2);
                        if (observableField2 != null) {
                            bool = (Boolean) observableField2.e();
                        } else {
                            bool = null;
                        }
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((j7 & 53248) != 0) {
                        if (mVar != null) {
                            observableBoolean = mVar.f58914i;
                        } else {
                            observableBoolean = null;
                        }
                        z6 = zG;
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j7 & 57344) != 0) {
                            if (mVar != null) {
                                observableField = mVar.p;
                            } else {
                                observableField = null;
                            }
                            z8 = z7;
                            R(13, observableField);
                            if (observableField != null) {
                                TextStyleV2 textStyleV1111114 = (TextStyleV2) observableField.e();
                                textStyleV4 = textStyleV5;
                                f3 = dimension2;
                                z2 = z6;
                                z4 = z5;
                                textColor = textColor2;
                                c1Var = c1Var2;
                                xVar = xVar2;
                                str3 = str7;
                                z = z8;
                                str4 = str8;
                                str2 = str9;
                                textStyleV2 = textStyleV1111114;
                                str = str6;
                                f2 = f4;
                                textStyleV3 = textStyleV7;
                                str5 = str11;
                                i2 = i5;
                                i3 = iF;
                            }
                        } else {
                            z8 = z7;
                        }
                        str = str6;
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        f2 = f4;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        textStyleV3 = textStyleV7;
                        str3 = str7;
                        z = z8;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = null;
                    } else {
                        z6 = zG;
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1111115 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1111115;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    textStyleV7 = textStyleV6;
                }
                if ((j7 & j5) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j7 & j4) != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.A;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool = (Boolean) observableField2.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                } else {
                    zG = false;
                }
                if ((j7 & 53248) != 0) {
                    if (mVar != null) {
                        observableBoolean = mVar.f58914i;
                    } else {
                        observableBoolean = null;
                    }
                    z6 = zG;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1111116 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1111116;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    z6 = zG;
                }
                if ((j7 & 57344) != 0) {
                    if (mVar != null) {
                        observableField = mVar.p;
                    } else {
                        observableField = null;
                    }
                    z8 = z7;
                    R(13, observableField);
                    if (observableField != null) {
                        TextStyleV2 textStyleV1111117 = (TextStyleV2) observableField.e();
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        str3 = str7;
                        z = z8;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = textStyleV1111117;
                        str = str6;
                        f2 = f4;
                        textStyleV3 = textStyleV7;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                    }
                } else {
                    z8 = z7;
                }
                str = str6;
                textStyleV4 = textStyleV5;
                f3 = dimension2;
                z2 = z6;
                z4 = z5;
                f2 = f4;
                textColor = textColor2;
                c1Var = c1Var2;
                xVar = xVar2;
                textStyleV3 = textStyleV7;
                str3 = str7;
                z = z8;
                str5 = str11;
                i2 = i5;
                i3 = iF;
                str4 = str8;
                str2 = str9;
                textStyleV2 = null;
            } else {
                str11 = str10;
            }
            if ((j7 & j6) != 0) {
                if (mVar != null) {
                    observableInt = mVar.f58916k;
                } else {
                    observableInt = null;
                }
                textStyleV7 = textStyleV6;
                R(9, observableInt);
                if (observableInt != null) {
                }
                if ((j7 & j5) != 0) {
                    if (mVar != null) {
                        observableField3 = mVar.z;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        num = (Integer) observableField3.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j7 & j4) != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.A;
                    } else {
                        observableField2 = null;
                    }
                    R(11, observableField2);
                    if (observableField2 != null) {
                        bool = (Boolean) observableField2.e();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                } else {
                    zG = false;
                }
                if ((j7 & 53248) != 0) {
                    if (mVar != null) {
                        observableBoolean = mVar.f58914i;
                    } else {
                        observableBoolean = null;
                    }
                    z6 = zG;
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j7 & 57344) != 0) {
                        if (mVar != null) {
                            observableField = mVar.p;
                        } else {
                            observableField = null;
                        }
                        z8 = z7;
                        R(13, observableField);
                        if (observableField != null) {
                            TextStyleV2 textStyleV1111118 = (TextStyleV2) observableField.e();
                            textStyleV4 = textStyleV5;
                            f3 = dimension2;
                            z2 = z6;
                            z4 = z5;
                            textColor = textColor2;
                            c1Var = c1Var2;
                            xVar = xVar2;
                            str3 = str7;
                            z = z8;
                            str4 = str8;
                            str2 = str9;
                            textStyleV2 = textStyleV1111118;
                            str = str6;
                            f2 = f4;
                            textStyleV3 = textStyleV7;
                            str5 = str11;
                            i2 = i5;
                            i3 = iF;
                        }
                    } else {
                        z8 = z7;
                    }
                    str = str6;
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    f2 = f4;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    textStyleV3 = textStyleV7;
                    str3 = str7;
                    z = z8;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = null;
                } else {
                    z6 = zG;
                }
                if ((j7 & 57344) != 0) {
                    if (mVar != null) {
                        observableField = mVar.p;
                    } else {
                        observableField = null;
                    }
                    z8 = z7;
                    R(13, observableField);
                    if (observableField != null) {
                        TextStyleV2 textStyleV1111119 = (TextStyleV2) observableField.e();
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        str3 = str7;
                        z = z8;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = textStyleV1111119;
                        str = str6;
                        f2 = f4;
                        textStyleV3 = textStyleV7;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                    }
                } else {
                    z8 = z7;
                }
                str = str6;
                textStyleV4 = textStyleV5;
                f3 = dimension2;
                z2 = z6;
                z4 = z5;
                f2 = f4;
                textColor = textColor2;
                c1Var = c1Var2;
                xVar = xVar2;
                textStyleV3 = textStyleV7;
                str3 = str7;
                z = z8;
                str5 = str11;
                i2 = i5;
                i3 = iF;
                str4 = str8;
                str2 = str9;
                textStyleV2 = null;
            } else {
                textStyleV7 = textStyleV6;
            }
            if ((j7 & j5) != 0) {
                if (mVar != null) {
                    observableField3 = mVar.z;
                } else {
                    observableField3 = null;
                }
                R(10, observableField3);
                if (observableField3 != null) {
                    num = (Integer) observableField3.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j7 & j4) != 0) {
                if (mVar != null) {
                    observableField2 = mVar.A;
                } else {
                    observableField2 = null;
                }
                R(11, observableField2);
                if (observableField2 != null) {
                    bool = (Boolean) observableField2.e();
                } else {
                    bool = null;
                }
                zG = androidx.databinding.z.G(bool);
            } else {
                zG = false;
            }
            if ((j7 & 53248) != 0) {
                if (mVar != null) {
                    observableBoolean = mVar.f58914i;
                } else {
                    observableBoolean = null;
                }
                z6 = zG;
                R(12, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j7 & 57344) != 0) {
                    if (mVar != null) {
                        observableField = mVar.p;
                    } else {
                        observableField = null;
                    }
                    z8 = z7;
                    R(13, observableField);
                    if (observableField != null) {
                        TextStyleV2 textStyleV11111110 = (TextStyleV2) observableField.e();
                        textStyleV4 = textStyleV5;
                        f3 = dimension2;
                        z2 = z6;
                        z4 = z5;
                        textColor = textColor2;
                        c1Var = c1Var2;
                        xVar = xVar2;
                        str3 = str7;
                        z = z8;
                        str4 = str8;
                        str2 = str9;
                        textStyleV2 = textStyleV11111110;
                        str = str6;
                        f2 = f4;
                        textStyleV3 = textStyleV7;
                        str5 = str11;
                        i2 = i5;
                        i3 = iF;
                    }
                } else {
                    z8 = z7;
                }
                str = str6;
                textStyleV4 = textStyleV5;
                f3 = dimension2;
                z2 = z6;
                z4 = z5;
                f2 = f4;
                textColor = textColor2;
                c1Var = c1Var2;
                xVar = xVar2;
                textStyleV3 = textStyleV7;
                str3 = str7;
                z = z8;
                str5 = str11;
                i2 = i5;
                i3 = iF;
                str4 = str8;
                str2 = str9;
                textStyleV2 = null;
            } else {
                z6 = zG;
            }
            if ((j7 & 57344) != 0) {
                if (mVar != null) {
                    observableField = mVar.p;
                } else {
                    observableField = null;
                }
                z8 = z7;
                R(13, observableField);
                if (observableField != null) {
                    TextStyleV2 textStyleV11111111 = (TextStyleV2) observableField.e();
                    textStyleV4 = textStyleV5;
                    f3 = dimension2;
                    z2 = z6;
                    z4 = z5;
                    textColor = textColor2;
                    c1Var = c1Var2;
                    xVar = xVar2;
                    str3 = str7;
                    z = z8;
                    str4 = str8;
                    str2 = str9;
                    textStyleV2 = textStyleV11111111;
                    str = str6;
                    f2 = f4;
                    textStyleV3 = textStyleV7;
                    str5 = str11;
                    i2 = i5;
                    i3 = iF;
                }
            } else {
                z8 = z7;
            }
            str = str6;
            textStyleV4 = textStyleV5;
            f3 = dimension2;
            z2 = z6;
            z4 = z5;
            f2 = f4;
            textColor = textColor2;
            c1Var = c1Var2;
            xVar = xVar2;
            textStyleV3 = textStyleV7;
            str3 = str7;
            z = z8;
            str5 = str11;
            i2 = i5;
            i3 = iF;
            str4 = str8;
            str2 = str9;
            textStyleV2 = null;
        } else {
            j3 = 53248;
            j4 = 51200;
            j5 = 50176;
            j6 = 49664;
            j7 = j2;
            str = null;
            textColor = null;
            textStyleV2 = null;
            textStyleV3 = null;
            c1Var = null;
            str2 = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            z2 = false;
            xVar = null;
            str3 = null;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z3 = false;
            z4 = false;
            str4 = null;
            i2 = 0;
            str5 = null;
            i3 = 0;
            textStyleV4 = null;
        }
        if ((j7 & 49156) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j7 & 49152) != 0) {
            com.facebook.appevents.c.o0(this.w, xVar);
            com.facebook.appevents.c.o0(this.x, xVar);
            com.facebook.appevents.c.o0(this.I, c1Var);
            in.swiggy.android.network.interceptors.v.F(this.I, dimension);
            in.swiggy.android.network.interceptors.v.A(this.I, f2);
            ConstraintLayout constraintLayout2 = this.I;
            constraintLayout2.getClass();
            mVar.getClass();
            constraintLayout2.postDelayed(new in.swiggy.android.imPdp.views.g(20, constraintLayout2, mVar), 500L);
            kotlin.jvm.internal.m.j0(this.z, f3);
            com.facebook.appevents.c.z0(this.G, z3);
        }
        if ((j7 & 57344) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.p(this.w, textStyleV2);
        }
        if ((j7 & j3) != 0) {
            com.facebook.appevents.c.z0(this.y, z);
        }
        if ((j7 & 49184) != 0 && androidx.databinding.z.p >= 4) {
            this.I.setContentDescription(str2);
        }
        if ((j7 & 49169) != 0) {
            TextSwitcher textSwitcher2 = this.z;
            Boolean bool2 = Boolean.FALSE;
            textSwitcher2.getClass();
            if (str != null) {
                textSwitcher2.setCurrentText("");
                textSwitcher2.setText(str);
                View currentView = textSwitcher2.getCurrentView();
                TextView textView = currentView instanceof TextView ? (TextView) currentView : null;
                if (textView == null) {
                    eVar = null;
                } else if (bool2.equals(Boolean.TRUE)) {
                    textView.setTextColor(Color.parseColor("#FFF89A4B"));
                    textView.getPaint().setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, textView.getPaint().measureText(textView.getText().toString()), textView.getTextSize(), new int[]{Color.parseColor("#FFF89A4B"), Color.parseColor("#FFF15C42"), Color.parseColor("#FFF15B6A"), Color.parseColor("#FFF15B6B")}, (float[]) null, Shader.TileMode.CLAMP));
                    eVar = null;
                } else {
                    eVar = null;
                    textView.getPaint().setShader(null);
                    DlsTextView dlsTextView = textView instanceof DlsTextView ? (DlsTextView) textView : null;
                    if (dlsTextView != null && textColor != null) {
                        dlsTextView.setTextColor(textColor);
                    }
                }
            } else {
                eVar = null;
            }
        } else {
            eVar = null;
        }
        if ((j7 & j4) != 0) {
            this.A.setSingleLine(z2);
            this.B.setSingleLine(z2);
        }
        if ((j7 & 49408) != 0) {
            TextStyleV2 textStyleV20 = textStyleV3;
            in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV20);
            in.swiggy.android.commonsui.bindingadapters.u.p(this.B, textStyleV20);
        }
        if ((j7 & j5) != 0) {
            int i9 = i3;
            this.A.setMaxLines(i9);
            this.B.setMaxLines(i9);
        }
        if ((j7 & 49216) != 0) {
            this.C.setText(str5);
        }
        if ((j7 & j6) != 0) {
            TextSwitcher textSwitcher3 = this.C;
            textSwitcher3.getClass();
            ViewGroup.LayoutParams layoutParams = textSwitcher3.getLayoutParams();
            androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : eVar;
            if (eVar2 != null) {
                eVar2.P = i2;
                textSwitcher3.setLayoutParams(eVar2);
            }
        }
        if ((j7 & 49154) != 0) {
            TextStyleV2 textStyleV21 = textStyleV4;
            in.swiggy.android.commonsui.bindingadapters.u.p(this.D, textStyleV21);
            in.swiggy.android.commonsui.bindingadapters.u.p(this.E, textStyleV21);
        }
        if ((j7 & 49160) != 0) {
            com.bumptech.glide.d.y0(this.F, str4);
        }
        if ((j7 & 49280) != 0) {
            com.facebook.appevents.c.z0(this.F, z4);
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
            this.K = 32768L;
        }
        C();
    }
}
