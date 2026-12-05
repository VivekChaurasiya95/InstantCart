package in.swiggy.android.imPdp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.PassPrice;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.dls.im.componentkit.items.o0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public static final SparseIntArray K;
    public final DlsStrikethroughTextView A;
    public final MaxSaverPriceV2 B;
    public final OfferFlippingView C;
    public final ConstraintLayout D;
    public final UnavailableItemButtonV2 E;
    public final PassPrice F;
    public final DlsTextView G;
    public final DlsStrikethroughTextView H;
    public in.swiggy.android.imPdp.viewmodels.u I;
    public long J;
    public final DlsStrikethroughTextView w;
    public final AddItemButtonV2 x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.priceLeft, 13);
        sparseIntArray.put(in.swiggy.android.imPdp.m.addBtnLeft, 14);
        sparseIntArray.put(in.swiggy.android.imPdp.m.addBtnBottom, 15);
        sparseIntArray.put(in.swiggy.android.imPdp.m.addBtnTop, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(18, view, gVar);
        Object[] objArrX = z.x(gVar, view, 17, null, K);
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[6];
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[11];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) objArrX[8];
        MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) objArrX[9];
        OfferFlippingView offerFlippingView = (OfferFlippingView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        UnavailableItemButtonV2 unavailableItemButtonV2 = (UnavailableItemButtonV2) objArrX[12];
        PassPrice passPrice = (PassPrice) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        DlsStrikethroughTextView dlsStrikethroughTextView3 = (DlsStrikethroughTextView) objArrX[7];
        this.w = dlsStrikethroughTextView;
        this.x = addItemButtonV2;
        this.y = dlsTextView;
        this.z = appCompatImageView;
        this.A = dlsStrikethroughTextView2;
        this.B = maxSaverPriceV2;
        this.C = offerFlippingView;
        this.D = constraintLayout;
        this.E = unavailableItemButtonV2;
        this.F = passPrice;
        this.G = dlsTextView2;
        this.H = dlsStrikethroughTextView3;
        this.J = -1L;
        dlsStrikethroughTextView.setTag(null);
        addItemButtonV2.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsStrikethroughTextView2.setTag(null);
        maxSaverPriceV2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        offerFlippingView.setTag(null);
        constraintLayout.setTag(null);
        unavailableItemButtonV2.setTag(null);
        passPrice.setTag(null);
        dlsTextView2.setTag(null);
        dlsStrikethroughTextView3.setTag(null);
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
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 131072;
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
        Z((in.swiggy.android.imPdp.viewmodels.u) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imPdp.viewmodels.u uVar) {
        this.I = uVar;
        synchronized (this) {
            this.J |= 262144;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0170  */
    /* JADX WARN: Code duplicated, block: B:104:0x0177  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0188  */
    /* JADX WARN: Code duplicated, block: B:110:0x018b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0194  */
    /* JADX WARN: Code duplicated, block: B:114:0x019b  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01da  */
    /* JADX WARN: Code duplicated, block: B:129:0x01de  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:140:0x0202  */
    /* JADX WARN: Code duplicated, block: B:141:0x0209  */
    /* JADX WARN: Code duplicated, block: B:144:0x020f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0212  */
    /* JADX WARN: Code duplicated, block: B:147:0x0216  */
    /* JADX WARN: Code duplicated, block: B:148:0x0219  */
    /* JADX WARN: Code duplicated, block: B:152:0x0229  */
    /* JADX WARN: Code duplicated, block: B:154:0x022d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0232  */
    /* JADX WARN: Code duplicated, block: B:159:0x023c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0243  */
    /* JADX WARN: Code duplicated, block: B:164:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0253  */
    /* JADX WARN: Code duplicated, block: B:167:0x0258  */
    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0262  */
    /* JADX WARN: Code duplicated, block: B:171:0x0269  */
    /* JADX WARN: Code duplicated, block: B:173:0x026d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0272  */
    /* JADX WARN: Code duplicated, block: B:177:0x0277 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0279  */
    /* JADX WARN: Code duplicated, block: B:180:0x0287  */
    /* JADX WARN: Code duplicated, block: B:181:0x028a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x0298  */
    /* JADX WARN: Code duplicated, block: B:187:0x029d  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:191:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:194:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:199:0x02c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:205:0x02da  */
    /* JADX WARN: Code duplicated, block: B:206:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:208:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:209:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:211:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:213:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:216:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:218:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:219:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:221:0x0300 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x0302  */
    /* JADX WARN: Code duplicated, block: B:225:0x032a  */
    /* JADX WARN: Code duplicated, block: B:226:0x0332  */
    /* JADX WARN: Code duplicated, block: B:227:0x0338  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:372:0x05a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:375:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:378:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:381:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:386:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:389:0x05db  */
    /* JADX WARN: Code duplicated, block: B:390:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:392:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:395:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:398:0x0608  */
    /* JADX WARN: Code duplicated, block: B:401:0x0618  */
    /* JADX WARN: Code duplicated, block: B:403:0x0632  */
    /* JADX WARN: Code duplicated, block: B:406:0x063d  */
    /* JADX WARN: Code duplicated, block: B:408:0x0644  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x064d  */
    /* JADX WARN: Code duplicated, block: B:414:0x065b  */
    /* JADX WARN: Code duplicated, block: B:417:0x0669  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:420:0x0674  */
    /* JADX WARN: Code duplicated, block: B:423:0x0681  */
    /* JADX WARN: Code duplicated, block: B:426:0x0693  */
    /* JADX WARN: Code duplicated, block: B:429:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:432:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:435:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:438:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:441:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:444:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:447:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:450:0x070a  */
    /* JADX WARN: Code duplicated, block: B:453:0x0717  */
    /* JADX WARN: Code duplicated, block: B:456:0x072b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:463:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0108  */
    /* JADX WARN: Code duplicated, block: B:67:0x010e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    /* JADX WARN: Code duplicated, block: B:71:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0126  */
    /* JADX WARN: Code duplicated, block: B:77:0x0129  */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    /* JADX WARN: Code duplicated, block: B:82:0x013a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x0149  */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:93:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0159  */
    /* JADX WARN: Code duplicated, block: B:95:0x015c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0162  */
    /* JADX WARN: Code duplicated, block: B:99:0x016b A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        TextColor textColor;
        String str2;
        a0 a0Var;
        in.swiggy.dls.im.componentkit.items.n nVar;
        in.swiggy.android.dls.addbutton.g gVar;
        String str3;
        Boolean bool;
        ObservableField observableField;
        String str4;
        o0 o0Var;
        Integer num;
        ObservableField observableField2;
        String str5;
        ObservableInt observableInt;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        boolean z7;
        int i4;
        boolean z8;
        boolean zIsEmpty;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        String str6;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        a0 a0Var2;
        boolean z17;
        o0 o0Var2;
        boolean z18;
        float f2;
        float f3;
        long j7;
        boolean z19;
        float f4;
        float f5;
        boolean z20;
        Boolean bool2;
        long j8;
        AddItemButtonV2 addItemButtonV2;
        ObservableField observableField3;
        Resources resources;
        int i5;
        int i6;
        a0 a0Var3;
        ObservableField observableField4;
        long j9;
        boolean z21;
        String str7;
        boolean z22;
        String str8;
        TextColor textColor2;
        boolean z23;
        String str9;
        boolean z24;
        o0 o0Var3;
        Integer num2;
        ObservableField observableField5;
        boolean z25;
        String str10;
        long j10;
        String str11;
        long j11;
        boolean z26;
        long j12;
        ObservableField observableField6;
        String str12;
        boolean zIsEmpty2;
        long j13;
        ObservableInt observableInt2;
        int i7;
        boolean z27;
        long j14;
        boolean z28;
        ObservableField observableField7;
        String str13;
        boolean zIsEmpty3;
        ObservableField observableField8;
        ObservableField observableField9;
        ObservableBoolean observableBoolean;
        ObservableField observableField10;
        ObservableField observableField11;
        ObservableField observableField12;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.h hVar;
        ObservableField observableField13;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.u uVar = this.I;
        ObservableField observableField14 = null;
        if ((1048575 & j2) != 0) {
            if ((j2 & 786433) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt4 = uVar != null ? uVar.R3 : null;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i6 = observableInt4.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 786434) == 0) {
                str = null;
            } else {
                ObservableField observableField15 = uVar != null ? uVar.J2 : null;
                R(1, observableField15);
                if (observableField15 != null) {
                    str = (String) observableField15.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 786436) != 0) {
                z = true;
                ObservableField observableField16 = uVar != null ? uVar.d3 : null;
                j3 = FileUtils.ONE_GB;
                R(2, observableField16);
                if (observableField16 != null) {
                    a0Var3 = (a0) observableField16.e();
                }
                if ((j2 & 786440) == 0) {
                    nVar = null;
                } else {
                    if (uVar != null) {
                        hVar = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.h) uVar.u4.getF87262a();
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        observableField13 = hVar.z;
                    } else {
                        observableField13 = null;
                    }
                    R(3, observableField13);
                    if (observableField13 != null) {
                        nVar = (in.swiggy.dls.im.componentkit.items.n) observableField13.e();
                    } else {
                        nVar = null;
                    }
                }
                if ((j2 & 786448) != 0) {
                    if (uVar != null) {
                        observableBoolean3 = uVar.S2;
                    } else {
                        observableBoolean3 = null;
                    }
                    j4 = 2147483648L;
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z4 = observableBoolean3.b;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                } else {
                    j4 = 2147483648L;
                    z4 = false;
                    z5 = false;
                }
                if ((j2 & 786464) != 0) {
                    if (uVar != null) {
                        observableInt3 = uVar.P2;
                    } else {
                        observableInt3 = null;
                    }
                    j5 = 819200;
                    R(5, observableInt3);
                    i3 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j2 & 786496) != 0) {
                        if (uVar != null) {
                            observableField4 = uVar.M2;
                        } else {
                            observableField4 = null;
                        }
                        R(6, observableField4);
                        if (observableField4 != null) {
                            bool = (Boolean) observableField4.e();
                        } else {
                            bool = null;
                        }
                    } else {
                        observableField4 = null;
                        bool = null;
                    }
                    j9 = j2 & 919680;
                    if (j9 != 0) {
                        if (uVar != null) {
                            observableBoolean2 = uVar.g3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z21 = observableBoolean2.b;
                        } else {
                            z21 = false;
                        }
                        if (j9 != 0) {
                            if (z21) {
                                j2 |= 8388608;
                            } else {
                                j2 |= 4194304;
                            }
                        }
                    } else {
                        z21 = false;
                    }
                    if ((j2 & 786688) == 0) {
                        gVar = null;
                    } else {
                        if (uVar != null) {
                            observableField12 = uVar.R2;
                        } else {
                            observableField12 = null;
                        }
                        R(8, observableField12);
                        if (observableField12 != null) {
                            gVar = (in.swiggy.android.dls.addbutton.g) observableField12.e();
                        } else {
                            gVar = null;
                        }
                    }
                    if ((j2 & 786944) == 0) {
                        str7 = null;
                    } else {
                        if (uVar != null) {
                            observableField11 = uVar.T2;
                        } else {
                            observableField11 = null;
                        }
                        R(9, observableField11);
                        if (observableField11 != null) {
                            str7 = (String) observableField11.e();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j2 & 861184) != 0) {
                        if (uVar != null) {
                            observableField10 = uVar.L2;
                            observableField9 = uVar.r3;
                            observableBoolean = uVar.p3;
                        } else {
                            observableField9 = null;
                            observableBoolean = null;
                            observableField10 = null;
                        }
                        z22 = z21;
                        R(10, observableField10);
                        R(13, observableField9);
                        R(16, observableBoolean);
                        if (observableField10 != null) {
                            textColor2 = (TextColor) observableField10.e();
                        } else {
                            textColor2 = null;
                        }
                        if (observableField9 != null) {
                            str8 = (String) observableField9.e();
                        } else {
                            str8 = null;
                        }
                        z23 = observableBoolean != null ? observableBoolean.b : false;
                        if ((j2 & 788480) != 0) {
                            if (uVar != null) {
                                observableField5 = uVar.f3;
                            } else {
                                observableField5 = null;
                            }
                            str9 = str8;
                            R(11, observableField5);
                            if (observableField5 != null) {
                                o0Var3 = (o0) observableField5.e();
                            } else {
                                o0Var3 = null;
                            }
                            z24 = z23;
                            if (o0Var3 != null) {
                                num2 = o0Var3.f83927a;
                            } else {
                                num2 = null;
                            }
                            z25 = num2 != null ? z : false;
                            if ((j2 & 790528) != 0) {
                                o0Var = o0Var3;
                                if (uVar != null) {
                                    observableField8 = uVar.K2;
                                } else {
                                    observableField8 = null;
                                }
                                num = num2;
                                R(12, observableField8);
                                if (observableField8 != null) {
                                    str10 = (String) observableField8.e();
                                }
                                j10 = j2 & 835584;
                                str11 = str10;
                                if (j10 != 0) {
                                    if (uVar != null) {
                                        observableField7 = uVar.N2;
                                    } else {
                                        observableField7 = null;
                                    }
                                    R(14, observableField7);
                                    if (observableField7 != null) {
                                        str13 = (String) observableField7.e();
                                    } else {
                                        str13 = null;
                                    }
                                    if (str13 != null) {
                                        zIsEmpty3 = str13.isEmpty();
                                    } else {
                                        zIsEmpty3 = false;
                                    }
                                    boolean z29 = !zIsEmpty3;
                                    if (j10 != 0) {
                                        if (zIsEmpty3) {
                                            j2 |= 17179869184L;
                                        } else {
                                            j2 |= 34359738368L;
                                        }
                                    }
                                    long j15 = j2;
                                    z26 = z29;
                                    j11 = j15;
                                } else {
                                    j11 = j2;
                                    z26 = false;
                                }
                                j12 = j11;
                                if ((j11 & j5) != 0) {
                                    if (uVar != null) {
                                        observableField6 = uVar.H2;
                                    } else {
                                        observableField6 = null;
                                    }
                                    R(15, observableField6);
                                    if (observableField6 != null) {
                                        str12 = (String) observableField6.e();
                                    } else {
                                        str12 = null;
                                    }
                                    if (str12 != null) {
                                        zIsEmpty2 = str12.isEmpty();
                                    } else {
                                        zIsEmpty2 = false;
                                    }
                                    z10 = !zIsEmpty2;
                                } else {
                                    observableField6 = null;
                                    str12 = null;
                                    zIsEmpty2 = false;
                                    z10 = false;
                                }
                                j13 = j12 & 919616;
                                observableField2 = observableField6;
                                if (j13 != 0) {
                                    if (uVar != null) {
                                        observableInt2 = uVar.e3;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str5 = str12;
                                    R(17, observableInt2);
                                    if (observableInt2 != null) {
                                        i7 = observableInt2.b;
                                    } else {
                                        i7 = 0;
                                    }
                                    if (i7 == 0) {
                                        z27 = z;
                                    } else {
                                        z27 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z27) {
                                            j12 |= j4;
                                        } else {
                                            j12 |= j3;
                                        }
                                    }
                                    j14 = j12 & 919552;
                                    observableInt = observableInt2;
                                    if (j14 != 0) {
                                        if (i7 == 8) {
                                            z28 = z;
                                        } else {
                                            z28 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z28) {
                                                j12 |= 137438953472L;
                                            } else {
                                                j12 |= 68719476736L;
                                            }
                                        }
                                        z7 = z28;
                                    } else {
                                        z7 = false;
                                    }
                                    i2 = i6;
                                    z2 = z24;
                                    observableField = observableField4;
                                    z6 = z26;
                                    boolean z30 = z22;
                                    i4 = i7;
                                    textColor = textColor2;
                                    str2 = str9;
                                    z8 = z27;
                                    observableField14 = observableField5;
                                    str3 = str11;
                                    zIsEmpty = zIsEmpty2;
                                    j6 = j12;
                                    z9 = z25;
                                    str4 = str7;
                                    a0Var = a0Var3;
                                    z3 = z30;
                                } else {
                                    str5 = str12;
                                    textColor = textColor2;
                                    str = str;
                                    bool = bool;
                                    observableInt = null;
                                    str2 = str9;
                                    z7 = false;
                                    z8 = false;
                                    i2 = i6;
                                    observableField14 = observableField5;
                                    z2 = z24;
                                    str3 = str11;
                                    observableField = observableField4;
                                    z6 = z26;
                                    zIsEmpty = zIsEmpty2;
                                    j6 = j12;
                                    z9 = z25;
                                    str4 = str7;
                                    a0Var = a0Var3;
                                    z3 = z22;
                                    i4 = 0;
                                }
                            } else {
                                o0Var = o0Var3;
                                num = num2;
                            }
                            str10 = null;
                            j10 = j2 & 835584;
                            str11 = str10;
                            if (j10 != 0) {
                                if (uVar != null) {
                                    observableField7 = uVar.N2;
                                } else {
                                    observableField7 = null;
                                }
                                R(14, observableField7);
                                if (observableField7 != null) {
                                    str13 = (String) observableField7.e();
                                } else {
                                    str13 = null;
                                }
                                if (str13 != null) {
                                    zIsEmpty3 = str13.isEmpty();
                                } else {
                                    zIsEmpty3 = false;
                                }
                                boolean z210 = !zIsEmpty3;
                                if (j10 != 0) {
                                    if (zIsEmpty3) {
                                        j2 |= 34359738368L;
                                    } else {
                                        j2 |= 17179869184L;
                                    }
                                }
                                long j16 = j2;
                                z26 = z210;
                                j11 = j16;
                            } else {
                                j11 = j2;
                                z26 = false;
                            }
                            j12 = j11;
                            if ((j11 & j5) != 0) {
                                if (uVar != null) {
                                    observableField6 = uVar.H2;
                                } else {
                                    observableField6 = null;
                                }
                                R(15, observableField6);
                                if (observableField6 != null) {
                                    str12 = (String) observableField6.e();
                                } else {
                                    str12 = null;
                                }
                                if (str12 != null) {
                                    zIsEmpty2 = str12.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z10 = !zIsEmpty2;
                            } else {
                                observableField6 = null;
                                str12 = null;
                                zIsEmpty2 = false;
                                z10 = false;
                            }
                            j13 = j12 & 919616;
                            observableField2 = observableField6;
                            if (j13 != 0) {
                                if (uVar != null) {
                                    observableInt2 = uVar.e3;
                                } else {
                                    observableInt2 = null;
                                }
                                str5 = str12;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i7 = observableInt2.b;
                                } else {
                                    i7 = 0;
                                }
                                if (i7 == 0) {
                                    z27 = z;
                                } else {
                                    z27 = false;
                                }
                                if (j13 != 0) {
                                    if (z27) {
                                        j12 |= j4;
                                    } else {
                                        j12 |= j3;
                                    }
                                }
                                j14 = j12 & 919552;
                                observableInt = observableInt2;
                                if (j14 != 0) {
                                    if (i7 == 8) {
                                        z28 = z;
                                    } else {
                                        z28 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z28) {
                                            j12 |= 137438953472L;
                                        } else {
                                            j12 |= 68719476736L;
                                        }
                                    }
                                    z7 = z28;
                                } else {
                                    z7 = false;
                                }
                                i2 = i6;
                                z2 = z24;
                                observableField = observableField4;
                                z6 = z26;
                                boolean z31 = z22;
                                i4 = i7;
                                textColor = textColor2;
                                str2 = str9;
                                z8 = z27;
                                observableField14 = observableField5;
                                str3 = str11;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z31;
                            } else {
                                str5 = str12;
                                textColor = textColor2;
                                str = str;
                                bool = bool;
                                observableInt = null;
                                str2 = str9;
                                z7 = false;
                                z8 = false;
                                i2 = i6;
                                observableField14 = observableField5;
                                z2 = z24;
                                str3 = str11;
                                observableField = observableField4;
                                z6 = z26;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z22;
                                i4 = 0;
                            }
                        } else {
                            str9 = str8;
                            z24 = z23;
                            o0Var3 = null;
                            num2 = null;
                            observableField5 = null;
                        }
                        if ((j2 & 790528) != 0) {
                            o0Var = o0Var3;
                            if (uVar != null) {
                                observableField8 = uVar.K2;
                            } else {
                                observableField8 = null;
                            }
                            num = num2;
                            R(12, observableField8);
                            if (observableField8 != null) {
                                str10 = (String) observableField8.e();
                            }
                            j10 = j2 & 835584;
                            str11 = str10;
                            if (j10 != 0) {
                                if (uVar != null) {
                                    observableField7 = uVar.N2;
                                } else {
                                    observableField7 = null;
                                }
                                R(14, observableField7);
                                if (observableField7 != null) {
                                    str13 = (String) observableField7.e();
                                } else {
                                    str13 = null;
                                }
                                if (str13 != null) {
                                    zIsEmpty3 = str13.isEmpty();
                                } else {
                                    zIsEmpty3 = false;
                                }
                                boolean z211 = !zIsEmpty3;
                                if (j10 != 0) {
                                    if (zIsEmpty3) {
                                        j2 |= 34359738368L;
                                    } else {
                                        j2 |= 17179869184L;
                                    }
                                }
                                long j17 = j2;
                                z26 = z211;
                                j11 = j17;
                            } else {
                                j11 = j2;
                                z26 = false;
                            }
                            j12 = j11;
                            if ((j11 & j5) != 0) {
                                if (uVar != null) {
                                    observableField6 = uVar.H2;
                                } else {
                                    observableField6 = null;
                                }
                                R(15, observableField6);
                                if (observableField6 != null) {
                                    str12 = (String) observableField6.e();
                                } else {
                                    str12 = null;
                                }
                                if (str12 != null) {
                                    zIsEmpty2 = str12.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z10 = !zIsEmpty2;
                            } else {
                                observableField6 = null;
                                str12 = null;
                                zIsEmpty2 = false;
                                z10 = false;
                            }
                            j13 = j12 & 919616;
                            observableField2 = observableField6;
                            if (j13 != 0) {
                                if (uVar != null) {
                                    observableInt2 = uVar.e3;
                                } else {
                                    observableInt2 = null;
                                }
                                str5 = str12;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i7 = observableInt2.b;
                                } else {
                                    i7 = 0;
                                }
                                if (i7 == 0) {
                                    z27 = z;
                                } else {
                                    z27 = false;
                                }
                                if (j13 != 0) {
                                    if (z27) {
                                        j12 |= j4;
                                    } else {
                                        j12 |= j3;
                                    }
                                }
                                j14 = j12 & 919552;
                                observableInt = observableInt2;
                                if (j14 != 0) {
                                    if (i7 == 8) {
                                        z28 = z;
                                    } else {
                                        z28 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z28) {
                                            j12 |= 137438953472L;
                                        } else {
                                            j12 |= 68719476736L;
                                        }
                                    }
                                    z7 = z28;
                                } else {
                                    z7 = false;
                                }
                                i2 = i6;
                                z2 = z24;
                                observableField = observableField4;
                                z6 = z26;
                                boolean z32 = z22;
                                i4 = i7;
                                textColor = textColor2;
                                str2 = str9;
                                z8 = z27;
                                observableField14 = observableField5;
                                str3 = str11;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z32;
                            } else {
                                str5 = str12;
                                textColor = textColor2;
                                str = str;
                                bool = bool;
                                observableInt = null;
                                str2 = str9;
                                z7 = false;
                                z8 = false;
                                i2 = i6;
                                observableField14 = observableField5;
                                z2 = z24;
                                str3 = str11;
                                observableField = observableField4;
                                z6 = z26;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z22;
                                i4 = 0;
                            }
                        } else {
                            o0Var = o0Var3;
                            num = num2;
                        }
                        str10 = null;
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z212 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j18 = j2;
                            z26 = z212;
                            j11 = j18;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z33 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z33;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        j2 = j2;
                        z22 = z21;
                        str8 = null;
                        textColor2 = null;
                    }
                    if ((j2 & 788480) != 0) {
                        if (uVar != null) {
                            observableField5 = uVar.f3;
                        } else {
                            observableField5 = null;
                        }
                        str9 = str8;
                        R(11, observableField5);
                        if (observableField5 != null) {
                            o0Var3 = (o0) observableField5.e();
                        } else {
                            o0Var3 = null;
                        }
                        z24 = z23;
                        if (o0Var3 != null) {
                            num2 = o0Var3.f83927a;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                        }
                        if ((j2 & 790528) != 0) {
                            o0Var = o0Var3;
                            if (uVar != null) {
                                observableField8 = uVar.K2;
                            } else {
                                observableField8 = null;
                            }
                            num = num2;
                            R(12, observableField8);
                            if (observableField8 != null) {
                                str10 = (String) observableField8.e();
                            }
                            j10 = j2 & 835584;
                            str11 = str10;
                            if (j10 != 0) {
                                if (uVar != null) {
                                    observableField7 = uVar.N2;
                                } else {
                                    observableField7 = null;
                                }
                                R(14, observableField7);
                                if (observableField7 != null) {
                                    str13 = (String) observableField7.e();
                                } else {
                                    str13 = null;
                                }
                                if (str13 != null) {
                                    zIsEmpty3 = str13.isEmpty();
                                } else {
                                    zIsEmpty3 = false;
                                }
                                boolean z213 = !zIsEmpty3;
                                if (j10 != 0) {
                                    if (zIsEmpty3) {
                                        j2 |= 34359738368L;
                                    } else {
                                        j2 |= 17179869184L;
                                    }
                                }
                                long j19 = j2;
                                z26 = z213;
                                j11 = j19;
                            } else {
                                j11 = j2;
                                z26 = false;
                            }
                            j12 = j11;
                            if ((j11 & j5) != 0) {
                                if (uVar != null) {
                                    observableField6 = uVar.H2;
                                } else {
                                    observableField6 = null;
                                }
                                R(15, observableField6);
                                if (observableField6 != null) {
                                    str12 = (String) observableField6.e();
                                } else {
                                    str12 = null;
                                }
                                if (str12 != null) {
                                    zIsEmpty2 = str12.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z10 = !zIsEmpty2;
                            } else {
                                observableField6 = null;
                                str12 = null;
                                zIsEmpty2 = false;
                                z10 = false;
                            }
                            j13 = j12 & 919616;
                            observableField2 = observableField6;
                            if (j13 != 0) {
                                if (uVar != null) {
                                    observableInt2 = uVar.e3;
                                } else {
                                    observableInt2 = null;
                                }
                                str5 = str12;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i7 = observableInt2.b;
                                } else {
                                    i7 = 0;
                                }
                                if (i7 == 0) {
                                    z27 = z;
                                } else {
                                    z27 = false;
                                }
                                if (j13 != 0) {
                                    if (z27) {
                                        j12 |= j4;
                                    } else {
                                        j12 |= j3;
                                    }
                                }
                                j14 = j12 & 919552;
                                observableInt = observableInt2;
                                if (j14 != 0) {
                                    if (i7 == 8) {
                                        z28 = z;
                                    } else {
                                        z28 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z28) {
                                            j12 |= 137438953472L;
                                        } else {
                                            j12 |= 68719476736L;
                                        }
                                    }
                                    z7 = z28;
                                } else {
                                    z7 = false;
                                }
                                i2 = i6;
                                z2 = z24;
                                observableField = observableField4;
                                z6 = z26;
                                boolean z34 = z22;
                                i4 = i7;
                                textColor = textColor2;
                                str2 = str9;
                                z8 = z27;
                                observableField14 = observableField5;
                                str3 = str11;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z34;
                            } else {
                                str5 = str12;
                                textColor = textColor2;
                                str = str;
                                bool = bool;
                                observableInt = null;
                                str2 = str9;
                                z7 = false;
                                z8 = false;
                                i2 = i6;
                                observableField14 = observableField5;
                                z2 = z24;
                                str3 = str11;
                                observableField = observableField4;
                                z6 = z26;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z22;
                                i4 = 0;
                            }
                        } else {
                            o0Var = o0Var3;
                            num = num2;
                        }
                        str10 = null;
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z214 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j110 = j2;
                            z26 = z214;
                            j11 = j110;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z35 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z35;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        str9 = str8;
                        z24 = z23;
                        o0Var3 = null;
                        num2 = null;
                        observableField5 = null;
                    }
                    if ((j2 & 790528) != 0) {
                        o0Var = o0Var3;
                        if (uVar != null) {
                            observableField8 = uVar.K2;
                        } else {
                            observableField8 = null;
                        }
                        num = num2;
                        R(12, observableField8);
                        if (observableField8 != null) {
                            str10 = (String) observableField8.e();
                        }
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z215 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j111 = j2;
                            z26 = z215;
                            j11 = j111;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z36 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z36;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        o0Var = o0Var3;
                        num = num2;
                    }
                    str10 = null;
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z216 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j112 = j2;
                        z26 = z216;
                        j11 = j112;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z37 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z37;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    j5 = 819200;
                }
                if ((j2 & 786496) != 0) {
                    if (uVar != null) {
                        observableField4 = uVar.M2;
                    } else {
                        observableField4 = null;
                    }
                    R(6, observableField4);
                    if (observableField4 != null) {
                        bool = (Boolean) observableField4.e();
                    } else {
                        bool = null;
                    }
                } else {
                    observableField4 = null;
                    bool = null;
                }
                j9 = j2 & 919680;
                if (j9 != 0) {
                    if (uVar != null) {
                        observableBoolean2 = uVar.g3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z21 = observableBoolean2.b;
                    } else {
                        z21 = false;
                    }
                    if (j9 != 0) {
                        if (z21) {
                            j2 |= 8388608;
                        } else {
                            j2 |= 4194304;
                        }
                    }
                } else {
                    z21 = false;
                }
                if ((j2 & 786688) == 0) {
                    gVar = null;
                } else {
                    if (uVar != null) {
                        observableField12 = uVar.R2;
                    } else {
                        observableField12 = null;
                    }
                    R(8, observableField12);
                    if (observableField12 != null) {
                        gVar = (in.swiggy.android.dls.addbutton.g) observableField12.e();
                    } else {
                        gVar = null;
                    }
                }
                if ((j2 & 786944) == 0) {
                    str7 = null;
                } else {
                    if (uVar != null) {
                        observableField11 = uVar.T2;
                    } else {
                        observableField11 = null;
                    }
                    R(9, observableField11);
                    if (observableField11 != null) {
                        str7 = (String) observableField11.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & 861184) != 0) {
                    if (uVar != null) {
                        observableField10 = uVar.L2;
                        observableField9 = uVar.r3;
                        observableBoolean = uVar.p3;
                    } else {
                        observableField9 = null;
                        observableBoolean = null;
                        observableField10 = null;
                    }
                    z22 = z21;
                    R(10, observableField10);
                    R(13, observableField9);
                    R(16, observableBoolean);
                    if (observableField10 != null) {
                        textColor2 = (TextColor) observableField10.e();
                    } else {
                        textColor2 = null;
                    }
                    if (observableField9 != null) {
                        str8 = (String) observableField9.e();
                    } else {
                        str8 = null;
                    }
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 788480) != 0) {
                        if (uVar != null) {
                            observableField5 = uVar.f3;
                        } else {
                            observableField5 = null;
                        }
                        str9 = str8;
                        R(11, observableField5);
                        if (observableField5 != null) {
                            o0Var3 = (o0) observableField5.e();
                        } else {
                            o0Var3 = null;
                        }
                        z24 = z23;
                        if (o0Var3 != null) {
                            num2 = o0Var3.f83927a;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                        }
                        if ((j2 & 790528) != 0) {
                            o0Var = o0Var3;
                            if (uVar != null) {
                                observableField8 = uVar.K2;
                            } else {
                                observableField8 = null;
                            }
                            num = num2;
                            R(12, observableField8);
                            if (observableField8 != null) {
                                str10 = (String) observableField8.e();
                            }
                            j10 = j2 & 835584;
                            str11 = str10;
                            if (j10 != 0) {
                                if (uVar != null) {
                                    observableField7 = uVar.N2;
                                } else {
                                    observableField7 = null;
                                }
                                R(14, observableField7);
                                if (observableField7 != null) {
                                    str13 = (String) observableField7.e();
                                } else {
                                    str13 = null;
                                }
                                if (str13 != null) {
                                    zIsEmpty3 = str13.isEmpty();
                                } else {
                                    zIsEmpty3 = false;
                                }
                                boolean z217 = !zIsEmpty3;
                                if (j10 != 0) {
                                    if (zIsEmpty3) {
                                        j2 |= 34359738368L;
                                    } else {
                                        j2 |= 17179869184L;
                                    }
                                }
                                long j113 = j2;
                                z26 = z217;
                                j11 = j113;
                            } else {
                                j11 = j2;
                                z26 = false;
                            }
                            j12 = j11;
                            if ((j11 & j5) != 0) {
                                if (uVar != null) {
                                    observableField6 = uVar.H2;
                                } else {
                                    observableField6 = null;
                                }
                                R(15, observableField6);
                                if (observableField6 != null) {
                                    str12 = (String) observableField6.e();
                                } else {
                                    str12 = null;
                                }
                                if (str12 != null) {
                                    zIsEmpty2 = str12.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z10 = !zIsEmpty2;
                            } else {
                                observableField6 = null;
                                str12 = null;
                                zIsEmpty2 = false;
                                z10 = false;
                            }
                            j13 = j12 & 919616;
                            observableField2 = observableField6;
                            if (j13 != 0) {
                                if (uVar != null) {
                                    observableInt2 = uVar.e3;
                                } else {
                                    observableInt2 = null;
                                }
                                str5 = str12;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i7 = observableInt2.b;
                                } else {
                                    i7 = 0;
                                }
                                if (i7 == 0) {
                                    z27 = z;
                                } else {
                                    z27 = false;
                                }
                                if (j13 != 0) {
                                    if (z27) {
                                        j12 |= j4;
                                    } else {
                                        j12 |= j3;
                                    }
                                }
                                j14 = j12 & 919552;
                                observableInt = observableInt2;
                                if (j14 != 0) {
                                    if (i7 == 8) {
                                        z28 = z;
                                    } else {
                                        z28 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z28) {
                                            j12 |= 137438953472L;
                                        } else {
                                            j12 |= 68719476736L;
                                        }
                                    }
                                    z7 = z28;
                                } else {
                                    z7 = false;
                                }
                                i2 = i6;
                                z2 = z24;
                                observableField = observableField4;
                                z6 = z26;
                                boolean z38 = z22;
                                i4 = i7;
                                textColor = textColor2;
                                str2 = str9;
                                z8 = z27;
                                observableField14 = observableField5;
                                str3 = str11;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z38;
                            } else {
                                str5 = str12;
                                textColor = textColor2;
                                str = str;
                                bool = bool;
                                observableInt = null;
                                str2 = str9;
                                z7 = false;
                                z8 = false;
                                i2 = i6;
                                observableField14 = observableField5;
                                z2 = z24;
                                str3 = str11;
                                observableField = observableField4;
                                z6 = z26;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z22;
                                i4 = 0;
                            }
                        } else {
                            o0Var = o0Var3;
                            num = num2;
                        }
                        str10 = null;
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z218 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j114 = j2;
                            z26 = z218;
                            j11 = j114;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z39 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z39;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        str9 = str8;
                        z24 = z23;
                        o0Var3 = null;
                        num2 = null;
                        observableField5 = null;
                    }
                    if ((j2 & 790528) != 0) {
                        o0Var = o0Var3;
                        if (uVar != null) {
                            observableField8 = uVar.K2;
                        } else {
                            observableField8 = null;
                        }
                        num = num2;
                        R(12, observableField8);
                        if (observableField8 != null) {
                            str10 = (String) observableField8.e();
                        }
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z219 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j115 = j2;
                            z26 = z219;
                            j11 = j115;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z310 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z310;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        o0Var = o0Var3;
                        num = num2;
                    }
                    str10 = null;
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z2110 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j116 = j2;
                        z26 = z2110;
                        j11 = j116;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z311 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z311;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    j2 = j2;
                    z22 = z21;
                    str8 = null;
                    textColor2 = null;
                }
                if ((j2 & 788480) != 0) {
                    if (uVar != null) {
                        observableField5 = uVar.f3;
                    } else {
                        observableField5 = null;
                    }
                    str9 = str8;
                    R(11, observableField5);
                    if (observableField5 != null) {
                        o0Var3 = (o0) observableField5.e();
                    } else {
                        o0Var3 = null;
                    }
                    z24 = z23;
                    if (o0Var3 != null) {
                        num2 = o0Var3.f83927a;
                    } else {
                        num2 = null;
                    }
                    if (num2 != null) {
                    }
                    if ((j2 & 790528) != 0) {
                        o0Var = o0Var3;
                        if (uVar != null) {
                            observableField8 = uVar.K2;
                        } else {
                            observableField8 = null;
                        }
                        num = num2;
                        R(12, observableField8);
                        if (observableField8 != null) {
                            str10 = (String) observableField8.e();
                        }
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z2111 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j117 = j2;
                            z26 = z2111;
                            j11 = j117;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z312 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z312;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        o0Var = o0Var3;
                        num = num2;
                    }
                    str10 = null;
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z2112 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j118 = j2;
                        z26 = z2112;
                        j11 = j118;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z313 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z313;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    str9 = str8;
                    z24 = z23;
                    o0Var3 = null;
                    num2 = null;
                    observableField5 = null;
                }
                if ((j2 & 790528) != 0) {
                    o0Var = o0Var3;
                    if (uVar != null) {
                        observableField8 = uVar.K2;
                    } else {
                        observableField8 = null;
                    }
                    num = num2;
                    R(12, observableField8);
                    if (observableField8 != null) {
                        str10 = (String) observableField8.e();
                    }
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z2113 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j119 = j2;
                        z26 = z2113;
                        j11 = j119;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z314 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z314;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    o0Var = o0Var3;
                    num = num2;
                }
                str10 = null;
                j10 = j2 & 835584;
                str11 = str10;
                if (j10 != 0) {
                    if (uVar != null) {
                        observableField7 = uVar.N2;
                    } else {
                        observableField7 = null;
                    }
                    R(14, observableField7);
                    if (observableField7 != null) {
                        str13 = (String) observableField7.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z2114 = !zIsEmpty3;
                    if (j10 != 0) {
                        if (zIsEmpty3) {
                            j2 |= 34359738368L;
                        } else {
                            j2 |= 17179869184L;
                        }
                    }
                    long j1110 = j2;
                    z26 = z2114;
                    j11 = j1110;
                } else {
                    j11 = j2;
                    z26 = false;
                }
                j12 = j11;
                if ((j11 & j5) != 0) {
                    if (uVar != null) {
                        observableField6 = uVar.H2;
                    } else {
                        observableField6 = null;
                    }
                    R(15, observableField6);
                    if (observableField6 != null) {
                        str12 = (String) observableField6.e();
                    } else {
                        str12 = null;
                    }
                    if (str12 != null) {
                        zIsEmpty2 = str12.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z10 = !zIsEmpty2;
                } else {
                    observableField6 = null;
                    str12 = null;
                    zIsEmpty2 = false;
                    z10 = false;
                }
                j13 = j12 & 919616;
                observableField2 = observableField6;
                if (j13 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    str5 = str12;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (i7 == 0) {
                        z27 = z;
                    } else {
                        z27 = false;
                    }
                    if (j13 != 0) {
                        if (z27) {
                            j12 |= j4;
                        } else {
                            j12 |= j3;
                        }
                    }
                    j14 = j12 & 919552;
                    observableInt = observableInt2;
                    if (j14 != 0) {
                        if (i7 == 8) {
                            z28 = z;
                        } else {
                            z28 = false;
                        }
                        if (j14 != 0) {
                            if (z28) {
                                j12 |= 137438953472L;
                            } else {
                                j12 |= 68719476736L;
                            }
                        }
                        z7 = z28;
                    } else {
                        z7 = false;
                    }
                    i2 = i6;
                    z2 = z24;
                    observableField = observableField4;
                    z6 = z26;
                    boolean z315 = z22;
                    i4 = i7;
                    textColor = textColor2;
                    str2 = str9;
                    z8 = z27;
                    observableField14 = observableField5;
                    str3 = str11;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z315;
                } else {
                    str5 = str12;
                    textColor = textColor2;
                    str = str;
                    bool = bool;
                    observableInt = null;
                    str2 = str9;
                    z7 = false;
                    z8 = false;
                    i2 = i6;
                    observableField14 = observableField5;
                    z2 = z24;
                    str3 = str11;
                    observableField = observableField4;
                    z6 = z26;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z22;
                    i4 = 0;
                }
            } else {
                z = true;
                j3 = FileUtils.ONE_GB;
            }
            a0Var3 = null;
            if ((j2 & 786440) == 0) {
                nVar = null;
            } else {
                if (uVar != null) {
                    hVar = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.h) uVar.u4.getF87262a();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    observableField13 = hVar.z;
                } else {
                    observableField13 = null;
                }
                R(3, observableField13);
                if (observableField13 != null) {
                    nVar = (in.swiggy.dls.im.componentkit.items.n) observableField13.e();
                } else {
                    nVar = null;
                }
            }
            if ((j2 & 786448) != 0) {
                if (uVar != null) {
                    observableBoolean3 = uVar.S2;
                } else {
                    observableBoolean3 = null;
                }
                j4 = 2147483648L;
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z4 = observableBoolean3.b;
                } else {
                    z4 = false;
                }
                z5 = !z4;
            } else {
                j4 = 2147483648L;
                z4 = false;
                z5 = false;
            }
            if ((j2 & 786464) != 0) {
                if (uVar != null) {
                    observableInt3 = uVar.P2;
                } else {
                    observableInt3 = null;
                }
                j5 = 819200;
                R(5, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j2 & 786496) != 0) {
                    if (uVar != null) {
                        observableField4 = uVar.M2;
                    } else {
                        observableField4 = null;
                    }
                    R(6, observableField4);
                    if (observableField4 != null) {
                        bool = (Boolean) observableField4.e();
                    } else {
                        bool = null;
                    }
                } else {
                    observableField4 = null;
                    bool = null;
                }
                j9 = j2 & 919680;
                if (j9 != 0) {
                    if (uVar != null) {
                        observableBoolean2 = uVar.g3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z21 = observableBoolean2.b;
                    } else {
                        z21 = false;
                    }
                    if (j9 != 0) {
                        if (z21) {
                            j2 |= 8388608;
                        } else {
                            j2 |= 4194304;
                        }
                    }
                } else {
                    z21 = false;
                }
                if ((j2 & 786688) == 0) {
                    gVar = null;
                } else {
                    if (uVar != null) {
                        observableField12 = uVar.R2;
                    } else {
                        observableField12 = null;
                    }
                    R(8, observableField12);
                    if (observableField12 != null) {
                        gVar = (in.swiggy.android.dls.addbutton.g) observableField12.e();
                    } else {
                        gVar = null;
                    }
                }
                if ((j2 & 786944) == 0) {
                    str7 = null;
                } else {
                    if (uVar != null) {
                        observableField11 = uVar.T2;
                    } else {
                        observableField11 = null;
                    }
                    R(9, observableField11);
                    if (observableField11 != null) {
                        str7 = (String) observableField11.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & 861184) != 0) {
                    if (uVar != null) {
                        observableField10 = uVar.L2;
                        observableField9 = uVar.r3;
                        observableBoolean = uVar.p3;
                    } else {
                        observableField9 = null;
                        observableBoolean = null;
                        observableField10 = null;
                    }
                    z22 = z21;
                    R(10, observableField10);
                    R(13, observableField9);
                    R(16, observableBoolean);
                    if (observableField10 != null) {
                        textColor2 = (TextColor) observableField10.e();
                    } else {
                        textColor2 = null;
                    }
                    if (observableField9 != null) {
                        str8 = (String) observableField9.e();
                    } else {
                        str8 = null;
                    }
                    if (observableBoolean != null) {
                    }
                    if ((j2 & 788480) != 0) {
                        if (uVar != null) {
                            observableField5 = uVar.f3;
                        } else {
                            observableField5 = null;
                        }
                        str9 = str8;
                        R(11, observableField5);
                        if (observableField5 != null) {
                            o0Var3 = (o0) observableField5.e();
                        } else {
                            o0Var3 = null;
                        }
                        z24 = z23;
                        if (o0Var3 != null) {
                            num2 = o0Var3.f83927a;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                        }
                        if ((j2 & 790528) != 0) {
                            o0Var = o0Var3;
                            if (uVar != null) {
                                observableField8 = uVar.K2;
                            } else {
                                observableField8 = null;
                            }
                            num = num2;
                            R(12, observableField8);
                            if (observableField8 != null) {
                                str10 = (String) observableField8.e();
                            }
                            j10 = j2 & 835584;
                            str11 = str10;
                            if (j10 != 0) {
                                if (uVar != null) {
                                    observableField7 = uVar.N2;
                                } else {
                                    observableField7 = null;
                                }
                                R(14, observableField7);
                                if (observableField7 != null) {
                                    str13 = (String) observableField7.e();
                                } else {
                                    str13 = null;
                                }
                                if (str13 != null) {
                                    zIsEmpty3 = str13.isEmpty();
                                } else {
                                    zIsEmpty3 = false;
                                }
                                boolean z2115 = !zIsEmpty3;
                                if (j10 != 0) {
                                    if (zIsEmpty3) {
                                        j2 |= 34359738368L;
                                    } else {
                                        j2 |= 17179869184L;
                                    }
                                }
                                long j1111 = j2;
                                z26 = z2115;
                                j11 = j1111;
                            } else {
                                j11 = j2;
                                z26 = false;
                            }
                            j12 = j11;
                            if ((j11 & j5) != 0) {
                                if (uVar != null) {
                                    observableField6 = uVar.H2;
                                } else {
                                    observableField6 = null;
                                }
                                R(15, observableField6);
                                if (observableField6 != null) {
                                    str12 = (String) observableField6.e();
                                } else {
                                    str12 = null;
                                }
                                if (str12 != null) {
                                    zIsEmpty2 = str12.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z10 = !zIsEmpty2;
                            } else {
                                observableField6 = null;
                                str12 = null;
                                zIsEmpty2 = false;
                                z10 = false;
                            }
                            j13 = j12 & 919616;
                            observableField2 = observableField6;
                            if (j13 != 0) {
                                if (uVar != null) {
                                    observableInt2 = uVar.e3;
                                } else {
                                    observableInt2 = null;
                                }
                                str5 = str12;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i7 = observableInt2.b;
                                } else {
                                    i7 = 0;
                                }
                                if (i7 == 0) {
                                    z27 = z;
                                } else {
                                    z27 = false;
                                }
                                if (j13 != 0) {
                                    if (z27) {
                                        j12 |= j4;
                                    } else {
                                        j12 |= j3;
                                    }
                                }
                                j14 = j12 & 919552;
                                observableInt = observableInt2;
                                if (j14 != 0) {
                                    if (i7 == 8) {
                                        z28 = z;
                                    } else {
                                        z28 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z28) {
                                            j12 |= 137438953472L;
                                        } else {
                                            j12 |= 68719476736L;
                                        }
                                    }
                                    z7 = z28;
                                } else {
                                    z7 = false;
                                }
                                i2 = i6;
                                z2 = z24;
                                observableField = observableField4;
                                z6 = z26;
                                boolean z316 = z22;
                                i4 = i7;
                                textColor = textColor2;
                                str2 = str9;
                                z8 = z27;
                                observableField14 = observableField5;
                                str3 = str11;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z316;
                            } else {
                                str5 = str12;
                                textColor = textColor2;
                                str = str;
                                bool = bool;
                                observableInt = null;
                                str2 = str9;
                                z7 = false;
                                z8 = false;
                                i2 = i6;
                                observableField14 = observableField5;
                                z2 = z24;
                                str3 = str11;
                                observableField = observableField4;
                                z6 = z26;
                                zIsEmpty = zIsEmpty2;
                                j6 = j12;
                                z9 = z25;
                                str4 = str7;
                                a0Var = a0Var3;
                                z3 = z22;
                                i4 = 0;
                            }
                        } else {
                            o0Var = o0Var3;
                            num = num2;
                        }
                        str10 = null;
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z2116 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j1112 = j2;
                            z26 = z2116;
                            j11 = j1112;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z317 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z317;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        str9 = str8;
                        z24 = z23;
                        o0Var3 = null;
                        num2 = null;
                        observableField5 = null;
                    }
                    if ((j2 & 790528) != 0) {
                        o0Var = o0Var3;
                        if (uVar != null) {
                            observableField8 = uVar.K2;
                        } else {
                            observableField8 = null;
                        }
                        num = num2;
                        R(12, observableField8);
                        if (observableField8 != null) {
                            str10 = (String) observableField8.e();
                        }
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z2117 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j1113 = j2;
                            z26 = z2117;
                            j11 = j1113;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z318 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z318;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        o0Var = o0Var3;
                        num = num2;
                    }
                    str10 = null;
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z2118 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j1114 = j2;
                        z26 = z2118;
                        j11 = j1114;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z319 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z319;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    j2 = j2;
                    z22 = z21;
                    str8 = null;
                    textColor2 = null;
                }
                if ((j2 & 788480) != 0) {
                    if (uVar != null) {
                        observableField5 = uVar.f3;
                    } else {
                        observableField5 = null;
                    }
                    str9 = str8;
                    R(11, observableField5);
                    if (observableField5 != null) {
                        o0Var3 = (o0) observableField5.e();
                    } else {
                        o0Var3 = null;
                    }
                    z24 = z23;
                    if (o0Var3 != null) {
                        num2 = o0Var3.f83927a;
                    } else {
                        num2 = null;
                    }
                    if (num2 != null) {
                    }
                    if ((j2 & 790528) != 0) {
                        o0Var = o0Var3;
                        if (uVar != null) {
                            observableField8 = uVar.K2;
                        } else {
                            observableField8 = null;
                        }
                        num = num2;
                        R(12, observableField8);
                        if (observableField8 != null) {
                            str10 = (String) observableField8.e();
                        }
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z2119 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j1115 = j2;
                            z26 = z2119;
                            j11 = j1115;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z3110 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z3110;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        o0Var = o0Var3;
                        num = num2;
                    }
                    str10 = null;
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z21110 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j1116 = j2;
                        z26 = z21110;
                        j11 = j1116;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z3111 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z3111;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    str9 = str8;
                    z24 = z23;
                    o0Var3 = null;
                    num2 = null;
                    observableField5 = null;
                }
                if ((j2 & 790528) != 0) {
                    o0Var = o0Var3;
                    if (uVar != null) {
                        observableField8 = uVar.K2;
                    } else {
                        observableField8 = null;
                    }
                    num = num2;
                    R(12, observableField8);
                    if (observableField8 != null) {
                        str10 = (String) observableField8.e();
                    }
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z21111 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j1117 = j2;
                        z26 = z21111;
                        j11 = j1117;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z3112 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z3112;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    o0Var = o0Var3;
                    num = num2;
                }
                str10 = null;
                j10 = j2 & 835584;
                str11 = str10;
                if (j10 != 0) {
                    if (uVar != null) {
                        observableField7 = uVar.N2;
                    } else {
                        observableField7 = null;
                    }
                    R(14, observableField7);
                    if (observableField7 != null) {
                        str13 = (String) observableField7.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z21112 = !zIsEmpty3;
                    if (j10 != 0) {
                        if (zIsEmpty3) {
                            j2 |= 34359738368L;
                        } else {
                            j2 |= 17179869184L;
                        }
                    }
                    long j1118 = j2;
                    z26 = z21112;
                    j11 = j1118;
                } else {
                    j11 = j2;
                    z26 = false;
                }
                j12 = j11;
                if ((j11 & j5) != 0) {
                    if (uVar != null) {
                        observableField6 = uVar.H2;
                    } else {
                        observableField6 = null;
                    }
                    R(15, observableField6);
                    if (observableField6 != null) {
                        str12 = (String) observableField6.e();
                    } else {
                        str12 = null;
                    }
                    if (str12 != null) {
                        zIsEmpty2 = str12.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z10 = !zIsEmpty2;
                } else {
                    observableField6 = null;
                    str12 = null;
                    zIsEmpty2 = false;
                    z10 = false;
                }
                j13 = j12 & 919616;
                observableField2 = observableField6;
                if (j13 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    str5 = str12;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (i7 == 0) {
                        z27 = z;
                    } else {
                        z27 = false;
                    }
                    if (j13 != 0) {
                        if (z27) {
                            j12 |= j4;
                        } else {
                            j12 |= j3;
                        }
                    }
                    j14 = j12 & 919552;
                    observableInt = observableInt2;
                    if (j14 != 0) {
                        if (i7 == 8) {
                            z28 = z;
                        } else {
                            z28 = false;
                        }
                        if (j14 != 0) {
                            if (z28) {
                                j12 |= 137438953472L;
                            } else {
                                j12 |= 68719476736L;
                            }
                        }
                        z7 = z28;
                    } else {
                        z7 = false;
                    }
                    i2 = i6;
                    z2 = z24;
                    observableField = observableField4;
                    z6 = z26;
                    boolean z3113 = z22;
                    i4 = i7;
                    textColor = textColor2;
                    str2 = str9;
                    z8 = z27;
                    observableField14 = observableField5;
                    str3 = str11;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z3113;
                } else {
                    str5 = str12;
                    textColor = textColor2;
                    str = str;
                    bool = bool;
                    observableInt = null;
                    str2 = str9;
                    z7 = false;
                    z8 = false;
                    i2 = i6;
                    observableField14 = observableField5;
                    z2 = z24;
                    str3 = str11;
                    observableField = observableField4;
                    z6 = z26;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z22;
                    i4 = 0;
                }
            } else {
                j5 = 819200;
            }
            if ((j2 & 786496) != 0) {
                if (uVar != null) {
                    observableField4 = uVar.M2;
                } else {
                    observableField4 = null;
                }
                R(6, observableField4);
                if (observableField4 != null) {
                    bool = (Boolean) observableField4.e();
                } else {
                    bool = null;
                }
            } else {
                observableField4 = null;
                bool = null;
            }
            j9 = j2 & 919680;
            if (j9 != 0) {
                if (uVar != null) {
                    observableBoolean2 = uVar.g3;
                } else {
                    observableBoolean2 = null;
                }
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                    z21 = observableBoolean2.b;
                } else {
                    z21 = false;
                }
                if (j9 != 0) {
                    if (z21) {
                        j2 |= 8388608;
                    } else {
                        j2 |= 4194304;
                    }
                }
            } else {
                z21 = false;
            }
            if ((j2 & 786688) == 0) {
                gVar = null;
            } else {
                if (uVar != null) {
                    observableField12 = uVar.R2;
                } else {
                    observableField12 = null;
                }
                R(8, observableField12);
                if (observableField12 != null) {
                    gVar = (in.swiggy.android.dls.addbutton.g) observableField12.e();
                } else {
                    gVar = null;
                }
            }
            if ((j2 & 786944) == 0) {
                str7 = null;
            } else {
                if (uVar != null) {
                    observableField11 = uVar.T2;
                } else {
                    observableField11 = null;
                }
                R(9, observableField11);
                if (observableField11 != null) {
                    str7 = (String) observableField11.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 861184) != 0) {
                if (uVar != null) {
                    observableField10 = uVar.L2;
                    observableField9 = uVar.r3;
                    observableBoolean = uVar.p3;
                } else {
                    observableField9 = null;
                    observableBoolean = null;
                    observableField10 = null;
                }
                z22 = z21;
                R(10, observableField10);
                R(13, observableField9);
                R(16, observableBoolean);
                if (observableField10 != null) {
                    textColor2 = (TextColor) observableField10.e();
                } else {
                    textColor2 = null;
                }
                if (observableField9 != null) {
                    str8 = (String) observableField9.e();
                } else {
                    str8 = null;
                }
                if (observableBoolean != null) {
                }
                if ((j2 & 788480) != 0) {
                    if (uVar != null) {
                        observableField5 = uVar.f3;
                    } else {
                        observableField5 = null;
                    }
                    str9 = str8;
                    R(11, observableField5);
                    if (observableField5 != null) {
                        o0Var3 = (o0) observableField5.e();
                    } else {
                        o0Var3 = null;
                    }
                    z24 = z23;
                    if (o0Var3 != null) {
                        num2 = o0Var3.f83927a;
                    } else {
                        num2 = null;
                    }
                    if (num2 != null) {
                    }
                    if ((j2 & 790528) != 0) {
                        o0Var = o0Var3;
                        if (uVar != null) {
                            observableField8 = uVar.K2;
                        } else {
                            observableField8 = null;
                        }
                        num = num2;
                        R(12, observableField8);
                        if (observableField8 != null) {
                            str10 = (String) observableField8.e();
                        }
                        j10 = j2 & 835584;
                        str11 = str10;
                        if (j10 != 0) {
                            if (uVar != null) {
                                observableField7 = uVar.N2;
                            } else {
                                observableField7 = null;
                            }
                            R(14, observableField7);
                            if (observableField7 != null) {
                                str13 = (String) observableField7.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z21113 = !zIsEmpty3;
                            if (j10 != 0) {
                                if (zIsEmpty3) {
                                    j2 |= 34359738368L;
                                } else {
                                    j2 |= 17179869184L;
                                }
                            }
                            long j1119 = j2;
                            z26 = z21113;
                            j11 = j1119;
                        } else {
                            j11 = j2;
                            z26 = false;
                        }
                        j12 = j11;
                        if ((j11 & j5) != 0) {
                            if (uVar != null) {
                                observableField6 = uVar.H2;
                            } else {
                                observableField6 = null;
                            }
                            R(15, observableField6);
                            if (observableField6 != null) {
                                str12 = (String) observableField6.e();
                            } else {
                                str12 = null;
                            }
                            if (str12 != null) {
                                zIsEmpty2 = str12.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z10 = !zIsEmpty2;
                        } else {
                            observableField6 = null;
                            str12 = null;
                            zIsEmpty2 = false;
                            z10 = false;
                        }
                        j13 = j12 & 919616;
                        observableField2 = observableField6;
                        if (j13 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            str5 = str12;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                                z27 = z;
                            } else {
                                z27 = false;
                            }
                            if (j13 != 0) {
                                if (z27) {
                                    j12 |= j4;
                                } else {
                                    j12 |= j3;
                                }
                            }
                            j14 = j12 & 919552;
                            observableInt = observableInt2;
                            if (j14 != 0) {
                                if (i7 == 8) {
                                    z28 = z;
                                } else {
                                    z28 = false;
                                }
                                if (j14 != 0) {
                                    if (z28) {
                                        j12 |= 137438953472L;
                                    } else {
                                        j12 |= 68719476736L;
                                    }
                                }
                                z7 = z28;
                            } else {
                                z7 = false;
                            }
                            i2 = i6;
                            z2 = z24;
                            observableField = observableField4;
                            z6 = z26;
                            boolean z3114 = z22;
                            i4 = i7;
                            textColor = textColor2;
                            str2 = str9;
                            z8 = z27;
                            observableField14 = observableField5;
                            str3 = str11;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z3114;
                        } else {
                            str5 = str12;
                            textColor = textColor2;
                            str = str;
                            bool = bool;
                            observableInt = null;
                            str2 = str9;
                            z7 = false;
                            z8 = false;
                            i2 = i6;
                            observableField14 = observableField5;
                            z2 = z24;
                            str3 = str11;
                            observableField = observableField4;
                            z6 = z26;
                            zIsEmpty = zIsEmpty2;
                            j6 = j12;
                            z9 = z25;
                            str4 = str7;
                            a0Var = a0Var3;
                            z3 = z22;
                            i4 = 0;
                        }
                    } else {
                        o0Var = o0Var3;
                        num = num2;
                    }
                    str10 = null;
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z21114 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j11110 = j2;
                        z26 = z21114;
                        j11 = j11110;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z3115 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z3115;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    str9 = str8;
                    z24 = z23;
                    o0Var3 = null;
                    num2 = null;
                    observableField5 = null;
                }
                if ((j2 & 790528) != 0) {
                    o0Var = o0Var3;
                    if (uVar != null) {
                        observableField8 = uVar.K2;
                    } else {
                        observableField8 = null;
                    }
                    num = num2;
                    R(12, observableField8);
                    if (observableField8 != null) {
                        str10 = (String) observableField8.e();
                    }
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z21115 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j11111 = j2;
                        z26 = z21115;
                        j11 = j11111;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z3116 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z3116;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    o0Var = o0Var3;
                    num = num2;
                }
                str10 = null;
                j10 = j2 & 835584;
                str11 = str10;
                if (j10 != 0) {
                    if (uVar != null) {
                        observableField7 = uVar.N2;
                    } else {
                        observableField7 = null;
                    }
                    R(14, observableField7);
                    if (observableField7 != null) {
                        str13 = (String) observableField7.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z21116 = !zIsEmpty3;
                    if (j10 != 0) {
                        if (zIsEmpty3) {
                            j2 |= 34359738368L;
                        } else {
                            j2 |= 17179869184L;
                        }
                    }
                    long j11112 = j2;
                    z26 = z21116;
                    j11 = j11112;
                } else {
                    j11 = j2;
                    z26 = false;
                }
                j12 = j11;
                if ((j11 & j5) != 0) {
                    if (uVar != null) {
                        observableField6 = uVar.H2;
                    } else {
                        observableField6 = null;
                    }
                    R(15, observableField6);
                    if (observableField6 != null) {
                        str12 = (String) observableField6.e();
                    } else {
                        str12 = null;
                    }
                    if (str12 != null) {
                        zIsEmpty2 = str12.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z10 = !zIsEmpty2;
                } else {
                    observableField6 = null;
                    str12 = null;
                    zIsEmpty2 = false;
                    z10 = false;
                }
                j13 = j12 & 919616;
                observableField2 = observableField6;
                if (j13 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    str5 = str12;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (i7 == 0) {
                        z27 = z;
                    } else {
                        z27 = false;
                    }
                    if (j13 != 0) {
                        if (z27) {
                            j12 |= j4;
                        } else {
                            j12 |= j3;
                        }
                    }
                    j14 = j12 & 919552;
                    observableInt = observableInt2;
                    if (j14 != 0) {
                        if (i7 == 8) {
                            z28 = z;
                        } else {
                            z28 = false;
                        }
                        if (j14 != 0) {
                            if (z28) {
                                j12 |= 137438953472L;
                            } else {
                                j12 |= 68719476736L;
                            }
                        }
                        z7 = z28;
                    } else {
                        z7 = false;
                    }
                    i2 = i6;
                    z2 = z24;
                    observableField = observableField4;
                    z6 = z26;
                    boolean z3117 = z22;
                    i4 = i7;
                    textColor = textColor2;
                    str2 = str9;
                    z8 = z27;
                    observableField14 = observableField5;
                    str3 = str11;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z3117;
                } else {
                    str5 = str12;
                    textColor = textColor2;
                    str = str;
                    bool = bool;
                    observableInt = null;
                    str2 = str9;
                    z7 = false;
                    z8 = false;
                    i2 = i6;
                    observableField14 = observableField5;
                    z2 = z24;
                    str3 = str11;
                    observableField = observableField4;
                    z6 = z26;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z22;
                    i4 = 0;
                }
            } else {
                j2 = j2;
                z22 = z21;
                str8 = null;
                textColor2 = null;
            }
            if ((j2 & 788480) != 0) {
                if (uVar != null) {
                    observableField5 = uVar.f3;
                } else {
                    observableField5 = null;
                }
                str9 = str8;
                R(11, observableField5);
                if (observableField5 != null) {
                    o0Var3 = (o0) observableField5.e();
                } else {
                    o0Var3 = null;
                }
                z24 = z23;
                if (o0Var3 != null) {
                    num2 = o0Var3.f83927a;
                } else {
                    num2 = null;
                }
                if (num2 != null) {
                }
                if ((j2 & 790528) != 0) {
                    o0Var = o0Var3;
                    if (uVar != null) {
                        observableField8 = uVar.K2;
                    } else {
                        observableField8 = null;
                    }
                    num = num2;
                    R(12, observableField8);
                    if (observableField8 != null) {
                        str10 = (String) observableField8.e();
                    }
                    j10 = j2 & 835584;
                    str11 = str10;
                    if (j10 != 0) {
                        if (uVar != null) {
                            observableField7 = uVar.N2;
                        } else {
                            observableField7 = null;
                        }
                        R(14, observableField7);
                        if (observableField7 != null) {
                            str13 = (String) observableField7.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z21117 = !zIsEmpty3;
                        if (j10 != 0) {
                            if (zIsEmpty3) {
                                j2 |= 34359738368L;
                            } else {
                                j2 |= 17179869184L;
                            }
                        }
                        long j11113 = j2;
                        z26 = z21117;
                        j11 = j11113;
                    } else {
                        j11 = j2;
                        z26 = false;
                    }
                    j12 = j11;
                    if ((j11 & j5) != 0) {
                        if (uVar != null) {
                            observableField6 = uVar.H2;
                        } else {
                            observableField6 = null;
                        }
                        R(15, observableField6);
                        if (observableField6 != null) {
                            str12 = (String) observableField6.e();
                        } else {
                            str12 = null;
                        }
                        if (str12 != null) {
                            zIsEmpty2 = str12.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z10 = !zIsEmpty2;
                    } else {
                        observableField6 = null;
                        str12 = null;
                        zIsEmpty2 = false;
                        z10 = false;
                    }
                    j13 = j12 & 919616;
                    observableField2 = observableField6;
                    if (j13 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        str5 = str12;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (i7 == 0) {
                            z27 = z;
                        } else {
                            z27 = false;
                        }
                        if (j13 != 0) {
                            if (z27) {
                                j12 |= j4;
                            } else {
                                j12 |= j3;
                            }
                        }
                        j14 = j12 & 919552;
                        observableInt = observableInt2;
                        if (j14 != 0) {
                            if (i7 == 8) {
                                z28 = z;
                            } else {
                                z28 = false;
                            }
                            if (j14 != 0) {
                                if (z28) {
                                    j12 |= 137438953472L;
                                } else {
                                    j12 |= 68719476736L;
                                }
                            }
                            z7 = z28;
                        } else {
                            z7 = false;
                        }
                        i2 = i6;
                        z2 = z24;
                        observableField = observableField4;
                        z6 = z26;
                        boolean z3118 = z22;
                        i4 = i7;
                        textColor = textColor2;
                        str2 = str9;
                        z8 = z27;
                        observableField14 = observableField5;
                        str3 = str11;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z3118;
                    } else {
                        str5 = str12;
                        textColor = textColor2;
                        str = str;
                        bool = bool;
                        observableInt = null;
                        str2 = str9;
                        z7 = false;
                        z8 = false;
                        i2 = i6;
                        observableField14 = observableField5;
                        z2 = z24;
                        str3 = str11;
                        observableField = observableField4;
                        z6 = z26;
                        zIsEmpty = zIsEmpty2;
                        j6 = j12;
                        z9 = z25;
                        str4 = str7;
                        a0Var = a0Var3;
                        z3 = z22;
                        i4 = 0;
                    }
                } else {
                    o0Var = o0Var3;
                    num = num2;
                }
                str10 = null;
                j10 = j2 & 835584;
                str11 = str10;
                if (j10 != 0) {
                    if (uVar != null) {
                        observableField7 = uVar.N2;
                    } else {
                        observableField7 = null;
                    }
                    R(14, observableField7);
                    if (observableField7 != null) {
                        str13 = (String) observableField7.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z21118 = !zIsEmpty3;
                    if (j10 != 0) {
                        if (zIsEmpty3) {
                            j2 |= 34359738368L;
                        } else {
                            j2 |= 17179869184L;
                        }
                    }
                    long j11114 = j2;
                    z26 = z21118;
                    j11 = j11114;
                } else {
                    j11 = j2;
                    z26 = false;
                }
                j12 = j11;
                if ((j11 & j5) != 0) {
                    if (uVar != null) {
                        observableField6 = uVar.H2;
                    } else {
                        observableField6 = null;
                    }
                    R(15, observableField6);
                    if (observableField6 != null) {
                        str12 = (String) observableField6.e();
                    } else {
                        str12 = null;
                    }
                    if (str12 != null) {
                        zIsEmpty2 = str12.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z10 = !zIsEmpty2;
                } else {
                    observableField6 = null;
                    str12 = null;
                    zIsEmpty2 = false;
                    z10 = false;
                }
                j13 = j12 & 919616;
                observableField2 = observableField6;
                if (j13 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    str5 = str12;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (i7 == 0) {
                        z27 = z;
                    } else {
                        z27 = false;
                    }
                    if (j13 != 0) {
                        if (z27) {
                            j12 |= j4;
                        } else {
                            j12 |= j3;
                        }
                    }
                    j14 = j12 & 919552;
                    observableInt = observableInt2;
                    if (j14 != 0) {
                        if (i7 == 8) {
                            z28 = z;
                        } else {
                            z28 = false;
                        }
                        if (j14 != 0) {
                            if (z28) {
                                j12 |= 137438953472L;
                            } else {
                                j12 |= 68719476736L;
                            }
                        }
                        z7 = z28;
                    } else {
                        z7 = false;
                    }
                    i2 = i6;
                    z2 = z24;
                    observableField = observableField4;
                    z6 = z26;
                    boolean z3119 = z22;
                    i4 = i7;
                    textColor = textColor2;
                    str2 = str9;
                    z8 = z27;
                    observableField14 = observableField5;
                    str3 = str11;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z3119;
                } else {
                    str5 = str12;
                    textColor = textColor2;
                    str = str;
                    bool = bool;
                    observableInt = null;
                    str2 = str9;
                    z7 = false;
                    z8 = false;
                    i2 = i6;
                    observableField14 = observableField5;
                    z2 = z24;
                    str3 = str11;
                    observableField = observableField4;
                    z6 = z26;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z22;
                    i4 = 0;
                }
            } else {
                str9 = str8;
                z24 = z23;
                o0Var3 = null;
                num2 = null;
                observableField5 = null;
            }
            if ((j2 & 790528) != 0) {
                o0Var = o0Var3;
                if (uVar != null) {
                    observableField8 = uVar.K2;
                } else {
                    observableField8 = null;
                }
                num = num2;
                R(12, observableField8);
                if (observableField8 != null) {
                    str10 = (String) observableField8.e();
                }
                j10 = j2 & 835584;
                str11 = str10;
                if (j10 != 0) {
                    if (uVar != null) {
                        observableField7 = uVar.N2;
                    } else {
                        observableField7 = null;
                    }
                    R(14, observableField7);
                    if (observableField7 != null) {
                        str13 = (String) observableField7.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z21119 = !zIsEmpty3;
                    if (j10 != 0) {
                        if (zIsEmpty3) {
                            j2 |= 34359738368L;
                        } else {
                            j2 |= 17179869184L;
                        }
                    }
                    long j11115 = j2;
                    z26 = z21119;
                    j11 = j11115;
                } else {
                    j11 = j2;
                    z26 = false;
                }
                j12 = j11;
                if ((j11 & j5) != 0) {
                    if (uVar != null) {
                        observableField6 = uVar.H2;
                    } else {
                        observableField6 = null;
                    }
                    R(15, observableField6);
                    if (observableField6 != null) {
                        str12 = (String) observableField6.e();
                    } else {
                        str12 = null;
                    }
                    if (str12 != null) {
                        zIsEmpty2 = str12.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z10 = !zIsEmpty2;
                } else {
                    observableField6 = null;
                    str12 = null;
                    zIsEmpty2 = false;
                    z10 = false;
                }
                j13 = j12 & 919616;
                observableField2 = observableField6;
                if (j13 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    str5 = str12;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (i7 == 0) {
                        z27 = z;
                    } else {
                        z27 = false;
                    }
                    if (j13 != 0) {
                        if (z27) {
                            j12 |= j4;
                        } else {
                            j12 |= j3;
                        }
                    }
                    j14 = j12 & 919552;
                    observableInt = observableInt2;
                    if (j14 != 0) {
                        if (i7 == 8) {
                            z28 = z;
                        } else {
                            z28 = false;
                        }
                        if (j14 != 0) {
                            if (z28) {
                                j12 |= 137438953472L;
                            } else {
                                j12 |= 68719476736L;
                            }
                        }
                        z7 = z28;
                    } else {
                        z7 = false;
                    }
                    i2 = i6;
                    z2 = z24;
                    observableField = observableField4;
                    z6 = z26;
                    boolean z31110 = z22;
                    i4 = i7;
                    textColor = textColor2;
                    str2 = str9;
                    z8 = z27;
                    observableField14 = observableField5;
                    str3 = str11;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z31110;
                } else {
                    str5 = str12;
                    textColor = textColor2;
                    str = str;
                    bool = bool;
                    observableInt = null;
                    str2 = str9;
                    z7 = false;
                    z8 = false;
                    i2 = i6;
                    observableField14 = observableField5;
                    z2 = z24;
                    str3 = str11;
                    observableField = observableField4;
                    z6 = z26;
                    zIsEmpty = zIsEmpty2;
                    j6 = j12;
                    z9 = z25;
                    str4 = str7;
                    a0Var = a0Var3;
                    z3 = z22;
                    i4 = 0;
                }
            } else {
                o0Var = o0Var3;
                num = num2;
            }
            str10 = null;
            j10 = j2 & 835584;
            str11 = str10;
            if (j10 != 0) {
                if (uVar != null) {
                    observableField7 = uVar.N2;
                } else {
                    observableField7 = null;
                }
                R(14, observableField7);
                if (observableField7 != null) {
                    str13 = (String) observableField7.e();
                } else {
                    str13 = null;
                }
                if (str13 != null) {
                    zIsEmpty3 = str13.isEmpty();
                } else {
                    zIsEmpty3 = false;
                }
                boolean z211110 = !zIsEmpty3;
                if (j10 != 0) {
                    if (zIsEmpty3) {
                        j2 |= 34359738368L;
                    } else {
                        j2 |= 17179869184L;
                    }
                }
                long j11116 = j2;
                z26 = z211110;
                j11 = j11116;
            } else {
                j11 = j2;
                z26 = false;
            }
            j12 = j11;
            if ((j11 & j5) != 0) {
                if (uVar != null) {
                    observableField6 = uVar.H2;
                } else {
                    observableField6 = null;
                }
                R(15, observableField6);
                if (observableField6 != null) {
                    str12 = (String) observableField6.e();
                } else {
                    str12 = null;
                }
                if (str12 != null) {
                    zIsEmpty2 = str12.isEmpty();
                } else {
                    zIsEmpty2 = false;
                }
                z10 = !zIsEmpty2;
            } else {
                observableField6 = null;
                str12 = null;
                zIsEmpty2 = false;
                z10 = false;
            }
            j13 = j12 & 919616;
            observableField2 = observableField6;
            if (j13 != 0) {
                if (uVar != null) {
                    observableInt2 = uVar.e3;
                } else {
                    observableInt2 = null;
                }
                str5 = str12;
                R(17, observableInt2);
                if (observableInt2 != null) {
                    i7 = observableInt2.b;
                } else {
                    i7 = 0;
                }
                if (i7 == 0) {
                    z27 = z;
                } else {
                    z27 = false;
                }
                if (j13 != 0) {
                    if (z27) {
                        j12 |= j4;
                    } else {
                        j12 |= j3;
                    }
                }
                j14 = j12 & 919552;
                observableInt = observableInt2;
                if (j14 != 0) {
                    if (i7 == 8) {
                        z28 = z;
                    } else {
                        z28 = false;
                    }
                    if (j14 != 0) {
                        if (z28) {
                            j12 |= 137438953472L;
                        } else {
                            j12 |= 68719476736L;
                        }
                    }
                    z7 = z28;
                } else {
                    z7 = false;
                }
                i2 = i6;
                z2 = z24;
                observableField = observableField4;
                z6 = z26;
                boolean z31111 = z22;
                i4 = i7;
                textColor = textColor2;
                str2 = str9;
                z8 = z27;
                observableField14 = observableField5;
                str3 = str11;
                zIsEmpty = zIsEmpty2;
                j6 = j12;
                z9 = z25;
                str4 = str7;
                a0Var = a0Var3;
                z3 = z31111;
            } else {
                str5 = str12;
                textColor = textColor2;
                str = str;
                bool = bool;
                observableInt = null;
                str2 = str9;
                z7 = false;
                z8 = false;
                i2 = i6;
                observableField14 = observableField5;
                z2 = z24;
                str3 = str11;
                observableField = observableField4;
                z6 = z26;
                zIsEmpty = zIsEmpty2;
                j6 = j12;
                z9 = z25;
                str4 = str7;
                a0Var = a0Var3;
                z3 = z22;
                i4 = 0;
            }
        } else {
            z = true;
            j3 = FileUtils.ONE_GB;
            j4 = 2147483648L;
            j5 = 819200;
            j6 = j2;
            str = null;
            textColor = null;
            str2 = null;
            a0Var = null;
            nVar = null;
            gVar = null;
            str3 = null;
            bool = null;
            observableField = null;
            str4 = null;
            o0Var = null;
            num = null;
            observableField2 = null;
            str5 = null;
            observableInt = null;
            z2 = false;
            z3 = false;
            i2 = 0;
            z4 = false;
            z5 = false;
            i3 = 0;
            z6 = false;
            z7 = false;
            i4 = 0;
            z8 = false;
            zIsEmpty = false;
            z9 = false;
            z10 = false;
        }
        if ((j6 & 137438953472L) != 0) {
            ObservableField observableField17 = uVar != null ? uVar.f3 : observableField14;
            R(11, observableField17);
            if (observableField17 != null) {
                o0Var = (o0) observableField17.e();
            }
            o0 o0Var4 = o0Var;
            observableField14 = observableField17;
            if (o0Var4 != null) {
                num = o0Var4.f83927a;
            }
            z11 = num == null ? z : false;
            o0Var = o0Var4;
        } else {
            z11 = false;
        }
        if ((j6 & 17179869184L) != 0) {
            ObservableField observableField18 = uVar != null ? uVar.H2 : observableField2;
            R(15, observableField18);
            if (observableField18 != null) {
                str5 = (String) observableField18.e();
            }
            if (str5 != null) {
                zIsEmpty = str5.isEmpty();
            }
            z10 = !zIsEmpty;
        }
        boolean z40 = z10;
        String str14 = str5;
        if ((j6 & 8388608) != 0) {
            z12 = z40;
            ObservableInt observableInt5 = uVar != null ? uVar.e3 : observableInt;
            str6 = str14;
            R(17, observableInt5);
            z13 = (observableInt5 != null ? observableInt5.b : i4) == 0 ? z : false;
            if ((j6 & 919616) != 0) {
                j6 = z13 ? j6 | j4 : j6 | j3;
            }
        } else {
            z12 = z40;
            str6 = str14;
            z13 = z8;
        }
        long j20 = j6 & 919680;
        if (j20 != 0) {
            z14 = z3 ? z13 : false;
            if (j20 != 0) {
                j6 |= z14 ? 2097152L : FileUtils.ONE_MB;
            }
        } else {
            z14 = false;
        }
        if ((j6 & 835584) != 0) {
            z15 = z6 ? z : z12;
        } else {
            z15 = false;
        }
        long j21 = j6 & 919552;
        if (j21 != 0) {
            if (!z7) {
                z11 = false;
            }
            z16 = z11;
        } else {
            z16 = false;
        }
        if ((j6 & 1074790400) != 0) {
            a0Var2 = a0Var;
            ObservableField observableField19 = uVar != null ? uVar.f3 : observableField14;
            z17 = z13;
            R(11, observableField19);
            if (observableField19 != null) {
                o0Var = (o0) observableField19.e();
            }
            o0Var2 = o0Var;
            if (o0Var2 != null) {
                num = o0Var2.f83927a;
            }
            z9 = num != null ? z : false;
        } else {
            a0Var2 = a0Var;
            z17 = z13;
            o0Var2 = o0Var;
        }
        boolean z41 = z9;
        if ((j6 & 919680) != 0) {
            z18 = z14 ? z : z41;
        } else {
            z18 = false;
        }
        if ((j6 & 919616) != 0) {
            z19 = z17 ? z : z41;
            if (j21 != 0) {
                j6 |= z19 ? 550460456960L : 275230228480L;
            }
            if ((j6 & 919616) != 0) {
                j6 = z19 ? j6 | 8589934592L : j6 | 4294967296L;
            }
            if ((j6 & 919552) != 0) {
                z41 = z41;
                DlsTextView dlsTextView = this.y;
                if (z19) {
                    resources = dlsTextView.getResources();
                    i5 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                } else {
                    resources = dlsTextView.getResources();
                    i5 = in.swiggy.android.searchresults.h.dimen_4dp;
                }
                float dimension = resources.getDimension(i5);
                float dimension2 = this.E.getResources().getDimension(z19 ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_neg_8dp);
                AddItemButtonV2 addItemButtonV3 = this.x;
                float dimension3 = z19 ? addItemButtonV3.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) : addItemButtonV3.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_neg_8dp);
                DlsTextView dlsTextView2 = this.y;
                float dimension4 = z19 ? dlsTextView2.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1_5dp) : dlsTextView2.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp);
                f3 = dimension;
                f4 = dimension2;
                j7 = j6;
                f5 = dimension4;
                f2 = dimension3;
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
                j7 = j6;
            }
            if ((j7 & 8589934592L) != 0) {
                if (uVar != null) {
                    observableField3 = uVar.M2;
                } else {
                    observableField3 = observableField;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    bool = (Boolean) observableField3.e();
                }
                z20 = !z.G(bool);
            } else {
                z20 = false;
            }
            bool2 = bool;
            j8 = j7 & 919616;
            if (j8 != 0 || !z19) {
                z20 = false;
            }
            if ((j7 & 786434) != 0) {
                com.bumptech.glide.d.y0(this.w, str);
                com.bumptech.glide.d.y0(this.A, str);
                com.bumptech.glide.d.y0(this.H, str);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.w, z20);
            }
            if ((j7 & 786433) != 0) {
                kotlin.jvm.internal.m.e0(this.x, i2);
            }
            if ((j7 & 786448) != 0) {
                com.facebook.appevents.c.z0(this.x, z4);
                com.facebook.appevents.c.z0(this.E, z5);
            }
            if ((j7 & 919552) != 0) {
                kotlin.jvm.internal.m.j0(this.x, f2);
                kotlin.jvm.internal.m.j0(this.y, f3);
                kotlin.jvm.internal.m.j0(this.E, f4);
                com.facebook.appevents.c.z0(this.H, z16);
                if (z.p >= 11) {
                    this.y.setTranslationY(f5);
                }
            }
            if ((j7 & 786688) != 0) {
                addItemButtonV2 = this.x;
                addItemButtonV2.getClass();
                if (gVar != null) {
                    addItemButtonV2.setDataModel(gVar);
                }
            }
            if ((j7 & 786464) != 0) {
                AddItemButtonV2 addItemButtonV4 = this.x;
                addItemButtonV4.getClass();
                addItemButtonV4.B(i3);
            }
            if ((j7 & 790528) != 0) {
                com.bumptech.glide.d.y0(this.y, str3);
            }
            if ((j7 & 787456) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.n(this.y, textColor);
            }
            if ((j7 & 919680) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.y, z18);
            }
            if ((j7 & 861184) != 0) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.D(this.y, z2, str2, textColor);
            }
            if ((j7 & 802816) != 0) {
                com.facebook.appevents.c.z0(this.z, z6);
            }
            if ((j7 & 786496) != 0) {
                kotlin.jvm.internal.m.e(this.A, bool2);
            }
            if ((j7 & 917504) != 0) {
                com.facebook.appevents.c.z0(this.B, z17);
            }
            if ((j7 & 786436) != 0) {
                this.B.setDataModel(a0Var2);
            }
            if ((j7 & 524288) != 0) {
                in.swiggy.android.instamart_widgets.di.a.K(this.B, 1.2f);
                in.swiggy.android.instamart_widgets.di.a.K(this.F, 1.2f);
            }
            if ((j7 & 786560) != 0) {
                this.B.b(z3);
            }
            if ((j7 & 786440) != 0) {
                this.C.setData(nVar);
            }
            if ((j7 & 835584) != 0) {
                com.facebook.appevents.c.z0(this.D, z15);
            }
            if ((j7 & 786944) != 0) {
                this.E.setLabel(str4);
            }
            if ((j7 & 788480) != 0) {
                com.facebook.appevents.c.z0(this.F, z41);
                this.F.setDataModel(o0Var2);
            }
            if ((j7 & j5) != 0) {
                com.bumptech.glide.d.y0(this.G, str6);
                com.facebook.appevents.c.z0(this.G, z12);
            }
        }
        f2 = 0.0f;
        f3 = 0.0f;
        j7 = j6;
        z19 = false;
        f4 = f3;
        f5 = f4;
        if ((j7 & 8589934592L) != 0) {
            if (uVar != null) {
                observableField3 = uVar.M2;
            } else {
                observableField3 = observableField;
            }
            R(6, observableField3);
            if (observableField3 != null) {
                bool = (Boolean) observableField3.e();
            }
            z20 = !z.G(bool);
        } else {
            z20 = false;
        }
        bool2 = bool;
        j8 = j7 & 919616;
        if (j8 != 0) {
            z20 = false;
        } else {
            z20 = false;
        }
        if ((j7 & 786434) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            com.bumptech.glide.d.y0(this.A, str);
            com.bumptech.glide.d.y0(this.H, str);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.w, z20);
        }
        if ((j7 & 786433) != 0) {
            kotlin.jvm.internal.m.e0(this.x, i2);
        }
        if ((j7 & 786448) != 0) {
            com.facebook.appevents.c.z0(this.x, z4);
            com.facebook.appevents.c.z0(this.E, z5);
        }
        if ((j7 & 919552) != 0) {
            kotlin.jvm.internal.m.j0(this.x, f2);
            kotlin.jvm.internal.m.j0(this.y, f3);
            kotlin.jvm.internal.m.j0(this.E, f4);
            com.facebook.appevents.c.z0(this.H, z16);
            if (z.p >= 11) {
                this.y.setTranslationY(f5);
            }
        }
        if ((j7 & 786688) != 0) {
            addItemButtonV2 = this.x;
            addItemButtonV2.getClass();
            if (gVar != null) {
                addItemButtonV2.setDataModel(gVar);
            }
        }
        if ((j7 & 786464) != 0) {
            AddItemButtonV2 addItemButtonV5 = this.x;
            addItemButtonV5.getClass();
            addItemButtonV5.B(i3);
        }
        if ((j7 & 790528) != 0) {
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if ((j7 & 787456) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.y, textColor);
        }
        if ((j7 & 919680) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.y, z18);
        }
        if ((j7 & 861184) != 0) {
            in.swiggy.android.widget.instamart.item.kit.marker.c.D(this.y, z2, str2, textColor);
        }
        if ((j7 & 802816) != 0) {
            com.facebook.appevents.c.z0(this.z, z6);
        }
        if ((j7 & 786496) != 0) {
            kotlin.jvm.internal.m.e(this.A, bool2);
        }
        if ((j7 & 917504) != 0) {
            com.facebook.appevents.c.z0(this.B, z17);
        }
        if ((j7 & 786436) != 0) {
            this.B.setDataModel(a0Var2);
        }
        if ((j7 & 524288) != 0) {
            in.swiggy.android.instamart_widgets.di.a.K(this.B, 1.2f);
            in.swiggy.android.instamart_widgets.di.a.K(this.F, 1.2f);
        }
        if ((j7 & 786560) != 0) {
            this.B.b(z3);
        }
        if ((j7 & 786440) != 0) {
            this.C.setData(nVar);
        }
        if ((j7 & 835584) != 0) {
            com.facebook.appevents.c.z0(this.D, z15);
        }
        if ((j7 & 786944) != 0) {
            this.E.setLabel(str4);
        }
        if ((j7 & 788480) != 0) {
            com.facebook.appevents.c.z0(this.F, z41);
            this.F.setDataModel(o0Var2);
        }
        if ((j7 & j5) != 0) {
            com.bumptech.glide.d.y0(this.G, str6);
            com.facebook.appevents.c.z0(this.G, z12);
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
            this.J = 524288L;
        }
        C();
    }
}
