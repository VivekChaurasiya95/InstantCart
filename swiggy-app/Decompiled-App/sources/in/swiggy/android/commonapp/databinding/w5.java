package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commonsui.viewpager.InstaDotPageIndicator;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.feature.dbbpopup.view.PopupFrame;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class w5 extends androidx.databinding.z {
    public static final /* synthetic */ int J = 0;
    public final DLSLottieAnimationView A;
    public final FrameLayout B;
    public final InstaDotPageIndicator C;
    public final PopupFrame D;
    public final ViewPager2 E;
    public final ShimmerFrameLayout F;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.d G;
    public Float H;
    public long I;
    public final DlsIcon w;
    public final DlsIcon x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    /* JADX WARN: Illegal instructions before constructor call */
    public w5(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 11, null, null);
        View view = viewArr[0];
        DlsIcon dlsIcon = (DlsIcon) objArrY[4];
        DlsIcon dlsIcon2 = (DlsIcon) objArrY[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrY[10];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrY[6];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrY[7];
        FrameLayout frameLayout = (FrameLayout) objArrY[3];
        InstaDotPageIndicator instaDotPageIndicator = (InstaDotPageIndicator) objArrY[9];
        PopupFrame popupFrame = (PopupFrame) objArrY[1];
        ViewPager2 viewPager2 = (ViewPager2) objArrY[2];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrY[8];
        super(11, view, gVar);
        this.w = dlsIcon;
        this.x = dlsIcon2;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = dLSLottieAnimationView;
        this.B = frameLayout;
        this.C = instaDotPageIndicator;
        this.D = popupFrame;
        this.E = viewPager2;
        this.F = shimmerFrameLayout;
        this.I = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        ((ConstraintLayout) objArrY[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        L(viewArr);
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
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_KB;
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
            a0((in.swiggy.android.feature.dbbpopup.view.viewmodel.d) obj);
            return true;
        }
        if (123 != i2) {
            return false;
        }
        Z((Float) obj);
        return true;
    }

    public final void Z(Float f2) {
        this.H = f2;
        synchronized (this) {
            this.I |= 4096;
        }
        c(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        C();
    }

    public final void a0(in.swiggy.android.feature.dbbpopup.view.viewmodel.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.I |= 2048;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0170  */
    /* JADX WARN: Code duplicated, block: B:102:0x0177  */
    /* JADX WARN: Code duplicated, block: B:104:0x017b  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0182  */
    /* JADX WARN: Code duplicated, block: B:108:0x0191  */
    /* JADX WARN: Code duplicated, block: B:112:0x019e  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01db  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:143:0x0227  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0114  */
    /* JADX WARN: Code duplicated, block: B:68:0x011c  */
    /* JADX WARN: Code duplicated, block: B:69:0x011f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x012a  */
    /* JADX WARN: Code duplicated, block: B:76:0x012f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0138  */
    /* JADX WARN: Code duplicated, block: B:80:0x013b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x014b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0154  */
    /* JADX WARN: Code duplicated, block: B:91:0x0157  */
    /* JADX WARN: Code duplicated, block: B:95:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0162  */
    /* JADX WARN: Code duplicated, block: B:98:0x0167  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        Boolean bool;
        String str;
        IconColor iconColor;
        String str2;
        Icon icon;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.a aVar;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.a aVar2;
        ObservableField observableField;
        in.swiggy.android.dls.imageloading.g gVar2;
        String str3;
        in.swiggy.android.dls.imageloading.h hVar2;
        float f2;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        float f5;
        float f6;
        Float f7;
        in.swiggy.android.dls.imageloading.h hVar3;
        boolean z4;
        boolean z5;
        int i7;
        boolean z6;
        float fD;
        String str4;
        ObservableField observableField2;
        int i8;
        int i9;
        float f8;
        float f9;
        float f10;
        float fD2;
        float f11;
        ObservableInt observableInt;
        ObservableField observableField3;
        ObservableField observableField4;
        Float f12;
        ObservableField observableField5;
        in.swiggy.android.feature.dbbpopup.datamodel.g gVar3;
        in.swiggy.android.dls.imageloading.e eVar;
        ObservableFloat observableFloat;
        ObservableFloat observableFloat2;
        ObservableInt observableInt2;
        ObservableField observableField6;
        ObservableField observableField7;
        Float f13;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.d dVar = this.G;
        Float f14 = this.H;
        if ((12287 & j2) != 0) {
            if ((j2 & 10240) != 0) {
                if (dVar != null) {
                    aVar2 = dVar.w;
                    j4 = 11264;
                    iconColor = dVar.q;
                    icon = dVar.p;
                    j5 = 10752;
                    str2 = dVar.t;
                    gVar = dVar.v;
                    j6 = 10496;
                    z4 = dVar.s;
                    z5 = dVar.o;
                    j7 = 10368;
                    i7 = dVar.n;
                    i2 = dVar.f48447m;
                    aVar = dVar.r;
                    hVar = dVar.u;
                } else {
                    j4 = 11264;
                    j5 = 10752;
                    j6 = 10496;
                    j7 = 10368;
                    aVar = null;
                    hVar = null;
                    aVar2 = null;
                    iconColor = null;
                    icon = null;
                    str2 = null;
                    gVar = null;
                    z4 = false;
                    z5 = false;
                    i7 = 0;
                    i2 = 0;
                }
                z6 = (!z5) & (!z4);
            } else {
                j4 = 11264;
                j5 = 10752;
                j6 = 10496;
                j7 = 10368;
                aVar = null;
                hVar = null;
                aVar2 = null;
                iconColor = null;
                icon = null;
                str2 = null;
                gVar = null;
                z4 = false;
                z5 = false;
                i7 = 0;
                i2 = 0;
                z6 = false;
            }
            if ((j2 & 10241) != 0) {
                j3 = j2;
                ObservableInt observableInt3 = dVar != null ? dVar.f48446l : null;
                R(0, observableInt3);
                int i10 = observableInt3 != null ? observableInt3.b : 0;
                if ((j3 & 10242) != 0) {
                    if (dVar != null) {
                        observableField7 = dVar.f48443i;
                    } else {
                        observableField7 = null;
                    }
                    R(1, observableField7);
                    if (observableField7 != null) {
                        f13 = (Float) observableField7.e();
                    } else {
                        f13 = null;
                    }
                    fD = androidx.databinding.z.D(f13);
                } else {
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j3 & 10244) != 0) {
                    if (dVar != null) {
                        observableField6 = dVar.f48439e;
                    } else {
                        observableField6 = null;
                    }
                    f4 = fD;
                    R(2, observableField6);
                    if (observableField6 != null) {
                        str4 = (String) observableField6.e();
                    }
                    if ((j3 & 10248) != 0) {
                        if (dVar != null) {
                            observableField2 = dVar.f48444j;
                        } else {
                            observableField2 = null;
                        }
                        str = str4;
                        R(3, observableField2);
                        if (observableField2 != null) {
                        }
                    } else {
                        str = str4;
                        observableField2 = null;
                    }
                    if ((j3 & 10256) != 0) {
                        if (dVar != null) {
                            observableInt2 = dVar.f48440f;
                        } else {
                            observableInt2 = null;
                        }
                        observableField = observableField2;
                        R(4, observableInt2);
                        i8 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j3 & 10272) != 0) {
                            if (dVar != null) {
                                observableFloat2 = dVar.f48437c;
                            } else {
                                observableFloat2 = null;
                            }
                            i9 = i8;
                            R(5, observableFloat2);
                            if (observableFloat2 != null) {
                                f8 = observableFloat2.b;
                            }
                            if ((j3 & 10304) != 0) {
                                if (dVar != null) {
                                    observableFloat = dVar.b;
                                } else {
                                    observableFloat = null;
                                }
                                f9 = f8;
                                R(6, observableFloat);
                                if (observableFloat != null) {
                                    f10 = observableFloat.b;
                                }
                                if ((j3 & j7) != 0) {
                                    if (dVar != null) {
                                        observableField5 = dVar.f48438d;
                                    } else {
                                        observableField5 = null;
                                    }
                                    f2 = f10;
                                    R(7, observableField5);
                                    if (observableField5 != null) {
                                        gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                                    } else {
                                        gVar3 = null;
                                    }
                                    if (gVar3 != null) {
                                        eVar = gVar3.f48328d;
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null) {
                                        String str5 = eVar.f45173a;
                                        in.swiggy.android.dls.imageloading.h hVar4 = eVar.b;
                                        gVar2 = eVar.f45174c;
                                        hVar2 = hVar4;
                                        str3 = str5;
                                    }
                                    if ((j3 & j6) != 0) {
                                        if (dVar != null) {
                                            observableField4 = dVar.f48445k;
                                        } else {
                                            observableField4 = null;
                                        }
                                        R(8, observableField4);
                                        if (observableField4 != null) {
                                            f12 = (Float) observableField4.e();
                                        } else {
                                            f12 = null;
                                        }
                                        fD2 = androidx.databinding.z.D(f12);
                                    } else {
                                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    }
                                    if ((j3 & j5) != 0) {
                                        if (dVar != null) {
                                            observableField3 = dVar.f48442h;
                                        } else {
                                            observableField3 = null;
                                        }
                                        f11 = fD2;
                                        R(9, observableField3);
                                        if (observableField3 != null) {
                                            bool = (Boolean) observableField3.e();
                                        }
                                        if ((j3 & j4) == 0) {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        } else {
                                            if (dVar != null) {
                                                observableInt = dVar.f48441g;
                                            } else {
                                                observableInt = null;
                                            }
                                            R(10, observableInt);
                                            if (observableInt != null) {
                                                int i11 = observableInt.b;
                                                int i12 = i9;
                                                i5 = i11;
                                                i4 = i12;
                                                z2 = z5;
                                                i3 = i7;
                                                z = z6;
                                                z3 = z4;
                                            } else {
                                                z2 = z5;
                                                i3 = i7;
                                                z = z6;
                                                z3 = z4;
                                                i4 = i9;
                                                i5 = 0;
                                            }
                                        }
                                        f5 = f9;
                                        i6 = i10;
                                        f3 = f11;
                                    } else {
                                        f11 = fD2;
                                    }
                                    bool = null;
                                    if ((j3 & j4) == 0) {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    } else {
                                        if (dVar != null) {
                                            observableInt = dVar.f48441g;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(10, observableInt);
                                        if (observableInt != null) {
                                            int i13 = observableInt.b;
                                            int i14 = i9;
                                            i5 = i13;
                                            i4 = i14;
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                        } else {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        }
                                    }
                                    f5 = f9;
                                    i6 = i10;
                                    f3 = f11;
                                } else {
                                    f2 = f10;
                                }
                                gVar2 = null;
                                str3 = null;
                                hVar2 = null;
                                if ((j3 & j6) != 0) {
                                    if (dVar != null) {
                                        observableField4 = dVar.f48445k;
                                    } else {
                                        observableField4 = null;
                                    }
                                    R(8, observableField4);
                                    if (observableField4 != null) {
                                        f12 = (Float) observableField4.e();
                                    } else {
                                        f12 = null;
                                    }
                                    fD2 = androidx.databinding.z.D(f12);
                                } else {
                                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if ((j3 & j5) != 0) {
                                    if (dVar != null) {
                                        observableField3 = dVar.f48442h;
                                    } else {
                                        observableField3 = null;
                                    }
                                    f11 = fD2;
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        bool = (Boolean) observableField3.e();
                                    }
                                    if ((j3 & j4) == 0) {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    } else {
                                        if (dVar != null) {
                                            observableInt = dVar.f48441g;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(10, observableInt);
                                        if (observableInt != null) {
                                            int i15 = observableInt.b;
                                            int i16 = i9;
                                            i5 = i15;
                                            i4 = i16;
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                        } else {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        }
                                    }
                                    f5 = f9;
                                    i6 = i10;
                                    f3 = f11;
                                } else {
                                    f11 = fD2;
                                }
                                bool = null;
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i17 = observableInt.b;
                                        int i18 = i9;
                                        i5 = i17;
                                        i4 = i18;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f9 = f8;
                            }
                            f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if ((j3 & j7) != 0) {
                                if (dVar != null) {
                                    observableField5 = dVar.f48438d;
                                } else {
                                    observableField5 = null;
                                }
                                f2 = f10;
                                R(7, observableField5);
                                if (observableField5 != null) {
                                    gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                                } else {
                                    gVar3 = null;
                                }
                                if (gVar3 != null) {
                                    eVar = gVar3.f48328d;
                                } else {
                                    eVar = null;
                                }
                                if (eVar != null) {
                                    String str6 = eVar.f45173a;
                                    in.swiggy.android.dls.imageloading.h hVar5 = eVar.b;
                                    gVar2 = eVar.f45174c;
                                    hVar2 = hVar5;
                                    str3 = str6;
                                }
                                if ((j3 & j6) != 0) {
                                    if (dVar != null) {
                                        observableField4 = dVar.f48445k;
                                    } else {
                                        observableField4 = null;
                                    }
                                    R(8, observableField4);
                                    if (observableField4 != null) {
                                        f12 = (Float) observableField4.e();
                                    } else {
                                        f12 = null;
                                    }
                                    fD2 = androidx.databinding.z.D(f12);
                                } else {
                                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if ((j3 & j5) != 0) {
                                    if (dVar != null) {
                                        observableField3 = dVar.f48442h;
                                    } else {
                                        observableField3 = null;
                                    }
                                    f11 = fD2;
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        bool = (Boolean) observableField3.e();
                                    }
                                    if ((j3 & j4) == 0) {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    } else {
                                        if (dVar != null) {
                                            observableInt = dVar.f48441g;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(10, observableInt);
                                        if (observableInt != null) {
                                            int i19 = observableInt.b;
                                            int i110 = i9;
                                            i5 = i19;
                                            i4 = i110;
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                        } else {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        }
                                    }
                                    f5 = f9;
                                    i6 = i10;
                                    f3 = f11;
                                } else {
                                    f11 = fD2;
                                }
                                bool = null;
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111 = observableInt.b;
                                        int i112 = i9;
                                        i5 = i111;
                                        i4 = i112;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f2 = f10;
                            }
                            gVar2 = null;
                            str3 = null;
                            hVar2 = null;
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i113 = observableInt.b;
                                        int i114 = i9;
                                        i5 = i113;
                                        i4 = i114;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i115 = observableInt.b;
                                    int i116 = i9;
                                    i5 = i115;
                                    i4 = i116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            i9 = i8;
                        }
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j3 & 10304) != 0) {
                            if (dVar != null) {
                                observableFloat = dVar.b;
                            } else {
                                observableFloat = null;
                            }
                            f9 = f8;
                            R(6, observableFloat);
                            if (observableFloat != null) {
                                f10 = observableFloat.b;
                            }
                            if ((j3 & j7) != 0) {
                                if (dVar != null) {
                                    observableField5 = dVar.f48438d;
                                } else {
                                    observableField5 = null;
                                }
                                f2 = f10;
                                R(7, observableField5);
                                if (observableField5 != null) {
                                    gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                                } else {
                                    gVar3 = null;
                                }
                                if (gVar3 != null) {
                                    eVar = gVar3.f48328d;
                                } else {
                                    eVar = null;
                                }
                                if (eVar != null) {
                                    String str7 = eVar.f45173a;
                                    in.swiggy.android.dls.imageloading.h hVar6 = eVar.b;
                                    gVar2 = eVar.f45174c;
                                    hVar2 = hVar6;
                                    str3 = str7;
                                }
                                if ((j3 & j6) != 0) {
                                    if (dVar != null) {
                                        observableField4 = dVar.f48445k;
                                    } else {
                                        observableField4 = null;
                                    }
                                    R(8, observableField4);
                                    if (observableField4 != null) {
                                        f12 = (Float) observableField4.e();
                                    } else {
                                        f12 = null;
                                    }
                                    fD2 = androidx.databinding.z.D(f12);
                                } else {
                                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if ((j3 & j5) != 0) {
                                    if (dVar != null) {
                                        observableField3 = dVar.f48442h;
                                    } else {
                                        observableField3 = null;
                                    }
                                    f11 = fD2;
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        bool = (Boolean) observableField3.e();
                                    }
                                    if ((j3 & j4) == 0) {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    } else {
                                        if (dVar != null) {
                                            observableInt = dVar.f48441g;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(10, observableInt);
                                        if (observableInt != null) {
                                            int i117 = observableInt.b;
                                            int i118 = i9;
                                            i5 = i117;
                                            i4 = i118;
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                        } else {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        }
                                    }
                                    f5 = f9;
                                    i6 = i10;
                                    f3 = f11;
                                } else {
                                    f11 = fD2;
                                }
                                bool = null;
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i119 = observableInt.b;
                                        int i1110 = i9;
                                        i5 = i119;
                                        i4 = i1110;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f2 = f10;
                            }
                            gVar2 = null;
                            str3 = null;
                            hVar2 = null;
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i1111 = observableInt.b;
                                        int i1112 = i9;
                                        i5 = i1111;
                                        i4 = i1112;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1113 = observableInt.b;
                                    int i1114 = i9;
                                    i5 = i1113;
                                    i4 = i1114;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f9 = f8;
                        }
                        f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str8 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar7 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar7;
                                str3 = str8;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i1115 = observableInt.b;
                                        int i1116 = i9;
                                        i5 = i1115;
                                        i4 = i1116;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1117 = observableInt.b;
                                    int i1118 = i9;
                                    i5 = i1117;
                                    i4 = i1118;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1119 = observableInt.b;
                                    int i11110 = i9;
                                    i5 = i1119;
                                    i4 = i11110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111 = observableInt.b;
                                int i11112 = i9;
                                i5 = i11111;
                                i4 = i11112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        observableField = observableField2;
                    }
                    if ((j3 & 10272) != 0) {
                        if (dVar != null) {
                            observableFloat2 = dVar.f48437c;
                        } else {
                            observableFloat2 = null;
                        }
                        i9 = i8;
                        R(5, observableFloat2);
                        if (observableFloat2 != null) {
                            f8 = observableFloat2.b;
                        }
                        if ((j3 & 10304) != 0) {
                            if (dVar != null) {
                                observableFloat = dVar.b;
                            } else {
                                observableFloat = null;
                            }
                            f9 = f8;
                            R(6, observableFloat);
                            if (observableFloat != null) {
                                f10 = observableFloat.b;
                            }
                            if ((j3 & j7) != 0) {
                                if (dVar != null) {
                                    observableField5 = dVar.f48438d;
                                } else {
                                    observableField5 = null;
                                }
                                f2 = f10;
                                R(7, observableField5);
                                if (observableField5 != null) {
                                    gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                                } else {
                                    gVar3 = null;
                                }
                                if (gVar3 != null) {
                                    eVar = gVar3.f48328d;
                                } else {
                                    eVar = null;
                                }
                                if (eVar != null) {
                                    String str9 = eVar.f45173a;
                                    in.swiggy.android.dls.imageloading.h hVar8 = eVar.b;
                                    gVar2 = eVar.f45174c;
                                    hVar2 = hVar8;
                                    str3 = str9;
                                }
                                if ((j3 & j6) != 0) {
                                    if (dVar != null) {
                                        observableField4 = dVar.f48445k;
                                    } else {
                                        observableField4 = null;
                                    }
                                    R(8, observableField4);
                                    if (observableField4 != null) {
                                        f12 = (Float) observableField4.e();
                                    } else {
                                        f12 = null;
                                    }
                                    fD2 = androidx.databinding.z.D(f12);
                                } else {
                                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if ((j3 & j5) != 0) {
                                    if (dVar != null) {
                                        observableField3 = dVar.f48442h;
                                    } else {
                                        observableField3 = null;
                                    }
                                    f11 = fD2;
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        bool = (Boolean) observableField3.e();
                                    }
                                    if ((j3 & j4) == 0) {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    } else {
                                        if (dVar != null) {
                                            observableInt = dVar.f48441g;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(10, observableInt);
                                        if (observableInt != null) {
                                            int i11113 = observableInt.b;
                                            int i11114 = i9;
                                            i5 = i11113;
                                            i4 = i11114;
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                        } else {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        }
                                    }
                                    f5 = f9;
                                    i6 = i10;
                                    f3 = f11;
                                } else {
                                    f11 = fD2;
                                }
                                bool = null;
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i11115 = observableInt.b;
                                        int i11116 = i9;
                                        i5 = i11115;
                                        i4 = i11116;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f2 = f10;
                            }
                            gVar2 = null;
                            str3 = null;
                            hVar2 = null;
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i11117 = observableInt.b;
                                        int i11118 = i9;
                                        i5 = i11117;
                                        i4 = i11118;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i11119 = observableInt.b;
                                    int i111110 = i9;
                                    i5 = i11119;
                                    i4 = i111110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f9 = f8;
                        }
                        f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str10 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar9 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar9;
                                str3 = str10;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111111 = observableInt.b;
                                        int i111112 = i9;
                                        i5 = i111111;
                                        i4 = i111112;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111113 = observableInt.b;
                                    int i111114 = i9;
                                    i5 = i111113;
                                    i4 = i111114;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111115 = observableInt.b;
                                    int i111116 = i9;
                                    i5 = i111115;
                                    i4 = i111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111117 = observableInt.b;
                                int i111118 = i9;
                                i5 = i111117;
                                i4 = i111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        i9 = i8;
                    }
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & 10304) != 0) {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        f9 = f8;
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f10 = observableFloat.b;
                        }
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str11 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar10 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar10;
                                str3 = str11;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111119 = observableInt.b;
                                        int i1111110 = i9;
                                        i5 = i111119;
                                        i4 = i1111110;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111 = observableInt.b;
                                    int i1111112 = i9;
                                    i5 = i1111111;
                                    i4 = i1111112;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111113 = observableInt.b;
                                    int i1111114 = i9;
                                    i5 = i1111113;
                                    i4 = i1111114;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111115 = observableInt.b;
                                int i1111116 = i9;
                                i5 = i1111115;
                                i4 = i1111116;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f9 = f8;
                    }
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str12 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar11 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar11;
                            str3 = str12;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111117 = observableInt.b;
                                    int i1111118 = i9;
                                    i5 = i1111117;
                                    i4 = i1111118;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111119 = observableInt.b;
                                int i11111110 = i9;
                                i5 = i1111119;
                                i4 = i11111110;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111 = observableInt.b;
                                int i11111112 = i9;
                                i5 = i11111111;
                                i4 = i11111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111113 = observableInt.b;
                            int i11111114 = i9;
                            i5 = i11111113;
                            i4 = i11111114;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f4 = fD;
                }
                str4 = null;
                if ((j3 & 10248) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f48444j;
                    } else {
                        observableField2 = null;
                    }
                    str = str4;
                    R(3, observableField2);
                    if (observableField2 != null) {
                    }
                } else {
                    str = str4;
                    observableField2 = null;
                }
                if ((j3 & 10256) != 0) {
                    if (dVar != null) {
                        observableInt2 = dVar.f48440f;
                    } else {
                        observableInt2 = null;
                    }
                    observableField = observableField2;
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & 10272) != 0) {
                        if (dVar != null) {
                            observableFloat2 = dVar.f48437c;
                        } else {
                            observableFloat2 = null;
                        }
                        i9 = i8;
                        R(5, observableFloat2);
                        if (observableFloat2 != null) {
                            f8 = observableFloat2.b;
                        }
                        if ((j3 & 10304) != 0) {
                            if (dVar != null) {
                                observableFloat = dVar.b;
                            } else {
                                observableFloat = null;
                            }
                            f9 = f8;
                            R(6, observableFloat);
                            if (observableFloat != null) {
                                f10 = observableFloat.b;
                            }
                            if ((j3 & j7) != 0) {
                                if (dVar != null) {
                                    observableField5 = dVar.f48438d;
                                } else {
                                    observableField5 = null;
                                }
                                f2 = f10;
                                R(7, observableField5);
                                if (observableField5 != null) {
                                    gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                                } else {
                                    gVar3 = null;
                                }
                                if (gVar3 != null) {
                                    eVar = gVar3.f48328d;
                                } else {
                                    eVar = null;
                                }
                                if (eVar != null) {
                                    String str13 = eVar.f45173a;
                                    in.swiggy.android.dls.imageloading.h hVar12 = eVar.b;
                                    gVar2 = eVar.f45174c;
                                    hVar2 = hVar12;
                                    str3 = str13;
                                }
                                if ((j3 & j6) != 0) {
                                    if (dVar != null) {
                                        observableField4 = dVar.f48445k;
                                    } else {
                                        observableField4 = null;
                                    }
                                    R(8, observableField4);
                                    if (observableField4 != null) {
                                        f12 = (Float) observableField4.e();
                                    } else {
                                        f12 = null;
                                    }
                                    fD2 = androidx.databinding.z.D(f12);
                                } else {
                                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if ((j3 & j5) != 0) {
                                    if (dVar != null) {
                                        observableField3 = dVar.f48442h;
                                    } else {
                                        observableField3 = null;
                                    }
                                    f11 = fD2;
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        bool = (Boolean) observableField3.e();
                                    }
                                    if ((j3 & j4) == 0) {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    } else {
                                        if (dVar != null) {
                                            observableInt = dVar.f48441g;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(10, observableInt);
                                        if (observableInt != null) {
                                            int i11111115 = observableInt.b;
                                            int i11111116 = i9;
                                            i5 = i11111115;
                                            i4 = i11111116;
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                        } else {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        }
                                    }
                                    f5 = f9;
                                    i6 = i10;
                                    f3 = f11;
                                } else {
                                    f11 = fD2;
                                }
                                bool = null;
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i11111117 = observableInt.b;
                                        int i11111118 = i9;
                                        i5 = i11111117;
                                        i4 = i11111118;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f2 = f10;
                            }
                            gVar2 = null;
                            str3 = null;
                            hVar2 = null;
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i11111119 = observableInt.b;
                                        int i111111110 = i9;
                                        i5 = i11111119;
                                        i4 = i111111110;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111 = observableInt.b;
                                    int i111111112 = i9;
                                    i5 = i111111111;
                                    i4 = i111111112;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f9 = f8;
                        }
                        f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str14 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar13 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar13;
                                str3 = str14;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111111113 = observableInt.b;
                                        int i111111114 = i9;
                                        i5 = i111111113;
                                        i4 = i111111114;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111115 = observableInt.b;
                                    int i111111116 = i9;
                                    i5 = i111111115;
                                    i4 = i111111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111117 = observableInt.b;
                                    int i111111118 = i9;
                                    i5 = i111111117;
                                    i4 = i111111118;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111119 = observableInt.b;
                                int i1111111110 = i9;
                                i5 = i111111119;
                                i4 = i1111111110;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        i9 = i8;
                    }
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & 10304) != 0) {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        f9 = f8;
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f10 = observableFloat.b;
                        }
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str15 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar14 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar14;
                                str3 = str15;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i1111111111 = observableInt.b;
                                        int i1111111112 = i9;
                                        i5 = i1111111111;
                                        i4 = i1111111112;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111113 = observableInt.b;
                                    int i1111111114 = i9;
                                    i5 = i1111111113;
                                    i4 = i1111111114;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111115 = observableInt.b;
                                    int i1111111116 = i9;
                                    i5 = i1111111115;
                                    i4 = i1111111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111117 = observableInt.b;
                                int i1111111118 = i9;
                                i5 = i1111111117;
                                i4 = i1111111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f9 = f8;
                    }
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str16 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar15 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar15;
                            str3 = str16;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111119 = observableInt.b;
                                    int i11111111110 = i9;
                                    i5 = i1111111119;
                                    i4 = i11111111110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111 = observableInt.b;
                                int i11111111112 = i9;
                                i5 = i11111111111;
                                i4 = i11111111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111113 = observableInt.b;
                                int i11111111114 = i9;
                                i5 = i11111111113;
                                i4 = i11111111114;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111115 = observableInt.b;
                            int i11111111116 = i9;
                            i5 = i11111111115;
                            i4 = i11111111116;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    observableField = observableField2;
                }
                if ((j3 & 10272) != 0) {
                    if (dVar != null) {
                        observableFloat2 = dVar.f48437c;
                    } else {
                        observableFloat2 = null;
                    }
                    i9 = i8;
                    R(5, observableFloat2);
                    if (observableFloat2 != null) {
                        f8 = observableFloat2.b;
                    }
                    if ((j3 & 10304) != 0) {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        f9 = f8;
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f10 = observableFloat.b;
                        }
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str17 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar16 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar16;
                                str3 = str17;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i11111111117 = observableInt.b;
                                        int i11111111118 = i9;
                                        i5 = i11111111117;
                                        i4 = i11111111118;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i11111111119 = observableInt.b;
                                    int i111111111110 = i9;
                                    i5 = i11111111119;
                                    i4 = i111111111110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111 = observableInt.b;
                                    int i111111111112 = i9;
                                    i5 = i111111111111;
                                    i4 = i111111111112;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111111113 = observableInt.b;
                                int i111111111114 = i9;
                                i5 = i111111111113;
                                i4 = i111111111114;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f9 = f8;
                    }
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str18 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar17 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar17;
                            str3 = str18;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111115 = observableInt.b;
                                    int i111111111116 = i9;
                                    i5 = i111111111115;
                                    i4 = i111111111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111111117 = observableInt.b;
                                int i111111111118 = i9;
                                i5 = i111111111117;
                                i4 = i111111111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111111119 = observableInt.b;
                                int i1111111111110 = i9;
                                i5 = i111111111119;
                                i4 = i1111111111110;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1111111111111 = observableInt.b;
                            int i1111111111112 = i9;
                            i5 = i1111111111111;
                            i4 = i1111111111112;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    i9 = i8;
                }
                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & 10304) != 0) {
                    if (dVar != null) {
                        observableFloat = dVar.b;
                    } else {
                        observableFloat = null;
                    }
                    f9 = f8;
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f10 = observableFloat.b;
                    }
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str19 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar18 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar18;
                            str3 = str19;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111111113 = observableInt.b;
                                    int i1111111111114 = i9;
                                    i5 = i1111111111113;
                                    i4 = i1111111111114;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111115 = observableInt.b;
                                int i1111111111116 = i9;
                                i5 = i1111111111115;
                                i4 = i1111111111116;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111117 = observableInt.b;
                                int i1111111111118 = i9;
                                i5 = i1111111111117;
                                i4 = i1111111111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1111111111119 = observableInt.b;
                            int i11111111111110 = i9;
                            i5 = i1111111111119;
                            i4 = i11111111111110;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f9 = f8;
                }
                f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & j7) != 0) {
                    if (dVar != null) {
                        observableField5 = dVar.f48438d;
                    } else {
                        observableField5 = null;
                    }
                    f2 = f10;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                    } else {
                        gVar3 = null;
                    }
                    if (gVar3 != null) {
                        eVar = gVar3.f48328d;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        String str110 = eVar.f45173a;
                        in.swiggy.android.dls.imageloading.h hVar19 = eVar.b;
                        gVar2 = eVar.f45174c;
                        hVar2 = hVar19;
                        str3 = str110;
                    }
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111 = observableInt.b;
                                int i11111111111112 = i9;
                                i5 = i11111111111111;
                                i4 = i11111111111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111113 = observableInt.b;
                            int i11111111111114 = i9;
                            i5 = i11111111111113;
                            i4 = i11111111111114;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f2 = f10;
                }
                gVar2 = null;
                str3 = null;
                hVar2 = null;
                if ((j3 & j6) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.f48445k;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        f12 = (Float) observableField4.e();
                    } else {
                        f12 = null;
                    }
                    fD2 = androidx.databinding.z.D(f12);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f48442h;
                    } else {
                        observableField3 = null;
                    }
                    f11 = fD2;
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    }
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111115 = observableInt.b;
                            int i11111111111116 = i9;
                            i5 = i11111111111115;
                            i4 = i11111111111116;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f11 = fD2;
                }
                bool = null;
                if ((j3 & j4) == 0) {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f48441g;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i11111111111117 = observableInt.b;
                        int i11111111111118 = i9;
                        i5 = i11111111111117;
                        i4 = i11111111111118;
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                    } else {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    }
                }
                f5 = f9;
                i6 = i10;
                f3 = f11;
            } else {
                j3 = j2;
            }
            if ((j3 & 10242) != 0) {
                if (dVar != null) {
                    observableField7 = dVar.f48443i;
                } else {
                    observableField7 = null;
                }
                R(1, observableField7);
                if (observableField7 != null) {
                    f13 = (Float) observableField7.e();
                } else {
                    f13 = null;
                }
                fD = androidx.databinding.z.D(f13);
            } else {
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j3 & 10244) != 0) {
                if (dVar != null) {
                    observableField6 = dVar.f48439e;
                } else {
                    observableField6 = null;
                }
                f4 = fD;
                R(2, observableField6);
                if (observableField6 != null) {
                    str4 = (String) observableField6.e();
                }
                if ((j3 & 10248) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f48444j;
                    } else {
                        observableField2 = null;
                    }
                    str = str4;
                    R(3, observableField2);
                    if (observableField2 != null) {
                    }
                } else {
                    str = str4;
                    observableField2 = null;
                }
                if ((j3 & 10256) != 0) {
                    if (dVar != null) {
                        observableInt2 = dVar.f48440f;
                    } else {
                        observableInt2 = null;
                    }
                    observableField = observableField2;
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & 10272) != 0) {
                        if (dVar != null) {
                            observableFloat2 = dVar.f48437c;
                        } else {
                            observableFloat2 = null;
                        }
                        i9 = i8;
                        R(5, observableFloat2);
                        if (observableFloat2 != null) {
                            f8 = observableFloat2.b;
                        }
                        if ((j3 & 10304) != 0) {
                            if (dVar != null) {
                                observableFloat = dVar.b;
                            } else {
                                observableFloat = null;
                            }
                            f9 = f8;
                            R(6, observableFloat);
                            if (observableFloat != null) {
                                f10 = observableFloat.b;
                            }
                            if ((j3 & j7) != 0) {
                                if (dVar != null) {
                                    observableField5 = dVar.f48438d;
                                } else {
                                    observableField5 = null;
                                }
                                f2 = f10;
                                R(7, observableField5);
                                if (observableField5 != null) {
                                    gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                                } else {
                                    gVar3 = null;
                                }
                                if (gVar3 != null) {
                                    eVar = gVar3.f48328d;
                                } else {
                                    eVar = null;
                                }
                                if (eVar != null) {
                                    String str111 = eVar.f45173a;
                                    in.swiggy.android.dls.imageloading.h hVar110 = eVar.b;
                                    gVar2 = eVar.f45174c;
                                    hVar2 = hVar110;
                                    str3 = str111;
                                }
                                if ((j3 & j6) != 0) {
                                    if (dVar != null) {
                                        observableField4 = dVar.f48445k;
                                    } else {
                                        observableField4 = null;
                                    }
                                    R(8, observableField4);
                                    if (observableField4 != null) {
                                        f12 = (Float) observableField4.e();
                                    } else {
                                        f12 = null;
                                    }
                                    fD2 = androidx.databinding.z.D(f12);
                                } else {
                                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if ((j3 & j5) != 0) {
                                    if (dVar != null) {
                                        observableField3 = dVar.f48442h;
                                    } else {
                                        observableField3 = null;
                                    }
                                    f11 = fD2;
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        bool = (Boolean) observableField3.e();
                                    }
                                    if ((j3 & j4) == 0) {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    } else {
                                        if (dVar != null) {
                                            observableInt = dVar.f48441g;
                                        } else {
                                            observableInt = null;
                                        }
                                        R(10, observableInt);
                                        if (observableInt != null) {
                                            int i11111111111119 = observableInt.b;
                                            int i111111111111110 = i9;
                                            i5 = i11111111111119;
                                            i4 = i111111111111110;
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                        } else {
                                            z2 = z5;
                                            i3 = i7;
                                            z = z6;
                                            z3 = z4;
                                            i4 = i9;
                                            i5 = 0;
                                        }
                                    }
                                    f5 = f9;
                                    i6 = i10;
                                    f3 = f11;
                                } else {
                                    f11 = fD2;
                                }
                                bool = null;
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111111111111111 = observableInt.b;
                                        int i111111111111112 = i9;
                                        i5 = i111111111111111;
                                        i4 = i111111111111112;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f2 = f10;
                            }
                            gVar2 = null;
                            str3 = null;
                            hVar2 = null;
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111111111111113 = observableInt.b;
                                        int i111111111111114 = i9;
                                        i5 = i111111111111113;
                                        i4 = i111111111111114;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111115 = observableInt.b;
                                    int i111111111111116 = i9;
                                    i5 = i111111111111115;
                                    i4 = i111111111111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f9 = f8;
                        }
                        f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str112 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar111 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar111;
                                str3 = str112;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111111111111117 = observableInt.b;
                                        int i111111111111118 = i9;
                                        i5 = i111111111111117;
                                        i4 = i111111111111118;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111119 = observableInt.b;
                                    int i1111111111111110 = i9;
                                    i5 = i111111111111119;
                                    i4 = i1111111111111110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111111111111 = observableInt.b;
                                    int i1111111111111112 = i9;
                                    i5 = i1111111111111111;
                                    i4 = i1111111111111112;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111111113 = observableInt.b;
                                int i1111111111111114 = i9;
                                i5 = i1111111111111113;
                                i4 = i1111111111111114;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        i9 = i8;
                    }
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & 10304) != 0) {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        f9 = f8;
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f10 = observableFloat.b;
                        }
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str113 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar112 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar112;
                                str3 = str113;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i1111111111111115 = observableInt.b;
                                        int i1111111111111116 = i9;
                                        i5 = i1111111111111115;
                                        i4 = i1111111111111116;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111111111117 = observableInt.b;
                                    int i1111111111111118 = i9;
                                    i5 = i1111111111111117;
                                    i4 = i1111111111111118;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111111111119 = observableInt.b;
                                    int i11111111111111110 = i9;
                                    i5 = i1111111111111119;
                                    i4 = i11111111111111110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111111 = observableInt.b;
                                int i11111111111111112 = i9;
                                i5 = i11111111111111111;
                                i4 = i11111111111111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f9 = f8;
                    }
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str114 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar113 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar113;
                            str3 = str114;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i11111111111111113 = observableInt.b;
                                    int i11111111111111114 = i9;
                                    i5 = i11111111111111113;
                                    i4 = i11111111111111114;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111115 = observableInt.b;
                                int i11111111111111116 = i9;
                                i5 = i11111111111111115;
                                i4 = i11111111111111116;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111117 = observableInt.b;
                                int i11111111111111118 = i9;
                                i5 = i11111111111111117;
                                i4 = i11111111111111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111119 = observableInt.b;
                            int i111111111111111110 = i9;
                            i5 = i11111111111111119;
                            i4 = i111111111111111110;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    observableField = observableField2;
                }
                if ((j3 & 10272) != 0) {
                    if (dVar != null) {
                        observableFloat2 = dVar.f48437c;
                    } else {
                        observableFloat2 = null;
                    }
                    i9 = i8;
                    R(5, observableFloat2);
                    if (observableFloat2 != null) {
                        f8 = observableFloat2.b;
                    }
                    if ((j3 & 10304) != 0) {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        f9 = f8;
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f10 = observableFloat.b;
                        }
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str115 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar114 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar114;
                                str3 = str115;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111111111111111111 = observableInt.b;
                                        int i111111111111111112 = i9;
                                        i5 = i111111111111111111;
                                        i4 = i111111111111111112;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111111113 = observableInt.b;
                                    int i111111111111111114 = i9;
                                    i5 = i111111111111111113;
                                    i4 = i111111111111111114;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111111115 = observableInt.b;
                                    int i111111111111111116 = i9;
                                    i5 = i111111111111111115;
                                    i4 = i111111111111111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111111111111117 = observableInt.b;
                                int i111111111111111118 = i9;
                                i5 = i111111111111111117;
                                i4 = i111111111111111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f9 = f8;
                    }
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str116 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar115 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar115;
                            str3 = str116;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111111119 = observableInt.b;
                                    int i1111111111111111110 = i9;
                                    i5 = i111111111111111119;
                                    i4 = i1111111111111111110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111111111111 = observableInt.b;
                                int i1111111111111111112 = i9;
                                i5 = i1111111111111111111;
                                i4 = i1111111111111111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111111111113 = observableInt.b;
                                int i1111111111111111114 = i9;
                                i5 = i1111111111111111113;
                                i4 = i1111111111111111114;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1111111111111111115 = observableInt.b;
                            int i1111111111111111116 = i9;
                            i5 = i1111111111111111115;
                            i4 = i1111111111111111116;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    i9 = i8;
                }
                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & 10304) != 0) {
                    if (dVar != null) {
                        observableFloat = dVar.b;
                    } else {
                        observableFloat = null;
                    }
                    f9 = f8;
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f10 = observableFloat.b;
                    }
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str117 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar116 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar116;
                            str3 = str117;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111111111111117 = observableInt.b;
                                    int i1111111111111111118 = i9;
                                    i5 = i1111111111111111117;
                                    i4 = i1111111111111111118;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111111111119 = observableInt.b;
                                int i11111111111111111110 = i9;
                                i5 = i1111111111111111119;
                                i4 = i11111111111111111110;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111111111 = observableInt.b;
                                int i11111111111111111112 = i9;
                                i5 = i11111111111111111111;
                                i4 = i11111111111111111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111113 = observableInt.b;
                            int i11111111111111111114 = i9;
                            i5 = i11111111111111111113;
                            i4 = i11111111111111111114;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f9 = f8;
                }
                f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & j7) != 0) {
                    if (dVar != null) {
                        observableField5 = dVar.f48438d;
                    } else {
                        observableField5 = null;
                    }
                    f2 = f10;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                    } else {
                        gVar3 = null;
                    }
                    if (gVar3 != null) {
                        eVar = gVar3.f48328d;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        String str118 = eVar.f45173a;
                        in.swiggy.android.dls.imageloading.h hVar117 = eVar.b;
                        gVar2 = eVar.f45174c;
                        hVar2 = hVar117;
                        str3 = str118;
                    }
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111111115 = observableInt.b;
                                int i11111111111111111116 = i9;
                                i5 = i11111111111111111115;
                                i4 = i11111111111111111116;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111117 = observableInt.b;
                            int i11111111111111111118 = i9;
                            i5 = i11111111111111111117;
                            i4 = i11111111111111111118;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f2 = f10;
                }
                gVar2 = null;
                str3 = null;
                hVar2 = null;
                if ((j3 & j6) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.f48445k;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        f12 = (Float) observableField4.e();
                    } else {
                        f12 = null;
                    }
                    fD2 = androidx.databinding.z.D(f12);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f48442h;
                    } else {
                        observableField3 = null;
                    }
                    f11 = fD2;
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    }
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111119 = observableInt.b;
                            int i111111111111111111110 = i9;
                            i5 = i11111111111111111119;
                            i4 = i111111111111111111110;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f11 = fD2;
                }
                bool = null;
                if ((j3 & j4) == 0) {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f48441g;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i111111111111111111111 = observableInt.b;
                        int i111111111111111111112 = i9;
                        i5 = i111111111111111111111;
                        i4 = i111111111111111111112;
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                    } else {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    }
                }
                f5 = f9;
                i6 = i10;
                f3 = f11;
            } else {
                f4 = fD;
            }
            str4 = null;
            if ((j3 & 10248) != 0) {
                if (dVar != null) {
                    observableField2 = dVar.f48444j;
                } else {
                    observableField2 = null;
                }
                str = str4;
                R(3, observableField2);
                if (observableField2 != null) {
                }
            } else {
                str = str4;
                observableField2 = null;
            }
            if ((j3 & 10256) != 0) {
                if (dVar != null) {
                    observableInt2 = dVar.f48440f;
                } else {
                    observableInt2 = null;
                }
                observableField = observableField2;
                R(4, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j3 & 10272) != 0) {
                    if (dVar != null) {
                        observableFloat2 = dVar.f48437c;
                    } else {
                        observableFloat2 = null;
                    }
                    i9 = i8;
                    R(5, observableFloat2);
                    if (observableFloat2 != null) {
                        f8 = observableFloat2.b;
                    }
                    if ((j3 & 10304) != 0) {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        f9 = f8;
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            f10 = observableFloat.b;
                        }
                        if ((j3 & j7) != 0) {
                            if (dVar != null) {
                                observableField5 = dVar.f48438d;
                            } else {
                                observableField5 = null;
                            }
                            f2 = f10;
                            R(7, observableField5);
                            if (observableField5 != null) {
                                gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                            } else {
                                gVar3 = null;
                            }
                            if (gVar3 != null) {
                                eVar = gVar3.f48328d;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                String str119 = eVar.f45173a;
                                in.swiggy.android.dls.imageloading.h hVar118 = eVar.b;
                                gVar2 = eVar.f45174c;
                                hVar2 = hVar118;
                                str3 = str119;
                            }
                            if ((j3 & j6) != 0) {
                                if (dVar != null) {
                                    observableField4 = dVar.f48445k;
                                } else {
                                    observableField4 = null;
                                }
                                R(8, observableField4);
                                if (observableField4 != null) {
                                    f12 = (Float) observableField4.e();
                                } else {
                                    f12 = null;
                                }
                                fD2 = androidx.databinding.z.D(f12);
                            } else {
                                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j3 & j5) != 0) {
                                if (dVar != null) {
                                    observableField3 = dVar.f48442h;
                                } else {
                                    observableField3 = null;
                                }
                                f11 = fD2;
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    bool = (Boolean) observableField3.e();
                                }
                                if ((j3 & j4) == 0) {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                } else {
                                    if (dVar != null) {
                                        observableInt = dVar.f48441g;
                                    } else {
                                        observableInt = null;
                                    }
                                    R(10, observableInt);
                                    if (observableInt != null) {
                                        int i111111111111111111113 = observableInt.b;
                                        int i111111111111111111114 = i9;
                                        i5 = i111111111111111111113;
                                        i4 = i111111111111111111114;
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                    } else {
                                        z2 = z5;
                                        i3 = i7;
                                        z = z6;
                                        z3 = z4;
                                        i4 = i9;
                                        i5 = 0;
                                    }
                                }
                                f5 = f9;
                                i6 = i10;
                                f3 = f11;
                            } else {
                                f11 = fD2;
                            }
                            bool = null;
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111111111115 = observableInt.b;
                                    int i111111111111111111116 = i9;
                                    i5 = i111111111111111111115;
                                    i4 = i111111111111111111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f2 = f10;
                        }
                        gVar2 = null;
                        str3 = null;
                        hVar2 = null;
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111111111117 = observableInt.b;
                                    int i111111111111111111118 = i9;
                                    i5 = i111111111111111111117;
                                    i4 = i111111111111111111118;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111111111111111119 = observableInt.b;
                                int i1111111111111111111110 = i9;
                                i5 = i111111111111111111119;
                                i4 = i1111111111111111111110;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f9 = f8;
                    }
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str1110 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar119 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar119;
                            str3 = str1110;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111111111111111111 = observableInt.b;
                                    int i1111111111111111111112 = i9;
                                    i5 = i1111111111111111111111;
                                    i4 = i1111111111111111111112;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111111111111113 = observableInt.b;
                                int i1111111111111111111114 = i9;
                                i5 = i1111111111111111111113;
                                i4 = i1111111111111111111114;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111111111111115 = observableInt.b;
                                int i1111111111111111111116 = i9;
                                i5 = i1111111111111111111115;
                                i4 = i1111111111111111111116;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1111111111111111111117 = observableInt.b;
                            int i1111111111111111111118 = i9;
                            i5 = i1111111111111111111117;
                            i4 = i1111111111111111111118;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    i9 = i8;
                }
                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & 10304) != 0) {
                    if (dVar != null) {
                        observableFloat = dVar.b;
                    } else {
                        observableFloat = null;
                    }
                    f9 = f8;
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f10 = observableFloat.b;
                    }
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str1111 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar1110 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar1110;
                            str3 = str1111;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i1111111111111111111119 = observableInt.b;
                                    int i11111111111111111111110 = i9;
                                    i5 = i1111111111111111111119;
                                    i4 = i11111111111111111111110;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111111111111 = observableInt.b;
                                int i11111111111111111111112 = i9;
                                i5 = i11111111111111111111111;
                                i4 = i11111111111111111111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111111111113 = observableInt.b;
                                int i11111111111111111111114 = i9;
                                i5 = i11111111111111111111113;
                                i4 = i11111111111111111111114;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111111115 = observableInt.b;
                            int i11111111111111111111116 = i9;
                            i5 = i11111111111111111111115;
                            i4 = i11111111111111111111116;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f9 = f8;
                }
                f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & j7) != 0) {
                    if (dVar != null) {
                        observableField5 = dVar.f48438d;
                    } else {
                        observableField5 = null;
                    }
                    f2 = f10;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                    } else {
                        gVar3 = null;
                    }
                    if (gVar3 != null) {
                        eVar = gVar3.f48328d;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        String str1112 = eVar.f45173a;
                        in.swiggy.android.dls.imageloading.h hVar1111 = eVar.b;
                        gVar2 = eVar.f45174c;
                        hVar2 = hVar1111;
                        str3 = str1112;
                    }
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111111111117 = observableInt.b;
                                int i11111111111111111111118 = i9;
                                i5 = i11111111111111111111117;
                                i4 = i11111111111111111111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111111119 = observableInt.b;
                            int i111111111111111111111110 = i9;
                            i5 = i11111111111111111111119;
                            i4 = i111111111111111111111110;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f2 = f10;
                }
                gVar2 = null;
                str3 = null;
                hVar2 = null;
                if ((j3 & j6) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.f48445k;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        f12 = (Float) observableField4.e();
                    } else {
                        f12 = null;
                    }
                    fD2 = androidx.databinding.z.D(f12);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f48442h;
                    } else {
                        observableField3 = null;
                    }
                    f11 = fD2;
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    }
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i111111111111111111111111 = observableInt.b;
                            int i111111111111111111111112 = i9;
                            i5 = i111111111111111111111111;
                            i4 = i111111111111111111111112;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f11 = fD2;
                }
                bool = null;
                if ((j3 & j4) == 0) {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f48441g;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i111111111111111111111113 = observableInt.b;
                        int i111111111111111111111114 = i9;
                        i5 = i111111111111111111111113;
                        i4 = i111111111111111111111114;
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                    } else {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    }
                }
                f5 = f9;
                i6 = i10;
                f3 = f11;
            } else {
                observableField = observableField2;
            }
            if ((j3 & 10272) != 0) {
                if (dVar != null) {
                    observableFloat2 = dVar.f48437c;
                } else {
                    observableFloat2 = null;
                }
                i9 = i8;
                R(5, observableFloat2);
                if (observableFloat2 != null) {
                    f8 = observableFloat2.b;
                }
                if ((j3 & 10304) != 0) {
                    if (dVar != null) {
                        observableFloat = dVar.b;
                    } else {
                        observableFloat = null;
                    }
                    f9 = f8;
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        f10 = observableFloat.b;
                    }
                    if ((j3 & j7) != 0) {
                        if (dVar != null) {
                            observableField5 = dVar.f48438d;
                        } else {
                            observableField5 = null;
                        }
                        f2 = f10;
                        R(7, observableField5);
                        if (observableField5 != null) {
                            gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                        } else {
                            gVar3 = null;
                        }
                        if (gVar3 != null) {
                            eVar = gVar3.f48328d;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            String str1113 = eVar.f45173a;
                            in.swiggy.android.dls.imageloading.h hVar1112 = eVar.b;
                            gVar2 = eVar.f45174c;
                            hVar2 = hVar1112;
                            str3 = str1113;
                        }
                        if ((j3 & j6) != 0) {
                            if (dVar != null) {
                                observableField4 = dVar.f48445k;
                            } else {
                                observableField4 = null;
                            }
                            R(8, observableField4);
                            if (observableField4 != null) {
                                f12 = (Float) observableField4.e();
                            } else {
                                f12 = null;
                            }
                            fD2 = androidx.databinding.z.D(f12);
                        } else {
                            fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j3 & j5) != 0) {
                            if (dVar != null) {
                                observableField3 = dVar.f48442h;
                            } else {
                                observableField3 = null;
                            }
                            f11 = fD2;
                            R(9, observableField3);
                            if (observableField3 != null) {
                                bool = (Boolean) observableField3.e();
                            }
                            if ((j3 & j4) == 0) {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            } else {
                                if (dVar != null) {
                                    observableInt = dVar.f48441g;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    int i111111111111111111111115 = observableInt.b;
                                    int i111111111111111111111116 = i9;
                                    i5 = i111111111111111111111115;
                                    i4 = i111111111111111111111116;
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                } else {
                                    z2 = z5;
                                    i3 = i7;
                                    z = z6;
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = 0;
                                }
                            }
                            f5 = f9;
                            i6 = i10;
                            f3 = f11;
                        } else {
                            f11 = fD2;
                        }
                        bool = null;
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111111111111111111117 = observableInt.b;
                                int i111111111111111111111118 = i9;
                                i5 = i111111111111111111111117;
                                i4 = i111111111111111111111118;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f2 = f10;
                    }
                    gVar2 = null;
                    str3 = null;
                    hVar2 = null;
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i111111111111111111111119 = observableInt.b;
                                int i1111111111111111111111110 = i9;
                                i5 = i111111111111111111111119;
                                i4 = i1111111111111111111111110;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1111111111111111111111111 = observableInt.b;
                            int i1111111111111111111111112 = i9;
                            i5 = i1111111111111111111111111;
                            i4 = i1111111111111111111111112;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f9 = f8;
                }
                f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((j3 & j7) != 0) {
                    if (dVar != null) {
                        observableField5 = dVar.f48438d;
                    } else {
                        observableField5 = null;
                    }
                    f2 = f10;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                    } else {
                        gVar3 = null;
                    }
                    if (gVar3 != null) {
                        eVar = gVar3.f48328d;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        String str1114 = eVar.f45173a;
                        in.swiggy.android.dls.imageloading.h hVar1113 = eVar.b;
                        gVar2 = eVar.f45174c;
                        hVar2 = hVar1113;
                        str3 = str1114;
                    }
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i1111111111111111111111113 = observableInt.b;
                                int i1111111111111111111111114 = i9;
                                i5 = i1111111111111111111111113;
                                i4 = i1111111111111111111111114;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1111111111111111111111115 = observableInt.b;
                            int i1111111111111111111111116 = i9;
                            i5 = i1111111111111111111111115;
                            i4 = i1111111111111111111111116;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f2 = f10;
                }
                gVar2 = null;
                str3 = null;
                hVar2 = null;
                if ((j3 & j6) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.f48445k;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        f12 = (Float) observableField4.e();
                    } else {
                        f12 = null;
                    }
                    fD2 = androidx.databinding.z.D(f12);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f48442h;
                    } else {
                        observableField3 = null;
                    }
                    f11 = fD2;
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    }
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i1111111111111111111111117 = observableInt.b;
                            int i1111111111111111111111118 = i9;
                            i5 = i1111111111111111111111117;
                            i4 = i1111111111111111111111118;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f11 = fD2;
                }
                bool = null;
                if ((j3 & j4) == 0) {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f48441g;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i1111111111111111111111119 = observableInt.b;
                        int i11111111111111111111111110 = i9;
                        i5 = i1111111111111111111111119;
                        i4 = i11111111111111111111111110;
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                    } else {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    }
                }
                f5 = f9;
                i6 = i10;
                f3 = f11;
            } else {
                i9 = i8;
            }
            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j3 & 10304) != 0) {
                if (dVar != null) {
                    observableFloat = dVar.b;
                } else {
                    observableFloat = null;
                }
                f9 = f8;
                R(6, observableFloat);
                if (observableFloat != null) {
                    f10 = observableFloat.b;
                }
                if ((j3 & j7) != 0) {
                    if (dVar != null) {
                        observableField5 = dVar.f48438d;
                    } else {
                        observableField5 = null;
                    }
                    f2 = f10;
                    R(7, observableField5);
                    if (observableField5 != null) {
                        gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                    } else {
                        gVar3 = null;
                    }
                    if (gVar3 != null) {
                        eVar = gVar3.f48328d;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        String str1115 = eVar.f45173a;
                        in.swiggy.android.dls.imageloading.h hVar1114 = eVar.b;
                        gVar2 = eVar.f45174c;
                        hVar2 = hVar1114;
                        str3 = str1115;
                    }
                    if ((j3 & j6) != 0) {
                        if (dVar != null) {
                            observableField4 = dVar.f48445k;
                        } else {
                            observableField4 = null;
                        }
                        R(8, observableField4);
                        if (observableField4 != null) {
                            f12 = (Float) observableField4.e();
                        } else {
                            f12 = null;
                        }
                        fD2 = androidx.databinding.z.D(f12);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j3 & j5) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f48442h;
                        } else {
                            observableField3 = null;
                        }
                        f11 = fD2;
                        R(9, observableField3);
                        if (observableField3 != null) {
                            bool = (Boolean) observableField3.e();
                        }
                        if ((j3 & j4) == 0) {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        } else {
                            if (dVar != null) {
                                observableInt = dVar.f48441g;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                int i11111111111111111111111111 = observableInt.b;
                                int i11111111111111111111111112 = i9;
                                i5 = i11111111111111111111111111;
                                i4 = i11111111111111111111111112;
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                i3 = i7;
                                z = z6;
                                z3 = z4;
                                i4 = i9;
                                i5 = 0;
                            }
                        }
                        f5 = f9;
                        i6 = i10;
                        f3 = f11;
                    } else {
                        f11 = fD2;
                    }
                    bool = null;
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111111111113 = observableInt.b;
                            int i11111111111111111111111114 = i9;
                            i5 = i11111111111111111111111113;
                            i4 = i11111111111111111111111114;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f2 = f10;
                }
                gVar2 = null;
                str3 = null;
                hVar2 = null;
                if ((j3 & j6) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.f48445k;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        f12 = (Float) observableField4.e();
                    } else {
                        f12 = null;
                    }
                    fD2 = androidx.databinding.z.D(f12);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f48442h;
                    } else {
                        observableField3 = null;
                    }
                    f11 = fD2;
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    }
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111111111115 = observableInt.b;
                            int i11111111111111111111111116 = i9;
                            i5 = i11111111111111111111111115;
                            i4 = i11111111111111111111111116;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f11 = fD2;
                }
                bool = null;
                if ((j3 & j4) == 0) {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f48441g;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i11111111111111111111111117 = observableInt.b;
                        int i11111111111111111111111118 = i9;
                        i5 = i11111111111111111111111117;
                        i4 = i11111111111111111111111118;
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                    } else {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    }
                }
                f5 = f9;
                i6 = i10;
                f3 = f11;
            } else {
                f9 = f8;
            }
            f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j3 & j7) != 0) {
                if (dVar != null) {
                    observableField5 = dVar.f48438d;
                } else {
                    observableField5 = null;
                }
                f2 = f10;
                R(7, observableField5);
                if (observableField5 != null) {
                    gVar3 = (in.swiggy.android.feature.dbbpopup.datamodel.g) observableField5.e();
                } else {
                    gVar3 = null;
                }
                if (gVar3 != null) {
                    eVar = gVar3.f48328d;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    String str1116 = eVar.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar1115 = eVar.b;
                    gVar2 = eVar.f45174c;
                    hVar2 = hVar1115;
                    str3 = str1116;
                }
                if ((j3 & j6) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.f48445k;
                    } else {
                        observableField4 = null;
                    }
                    R(8, observableField4);
                    if (observableField4 != null) {
                        f12 = (Float) observableField4.e();
                    } else {
                        f12 = null;
                    }
                    fD2 = androidx.databinding.z.D(f12);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j3 & j5) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f48442h;
                    } else {
                        observableField3 = null;
                    }
                    f11 = fD2;
                    R(9, observableField3);
                    if (observableField3 != null) {
                        bool = (Boolean) observableField3.e();
                    }
                    if ((j3 & j4) == 0) {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.f48441g;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            int i11111111111111111111111119 = observableInt.b;
                            int i111111111111111111111111110 = i9;
                            i5 = i11111111111111111111111119;
                            i4 = i111111111111111111111111110;
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                        } else {
                            z2 = z5;
                            i3 = i7;
                            z = z6;
                            z3 = z4;
                            i4 = i9;
                            i5 = 0;
                        }
                    }
                    f5 = f9;
                    i6 = i10;
                    f3 = f11;
                } else {
                    f11 = fD2;
                }
                bool = null;
                if ((j3 & j4) == 0) {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f48441g;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i111111111111111111111111111 = observableInt.b;
                        int i111111111111111111111111112 = i9;
                        i5 = i111111111111111111111111111;
                        i4 = i111111111111111111111111112;
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                    } else {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    }
                }
                f5 = f9;
                i6 = i10;
                f3 = f11;
            } else {
                f2 = f10;
            }
            gVar2 = null;
            str3 = null;
            hVar2 = null;
            if ((j3 & j6) != 0) {
                if (dVar != null) {
                    observableField4 = dVar.f48445k;
                } else {
                    observableField4 = null;
                }
                R(8, observableField4);
                if (observableField4 != null) {
                    f12 = (Float) observableField4.e();
                } else {
                    f12 = null;
                }
                fD2 = androidx.databinding.z.D(f12);
            } else {
                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j3 & j5) != 0) {
                if (dVar != null) {
                    observableField3 = dVar.f48442h;
                } else {
                    observableField3 = null;
                }
                f11 = fD2;
                R(9, observableField3);
                if (observableField3 != null) {
                    bool = (Boolean) observableField3.e();
                }
                if ((j3 & j4) == 0) {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.f48441g;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        int i111111111111111111111111113 = observableInt.b;
                        int i111111111111111111111111114 = i9;
                        i5 = i111111111111111111111111113;
                        i4 = i111111111111111111111111114;
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                    } else {
                        z2 = z5;
                        i3 = i7;
                        z = z6;
                        z3 = z4;
                        i4 = i9;
                        i5 = 0;
                    }
                }
                f5 = f9;
                i6 = i10;
                f3 = f11;
            } else {
                f11 = fD2;
            }
            bool = null;
            if ((j3 & j4) == 0) {
                z2 = z5;
                i3 = i7;
                z = z6;
                z3 = z4;
                i4 = i9;
                i5 = 0;
            } else {
                if (dVar != null) {
                    observableInt = dVar.f48441g;
                } else {
                    observableInt = null;
                }
                R(10, observableInt);
                if (observableInt != null) {
                    int i111111111111111111111111115 = observableInt.b;
                    int i111111111111111111111111116 = i9;
                    i5 = i111111111111111111111111115;
                    i4 = i111111111111111111111111116;
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                } else {
                    z2 = z5;
                    i3 = i7;
                    z = z6;
                    z3 = z4;
                    i4 = i9;
                    i5 = 0;
                }
            }
            f5 = f9;
            i6 = i10;
            f3 = f11;
        } else {
            j3 = j2;
            j4 = 11264;
            j5 = 10752;
            j6 = 10496;
            j7 = 10368;
            f14 = f14;
            bool = null;
            str = null;
            iconColor = null;
            str2 = null;
            icon = null;
            gVar = null;
            aVar = null;
            hVar = null;
            aVar2 = null;
            observableField = null;
            gVar2 = null;
            str3 = null;
            hVar2 = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            z3 = false;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j8 = j3 & 12288;
        float fD3 = j8 != 0 ? androidx.databinding.z.D(f14) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if ((j3 & 10240) != 0) {
            f6 = f2;
            com.facebook.appevents.c.o0(this.w, aVar);
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.o0(this.x, aVar);
            com.facebook.appevents.c.z0(this.x, z2);
            DlsIcon dlsIcon = this.x;
            dlsIcon.getClass();
            if (icon != null) {
                dlsIcon.setIcon(icon);
            }
            com.facebook.appevents.c.d0(this.x, iconColor);
            com.facebook.appevents.c.o0(this.y, aVar);
            com.facebook.appevents.c.o0(this.z, aVar);
            com.facebook.appevents.c.z0(this.z, z3);
            androidx.transition.o.B(this.z, str2, hVar, gVar);
            com.facebook.appevents.c.o0(this.A, aVar2);
            kotlin.jvm.internal.m.d(this.B, i3);
            FrameLayout frameLayout = this.B;
            frameLayout.getClass();
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = i2;
            }
        } else {
            f6 = f2;
        }
        if ((j3 & j5) != 0) {
            kotlin.jvm.internal.m.e(this.y, bool);
        }
        if (j8 != 0) {
            kotlin.jvm.internal.m.i0(this.A, fD3);
            kotlin.jvm.internal.m.i0(this.F, fD3);
        }
        if ((j3 & 10304) != 0) {
            float f15 = f6;
            kotlin.jvm.internal.m.e0(this.A, f15);
            kotlin.jvm.internal.m.e0(this.F, f15);
        }
        if ((j3 & 10244) != 0 && androidx.databinding.z.p >= 4) {
            this.A.setContentDescription(str);
        }
        if ((j3 & j7) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.A;
            ShimmerFrameLayout shimmerFrameLayout = this.F;
            dLSLottieAnimationView.getClass();
            shimmerFrameLayout.getClass();
            if (str3 != null && !StringsKt.T(str3) && (hVar3 = hVar2) != null && gVar2 != null) {
                shimmerFrameLayout.startShimmer();
                shimmerFrameLayout.setVisibility(0);
                gVar2.a(hVar3.b(dLSLottieAnimationView.getLayoutParams().height, dLSLottieAnimationView.getLayoutParams().width, str3), dLSLottieAnimationView, new com.google.android.material.internal.l(shimmerFrameLayout, 27));
            }
        }
        if ((j3 & 10272) != 0) {
            kotlin.jvm.internal.m.e0(this.C, f5);
        }
        if ((j3 & 10241) != 0) {
            kotlin.jvm.internal.m.d(this.C, i6);
        }
        if ((j3 & j4) != 0) {
            InstaDotPageIndicator instaDotPageIndicator = this.C;
            instaDotPageIndicator.getClass();
            int i20 = i5;
            instaDotPageIndicator.c(i20);
            this.E.setCurrentItem(i20);
        }
        if ((j3 & 10256) != 0) {
            InstaDotPageIndicator instaDotPageIndicator2 = this.C;
            instaDotPageIndicator2.getClass();
            instaDotPageIndicator2.setNoOfPages(i4);
        }
        if ((j3 & 10242) != 0) {
            PopupFrame popupFrame = this.D;
            popupFrame.getClass();
            ViewGroup.LayoutParams layoutParams3 = popupFrame.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = (int) f4;
                popupFrame.setLayoutParams(layoutParams3);
            }
        }
        if ((j3 & 10248) != 0) {
            PopupFrame popupFrame2 = this.D;
            popupFrame2.getClass();
            int iFloatValue = (observableField == null || (f7 = (Float) observableField.e()) == null) ? -1 : (int) f7.floatValue();
            if (iFloatValue == -1) {
                popupFrame2.getLayoutParams().height = -2;
            } else {
                popupFrame2.getLayoutParams().height = iFloatValue;
            }
            popupFrame2.requestLayout();
        }
        if ((j3 & j6) != 0) {
            kotlin.jvm.internal.m.e0(this.E, f3);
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
            this.I = 8192L;
        }
        C();
    }
}
