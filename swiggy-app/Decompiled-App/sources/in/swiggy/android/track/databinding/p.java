package in.swiggy.android.track.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.ui.view.ZoomableShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.track.views.ClippedOverflowLayout;
import in.swiggy.android.track.views.TopCropLottieAnimationView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends androidx.databinding.z {
    public static final SparseIntArray J;
    public final View A;
    public final ZoomableShapeableImageView B;
    public final TopCropLottieAnimationView C;
    public final ImageView D;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.k E;
    public final ImageView F;
    public o G;
    public o H;
    public long I;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final ClippedOverflowLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.image_spacing, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, J);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        ClippedOverflowLayout clippedOverflowLayout = (ClippedOverflowLayout) objArrX[3];
        View view2 = (View) objArrX[9];
        ZoomableShapeableImageView zoomableShapeableImageView = (ZoomableShapeableImageView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        TopCropLottieAnimationView topCropLottieAnimationView = (TopCropLottieAnimationView) objArrX[4];
        ImageView imageView = (ImageView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = clippedOverflowLayout;
        this.A = view2;
        this.B = zoomableShapeableImageView;
        this.C = topCropLottieAnimationView;
        this.D = imageView;
        this.I = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        clippedOverflowLayout.setTag(null);
        zoomableShapeableImageView.setTag(null);
        constraintLayout.setTag(null);
        topCropLottieAnimationView.setTag(null);
        ImageView imageView2 = (ImageView) objArrX[2];
        this.F = imageView2;
        imageView2.setTag(null);
        imageView.setTag(null);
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 512;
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
        this.E = (in.swiggy.android.track.v4.viewmodels.immersiveads.k) obj;
        synchronized (this) {
            this.I |= FileUtils.ONE_KB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0160  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166  */
    /* JADX WARN: Code duplicated, block: B:107:0x016d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0174  */
    /* JADX WARN: Code duplicated, block: B:110:0x017a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0184  */
    /* JADX WARN: Code duplicated, block: B:115:0x0187  */
    /* JADX WARN: Code duplicated, block: B:118:0x018e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0195  */
    /* JADX WARN: Code duplicated, block: B:122:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x019e  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01af  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01da  */
    /* JADX WARN: Code duplicated, block: B:146:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:69:0x0103  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0114  */
    /* JADX WARN: Code duplicated, block: B:77:0x011b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0126  */
    /* JADX WARN: Code duplicated, block: B:83:0x0129  */
    /* JADX WARN: Code duplicated, block: B:86:0x0130  */
    /* JADX WARN: Code duplicated, block: B:87:0x0137  */
    /* JADX WARN: Code duplicated, block: B:90:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x0143  */
    /* JADX WARN: Code duplicated, block: B:95:0x014a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0151  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        Drawable drawable;
        int i4;
        String str4;
        int i5;
        Boolean bool;
        Drawable drawable2;
        o oVar;
        o oVar2;
        Map map;
        int i6;
        String str5;
        int iF;
        Boolean bool2;
        long j7;
        Drawable drawableQ;
        int i7;
        Drawable drawableQ2;
        o oVar3;
        o oVar4;
        Map map2;
        String str6;
        int iF2;
        String str7;
        String str8;
        long j8;
        ObservableBoolean observableBoolean;
        boolean z;
        int i8;
        long j9;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        Float f3;
        ObservableField observableField4;
        Integer num;
        ObservableField observableField5;
        in.swiggy.android.widget.multisizemxn.item.d dVar;
        ObservableField observableField6;
        boolean zD;
        int i9;
        DlsTextView dlsTextView;
        long j10;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.k kVar = this.E;
        long j11 = 4095 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j11 != 0) {
            if ((j2 & 3073) == 0) {
                str5 = null;
            } else {
                ObservableField observableField7 = kVar != null ? kVar.B : null;
                R(0, observableField7);
                if (observableField7 != null) {
                    str5 = (String) observableField7.e();
                } else {
                    str5 = null;
                }
            }
            j3 = 3328;
            if ((j2 & 3074) != 0) {
                ObservableField observableField8 = kVar != null ? kVar.n : null;
                R(1, observableField8);
                iF = androidx.databinding.z.F(observableField8 != null ? (Integer) observableField8.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 3076) != 0) {
                ObservableField observableField9 = kVar != null ? kVar.w : null;
                j4 = 3200;
                R(2, observableField9);
                bool2 = observableField9 != null ? (Boolean) observableField9.e() : null;
                j7 = j2 & 3072;
                if (j7 != 0) {
                    if (kVar != null) {
                        oVar3 = this.G;
                        if (oVar3 == null) {
                            oVar3 = new o(1);
                            this.G = oVar3;
                        }
                        oVar3.b = kVar;
                        i7 = kVar.f67543j;
                        zD = kVar.d();
                        j5 = 3136;
                        oVar4 = this.H;
                        if (oVar4 == null) {
                            oVar4 = new o(0);
                            this.H = oVar4;
                        }
                        oVar4.b = kVar;
                    } else {
                        j5 = 3136;
                        i7 = 0;
                        zD = false;
                        oVar3 = null;
                        oVar4 = null;
                    }
                    if (j7 != 0) {
                        if (zD) {
                            j10 = 40960;
                        } else {
                            j10 = 20480;
                        }
                        j2 |= j10;
                    }
                    Context context = this.D.getContext();
                    if (zD) {
                        i9 = in.swiggy.android.track.i.immersive_top_gradient;
                    } else {
                        i9 = in.swiggy.android.track.i.immersive_top_gradient_light;
                    }
                    drawableQ2 = com.bumptech.glide.e.q(context, i9);
                    dlsTextView = this.y;
                    if (zD) {
                        drawableQ = com.bumptech.glide.e.q(dlsTextView.getContext(), in.swiggy.android.track.i.rounded_background_cta_light);
                    } else {
                        drawableQ = com.bumptech.glide.e.q(dlsTextView.getContext(), in.swiggy.android.track.i.rounded_background_cta_dark);
                    }
                } else {
                    j5 = 3136;
                    drawableQ = null;
                    i7 = 0;
                    drawableQ2 = null;
                    oVar3 = null;
                    oVar4 = null;
                }
                if ((j2 & 3584) != 0) {
                    if (kVar != null) {
                        dVar = (in.swiggy.android.widget.multisizemxn.item.d) kVar.C.getF87262a();
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        observableField6 = dVar.f75923i;
                    } else {
                        observableField6 = null;
                    }
                    j6 = 3104;
                    R(9, observableField6);
                    map2 = observableField6 != null ? (Map) observableField6.e() : null;
                    if ((j2 & 3080) == 0) {
                        str6 = null;
                    } else {
                        if (kVar != null) {
                            observableField5 = kVar.A;
                        } else {
                            observableField5 = null;
                        }
                        R(3, observableField5);
                        if (observableField5 != null) {
                            str6 = (String) observableField5.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & 3088) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.f67546m;
                        } else {
                            observableField4 = null;
                        }
                        R(4, observableField4);
                        if (observableField4 != null) {
                            num = (Integer) observableField4.e();
                        } else {
                            num = null;
                        }
                        iF2 = androidx.databinding.z.F(num);
                    } else {
                        iF2 = 0;
                    }
                    if ((j2 & j6) == 0) {
                        if (kVar != null) {
                            observableField3 = kVar.f67545l;
                        } else {
                            observableField3 = null;
                        }
                        R(5, observableField3);
                        if (observableField3 != null) {
                            f3 = (Float) observableField3.e();
                        } else {
                            f3 = null;
                        }
                        fD = androidx.databinding.z.D(f3);
                    }
                    if ((j2 & j5) == 0) {
                        str7 = null;
                    } else {
                        if (kVar != null) {
                            observableField2 = kVar.x;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str7 = (String) observableField2.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        str8 = null;
                    } else {
                        if (kVar != null) {
                            observableField = kVar.D;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str8 = (String) observableField.e();
                        } else {
                            str8 = null;
                        }
                    }
                    j8 = j2 & 3328;
                    if (j8 != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.f67544k;
                        } else {
                            observableBoolean = null;
                        }
                        String str9 = str7;
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (j8 != 0) {
                            if (z) {
                                j9 = 655360;
                            } else {
                                j9 = 327680;
                            }
                            j2 |= j9;
                        }
                        if (z) {
                            i8 = 0;
                        } else {
                            i8 = 8;
                        }
                        int i10 = z ? 8 : 0;
                        int i11 = i7;
                        str3 = str8;
                        i3 = i8;
                        map = map2;
                        oVar = oVar3;
                        bool = bool2;
                        i5 = iF2;
                        i4 = i11;
                        i2 = i10;
                        str = str6;
                        oVar2 = oVar4;
                        drawable2 = drawableQ2;
                        f2 = fD;
                        i6 = iF;
                        str4 = str5;
                        drawable = drawableQ;
                        str2 = str9;
                    } else {
                        String str10 = str7;
                        map = map2;
                        str = str6;
                        i2 = 0;
                        oVar = oVar3;
                        oVar2 = oVar4;
                        bool = bool2;
                        drawable2 = drawableQ2;
                        f2 = fD;
                        i5 = iF2;
                        i6 = iF;
                        i4 = i7;
                        str4 = str5;
                        str3 = str8;
                        drawable = drawableQ;
                        str2 = str10;
                        i3 = 0;
                    }
                } else {
                    j6 = 3104;
                }
                if ((j2 & 3080) == 0) {
                    str6 = null;
                } else {
                    if (kVar != null) {
                        observableField5 = kVar.A;
                    } else {
                        observableField5 = null;
                    }
                    R(3, observableField5);
                    if (observableField5 != null) {
                        str6 = (String) observableField5.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3088) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.f67546m;
                    } else {
                        observableField4 = null;
                    }
                    R(4, observableField4);
                    if (observableField4 != null) {
                        num = (Integer) observableField4.e();
                    } else {
                        num = null;
                    }
                    iF2 = androidx.databinding.z.F(num);
                } else {
                    iF2 = 0;
                }
                if ((j2 & j6) == 0) {
                    if (kVar != null) {
                        observableField3 = kVar.f67545l;
                    } else {
                        observableField3 = null;
                    }
                    R(5, observableField3);
                    if (observableField3 != null) {
                        f3 = (Float) observableField3.e();
                    } else {
                        f3 = null;
                    }
                    fD = androidx.databinding.z.D(f3);
                }
                if ((j2 & j5) == 0) {
                    str7 = null;
                } else {
                    if (kVar != null) {
                        observableField2 = kVar.x;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str7 = (String) observableField2.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    str8 = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.D;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str8 = (String) observableField.e();
                    } else {
                        str8 = null;
                    }
                }
                j8 = j2 & 3328;
                if (j8 != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.f67544k;
                    } else {
                        observableBoolean = null;
                    }
                    String str11 = str7;
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j8 != 0) {
                        if (z) {
                            j9 = 655360;
                        } else {
                            j9 = 327680;
                        }
                        j2 |= j9;
                    }
                    if (z) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                    if (z) {
                    }
                    int i12 = i7;
                    str3 = str8;
                    i3 = i8;
                    map = map2;
                    oVar = oVar3;
                    bool = bool2;
                    i5 = iF2;
                    i4 = i12;
                    i2 = i10;
                    str = str6;
                    oVar2 = oVar4;
                    drawable2 = drawableQ2;
                    f2 = fD;
                    i6 = iF;
                    str4 = str5;
                    drawable = drawableQ;
                    str2 = str11;
                } else {
                    String str12 = str7;
                    map = map2;
                    str = str6;
                    i2 = 0;
                    oVar = oVar3;
                    oVar2 = oVar4;
                    bool = bool2;
                    drawable2 = drawableQ2;
                    f2 = fD;
                    i5 = iF2;
                    i6 = iF;
                    i4 = i7;
                    str4 = str5;
                    str3 = str8;
                    drawable = drawableQ;
                    str2 = str12;
                    i3 = 0;
                }
            } else {
                j4 = 3200;
            }
            j7 = j2 & 3072;
            if (j7 != 0) {
                if (kVar != null) {
                    oVar3 = this.G;
                    if (oVar3 == null) {
                        oVar3 = new o(1);
                        this.G = oVar3;
                    }
                    oVar3.b = kVar;
                    i7 = kVar.f67543j;
                    zD = kVar.d();
                    j5 = 3136;
                    oVar4 = this.H;
                    if (oVar4 == null) {
                        oVar4 = new o(0);
                        this.H = oVar4;
                    }
                    oVar4.b = kVar;
                } else {
                    j5 = 3136;
                    i7 = 0;
                    zD = false;
                    oVar3 = null;
                    oVar4 = null;
                }
                if (j7 != 0) {
                    if (zD) {
                        j10 = 40960;
                    } else {
                        j10 = 20480;
                    }
                    j2 |= j10;
                }
                Context context2 = this.D.getContext();
                if (zD) {
                    i9 = in.swiggy.android.track.i.immersive_top_gradient;
                } else {
                    i9 = in.swiggy.android.track.i.immersive_top_gradient_light;
                }
                drawableQ2 = com.bumptech.glide.e.q(context2, i9);
                dlsTextView = this.y;
                if (zD) {
                    drawableQ = com.bumptech.glide.e.q(dlsTextView.getContext(), in.swiggy.android.track.i.rounded_background_cta_light);
                } else {
                    drawableQ = com.bumptech.glide.e.q(dlsTextView.getContext(), in.swiggy.android.track.i.rounded_background_cta_dark);
                }
            } else {
                j5 = 3136;
                drawableQ = null;
                i7 = 0;
                drawableQ2 = null;
                oVar3 = null;
                oVar4 = null;
            }
            if ((j2 & 3584) != 0) {
                if (kVar != null) {
                    dVar = (in.swiggy.android.widget.multisizemxn.item.d) kVar.C.getF87262a();
                } else {
                    dVar = null;
                }
                if (dVar != null) {
                    observableField6 = dVar.f75923i;
                } else {
                    observableField6 = null;
                }
                j6 = 3104;
                R(9, observableField6);
                if (observableField6 != null) {
                }
                if ((j2 & 3080) == 0) {
                    str6 = null;
                } else {
                    if (kVar != null) {
                        observableField5 = kVar.A;
                    } else {
                        observableField5 = null;
                    }
                    R(3, observableField5);
                    if (observableField5 != null) {
                        str6 = (String) observableField5.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 3088) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.f67546m;
                    } else {
                        observableField4 = null;
                    }
                    R(4, observableField4);
                    if (observableField4 != null) {
                        num = (Integer) observableField4.e();
                    } else {
                        num = null;
                    }
                    iF2 = androidx.databinding.z.F(num);
                } else {
                    iF2 = 0;
                }
                if ((j2 & j6) == 0) {
                    if (kVar != null) {
                        observableField3 = kVar.f67545l;
                    } else {
                        observableField3 = null;
                    }
                    R(5, observableField3);
                    if (observableField3 != null) {
                        f3 = (Float) observableField3.e();
                    } else {
                        f3 = null;
                    }
                    fD = androidx.databinding.z.D(f3);
                }
                if ((j2 & j5) == 0) {
                    str7 = null;
                } else {
                    if (kVar != null) {
                        observableField2 = kVar.x;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str7 = (String) observableField2.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    str8 = null;
                } else {
                    if (kVar != null) {
                        observableField = kVar.D;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str8 = (String) observableField.e();
                    } else {
                        str8 = null;
                    }
                }
                j8 = j2 & 3328;
                if (j8 != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.f67544k;
                    } else {
                        observableBoolean = null;
                    }
                    String str13 = str7;
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j8 != 0) {
                        if (z) {
                            j9 = 655360;
                        } else {
                            j9 = 327680;
                        }
                        j2 |= j9;
                    }
                    if (z) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                    if (z) {
                    }
                    int i13 = i7;
                    str3 = str8;
                    i3 = i8;
                    map = map2;
                    oVar = oVar3;
                    bool = bool2;
                    i5 = iF2;
                    i4 = i13;
                    i2 = i10;
                    str = str6;
                    oVar2 = oVar4;
                    drawable2 = drawableQ2;
                    f2 = fD;
                    i6 = iF;
                    str4 = str5;
                    drawable = drawableQ;
                    str2 = str13;
                } else {
                    String str14 = str7;
                    map = map2;
                    str = str6;
                    i2 = 0;
                    oVar = oVar3;
                    oVar2 = oVar4;
                    bool = bool2;
                    drawable2 = drawableQ2;
                    f2 = fD;
                    i5 = iF2;
                    i6 = iF;
                    i4 = i7;
                    str4 = str5;
                    str3 = str8;
                    drawable = drawableQ;
                    str2 = str14;
                    i3 = 0;
                }
            } else {
                j6 = 3104;
            }
            if ((j2 & 3080) == 0) {
                str6 = null;
            } else {
                if (kVar != null) {
                    observableField5 = kVar.A;
                } else {
                    observableField5 = null;
                }
                R(3, observableField5);
                if (observableField5 != null) {
                    str6 = (String) observableField5.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 3088) != 0) {
                if (kVar != null) {
                    observableField4 = kVar.f67546m;
                } else {
                    observableField4 = null;
                }
                R(4, observableField4);
                if (observableField4 != null) {
                    num = (Integer) observableField4.e();
                } else {
                    num = null;
                }
                iF2 = androidx.databinding.z.F(num);
            } else {
                iF2 = 0;
            }
            if ((j2 & j6) == 0) {
                if (kVar != null) {
                    observableField3 = kVar.f67545l;
                } else {
                    observableField3 = null;
                }
                R(5, observableField3);
                if (observableField3 != null) {
                    f3 = (Float) observableField3.e();
                } else {
                    f3 = null;
                }
                fD = androidx.databinding.z.D(f3);
            }
            if ((j2 & j5) == 0) {
                str7 = null;
            } else {
                if (kVar != null) {
                    observableField2 = kVar.x;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    str7 = (String) observableField2.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & j4) == 0) {
                str8 = null;
            } else {
                if (kVar != null) {
                    observableField = kVar.D;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    str8 = (String) observableField.e();
                } else {
                    str8 = null;
                }
            }
            j8 = j2 & 3328;
            if (j8 != 0) {
                if (kVar != null) {
                    observableBoolean = kVar.f67544k;
                } else {
                    observableBoolean = null;
                }
                String str15 = str7;
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j8 != 0) {
                    if (z) {
                        j9 = 655360;
                    } else {
                        j9 = 327680;
                    }
                    j2 |= j9;
                }
                if (z) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                if (z) {
                }
                int i14 = i7;
                str3 = str8;
                i3 = i8;
                map = map2;
                oVar = oVar3;
                bool = bool2;
                i5 = iF2;
                i4 = i14;
                i2 = i10;
                str = str6;
                oVar2 = oVar4;
                drawable2 = drawableQ2;
                f2 = fD;
                i6 = iF;
                str4 = str5;
                drawable = drawableQ;
                str2 = str15;
            } else {
                String str16 = str7;
                map = map2;
                str = str6;
                i2 = 0;
                oVar = oVar3;
                oVar2 = oVar4;
                bool = bool2;
                drawable2 = drawableQ2;
                f2 = fD;
                i5 = iF2;
                i6 = iF;
                i4 = i7;
                str4 = str5;
                str3 = str8;
                drawable = drawableQ;
                str2 = str16;
                i3 = 0;
            }
        } else {
            j3 = 3328;
            j4 = 3200;
            j5 = 3136;
            j6 = 3104;
            j2 = j2;
            f2 = 0.0f;
            i2 = 0;
            str = null;
            i3 = 0;
            str2 = null;
            str3 = null;
            drawable = null;
            i4 = 0;
            str4 = null;
            i5 = 0;
            bool = null;
            drawable2 = null;
            oVar = null;
            oVar2 = null;
            map = null;
            i6 = 0;
        }
        if ((j2 & 3080) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
            kotlin.jvm.internal.m.d(this.x, i2);
            kotlin.jvm.internal.m.d(this.y, i3);
            kotlin.jvm.internal.m.d(this.B, i2);
        }
        if ((j2 & j6) != 0) {
            kotlin.jvm.internal.m.e0(this.x, f2);
            kotlin.jvm.internal.m.e0(this.y, f2);
        }
        if ((j2 & 3072) != 0) {
            com.facebook.appevents.c.o0(this.x, oVar);
            this.y.setBackground(drawable);
            com.facebook.appevents.c.o0(this.y, oVar);
            in.swiggy.android.widgetlist.menufooter.di.a.N(this.y, i4);
            com.facebook.appevents.c.o0(this.z, oVar2);
            this.D.setImageDrawable(drawable2);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if ((j2 & 3073) != 0) {
            ZoomableShapeableImageView zoomableShapeableImageView = this.B;
            com.google.android.play.core.splitinstall.l.J(zoomableShapeableImageView, str4, com.bumptech.glide.e.q(zoomableShapeableImageView.getContext(), in.swiggy.android.track.i.bg_circle_gray), BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & 3076) != 0) {
            TopCropLottieAnimationView topCropLottieAnimationView = this.C;
            topCropLottieAnimationView.getClass();
            boolean zE = Intrinsics.e(bool, Boolean.TRUE);
            com.airbnb.lottie.x xVar = topCropLottieAnimationView.f13953e;
            if (zE) {
                if (!xVar.l()) {
                    topCropLottieAnimationView.j();
                }
            } else if (xVar.l()) {
                topCropLottieAnimationView.i();
            }
        }
        if ((j2 & j5) != 0) {
            TopCropLottieAnimationView topCropLottieAnimationView2 = this.C;
            topCropLottieAnimationView2.getClass();
            if (str2 != null && str2.length() != 0) {
                Object tag = topCropLottieAnimationView2.getTag(in.swiggy.android.track.j.lottie_play_once_tag);
                Boolean bool3 = tag instanceof Boolean ? (Boolean) tag : null;
                if (!(bool3 != null ? bool3.booleanValue() : false)) {
                    topCropLottieAnimationView2.getViewTreeObserver().addOnPreDrawListener(new androidx.core.splashscreen.b(5, topCropLottieAnimationView2, str2));
                }
            }
        }
        if ((j2 & 3584) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.x(this.C, map);
        }
        if ((j2 & 3088) != 0) {
            com.facebook.appevents.c.k0(this.F, i5);
        }
        if ((j2 & 3074) != 0) {
            com.facebook.appevents.c.k0(this.D, i6);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 2048L;
        }
        C();
    }
}
