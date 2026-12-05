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
public final class m extends z {
    public static final SparseIntArray L;
    public final MaxSaverPriceV2 A;
    public final OfferFlippingView B;
    public final ConstraintLayout C;
    public final PassPrice D;
    public final AppCompatImageView E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final DlsTextView H;
    public final DlsStrikethroughTextView I;
    public in.swiggy.android.imPdp.viewmodels.u J;
    public long K;
    public final DlsStrikethroughTextView w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final DlsStrikethroughTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.priceLeft, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(18, view, gVar);
        Object[] objArrX = z.x(gVar, view, 15, null, L);
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) objArrX[11];
        MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) objArrX[12];
        OfferFlippingView offerFlippingView = (OfferFlippingView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        PassPrice passPrice = (PassPrice) objArrX[13];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[2];
        DlsStrikethroughTextView dlsStrikethroughTextView3 = (DlsStrikethroughTextView) objArrX[9];
        this.w = dlsStrikethroughTextView;
        this.x = dlsTextView;
        this.y = appCompatImageView;
        this.z = dlsStrikethroughTextView2;
        this.A = maxSaverPriceV2;
        this.B = offerFlippingView;
        this.C = constraintLayout;
        this.D = passPrice;
        this.E = appCompatImageView2;
        this.F = dlsTextView2;
        this.G = dlsTextView3;
        this.H = dlsTextView4;
        this.I = dlsStrikethroughTextView3;
        this.K = -1L;
        dlsStrikethroughTextView.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsStrikethroughTextView2.setTag(null);
        maxSaverPriceV2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        offerFlippingView.setTag(null);
        constraintLayout.setTag(null);
        passPrice.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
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
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 131072;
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
        this.J = uVar;
        synchronized (this) {
            this.K |= 262144;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018a  */
    /* JADX WARN: Code duplicated, block: B:102:0x018d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0192  */
    /* JADX WARN: Code duplicated, block: B:106:0x0195  */
    /* JADX WARN: Code duplicated, block: B:107:0x019b  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0202  */
    /* JADX WARN: Code duplicated, block: B:138:0x020a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0216  */
    /* JADX WARN: Code duplicated, block: B:143:0x021e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0225  */
    /* JADX WARN: Code duplicated, block: B:147:0x0232  */
    /* JADX WARN: Code duplicated, block: B:149:0x023a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0247  */
    /* JADX WARN: Code duplicated, block: B:154:0x024b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0250  */
    /* JADX WARN: Code duplicated, block: B:159:0x0258  */
    /* JADX WARN: Code duplicated, block: B:160:0x025f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0262  */
    /* JADX WARN: Code duplicated, block: B:164:0x026d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0271  */
    /* JADX WARN: Code duplicated, block: B:168:0x0276  */
    /* JADX WARN: Code duplicated, block: B:171:0x0280  */
    /* JADX WARN: Code duplicated, block: B:172:0x0287  */
    /* JADX WARN: Code duplicated, block: B:176:0x0295 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x0297  */
    /* JADX WARN: Code duplicated, block: B:179:0x029c  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:185:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:189:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:197:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x02df  */
    /* JADX WARN: Code duplicated, block: B:199:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:202:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:203:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:206:0x02fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:209:0x0305  */
    /* JADX WARN: Code duplicated, block: B:212:0x030d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0310  */
    /* JADX WARN: Code duplicated, block: B:215:0x0313  */
    /* JADX WARN: Code duplicated, block: B:216:0x0316  */
    /* JADX WARN: Code duplicated, block: B:218:0x031a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x031c  */
    /* JADX WARN: Code duplicated, block: B:220:0x031f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0329  */
    /* JADX WARN: Code duplicated, block: B:225:0x032d  */
    /* JADX WARN: Code duplicated, block: B:226:0x032f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0332 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x0334  */
    /* JADX WARN: Code duplicated, block: B:231:0x0362  */
    /* JADX WARN: Code duplicated, block: B:232:0x0365  */
    /* JADX WARN: Code duplicated, block: B:233:0x038d  */
    /* JADX WARN: Code duplicated, block: B:449:0x06c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:451:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:453:0x06cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:454:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:455:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:456:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:459:0x06e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:460:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:461:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:463:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:466:0x06f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:468:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:470:0x0702  */
    /* JADX WARN: Code duplicated, block: B:473:0x070b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:475:0x070e  */
    /* JADX WARN: Code duplicated, block: B:477:0x0717  */
    /* JADX WARN: Code duplicated, block: B:480:0x0720 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:481:0x0722  */
    /* JADX WARN: Code duplicated, block: B:483:0x0728  */
    /* JADX WARN: Code duplicated, block: B:486:0x0730  */
    /* JADX WARN: Code duplicated, block: B:488:0x0735  */
    /* JADX WARN: Code duplicated, block: B:490:0x073b  */
    /* JADX WARN: Code duplicated, block: B:492:0x073f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:494:0x0742  */
    /* JADX WARN: Code duplicated, block: B:496:0x0747  */
    /* JADX WARN: Code duplicated, block: B:499:0x074e  */
    /* JADX WARN: Code duplicated, block: B:501:0x075f  */
    /* JADX WARN: Code duplicated, block: B:504:0x076a  */
    /* JADX WARN: Code duplicated, block: B:506:0x0771  */
    /* JADX WARN: Code duplicated, block: B:508:0x0781  */
    /* JADX WARN: Code duplicated, block: B:511:0x078f  */
    /* JADX WARN: Code duplicated, block: B:514:0x079a  */
    /* JADX WARN: Code duplicated, block: B:517:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:520:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:523:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:526:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:529:0x07db  */
    /* JADX WARN: Code duplicated, block: B:532:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:535:0x0801  */
    /* JADX WARN: Code duplicated, block: B:538:0x080e  */
    /* JADX WARN: Code duplicated, block: B:541:0x081b  */
    /* JADX WARN: Code duplicated, block: B:544:0x0828  */
    /* JADX WARN: Code duplicated, block: B:546:0x0831  */
    /* JADX WARN: Code duplicated, block: B:549:0x0848  */
    /* JADX WARN: Code duplicated, block: B:552:0x085a  */
    /* JADX WARN: Code duplicated, block: B:555:0x086c  */
    /* JADX WARN: Code duplicated, block: B:558:0x0879  */
    /* JADX WARN: Code duplicated, block: B:565:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0137  */
    /* JADX WARN: Code duplicated, block: B:76:0x0140  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0156  */
    /* JADX WARN: Code duplicated, block: B:86:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:91:0x016a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0171  */
    /* JADX WARN: Code duplicated, block: B:93:0x0174  */
    /* JADX WARN: Code duplicated, block: B:96:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x0183  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        a0 a0Var;
        in.swiggy.dls.im.componentkit.items.n nVar;
        String str;
        String str2;
        TextColor textColor;
        ObservableField observableField;
        TextColor textColor2;
        String str3;
        String str4;
        ObservableField observableField2;
        String str5;
        ObservableField observableField3;
        o0 o0Var;
        Boolean bool;
        ObservableInt observableInt;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean zIsEmpty;
        boolean z6;
        int i2;
        boolean z7;
        boolean z8;
        ObservableBoolean observableBoolean;
        boolean z9;
        boolean z10;
        boolean z11;
        int i3;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        float dimension;
        float f3;
        boolean z22;
        boolean z23;
        a0 a0Var2;
        boolean z24;
        o0 o0Var2;
        boolean z25;
        long j6;
        long j7;
        boolean z26;
        long j8;
        boolean z27;
        long j9;
        boolean z28;
        boolean z29;
        ObservableBoolean observableBoolean2;
        boolean z30;
        boolean z31;
        Resources resources;
        int i4;
        boolean z32;
        boolean zIsEmpty2;
        boolean z33;
        ObservableField observableField4;
        String str6;
        boolean zG;
        String str7;
        a0 a0Var3;
        in.swiggy.dls.im.componentkit.items.n nVar2;
        ObservableField observableField5;
        Boolean bool2;
        long j10;
        boolean z34;
        TextColor textColor3;
        TextColor textColor4;
        String str8;
        boolean z35;
        float f4;
        long j11;
        ObservableField observableField6;
        o0 o0Var3;
        String str9;
        long j12;
        String str10;
        long j13;
        boolean z36;
        long j14;
        String str11;
        long j15;
        String str12;
        ObservableInt observableInt2;
        int i5;
        long j16;
        boolean z37;
        ObservableField observableField7;
        ObservableField observableField8;
        String str13;
        boolean zIsEmpty3;
        long j17;
        ObservableField observableField9;
        ObservableBoolean observableBoolean3;
        ObservableField observableField10;
        ObservableField observableField11;
        long j18;
        TextColor textColor5;
        String str14;
        boolean z38;
        int i6;
        long j19;
        ObservableField observableField12;
        ObservableBoolean observableBoolean4;
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.h hVar;
        ObservableField observableField13;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.u uVar = this.J;
        Integer num = null;
        if ((1048575 & j2) != 0) {
            long j20 = j2 & 788481;
            if (j20 != 0) {
                ObservableBoolean observableBoolean5 = uVar != null ? uVar.U2 : null;
                R(0, observableBoolean5);
                z32 = observableBoolean5 != null ? observableBoolean5.b : false;
                if (j20 != 0) {
                    j2 = z32 ? j2 | 8388608 : j2 | 4194304;
                }
            } else {
                z32 = false;
            }
            if ((j2 & 786434) != 0) {
                observableField4 = uVar != null ? uVar.G2 : null;
                R(1, observableField4);
                str6 = observableField4 != null ? (String) observableField4.e() : null;
                zIsEmpty2 = str6 != null ? str6.isEmpty() : false;
                z33 = !zIsEmpty2;
            } else {
                zIsEmpty2 = false;
                z33 = false;
                observableField4 = null;
                str6 = null;
            }
            long j21 = j2 & 919620;
            if (j21 != 0) {
                ObservableField observableField14 = uVar != null ? uVar.T3 : null;
                j3 = FileUtils.ONE_TB;
                R(2, observableField14);
                zG = z.G(observableField14 != null ? (Boolean) observableField14.e() : null);
                if (j21 != 0) {
                    j2 = zG ? j2 | 134217728 : j2 | 67108864;
                }
            } else {
                j3 = FileUtils.ONE_TB;
                zG = false;
            }
            if ((j2 & 786440) == 0) {
                str7 = null;
            } else {
                ObservableField observableField15 = uVar != null ? uVar.J2 : null;
                R(3, observableField15);
                if (observableField15 != null) {
                    str7 = (String) observableField15.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 786448) != 0) {
                ObservableField observableField16 = uVar != null ? uVar.d3 : null;
                j4 = 2199023255552L;
                R(4, observableField16);
                if (observableField16 != null) {
                    a0Var3 = (a0) observableField16.e();
                }
                if ((j2 & 786464) == 0) {
                    nVar2 = null;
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
                    R(5, observableField13);
                    if (observableField13 != null) {
                        nVar2 = (in.swiggy.dls.im.componentkit.items.n) observableField13.e();
                    } else {
                        nVar2 = null;
                    }
                }
                if ((j2 & 786560) != 0) {
                    if (uVar != null) {
                        observableField5 = uVar.M2;
                    } else {
                        observableField5 = null;
                    }
                    R(7, observableField5);
                    if (observableField5 != null) {
                        bool2 = (Boolean) observableField5.e();
                    } else {
                        bool2 = null;
                    }
                } else {
                    observableField5 = null;
                    bool2 = null;
                }
                j10 = j2 & 919808;
                if (j10 != 0) {
                    if (uVar != null) {
                        observableBoolean4 = uVar.g3;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z34 = observableBoolean4.b;
                    } else {
                        z34 = false;
                    }
                    if (j10 != 0) {
                        if (z34) {
                            j2 |= 2147483648L;
                        } else {
                            j2 |= FileUtils.ONE_GB;
                        }
                    }
                } else {
                    z34 = false;
                }
                if ((j2 & 786944) == 0) {
                    textColor3 = null;
                } else {
                    if (uVar != null) {
                        observableField12 = uVar.U3;
                    } else {
                        observableField12 = null;
                    }
                    R(9, observableField12);
                    if (observableField12 != null) {
                        textColor3 = (TextColor) observableField12.e();
                    } else {
                        textColor3 = null;
                    }
                }
                if ((j2 & 861184) != 0) {
                    if (uVar != null) {
                        observableField10 = uVar.L2;
                        observableField11 = uVar.r3;
                        observableBoolean3 = uVar.p3;
                    } else {
                        observableBoolean3 = null;
                        observableField10 = null;
                        observableField11 = null;
                    }
                    j18 = j2;
                    R(10, observableField10);
                    R(13, observableField11);
                    R(16, observableBoolean3);
                    if (observableField10 != null) {
                        textColor5 = (TextColor) observableField10.e();
                    } else {
                        textColor5 = null;
                    }
                    if (observableField11 != null) {
                        str14 = (String) observableField11.e();
                    } else {
                        str14 = null;
                    }
                    if (observableBoolean3 != null) {
                        z38 = observableBoolean3.b;
                    } else {
                        z38 = false;
                    }
                    if ((j18 & 851968) != 0) {
                        if (z38) {
                            j19 = 34359738368L;
                        } else {
                            j19 = 17179869184L;
                        }
                        j18 |= j19;
                    }
                    if ((j18 & 851968) != 0) {
                        Resources resources2 = this.F.getResources();
                        if (z38) {
                            i6 = in.swiggy.android.searchresults.h.dimen_4dp;
                        } else {
                            i6 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                        }
                        float dimension2 = resources2.getDimension(i6);
                        z35 = z38;
                        textColor4 = textColor5;
                        str8 = str14;
                        j2 = j18;
                        f4 = dimension2;
                    } else {
                        str8 = str14;
                        z35 = z38;
                        textColor4 = textColor5;
                        j2 = j18;
                    }
                    if ((j2 & 788480) != 0) {
                        j11 = j2;
                        if (uVar != null) {
                            observableField6 = uVar.f3;
                        } else {
                            observableField6 = null;
                        }
                        R(11, observableField6);
                        if (observableField6 != null) {
                            o0Var3 = (o0) observableField6.e();
                        } else {
                            o0Var3 = null;
                        }
                    } else {
                        j11 = j2;
                        observableField6 = null;
                        o0Var3 = null;
                    }
                    if ((j11 & 790528) != 0) {
                        observableField3 = observableField6;
                        if (uVar != null) {
                            observableField9 = uVar.K2;
                        } else {
                            observableField9 = null;
                        }
                        o0Var = o0Var3;
                        R(12, observableField9);
                        if (observableField9 != null) {
                            str9 = (String) observableField9.e();
                        }
                        j12 = j11 & 802818;
                        str10 = str9;
                        if (j12 != 0) {
                            if (uVar != null) {
                                observableField8 = uVar.N2;
                            } else {
                                observableField8 = null;
                            }
                            R(14, observableField8);
                            if (observableField8 != null) {
                                str13 = (String) observableField8.e();
                            } else {
                                str13 = null;
                            }
                            if (str13 != null) {
                                zIsEmpty3 = str13.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            boolean z39 = !zIsEmpty3;
                            if (j12 != 0) {
                                if (zIsEmpty3) {
                                    j17 = 275146342400L;
                                } else {
                                    j17 = 550292684800L;
                                }
                                j11 |= j17;
                            }
                            long j22 = j11;
                            z36 = z39;
                            j13 = j22;
                        } else {
                            j13 = j11;
                            z36 = false;
                        }
                        j14 = j13;
                        if ((j13 & 819200) == 0) {
                            str11 = null;
                        } else {
                            if (uVar != null) {
                                observableField7 = uVar.S3;
                            } else {
                                observableField7 = null;
                            }
                            R(15, observableField7);
                            if (observableField7 != null) {
                                str11 = (String) observableField7.e();
                            } else {
                                str11 = null;
                            }
                        }
                        j15 = j14 & 919748;
                        str12 = str11;
                        if (j15 != 0) {
                            if (uVar != null) {
                                observableInt2 = uVar.e3;
                            } else {
                                observableInt2 = null;
                            }
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i5 = observableInt2.b;
                            } else {
                                i5 = 0;
                            }
                            if (i5 == 0) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (j15 != 0) {
                                if (z8) {
                                    j14 |= j4;
                                } else {
                                    j14 |= j3;
                                }
                            }
                            j16 = j14 & 919552;
                            observableInt = observableInt2;
                            if (j16 != 0) {
                                if (i5 == 8) {
                                    z37 = true;
                                } else {
                                    z37 = false;
                                }
                                if (j16 != 0) {
                                    if (z37) {
                                        j14 |= 562949953421312L;
                                    } else {
                                        j14 |= 281474976710656L;
                                    }
                                }
                                boolean z40 = z32;
                                observableField = observableField4;
                                str2 = str12;
                                z6 = z33;
                                observableField2 = observableField5;
                                z4 = z40;
                                Boolean bool3 = bool2;
                                z5 = z37;
                                a0Var = a0Var3;
                                str3 = str8;
                                z2 = z34;
                                z = z35;
                                str4 = str7;
                                textColor2 = textColor4;
                                f2 = f4;
                                str5 = str6;
                                long j23 = j14;
                                i2 = i5;
                                nVar = nVar2;
                                z7 = z36;
                                z3 = zG;
                                zIsEmpty = zIsEmpty2;
                                j5 = j23;
                                textColor = textColor3;
                                str = str10;
                                bool = bool3;
                            } else {
                                boolean z41 = z32;
                                observableField = observableField4;
                                str2 = str12;
                                z6 = z33;
                                observableField2 = observableField5;
                                z4 = z41;
                                a0Var = a0Var3;
                                str3 = str8;
                                z2 = z34;
                                z = z35;
                                str4 = str7;
                                textColor2 = textColor4;
                                f2 = f4;
                                str5 = str6;
                                long j24 = j14;
                                i2 = i5;
                                nVar = nVar2;
                                z7 = z36;
                                z3 = zG;
                                zIsEmpty = zIsEmpty2;
                                j5 = j24;
                                textColor = textColor3;
                                str = str10;
                                bool = bool2;
                                z5 = false;
                            }
                        } else {
                            boolean z42 = z32;
                            observableField = observableField4;
                            str2 = str12;
                            z6 = z33;
                            observableField2 = observableField5;
                            z4 = z42;
                            a0Var = a0Var3;
                            nVar = nVar2;
                            observableInt = null;
                            z8 = false;
                            str3 = str8;
                            z3 = zG;
                            z2 = z34;
                            textColor = textColor3;
                            z = z35;
                            str = str10;
                            str4 = str7;
                            bool = bool2;
                            z5 = false;
                            textColor2 = textColor4;
                            f2 = f4;
                            str5 = str6;
                            boolean z43 = z36;
                            zIsEmpty = zIsEmpty2;
                            j5 = j14;
                            i2 = 0;
                            z7 = z43;
                        }
                    } else {
                        observableField3 = observableField6;
                        o0Var = o0Var3;
                    }
                    str9 = null;
                    j12 = j11 & 802818;
                    str10 = str9;
                    if (j12 != 0) {
                        if (uVar != null) {
                            observableField8 = uVar.N2;
                        } else {
                            observableField8 = null;
                        }
                        R(14, observableField8);
                        if (observableField8 != null) {
                            str13 = (String) observableField8.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z310 = !zIsEmpty3;
                        if (j12 != 0) {
                            if (zIsEmpty3) {
                                j17 = 550292684800L;
                            } else {
                                j17 = 275146342400L;
                            }
                            j11 |= j17;
                        }
                        long j25 = j11;
                        z36 = z310;
                        j13 = j25;
                    } else {
                        j13 = j11;
                        z36 = false;
                    }
                    j14 = j13;
                    if ((j13 & 819200) == 0) {
                        str11 = null;
                    } else {
                        if (uVar != null) {
                            observableField7 = uVar.S3;
                        } else {
                            observableField7 = null;
                        }
                        R(15, observableField7);
                        if (observableField7 != null) {
                            str11 = (String) observableField7.e();
                        } else {
                            str11 = null;
                        }
                    }
                    j15 = j14 & 919748;
                    str12 = str11;
                    if (j15 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                        if (i5 == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (j15 != 0) {
                            if (z8) {
                                j14 |= j4;
                            } else {
                                j14 |= j3;
                            }
                        }
                        j16 = j14 & 919552;
                        observableInt = observableInt2;
                        if (j16 != 0) {
                            if (i5 == 8) {
                                z37 = true;
                            } else {
                                z37 = false;
                            }
                            if (j16 != 0) {
                                if (z37) {
                                    j14 |= 562949953421312L;
                                } else {
                                    j14 |= 281474976710656L;
                                }
                            }
                            boolean z44 = z32;
                            observableField = observableField4;
                            str2 = str12;
                            z6 = z33;
                            observableField2 = observableField5;
                            z4 = z44;
                            Boolean bool4 = bool2;
                            z5 = z37;
                            a0Var = a0Var3;
                            str3 = str8;
                            z2 = z34;
                            z = z35;
                            str4 = str7;
                            textColor2 = textColor4;
                            f2 = f4;
                            str5 = str6;
                            long j26 = j14;
                            i2 = i5;
                            nVar = nVar2;
                            z7 = z36;
                            z3 = zG;
                            zIsEmpty = zIsEmpty2;
                            j5 = j26;
                            textColor = textColor3;
                            str = str10;
                            bool = bool4;
                        } else {
                            boolean z45 = z32;
                            observableField = observableField4;
                            str2 = str12;
                            z6 = z33;
                            observableField2 = observableField5;
                            z4 = z45;
                            a0Var = a0Var3;
                            str3 = str8;
                            z2 = z34;
                            z = z35;
                            str4 = str7;
                            textColor2 = textColor4;
                            f2 = f4;
                            str5 = str6;
                            long j27 = j14;
                            i2 = i5;
                            nVar = nVar2;
                            z7 = z36;
                            z3 = zG;
                            zIsEmpty = zIsEmpty2;
                            j5 = j27;
                            textColor = textColor3;
                            str = str10;
                            bool = bool2;
                            z5 = false;
                        }
                    } else {
                        boolean z46 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z46;
                        a0Var = a0Var3;
                        nVar = nVar2;
                        observableInt = null;
                        z8 = false;
                        str3 = str8;
                        z3 = zG;
                        z2 = z34;
                        textColor = textColor3;
                        z = z35;
                        str = str10;
                        str4 = str7;
                        bool = bool2;
                        z5 = false;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        boolean z47 = z36;
                        zIsEmpty = zIsEmpty2;
                        j5 = j14;
                        i2 = 0;
                        z7 = z47;
                    }
                } else {
                    textColor4 = null;
                    str8 = null;
                    z35 = false;
                }
                f4 = 0.0f;
                if ((j2 & 788480) != 0) {
                    j11 = j2;
                    if (uVar != null) {
                        observableField6 = uVar.f3;
                    } else {
                        observableField6 = null;
                    }
                    R(11, observableField6);
                    if (observableField6 != null) {
                        o0Var3 = (o0) observableField6.e();
                    } else {
                        o0Var3 = null;
                    }
                } else {
                    j11 = j2;
                    observableField6 = null;
                    o0Var3 = null;
                }
                if ((j11 & 790528) != 0) {
                    observableField3 = observableField6;
                    if (uVar != null) {
                        observableField9 = uVar.K2;
                    } else {
                        observableField9 = null;
                    }
                    o0Var = o0Var3;
                    R(12, observableField9);
                    if (observableField9 != null) {
                        str9 = (String) observableField9.e();
                    }
                    j12 = j11 & 802818;
                    str10 = str9;
                    if (j12 != 0) {
                        if (uVar != null) {
                            observableField8 = uVar.N2;
                        } else {
                            observableField8 = null;
                        }
                        R(14, observableField8);
                        if (observableField8 != null) {
                            str13 = (String) observableField8.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z311 = !zIsEmpty3;
                        if (j12 != 0) {
                            if (zIsEmpty3) {
                                j17 = 550292684800L;
                            } else {
                                j17 = 275146342400L;
                            }
                            j11 |= j17;
                        }
                        long j28 = j11;
                        z36 = z311;
                        j13 = j28;
                    } else {
                        j13 = j11;
                        z36 = false;
                    }
                    j14 = j13;
                    if ((j13 & 819200) == 0) {
                        str11 = null;
                    } else {
                        if (uVar != null) {
                            observableField7 = uVar.S3;
                        } else {
                            observableField7 = null;
                        }
                        R(15, observableField7);
                        if (observableField7 != null) {
                            str11 = (String) observableField7.e();
                        } else {
                            str11 = null;
                        }
                    }
                    j15 = j14 & 919748;
                    str12 = str11;
                    if (j15 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                        if (i5 == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (j15 != 0) {
                            if (z8) {
                                j14 |= j4;
                            } else {
                                j14 |= j3;
                            }
                        }
                        j16 = j14 & 919552;
                        observableInt = observableInt2;
                        if (j16 != 0) {
                            if (i5 == 8) {
                                z37 = true;
                            } else {
                                z37 = false;
                            }
                            if (j16 != 0) {
                                if (z37) {
                                    j14 |= 562949953421312L;
                                } else {
                                    j14 |= 281474976710656L;
                                }
                            }
                            boolean z48 = z32;
                            observableField = observableField4;
                            str2 = str12;
                            z6 = z33;
                            observableField2 = observableField5;
                            z4 = z48;
                            Boolean bool5 = bool2;
                            z5 = z37;
                            a0Var = a0Var3;
                            str3 = str8;
                            z2 = z34;
                            z = z35;
                            str4 = str7;
                            textColor2 = textColor4;
                            f2 = f4;
                            str5 = str6;
                            long j29 = j14;
                            i2 = i5;
                            nVar = nVar2;
                            z7 = z36;
                            z3 = zG;
                            zIsEmpty = zIsEmpty2;
                            j5 = j29;
                            textColor = textColor3;
                            str = str10;
                            bool = bool5;
                        } else {
                            boolean z49 = z32;
                            observableField = observableField4;
                            str2 = str12;
                            z6 = z33;
                            observableField2 = observableField5;
                            z4 = z49;
                            a0Var = a0Var3;
                            str3 = str8;
                            z2 = z34;
                            z = z35;
                            str4 = str7;
                            textColor2 = textColor4;
                            f2 = f4;
                            str5 = str6;
                            long j210 = j14;
                            i2 = i5;
                            nVar = nVar2;
                            z7 = z36;
                            z3 = zG;
                            zIsEmpty = zIsEmpty2;
                            j5 = j210;
                            textColor = textColor3;
                            str = str10;
                            bool = bool2;
                            z5 = false;
                        }
                    } else {
                        boolean z410 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z410;
                        a0Var = a0Var3;
                        nVar = nVar2;
                        observableInt = null;
                        z8 = false;
                        str3 = str8;
                        z3 = zG;
                        z2 = z34;
                        textColor = textColor3;
                        z = z35;
                        str = str10;
                        str4 = str7;
                        bool = bool2;
                        z5 = false;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        boolean z411 = z36;
                        zIsEmpty = zIsEmpty2;
                        j5 = j14;
                        i2 = 0;
                        z7 = z411;
                    }
                } else {
                    observableField3 = observableField6;
                    o0Var = o0Var3;
                }
                str9 = null;
                j12 = j11 & 802818;
                str10 = str9;
                if (j12 != 0) {
                    if (uVar != null) {
                        observableField8 = uVar.N2;
                    } else {
                        observableField8 = null;
                    }
                    R(14, observableField8);
                    if (observableField8 != null) {
                        str13 = (String) observableField8.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z312 = !zIsEmpty3;
                    if (j12 != 0) {
                        if (zIsEmpty3) {
                            j17 = 550292684800L;
                        } else {
                            j17 = 275146342400L;
                        }
                        j11 |= j17;
                    }
                    long j211 = j11;
                    z36 = z312;
                    j13 = j211;
                } else {
                    j13 = j11;
                    z36 = false;
                }
                j14 = j13;
                if ((j13 & 819200) == 0) {
                    str11 = null;
                } else {
                    if (uVar != null) {
                        observableField7 = uVar.S3;
                    } else {
                        observableField7 = null;
                    }
                    R(15, observableField7);
                    if (observableField7 != null) {
                        str11 = (String) observableField7.e();
                    } else {
                        str11 = null;
                    }
                }
                j15 = j14 & 919748;
                str12 = str11;
                if (j15 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                    if (i5 == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (j15 != 0) {
                        if (z8) {
                            j14 |= j4;
                        } else {
                            j14 |= j3;
                        }
                    }
                    j16 = j14 & 919552;
                    observableInt = observableInt2;
                    if (j16 != 0) {
                        if (i5 == 8) {
                            z37 = true;
                        } else {
                            z37 = false;
                        }
                        if (j16 != 0) {
                            if (z37) {
                                j14 |= 562949953421312L;
                            } else {
                                j14 |= 281474976710656L;
                            }
                        }
                        boolean z412 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z412;
                        Boolean bool6 = bool2;
                        z5 = z37;
                        a0Var = a0Var3;
                        str3 = str8;
                        z2 = z34;
                        z = z35;
                        str4 = str7;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        long j212 = j14;
                        i2 = i5;
                        nVar = nVar2;
                        z7 = z36;
                        z3 = zG;
                        zIsEmpty = zIsEmpty2;
                        j5 = j212;
                        textColor = textColor3;
                        str = str10;
                        bool = bool6;
                    } else {
                        boolean z413 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z413;
                        a0Var = a0Var3;
                        str3 = str8;
                        z2 = z34;
                        z = z35;
                        str4 = str7;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        long j213 = j14;
                        i2 = i5;
                        nVar = nVar2;
                        z7 = z36;
                        z3 = zG;
                        zIsEmpty = zIsEmpty2;
                        j5 = j213;
                        textColor = textColor3;
                        str = str10;
                        bool = bool2;
                        z5 = false;
                    }
                } else {
                    boolean z414 = z32;
                    observableField = observableField4;
                    str2 = str12;
                    z6 = z33;
                    observableField2 = observableField5;
                    z4 = z414;
                    a0Var = a0Var3;
                    nVar = nVar2;
                    observableInt = null;
                    z8 = false;
                    str3 = str8;
                    z3 = zG;
                    z2 = z34;
                    textColor = textColor3;
                    z = z35;
                    str = str10;
                    str4 = str7;
                    bool = bool2;
                    z5 = false;
                    textColor2 = textColor4;
                    f2 = f4;
                    str5 = str6;
                    boolean z415 = z36;
                    zIsEmpty = zIsEmpty2;
                    j5 = j14;
                    i2 = 0;
                    z7 = z415;
                }
            } else {
                j4 = 2199023255552L;
            }
            a0Var3 = null;
            if ((j2 & 786464) == 0) {
                nVar2 = null;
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
                R(5, observableField13);
                if (observableField13 != null) {
                    nVar2 = (in.swiggy.dls.im.componentkit.items.n) observableField13.e();
                } else {
                    nVar2 = null;
                }
            }
            if ((j2 & 786560) != 0) {
                if (uVar != null) {
                    observableField5 = uVar.M2;
                } else {
                    observableField5 = null;
                }
                R(7, observableField5);
                if (observableField5 != null) {
                    bool2 = (Boolean) observableField5.e();
                } else {
                    bool2 = null;
                }
            } else {
                observableField5 = null;
                bool2 = null;
            }
            j10 = j2 & 919808;
            if (j10 != 0) {
                if (uVar != null) {
                    observableBoolean4 = uVar.g3;
                } else {
                    observableBoolean4 = null;
                }
                R(8, observableBoolean4);
                if (observableBoolean4 != null) {
                    z34 = observableBoolean4.b;
                } else {
                    z34 = false;
                }
                if (j10 != 0) {
                    if (z34) {
                        j2 |= 2147483648L;
                    } else {
                        j2 |= FileUtils.ONE_GB;
                    }
                }
            } else {
                z34 = false;
            }
            if ((j2 & 786944) == 0) {
                textColor3 = null;
            } else {
                if (uVar != null) {
                    observableField12 = uVar.U3;
                } else {
                    observableField12 = null;
                }
                R(9, observableField12);
                if (observableField12 != null) {
                    textColor3 = (TextColor) observableField12.e();
                } else {
                    textColor3 = null;
                }
            }
            if ((j2 & 861184) != 0) {
                if (uVar != null) {
                    observableField10 = uVar.L2;
                    observableField11 = uVar.r3;
                    observableBoolean3 = uVar.p3;
                } else {
                    observableBoolean3 = null;
                    observableField10 = null;
                    observableField11 = null;
                }
                j18 = j2;
                R(10, observableField10);
                R(13, observableField11);
                R(16, observableBoolean3);
                if (observableField10 != null) {
                    textColor5 = (TextColor) observableField10.e();
                } else {
                    textColor5 = null;
                }
                if (observableField11 != null) {
                    str14 = (String) observableField11.e();
                } else {
                    str14 = null;
                }
                if (observableBoolean3 != null) {
                    z38 = observableBoolean3.b;
                } else {
                    z38 = false;
                }
                if ((j18 & 851968) != 0) {
                    if (z38) {
                        j19 = 34359738368L;
                    } else {
                        j19 = 17179869184L;
                    }
                    j18 |= j19;
                }
                if ((j18 & 851968) != 0) {
                    Resources resources3 = this.F.getResources();
                    if (z38) {
                        i6 = in.swiggy.android.searchresults.h.dimen_4dp;
                    } else {
                        i6 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                    }
                    float dimension3 = resources3.getDimension(i6);
                    z35 = z38;
                    textColor4 = textColor5;
                    str8 = str14;
                    j2 = j18;
                    f4 = dimension3;
                } else {
                    str8 = str14;
                    z35 = z38;
                    textColor4 = textColor5;
                    j2 = j18;
                }
                if ((j2 & 788480) != 0) {
                    j11 = j2;
                    if (uVar != null) {
                        observableField6 = uVar.f3;
                    } else {
                        observableField6 = null;
                    }
                    R(11, observableField6);
                    if (observableField6 != null) {
                        o0Var3 = (o0) observableField6.e();
                    } else {
                        o0Var3 = null;
                    }
                } else {
                    j11 = j2;
                    observableField6 = null;
                    o0Var3 = null;
                }
                if ((j11 & 790528) != 0) {
                    observableField3 = observableField6;
                    if (uVar != null) {
                        observableField9 = uVar.K2;
                    } else {
                        observableField9 = null;
                    }
                    o0Var = o0Var3;
                    R(12, observableField9);
                    if (observableField9 != null) {
                        str9 = (String) observableField9.e();
                    }
                    j12 = j11 & 802818;
                    str10 = str9;
                    if (j12 != 0) {
                        if (uVar != null) {
                            observableField8 = uVar.N2;
                        } else {
                            observableField8 = null;
                        }
                        R(14, observableField8);
                        if (observableField8 != null) {
                            str13 = (String) observableField8.e();
                        } else {
                            str13 = null;
                        }
                        if (str13 != null) {
                            zIsEmpty3 = str13.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        boolean z313 = !zIsEmpty3;
                        if (j12 != 0) {
                            if (zIsEmpty3) {
                                j17 = 550292684800L;
                            } else {
                                j17 = 275146342400L;
                            }
                            j11 |= j17;
                        }
                        long j214 = j11;
                        z36 = z313;
                        j13 = j214;
                    } else {
                        j13 = j11;
                        z36 = false;
                    }
                    j14 = j13;
                    if ((j13 & 819200) == 0) {
                        str11 = null;
                    } else {
                        if (uVar != null) {
                            observableField7 = uVar.S3;
                        } else {
                            observableField7 = null;
                        }
                        R(15, observableField7);
                        if (observableField7 != null) {
                            str11 = (String) observableField7.e();
                        } else {
                            str11 = null;
                        }
                    }
                    j15 = j14 & 919748;
                    str12 = str11;
                    if (j15 != 0) {
                        if (uVar != null) {
                            observableInt2 = uVar.e3;
                        } else {
                            observableInt2 = null;
                        }
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                        if (i5 == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (j15 != 0) {
                            if (z8) {
                                j14 |= j4;
                            } else {
                                j14 |= j3;
                            }
                        }
                        j16 = j14 & 919552;
                        observableInt = observableInt2;
                        if (j16 != 0) {
                            if (i5 == 8) {
                                z37 = true;
                            } else {
                                z37 = false;
                            }
                            if (j16 != 0) {
                                if (z37) {
                                    j14 |= 562949953421312L;
                                } else {
                                    j14 |= 281474976710656L;
                                }
                            }
                            boolean z416 = z32;
                            observableField = observableField4;
                            str2 = str12;
                            z6 = z33;
                            observableField2 = observableField5;
                            z4 = z416;
                            Boolean bool7 = bool2;
                            z5 = z37;
                            a0Var = a0Var3;
                            str3 = str8;
                            z2 = z34;
                            z = z35;
                            str4 = str7;
                            textColor2 = textColor4;
                            f2 = f4;
                            str5 = str6;
                            long j215 = j14;
                            i2 = i5;
                            nVar = nVar2;
                            z7 = z36;
                            z3 = zG;
                            zIsEmpty = zIsEmpty2;
                            j5 = j215;
                            textColor = textColor3;
                            str = str10;
                            bool = bool7;
                        } else {
                            boolean z417 = z32;
                            observableField = observableField4;
                            str2 = str12;
                            z6 = z33;
                            observableField2 = observableField5;
                            z4 = z417;
                            a0Var = a0Var3;
                            str3 = str8;
                            z2 = z34;
                            z = z35;
                            str4 = str7;
                            textColor2 = textColor4;
                            f2 = f4;
                            str5 = str6;
                            long j216 = j14;
                            i2 = i5;
                            nVar = nVar2;
                            z7 = z36;
                            z3 = zG;
                            zIsEmpty = zIsEmpty2;
                            j5 = j216;
                            textColor = textColor3;
                            str = str10;
                            bool = bool2;
                            z5 = false;
                        }
                    } else {
                        boolean z418 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z418;
                        a0Var = a0Var3;
                        nVar = nVar2;
                        observableInt = null;
                        z8 = false;
                        str3 = str8;
                        z3 = zG;
                        z2 = z34;
                        textColor = textColor3;
                        z = z35;
                        str = str10;
                        str4 = str7;
                        bool = bool2;
                        z5 = false;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        boolean z419 = z36;
                        zIsEmpty = zIsEmpty2;
                        j5 = j14;
                        i2 = 0;
                        z7 = z419;
                    }
                } else {
                    observableField3 = observableField6;
                    o0Var = o0Var3;
                }
                str9 = null;
                j12 = j11 & 802818;
                str10 = str9;
                if (j12 != 0) {
                    if (uVar != null) {
                        observableField8 = uVar.N2;
                    } else {
                        observableField8 = null;
                    }
                    R(14, observableField8);
                    if (observableField8 != null) {
                        str13 = (String) observableField8.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z314 = !zIsEmpty3;
                    if (j12 != 0) {
                        if (zIsEmpty3) {
                            j17 = 550292684800L;
                        } else {
                            j17 = 275146342400L;
                        }
                        j11 |= j17;
                    }
                    long j217 = j11;
                    z36 = z314;
                    j13 = j217;
                } else {
                    j13 = j11;
                    z36 = false;
                }
                j14 = j13;
                if ((j13 & 819200) == 0) {
                    str11 = null;
                } else {
                    if (uVar != null) {
                        observableField7 = uVar.S3;
                    } else {
                        observableField7 = null;
                    }
                    R(15, observableField7);
                    if (observableField7 != null) {
                        str11 = (String) observableField7.e();
                    } else {
                        str11 = null;
                    }
                }
                j15 = j14 & 919748;
                str12 = str11;
                if (j15 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                    if (i5 == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (j15 != 0) {
                        if (z8) {
                            j14 |= j4;
                        } else {
                            j14 |= j3;
                        }
                    }
                    j16 = j14 & 919552;
                    observableInt = observableInt2;
                    if (j16 != 0) {
                        if (i5 == 8) {
                            z37 = true;
                        } else {
                            z37 = false;
                        }
                        if (j16 != 0) {
                            if (z37) {
                                j14 |= 562949953421312L;
                            } else {
                                j14 |= 281474976710656L;
                            }
                        }
                        boolean z4110 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z4110;
                        Boolean bool8 = bool2;
                        z5 = z37;
                        a0Var = a0Var3;
                        str3 = str8;
                        z2 = z34;
                        z = z35;
                        str4 = str7;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        long j218 = j14;
                        i2 = i5;
                        nVar = nVar2;
                        z7 = z36;
                        z3 = zG;
                        zIsEmpty = zIsEmpty2;
                        j5 = j218;
                        textColor = textColor3;
                        str = str10;
                        bool = bool8;
                    } else {
                        boolean z4111 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z4111;
                        a0Var = a0Var3;
                        str3 = str8;
                        z2 = z34;
                        z = z35;
                        str4 = str7;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        long j219 = j14;
                        i2 = i5;
                        nVar = nVar2;
                        z7 = z36;
                        z3 = zG;
                        zIsEmpty = zIsEmpty2;
                        j5 = j219;
                        textColor = textColor3;
                        str = str10;
                        bool = bool2;
                        z5 = false;
                    }
                } else {
                    boolean z4112 = z32;
                    observableField = observableField4;
                    str2 = str12;
                    z6 = z33;
                    observableField2 = observableField5;
                    z4 = z4112;
                    a0Var = a0Var3;
                    nVar = nVar2;
                    observableInt = null;
                    z8 = false;
                    str3 = str8;
                    z3 = zG;
                    z2 = z34;
                    textColor = textColor3;
                    z = z35;
                    str = str10;
                    str4 = str7;
                    bool = bool2;
                    z5 = false;
                    textColor2 = textColor4;
                    f2 = f4;
                    str5 = str6;
                    boolean z4113 = z36;
                    zIsEmpty = zIsEmpty2;
                    j5 = j14;
                    i2 = 0;
                    z7 = z4113;
                }
            } else {
                textColor4 = null;
                str8 = null;
                z35 = false;
            }
            f4 = 0.0f;
            if ((j2 & 788480) != 0) {
                j11 = j2;
                if (uVar != null) {
                    observableField6 = uVar.f3;
                } else {
                    observableField6 = null;
                }
                R(11, observableField6);
                if (observableField6 != null) {
                    o0Var3 = (o0) observableField6.e();
                } else {
                    o0Var3 = null;
                }
            } else {
                j11 = j2;
                observableField6 = null;
                o0Var3 = null;
            }
            if ((j11 & 790528) != 0) {
                observableField3 = observableField6;
                if (uVar != null) {
                    observableField9 = uVar.K2;
                } else {
                    observableField9 = null;
                }
                o0Var = o0Var3;
                R(12, observableField9);
                if (observableField9 != null) {
                    str9 = (String) observableField9.e();
                }
                j12 = j11 & 802818;
                str10 = str9;
                if (j12 != 0) {
                    if (uVar != null) {
                        observableField8 = uVar.N2;
                    } else {
                        observableField8 = null;
                    }
                    R(14, observableField8);
                    if (observableField8 != null) {
                        str13 = (String) observableField8.e();
                    } else {
                        str13 = null;
                    }
                    if (str13 != null) {
                        zIsEmpty3 = str13.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    boolean z315 = !zIsEmpty3;
                    if (j12 != 0) {
                        if (zIsEmpty3) {
                            j17 = 550292684800L;
                        } else {
                            j17 = 275146342400L;
                        }
                        j11 |= j17;
                    }
                    long j2110 = j11;
                    z36 = z315;
                    j13 = j2110;
                } else {
                    j13 = j11;
                    z36 = false;
                }
                j14 = j13;
                if ((j13 & 819200) == 0) {
                    str11 = null;
                } else {
                    if (uVar != null) {
                        observableField7 = uVar.S3;
                    } else {
                        observableField7 = null;
                    }
                    R(15, observableField7);
                    if (observableField7 != null) {
                        str11 = (String) observableField7.e();
                    } else {
                        str11 = null;
                    }
                }
                j15 = j14 & 919748;
                str12 = str11;
                if (j15 != 0) {
                    if (uVar != null) {
                        observableInt2 = uVar.e3;
                    } else {
                        observableInt2 = null;
                    }
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                    if (i5 == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (j15 != 0) {
                        if (z8) {
                            j14 |= j4;
                        } else {
                            j14 |= j3;
                        }
                    }
                    j16 = j14 & 919552;
                    observableInt = observableInt2;
                    if (j16 != 0) {
                        if (i5 == 8) {
                            z37 = true;
                        } else {
                            z37 = false;
                        }
                        if (j16 != 0) {
                            if (z37) {
                                j14 |= 562949953421312L;
                            } else {
                                j14 |= 281474976710656L;
                            }
                        }
                        boolean z4114 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z4114;
                        Boolean bool9 = bool2;
                        z5 = z37;
                        a0Var = a0Var3;
                        str3 = str8;
                        z2 = z34;
                        z = z35;
                        str4 = str7;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        long j2111 = j14;
                        i2 = i5;
                        nVar = nVar2;
                        z7 = z36;
                        z3 = zG;
                        zIsEmpty = zIsEmpty2;
                        j5 = j2111;
                        textColor = textColor3;
                        str = str10;
                        bool = bool9;
                    } else {
                        boolean z4115 = z32;
                        observableField = observableField4;
                        str2 = str12;
                        z6 = z33;
                        observableField2 = observableField5;
                        z4 = z4115;
                        a0Var = a0Var3;
                        str3 = str8;
                        z2 = z34;
                        z = z35;
                        str4 = str7;
                        textColor2 = textColor4;
                        f2 = f4;
                        str5 = str6;
                        long j2112 = j14;
                        i2 = i5;
                        nVar = nVar2;
                        z7 = z36;
                        z3 = zG;
                        zIsEmpty = zIsEmpty2;
                        j5 = j2112;
                        textColor = textColor3;
                        str = str10;
                        bool = bool2;
                        z5 = false;
                    }
                } else {
                    boolean z4116 = z32;
                    observableField = observableField4;
                    str2 = str12;
                    z6 = z33;
                    observableField2 = observableField5;
                    z4 = z4116;
                    a0Var = a0Var3;
                    nVar = nVar2;
                    observableInt = null;
                    z8 = false;
                    str3 = str8;
                    z3 = zG;
                    z2 = z34;
                    textColor = textColor3;
                    z = z35;
                    str = str10;
                    str4 = str7;
                    bool = bool2;
                    z5 = false;
                    textColor2 = textColor4;
                    f2 = f4;
                    str5 = str6;
                    boolean z4117 = z36;
                    zIsEmpty = zIsEmpty2;
                    j5 = j14;
                    i2 = 0;
                    z7 = z4117;
                }
            } else {
                observableField3 = observableField6;
                o0Var = o0Var3;
            }
            str9 = null;
            j12 = j11 & 802818;
            str10 = str9;
            if (j12 != 0) {
                if (uVar != null) {
                    observableField8 = uVar.N2;
                } else {
                    observableField8 = null;
                }
                R(14, observableField8);
                if (observableField8 != null) {
                    str13 = (String) observableField8.e();
                } else {
                    str13 = null;
                }
                if (str13 != null) {
                    zIsEmpty3 = str13.isEmpty();
                } else {
                    zIsEmpty3 = false;
                }
                boolean z316 = !zIsEmpty3;
                if (j12 != 0) {
                    if (zIsEmpty3) {
                        j17 = 550292684800L;
                    } else {
                        j17 = 275146342400L;
                    }
                    j11 |= j17;
                }
                long j2113 = j11;
                z36 = z316;
                j13 = j2113;
            } else {
                j13 = j11;
                z36 = false;
            }
            j14 = j13;
            if ((j13 & 819200) == 0) {
                str11 = null;
            } else {
                if (uVar != null) {
                    observableField7 = uVar.S3;
                } else {
                    observableField7 = null;
                }
                R(15, observableField7);
                if (observableField7 != null) {
                    str11 = (String) observableField7.e();
                } else {
                    str11 = null;
                }
            }
            j15 = j14 & 919748;
            str12 = str11;
            if (j15 != 0) {
                if (uVar != null) {
                    observableInt2 = uVar.e3;
                } else {
                    observableInt2 = null;
                }
                R(17, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
                if (i5 == 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (j15 != 0) {
                    if (z8) {
                        j14 |= j4;
                    } else {
                        j14 |= j3;
                    }
                }
                j16 = j14 & 919552;
                observableInt = observableInt2;
                if (j16 != 0) {
                    if (i5 == 8) {
                        z37 = true;
                    } else {
                        z37 = false;
                    }
                    if (j16 != 0) {
                        if (z37) {
                            j14 |= 562949953421312L;
                        } else {
                            j14 |= 281474976710656L;
                        }
                    }
                    boolean z4118 = z32;
                    observableField = observableField4;
                    str2 = str12;
                    z6 = z33;
                    observableField2 = observableField5;
                    z4 = z4118;
                    Boolean bool10 = bool2;
                    z5 = z37;
                    a0Var = a0Var3;
                    str3 = str8;
                    z2 = z34;
                    z = z35;
                    str4 = str7;
                    textColor2 = textColor4;
                    f2 = f4;
                    str5 = str6;
                    long j2114 = j14;
                    i2 = i5;
                    nVar = nVar2;
                    z7 = z36;
                    z3 = zG;
                    zIsEmpty = zIsEmpty2;
                    j5 = j2114;
                    textColor = textColor3;
                    str = str10;
                    bool = bool10;
                } else {
                    boolean z4119 = z32;
                    observableField = observableField4;
                    str2 = str12;
                    z6 = z33;
                    observableField2 = observableField5;
                    z4 = z4119;
                    a0Var = a0Var3;
                    str3 = str8;
                    z2 = z34;
                    z = z35;
                    str4 = str7;
                    textColor2 = textColor4;
                    f2 = f4;
                    str5 = str6;
                    long j2115 = j14;
                    i2 = i5;
                    nVar = nVar2;
                    z7 = z36;
                    z3 = zG;
                    zIsEmpty = zIsEmpty2;
                    j5 = j2115;
                    textColor = textColor3;
                    str = str10;
                    bool = bool2;
                    z5 = false;
                }
            } else {
                boolean z41110 = z32;
                observableField = observableField4;
                str2 = str12;
                z6 = z33;
                observableField2 = observableField5;
                z4 = z41110;
                a0Var = a0Var3;
                nVar = nVar2;
                observableInt = null;
                z8 = false;
                str3 = str8;
                z3 = zG;
                z2 = z34;
                textColor = textColor3;
                z = z35;
                str = str10;
                str4 = str7;
                bool = bool2;
                z5 = false;
                textColor2 = textColor4;
                f2 = f4;
                str5 = str6;
                boolean z41111 = z36;
                zIsEmpty = zIsEmpty2;
                j5 = j14;
                i2 = 0;
                z7 = z41111;
            }
        } else {
            j3 = FileUtils.ONE_TB;
            j4 = 2199023255552L;
            j5 = j2;
            f2 = 0.0f;
            a0Var = null;
            nVar = null;
            str = null;
            str2 = null;
            textColor = null;
            observableField = null;
            textColor2 = null;
            str3 = null;
            str4 = null;
            observableField2 = null;
            str5 = null;
            observableField3 = null;
            o0Var = null;
            bool = null;
            observableInt = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            zIsEmpty = false;
            z6 = false;
            i2 = 0;
            z7 = false;
            z8 = false;
        }
        if ((j5 & 275414777856L) != 0) {
            if (uVar != null) {
                observableField = uVar.G2;
            }
            R(1, observableField);
            if (observableField != null) {
                str5 = (String) observableField.e();
            }
            if (str5 != null) {
                zIsEmpty = str5.isEmpty();
            }
            z6 = !zIsEmpty;
        }
        String str15 = str5;
        boolean z50 = z6;
        boolean z51 = z4;
        if ((j5 & 134217728) != 0) {
            observableBoolean = uVar != null ? uVar.W3 : null;
            R(6, observableBoolean);
            z9 = observableBoolean != null ? observableBoolean.b : false;
            z10 = !z9;
        } else {
            observableBoolean = null;
            z9 = false;
            z10 = false;
        }
        if ((j5 & 8388608) != 0) {
            ObservableField observableField17 = uVar != null ? uVar.f3 : observableField3;
            R(11, observableField17);
            if (observableField17 != null) {
                o0Var = (o0) observableField17.e();
            }
            o0 o0Var4 = o0Var;
            ObservableField observableField18 = observableField17;
            num = o0Var4 != null ? o0Var4.f83927a : null;
            z11 = num != null;
            o0Var = o0Var4;
            observableField3 = observableField18;
        } else {
            z11 = false;
        }
        if ((j5 & 2147483648L) != 0) {
            ObservableInt observableInt3 = uVar != null ? uVar.e3 : observableInt;
            R(17, observableInt3);
            if (observableInt3 != null) {
                i2 = observableInt3.b;
            }
            boolean z52 = i2 == 0;
            if ((j5 & 919748) != 0) {
                j5 = z52 ? j5 | j4 : j5 | j3;
            }
            z12 = z52;
            i3 = i2;
        } else {
            i3 = i2;
            z12 = z8;
        }
        if ((j5 & 788481) != 0) {
            z13 = z51 ? z11 : false;
        } else {
            z13 = false;
        }
        long j30 = j5 & 919620;
        if (j30 != 0) {
            z14 = z3 ? z10 : false;
            if (j30 != 0) {
                j5 = z14 ? j5 | 2097152 : j5 | FileUtils.ONE_MB;
            }
        } else {
            z14 = false;
        }
        if ((j5 & 802818) != 0) {
            z15 = z7 ? z50 : false;
            z16 = z7 ? true : z50;
        } else {
            z15 = false;
            z16 = false;
        }
        long j31 = j5 & 919808;
        if (j31 != 0) {
            z17 = z2 ? z12 : false;
            if (j31 != 0) {
                j5 |= z17 ? 33554432L : 16777216L;
            }
        } else {
            z17 = false;
        }
        if ((j5 & 1099528404992L) != 0) {
            ObservableField observableField19 = uVar != null ? uVar.f3 : observableField3;
            R(11, observableField19);
            if (observableField19 != null) {
                o0Var = (o0) observableField19.e();
            }
            o0 o0Var5 = o0Var;
            ObservableField observableField20 = observableField19;
            if (o0Var5 != null) {
                num = o0Var5.f83927a;
            }
            z18 = num != null;
            o0Var = o0Var5;
            observableField3 = observableField20;
        } else {
            z18 = z11;
        }
        if ((j5 & 2097152) != 0) {
            z19 = i3 == 8;
            if ((j5 & 919552) != 0) {
                j5 = z19 ? j5 | 562949953421312L : j5 | 281474976710656L;
            }
        } else {
            z19 = z5;
        }
        long j32 = j5 & 919620;
        if (j32 != 0) {
            z20 = z14 ? z19 : false;
            if (j32 != 0) {
                j5 |= z20 ? 8796093022208L : 4398046511104L;
            }
        } else {
            z20 = false;
        }
        if ((j5 & 919808) != 0) {
            z21 = z17 ? true : z18;
        } else {
            z21 = false;
        }
        if ((j5 & 919748) != 0) {
            if (z12) {
                z18 = true;
            }
            if ((j5 & 919552) != 0) {
                j5 |= z18 ? 2251808403619840L : 1125904201809920L;
            }
            if ((j5 & 919680) != 0) {
                j5 = z18 ? j5 | 35184372088832L : j5 | 17592186044416L;
            }
            if ((j5 & 919620) != 0) {
                j5 |= z18 ? 140737488355328L : 70368744177664L;
            }
            if ((j5 & 919552) != 0) {
                z22 = z18;
                DlsTextView dlsTextView = this.x;
                if (z22) {
                    resources = dlsTextView.getResources();
                    i4 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                } else {
                    resources = dlsTextView.getResources();
                    i4 = in.swiggy.android.searchresults.h.dimen_4dp;
                }
                float dimension4 = resources.getDimension(i4);
                dimension = this.x.getResources().getDimension(z22 ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_1_5dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp);
                f3 = dimension4;
            } else {
                z22 = z18;
                z19 = z19;
                dimension = 0.0f;
                f3 = 0.0f;
            }
        } else {
            z19 = z19;
            dimension = 0.0f;
            f3 = 0.0f;
            z22 = false;
        }
        if ((j5 & 35184372088832L) != 0) {
            ObservableField observableField21 = uVar != null ? uVar.M2 : observableField2;
            R(7, observableField21);
            if (observableField21 != null) {
                bool = (Boolean) observableField21.e();
            }
            z23 = !z.G(bool);
        } else {
            z23 = false;
        }
        Boolean bool11 = bool;
        if ((j5 & 571746046443520L) != 0) {
            z24 = z23;
            ObservableField observableField22 = uVar != null ? uVar.f3 : observableField3;
            a0Var2 = a0Var;
            R(11, observableField22);
            if (observableField22 != null) {
                o0Var = (o0) observableField22.e();
            }
            o0Var2 = o0Var;
            if (o0Var2 != null) {
                num = o0Var2.f83927a;
            }
            z25 = num == null;
            j6 = j5 & 919620;
            if (j6 != 0) {
                if (!z22) {
                    z3 = false;
                }
                if (j6 != 0) {
                    if (z3) {
                        j5 |= 137438953472L;
                    } else {
                        j5 |= 68719476736L;
                    }
                }
            } else {
                z3 = false;
            }
            j7 = j5 & 919620;
            if (j7 != 0) {
                if (z20) {
                    z31 = z25;
                } else {
                    z31 = false;
                }
                z26 = z31;
            } else {
                z26 = false;
            }
            j8 = j5 & 919680;
            if (j8 != 0) {
                if (!z22) {
                    z24 = false;
                }
                z27 = z24;
            } else {
                z27 = false;
            }
            j9 = j5 & 919552;
            if (j9 != 0) {
                if (!z19) {
                    z25 = false;
                }
                z28 = z25;
            } else {
                z28 = false;
            }
            if ((j5 & 137438953472L) == 0) {
                if (uVar != null) {
                    observableBoolean2 = uVar.W3;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(6, observableBoolean2);
                if (observableBoolean2 != null) {
                    z30 = observableBoolean2.b;
                } else {
                    z30 = z9;
                }
                z10 = !z30;
            }
            if (j7 != 0) {
                if (!z3) {
                    z10 = false;
                }
                z29 = z10;
            } else {
                z29 = false;
            }
            if ((j5 & 786440) != 0) {
                com.bumptech.glide.d.y0(this.w, str4);
                com.bumptech.glide.d.y0(this.z, str4);
                com.bumptech.glide.d.y0(this.I, str4);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.w, z27);
            }
            if ((j5 & 790528) != 0) {
                com.bumptech.glide.d.y0(this.x, str);
            }
            if (j9 != 0) {
                kotlin.jvm.internal.m.j0(this.x, f3);
                com.facebook.appevents.c.z0(this.I, z28);
                if (z.p >= 11) {
                    this.x.setTranslationY(dimension);
                }
            }
            if ((j5 & 787456) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.n(this.x, textColor2);
            }
            if ((j5 & 919808) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.x, z21);
            }
            if ((j5 & 861184) != 0) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.D(this.x, z, str3, textColor2);
            }
            if ((j5 & 802818) != 0) {
                com.facebook.appevents.c.z0(this.y, z15);
                com.facebook.appevents.c.z0(this.C, z16);
            }
            if ((j5 & 786560) != 0) {
                kotlin.jvm.internal.m.e(this.z, bool11);
            }
            if ((j5 & 917504) != 0) {
                com.facebook.appevents.c.z0(this.A, z12);
            }
            if ((j5 & 786448) != 0) {
                this.A.setDataModel(a0Var2);
            }
            if ((j5 & 524288) != 0) {
                in.swiggy.android.instamart_widgets.di.a.K(this.A, 1.2f);
                in.swiggy.android.instamart_widgets.di.a.K(this.D, 1.2f);
            }
            if ((j5 & 786688) != 0) {
                this.A.b(z2);
            }
            if ((j5 & 786464) != 0) {
                this.B.setData(nVar);
            }
            if ((j5 & 788481) != 0) {
                com.facebook.appevents.c.z0(this.D, z13);
            }
            if ((j5 & 788480) != 0) {
                this.D.setDataModel(o0Var2);
            }
            if (j7 != 0) {
                com.facebook.appevents.c.z0(this.E, z29);
                com.facebook.appevents.c.z0(this.F, z26);
                com.facebook.appevents.c.z0(this.G, z29);
            }
            if ((j5 & 819200) != 0) {
                String str16 = str2;
                com.bumptech.glide.d.y0(this.F, str16);
                com.bumptech.glide.d.y0(this.G, str16);
            }
            if ((j5 & 786944) != 0) {
                TextColor textColor6 = textColor;
                com.facebook.appevents.c.e0(this.F, textColor6);
                com.facebook.appevents.c.e0(this.G, textColor6);
            }
            if ((j5 & 851968) != 0) {
                kotlin.jvm.internal.m.j0(this.F, f2);
            }
            if ((j5 & 786434) != 0) {
                com.bumptech.glide.d.y0(this.H, str15);
                com.facebook.appevents.c.z0(this.H, z50);
            }
        }
        a0Var2 = a0Var;
        z24 = z23;
        o0Var2 = o0Var;
        j6 = j5 & 919620;
        if (j6 != 0) {
            if (!z22) {
                z3 = false;
            }
            if (j6 != 0) {
                if (z3) {
                    j5 |= 137438953472L;
                } else {
                    j5 |= 68719476736L;
                }
            }
        } else {
            z3 = false;
        }
        j7 = j5 & 919620;
        if (j7 != 0) {
            if (z20) {
                z31 = z25;
            } else {
                z31 = false;
            }
            z26 = z31;
        } else {
            z26 = false;
        }
        j8 = j5 & 919680;
        if (j8 != 0) {
            if (!z22) {
                z24 = false;
            }
            z27 = z24;
        } else {
            z27 = false;
        }
        j9 = j5 & 919552;
        if (j9 != 0) {
            if (!z19) {
                z25 = false;
            }
            z28 = z25;
        } else {
            z28 = false;
        }
        if ((j5 & 137438953472L) == 0) {
            if (uVar != null) {
                observableBoolean2 = uVar.W3;
            } else {
                observableBoolean2 = observableBoolean;
            }
            R(6, observableBoolean2);
            if (observableBoolean2 != null) {
                z30 = observableBoolean2.b;
            } else {
                z30 = z9;
            }
            z10 = !z30;
        }
        if (j7 != 0) {
            if (!z3) {
                z10 = false;
            }
            z29 = z10;
        } else {
            z29 = false;
        }
        if ((j5 & 786440) != 0) {
            com.bumptech.glide.d.y0(this.w, str4);
            com.bumptech.glide.d.y0(this.z, str4);
            com.bumptech.glide.d.y0(this.I, str4);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.w, z27);
        }
        if ((j5 & 790528) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if (j9 != 0) {
            kotlin.jvm.internal.m.j0(this.x, f3);
            com.facebook.appevents.c.z0(this.I, z28);
            if (z.p >= 11) {
                this.x.setTranslationY(dimension);
            }
        }
        if ((j5 & 787456) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.x, textColor2);
        }
        if ((j5 & 919808) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.k0(this.x, z21);
        }
        if ((j5 & 861184) != 0) {
            in.swiggy.android.widget.instamart.item.kit.marker.c.D(this.x, z, str3, textColor2);
        }
        if ((j5 & 802818) != 0) {
            com.facebook.appevents.c.z0(this.y, z15);
            com.facebook.appevents.c.z0(this.C, z16);
        }
        if ((j5 & 786560) != 0) {
            kotlin.jvm.internal.m.e(this.z, bool11);
        }
        if ((j5 & 917504) != 0) {
            com.facebook.appevents.c.z0(this.A, z12);
        }
        if ((j5 & 786448) != 0) {
            this.A.setDataModel(a0Var2);
        }
        if ((j5 & 524288) != 0) {
            in.swiggy.android.instamart_widgets.di.a.K(this.A, 1.2f);
            in.swiggy.android.instamart_widgets.di.a.K(this.D, 1.2f);
        }
        if ((j5 & 786688) != 0) {
            this.A.b(z2);
        }
        if ((j5 & 786464) != 0) {
            this.B.setData(nVar);
        }
        if ((j5 & 788481) != 0) {
            com.facebook.appevents.c.z0(this.D, z13);
        }
        if ((j5 & 788480) != 0) {
            this.D.setDataModel(o0Var2);
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0(this.E, z29);
            com.facebook.appevents.c.z0(this.F, z26);
            com.facebook.appevents.c.z0(this.G, z29);
        }
        if ((j5 & 819200) != 0) {
            String str17 = str2;
            com.bumptech.glide.d.y0(this.F, str17);
            com.bumptech.glide.d.y0(this.G, str17);
        }
        if ((j5 & 786944) != 0) {
            TextColor textColor7 = textColor;
            com.facebook.appevents.c.e0(this.F, textColor7);
            com.facebook.appevents.c.e0(this.G, textColor7);
        }
        if ((j5 & 851968) != 0) {
            kotlin.jvm.internal.m.j0(this.F, f2);
        }
        if ((j5 & 786434) != 0) {
            com.bumptech.glide.d.y0(this.H, str15);
            com.facebook.appevents.c.z0(this.H, z50);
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
            this.K = 524288L;
        }
        C();
    }
}
