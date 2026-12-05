package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.componentkit.coupons.ui.CouponCardView;
import in.swiggy.dls.componentkit.coupons.ui.CouponCardViewV2;
import in.swiggy.dls.componentkit.view.lightraysview.ui.DlsCkLightRaysView;
import in.swiggy.dls.componentkit.view.scratchView.ui.DlsCkScratchView;
import in.swiggy.dls.componentkit.view.scratchView.ui.DlsCkScratchViewWithHeader;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends androidx.databinding.z {
    public static final SparseIntArray K;
    public final DlsCkLightRaysView A;
    public final ConstraintLayout B;
    public final Space C;
    public final DLSLottieAnimationView D;
    public final FrameLayout E;
    public final DLSLottieAnimationView F;
    public final DlsCkScratchView G;
    public final DlsCkScratchViewWithHeader H;
    public in.swiggy.android.feature.scratchCards.ui.p I;
    public long J;
    public final CouponCardView w;
    public final CouponCardViewV2 x;
    public final ImageView y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.cross_icon_iv, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.cross_icon_2_iv, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.scratch_card_anchor, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(25, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, K);
        CouponCardView couponCardView = (CouponCardView) objArrX[6];
        CouponCardViewV2 couponCardViewV2 = (CouponCardViewV2) objArrX[8];
        ImageView imageView = (ImageView) objArrX[10];
        ImageView imageView2 = (ImageView) objArrX[9];
        DlsCkLightRaysView dlsCkLightRaysView = (DlsCkLightRaysView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        Space space = (Space) objArrX[11];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[4];
        DlsCkScratchView dlsCkScratchView = (DlsCkScratchView) objArrX[5];
        DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader = (DlsCkScratchViewWithHeader) objArrX[7];
        this.w = couponCardView;
        this.x = couponCardViewV2;
        this.y = imageView;
        this.z = imageView2;
        this.A = dlsCkLightRaysView;
        this.B = constraintLayout;
        this.C = space;
        this.D = dLSLottieAnimationView;
        this.E = frameLayout;
        this.F = dLSLottieAnimationView2;
        this.G = dlsCkScratchView;
        this.H = dlsCkScratchViewWithHeader;
        this.J = -1L;
        couponCardView.setTag(null);
        couponCardViewV2.setTag(null);
        dlsCkLightRaysView.setTag(null);
        constraintLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
        frameLayout.setTag(null);
        dLSLottieAnimationView2.setTag(null);
        dlsCkScratchView.setTag(null);
        dlsCkScratchViewWithHeader.setTag(null);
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
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16777216;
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
        this.I = (in.swiggy.android.feature.scratchCards.ui.p) obj;
        synchronized (this) {
            this.J |= 33554432;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016c  */
    /* JADX WARN: Code duplicated, block: B:101:0x016f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0178  */
    /* JADX WARN: Code duplicated, block: B:106:0x017b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0181  */
    /* JADX WARN: Code duplicated, block: B:110:0x0188  */
    /* JADX WARN: Code duplicated, block: B:113:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0191  */
    /* JADX WARN: Code duplicated, block: B:116:0x0196  */
    /* JADX WARN: Code duplicated, block: B:119:0x019f  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01df  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:156:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0206  */
    /* JADX WARN: Code duplicated, block: B:159:0x020b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0214  */
    /* JADX WARN: Code duplicated, block: B:163:0x021b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0221  */
    /* JADX WARN: Code duplicated, block: B:168:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x022c  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0235  */
    /* JADX WARN: Code duplicated, block: B:174:0x0246  */
    /* JADX WARN: Code duplicated, block: B:175:0x0249  */
    /* JADX WARN: Code duplicated, block: B:177:0x024c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0253  */
    /* JADX WARN: Code duplicated, block: B:179:0x0255  */
    /* JADX WARN: Code duplicated, block: B:182:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0263  */
    /* JADX WARN: Code duplicated, block: B:185:0x0268  */
    /* JADX WARN: Code duplicated, block: B:188:0x0271  */
    /* JADX WARN: Code duplicated, block: B:189:0x0274  */
    /* JADX WARN: Code duplicated, block: B:193:0x027d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x027f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0284  */
    /* JADX WARN: Code duplicated, block: B:199:0x028d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0294  */
    /* JADX WARN: Code duplicated, block: B:204:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x029f  */
    /* JADX WARN: Code duplicated, block: B:207:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:210:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:211:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:213:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:216:0x02c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:222:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:223:0x02da  */
    /* JADX WARN: Code duplicated, block: B:227:0x02e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:230:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:233:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:234:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:236:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:239:0x0305  */
    /* JADX WARN: Code duplicated, block: B:242:0x0313  */
    /* JADX WARN: Code duplicated, block: B:244:0x031b  */
    /* JADX WARN: Code duplicated, block: B:247:0x0324  */
    /* JADX WARN: Code duplicated, block: B:250:0x0330  */
    /* JADX WARN: Code duplicated, block: B:252:0x0334  */
    /* JADX WARN: Code duplicated, block: B:253:0x0337  */
    /* JADX WARN: Code duplicated, block: B:256:0x033f  */
    /* JADX WARN: Code duplicated, block: B:257:0x0346  */
    /* JADX WARN: Code duplicated, block: B:261:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x0353  */
    /* JADX WARN: Code duplicated, block: B:264:0x0358  */
    /* JADX WARN: Code duplicated, block: B:267:0x0361  */
    /* JADX WARN: Code duplicated, block: B:268:0x0364  */
    /* JADX WARN: Code duplicated, block: B:270:0x0367 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:271:0x0369  */
    /* JADX WARN: Code duplicated, block: B:274:0x0377  */
    /* JADX WARN: Code duplicated, block: B:275:0x037d  */
    /* JADX WARN: Code duplicated, block: B:278:0x0389 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x038b  */
    /* JADX WARN: Code duplicated, block: B:280:0x038e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0396  */
    /* JADX WARN: Code duplicated, block: B:284:0x039d  */
    /* JADX WARN: Code duplicated, block: B:287:0x03a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:288:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:290:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:293:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:295:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:315:0x0481 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x0483  */
    /* JADX WARN: Code duplicated, block: B:317:0x0486  */
    /* JADX WARN: Code duplicated, block: B:319:0x048a  */
    /* JADX WARN: Code duplicated, block: B:320:0x048d  */
    /* JADX WARN: Code duplicated, block: B:322:0x0491 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x0493  */
    /* JADX WARN: Code duplicated, block: B:325:0x049b  */
    /* JADX WARN: Code duplicated, block: B:328:0x04a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:331:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:333:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:334:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:336:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:337:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:339:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:342:0x04de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:343:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:344:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:347:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:349:0x04ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:350:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:352:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:355:0x0502 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:356:0x0504  */
    /* JADX WARN: Code duplicated, block: B:358:0x050c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:360:0x0514  */
    /* JADX WARN: Code duplicated, block: B:361:0x0517  */
    /* JADX WARN: Code duplicated, block: B:363:0x051b  */
    /* JADX WARN: Code duplicated, block: B:364:0x051e  */
    /* JADX WARN: Code duplicated, block: B:366:0x0525  */
    /* JADX WARN: Code duplicated, block: B:369:0x052f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:371:0x0532  */
    /* JADX WARN: Code duplicated, block: B:373:0x0536 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:374:0x0538  */
    /* JADX WARN: Code duplicated, block: B:376:0x0540  */
    /* JADX WARN: Code duplicated, block: B:378:0x0548  */
    /* JADX WARN: Code duplicated, block: B:379:0x054b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:381:0x0550  */
    /* JADX WARN: Code duplicated, block: B:384:0x0558  */
    /* JADX WARN: Code duplicated, block: B:385:0x0565  */
    /* JADX WARN: Code duplicated, block: B:388:0x056d  */
    /* JADX WARN: Code duplicated, block: B:391:0x057d  */
    /* JADX WARN: Code duplicated, block: B:394:0x058d  */
    /* JADX WARN: Code duplicated, block: B:397:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:400:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:403:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:406:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:409:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:412:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:415:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:418:0x0608  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:421:0x0624  */
    /* JADX WARN: Code duplicated, block: B:424:0x0631  */
    /* JADX WARN: Code duplicated, block: B:427:0x0649  */
    /* JADX WARN: Code duplicated, block: B:430:0x0658  */
    /* JADX WARN: Code duplicated, block: B:432:0x065f  */
    /* JADX WARN: Code duplicated, block: B:433:0x067d  */
    /* JADX WARN: Code duplicated, block: B:436:0x0686  */
    /* JADX WARN: Code duplicated, block: B:439:0x0696  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:440:0x069e  */
    /* JADX WARN: Code duplicated, block: B:443:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:446:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:449:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:452:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:455:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:458:0x0701  */
    /* JADX WARN: Code duplicated, block: B:461:0x0713  */
    /* JADX WARN: Code duplicated, block: B:464:0x0720  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:471:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0103  */
    /* JADX WARN: Code duplicated, block: B:66:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:71:0x0119  */
    /* JADX WARN: Code duplicated, block: B:72:0x0120  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0133  */
    /* JADX WARN: Code duplicated, block: B:81:0x0136  */
    /* JADX WARN: Code duplicated, block: B:83:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x013b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0140  */
    /* JADX WARN: Code duplicated, block: B:89:0x0147  */
    /* JADX WARN: Code duplicated, block: B:91:0x0152  */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:95:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0162  */
    /* JADX WARN: Code duplicated, block: B:97:0x0165  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        in.swiggy.android.dls.imageloading.e eVar;
        in.swiggy.dls.componentkit.coupons.ui.b bVar;
        Drawable drawable;
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar;
        CharSequence charSequence;
        boolean z2;
        boolean z3;
        in.swiggy.android.feature.scratchCards.ui.m mVar;
        ThemeType themeType;
        in.swiggy.android.feature.scratchCards.ui.m mVar2;
        in.swiggy.android.dls.imageloading.e eVar2;
        float dimension;
        boolean z4;
        float f2;
        float f3;
        float f4;
        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar2;
        boolean z5;
        boolean z6;
        String str;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        float fD;
        Drawable drawable2;
        boolean z12;
        boolean z13;
        boolean z14;
        long j8;
        int i2;
        int i3;
        long j9;
        int i4;
        int i5;
        long j10;
        int i6;
        boolean z15;
        FrameLayout frameLayout;
        int i7;
        long j11;
        boolean z16;
        int i8;
        int i9;
        long j12;
        long j13;
        boolean z17;
        boolean z18;
        int i10;
        int i11;
        long j14;
        long j15;
        ThemeType themeTypeU;
        long j16;
        long j17;
        long j18;
        float dimension2;
        long j19;
        boolean z19;
        float fD2;
        String str2;
        boolean z20;
        float fD3;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        Drawable drawable3;
        Drawable drawable4;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        boolean z21;
        long j25;
        ObservableField observableField3;
        ObservableBoolean observableBoolean2;
        boolean z22;
        int i12;
        long j26;
        ObservableField observableField4;
        ObservableField observableField5;
        Float f5;
        ObservableField observableField6;
        ObservableBoolean observableBoolean3;
        ObservableField observableField7;
        ObservableBoolean observableBoolean4;
        ObservableField observableField8;
        Float f6;
        ObservableBoolean observableBoolean5;
        ObservableField observableField9;
        Float f7;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableField observableField10;
        ObservableBoolean observableBoolean8;
        ObservableBoolean observableBoolean9;
        boolean z23;
        FrameLayout frameLayout2;
        Resources resources;
        int i13;
        long j27;
        ObservableField observableField11;
        ObservableBoolean observableBoolean10;
        long j28;
        ObservableBoolean observableBoolean11;
        long j29;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.feature.scratchCards.ui.p pVar = this.I;
        if ((134217727 & j2) != 0) {
            if ((j2 & 100663297) == 0) {
                z8 = false;
            } else {
                ObservableBoolean observableBoolean12 = pVar != null ? pVar.u : null;
                R(0, observableBoolean12);
                if (observableBoolean12 != null) {
                    z8 = observableBoolean12.b;
                } else {
                    z8 = false;
                }
            }
            if ((j2 & 100663296) == 0 || pVar == null) {
                j3 = 109051904;
                mVar2 = null;
                themeTypeU = null;
                mVar = null;
            } else {
                mVar2 = pVar.p0;
                j3 = 109051904;
                themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) pVar.f50131l).a());
                mVar = pVar.c0;
            }
            if ((j2 & 100663298) != 0) {
                j4 = 102760448;
                ObservableField observableField12 = pVar != null ? pVar.H : null;
                R(1, observableField12);
                eVar2 = observableField12 != null ? (in.swiggy.android.dls.imageloading.e) observableField12.e() : null;
                j16 = j2 & 100663428;
                j5 = 101187584;
                if (j16 != 0) {
                    if (pVar != null) {
                        observableBoolean11 = pVar.y;
                    } else {
                        observableBoolean11 = null;
                    }
                    R(2, observableBoolean11);
                    if (observableBoolean11 != null) {
                        z9 = observableBoolean11.b;
                    } else {
                        z9 = false;
                    }
                    if (j16 != 0) {
                        if (z9) {
                            j29 = 281476050452480L;
                        } else {
                            j29 = 140738025226240L;
                        }
                        j2 |= j29;
                    }
                } else {
                    z9 = false;
                }
                j17 = j2 & 100663432;
                if (j17 != 0) {
                    if (pVar != null) {
                        observableBoolean10 = pVar.z;
                    } else {
                        observableBoolean10 = null;
                    }
                    j6 = 100925440;
                    R(3, observableBoolean10);
                    if (observableBoolean10 != null) {
                        z10 = observableBoolean10.b;
                    } else {
                        z10 = false;
                    }
                    if (j17 != 0) {
                        if (z10) {
                            j28 = 275146342400L;
                        } else {
                            j28 = 137573171200L;
                        }
                        j2 |= j28;
                    }
                } else {
                    j6 = 100925440;
                    z10 = false;
                }
                if ((j2 & 100663312) == 0) {
                    eVar = null;
                } else {
                    if (pVar != null) {
                        observableField11 = pVar.P;
                    } else {
                        observableField11 = null;
                    }
                    R(4, observableField11);
                    if (observableField11 != null) {
                        eVar = (in.swiggy.android.dls.imageloading.e) observableField11.e();
                    } else {
                        eVar = null;
                    }
                }
                j18 = j2 & 100663328;
                if (j18 != 0) {
                    if (pVar != null) {
                        observableBoolean9 = pVar.B;
                    } else {
                        observableBoolean9 = null;
                    }
                    R(5, observableBoolean9);
                    if (observableBoolean9 != null) {
                        z23 = observableBoolean9.b;
                    } else {
                        z23 = false;
                    }
                    if (j18 != 0) {
                        if (z23) {
                            j27 = FileUtils.ONE_PB;
                        } else {
                            j27 = 562949953421312L;
                        }
                        j2 |= j27;
                    }
                    frameLayout2 = this.E;
                    if (z23) {
                        resources = frameLayout2.getResources();
                        i13 = in.swiggy.android.commonapp.f.dimen_1_5dp;
                    } else {
                        resources = frameLayout2.getResources();
                        i13 = in.swiggy.android.commonapp.f.dimen_0dp;
                    }
                    dimension2 = resources.getDimension(i13);
                } else {
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 100663360) == 0) {
                    z = false;
                } else {
                    if (pVar != null) {
                        observableBoolean8 = pVar.D;
                    } else {
                        observableBoolean8 = null;
                    }
                    R(6, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z = observableBoolean8.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 100663552) == 0) {
                    drawable2 = null;
                } else {
                    if (pVar != null) {
                        observableField10 = pVar.O;
                    } else {
                        observableField10 = null;
                    }
                    R(8, observableField10);
                    if (observableField10 != null) {
                        drawable2 = (Drawable) observableField10.e();
                    } else {
                        drawable2 = null;
                    }
                }
                if ((j2 & 100663808) != 0) {
                    if (pVar != null) {
                        observableBoolean7 = pVar.A;
                    } else {
                        observableBoolean7 = null;
                    }
                    j19 = j2;
                    R(9, observableBoolean7);
                    z5 = observableBoolean7 != null ? observableBoolean7.b : false;
                    if ((j19 & 100664320) == 0) {
                        z19 = false;
                    } else {
                        if (pVar != null) {
                            observableBoolean6 = pVar.F;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(10, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z19 = observableBoolean6.b;
                        } else {
                            z19 = false;
                        }
                    }
                    if ((j19 & 100665344) != 0) {
                        if (pVar != null) {
                            observableField9 = pVar.v;
                        } else {
                            observableField9 = null;
                        }
                        R(11, observableField9);
                        if (observableField9 != null) {
                            f7 = (Float) observableField9.e();
                        } else {
                            f7 = null;
                        }
                        fD2 = androidx.databinding.z.D(f7);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & 100667392) != 0) {
                        if (pVar != null) {
                            observableBoolean5 = pVar.C;
                        } else {
                            observableBoolean5 = null;
                        }
                        f4 = fD2;
                        R(12, observableBoolean5);
                        boolean z24 = observableBoolean5 != null ? observableBoolean5.b : false;
                        if ((j19 & 100671488) != 0) {
                            if (pVar != null) {
                                observableField8 = pVar.w;
                            } else {
                                observableField8 = null;
                            }
                            R(13, observableField8);
                            if (observableField8 != null) {
                                f6 = (Float) observableField8.e();
                            } else {
                                f6 = null;
                            }
                            fD = androidx.databinding.z.D(f6);
                        } else {
                            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & 101728256) != 0) {
                            if (pVar != null) {
                                observableBoolean4 = pVar.t;
                                observableField7 = pVar.r;
                            } else {
                                observableField7 = null;
                                observableBoolean4 = null;
                            }
                            z6 = z19;
                            R(14, observableBoolean4);
                            R(20, observableField7);
                            if (observableBoolean4 != null) {
                                z7 = observableBoolean4.b;
                            } else {
                                z7 = false;
                            }
                            if (observableField7 != null) {
                                str2 = (String) observableField7.e();
                            } else {
                                str2 = null;
                            }
                        } else {
                            fD = fD;
                            z6 = z19;
                            str2 = null;
                            z7 = false;
                        }
                        if ((j19 & 100696064) != 0) {
                            if (pVar != null) {
                                observableBoolean3 = pVar.I;
                            } else {
                                observableBoolean3 = null;
                            }
                            str = str2;
                            R(15, observableBoolean3);
                            z20 = observableBoolean3 != null ? observableBoolean3.b : false;
                            if ((j19 & 100728832) != 0) {
                                if (pVar != null) {
                                    observableField6 = pVar.K;
                                } else {
                                    observableField6 = null;
                                }
                                z2 = z20;
                                R(16, observableField6);
                                charSequence = observableField6 != null ? (CharSequence) observableField6.e() : null;
                                if ((j19 & 100794368) != 0) {
                                    if (pVar != null) {
                                        observableField5 = pVar.x;
                                    } else {
                                        observableField5 = null;
                                    }
                                    R(17, observableField5);
                                    if (observableField5 != null) {
                                        f5 = (Float) observableField5.e();
                                    } else {
                                        f5 = null;
                                    }
                                    fD3 = androidx.databinding.z.D(f5);
                                } else {
                                    fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if ((j19 & j6) != 0) {
                                    if (pVar != null) {
                                        observableField4 = pVar.U;
                                    } else {
                                        observableField4 = null;
                                    }
                                    f3 = fD3;
                                    R(18, observableField4);
                                    in.swiggy.dls.componentkit.coupons.datamodels.a aVar3 = observableField4 != null ? (in.swiggy.dls.componentkit.coupons.datamodels.a) observableField4.e() : null;
                                    j20 = j19 & 101187584;
                                    aVar = aVar3;
                                    if (j20 != 0) {
                                        if (pVar != null) {
                                            observableBoolean2 = pVar.G;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(19, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z22 = observableBoolean2.b;
                                        } else {
                                            z22 = false;
                                        }
                                        if (j20 != 0) {
                                            if (z22) {
                                                j26 = 68719476736L;
                                            } else {
                                                j26 = 34359738368L;
                                            }
                                            j19 |= j26;
                                        }
                                        Resources resources2 = this.G.getResources();
                                        if (z22) {
                                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                        } else {
                                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                        }
                                        dimension = resources2.getDimension(i12);
                                        z4 = z22;
                                    } else {
                                        z4 = false;
                                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    }
                                    j21 = j19;
                                    if ((j21 & j4) != 0) {
                                        j22 = j21;
                                        if (pVar != null) {
                                            observableField3 = pVar.R;
                                        } else {
                                            observableField3 = null;
                                        }
                                        R(21, observableField3);
                                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar4 = observableField3 != null ? (in.swiggy.dls.componentkit.view.scratchView.ui.a) observableField3.e() : null;
                                        j23 = j22 & 104857728;
                                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar5 = aVar4;
                                        if (j23 != 0) {
                                            if (pVar != null) {
                                                observableBoolean = pVar.s;
                                            } else {
                                                observableBoolean = null;
                                            }
                                            R(22, observableBoolean);
                                            if (observableBoolean != null) {
                                                z21 = observableBoolean.b;
                                            } else {
                                                z21 = false;
                                            }
                                            if (j23 != 0) {
                                                if (z21) {
                                                    j25 = 4398046511104L;
                                                } else {
                                                    j25 = 2199023255552L;
                                                }
                                                j22 |= j25;
                                            }
                                            long j30 = j22;
                                            z11 = z21;
                                            j24 = j30;
                                        } else {
                                            j24 = j22;
                                            z11 = false;
                                        }
                                        j7 = j24;
                                        if ((j24 & j3) == 0) {
                                            drawable3 = null;
                                        } else {
                                            if (pVar != null) {
                                                observableField2 = pVar.L;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(23, observableField2);
                                            if (observableField2 != null) {
                                                drawable3 = (Drawable) observableField2.e();
                                            } else {
                                                drawable3 = null;
                                            }
                                        }
                                        if ((j7 & 117440512) != 0) {
                                            if (pVar != null) {
                                                observableField = pVar.Q;
                                            } else {
                                                observableField = null;
                                            }
                                            drawable4 = drawable3;
                                            R(24, observableField);
                                            if (observableField != null) {
                                                in.swiggy.dls.componentkit.coupons.ui.b bVar2 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                                float f8 = dimension2;
                                                bVar = bVar2;
                                                f2 = f8;
                                                drawable = drawable4;
                                            }
                                            themeType = themeTypeU;
                                            z3 = z24;
                                            aVar2 = aVar5;
                                        } else {
                                            drawable4 = drawable3;
                                        }
                                        drawable = drawable4;
                                        f2 = dimension2;
                                        bVar = null;
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar5;
                                    } else {
                                        j22 = j21;
                                    }
                                    j23 = j22 & 104857728;
                                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar6 = aVar4;
                                    if (j23 != 0) {
                                        if (pVar != null) {
                                            observableBoolean = pVar.s;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(22, observableBoolean);
                                        if (observableBoolean != null) {
                                            z21 = observableBoolean.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if (j23 != 0) {
                                            if (z21) {
                                                j25 = 4398046511104L;
                                            } else {
                                                j25 = 2199023255552L;
                                            }
                                            j22 |= j25;
                                        }
                                        long j31 = j22;
                                        z11 = z21;
                                        j24 = j31;
                                    } else {
                                        j24 = j22;
                                        z11 = false;
                                    }
                                    j7 = j24;
                                    if ((j24 & j3) == 0) {
                                        drawable3 = null;
                                    } else {
                                        if (pVar != null) {
                                            observableField2 = pVar.L;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            drawable3 = (Drawable) observableField2.e();
                                        } else {
                                            drawable3 = null;
                                        }
                                    }
                                    if ((j7 & 117440512) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.Q;
                                        } else {
                                            observableField = null;
                                        }
                                        drawable4 = drawable3;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.dls.componentkit.coupons.ui.b bVar3 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                            float f9 = dimension2;
                                            bVar = bVar3;
                                            f2 = f9;
                                            drawable = drawable4;
                                        }
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar6;
                                    } else {
                                        drawable4 = drawable3;
                                    }
                                    drawable = drawable4;
                                    f2 = dimension2;
                                    bVar = null;
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar6;
                                } else {
                                    f3 = fD3;
                                }
                                j20 = j19 & 101187584;
                                aVar = aVar3;
                                if (j20 != 0) {
                                    if (pVar != null) {
                                        observableBoolean2 = pVar.G;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(19, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z22 = observableBoolean2.b;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j20 != 0) {
                                        if (z22) {
                                            j26 = 68719476736L;
                                        } else {
                                            j26 = 34359738368L;
                                        }
                                        j19 |= j26;
                                    }
                                    Resources resources3 = this.G.getResources();
                                    if (z22) {
                                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                    } else {
                                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                    }
                                    dimension = resources3.getDimension(i12);
                                    z4 = z22;
                                } else {
                                    z4 = false;
                                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                j21 = j19;
                                if ((j21 & j4) != 0) {
                                    j22 = j21;
                                    if (pVar != null) {
                                        observableField3 = pVar.R;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(21, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    j23 = j22 & 104857728;
                                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar7 = aVar4;
                                    if (j23 != 0) {
                                        if (pVar != null) {
                                            observableBoolean = pVar.s;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(22, observableBoolean);
                                        if (observableBoolean != null) {
                                            z21 = observableBoolean.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if (j23 != 0) {
                                            if (z21) {
                                                j25 = 4398046511104L;
                                            } else {
                                                j25 = 2199023255552L;
                                            }
                                            j22 |= j25;
                                        }
                                        long j32 = j22;
                                        z11 = z21;
                                        j24 = j32;
                                    } else {
                                        j24 = j22;
                                        z11 = false;
                                    }
                                    j7 = j24;
                                    if ((j24 & j3) == 0) {
                                        drawable3 = null;
                                    } else {
                                        if (pVar != null) {
                                            observableField2 = pVar.L;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            drawable3 = (Drawable) observableField2.e();
                                        } else {
                                            drawable3 = null;
                                        }
                                    }
                                    if ((j7 & 117440512) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.Q;
                                        } else {
                                            observableField = null;
                                        }
                                        drawable4 = drawable3;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.dls.componentkit.coupons.ui.b bVar4 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                            float f10 = dimension2;
                                            bVar = bVar4;
                                            f2 = f10;
                                            drawable = drawable4;
                                        }
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar7;
                                    } else {
                                        drawable4 = drawable3;
                                    }
                                    drawable = drawable4;
                                    f2 = dimension2;
                                    bVar = null;
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar7;
                                } else {
                                    j22 = j21;
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar8 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j33 = j22;
                                    z11 = z21;
                                    j24 = j33;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar5 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11 = dimension2;
                                        bVar = bVar5;
                                        f2 = f11;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar8;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar8;
                            } else {
                                z2 = z20;
                            }
                            if ((j19 & 100794368) != 0) {
                                if (pVar != null) {
                                    observableField5 = pVar.x;
                                } else {
                                    observableField5 = null;
                                }
                                R(17, observableField5);
                                if (observableField5 != null) {
                                    f5 = (Float) observableField5.e();
                                } else {
                                    f5 = null;
                                }
                                fD3 = androidx.databinding.z.D(f5);
                            } else {
                                fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j19 & j6) != 0) {
                                if (pVar != null) {
                                    observableField4 = pVar.U;
                                } else {
                                    observableField4 = null;
                                }
                                f3 = fD3;
                                R(18, observableField4);
                                if (observableField4 != null) {
                                }
                                j20 = j19 & 101187584;
                                aVar = aVar3;
                                if (j20 != 0) {
                                    if (pVar != null) {
                                        observableBoolean2 = pVar.G;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(19, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z22 = observableBoolean2.b;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j20 != 0) {
                                        if (z22) {
                                            j26 = 68719476736L;
                                        } else {
                                            j26 = 34359738368L;
                                        }
                                        j19 |= j26;
                                    }
                                    Resources resources4 = this.G.getResources();
                                    if (z22) {
                                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                    } else {
                                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                    }
                                    dimension = resources4.getDimension(i12);
                                    z4 = z22;
                                } else {
                                    z4 = false;
                                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                j21 = j19;
                                if ((j21 & j4) != 0) {
                                    j22 = j21;
                                    if (pVar != null) {
                                        observableField3 = pVar.R;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(21, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    j23 = j22 & 104857728;
                                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar9 = aVar4;
                                    if (j23 != 0) {
                                        if (pVar != null) {
                                            observableBoolean = pVar.s;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(22, observableBoolean);
                                        if (observableBoolean != null) {
                                            z21 = observableBoolean.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if (j23 != 0) {
                                            if (z21) {
                                                j25 = 4398046511104L;
                                            } else {
                                                j25 = 2199023255552L;
                                            }
                                            j22 |= j25;
                                        }
                                        long j34 = j22;
                                        z11 = z21;
                                        j24 = j34;
                                    } else {
                                        j24 = j22;
                                        z11 = false;
                                    }
                                    j7 = j24;
                                    if ((j24 & j3) == 0) {
                                        drawable3 = null;
                                    } else {
                                        if (pVar != null) {
                                            observableField2 = pVar.L;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            drawable3 = (Drawable) observableField2.e();
                                        } else {
                                            drawable3 = null;
                                        }
                                    }
                                    if ((j7 & 117440512) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.Q;
                                        } else {
                                            observableField = null;
                                        }
                                        drawable4 = drawable3;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.dls.componentkit.coupons.ui.b bVar6 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                            float f12 = dimension2;
                                            bVar = bVar6;
                                            f2 = f12;
                                            drawable = drawable4;
                                        }
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar9;
                                    } else {
                                        drawable4 = drawable3;
                                    }
                                    drawable = drawable4;
                                    f2 = dimension2;
                                    bVar = null;
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar9;
                                } else {
                                    j22 = j21;
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar10 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j35 = j22;
                                    z11 = z21;
                                    j24 = j35;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar7 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f13 = dimension2;
                                        bVar = bVar7;
                                        f2 = f13;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar10;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar10;
                            } else {
                                f3 = fD3;
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources5 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources5.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j36 = j22;
                                    z11 = z21;
                                    j24 = j36;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar8 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f14 = dimension2;
                                        bVar = bVar8;
                                        f2 = f14;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar12 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j37 = j22;
                                z11 = z21;
                                j24 = j37;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar9 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f15 = dimension2;
                                    bVar = bVar9;
                                    f2 = f15;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar12;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar12;
                        } else {
                            str = str2;
                        }
                        if ((j19 & 100728832) != 0) {
                            if (pVar != null) {
                                observableField6 = pVar.K;
                            } else {
                                observableField6 = null;
                            }
                            z2 = z20;
                            R(16, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j19 & 100794368) != 0) {
                                if (pVar != null) {
                                    observableField5 = pVar.x;
                                } else {
                                    observableField5 = null;
                                }
                                R(17, observableField5);
                                if (observableField5 != null) {
                                    f5 = (Float) observableField5.e();
                                } else {
                                    f5 = null;
                                }
                                fD3 = androidx.databinding.z.D(f5);
                            } else {
                                fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j19 & j6) != 0) {
                                if (pVar != null) {
                                    observableField4 = pVar.U;
                                } else {
                                    observableField4 = null;
                                }
                                f3 = fD3;
                                R(18, observableField4);
                                if (observableField4 != null) {
                                }
                                j20 = j19 & 101187584;
                                aVar = aVar3;
                                if (j20 != 0) {
                                    if (pVar != null) {
                                        observableBoolean2 = pVar.G;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(19, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z22 = observableBoolean2.b;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j20 != 0) {
                                        if (z22) {
                                            j26 = 68719476736L;
                                        } else {
                                            j26 = 34359738368L;
                                        }
                                        j19 |= j26;
                                    }
                                    Resources resources6 = this.G.getResources();
                                    if (z22) {
                                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                    } else {
                                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                    }
                                    dimension = resources6.getDimension(i12);
                                    z4 = z22;
                                } else {
                                    z4 = false;
                                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                j21 = j19;
                                if ((j21 & j4) != 0) {
                                    j22 = j21;
                                    if (pVar != null) {
                                        observableField3 = pVar.R;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(21, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    j23 = j22 & 104857728;
                                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar13 = aVar4;
                                    if (j23 != 0) {
                                        if (pVar != null) {
                                            observableBoolean = pVar.s;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(22, observableBoolean);
                                        if (observableBoolean != null) {
                                            z21 = observableBoolean.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if (j23 != 0) {
                                            if (z21) {
                                                j25 = 4398046511104L;
                                            } else {
                                                j25 = 2199023255552L;
                                            }
                                            j22 |= j25;
                                        }
                                        long j38 = j22;
                                        z11 = z21;
                                        j24 = j38;
                                    } else {
                                        j24 = j22;
                                        z11 = false;
                                    }
                                    j7 = j24;
                                    if ((j24 & j3) == 0) {
                                        drawable3 = null;
                                    } else {
                                        if (pVar != null) {
                                            observableField2 = pVar.L;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            drawable3 = (Drawable) observableField2.e();
                                        } else {
                                            drawable3 = null;
                                        }
                                    }
                                    if ((j7 & 117440512) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.Q;
                                        } else {
                                            observableField = null;
                                        }
                                        drawable4 = drawable3;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.dls.componentkit.coupons.ui.b bVar10 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                            float f16 = dimension2;
                                            bVar = bVar10;
                                            f2 = f16;
                                            drawable = drawable4;
                                        }
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar13;
                                    } else {
                                        drawable4 = drawable3;
                                    }
                                    drawable = drawable4;
                                    f2 = dimension2;
                                    bVar = null;
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar13;
                                } else {
                                    j22 = j21;
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar14 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j39 = j22;
                                    z11 = z21;
                                    j24 = j39;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar11 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f17 = dimension2;
                                        bVar = bVar11;
                                        f2 = f17;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar14;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar14;
                            } else {
                                f3 = fD3;
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources7 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources7.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar15 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j310 = j22;
                                    z11 = z21;
                                    j24 = j310;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar12 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f18 = dimension2;
                                        bVar = bVar12;
                                        f2 = f18;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar15;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar15;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar16 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311 = j22;
                                z11 = z21;
                                j24 = j311;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar13 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f19 = dimension2;
                                    bVar = bVar13;
                                    f2 = f19;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar16;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar16;
                        } else {
                            z2 = z20;
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources8 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources8.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar17 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j312 = j22;
                                    z11 = z21;
                                    j24 = j312;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar14 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f110 = dimension2;
                                        bVar = bVar14;
                                        f2 = f110;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar17;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar17;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar18 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j313 = j22;
                                z11 = z21;
                                j24 = j313;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar15 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111 = dimension2;
                                    bVar = bVar15;
                                    f2 = f111;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar18;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar18;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources9 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources9.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar19 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j314 = j22;
                                z11 = z21;
                                j24 = j314;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar16 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f112 = dimension2;
                                    bVar = bVar16;
                                    f2 = f112;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar19;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar19;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar110 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j315 = j22;
                            z11 = z21;
                            j24 = j315;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar17 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f113 = dimension2;
                                bVar = bVar17;
                                f2 = f113;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar110;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar110;
                    } else {
                        f4 = fD2;
                    }
                    if ((j19 & 100671488) != 0) {
                        if (pVar != null) {
                            observableField8 = pVar.w;
                        } else {
                            observableField8 = null;
                        }
                        R(13, observableField8);
                        if (observableField8 != null) {
                            f6 = (Float) observableField8.e();
                        } else {
                            f6 = null;
                        }
                        fD = androidx.databinding.z.D(f6);
                    } else {
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & 101728256) != 0) {
                        if (pVar != null) {
                            observableBoolean4 = pVar.t;
                            observableField7 = pVar.r;
                        } else {
                            observableField7 = null;
                            observableBoolean4 = null;
                        }
                        z6 = z19;
                        R(14, observableBoolean4);
                        R(20, observableField7);
                        if (observableBoolean4 != null) {
                            z7 = observableBoolean4.b;
                        } else {
                            z7 = false;
                        }
                        if (observableField7 != null) {
                            str2 = (String) observableField7.e();
                        } else {
                            str2 = null;
                        }
                    } else {
                        fD = fD;
                        z6 = z19;
                        str2 = null;
                        z7 = false;
                    }
                    if ((j19 & 100696064) != 0) {
                        if (pVar != null) {
                            observableBoolean3 = pVar.I;
                        } else {
                            observableBoolean3 = null;
                        }
                        str = str2;
                        R(15, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j19 & 100728832) != 0) {
                            if (pVar != null) {
                                observableField6 = pVar.K;
                            } else {
                                observableField6 = null;
                            }
                            z2 = z20;
                            R(16, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j19 & 100794368) != 0) {
                                if (pVar != null) {
                                    observableField5 = pVar.x;
                                } else {
                                    observableField5 = null;
                                }
                                R(17, observableField5);
                                if (observableField5 != null) {
                                    f5 = (Float) observableField5.e();
                                } else {
                                    f5 = null;
                                }
                                fD3 = androidx.databinding.z.D(f5);
                            } else {
                                fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j19 & j6) != 0) {
                                if (pVar != null) {
                                    observableField4 = pVar.U;
                                } else {
                                    observableField4 = null;
                                }
                                f3 = fD3;
                                R(18, observableField4);
                                if (observableField4 != null) {
                                }
                                j20 = j19 & 101187584;
                                aVar = aVar3;
                                if (j20 != 0) {
                                    if (pVar != null) {
                                        observableBoolean2 = pVar.G;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(19, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z22 = observableBoolean2.b;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j20 != 0) {
                                        if (z22) {
                                            j26 = 68719476736L;
                                        } else {
                                            j26 = 34359738368L;
                                        }
                                        j19 |= j26;
                                    }
                                    Resources resources10 = this.G.getResources();
                                    if (z22) {
                                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                    } else {
                                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                    }
                                    dimension = resources10.getDimension(i12);
                                    z4 = z22;
                                } else {
                                    z4 = false;
                                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                j21 = j19;
                                if ((j21 & j4) != 0) {
                                    j22 = j21;
                                    if (pVar != null) {
                                        observableField3 = pVar.R;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(21, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    j23 = j22 & 104857728;
                                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111 = aVar4;
                                    if (j23 != 0) {
                                        if (pVar != null) {
                                            observableBoolean = pVar.s;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(22, observableBoolean);
                                        if (observableBoolean != null) {
                                            z21 = observableBoolean.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if (j23 != 0) {
                                            if (z21) {
                                                j25 = 4398046511104L;
                                            } else {
                                                j25 = 2199023255552L;
                                            }
                                            j22 |= j25;
                                        }
                                        long j316 = j22;
                                        z11 = z21;
                                        j24 = j316;
                                    } else {
                                        j24 = j22;
                                        z11 = false;
                                    }
                                    j7 = j24;
                                    if ((j24 & j3) == 0) {
                                        drawable3 = null;
                                    } else {
                                        if (pVar != null) {
                                            observableField2 = pVar.L;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            drawable3 = (Drawable) observableField2.e();
                                        } else {
                                            drawable3 = null;
                                        }
                                    }
                                    if ((j7 & 117440512) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.Q;
                                        } else {
                                            observableField = null;
                                        }
                                        drawable4 = drawable3;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.dls.componentkit.coupons.ui.b bVar18 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                            float f114 = dimension2;
                                            bVar = bVar18;
                                            f2 = f114;
                                            drawable = drawable4;
                                        }
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar111;
                                    } else {
                                        drawable4 = drawable3;
                                    }
                                    drawable = drawable4;
                                    f2 = dimension2;
                                    bVar = null;
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar111;
                                } else {
                                    j22 = j21;
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar112 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j317 = j22;
                                    z11 = z21;
                                    j24 = j317;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar19 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f115 = dimension2;
                                        bVar = bVar19;
                                        f2 = f115;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar112;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar112;
                            } else {
                                f3 = fD3;
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources11 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources11.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar113 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j318 = j22;
                                    z11 = z21;
                                    j24 = j318;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f116 = dimension2;
                                        bVar = bVar110;
                                        f2 = f116;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar113;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar113;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar114 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j319 = j22;
                                z11 = z21;
                                j24 = j319;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f117 = dimension2;
                                    bVar = bVar111;
                                    f2 = f117;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar114;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar114;
                        } else {
                            z2 = z20;
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources12 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources12.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar115 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j3110 = j22;
                                    z11 = z21;
                                    j24 = j3110;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f118 = dimension2;
                                        bVar = bVar112;
                                        f2 = f118;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar115;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar115;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar116 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111 = j22;
                                z11 = z21;
                                j24 = j3111;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f119 = dimension2;
                                    bVar = bVar113;
                                    f2 = f119;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar116;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar116;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources13 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources13.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar117 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3112 = j22;
                                z11 = z21;
                                j24 = j3112;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1110 = dimension2;
                                    bVar = bVar114;
                                    f2 = f1110;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar117;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar117;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar118 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3113 = j22;
                            z11 = z21;
                            j24 = j3113;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111 = dimension2;
                                bVar = bVar115;
                                f2 = f1111;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar118;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar118;
                    } else {
                        str = str2;
                    }
                    if ((j19 & 100728832) != 0) {
                        if (pVar != null) {
                            observableField6 = pVar.K;
                        } else {
                            observableField6 = null;
                        }
                        z2 = z20;
                        R(16, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources14 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources14.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar119 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j3114 = j22;
                                    z11 = z21;
                                    j24 = j3114;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f1112 = dimension2;
                                        bVar = bVar116;
                                        f2 = f1112;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar119;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar119;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1110 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3115 = j22;
                                z11 = z21;
                                j24 = j3115;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1113 = dimension2;
                                    bVar = bVar117;
                                    f2 = f1113;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar1110;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1110;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources15 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources15.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3116 = j22;
                                z11 = z21;
                                j24 = j3116;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1114 = dimension2;
                                    bVar = bVar118;
                                    f2 = f1114;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar1111;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1112 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3117 = j22;
                            z11 = z21;
                            j24 = j3117;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1115 = dimension2;
                                bVar = bVar119;
                                f2 = f1115;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1112;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1112;
                    } else {
                        z2 = z20;
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources16 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources16.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1113 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3118 = j22;
                                z11 = z21;
                                j24 = j3118;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar1110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1116 = dimension2;
                                    bVar = bVar1110;
                                    f2 = f1116;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar1113;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1113;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1114 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3119 = j22;
                            z11 = z21;
                            j24 = j3119;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1117 = dimension2;
                                bVar = bVar1111;
                                f2 = f1117;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1114;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1114;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources17 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources17.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1115 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j31110 = j22;
                            z11 = z21;
                            j24 = j31110;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1118 = dimension2;
                                bVar = bVar1112;
                                f2 = f1118;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1115;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1115;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1116 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111 = j22;
                        z11 = z21;
                        j24 = j31111;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1119 = dimension2;
                            bVar = bVar1113;
                            f2 = f1119;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1116;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1116;
                } else {
                    j19 = j2;
                }
                if ((j19 & 100664320) == 0) {
                    z19 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean6 = pVar.F;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(10, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z19 = observableBoolean6.b;
                    } else {
                        z19 = false;
                    }
                }
                if ((j19 & 100665344) != 0) {
                    if (pVar != null) {
                        observableField9 = pVar.v;
                    } else {
                        observableField9 = null;
                    }
                    R(11, observableField9);
                    if (observableField9 != null) {
                        f7 = (Float) observableField9.e();
                    } else {
                        f7 = null;
                    }
                    fD2 = androidx.databinding.z.D(f7);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & 100667392) != 0) {
                    if (pVar != null) {
                        observableBoolean5 = pVar.C;
                    } else {
                        observableBoolean5 = null;
                    }
                    f4 = fD2;
                    R(12, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j19 & 100671488) != 0) {
                        if (pVar != null) {
                            observableField8 = pVar.w;
                        } else {
                            observableField8 = null;
                        }
                        R(13, observableField8);
                        if (observableField8 != null) {
                            f6 = (Float) observableField8.e();
                        } else {
                            f6 = null;
                        }
                        fD = androidx.databinding.z.D(f6);
                    } else {
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & 101728256) != 0) {
                        if (pVar != null) {
                            observableBoolean4 = pVar.t;
                            observableField7 = pVar.r;
                        } else {
                            observableField7 = null;
                            observableBoolean4 = null;
                        }
                        z6 = z19;
                        R(14, observableBoolean4);
                        R(20, observableField7);
                        if (observableBoolean4 != null) {
                            z7 = observableBoolean4.b;
                        } else {
                            z7 = false;
                        }
                        if (observableField7 != null) {
                            str2 = (String) observableField7.e();
                        } else {
                            str2 = null;
                        }
                    } else {
                        fD = fD;
                        z6 = z19;
                        str2 = null;
                        z7 = false;
                    }
                    if ((j19 & 100696064) != 0) {
                        if (pVar != null) {
                            observableBoolean3 = pVar.I;
                        } else {
                            observableBoolean3 = null;
                        }
                        str = str2;
                        R(15, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j19 & 100728832) != 0) {
                            if (pVar != null) {
                                observableField6 = pVar.K;
                            } else {
                                observableField6 = null;
                            }
                            z2 = z20;
                            R(16, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j19 & 100794368) != 0) {
                                if (pVar != null) {
                                    observableField5 = pVar.x;
                                } else {
                                    observableField5 = null;
                                }
                                R(17, observableField5);
                                if (observableField5 != null) {
                                    f5 = (Float) observableField5.e();
                                } else {
                                    f5 = null;
                                }
                                fD3 = androidx.databinding.z.D(f5);
                            } else {
                                fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j19 & j6) != 0) {
                                if (pVar != null) {
                                    observableField4 = pVar.U;
                                } else {
                                    observableField4 = null;
                                }
                                f3 = fD3;
                                R(18, observableField4);
                                if (observableField4 != null) {
                                }
                                j20 = j19 & 101187584;
                                aVar = aVar3;
                                if (j20 != 0) {
                                    if (pVar != null) {
                                        observableBoolean2 = pVar.G;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(19, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z22 = observableBoolean2.b;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j20 != 0) {
                                        if (z22) {
                                            j26 = 68719476736L;
                                        } else {
                                            j26 = 34359738368L;
                                        }
                                        j19 |= j26;
                                    }
                                    Resources resources18 = this.G.getResources();
                                    if (z22) {
                                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                    } else {
                                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                    }
                                    dimension = resources18.getDimension(i12);
                                    z4 = z22;
                                } else {
                                    z4 = false;
                                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                j21 = j19;
                                if ((j21 & j4) != 0) {
                                    j22 = j21;
                                    if (pVar != null) {
                                        observableField3 = pVar.R;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(21, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    j23 = j22 & 104857728;
                                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1117 = aVar4;
                                    if (j23 != 0) {
                                        if (pVar != null) {
                                            observableBoolean = pVar.s;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(22, observableBoolean);
                                        if (observableBoolean != null) {
                                            z21 = observableBoolean.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if (j23 != 0) {
                                            if (z21) {
                                                j25 = 4398046511104L;
                                            } else {
                                                j25 = 2199023255552L;
                                            }
                                            j22 |= j25;
                                        }
                                        long j31112 = j22;
                                        z11 = z21;
                                        j24 = j31112;
                                    } else {
                                        j24 = j22;
                                        z11 = false;
                                    }
                                    j7 = j24;
                                    if ((j24 & j3) == 0) {
                                        drawable3 = null;
                                    } else {
                                        if (pVar != null) {
                                            observableField2 = pVar.L;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            drawable3 = (Drawable) observableField2.e();
                                        } else {
                                            drawable3 = null;
                                        }
                                    }
                                    if ((j7 & 117440512) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.Q;
                                        } else {
                                            observableField = null;
                                        }
                                        drawable4 = drawable3;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.dls.componentkit.coupons.ui.b bVar1114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                            float f11110 = dimension2;
                                            bVar = bVar1114;
                                            f2 = f11110;
                                            drawable = drawable4;
                                        }
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar1117;
                                    } else {
                                        drawable4 = drawable3;
                                    }
                                    drawable = drawable4;
                                    f2 = dimension2;
                                    bVar = null;
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar1117;
                                } else {
                                    j22 = j21;
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1118 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j31113 = j22;
                                    z11 = z21;
                                    j24 = j31113;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar1115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11111 = dimension2;
                                        bVar = bVar1115;
                                        f2 = f11111;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar1118;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar1118;
                            } else {
                                f3 = fD3;
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources19 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources19.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1119 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j31114 = j22;
                                    z11 = z21;
                                    j24 = j31114;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar1116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11112 = dimension2;
                                        bVar = bVar1116;
                                        f2 = f11112;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar1119;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar1119;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11110 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j31115 = j22;
                                z11 = z21;
                                j24 = j31115;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar1117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11113 = dimension2;
                                    bVar = bVar1117;
                                    f2 = f11113;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11110;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11110;
                        } else {
                            z2 = z20;
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources110 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources110.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j31116 = j22;
                                    z11 = z21;
                                    j24 = j31116;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar1118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11114 = dimension2;
                                        bVar = bVar1118;
                                        f2 = f11114;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11111;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11112 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j31117 = j22;
                                z11 = z21;
                                j24 = j31117;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar1119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11115 = dimension2;
                                    bVar = bVar1119;
                                    f2 = f11115;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11112;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11112;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources111 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources111.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11113 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j31118 = j22;
                                z11 = z21;
                                j24 = j31118;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11116 = dimension2;
                                    bVar = bVar11110;
                                    f2 = f11116;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11113;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11113;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11114 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j31119 = j22;
                            z11 = z21;
                            j24 = j31119;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f11117 = dimension2;
                                bVar = bVar11111;
                                f2 = f11117;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11114;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar11114;
                    } else {
                        str = str2;
                    }
                    if ((j19 & 100728832) != 0) {
                        if (pVar != null) {
                            observableField6 = pVar.K;
                        } else {
                            observableField6 = null;
                        }
                        z2 = z20;
                        R(16, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources112 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources112.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11115 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j311110 = j22;
                                    z11 = z21;
                                    j24 = j311110;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar11112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11118 = dimension2;
                                        bVar = bVar11112;
                                        f2 = f11118;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11115;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11115;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11116 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311111 = j22;
                                z11 = z21;
                                j24 = j311111;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11119 = dimension2;
                                    bVar = bVar11113;
                                    f2 = f11119;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11116;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11116;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources113 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources113.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11117 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311112 = j22;
                                z11 = z21;
                                j24 = j311112;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111110 = dimension2;
                                    bVar = bVar11114;
                                    f2 = f111110;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11117;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11117;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11118 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311113 = j22;
                            z11 = z21;
                            j24 = j311113;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111 = dimension2;
                                bVar = bVar11115;
                                f2 = f111111;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11118;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar11118;
                    } else {
                        z2 = z20;
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources114 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources114.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11119 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311114 = j22;
                                z11 = z21;
                                j24 = j311114;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111112 = dimension2;
                                    bVar = bVar11116;
                                    f2 = f111112;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11119;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11119;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111110 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311115 = j22;
                            z11 = z21;
                            j24 = j311115;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111113 = dimension2;
                                bVar = bVar11117;
                                f2 = f111113;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111110;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111110;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources115 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources115.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311116 = j22;
                            z11 = z21;
                            j24 = j311116;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111114 = dimension2;
                                bVar = bVar11118;
                                f2 = f111114;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111112 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j311117 = j22;
                        z11 = z21;
                        j24 = j311117;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar11119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f111115 = dimension2;
                            bVar = bVar11119;
                            f2 = f111115;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111112;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar111112;
                } else {
                    f4 = fD2;
                }
                if ((j19 & 100671488) != 0) {
                    if (pVar != null) {
                        observableField8 = pVar.w;
                    } else {
                        observableField8 = null;
                    }
                    R(13, observableField8);
                    if (observableField8 != null) {
                        f6 = (Float) observableField8.e();
                    } else {
                        f6 = null;
                    }
                    fD = androidx.databinding.z.D(f6);
                } else {
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & 101728256) != 0) {
                    if (pVar != null) {
                        observableBoolean4 = pVar.t;
                        observableField7 = pVar.r;
                    } else {
                        observableField7 = null;
                        observableBoolean4 = null;
                    }
                    z6 = z19;
                    R(14, observableBoolean4);
                    R(20, observableField7);
                    if (observableBoolean4 != null) {
                        z7 = observableBoolean4.b;
                    } else {
                        z7 = false;
                    }
                    if (observableField7 != null) {
                        str2 = (String) observableField7.e();
                    } else {
                        str2 = null;
                    }
                } else {
                    fD = fD;
                    z6 = z19;
                    str2 = null;
                    z7 = false;
                }
                if ((j19 & 100696064) != 0) {
                    if (pVar != null) {
                        observableBoolean3 = pVar.I;
                    } else {
                        observableBoolean3 = null;
                    }
                    str = str2;
                    R(15, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j19 & 100728832) != 0) {
                        if (pVar != null) {
                            observableField6 = pVar.K;
                        } else {
                            observableField6 = null;
                        }
                        z2 = z20;
                        R(16, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources116 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources116.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111113 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j311118 = j22;
                                    z11 = z21;
                                    j24 = j311118;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f111116 = dimension2;
                                        bVar = bVar111110;
                                        f2 = f111116;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar111113;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111113;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111114 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311119 = j22;
                                z11 = z21;
                                j24 = j311119;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111117 = dimension2;
                                    bVar = bVar111111;
                                    f2 = f111117;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111114;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111114;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources117 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources117.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111115 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111110 = j22;
                                z11 = z21;
                                j24 = j3111110;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111118 = dimension2;
                                    bVar = bVar111112;
                                    f2 = f111118;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111115;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111115;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111116 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111 = j22;
                            z11 = z21;
                            j24 = j3111111;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111119 = dimension2;
                                bVar = bVar111113;
                                f2 = f111119;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111116;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111116;
                    } else {
                        z2 = z20;
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources118 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources118.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111117 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111112 = j22;
                                z11 = z21;
                                j24 = j3111112;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1111110 = dimension2;
                                    bVar = bVar111114;
                                    f2 = f1111110;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111117;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111117;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111118 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111113 = j22;
                            z11 = z21;
                            j24 = j3111113;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111 = dimension2;
                                bVar = bVar111115;
                                f2 = f1111111;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111118;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111118;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources119 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources119.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111119 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111114 = j22;
                            z11 = z21;
                            j24 = j3111114;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111112 = dimension2;
                                bVar = bVar111116;
                                f2 = f1111112;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111119;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111119;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111110 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j3111115 = j22;
                        z11 = z21;
                        j24 = j3111115;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111113 = dimension2;
                            bVar = bVar111117;
                            f2 = f1111113;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111110;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111110;
                } else {
                    str = str2;
                }
                if ((j19 & 100728832) != 0) {
                    if (pVar != null) {
                        observableField6 = pVar.K;
                    } else {
                        observableField6 = null;
                    }
                    z2 = z20;
                    R(16, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources1110 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources1110.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111116 = j22;
                                z11 = z21;
                                j24 = j3111116;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1111114 = dimension2;
                                    bVar = bVar111118;
                                    f2 = f1111114;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar1111111;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111112 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111117 = j22;
                            z11 = z21;
                            j24 = j3111117;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111115 = dimension2;
                                bVar = bVar111119;
                                f2 = f1111115;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111112;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111112;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources1111 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources1111.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111113 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111118 = j22;
                            z11 = z21;
                            j24 = j3111118;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111116 = dimension2;
                                bVar = bVar1111110;
                                f2 = f1111116;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111113;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111113;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111114 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j3111119 = j22;
                        z11 = z21;
                        j24 = j3111119;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111117 = dimension2;
                            bVar = bVar1111111;
                            f2 = f1111117;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111114;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111114;
                } else {
                    z2 = z20;
                }
                if ((j19 & 100794368) != 0) {
                    if (pVar != null) {
                        observableField5 = pVar.x;
                    } else {
                        observableField5 = null;
                    }
                    R(17, observableField5);
                    if (observableField5 != null) {
                        f5 = (Float) observableField5.e();
                    } else {
                        f5 = null;
                    }
                    fD3 = androidx.databinding.z.D(f5);
                } else {
                    fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & j6) != 0) {
                    if (pVar != null) {
                        observableField4 = pVar.U;
                    } else {
                        observableField4 = null;
                    }
                    f3 = fD3;
                    R(18, observableField4);
                    if (observableField4 != null) {
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources1112 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources1112.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111115 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j31111110 = j22;
                            z11 = z21;
                            j24 = j31111110;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111118 = dimension2;
                                bVar = bVar1111112;
                                f2 = f1111118;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111115;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111115;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111116 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111111 = j22;
                        z11 = z21;
                        j24 = j31111111;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111119 = dimension2;
                            bVar = bVar1111113;
                            f2 = f1111119;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111116;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111116;
                } else {
                    f3 = fD3;
                }
                j20 = j19 & 101187584;
                aVar = aVar3;
                if (j20 != 0) {
                    if (pVar != null) {
                        observableBoolean2 = pVar.G;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(19, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z22 = observableBoolean2.b;
                    } else {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j26 = 68719476736L;
                        } else {
                            j26 = 34359738368L;
                        }
                        j19 |= j26;
                    }
                    Resources resources1113 = this.G.getResources();
                    if (z22) {
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension = resources1113.getDimension(i12);
                    z4 = z22;
                } else {
                    z4 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j21 = j19;
                if ((j21 & j4) != 0) {
                    j22 = j21;
                    if (pVar != null) {
                        observableField3 = pVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(21, observableField3);
                    if (observableField3 != null) {
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111117 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111112 = j22;
                        z11 = z21;
                        j24 = j31111112;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f11111110 = dimension2;
                            bVar = bVar1111114;
                            f2 = f11111110;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111117;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111117;
                } else {
                    j22 = j21;
                }
                j23 = j22 & 104857728;
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111118 = aVar4;
                if (j23 != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(22, observableBoolean);
                    if (observableBoolean != null) {
                        z21 = observableBoolean.b;
                    } else {
                        z21 = false;
                    }
                    if (j23 != 0) {
                        if (z21) {
                            j25 = 4398046511104L;
                        } else {
                            j25 = 2199023255552L;
                        }
                        j22 |= j25;
                    }
                    long j31111113 = j22;
                    z11 = z21;
                    j24 = j31111113;
                } else {
                    j24 = j22;
                    z11 = false;
                }
                j7 = j24;
                if ((j24 & j3) == 0) {
                    drawable3 = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.L;
                    } else {
                        observableField2 = null;
                    }
                    R(23, observableField2);
                    if (observableField2 != null) {
                        drawable3 = (Drawable) observableField2.e();
                    } else {
                        drawable3 = null;
                    }
                }
                if ((j7 & 117440512) != 0) {
                    if (pVar != null) {
                        observableField = pVar.Q;
                    } else {
                        observableField = null;
                    }
                    drawable4 = drawable3;
                    R(24, observableField);
                    if (observableField != null) {
                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                        float f11111111 = dimension2;
                        bVar = bVar1111115;
                        f2 = f11111111;
                        drawable = drawable4;
                    }
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111118;
                } else {
                    drawable4 = drawable3;
                }
                drawable = drawable4;
                f2 = dimension2;
                bVar = null;
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar1111118;
            } else {
                j4 = 102760448;
            }
            j16 = j2 & 100663428;
            j5 = 101187584;
            if (j16 != 0) {
                if (pVar != null) {
                    observableBoolean11 = pVar.y;
                } else {
                    observableBoolean11 = null;
                }
                R(2, observableBoolean11);
                if (observableBoolean11 != null) {
                    z9 = observableBoolean11.b;
                } else {
                    z9 = false;
                }
                if (j16 != 0) {
                    if (z9) {
                        j29 = 281476050452480L;
                    } else {
                        j29 = 140738025226240L;
                    }
                    j2 |= j29;
                }
            } else {
                z9 = false;
            }
            j17 = j2 & 100663432;
            if (j17 != 0) {
                if (pVar != null) {
                    observableBoolean10 = pVar.z;
                } else {
                    observableBoolean10 = null;
                }
                j6 = 100925440;
                R(3, observableBoolean10);
                if (observableBoolean10 != null) {
                    z10 = observableBoolean10.b;
                } else {
                    z10 = false;
                }
                if (j17 != 0) {
                    if (z10) {
                        j28 = 275146342400L;
                    } else {
                        j28 = 137573171200L;
                    }
                    j2 |= j28;
                }
            } else {
                j6 = 100925440;
                z10 = false;
            }
            if ((j2 & 100663312) == 0) {
                eVar = null;
            } else {
                if (pVar != null) {
                    observableField11 = pVar.P;
                } else {
                    observableField11 = null;
                }
                R(4, observableField11);
                if (observableField11 != null) {
                    eVar = (in.swiggy.android.dls.imageloading.e) observableField11.e();
                } else {
                    eVar = null;
                }
            }
            j18 = j2 & 100663328;
            if (j18 != 0) {
                if (pVar != null) {
                    observableBoolean9 = pVar.B;
                } else {
                    observableBoolean9 = null;
                }
                R(5, observableBoolean9);
                if (observableBoolean9 != null) {
                    z23 = observableBoolean9.b;
                } else {
                    z23 = false;
                }
                if (j18 != 0) {
                    if (z23) {
                        j27 = FileUtils.ONE_PB;
                    } else {
                        j27 = 562949953421312L;
                    }
                    j2 |= j27;
                }
                frameLayout2 = this.E;
                if (z23) {
                    resources = frameLayout2.getResources();
                    i13 = in.swiggy.android.commonapp.f.dimen_1_5dp;
                } else {
                    resources = frameLayout2.getResources();
                    i13 = in.swiggy.android.commonapp.f.dimen_0dp;
                }
                dimension2 = resources.getDimension(i13);
            } else {
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 100663360) == 0) {
                z = false;
            } else {
                if (pVar != null) {
                    observableBoolean8 = pVar.D;
                } else {
                    observableBoolean8 = null;
                }
                R(6, observableBoolean8);
                if (observableBoolean8 != null) {
                    z = observableBoolean8.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 100663552) == 0) {
                drawable2 = null;
            } else {
                if (pVar != null) {
                    observableField10 = pVar.O;
                } else {
                    observableField10 = null;
                }
                R(8, observableField10);
                if (observableField10 != null) {
                    drawable2 = (Drawable) observableField10.e();
                } else {
                    drawable2 = null;
                }
            }
            if ((j2 & 100663808) != 0) {
                if (pVar != null) {
                    observableBoolean7 = pVar.A;
                } else {
                    observableBoolean7 = null;
                }
                j19 = j2;
                R(9, observableBoolean7);
                if (observableBoolean7 != null) {
                }
                if ((j19 & 100664320) == 0) {
                    z19 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean6 = pVar.F;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(10, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z19 = observableBoolean6.b;
                    } else {
                        z19 = false;
                    }
                }
                if ((j19 & 100665344) != 0) {
                    if (pVar != null) {
                        observableField9 = pVar.v;
                    } else {
                        observableField9 = null;
                    }
                    R(11, observableField9);
                    if (observableField9 != null) {
                        f7 = (Float) observableField9.e();
                    } else {
                        f7 = null;
                    }
                    fD2 = androidx.databinding.z.D(f7);
                } else {
                    fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & 100667392) != 0) {
                    if (pVar != null) {
                        observableBoolean5 = pVar.C;
                    } else {
                        observableBoolean5 = null;
                    }
                    f4 = fD2;
                    R(12, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j19 & 100671488) != 0) {
                        if (pVar != null) {
                            observableField8 = pVar.w;
                        } else {
                            observableField8 = null;
                        }
                        R(13, observableField8);
                        if (observableField8 != null) {
                            f6 = (Float) observableField8.e();
                        } else {
                            f6 = null;
                        }
                        fD = androidx.databinding.z.D(f6);
                    } else {
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & 101728256) != 0) {
                        if (pVar != null) {
                            observableBoolean4 = pVar.t;
                            observableField7 = pVar.r;
                        } else {
                            observableField7 = null;
                            observableBoolean4 = null;
                        }
                        z6 = z19;
                        R(14, observableBoolean4);
                        R(20, observableField7);
                        if (observableBoolean4 != null) {
                            z7 = observableBoolean4.b;
                        } else {
                            z7 = false;
                        }
                        if (observableField7 != null) {
                            str2 = (String) observableField7.e();
                        } else {
                            str2 = null;
                        }
                    } else {
                        fD = fD;
                        z6 = z19;
                        str2 = null;
                        z7 = false;
                    }
                    if ((j19 & 100696064) != 0) {
                        if (pVar != null) {
                            observableBoolean3 = pVar.I;
                        } else {
                            observableBoolean3 = null;
                        }
                        str = str2;
                        R(15, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j19 & 100728832) != 0) {
                            if (pVar != null) {
                                observableField6 = pVar.K;
                            } else {
                                observableField6 = null;
                            }
                            z2 = z20;
                            R(16, observableField6);
                            if (observableField6 != null) {
                            }
                            if ((j19 & 100794368) != 0) {
                                if (pVar != null) {
                                    observableField5 = pVar.x;
                                } else {
                                    observableField5 = null;
                                }
                                R(17, observableField5);
                                if (observableField5 != null) {
                                    f5 = (Float) observableField5.e();
                                } else {
                                    f5 = null;
                                }
                                fD3 = androidx.databinding.z.D(f5);
                            } else {
                                fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j19 & j6) != 0) {
                                if (pVar != null) {
                                    observableField4 = pVar.U;
                                } else {
                                    observableField4 = null;
                                }
                                f3 = fD3;
                                R(18, observableField4);
                                if (observableField4 != null) {
                                }
                                j20 = j19 & 101187584;
                                aVar = aVar3;
                                if (j20 != 0) {
                                    if (pVar != null) {
                                        observableBoolean2 = pVar.G;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(19, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z22 = observableBoolean2.b;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j20 != 0) {
                                        if (z22) {
                                            j26 = 68719476736L;
                                        } else {
                                            j26 = 34359738368L;
                                        }
                                        j19 |= j26;
                                    }
                                    Resources resources1114 = this.G.getResources();
                                    if (z22) {
                                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                    } else {
                                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                    }
                                    dimension = resources1114.getDimension(i12);
                                    z4 = z22;
                                } else {
                                    z4 = false;
                                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                j21 = j19;
                                if ((j21 & j4) != 0) {
                                    j22 = j21;
                                    if (pVar != null) {
                                        observableField3 = pVar.R;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(21, observableField3);
                                    if (observableField3 != null) {
                                    }
                                    j23 = j22 & 104857728;
                                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111119 = aVar4;
                                    if (j23 != 0) {
                                        if (pVar != null) {
                                            observableBoolean = pVar.s;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(22, observableBoolean);
                                        if (observableBoolean != null) {
                                            z21 = observableBoolean.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if (j23 != 0) {
                                            if (z21) {
                                                j25 = 4398046511104L;
                                            } else {
                                                j25 = 2199023255552L;
                                            }
                                            j22 |= j25;
                                        }
                                        long j31111114 = j22;
                                        z11 = z21;
                                        j24 = j31111114;
                                    } else {
                                        j24 = j22;
                                        z11 = false;
                                    }
                                    j7 = j24;
                                    if ((j24 & j3) == 0) {
                                        drawable3 = null;
                                    } else {
                                        if (pVar != null) {
                                            observableField2 = pVar.L;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            drawable3 = (Drawable) observableField2.e();
                                        } else {
                                            drawable3 = null;
                                        }
                                    }
                                    if ((j7 & 117440512) != 0) {
                                        if (pVar != null) {
                                            observableField = pVar.Q;
                                        } else {
                                            observableField = null;
                                        }
                                        drawable4 = drawable3;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                            float f11111112 = dimension2;
                                            bVar = bVar1111116;
                                            f2 = f11111112;
                                            drawable = drawable4;
                                        }
                                        themeType = themeTypeU;
                                        z3 = z24;
                                        aVar2 = aVar1111119;
                                    } else {
                                        drawable4 = drawable3;
                                    }
                                    drawable = drawable4;
                                    f2 = dimension2;
                                    bVar = null;
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar1111119;
                                } else {
                                    j22 = j21;
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111110 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j31111115 = j22;
                                    z11 = z21;
                                    j24 = j31111115;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11111113 = dimension2;
                                        bVar = bVar1111117;
                                        f2 = f11111113;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11111110;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111110;
                            } else {
                                f3 = fD3;
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources1115 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources1115.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j31111116 = j22;
                                    z11 = z21;
                                    j24 = j31111116;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11111114 = dimension2;
                                        bVar = bVar1111118;
                                        f2 = f11111114;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11111111;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111111;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111112 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j31111117 = j22;
                                z11 = z21;
                                j24 = j31111117;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar1111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11111115 = dimension2;
                                    bVar = bVar1111119;
                                    f2 = f11111115;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111112;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111112;
                        } else {
                            z2 = z20;
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources1116 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources1116.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111113 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j31111118 = j22;
                                    z11 = z21;
                                    j24 = j31111118;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar11111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11111116 = dimension2;
                                        bVar = bVar11111110;
                                        f2 = f11111116;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11111113;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111113;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111114 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j31111119 = j22;
                                z11 = z21;
                                j24 = j31111119;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11111117 = dimension2;
                                    bVar = bVar11111111;
                                    f2 = f11111117;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111114;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111114;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources1117 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources1117.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111115 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311111110 = j22;
                                z11 = z21;
                                j24 = j311111110;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11111118 = dimension2;
                                    bVar = bVar11111112;
                                    f2 = f11111118;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111115;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111115;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111116 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111111 = j22;
                            z11 = z21;
                            j24 = j311111111;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f11111119 = dimension2;
                                bVar = bVar11111113;
                                f2 = f11111119;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111116;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar11111116;
                    } else {
                        str = str2;
                    }
                    if ((j19 & 100728832) != 0) {
                        if (pVar != null) {
                            observableField6 = pVar.K;
                        } else {
                            observableField6 = null;
                        }
                        z2 = z20;
                        R(16, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources1118 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources1118.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111117 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j311111112 = j22;
                                    z11 = z21;
                                    j24 = j311111112;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar11111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f111111110 = dimension2;
                                        bVar = bVar11111114;
                                        f2 = f111111110;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11111117;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111117;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111118 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311111113 = j22;
                                z11 = z21;
                                j24 = j311111113;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111111111 = dimension2;
                                    bVar = bVar11111115;
                                    f2 = f111111111;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111118;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111118;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources1119 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources1119.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111119 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311111114 = j22;
                                z11 = z21;
                                j24 = j311111114;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111111112 = dimension2;
                                    bVar = bVar11111116;
                                    f2 = f111111112;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111119;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111119;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111110 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111115 = j22;
                            z11 = z21;
                            j24 = j311111115;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111113 = dimension2;
                                bVar = bVar11111117;
                                f2 = f111111113;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111110;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111110;
                    } else {
                        z2 = z20;
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources11110 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources11110.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311111116 = j22;
                                z11 = z21;
                                j24 = j311111116;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111111114 = dimension2;
                                    bVar = bVar11111118;
                                    f2 = f111111114;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111111111;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111111;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111112 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111117 = j22;
                            z11 = z21;
                            j24 = j311111117;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111115 = dimension2;
                                bVar = bVar11111119;
                                f2 = f111111115;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111112;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111112;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources11111 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources11111.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111113 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111118 = j22;
                            z11 = z21;
                            j24 = j311111118;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111116 = dimension2;
                                bVar = bVar111111110;
                                f2 = f111111116;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111113;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111113;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111114 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j311111119 = j22;
                        z11 = z21;
                        j24 = j311111119;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar111111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f111111117 = dimension2;
                            bVar = bVar111111111;
                            f2 = f111111117;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111114;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar111111114;
                } else {
                    f4 = fD2;
                }
                if ((j19 & 100671488) != 0) {
                    if (pVar != null) {
                        observableField8 = pVar.w;
                    } else {
                        observableField8 = null;
                    }
                    R(13, observableField8);
                    if (observableField8 != null) {
                        f6 = (Float) observableField8.e();
                    } else {
                        f6 = null;
                    }
                    fD = androidx.databinding.z.D(f6);
                } else {
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & 101728256) != 0) {
                    if (pVar != null) {
                        observableBoolean4 = pVar.t;
                        observableField7 = pVar.r;
                    } else {
                        observableField7 = null;
                        observableBoolean4 = null;
                    }
                    z6 = z19;
                    R(14, observableBoolean4);
                    R(20, observableField7);
                    if (observableBoolean4 != null) {
                        z7 = observableBoolean4.b;
                    } else {
                        z7 = false;
                    }
                    if (observableField7 != null) {
                        str2 = (String) observableField7.e();
                    } else {
                        str2 = null;
                    }
                } else {
                    fD = fD;
                    z6 = z19;
                    str2 = null;
                    z7 = false;
                }
                if ((j19 & 100696064) != 0) {
                    if (pVar != null) {
                        observableBoolean3 = pVar.I;
                    } else {
                        observableBoolean3 = null;
                    }
                    str = str2;
                    R(15, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j19 & 100728832) != 0) {
                        if (pVar != null) {
                            observableField6 = pVar.K;
                        } else {
                            observableField6 = null;
                        }
                        z2 = z20;
                        R(16, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources11112 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources11112.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111115 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j3111111110 = j22;
                                    z11 = z21;
                                    j24 = j3111111110;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar111111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f111111118 = dimension2;
                                        bVar = bVar111111112;
                                        f2 = f111111118;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar111111115;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111111115;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111116 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111111111 = j22;
                                z11 = z21;
                                j24 = j3111111111;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111111119 = dimension2;
                                    bVar = bVar111111113;
                                    f2 = f111111119;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111111116;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111116;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources11113 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources11113.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111117 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111111112 = j22;
                                z11 = z21;
                                j24 = j3111111112;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1111111110 = dimension2;
                                    bVar = bVar111111114;
                                    f2 = f1111111110;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111111117;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111117;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111118 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111113 = j22;
                            z11 = z21;
                            j24 = j3111111113;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111111 = dimension2;
                                bVar = bVar111111115;
                                f2 = f1111111111;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111118;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111118;
                    } else {
                        z2 = z20;
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources11114 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources11114.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111119 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111111114 = j22;
                                z11 = z21;
                                j24 = j3111111114;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1111111112 = dimension2;
                                    bVar = bVar111111116;
                                    f2 = f1111111112;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111111119;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111119;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111110 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111115 = j22;
                            z11 = z21;
                            j24 = j3111111115;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111113 = dimension2;
                                bVar = bVar111111117;
                                f2 = f1111111113;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111110;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111110;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources11115 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources11115.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111116 = j22;
                            z11 = z21;
                            j24 = j3111111116;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111114 = dimension2;
                                bVar = bVar111111118;
                                f2 = f1111111114;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111111;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111112 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j3111111117 = j22;
                        z11 = z21;
                        j24 = j3111111117;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar111111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111111115 = dimension2;
                            bVar = bVar111111119;
                            f2 = f1111111115;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111112;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111112;
                } else {
                    str = str2;
                }
                if ((j19 & 100728832) != 0) {
                    if (pVar != null) {
                        observableField6 = pVar.K;
                    } else {
                        observableField6 = null;
                    }
                    z2 = z20;
                    R(16, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources11116 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources11116.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111113 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111111118 = j22;
                                z11 = z21;
                                j24 = j3111111118;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar1111111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1111111116 = dimension2;
                                    bVar = bVar1111111110;
                                    f2 = f1111111116;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar1111111113;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111113;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111114 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111119 = j22;
                            z11 = z21;
                            j24 = j3111111119;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111117 = dimension2;
                                bVar = bVar1111111111;
                                f2 = f1111111117;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111114;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111114;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources11117 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources11117.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111115 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j31111111110 = j22;
                            z11 = z21;
                            j24 = j31111111110;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1111111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111118 = dimension2;
                                bVar = bVar1111111112;
                                f2 = f1111111118;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111115;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111115;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111116 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111111111 = j22;
                        z11 = z21;
                        j24 = j31111111111;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111111119 = dimension2;
                            bVar = bVar1111111113;
                            f2 = f1111111119;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111116;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111116;
                } else {
                    z2 = z20;
                }
                if ((j19 & 100794368) != 0) {
                    if (pVar != null) {
                        observableField5 = pVar.x;
                    } else {
                        observableField5 = null;
                    }
                    R(17, observableField5);
                    if (observableField5 != null) {
                        f5 = (Float) observableField5.e();
                    } else {
                        f5 = null;
                    }
                    fD3 = androidx.databinding.z.D(f5);
                } else {
                    fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & j6) != 0) {
                    if (pVar != null) {
                        observableField4 = pVar.U;
                    } else {
                        observableField4 = null;
                    }
                    f3 = fD3;
                    R(18, observableField4);
                    if (observableField4 != null) {
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources11118 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources11118.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111117 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j31111111112 = j22;
                            z11 = z21;
                            j24 = j31111111112;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1111111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f11111111110 = dimension2;
                                bVar = bVar1111111114;
                                f2 = f11111111110;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111117;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111117;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111118 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111111113 = j22;
                        z11 = z21;
                        j24 = j31111111113;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f11111111111 = dimension2;
                            bVar = bVar1111111115;
                            f2 = f11111111111;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111118;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111118;
                } else {
                    f3 = fD3;
                }
                j20 = j19 & 101187584;
                aVar = aVar3;
                if (j20 != 0) {
                    if (pVar != null) {
                        observableBoolean2 = pVar.G;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(19, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z22 = observableBoolean2.b;
                    } else {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j26 = 68719476736L;
                        } else {
                            j26 = 34359738368L;
                        }
                        j19 |= j26;
                    }
                    Resources resources11119 = this.G.getResources();
                    if (z22) {
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension = resources11119.getDimension(i12);
                    z4 = z22;
                } else {
                    z4 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j21 = j19;
                if ((j21 & j4) != 0) {
                    j22 = j21;
                    if (pVar != null) {
                        observableField3 = pVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(21, observableField3);
                    if (observableField3 != null) {
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111119 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111111114 = j22;
                        z11 = z21;
                        j24 = j31111111114;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f11111111112 = dimension2;
                            bVar = bVar1111111116;
                            f2 = f11111111112;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111119;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111119;
                } else {
                    j22 = j21;
                }
                j23 = j22 & 104857728;
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111110 = aVar4;
                if (j23 != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(22, observableBoolean);
                    if (observableBoolean != null) {
                        z21 = observableBoolean.b;
                    } else {
                        z21 = false;
                    }
                    if (j23 != 0) {
                        if (z21) {
                            j25 = 4398046511104L;
                        } else {
                            j25 = 2199023255552L;
                        }
                        j22 |= j25;
                    }
                    long j31111111115 = j22;
                    z11 = z21;
                    j24 = j31111111115;
                } else {
                    j24 = j22;
                    z11 = false;
                }
                j7 = j24;
                if ((j24 & j3) == 0) {
                    drawable3 = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.L;
                    } else {
                        observableField2 = null;
                    }
                    R(23, observableField2);
                    if (observableField2 != null) {
                        drawable3 = (Drawable) observableField2.e();
                    } else {
                        drawable3 = null;
                    }
                }
                if ((j7 & 117440512) != 0) {
                    if (pVar != null) {
                        observableField = pVar.Q;
                    } else {
                        observableField = null;
                    }
                    drawable4 = drawable3;
                    R(24, observableField);
                    if (observableField != null) {
                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                        float f11111111113 = dimension2;
                        bVar = bVar1111111117;
                        f2 = f11111111113;
                        drawable = drawable4;
                    }
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar11111111110;
                } else {
                    drawable4 = drawable3;
                }
                drawable = drawable4;
                f2 = dimension2;
                bVar = null;
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar11111111110;
            } else {
                j19 = j2;
            }
            if ((j19 & 100664320) == 0) {
                z19 = false;
            } else {
                if (pVar != null) {
                    observableBoolean6 = pVar.F;
                } else {
                    observableBoolean6 = null;
                }
                R(10, observableBoolean6);
                if (observableBoolean6 != null) {
                    z19 = observableBoolean6.b;
                } else {
                    z19 = false;
                }
            }
            if ((j19 & 100665344) != 0) {
                if (pVar != null) {
                    observableField9 = pVar.v;
                } else {
                    observableField9 = null;
                }
                R(11, observableField9);
                if (observableField9 != null) {
                    f7 = (Float) observableField9.e();
                } else {
                    f7 = null;
                }
                fD2 = androidx.databinding.z.D(f7);
            } else {
                fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j19 & 100667392) != 0) {
                if (pVar != null) {
                    observableBoolean5 = pVar.C;
                } else {
                    observableBoolean5 = null;
                }
                f4 = fD2;
                R(12, observableBoolean5);
                if (observableBoolean5 != null) {
                }
                if ((j19 & 100671488) != 0) {
                    if (pVar != null) {
                        observableField8 = pVar.w;
                    } else {
                        observableField8 = null;
                    }
                    R(13, observableField8);
                    if (observableField8 != null) {
                        f6 = (Float) observableField8.e();
                    } else {
                        f6 = null;
                    }
                    fD = androidx.databinding.z.D(f6);
                } else {
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & 101728256) != 0) {
                    if (pVar != null) {
                        observableBoolean4 = pVar.t;
                        observableField7 = pVar.r;
                    } else {
                        observableField7 = null;
                        observableBoolean4 = null;
                    }
                    z6 = z19;
                    R(14, observableBoolean4);
                    R(20, observableField7);
                    if (observableBoolean4 != null) {
                        z7 = observableBoolean4.b;
                    } else {
                        z7 = false;
                    }
                    if (observableField7 != null) {
                        str2 = (String) observableField7.e();
                    } else {
                        str2 = null;
                    }
                } else {
                    fD = fD;
                    z6 = z19;
                    str2 = null;
                    z7 = false;
                }
                if ((j19 & 100696064) != 0) {
                    if (pVar != null) {
                        observableBoolean3 = pVar.I;
                    } else {
                        observableBoolean3 = null;
                    }
                    str = str2;
                    R(15, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j19 & 100728832) != 0) {
                        if (pVar != null) {
                            observableField6 = pVar.K;
                        } else {
                            observableField6 = null;
                        }
                        z2 = z20;
                        R(16, observableField6);
                        if (observableField6 != null) {
                        }
                        if ((j19 & 100794368) != 0) {
                            if (pVar != null) {
                                observableField5 = pVar.x;
                            } else {
                                observableField5 = null;
                            }
                            R(17, observableField5);
                            if (observableField5 != null) {
                                f5 = (Float) observableField5.e();
                            } else {
                                f5 = null;
                            }
                            fD3 = androidx.databinding.z.D(f5);
                        } else {
                            fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j19 & j6) != 0) {
                            if (pVar != null) {
                                observableField4 = pVar.U;
                            } else {
                                observableField4 = null;
                            }
                            f3 = fD3;
                            R(18, observableField4);
                            if (observableField4 != null) {
                            }
                            j20 = j19 & 101187584;
                            aVar = aVar3;
                            if (j20 != 0) {
                                if (pVar != null) {
                                    observableBoolean2 = pVar.G;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(19, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z22 = observableBoolean2.b;
                                } else {
                                    z22 = false;
                                }
                                if (j20 != 0) {
                                    if (z22) {
                                        j26 = 68719476736L;
                                    } else {
                                        j26 = 34359738368L;
                                    }
                                    j19 |= j26;
                                }
                                Resources resources111110 = this.G.getResources();
                                if (z22) {
                                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                                } else {
                                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension = resources111110.getDimension(i12);
                                z4 = z22;
                            } else {
                                z4 = false;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            j21 = j19;
                            if ((j21 & j4) != 0) {
                                j22 = j21;
                                if (pVar != null) {
                                    observableField3 = pVar.R;
                                } else {
                                    observableField3 = null;
                                }
                                R(21, observableField3);
                                if (observableField3 != null) {
                                }
                                j23 = j22 & 104857728;
                                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111111 = aVar4;
                                if (j23 != 0) {
                                    if (pVar != null) {
                                        observableBoolean = pVar.s;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(22, observableBoolean);
                                    if (observableBoolean != null) {
                                        z21 = observableBoolean.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if (j23 != 0) {
                                        if (z21) {
                                            j25 = 4398046511104L;
                                        } else {
                                            j25 = 2199023255552L;
                                        }
                                        j22 |= j25;
                                    }
                                    long j31111111116 = j22;
                                    z11 = z21;
                                    j24 = j31111111116;
                                } else {
                                    j24 = j22;
                                    z11 = false;
                                }
                                j7 = j24;
                                if ((j24 & j3) == 0) {
                                    drawable3 = null;
                                } else {
                                    if (pVar != null) {
                                        observableField2 = pVar.L;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        drawable3 = (Drawable) observableField2.e();
                                    } else {
                                        drawable3 = null;
                                    }
                                }
                                if ((j7 & 117440512) != 0) {
                                    if (pVar != null) {
                                        observableField = pVar.Q;
                                    } else {
                                        observableField = null;
                                    }
                                    drawable4 = drawable3;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                        float f11111111114 = dimension2;
                                        bVar = bVar1111111118;
                                        f2 = f11111111114;
                                        drawable = drawable4;
                                    }
                                    themeType = themeTypeU;
                                    z3 = z24;
                                    aVar2 = aVar11111111111;
                                } else {
                                    drawable4 = drawable3;
                                }
                                drawable = drawable4;
                                f2 = dimension2;
                                bVar = null;
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111111111;
                            } else {
                                j22 = j21;
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111112 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j31111111117 = j22;
                                z11 = z21;
                                j24 = j31111111117;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar1111111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11111111115 = dimension2;
                                    bVar = bVar1111111119;
                                    f2 = f11111111115;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111111112;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111111112;
                        } else {
                            f3 = fD3;
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources111111 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources111111.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111113 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j31111111118 = j22;
                                z11 = z21;
                                j24 = j31111111118;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11111111116 = dimension2;
                                    bVar = bVar11111111110;
                                    f2 = f11111111116;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111111113;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111111113;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111114 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j31111111119 = j22;
                            z11 = z21;
                            j24 = j31111111119;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f11111111117 = dimension2;
                                bVar = bVar11111111111;
                                f2 = f11111111117;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111111114;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar11111111114;
                    } else {
                        z2 = z20;
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources111112 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources111112.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111115 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311111111110 = j22;
                                z11 = z21;
                                j24 = j311111111110;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f11111111118 = dimension2;
                                    bVar = bVar11111111112;
                                    f2 = f11111111118;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111111115;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111111115;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111116 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111111111 = j22;
                            z11 = z21;
                            j24 = j311111111111;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f11111111119 = dimension2;
                                bVar = bVar11111111113;
                                f2 = f11111111119;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111111116;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar11111111116;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources111113 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources111113.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111117 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111111112 = j22;
                            z11 = z21;
                            j24 = j311111111112;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111111110 = dimension2;
                                bVar = bVar11111111114;
                                f2 = f111111111110;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111111117;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar11111111117;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111118 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j311111111113 = j22;
                        z11 = z21;
                        j24 = j311111111113;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar11111111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f111111111111 = dimension2;
                            bVar = bVar11111111115;
                            f2 = f111111111111;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar11111111118;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar11111111118;
                } else {
                    str = str2;
                }
                if ((j19 & 100728832) != 0) {
                    if (pVar != null) {
                        observableField6 = pVar.K;
                    } else {
                        observableField6 = null;
                    }
                    z2 = z20;
                    R(16, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources111114 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources111114.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111119 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j311111111114 = j22;
                                z11 = z21;
                                j24 = j311111111114;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar11111111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f111111111112 = dimension2;
                                    bVar = bVar11111111116;
                                    f2 = f111111111112;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar11111111119;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar11111111119;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111110 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111111115 = j22;
                            z11 = z21;
                            j24 = j311111111115;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111111113 = dimension2;
                                bVar = bVar11111111117;
                                f2 = f111111111113;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111111110;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111110;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources111115 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources111115.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111111 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111111116 = j22;
                            z11 = z21;
                            j24 = j311111111116;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar11111111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111111114 = dimension2;
                                bVar = bVar11111111118;
                                f2 = f111111111114;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111111111;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111111;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111112 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j311111111117 = j22;
                        z11 = z21;
                        j24 = j311111111117;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar11111111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f111111111115 = dimension2;
                            bVar = bVar11111111119;
                            f2 = f111111111115;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111112;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar111111111112;
                } else {
                    z2 = z20;
                }
                if ((j19 & 100794368) != 0) {
                    if (pVar != null) {
                        observableField5 = pVar.x;
                    } else {
                        observableField5 = null;
                    }
                    R(17, observableField5);
                    if (observableField5 != null) {
                        f5 = (Float) observableField5.e();
                    } else {
                        f5 = null;
                    }
                    fD3 = androidx.databinding.z.D(f5);
                } else {
                    fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & j6) != 0) {
                    if (pVar != null) {
                        observableField4 = pVar.U;
                    } else {
                        observableField4 = null;
                    }
                    f3 = fD3;
                    R(18, observableField4);
                    if (observableField4 != null) {
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources111116 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources111116.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111113 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j311111111118 = j22;
                            z11 = z21;
                            j24 = j311111111118;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f111111111116 = dimension2;
                                bVar = bVar111111111110;
                                f2 = f111111111116;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111111113;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111113;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111114 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j311111111119 = j22;
                        z11 = z21;
                        j24 = j311111111119;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar111111111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f111111111117 = dimension2;
                            bVar = bVar111111111111;
                            f2 = f111111111117;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111114;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar111111111114;
                } else {
                    f3 = fD3;
                }
                j20 = j19 & 101187584;
                aVar = aVar3;
                if (j20 != 0) {
                    if (pVar != null) {
                        observableBoolean2 = pVar.G;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(19, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z22 = observableBoolean2.b;
                    } else {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j26 = 68719476736L;
                        } else {
                            j26 = 34359738368L;
                        }
                        j19 |= j26;
                    }
                    Resources resources111117 = this.G.getResources();
                    if (z22) {
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension = resources111117.getDimension(i12);
                    z4 = z22;
                } else {
                    z4 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j21 = j19;
                if ((j21 & j4) != 0) {
                    j22 = j21;
                    if (pVar != null) {
                        observableField3 = pVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(21, observableField3);
                    if (observableField3 != null) {
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111115 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j3111111111110 = j22;
                        z11 = z21;
                        j24 = j3111111111110;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar111111111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f111111111118 = dimension2;
                            bVar = bVar111111111112;
                            f2 = f111111111118;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111115;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar111111111115;
                } else {
                    j22 = j21;
                }
                j23 = j22 & 104857728;
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111116 = aVar4;
                if (j23 != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(22, observableBoolean);
                    if (observableBoolean != null) {
                        z21 = observableBoolean.b;
                    } else {
                        z21 = false;
                    }
                    if (j23 != 0) {
                        if (z21) {
                            j25 = 4398046511104L;
                        } else {
                            j25 = 2199023255552L;
                        }
                        j22 |= j25;
                    }
                    long j3111111111111 = j22;
                    z11 = z21;
                    j24 = j3111111111111;
                } else {
                    j24 = j22;
                    z11 = false;
                }
                j7 = j24;
                if ((j24 & j3) == 0) {
                    drawable3 = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.L;
                    } else {
                        observableField2 = null;
                    }
                    R(23, observableField2);
                    if (observableField2 != null) {
                        drawable3 = (Drawable) observableField2.e();
                    } else {
                        drawable3 = null;
                    }
                }
                if ((j7 & 117440512) != 0) {
                    if (pVar != null) {
                        observableField = pVar.Q;
                    } else {
                        observableField = null;
                    }
                    drawable4 = drawable3;
                    R(24, observableField);
                    if (observableField != null) {
                        in.swiggy.dls.componentkit.coupons.ui.b bVar111111111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                        float f111111111119 = dimension2;
                        bVar = bVar111111111113;
                        f2 = f111111111119;
                        drawable = drawable4;
                    }
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar111111111116;
                } else {
                    drawable4 = drawable3;
                }
                drawable = drawable4;
                f2 = dimension2;
                bVar = null;
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar111111111116;
            } else {
                f4 = fD2;
            }
            if ((j19 & 100671488) != 0) {
                if (pVar != null) {
                    observableField8 = pVar.w;
                } else {
                    observableField8 = null;
                }
                R(13, observableField8);
                if (observableField8 != null) {
                    f6 = (Float) observableField8.e();
                } else {
                    f6 = null;
                }
                fD = androidx.databinding.z.D(f6);
            } else {
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j19 & 101728256) != 0) {
                if (pVar != null) {
                    observableBoolean4 = pVar.t;
                    observableField7 = pVar.r;
                } else {
                    observableField7 = null;
                    observableBoolean4 = null;
                }
                z6 = z19;
                R(14, observableBoolean4);
                R(20, observableField7);
                if (observableBoolean4 != null) {
                    z7 = observableBoolean4.b;
                } else {
                    z7 = false;
                }
                if (observableField7 != null) {
                    str2 = (String) observableField7.e();
                } else {
                    str2 = null;
                }
            } else {
                fD = fD;
                z6 = z19;
                str2 = null;
                z7 = false;
            }
            if ((j19 & 100696064) != 0) {
                if (pVar != null) {
                    observableBoolean3 = pVar.I;
                } else {
                    observableBoolean3 = null;
                }
                str = str2;
                R(15, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j19 & 100728832) != 0) {
                    if (pVar != null) {
                        observableField6 = pVar.K;
                    } else {
                        observableField6 = null;
                    }
                    z2 = z20;
                    R(16, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j19 & 100794368) != 0) {
                        if (pVar != null) {
                            observableField5 = pVar.x;
                        } else {
                            observableField5 = null;
                        }
                        R(17, observableField5);
                        if (observableField5 != null) {
                            f5 = (Float) observableField5.e();
                        } else {
                            f5 = null;
                        }
                        fD3 = androidx.databinding.z.D(f5);
                    } else {
                        fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j19 & j6) != 0) {
                        if (pVar != null) {
                            observableField4 = pVar.U;
                        } else {
                            observableField4 = null;
                        }
                        f3 = fD3;
                        R(18, observableField4);
                        if (observableField4 != null) {
                        }
                        j20 = j19 & 101187584;
                        aVar = aVar3;
                        if (j20 != 0) {
                            if (pVar != null) {
                                observableBoolean2 = pVar.G;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(19, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z22 = observableBoolean2.b;
                            } else {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j26 = 68719476736L;
                                } else {
                                    j26 = 34359738368L;
                                }
                                j19 |= j26;
                            }
                            Resources resources111118 = this.G.getResources();
                            if (z22) {
                                i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                            } else {
                                i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension = resources111118.getDimension(i12);
                            z4 = z22;
                        } else {
                            z4 = false;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        j21 = j19;
                        if ((j21 & j4) != 0) {
                            j22 = j21;
                            if (pVar != null) {
                                observableField3 = pVar.R;
                            } else {
                                observableField3 = null;
                            }
                            R(21, observableField3);
                            if (observableField3 != null) {
                            }
                            j23 = j22 & 104857728;
                            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111117 = aVar4;
                            if (j23 != 0) {
                                if (pVar != null) {
                                    observableBoolean = pVar.s;
                                } else {
                                    observableBoolean = null;
                                }
                                R(22, observableBoolean);
                                if (observableBoolean != null) {
                                    z21 = observableBoolean.b;
                                } else {
                                    z21 = false;
                                }
                                if (j23 != 0) {
                                    if (z21) {
                                        j25 = 4398046511104L;
                                    } else {
                                        j25 = 2199023255552L;
                                    }
                                    j22 |= j25;
                                }
                                long j3111111111112 = j22;
                                z11 = z21;
                                j24 = j3111111111112;
                            } else {
                                j24 = j22;
                                z11 = false;
                            }
                            j7 = j24;
                            if ((j24 & j3) == 0) {
                                drawable3 = null;
                            } else {
                                if (pVar != null) {
                                    observableField2 = pVar.L;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    drawable3 = (Drawable) observableField2.e();
                                } else {
                                    drawable3 = null;
                                }
                            }
                            if ((j7 & 117440512) != 0) {
                                if (pVar != null) {
                                    observableField = pVar.Q;
                                } else {
                                    observableField = null;
                                }
                                drawable4 = drawable3;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.dls.componentkit.coupons.ui.b bVar111111111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                    float f1111111111110 = dimension2;
                                    bVar = bVar111111111114;
                                    f2 = f1111111111110;
                                    drawable = drawable4;
                                }
                                themeType = themeTypeU;
                                z3 = z24;
                                aVar2 = aVar111111111117;
                            } else {
                                drawable4 = drawable3;
                            }
                            drawable = drawable4;
                            f2 = dimension2;
                            bVar = null;
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111111117;
                        } else {
                            j22 = j21;
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111118 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111111113 = j22;
                            z11 = z21;
                            j24 = j3111111111113;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111111111 = dimension2;
                                bVar = bVar111111111115;
                                f2 = f1111111111111;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111111118;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111118;
                    } else {
                        f3 = fD3;
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources111119 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources111119.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar111111111119 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111111114 = j22;
                            z11 = z21;
                            j24 = j3111111111114;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111111112 = dimension2;
                                bVar = bVar111111111116;
                                f2 = f1111111111112;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar111111111119;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar111111111119;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111110 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j3111111111115 = j22;
                        z11 = z21;
                        j24 = j3111111111115;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar111111111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111111111113 = dimension2;
                            bVar = bVar111111111117;
                            f2 = f1111111111113;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111110;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111110;
                } else {
                    z2 = z20;
                }
                if ((j19 & 100794368) != 0) {
                    if (pVar != null) {
                        observableField5 = pVar.x;
                    } else {
                        observableField5 = null;
                    }
                    R(17, observableField5);
                    if (observableField5 != null) {
                        f5 = (Float) observableField5.e();
                    } else {
                        f5 = null;
                    }
                    fD3 = androidx.databinding.z.D(f5);
                } else {
                    fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & j6) != 0) {
                    if (pVar != null) {
                        observableField4 = pVar.U;
                    } else {
                        observableField4 = null;
                    }
                    f3 = fD3;
                    R(18, observableField4);
                    if (observableField4 != null) {
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources1111110 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources1111110.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111111 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j3111111111116 = j22;
                            z11 = z21;
                            j24 = j3111111111116;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar111111111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111111114 = dimension2;
                                bVar = bVar111111111118;
                                f2 = f1111111111114;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111111111;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111111;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111112 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j3111111111117 = j22;
                        z11 = z21;
                        j24 = j3111111111117;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar111111111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111111111115 = dimension2;
                            bVar = bVar111111111119;
                            f2 = f1111111111115;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111112;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111112;
                } else {
                    f3 = fD3;
                }
                j20 = j19 & 101187584;
                aVar = aVar3;
                if (j20 != 0) {
                    if (pVar != null) {
                        observableBoolean2 = pVar.G;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(19, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z22 = observableBoolean2.b;
                    } else {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j26 = 68719476736L;
                        } else {
                            j26 = 34359738368L;
                        }
                        j19 |= j26;
                    }
                    Resources resources1111111 = this.G.getResources();
                    if (z22) {
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension = resources1111111.getDimension(i12);
                    z4 = z22;
                } else {
                    z4 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j21 = j19;
                if ((j21 & j4) != 0) {
                    j22 = j21;
                    if (pVar != null) {
                        observableField3 = pVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(21, observableField3);
                    if (observableField3 != null) {
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111113 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j3111111111118 = j22;
                        z11 = z21;
                        j24 = j3111111111118;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111110 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111111111116 = dimension2;
                            bVar = bVar1111111111110;
                            f2 = f1111111111116;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111113;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111113;
                } else {
                    j22 = j21;
                }
                j23 = j22 & 104857728;
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111114 = aVar4;
                if (j23 != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(22, observableBoolean);
                    if (observableBoolean != null) {
                        z21 = observableBoolean.b;
                    } else {
                        z21 = false;
                    }
                    if (j23 != 0) {
                        if (z21) {
                            j25 = 4398046511104L;
                        } else {
                            j25 = 2199023255552L;
                        }
                        j22 |= j25;
                    }
                    long j3111111111119 = j22;
                    z11 = z21;
                    j24 = j3111111111119;
                } else {
                    j24 = j22;
                    z11 = false;
                }
                j7 = j24;
                if ((j24 & j3) == 0) {
                    drawable3 = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.L;
                    } else {
                        observableField2 = null;
                    }
                    R(23, observableField2);
                    if (observableField2 != null) {
                        drawable3 = (Drawable) observableField2.e();
                    } else {
                        drawable3 = null;
                    }
                }
                if ((j7 & 117440512) != 0) {
                    if (pVar != null) {
                        observableField = pVar.Q;
                    } else {
                        observableField = null;
                    }
                    drawable4 = drawable3;
                    R(24, observableField);
                    if (observableField != null) {
                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111111 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                        float f1111111111117 = dimension2;
                        bVar = bVar1111111111111;
                        f2 = f1111111111117;
                        drawable = drawable4;
                    }
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111114;
                } else {
                    drawable4 = drawable3;
                }
                drawable = drawable4;
                f2 = dimension2;
                bVar = null;
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar1111111111114;
            } else {
                str = str2;
            }
            if ((j19 & 100728832) != 0) {
                if (pVar != null) {
                    observableField6 = pVar.K;
                } else {
                    observableField6 = null;
                }
                z2 = z20;
                R(16, observableField6);
                if (observableField6 != null) {
                }
                if ((j19 & 100794368) != 0) {
                    if (pVar != null) {
                        observableField5 = pVar.x;
                    } else {
                        observableField5 = null;
                    }
                    R(17, observableField5);
                    if (observableField5 != null) {
                        f5 = (Float) observableField5.e();
                    } else {
                        f5 = null;
                    }
                    fD3 = androidx.databinding.z.D(f5);
                } else {
                    fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j19 & j6) != 0) {
                    if (pVar != null) {
                        observableField4 = pVar.U;
                    } else {
                        observableField4 = null;
                    }
                    f3 = fD3;
                    R(18, observableField4);
                    if (observableField4 != null) {
                    }
                    j20 = j19 & 101187584;
                    aVar = aVar3;
                    if (j20 != 0) {
                        if (pVar != null) {
                            observableBoolean2 = pVar.G;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(19, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z22 = observableBoolean2.b;
                        } else {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j26 = 68719476736L;
                            } else {
                                j26 = 34359738368L;
                            }
                            j19 |= j26;
                        }
                        Resources resources1111112 = this.G.getResources();
                        if (z22) {
                            i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                        } else {
                            i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension = resources1111112.getDimension(i12);
                        z4 = z22;
                    } else {
                        z4 = false;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    j21 = j19;
                    if ((j21 & j4) != 0) {
                        j22 = j21;
                        if (pVar != null) {
                            observableField3 = pVar.R;
                        } else {
                            observableField3 = null;
                        }
                        R(21, observableField3);
                        if (observableField3 != null) {
                        }
                        j23 = j22 & 104857728;
                        in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111115 = aVar4;
                        if (j23 != 0) {
                            if (pVar != null) {
                                observableBoolean = pVar.s;
                            } else {
                                observableBoolean = null;
                            }
                            R(22, observableBoolean);
                            if (observableBoolean != null) {
                                z21 = observableBoolean.b;
                            } else {
                                z21 = false;
                            }
                            if (j23 != 0) {
                                if (z21) {
                                    j25 = 4398046511104L;
                                } else {
                                    j25 = 2199023255552L;
                                }
                                j22 |= j25;
                            }
                            long j31111111111110 = j22;
                            z11 = z21;
                            j24 = j31111111111110;
                        } else {
                            j24 = j22;
                            z11 = false;
                        }
                        j7 = j24;
                        if ((j24 & j3) == 0) {
                            drawable3 = null;
                        } else {
                            if (pVar != null) {
                                observableField2 = pVar.L;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                drawable3 = (Drawable) observableField2.e();
                            } else {
                                drawable3 = null;
                            }
                        }
                        if ((j7 & 117440512) != 0) {
                            if (pVar != null) {
                                observableField = pVar.Q;
                            } else {
                                observableField = null;
                            }
                            drawable4 = drawable3;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111112 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                                float f1111111111118 = dimension2;
                                bVar = bVar1111111111112;
                                f2 = f1111111111118;
                                drawable = drawable4;
                            }
                            themeType = themeTypeU;
                            z3 = z24;
                            aVar2 = aVar1111111111115;
                        } else {
                            drawable4 = drawable3;
                        }
                        drawable = drawable4;
                        f2 = dimension2;
                        bVar = null;
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111115;
                    } else {
                        j22 = j21;
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111116 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111111111111 = j22;
                        z11 = z21;
                        j24 = j31111111111111;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111113 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f1111111111119 = dimension2;
                            bVar = bVar1111111111113;
                            f2 = f1111111111119;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111116;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111116;
                } else {
                    f3 = fD3;
                }
                j20 = j19 & 101187584;
                aVar = aVar3;
                if (j20 != 0) {
                    if (pVar != null) {
                        observableBoolean2 = pVar.G;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(19, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z22 = observableBoolean2.b;
                    } else {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j26 = 68719476736L;
                        } else {
                            j26 = 34359738368L;
                        }
                        j19 |= j26;
                    }
                    Resources resources1111113 = this.G.getResources();
                    if (z22) {
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension = resources1111113.getDimension(i12);
                    z4 = z22;
                } else {
                    z4 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j21 = j19;
                if ((j21 & j4) != 0) {
                    j22 = j21;
                    if (pVar != null) {
                        observableField3 = pVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(21, observableField3);
                    if (observableField3 != null) {
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111117 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111111111112 = j22;
                        z11 = z21;
                        j24 = j31111111111112;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111114 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f11111111111110 = dimension2;
                            bVar = bVar1111111111114;
                            f2 = f11111111111110;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111117;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111117;
                } else {
                    j22 = j21;
                }
                j23 = j22 & 104857728;
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111118 = aVar4;
                if (j23 != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(22, observableBoolean);
                    if (observableBoolean != null) {
                        z21 = observableBoolean.b;
                    } else {
                        z21 = false;
                    }
                    if (j23 != 0) {
                        if (z21) {
                            j25 = 4398046511104L;
                        } else {
                            j25 = 2199023255552L;
                        }
                        j22 |= j25;
                    }
                    long j31111111111113 = j22;
                    z11 = z21;
                    j24 = j31111111111113;
                } else {
                    j24 = j22;
                    z11 = false;
                }
                j7 = j24;
                if ((j24 & j3) == 0) {
                    drawable3 = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.L;
                    } else {
                        observableField2 = null;
                    }
                    R(23, observableField2);
                    if (observableField2 != null) {
                        drawable3 = (Drawable) observableField2.e();
                    } else {
                        drawable3 = null;
                    }
                }
                if ((j7 & 117440512) != 0) {
                    if (pVar != null) {
                        observableField = pVar.Q;
                    } else {
                        observableField = null;
                    }
                    drawable4 = drawable3;
                    R(24, observableField);
                    if (observableField != null) {
                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111115 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                        float f11111111111111 = dimension2;
                        bVar = bVar1111111111115;
                        f2 = f11111111111111;
                        drawable = drawable4;
                    }
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111118;
                } else {
                    drawable4 = drawable3;
                }
                drawable = drawable4;
                f2 = dimension2;
                bVar = null;
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar1111111111118;
            } else {
                z2 = z20;
            }
            if ((j19 & 100794368) != 0) {
                if (pVar != null) {
                    observableField5 = pVar.x;
                } else {
                    observableField5 = null;
                }
                R(17, observableField5);
                if (observableField5 != null) {
                    f5 = (Float) observableField5.e();
                } else {
                    f5 = null;
                }
                fD3 = androidx.databinding.z.D(f5);
            } else {
                fD3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j19 & j6) != 0) {
                if (pVar != null) {
                    observableField4 = pVar.U;
                } else {
                    observableField4 = null;
                }
                f3 = fD3;
                R(18, observableField4);
                if (observableField4 != null) {
                }
                j20 = j19 & 101187584;
                aVar = aVar3;
                if (j20 != 0) {
                    if (pVar != null) {
                        observableBoolean2 = pVar.G;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(19, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z22 = observableBoolean2.b;
                    } else {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j26 = 68719476736L;
                        } else {
                            j26 = 34359738368L;
                        }
                        j19 |= j26;
                    }
                    Resources resources1111114 = this.G.getResources();
                    if (z22) {
                        i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    } else {
                        i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension = resources1111114.getDimension(i12);
                    z4 = z22;
                } else {
                    z4 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j21 = j19;
                if ((j21 & j4) != 0) {
                    j22 = j21;
                    if (pVar != null) {
                        observableField3 = pVar.R;
                    } else {
                        observableField3 = null;
                    }
                    R(21, observableField3);
                    if (observableField3 != null) {
                    }
                    j23 = j22 & 104857728;
                    in.swiggy.dls.componentkit.view.scratchView.ui.a aVar1111111111119 = aVar4;
                    if (j23 != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.s;
                        } else {
                            observableBoolean = null;
                        }
                        R(22, observableBoolean);
                        if (observableBoolean != null) {
                            z21 = observableBoolean.b;
                        } else {
                            z21 = false;
                        }
                        if (j23 != 0) {
                            if (z21) {
                                j25 = 4398046511104L;
                            } else {
                                j25 = 2199023255552L;
                            }
                            j22 |= j25;
                        }
                        long j31111111111114 = j22;
                        z11 = z21;
                        j24 = j31111111111114;
                    } else {
                        j24 = j22;
                        z11 = false;
                    }
                    j7 = j24;
                    if ((j24 & j3) == 0) {
                        drawable3 = null;
                    } else {
                        if (pVar != null) {
                            observableField2 = pVar.L;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            drawable3 = (Drawable) observableField2.e();
                        } else {
                            drawable3 = null;
                        }
                    }
                    if ((j7 & 117440512) != 0) {
                        if (pVar != null) {
                            observableField = pVar.Q;
                        } else {
                            observableField = null;
                        }
                        drawable4 = drawable3;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111116 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                            float f11111111111112 = dimension2;
                            bVar = bVar1111111111116;
                            f2 = f11111111111112;
                            drawable = drawable4;
                        }
                        themeType = themeTypeU;
                        z3 = z24;
                        aVar2 = aVar1111111111119;
                    } else {
                        drawable4 = drawable3;
                    }
                    drawable = drawable4;
                    f2 = dimension2;
                    bVar = null;
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar1111111111119;
                } else {
                    j22 = j21;
                }
                j23 = j22 & 104857728;
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111111110 = aVar4;
                if (j23 != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(22, observableBoolean);
                    if (observableBoolean != null) {
                        z21 = observableBoolean.b;
                    } else {
                        z21 = false;
                    }
                    if (j23 != 0) {
                        if (z21) {
                            j25 = 4398046511104L;
                        } else {
                            j25 = 2199023255552L;
                        }
                        j22 |= j25;
                    }
                    long j31111111111115 = j22;
                    z11 = z21;
                    j24 = j31111111111115;
                } else {
                    j24 = j22;
                    z11 = false;
                }
                j7 = j24;
                if ((j24 & j3) == 0) {
                    drawable3 = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.L;
                    } else {
                        observableField2 = null;
                    }
                    R(23, observableField2);
                    if (observableField2 != null) {
                        drawable3 = (Drawable) observableField2.e();
                    } else {
                        drawable3 = null;
                    }
                }
                if ((j7 & 117440512) != 0) {
                    if (pVar != null) {
                        observableField = pVar.Q;
                    } else {
                        observableField = null;
                    }
                    drawable4 = drawable3;
                    R(24, observableField);
                    if (observableField != null) {
                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111117 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                        float f11111111111113 = dimension2;
                        bVar = bVar1111111111117;
                        f2 = f11111111111113;
                        drawable = drawable4;
                    }
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar11111111111110;
                } else {
                    drawable4 = drawable3;
                }
                drawable = drawable4;
                f2 = dimension2;
                bVar = null;
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar11111111111110;
            } else {
                f3 = fD3;
            }
            j20 = j19 & 101187584;
            aVar = aVar3;
            if (j20 != 0) {
                if (pVar != null) {
                    observableBoolean2 = pVar.G;
                } else {
                    observableBoolean2 = null;
                }
                R(19, observableBoolean2);
                if (observableBoolean2 != null) {
                    z22 = observableBoolean2.b;
                } else {
                    z22 = false;
                }
                if (j20 != 0) {
                    if (z22) {
                        j26 = 68719476736L;
                    } else {
                        j26 = 34359738368L;
                    }
                    j19 |= j26;
                }
                Resources resources1111115 = this.G.getResources();
                if (z22) {
                    i12 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                } else {
                    i12 = in.swiggy.android.commonapp.f.dimen_24dp;
                }
                dimension = resources1111115.getDimension(i12);
                z4 = z22;
            } else {
                z4 = false;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            j21 = j19;
            if ((j21 & j4) != 0) {
                j22 = j21;
                if (pVar != null) {
                    observableField3 = pVar.R;
                } else {
                    observableField3 = null;
                }
                R(21, observableField3);
                if (observableField3 != null) {
                }
                j23 = j22 & 104857728;
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111111111 = aVar4;
                if (j23 != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(22, observableBoolean);
                    if (observableBoolean != null) {
                        z21 = observableBoolean.b;
                    } else {
                        z21 = false;
                    }
                    if (j23 != 0) {
                        if (z21) {
                            j25 = 4398046511104L;
                        } else {
                            j25 = 2199023255552L;
                        }
                        j22 |= j25;
                    }
                    long j31111111111116 = j22;
                    z11 = z21;
                    j24 = j31111111111116;
                } else {
                    j24 = j22;
                    z11 = false;
                }
                j7 = j24;
                if ((j24 & j3) == 0) {
                    drawable3 = null;
                } else {
                    if (pVar != null) {
                        observableField2 = pVar.L;
                    } else {
                        observableField2 = null;
                    }
                    R(23, observableField2);
                    if (observableField2 != null) {
                        drawable3 = (Drawable) observableField2.e();
                    } else {
                        drawable3 = null;
                    }
                }
                if ((j7 & 117440512) != 0) {
                    if (pVar != null) {
                        observableField = pVar.Q;
                    } else {
                        observableField = null;
                    }
                    drawable4 = drawable3;
                    R(24, observableField);
                    if (observableField != null) {
                        in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111118 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                        float f11111111111114 = dimension2;
                        bVar = bVar1111111111118;
                        f2 = f11111111111114;
                        drawable = drawable4;
                    }
                    themeType = themeTypeU;
                    z3 = z24;
                    aVar2 = aVar11111111111111;
                } else {
                    drawable4 = drawable3;
                }
                drawable = drawable4;
                f2 = dimension2;
                bVar = null;
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar11111111111111;
            } else {
                j22 = j21;
            }
            j23 = j22 & 104857728;
            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar11111111111112 = aVar4;
            if (j23 != 0) {
                if (pVar != null) {
                    observableBoolean = pVar.s;
                } else {
                    observableBoolean = null;
                }
                R(22, observableBoolean);
                if (observableBoolean != null) {
                    z21 = observableBoolean.b;
                } else {
                    z21 = false;
                }
                if (j23 != 0) {
                    if (z21) {
                        j25 = 4398046511104L;
                    } else {
                        j25 = 2199023255552L;
                    }
                    j22 |= j25;
                }
                long j31111111111117 = j22;
                z11 = z21;
                j24 = j31111111111117;
            } else {
                j24 = j22;
                z11 = false;
            }
            j7 = j24;
            if ((j24 & j3) == 0) {
                drawable3 = null;
            } else {
                if (pVar != null) {
                    observableField2 = pVar.L;
                } else {
                    observableField2 = null;
                }
                R(23, observableField2);
                if (observableField2 != null) {
                    drawable3 = (Drawable) observableField2.e();
                } else {
                    drawable3 = null;
                }
            }
            if ((j7 & 117440512) != 0) {
                if (pVar != null) {
                    observableField = pVar.Q;
                } else {
                    observableField = null;
                }
                drawable4 = drawable3;
                R(24, observableField);
                if (observableField != null) {
                    in.swiggy.dls.componentkit.coupons.ui.b bVar1111111111119 = (in.swiggy.dls.componentkit.coupons.ui.b) observableField.e();
                    float f11111111111115 = dimension2;
                    bVar = bVar1111111111119;
                    f2 = f11111111111115;
                    drawable = drawable4;
                }
                themeType = themeTypeU;
                z3 = z24;
                aVar2 = aVar11111111111112;
            } else {
                drawable4 = drawable3;
            }
            drawable = drawable4;
            f2 = dimension2;
            bVar = null;
            themeType = themeTypeU;
            z3 = z24;
            aVar2 = aVar11111111111112;
        } else {
            j3 = 109051904;
            j4 = 102760448;
            j5 = 101187584;
            j6 = 100925440;
            j7 = j2;
            z = false;
            eVar = null;
            bVar = null;
            drawable = null;
            aVar = null;
            charSequence = null;
            z2 = false;
            z3 = false;
            mVar = null;
            themeType = null;
            mVar2 = null;
            eVar2 = null;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z4 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar2 = null;
            z5 = false;
            z6 = false;
            str = null;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            drawable2 = null;
        }
        if ((j7 & 286149243305984L) != 0) {
            ObservableBoolean observableBoolean13 = pVar != null ? pVar.J : null;
            z12 = z3;
            R(7, observableBoolean13);
            z13 = observableBoolean13 != null ? observableBoolean13.b : false;
            z14 = (j7 & 4673998159872L) != 0 ? !z13 : false;
            j8 = j7 & 100663432;
            if (j8 != 0) {
                if (z10) {
                    z17 = z13;
                } else {
                    z17 = false;
                }
                if (z10) {
                    z18 = z14;
                } else {
                    z18 = false;
                }
                if (j8 != 0) {
                    if (z17) {
                        j15 = 17592186044416L;
                    } else {
                        j15 = 8796093022208L;
                    }
                    j7 |= j15;
                }
                if ((j7 & 100663432) != 0) {
                    if (z18) {
                        j14 = 17179869184L;
                    } else {
                        j14 = 8589934592L;
                    }
                    j7 |= j14;
                }
                if (z17) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                if (z18) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                i2 = i11;
                i3 = i10;
            } else {
                i2 = 0;
                i3 = 0;
            }
            j9 = j7 & 100663428;
            if (j9 != 0) {
                if (z9) {
                    z16 = z14;
                } else {
                    z16 = false;
                }
                if (!z9) {
                    z13 = false;
                }
                if (j9 != 0) {
                    if (z16) {
                        j13 = 70368744177664L;
                    } else {
                        j13 = 35184372088832L;
                    }
                    j7 |= j13;
                }
                if ((j7 & 100663428) != 0) {
                    if (z13) {
                        j12 = 4294967296L;
                    } else {
                        j12 = 2147483648L;
                    }
                    j7 |= j12;
                }
                if (z16) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                if (z13) {
                    i9 = 0;
                } else {
                    i9 = 8;
                }
                i4 = i8;
                i5 = i9;
            } else {
                i4 = 0;
                i5 = 0;
            }
            j10 = j7 & 104857728;
            if (j10 != 0) {
                if (!z11) {
                    z14 = false;
                }
                if (j10 != 0) {
                    if (z14) {
                        j11 = FileUtils.ONE_TB;
                    } else {
                        j11 = 549755813888L;
                    }
                    j7 |= j11;
                }
                if (z14) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                i6 = i7;
            } else {
                i6 = 0;
            }
            if ((j7 & 100663432) != 0) {
                kotlin.jvm.internal.m.d(this.w, i2);
                kotlin.jvm.internal.m.d(this.x, i3);
            }
            if ((j7 & j5) != 0) {
                this.w.setAlternativeMode(z4);
                this.G.setOverlayImgCornerRadius(dimension);
            }
            if ((j7 & j6) != 0) {
                this.w.setDataModel(aVar);
                this.x.setDataModel(aVar);
            }
            if ((j7 & 100663296) != 0) {
                this.w.setClaimNowBtnTheme(themeType);
                in.swiggy.android.commonsui.bindingadapters.u.u(this.D, mVar2);
                in.swiggy.android.commonsui.bindingadapters.u.u(this.F, mVar);
            }
            if ((j7 & 100663312) != 0) {
                this.w.setFallbackCouponImage(eVar);
            }
            if ((j7 & 100663298) != 0) {
                this.w.setBackgroundImage(eVar2);
                this.x.setBackgroundImage(eVar2);
            }
            if ((j7 & 117440512) != 0) {
                this.w.setListener(bVar);
                this.x.setListener(bVar);
            }
            if ((j7 & 100728832) != 0) {
                this.x.setHeaderTitle(charSequence);
                this.H.setOverlayTitle(charSequence);
            }
            if ((j7 & j3) != 0) {
                this.x.setHeaderLogoDrawable(drawable);
                this.H.setOverlayLogoDrawable(drawable);
            }
            if ((j7 & 100696064) != 0) {
                this.x.setInvertedColors(z2);
            }
            if ((j7 & 100663360) != 0) {
                com.facebook.appevents.c.z0(this.A, z);
            }
            if ((j7 & 67108864) != 0) {
                kotlin.jvm.internal.u.h(this.B, true, true, false);
                DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader = this.H;
                dlsCkScratchViewWithHeader.setOverlayImgCornerRadius(dlsCkScratchViewWithHeader.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            }
            if ((j7 & 100667392) != 0) {
                com.facebook.appevents.c.z0(this.D, z12);
            }
            if ((j7 & 100663297) != 0) {
                boolean z25 = z8;
                in.swiggy.android.commonsui.bindingadapters.u.b(this.D, z25);
                in.swiggy.android.commonsui.bindingadapters.u.t(this.D, "https://media-assets.swiggy.com/scratch-cards-3p/Confetti.lottie", Boolean.valueOf(z25));
            }
            if ((j7 & 100663328) != 0) {
                FrameLayout frameLayout3 = this.E;
                int iW = in.swiggy.android.network.interceptors.v.w(f2);
                frameLayout3.setPadding(iW, iW, iW, iW);
            }
            if ((j7 & 100664320) != 0) {
                frameLayout = this.E;
                frameLayout.getClass();
                if (z6) {
                    ScaleAnimation scaleAnimation = new ScaleAnimation(1.1f, 1.0f, 1.1f, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(500L);
                    frameLayout.startAnimation(scaleAnimation);
                } else {
                    frameLayout.clearAnimation();
                }
            }
            if ((j7 & 104857728) != 0) {
                kotlin.jvm.internal.m.d(this.F, i6);
            }
            if ((j7 & 100679680) != 0) {
                z15 = z7;
                in.swiggy.android.commonsui.bindingadapters.u.b(this.F, z15);
            } else {
                z15 = z7;
            }
            if ((j7 & 101728256) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.t(this.F, str, Boolean.valueOf(z15));
            }
            if ((j7 & 100663428) != 0) {
                kotlin.jvm.internal.m.d(this.G, i4);
                kotlin.jvm.internal.m.d(this.H, i5);
            }
            if ((j7 & 100663552) != 0) {
                Drawable drawable5 = drawable2;
                this.G.setOverlayDrawable(drawable5);
                this.H.setOverlayDrawable(drawable5);
            }
            if ((j7 & 100663808) != 0) {
                boolean z26 = z5;
                this.G.setRevealEntireScratchCard(z26);
                this.H.setRevealEntireScratchCard(z26);
            }
            if ((j7 & j4) != 0) {
                in.swiggy.dls.componentkit.view.scratchView.ui.a aVar20 = aVar2;
                this.G.setScratchListener(aVar20);
                this.H.setScratchListener(aVar20);
            }
            if ((j7 & 100665344) != 0) {
                float f20 = f4;
                this.G.setScratchStrokeWidth(f20);
                this.H.setScratchStrokeWidth(f20);
            }
            if ((j7 & 100794368) != 0) {
                this.G.setCouponBoundsThreshold(f3);
            }
            if ((j7 & 100671488) != 0) {
                float f21 = fD;
                this.G.setScratchThreshold(f21);
                this.H.setScratchThreshold(f21);
            }
        }
        z12 = z3;
        z13 = false;
        j8 = j7 & 100663432;
        if (j8 != 0) {
            if (z10) {
                z17 = z13;
            } else {
                z17 = false;
            }
            if (z10) {
                z18 = z14;
            } else {
                z18 = false;
            }
            if (j8 != 0) {
                if (z17) {
                    j15 = 17592186044416L;
                } else {
                    j15 = 8796093022208L;
                }
                j7 |= j15;
            }
            if ((j7 & 100663432) != 0) {
                if (z18) {
                    j14 = 17179869184L;
                } else {
                    j14 = 8589934592L;
                }
                j7 |= j14;
            }
            if (z17) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            if (z18) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            i2 = i11;
            i3 = i10;
        } else {
            i2 = 0;
            i3 = 0;
        }
        j9 = j7 & 100663428;
        if (j9 != 0) {
            if (z9) {
                z16 = z14;
            } else {
                z16 = false;
            }
            if (!z9) {
                z13 = false;
            }
            if (j9 != 0) {
                if (z16) {
                    j13 = 70368744177664L;
                } else {
                    j13 = 35184372088832L;
                }
                j7 |= j13;
            }
            if ((j7 & 100663428) != 0) {
                if (z13) {
                    j12 = 4294967296L;
                } else {
                    j12 = 2147483648L;
                }
                j7 |= j12;
            }
            if (z16) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            if (z13) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            i4 = i8;
            i5 = i9;
        } else {
            i4 = 0;
            i5 = 0;
        }
        j10 = j7 & 104857728;
        if (j10 != 0) {
            if (!z11) {
                z14 = false;
            }
            if (j10 != 0) {
                if (z14) {
                    j11 = FileUtils.ONE_TB;
                } else {
                    j11 = 549755813888L;
                }
                j7 |= j11;
            }
            if (z14) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            i6 = i7;
        } else {
            i6 = 0;
        }
        if ((j7 & 100663432) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
            kotlin.jvm.internal.m.d(this.x, i3);
        }
        if ((j7 & j5) != 0) {
            this.w.setAlternativeMode(z4);
            this.G.setOverlayImgCornerRadius(dimension);
        }
        if ((j7 & j6) != 0) {
            this.w.setDataModel(aVar);
            this.x.setDataModel(aVar);
        }
        if ((j7 & 100663296) != 0) {
            this.w.setClaimNowBtnTheme(themeType);
            in.swiggy.android.commonsui.bindingadapters.u.u(this.D, mVar2);
            in.swiggy.android.commonsui.bindingadapters.u.u(this.F, mVar);
        }
        if ((j7 & 100663312) != 0) {
            this.w.setFallbackCouponImage(eVar);
        }
        if ((j7 & 100663298) != 0) {
            this.w.setBackgroundImage(eVar2);
            this.x.setBackgroundImage(eVar2);
        }
        if ((j7 & 117440512) != 0) {
            this.w.setListener(bVar);
            this.x.setListener(bVar);
        }
        if ((j7 & 100728832) != 0) {
            this.x.setHeaderTitle(charSequence);
            this.H.setOverlayTitle(charSequence);
        }
        if ((j7 & j3) != 0) {
            this.x.setHeaderLogoDrawable(drawable);
            this.H.setOverlayLogoDrawable(drawable);
        }
        if ((j7 & 100696064) != 0) {
            this.x.setInvertedColors(z2);
        }
        if ((j7 & 100663360) != 0) {
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j7 & 67108864) != 0) {
            kotlin.jvm.internal.u.h(this.B, true, true, false);
            DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader2 = this.H;
            dlsCkScratchViewWithHeader2.setOverlayImgCornerRadius(dlsCkScratchViewWithHeader2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp));
        }
        if ((j7 & 100667392) != 0) {
            com.facebook.appevents.c.z0(this.D, z12);
        }
        if ((j7 & 100663297) != 0) {
            boolean z27 = z8;
            in.swiggy.android.commonsui.bindingadapters.u.b(this.D, z27);
            in.swiggy.android.commonsui.bindingadapters.u.t(this.D, "https://media-assets.swiggy.com/scratch-cards-3p/Confetti.lottie", Boolean.valueOf(z27));
        }
        if ((j7 & 100663328) != 0) {
            FrameLayout frameLayout4 = this.E;
            int iW2 = in.swiggy.android.network.interceptors.v.w(f2);
            frameLayout4.setPadding(iW2, iW2, iW2, iW2);
        }
        if ((j7 & 100664320) != 0) {
            frameLayout = this.E;
            frameLayout.getClass();
            if (z6) {
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.1f, 1.0f, 1.1f, 1.0f, 1, 0.5f, 1, 0.5f);
                scaleAnimation2.setDuration(500L);
                frameLayout.startAnimation(scaleAnimation2);
            } else {
                frameLayout.clearAnimation();
            }
        }
        if ((j7 & 104857728) != 0) {
            kotlin.jvm.internal.m.d(this.F, i6);
        }
        if ((j7 & 100679680) != 0) {
            z15 = z7;
            in.swiggy.android.commonsui.bindingadapters.u.b(this.F, z15);
        } else {
            z15 = z7;
        }
        if ((j7 & 101728256) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.t(this.F, str, Boolean.valueOf(z15));
        }
        if ((j7 & 100663428) != 0) {
            kotlin.jvm.internal.m.d(this.G, i4);
            kotlin.jvm.internal.m.d(this.H, i5);
        }
        if ((j7 & 100663552) != 0) {
            Drawable drawable6 = drawable2;
            this.G.setOverlayDrawable(drawable6);
            this.H.setOverlayDrawable(drawable6);
        }
        if ((j7 & 100663808) != 0) {
            boolean z28 = z5;
            this.G.setRevealEntireScratchCard(z28);
            this.H.setRevealEntireScratchCard(z28);
        }
        if ((j7 & j4) != 0) {
            in.swiggy.dls.componentkit.view.scratchView.ui.a aVar21 = aVar2;
            this.G.setScratchListener(aVar21);
            this.H.setScratchListener(aVar21);
        }
        if ((j7 & 100665344) != 0) {
            float f22 = f4;
            this.G.setScratchStrokeWidth(f22);
            this.H.setScratchStrokeWidth(f22);
        }
        if ((j7 & 100794368) != 0) {
            this.G.setCouponBoundsThreshold(f3);
        }
        if ((j7 & 100671488) != 0) {
            float f23 = fD;
            this.G.setScratchThreshold(f23);
            this.H.setScratchThreshold(f23);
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
            this.J = 67108864L;
        }
        C();
    }
}
