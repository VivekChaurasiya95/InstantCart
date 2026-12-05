package in.swiggy.android.menu.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.menu.header.q0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends androidx.databinding.z {
    public static final SparseIntArray K;
    public final DLSLottieAnimationView A;
    public final ConstraintLayout B;
    public final ConstraintLayout C;
    public final FrameLayout D;
    public final DlsTextView E;
    public final AppCompatImageView F;
    public final MaterialTextView G;
    public q0 H;
    public final ImageView I;
    public long J;
    public final View w;
    public final ShapeableImageView x;
    public final AppCompatImageView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.rlLogo, 12);
        sparseIntArray.put(in.swiggy.android.menu.e.frame_layout_container, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, K);
        View view2 = (View) objArrX[2];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[10];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        View view3 = (View) objArrX[3];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[8];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        MaterialTextView materialTextView = (MaterialTextView) objArrX[7];
        this.w = view2;
        this.x = shapeableImageView;
        this.y = appCompatImageView;
        this.z = view3;
        this.A = dLSLottieAnimationView;
        this.B = constraintLayout;
        this.C = constraintLayout2;
        this.D = frameLayout;
        this.E = dlsTextView;
        this.F = appCompatImageView2;
        this.G = materialTextView;
        this.J = -1L;
        view2.setTag(null);
        shapeableImageView.setTag(null);
        appCompatImageView.setTag(null);
        view3.setTag(null);
        dLSLottieAnimationView.setTag(null);
        ImageView imageView = (ImageView) objArrX[9];
        this.I = imageView;
        imageView.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        frameLayout.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView2.setTag(null);
        materialTextView.setTag(null);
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
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2048;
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
        Z((q0) obj);
        return true;
    }

    public final void Z(q0 q0Var) {
        this.H = q0Var;
        synchronized (this) {
            this.J |= 4096;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:104:0x0179  */
    /* JADX WARN: Code duplicated, block: B:107:0x0181  */
    /* JADX WARN: Code duplicated, block: B:108:0x0188  */
    /* JADX WARN: Code duplicated, block: B:110:0x018e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0198  */
    /* JADX WARN: Code duplicated, block: B:115:0x019b  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:125:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01df  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:150:0x0201  */
    /* JADX WARN: Code duplicated, block: B:151:0x0208  */
    /* JADX WARN: Code duplicated, block: B:155:0x0211 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0213  */
    /* JADX WARN: Code duplicated, block: B:158:0x0218  */
    /* JADX WARN: Code duplicated, block: B:161:0x0221  */
    /* JADX WARN: Code duplicated, block: B:162:0x0228  */
    /* JADX WARN: Code duplicated, block: B:166:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0233  */
    /* JADX WARN: Code duplicated, block: B:169:0x0238  */
    /* JADX WARN: Code duplicated, block: B:172:0x0241  */
    /* JADX WARN: Code duplicated, block: B:173:0x0275  */
    /* JADX WARN: Code duplicated, block: B:194:0x030c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x030e  */
    /* JADX WARN: Code duplicated, block: B:197:0x0311 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0313  */
    /* JADX WARN: Code duplicated, block: B:200:0x0319  */
    /* JADX WARN: Code duplicated, block: B:202:0x031f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0322  */
    /* JADX WARN: Code duplicated, block: B:205:0x0327  */
    /* JADX WARN: Code duplicated, block: B:208:0x032e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0336  */
    /* JADX WARN: Code duplicated, block: B:212:0x033e  */
    /* JADX WARN: Code duplicated, block: B:215:0x034b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0356  */
    /* JADX WARN: Code duplicated, block: B:221:0x0361  */
    /* JADX WARN: Code duplicated, block: B:224:0x036c  */
    /* JADX WARN: Code duplicated, block: B:227:0x0377  */
    /* JADX WARN: Code duplicated, block: B:230:0x0391  */
    /* JADX WARN: Code duplicated, block: B:233:0x039f  */
    /* JADX WARN: Code duplicated, block: B:236:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:239:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:241:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:242:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:246:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:249:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:252:0x0402  */
    /* JADX WARN: Code duplicated, block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0127  */
    /* JADX WARN: Code duplicated, block: B:80:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x012e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130  */
    /* JADX WARN: Code duplicated, block: B:85:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:92:0x0155  */
    /* JADX WARN: Code duplicated, block: B:95:0x015c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0163  */
    /* JADX WARN: Code duplicated, block: B:98:0x0169  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        int i2;
        boolean z;
        int i3;
        Drawable drawable;
        String str;
        boolean z2;
        boolean z3;
        int i4;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        androidx.camera.view.n nVar;
        String str2;
        boolean z4;
        ObservableField observableField;
        Boolean bool;
        boolean z5;
        int i5;
        TextColor textColor;
        String str3;
        String str4;
        Drawable drawable5;
        String str5;
        String str6;
        boolean zG;
        long j7;
        long j8;
        int i6;
        String str7;
        int i7;
        long j9;
        String str8;
        String str9;
        Drawable drawable6;
        boolean z6;
        int i8;
        Drawable drawable7;
        boolean zG2;
        int i9;
        Drawable drawable8;
        int i10;
        long j10;
        Boolean bool2;
        boolean z7;
        ObservableField observableField2;
        int i11;
        boolean zG3;
        Drawable drawable9;
        Drawable drawable10;
        String str10;
        String str11;
        Drawable drawable11;
        Drawable drawable12;
        String str12;
        String str13;
        String str14;
        String str15;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableField observableField7;
        ObservableField observableField8;
        ObservableField observableField9;
        Float f3;
        ObservableField observableField10;
        Boolean bool3;
        ObservableField observableField11;
        long j11;
        Boolean bool4;
        boolean zG4;
        int i12;
        ObservableInt observableInt;
        boolean z8;
        ObservableField observableField12;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        q0 q0Var = this.H;
        long j12 = 16383 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j12 != 0) {
            if ((j2 & 12289) != 0) {
                if (q0Var != null) {
                    observableField12 = q0Var.f55983c;
                    str9 = q0Var.b;
                    j3 = 12800;
                    drawable6 = (Drawable) q0Var.f55991k.getF87262a();
                } else {
                    j3 = 12800;
                    observableField12 = null;
                    str9 = null;
                    drawable6 = null;
                }
                R(0, observableField12);
                str8 = observableField12 != null ? (String) observableField12.e() : null;
            } else {
                j3 = 12800;
                str8 = null;
                str9 = null;
                drawable6 = null;
            }
            if ((j2 & 12288) != 0) {
                if (q0Var != null) {
                    int i13 = q0Var.p;
                    z8 = q0Var.u;
                    j4 = 12544;
                    androidx.camera.view.n nVar2 = q0Var.v;
                    drawable7 = q0Var.f55990j;
                    nVar = nVar2;
                    i8 = i13;
                    z6 = z8;
                } else {
                    j4 = 12544;
                    z8 = false;
                    z6 = false;
                    i8 = 0;
                    nVar = null;
                    drawable7 = null;
                }
                z3 = !z8;
            } else {
                j4 = 12544;
                z3 = false;
                z6 = false;
                i8 = 0;
                nVar = null;
                drawable7 = null;
            }
            long j13 = j2 & 12298;
            j5 = 12416;
            if (j13 != 0) {
                ObservableField observableField13 = q0Var != null ? q0Var.f55987g : null;
                R(1, observableField13);
                zG2 = androidx.databinding.z.G(observableField13 != null ? (Boolean) observableField13.e() : null);
                if (j13 != 0) {
                    j2 = zG2 ? j2 | 32768 : j2 | 16384;
                }
                if ((j2 & 12290) != 0) {
                    j2 |= zG2 ? 524288L : 262144L;
                }
                if ((j2 & 12290) != 0 && !zG2) {
                    i9 = 8;
                }
                if ((j2 & 13440) != 0 || q0Var == null) {
                    drawable8 = null;
                } else {
                    drawable8 = q0Var.q;
                }
                if ((j2 & 12292) == 0) {
                    i10 = 0;
                } else {
                    if (q0Var != null) {
                        observableInt = q0Var.f55985e;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                        i10 = observableInt.b;
                    } else {
                        i10 = 0;
                    }
                }
                j10 = j2 & 12296;
                if (j10 != 0) {
                    if (q0Var != null) {
                        observableField11 = q0Var.f55986f;
                    } else {
                        observableField11 = null;
                    }
                    j11 = j2;
                    R(3, observableField11);
                    if (observableField11 != null) {
                        bool4 = (Boolean) observableField11.e();
                    } else {
                        bool4 = null;
                    }
                    zG4 = androidx.databinding.z.G(bool4);
                    if (j10 != 0) {
                        if (zG4) {
                            j11 |= 131072;
                        } else {
                            j11 |= 65536;
                        }
                    }
                    if (zG4) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    ObservableField observableField14 = observableField11;
                    bool2 = bool4;
                    int i14 = i12;
                    z7 = zG4;
                    j2 = j11;
                    observableField2 = observableField14;
                    i11 = i14;
                } else {
                    bool2 = null;
                    z7 = false;
                    observableField2 = null;
                    i11 = 0;
                }
                if ((j2 & 12304) != 0) {
                    if (q0Var != null) {
                        observableField10 = q0Var.f55993m;
                    } else {
                        observableField10 = null;
                    }
                    R(4, observableField10);
                    if (observableField10 != null) {
                        bool3 = (Boolean) observableField10.e();
                    } else {
                        bool3 = null;
                    }
                    zG3 = androidx.databinding.z.G(bool3);
                } else {
                    zG3 = false;
                }
                if ((j2 & 12320) == 0) {
                    if (q0Var != null) {
                        observableField9 = q0Var.o;
                    } else {
                        observableField9 = null;
                    }
                    R(5, observableField9);
                    if (observableField9 != null) {
                        f3 = (Float) observableField9.e();
                    } else {
                        f3 = null;
                    }
                    fD = androidx.databinding.z.D(f3);
                }
                if ((j2 & 12352) == 0) {
                    drawable9 = null;
                } else {
                    if (q0Var != null) {
                        observableField8 = q0Var.f55989i;
                    } else {
                        observableField8 = null;
                    }
                    R(6, observableField8);
                    if (observableField8 != null) {
                        drawable9 = (Drawable) observableField8.e();
                    } else {
                        drawable9 = null;
                    }
                }
                if ((j2 & 12416) != 0) {
                    if (q0Var != null) {
                        observableField7 = q0Var.s;
                    } else {
                        observableField7 = null;
                    }
                    drawable10 = drawable9;
                    R(7, observableField7);
                    str10 = observableField7 != null ? (String) observableField7.e() : null;
                    if ((j2 & j4) != 0) {
                        if (q0Var != null) {
                            observableField6 = q0Var.f55988h;
                        } else {
                            observableField6 = null;
                        }
                        str11 = str10;
                        R(8, observableField6);
                        drawable11 = observableField6 != null ? (Drawable) observableField6.e() : null;
                        if ((j2 & j3) != 0) {
                            if (q0Var != null) {
                                observableField5 = q0Var.f55984d;
                            } else {
                                observableField5 = null;
                            }
                            drawable12 = drawable11;
                            R(9, observableField5);
                            str12 = observableField5 != null ? (String) observableField5.e() : null;
                            if ((j2 & 13312) != 0) {
                                if (q0Var != null) {
                                    observableField4 = q0Var.r;
                                } else {
                                    observableField4 = null;
                                }
                                str13 = str12;
                                R(10, observableField4);
                                str14 = observableField4 != null ? (String) observableField4.e() : null;
                                if ((j2 & 14336) != 0) {
                                    if (q0Var != null) {
                                        observableField3 = q0Var.t;
                                    } else {
                                        observableField3 = null;
                                    }
                                    str15 = str14;
                                    R(11, observableField3);
                                    if (observableField3 != null) {
                                        TextColor textColor2 = (TextColor) observableField3.e();
                                        bool = bool2;
                                        str5 = str9;
                                        drawable5 = drawable6;
                                        i4 = i8;
                                        i3 = i9;
                                        drawable4 = drawable7;
                                        i2 = i11;
                                        drawable2 = drawable8;
                                        z4 = z7;
                                        z2 = z6;
                                        z5 = zG2;
                                        str = str11;
                                        drawable3 = drawable12;
                                        str2 = str15;
                                        i5 = i10;
                                        z = zG3;
                                        long j14 = j2;
                                        textColor = textColor2;
                                        f2 = fD;
                                        observableField = observableField2;
                                        j6 = j14;
                                        str3 = str13;
                                        str4 = str8;
                                        drawable = drawable10;
                                    }
                                } else {
                                    str15 = str14;
                                }
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                f2 = fD;
                                drawable4 = drawable7;
                                observableField = observableField2;
                                i2 = i11;
                                j6 = j2;
                                str3 = str13;
                                textColor = null;
                                str4 = str8;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable = drawable10;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                            } else {
                                str13 = str12;
                            }
                            if ((j2 & 14336) != 0) {
                                if (q0Var != null) {
                                    observableField3 = q0Var.t;
                                } else {
                                    observableField3 = null;
                                }
                                str15 = str14;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    TextColor textColor3 = (TextColor) observableField3.e();
                                    bool = bool2;
                                    str5 = str9;
                                    drawable5 = drawable6;
                                    i4 = i8;
                                    i3 = i9;
                                    drawable4 = drawable7;
                                    i2 = i11;
                                    drawable2 = drawable8;
                                    z4 = z7;
                                    z2 = z6;
                                    z5 = zG2;
                                    str = str11;
                                    drawable3 = drawable12;
                                    str2 = str15;
                                    i5 = i10;
                                    z = zG3;
                                    long j15 = j2;
                                    textColor = textColor3;
                                    f2 = fD;
                                    observableField = observableField2;
                                    j6 = j15;
                                    str3 = str13;
                                    str4 = str8;
                                    drawable = drawable10;
                                }
                            } else {
                                str15 = str14;
                            }
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            f2 = fD;
                            drawable4 = drawable7;
                            observableField = observableField2;
                            i2 = i11;
                            j6 = j2;
                            str3 = str13;
                            textColor = null;
                            str4 = str8;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable = drawable10;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                        } else {
                            drawable12 = drawable11;
                        }
                        if ((j2 & 13312) != 0) {
                            if (q0Var != null) {
                                observableField4 = q0Var.r;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & 14336) != 0) {
                                if (q0Var != null) {
                                    observableField3 = q0Var.t;
                                } else {
                                    observableField3 = null;
                                }
                                str15 = str14;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    TextColor textColor4 = (TextColor) observableField3.e();
                                    bool = bool2;
                                    str5 = str9;
                                    drawable5 = drawable6;
                                    i4 = i8;
                                    i3 = i9;
                                    drawable4 = drawable7;
                                    i2 = i11;
                                    drawable2 = drawable8;
                                    z4 = z7;
                                    z2 = z6;
                                    z5 = zG2;
                                    str = str11;
                                    drawable3 = drawable12;
                                    str2 = str15;
                                    i5 = i10;
                                    z = zG3;
                                    long j16 = j2;
                                    textColor = textColor4;
                                    f2 = fD;
                                    observableField = observableField2;
                                    j6 = j16;
                                    str3 = str13;
                                    str4 = str8;
                                    drawable = drawable10;
                                }
                            } else {
                                str15 = str14;
                            }
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            f2 = fD;
                            drawable4 = drawable7;
                            observableField = observableField2;
                            i2 = i11;
                            j6 = j2;
                            str3 = str13;
                            textColor = null;
                            str4 = str8;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable = drawable10;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                        } else {
                            str13 = str12;
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor5 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j17 = j2;
                                textColor = textColor5;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j17;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        str11 = str10;
                    }
                    if ((j2 & j3) != 0) {
                        if (q0Var != null) {
                            observableField5 = q0Var.f55984d;
                        } else {
                            observableField5 = null;
                        }
                        drawable12 = drawable11;
                        R(9, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & 13312) != 0) {
                            if (q0Var != null) {
                                observableField4 = q0Var.r;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & 14336) != 0) {
                                if (q0Var != null) {
                                    observableField3 = q0Var.t;
                                } else {
                                    observableField3 = null;
                                }
                                str15 = str14;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    TextColor textColor6 = (TextColor) observableField3.e();
                                    bool = bool2;
                                    str5 = str9;
                                    drawable5 = drawable6;
                                    i4 = i8;
                                    i3 = i9;
                                    drawable4 = drawable7;
                                    i2 = i11;
                                    drawable2 = drawable8;
                                    z4 = z7;
                                    z2 = z6;
                                    z5 = zG2;
                                    str = str11;
                                    drawable3 = drawable12;
                                    str2 = str15;
                                    i5 = i10;
                                    z = zG3;
                                    long j18 = j2;
                                    textColor = textColor6;
                                    f2 = fD;
                                    observableField = observableField2;
                                    j6 = j18;
                                    str3 = str13;
                                    str4 = str8;
                                    drawable = drawable10;
                                }
                            } else {
                                str15 = str14;
                            }
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            f2 = fD;
                            drawable4 = drawable7;
                            observableField = observableField2;
                            i2 = i11;
                            j6 = j2;
                            str3 = str13;
                            textColor = null;
                            str4 = str8;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable = drawable10;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                        } else {
                            str13 = str12;
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor7 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j19 = j2;
                                textColor = textColor7;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j19;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        drawable12 = drawable11;
                    }
                    if ((j2 & 13312) != 0) {
                        if (q0Var != null) {
                            observableField4 = q0Var.r;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor8 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j110 = j2;
                                textColor = textColor8;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j110;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        str13 = str12;
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor9 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j111 = j2;
                            textColor = textColor9;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j111;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    drawable10 = drawable9;
                }
                if ((j2 & j4) != 0) {
                    if (q0Var != null) {
                        observableField6 = q0Var.f55988h;
                    } else {
                        observableField6 = null;
                    }
                    str11 = str10;
                    R(8, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (q0Var != null) {
                            observableField5 = q0Var.f55984d;
                        } else {
                            observableField5 = null;
                        }
                        drawable12 = drawable11;
                        R(9, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & 13312) != 0) {
                            if (q0Var != null) {
                                observableField4 = q0Var.r;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & 14336) != 0) {
                                if (q0Var != null) {
                                    observableField3 = q0Var.t;
                                } else {
                                    observableField3 = null;
                                }
                                str15 = str14;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    TextColor textColor10 = (TextColor) observableField3.e();
                                    bool = bool2;
                                    str5 = str9;
                                    drawable5 = drawable6;
                                    i4 = i8;
                                    i3 = i9;
                                    drawable4 = drawable7;
                                    i2 = i11;
                                    drawable2 = drawable8;
                                    z4 = z7;
                                    z2 = z6;
                                    z5 = zG2;
                                    str = str11;
                                    drawable3 = drawable12;
                                    str2 = str15;
                                    i5 = i10;
                                    z = zG3;
                                    long j112 = j2;
                                    textColor = textColor10;
                                    f2 = fD;
                                    observableField = observableField2;
                                    j6 = j112;
                                    str3 = str13;
                                    str4 = str8;
                                    drawable = drawable10;
                                }
                            } else {
                                str15 = str14;
                            }
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            f2 = fD;
                            drawable4 = drawable7;
                            observableField = observableField2;
                            i2 = i11;
                            j6 = j2;
                            str3 = str13;
                            textColor = null;
                            str4 = str8;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable = drawable10;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                        } else {
                            str13 = str12;
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor11 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j113 = j2;
                                textColor = textColor11;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j113;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        drawable12 = drawable11;
                    }
                    if ((j2 & 13312) != 0) {
                        if (q0Var != null) {
                            observableField4 = q0Var.r;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor12 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j114 = j2;
                                textColor = textColor12;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j114;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        str13 = str12;
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor13 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j115 = j2;
                            textColor = textColor13;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j115;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    str11 = str10;
                }
                if ((j2 & j3) != 0) {
                    if (q0Var != null) {
                        observableField5 = q0Var.f55984d;
                    } else {
                        observableField5 = null;
                    }
                    drawable12 = drawable11;
                    R(9, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & 13312) != 0) {
                        if (q0Var != null) {
                            observableField4 = q0Var.r;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor14 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j116 = j2;
                                textColor = textColor14;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j116;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        str13 = str12;
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor15 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j117 = j2;
                            textColor = textColor15;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j117;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    drawable12 = drawable11;
                }
                if ((j2 & 13312) != 0) {
                    if (q0Var != null) {
                        observableField4 = q0Var.r;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor16 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j118 = j2;
                            textColor = textColor16;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j118;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    str13 = str12;
                }
                if ((j2 & 14336) != 0) {
                    if (q0Var != null) {
                        observableField3 = q0Var.t;
                    } else {
                        observableField3 = null;
                    }
                    str15 = str14;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        TextColor textColor17 = (TextColor) observableField3.e();
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        drawable4 = drawable7;
                        i2 = i11;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                        long j119 = j2;
                        textColor = textColor17;
                        f2 = fD;
                        observableField = observableField2;
                        j6 = j119;
                        str3 = str13;
                        str4 = str8;
                        drawable = drawable10;
                    }
                } else {
                    str15 = str14;
                }
                bool = bool2;
                str5 = str9;
                drawable5 = drawable6;
                i4 = i8;
                i3 = i9;
                f2 = fD;
                drawable4 = drawable7;
                observableField = observableField2;
                i2 = i11;
                j6 = j2;
                str3 = str13;
                textColor = null;
                str4 = str8;
                drawable2 = drawable8;
                z4 = z7;
                z2 = z6;
                z5 = zG2;
                str = str11;
                drawable = drawable10;
                drawable3 = drawable12;
                str2 = str15;
                i5 = i10;
                z = zG3;
            } else {
                zG2 = false;
            }
            i9 = 0;
            if ((j2 & 13440) != 0) {
                drawable8 = null;
            } else {
                drawable8 = null;
            }
            if ((j2 & 12292) == 0) {
                i10 = 0;
            } else {
                if (q0Var != null) {
                    observableInt = q0Var.f55985e;
                } else {
                    observableInt = null;
                }
                R(2, observableInt);
                if (observableInt != null) {
                    i10 = observableInt.b;
                } else {
                    i10 = 0;
                }
            }
            j10 = j2 & 12296;
            if (j10 != 0) {
                if (q0Var != null) {
                    observableField11 = q0Var.f55986f;
                } else {
                    observableField11 = null;
                }
                j11 = j2;
                R(3, observableField11);
                if (observableField11 != null) {
                    bool4 = (Boolean) observableField11.e();
                } else {
                    bool4 = null;
                }
                zG4 = androidx.databinding.z.G(bool4);
                if (j10 != 0) {
                    if (zG4) {
                        j11 |= 131072;
                    } else {
                        j11 |= 65536;
                    }
                }
                if (zG4) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                ObservableField observableField15 = observableField11;
                bool2 = bool4;
                int i15 = i12;
                z7 = zG4;
                j2 = j11;
                observableField2 = observableField15;
                i11 = i15;
            } else {
                bool2 = null;
                z7 = false;
                observableField2 = null;
                i11 = 0;
            }
            if ((j2 & 12304) != 0) {
                if (q0Var != null) {
                    observableField10 = q0Var.f55993m;
                } else {
                    observableField10 = null;
                }
                R(4, observableField10);
                if (observableField10 != null) {
                    bool3 = (Boolean) observableField10.e();
                } else {
                    bool3 = null;
                }
                zG3 = androidx.databinding.z.G(bool3);
            } else {
                zG3 = false;
            }
            if ((j2 & 12320) == 0) {
                if (q0Var != null) {
                    observableField9 = q0Var.o;
                } else {
                    observableField9 = null;
                }
                R(5, observableField9);
                if (observableField9 != null) {
                    f3 = (Float) observableField9.e();
                } else {
                    f3 = null;
                }
                fD = androidx.databinding.z.D(f3);
            }
            if ((j2 & 12352) == 0) {
                drawable9 = null;
            } else {
                if (q0Var != null) {
                    observableField8 = q0Var.f55989i;
                } else {
                    observableField8 = null;
                }
                R(6, observableField8);
                if (observableField8 != null) {
                    drawable9 = (Drawable) observableField8.e();
                } else {
                    drawable9 = null;
                }
            }
            if ((j2 & 12416) != 0) {
                if (q0Var != null) {
                    observableField7 = q0Var.s;
                } else {
                    observableField7 = null;
                }
                drawable10 = drawable9;
                R(7, observableField7);
                if (observableField7 != null) {
                }
                if ((j2 & j4) != 0) {
                    if (q0Var != null) {
                        observableField6 = q0Var.f55988h;
                    } else {
                        observableField6 = null;
                    }
                    str11 = str10;
                    R(8, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & j3) != 0) {
                        if (q0Var != null) {
                            observableField5 = q0Var.f55984d;
                        } else {
                            observableField5 = null;
                        }
                        drawable12 = drawable11;
                        R(9, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j2 & 13312) != 0) {
                            if (q0Var != null) {
                                observableField4 = q0Var.r;
                            } else {
                                observableField4 = null;
                            }
                            str13 = str12;
                            R(10, observableField4);
                            if (observableField4 != null) {
                            }
                            if ((j2 & 14336) != 0) {
                                if (q0Var != null) {
                                    observableField3 = q0Var.t;
                                } else {
                                    observableField3 = null;
                                }
                                str15 = str14;
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    TextColor textColor18 = (TextColor) observableField3.e();
                                    bool = bool2;
                                    str5 = str9;
                                    drawable5 = drawable6;
                                    i4 = i8;
                                    i3 = i9;
                                    drawable4 = drawable7;
                                    i2 = i11;
                                    drawable2 = drawable8;
                                    z4 = z7;
                                    z2 = z6;
                                    z5 = zG2;
                                    str = str11;
                                    drawable3 = drawable12;
                                    str2 = str15;
                                    i5 = i10;
                                    z = zG3;
                                    long j1110 = j2;
                                    textColor = textColor18;
                                    f2 = fD;
                                    observableField = observableField2;
                                    j6 = j1110;
                                    str3 = str13;
                                    str4 = str8;
                                    drawable = drawable10;
                                }
                            } else {
                                str15 = str14;
                            }
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            f2 = fD;
                            drawable4 = drawable7;
                            observableField = observableField2;
                            i2 = i11;
                            j6 = j2;
                            str3 = str13;
                            textColor = null;
                            str4 = str8;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable = drawable10;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                        } else {
                            str13 = str12;
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor19 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j1111 = j2;
                                textColor = textColor19;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j1111;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        drawable12 = drawable11;
                    }
                    if ((j2 & 13312) != 0) {
                        if (q0Var != null) {
                            observableField4 = q0Var.r;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor110 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j1112 = j2;
                                textColor = textColor110;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j1112;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        str13 = str12;
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor111 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j1113 = j2;
                            textColor = textColor111;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j1113;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    str11 = str10;
                }
                if ((j2 & j3) != 0) {
                    if (q0Var != null) {
                        observableField5 = q0Var.f55984d;
                    } else {
                        observableField5 = null;
                    }
                    drawable12 = drawable11;
                    R(9, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & 13312) != 0) {
                        if (q0Var != null) {
                            observableField4 = q0Var.r;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor112 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j1114 = j2;
                                textColor = textColor112;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j1114;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        str13 = str12;
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor113 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j1115 = j2;
                            textColor = textColor113;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j1115;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    drawable12 = drawable11;
                }
                if ((j2 & 13312) != 0) {
                    if (q0Var != null) {
                        observableField4 = q0Var.r;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor114 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j1116 = j2;
                            textColor = textColor114;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j1116;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    str13 = str12;
                }
                if ((j2 & 14336) != 0) {
                    if (q0Var != null) {
                        observableField3 = q0Var.t;
                    } else {
                        observableField3 = null;
                    }
                    str15 = str14;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        TextColor textColor115 = (TextColor) observableField3.e();
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        drawable4 = drawable7;
                        i2 = i11;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                        long j1117 = j2;
                        textColor = textColor115;
                        f2 = fD;
                        observableField = observableField2;
                        j6 = j1117;
                        str3 = str13;
                        str4 = str8;
                        drawable = drawable10;
                    }
                } else {
                    str15 = str14;
                }
                bool = bool2;
                str5 = str9;
                drawable5 = drawable6;
                i4 = i8;
                i3 = i9;
                f2 = fD;
                drawable4 = drawable7;
                observableField = observableField2;
                i2 = i11;
                j6 = j2;
                str3 = str13;
                textColor = null;
                str4 = str8;
                drawable2 = drawable8;
                z4 = z7;
                z2 = z6;
                z5 = zG2;
                str = str11;
                drawable = drawable10;
                drawable3 = drawable12;
                str2 = str15;
                i5 = i10;
                z = zG3;
            } else {
                drawable10 = drawable9;
            }
            if ((j2 & j4) != 0) {
                if (q0Var != null) {
                    observableField6 = q0Var.f55988h;
                } else {
                    observableField6 = null;
                }
                str11 = str10;
                R(8, observableField6);
                if (observableField6 != null) {
                }
                if ((j2 & j3) != 0) {
                    if (q0Var != null) {
                        observableField5 = q0Var.f55984d;
                    } else {
                        observableField5 = null;
                    }
                    drawable12 = drawable11;
                    R(9, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j2 & 13312) != 0) {
                        if (q0Var != null) {
                            observableField4 = q0Var.r;
                        } else {
                            observableField4 = null;
                        }
                        str13 = str12;
                        R(10, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j2 & 14336) != 0) {
                            if (q0Var != null) {
                                observableField3 = q0Var.t;
                            } else {
                                observableField3 = null;
                            }
                            str15 = str14;
                            R(11, observableField3);
                            if (observableField3 != null) {
                                TextColor textColor116 = (TextColor) observableField3.e();
                                bool = bool2;
                                str5 = str9;
                                drawable5 = drawable6;
                                i4 = i8;
                                i3 = i9;
                                drawable4 = drawable7;
                                i2 = i11;
                                drawable2 = drawable8;
                                z4 = z7;
                                z2 = z6;
                                z5 = zG2;
                                str = str11;
                                drawable3 = drawable12;
                                str2 = str15;
                                i5 = i10;
                                z = zG3;
                                long j1118 = j2;
                                textColor = textColor116;
                                f2 = fD;
                                observableField = observableField2;
                                j6 = j1118;
                                str3 = str13;
                                str4 = str8;
                                drawable = drawable10;
                            }
                        } else {
                            str15 = str14;
                        }
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        f2 = fD;
                        drawable4 = drawable7;
                        observableField = observableField2;
                        i2 = i11;
                        j6 = j2;
                        str3 = str13;
                        textColor = null;
                        str4 = str8;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable = drawable10;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                    } else {
                        str13 = str12;
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor117 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j1119 = j2;
                            textColor = textColor117;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j1119;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    drawable12 = drawable11;
                }
                if ((j2 & 13312) != 0) {
                    if (q0Var != null) {
                        observableField4 = q0Var.r;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor118 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j11110 = j2;
                            textColor = textColor118;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j11110;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    str13 = str12;
                }
                if ((j2 & 14336) != 0) {
                    if (q0Var != null) {
                        observableField3 = q0Var.t;
                    } else {
                        observableField3 = null;
                    }
                    str15 = str14;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        TextColor textColor119 = (TextColor) observableField3.e();
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        drawable4 = drawable7;
                        i2 = i11;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                        long j11111 = j2;
                        textColor = textColor119;
                        f2 = fD;
                        observableField = observableField2;
                        j6 = j11111;
                        str3 = str13;
                        str4 = str8;
                        drawable = drawable10;
                    }
                } else {
                    str15 = str14;
                }
                bool = bool2;
                str5 = str9;
                drawable5 = drawable6;
                i4 = i8;
                i3 = i9;
                f2 = fD;
                drawable4 = drawable7;
                observableField = observableField2;
                i2 = i11;
                j6 = j2;
                str3 = str13;
                textColor = null;
                str4 = str8;
                drawable2 = drawable8;
                z4 = z7;
                z2 = z6;
                z5 = zG2;
                str = str11;
                drawable = drawable10;
                drawable3 = drawable12;
                str2 = str15;
                i5 = i10;
                z = zG3;
            } else {
                str11 = str10;
            }
            if ((j2 & j3) != 0) {
                if (q0Var != null) {
                    observableField5 = q0Var.f55984d;
                } else {
                    observableField5 = null;
                }
                drawable12 = drawable11;
                R(9, observableField5);
                if (observableField5 != null) {
                }
                if ((j2 & 13312) != 0) {
                    if (q0Var != null) {
                        observableField4 = q0Var.r;
                    } else {
                        observableField4 = null;
                    }
                    str13 = str12;
                    R(10, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j2 & 14336) != 0) {
                        if (q0Var != null) {
                            observableField3 = q0Var.t;
                        } else {
                            observableField3 = null;
                        }
                        str15 = str14;
                        R(11, observableField3);
                        if (observableField3 != null) {
                            TextColor textColor1110 = (TextColor) observableField3.e();
                            bool = bool2;
                            str5 = str9;
                            drawable5 = drawable6;
                            i4 = i8;
                            i3 = i9;
                            drawable4 = drawable7;
                            i2 = i11;
                            drawable2 = drawable8;
                            z4 = z7;
                            z2 = z6;
                            z5 = zG2;
                            str = str11;
                            drawable3 = drawable12;
                            str2 = str15;
                            i5 = i10;
                            z = zG3;
                            long j11112 = j2;
                            textColor = textColor1110;
                            f2 = fD;
                            observableField = observableField2;
                            j6 = j11112;
                            str3 = str13;
                            str4 = str8;
                            drawable = drawable10;
                        }
                    } else {
                        str15 = str14;
                    }
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    f2 = fD;
                    drawable4 = drawable7;
                    observableField = observableField2;
                    i2 = i11;
                    j6 = j2;
                    str3 = str13;
                    textColor = null;
                    str4 = str8;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable = drawable10;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                } else {
                    str13 = str12;
                }
                if ((j2 & 14336) != 0) {
                    if (q0Var != null) {
                        observableField3 = q0Var.t;
                    } else {
                        observableField3 = null;
                    }
                    str15 = str14;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        TextColor textColor1111 = (TextColor) observableField3.e();
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        drawable4 = drawable7;
                        i2 = i11;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                        long j11113 = j2;
                        textColor = textColor1111;
                        f2 = fD;
                        observableField = observableField2;
                        j6 = j11113;
                        str3 = str13;
                        str4 = str8;
                        drawable = drawable10;
                    }
                } else {
                    str15 = str14;
                }
                bool = bool2;
                str5 = str9;
                drawable5 = drawable6;
                i4 = i8;
                i3 = i9;
                f2 = fD;
                drawable4 = drawable7;
                observableField = observableField2;
                i2 = i11;
                j6 = j2;
                str3 = str13;
                textColor = null;
                str4 = str8;
                drawable2 = drawable8;
                z4 = z7;
                z2 = z6;
                z5 = zG2;
                str = str11;
                drawable = drawable10;
                drawable3 = drawable12;
                str2 = str15;
                i5 = i10;
                z = zG3;
            } else {
                drawable12 = drawable11;
            }
            if ((j2 & 13312) != 0) {
                if (q0Var != null) {
                    observableField4 = q0Var.r;
                } else {
                    observableField4 = null;
                }
                str13 = str12;
                R(10, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & 14336) != 0) {
                    if (q0Var != null) {
                        observableField3 = q0Var.t;
                    } else {
                        observableField3 = null;
                    }
                    str15 = str14;
                    R(11, observableField3);
                    if (observableField3 != null) {
                        TextColor textColor1112 = (TextColor) observableField3.e();
                        bool = bool2;
                        str5 = str9;
                        drawable5 = drawable6;
                        i4 = i8;
                        i3 = i9;
                        drawable4 = drawable7;
                        i2 = i11;
                        drawable2 = drawable8;
                        z4 = z7;
                        z2 = z6;
                        z5 = zG2;
                        str = str11;
                        drawable3 = drawable12;
                        str2 = str15;
                        i5 = i10;
                        z = zG3;
                        long j11114 = j2;
                        textColor = textColor1112;
                        f2 = fD;
                        observableField = observableField2;
                        j6 = j11114;
                        str3 = str13;
                        str4 = str8;
                        drawable = drawable10;
                    }
                } else {
                    str15 = str14;
                }
                bool = bool2;
                str5 = str9;
                drawable5 = drawable6;
                i4 = i8;
                i3 = i9;
                f2 = fD;
                drawable4 = drawable7;
                observableField = observableField2;
                i2 = i11;
                j6 = j2;
                str3 = str13;
                textColor = null;
                str4 = str8;
                drawable2 = drawable8;
                z4 = z7;
                z2 = z6;
                z5 = zG2;
                str = str11;
                drawable = drawable10;
                drawable3 = drawable12;
                str2 = str15;
                i5 = i10;
                z = zG3;
            } else {
                str13 = str12;
            }
            if ((j2 & 14336) != 0) {
                if (q0Var != null) {
                    observableField3 = q0Var.t;
                } else {
                    observableField3 = null;
                }
                str15 = str14;
                R(11, observableField3);
                if (observableField3 != null) {
                    TextColor textColor1113 = (TextColor) observableField3.e();
                    bool = bool2;
                    str5 = str9;
                    drawable5 = drawable6;
                    i4 = i8;
                    i3 = i9;
                    drawable4 = drawable7;
                    i2 = i11;
                    drawable2 = drawable8;
                    z4 = z7;
                    z2 = z6;
                    z5 = zG2;
                    str = str11;
                    drawable3 = drawable12;
                    str2 = str15;
                    i5 = i10;
                    z = zG3;
                    long j11115 = j2;
                    textColor = textColor1113;
                    f2 = fD;
                    observableField = observableField2;
                    j6 = j11115;
                    str3 = str13;
                    str4 = str8;
                    drawable = drawable10;
                }
            } else {
                str15 = str14;
            }
            bool = bool2;
            str5 = str9;
            drawable5 = drawable6;
            i4 = i8;
            i3 = i9;
            f2 = fD;
            drawable4 = drawable7;
            observableField = observableField2;
            i2 = i11;
            j6 = j2;
            str3 = str13;
            textColor = null;
            str4 = str8;
            drawable2 = drawable8;
            z4 = z7;
            z2 = z6;
            z5 = zG2;
            str = str11;
            drawable = drawable10;
            drawable3 = drawable12;
            str2 = str15;
            i5 = i10;
            z = zG3;
        } else {
            j3 = 12800;
            j4 = 12544;
            j5 = 12416;
            j6 = j2;
            f2 = 0.0f;
            i2 = 0;
            z = false;
            i3 = 0;
            drawable = null;
            str = null;
            z2 = false;
            z3 = false;
            i4 = 0;
            drawable2 = null;
            drawable3 = null;
            drawable4 = null;
            nVar = null;
            str2 = null;
            z4 = false;
            observableField = null;
            bool = null;
            z5 = false;
            i5 = 0;
            textColor = null;
            str3 = null;
            str4 = null;
            drawable5 = null;
            str5 = null;
        }
        if ((j6 & 16384) != 0) {
            ObservableField observableField16 = q0Var != null ? q0Var.f55986f : observableField;
            str6 = str2;
            R(3, observableField16);
            if (observableField16 != null) {
                bool = (Boolean) observableField16.e();
            }
            zG = androidx.databinding.z.G(bool);
            if ((j6 & 12296) != 0) {
                j7 = zG ? j6 | 131072 : j6 | 65536;
            }
            j8 = j7 & 12298;
            if (j8 != 0) {
                if (z5) {
                    zG = true;
                }
                if (j8 != 0) {
                    if (zG) {
                        j9 = 2097152;
                    } else {
                        j9 = FileUtils.ONE_MB;
                    }
                    j7 |= j9;
                }
                if (zG) {
                    i7 = 8;
                } else {
                    i7 = 0;
                }
                i6 = i7;
            } else {
                i6 = 0;
            }
            if ((j7 & 12352) != 0) {
                this.w.setBackground(drawable);
            }
            if ((j7 & j5) != 0) {
                com.google.android.play.core.splitinstall.l.J(this.x, str, drawable2, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
            if ((j7 & 12290) != 0) {
                kotlin.jvm.internal.m.d(this.y, i3);
            }
            if ((j7 & j4) != 0) {
                this.z.setBackground(drawable3);
            }
            if ((j7 & 12296) != 0) {
                kotlin.jvm.internal.m.d(this.A, i2);
            }
            if ((j7 & 12304) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.b(this.A, z);
            }
            if ((j7 & 12288) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.u(this.A, nVar);
                com.facebook.appevents.c.z0(this.B, z3);
                com.facebook.appevents.c.z0(this.C, z2);
                androidx.compose.foundation.text.contextmenu.internal.z.P(this.F, drawable4, i4);
            }
            if ((j7 & 12320) != 0) {
                DLSLottieAnimationView dLSLottieAnimationView = this.A;
                dLSLottieAnimationView.getClass();
                dLSLottieAnimationView.setProgress(f2);
            }
            if ((j7 & 12289) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.v(this.A, str4, 0, 0, drawable5, str5, null, null, null, null, null, null);
            }
            if ((j7 & 13312) != 0) {
                com.google.android.play.core.splitinstall.l.J(this.I, str6, drawable2, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
            if ((j7 & j3) != 0) {
                if (androidx.databinding.z.p >= 4) {
                    str7 = str3;
                    this.D.setContentDescription(str7);
                } else {
                    str7 = str3;
                }
                com.bumptech.glide.d.y0(this.E, str7);
                com.bumptech.glide.d.y0(this.G, str7);
            }
            if ((j7 & 14336) != 0) {
                this.E.setTextColor(textColor);
            }
            if ((j7 & 12298) != 0) {
                kotlin.jvm.internal.m.d(this.F, i6);
            }
            if ((j7 & 12292) != 0) {
                this.G.setTextColor(i5);
            }
        }
        str6 = str2;
        zG = z4;
        j7 = j6;
        j8 = j7 & 12298;
        if (j8 != 0) {
            if (z5) {
                zG = true;
            }
            if (j8 != 0) {
                if (zG) {
                    j9 = 2097152;
                } else {
                    j9 = FileUtils.ONE_MB;
                }
                j7 |= j9;
            }
            if (zG) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            i6 = i7;
        } else {
            i6 = 0;
        }
        if ((j7 & 12352) != 0) {
            this.w.setBackground(drawable);
        }
        if ((j7 & j5) != 0) {
            com.google.android.play.core.splitinstall.l.J(this.x, str, drawable2, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j7 & 12290) != 0) {
            kotlin.jvm.internal.m.d(this.y, i3);
        }
        if ((j7 & j4) != 0) {
            this.z.setBackground(drawable3);
        }
        if ((j7 & 12296) != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        if ((j7 & 12304) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.b(this.A, z);
        }
        if ((j7 & 12288) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.u(this.A, nVar);
            com.facebook.appevents.c.z0(this.B, z3);
            com.facebook.appevents.c.z0(this.C, z2);
            androidx.compose.foundation.text.contextmenu.internal.z.P(this.F, drawable4, i4);
        }
        if ((j7 & 12320) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView2 = this.A;
            dLSLottieAnimationView2.getClass();
            dLSLottieAnimationView2.setProgress(f2);
        }
        if ((j7 & 12289) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.A, str4, 0, 0, drawable5, str5, null, null, null, null, null, null);
        }
        if ((j7 & 13312) != 0) {
            com.google.android.play.core.splitinstall.l.J(this.I, str6, drawable2, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j7 & j3) != 0) {
            if (androidx.databinding.z.p >= 4) {
                str7 = str3;
                this.D.setContentDescription(str7);
            } else {
                str7 = str3;
            }
            com.bumptech.glide.d.y0(this.E, str7);
            com.bumptech.glide.d.y0(this.G, str7);
        }
        if ((j7 & 14336) != 0) {
            this.E.setTextColor(textColor);
        }
        if ((j7 & 12298) != 0) {
            kotlin.jvm.internal.m.d(this.F, i6);
        }
        if ((j7 & 12292) != 0) {
            this.G.setTextColor(i5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 8192L;
        }
        C();
    }
}
