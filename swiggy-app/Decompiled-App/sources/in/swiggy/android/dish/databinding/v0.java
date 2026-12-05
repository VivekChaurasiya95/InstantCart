package in.swiggy.android.dish.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dish.views.CustomClockView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends androidx.databinding.z {
    public static final SparseIntArray O;
    public final ConstraintLayout A;
    public final AppCompatCheckBox B;
    public final AppCompatCheckBox C;
    public final DlsTextView D;
    public final AppCompatRadioButton E;
    public final AppCompatRadioButton F;
    public final ConstraintLayout G;
    public final DlsTextView H;
    public final AppCompatImageView I;
    public in.swiggy.android.dish.customisation.viewmodels.e J;
    public final CustomClockView K;
    public h1 L;
    public long M;
    public long N;
    public final DlsTextView w;
    public final View x;
    public final View y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.check_box, 12);
        sparseIntArray.put(in.swiggy.android.dish.g.check_box_bg_view, 13);
        sparseIntArray.put(in.swiggy.android.dish.g.check_box_bg_view_toing, 14);
        sparseIntArray.put(in.swiggy.android.dish.g.radio_button, 15);
        sparseIntArray.put(in.swiggy.android.dish.g.ll, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(androidx.databinding.g gVar, View view) {
        super(17, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 17, null, O);
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        View view2 = (View) objArrX[13];
        View view3 = (View) objArrX[14];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[4];
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[3];
        AppCompatCheckBox appCompatCheckBox2 = (AppCompatCheckBox) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[11];
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) objArrX[7];
        AppCompatRadioButton appCompatRadioButton2 = (AppCompatRadioButton) objArrX[8];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.w = dlsTextView;
        this.x = view2;
        this.y = view3;
        this.z = constraintLayout;
        this.A = constraintLayout2;
        this.B = appCompatCheckBox;
        this.C = appCompatCheckBox2;
        this.D = dlsTextView2;
        this.E = appCompatRadioButton;
        this.F = appCompatRadioButton2;
        this.G = constraintLayout3;
        this.H = dlsTextView3;
        this.I = appCompatImageView;
        this.M = -1L;
        this.N = -1L;
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        appCompatCheckBox.setTag(null);
        appCompatCheckBox2.setTag(null);
        CustomClockView customClockView = (CustomClockView) objArrX[6];
        this.K = customClockView;
        customClockView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatRadioButton.setTag(null);
        appCompatRadioButton2.setTag(null);
        constraintLayout3.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView.setTag(null);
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
                    this.M |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 65536;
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
        in.swiggy.android.dish.customisation.viewmodels.e eVar = (in.swiggy.android.dish.customisation.viewmodels.e) obj;
        R(0, eVar);
        this.J = eVar;
        synchronized (this) {
            this.M |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019d  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:140:0x0206  */
    /* JADX WARN: Code duplicated, block: B:141:0x020d  */
    /* JADX WARN: Code duplicated, block: B:145:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x021d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0224  */
    /* JADX WARN: Code duplicated, block: B:151:0x022c  */
    /* JADX WARN: Code duplicated, block: B:152:0x022f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0232 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x0234  */
    /* JADX WARN: Code duplicated, block: B:156:0x0237  */
    /* JADX WARN: Code duplicated, block: B:159:0x023f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0241  */
    /* JADX WARN: Code duplicated, block: B:162:0x024c  */
    /* JADX WARN: Code duplicated, block: B:163:0x024f  */
    /* JADX WARN: Code duplicated, block: B:166:0x025b  */
    /* JADX WARN: Code duplicated, block: B:168:0x025f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0262  */
    /* JADX WARN: Code duplicated, block: B:16:0x007e  */
    /* JADX WARN: Code duplicated, block: B:172:0x026b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0272  */
    /* JADX WARN: Code duplicated, block: B:175:0x0279  */
    /* JADX WARN: Code duplicated, block: B:178:0x0284 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0286  */
    /* JADX WARN: Code duplicated, block: B:181:0x028b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0295  */
    /* JADX WARN: Code duplicated, block: B:185:0x0298  */
    /* JADX WARN: Code duplicated, block: B:187:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x029d  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:195:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:196:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:198:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:204:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:207:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:208:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:210:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:215:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:216:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:219:0x0306  */
    /* JADX WARN: Code duplicated, block: B:221:0x030a  */
    /* JADX WARN: Code duplicated, block: B:222:0x030d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0316  */
    /* JADX WARN: Code duplicated, block: B:226:0x031d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0327 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x0329  */
    /* JADX WARN: Code duplicated, block: B:233:0x032e  */
    /* JADX WARN: Code duplicated, block: B:236:0x0338  */
    /* JADX WARN: Code duplicated, block: B:237:0x033f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0349 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x034b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0352  */
    /* JADX WARN: Code duplicated, block: B:247:0x035a  */
    /* JADX WARN: Code duplicated, block: B:250:0x0399  */
    /* JADX WARN: Code duplicated, block: B:251:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:285:0x047d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x047f  */
    /* JADX WARN: Code duplicated, block: B:287:0x0481  */
    /* JADX WARN: Code duplicated, block: B:290:0x0488 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x048a  */
    /* JADX WARN: Code duplicated, block: B:293:0x0490  */
    /* JADX WARN: Code duplicated, block: B:296:0x049a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:297:0x049c  */
    /* JADX WARN: Code duplicated, block: B:298:0x049f  */
    /* JADX WARN: Code duplicated, block: B:301:0x04aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:302:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:303:0x04af  */
    /* JADX WARN: Code duplicated, block: B:304:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:307:0x04bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:309:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:311:0x04c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:314:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:315:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:318:0x04dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x04de  */
    /* JADX WARN: Code duplicated, block: B:320:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:322:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:325:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:327:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:329:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:332:0x0506  */
    /* JADX WARN: Code duplicated, block: B:335:0x0510 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:336:0x0512  */
    /* JADX WARN: Code duplicated, block: B:337:0x0515  */
    /* JADX WARN: Code duplicated, block: B:340:0x051d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:341:0x051f  */
    /* JADX WARN: Code duplicated, block: B:342:0x0522  */
    /* JADX WARN: Code duplicated, block: B:343:0x0525  */
    /* JADX WARN: Code duplicated, block: B:346:0x0534 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x0536  */
    /* JADX WARN: Code duplicated, block: B:349:0x053b  */
    /* JADX WARN: Code duplicated, block: B:352:0x0543  */
    /* JADX WARN: Code duplicated, block: B:353:0x0546  */
    /* JADX WARN: Code duplicated, block: B:355:0x054d  */
    /* JADX WARN: Code duplicated, block: B:358:0x0555 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:359:0x0557  */
    /* JADX WARN: Code duplicated, block: B:361:0x055e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0566  */
    /* JADX WARN: Code duplicated, block: B:367:0x0570 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:368:0x0572  */
    /* JADX WARN: Code duplicated, block: B:369:0x0575  */
    /* JADX WARN: Code duplicated, block: B:370:0x0578  */
    /* JADX WARN: Code duplicated, block: B:375:0x0585  */
    /* JADX WARN: Code duplicated, block: B:378:0x058e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x0590  */
    /* JADX WARN: Code duplicated, block: B:380:0x0593  */
    /* JADX WARN: Code duplicated, block: B:382:0x0597 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:383:0x0599  */
    /* JADX WARN: Code duplicated, block: B:384:0x059c  */
    /* JADX WARN: Code duplicated, block: B:385:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:388:0x05a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:389:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:390:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:392:0x05b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:393:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:395:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:397:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:398:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:399:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:402:0x05d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:404:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:406:0x05db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:407:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:409:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:410:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:413:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:415:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:417:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:420:0x0606  */
    /* JADX WARN: Code duplicated, block: B:421:0x060d  */
    /* JADX WARN: Code duplicated, block: B:422:0x0610  */
    /* JADX WARN: Code duplicated, block: B:427:0x0625 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:428:0x0627  */
    /* JADX WARN: Code duplicated, block: B:430:0x062c  */
    /* JADX WARN: Code duplicated, block: B:433:0x0634  */
    /* JADX WARN: Code duplicated, block: B:434:0x0637  */
    /* JADX WARN: Code duplicated, block: B:438:0x0641 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:439:0x0643  */
    /* JADX WARN: Code duplicated, block: B:440:0x0646  */
    /* JADX WARN: Code duplicated, block: B:442:0x0649 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:443:0x064b  */
    /* JADX WARN: Code duplicated, block: B:445:0x0650  */
    /* JADX WARN: Code duplicated, block: B:446:0x0653  */
    /* JADX WARN: Code duplicated, block: B:449:0x065a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:450:0x065c  */
    /* JADX WARN: Code duplicated, block: B:451:0x065f  */
    /* JADX WARN: Code duplicated, block: B:453:0x0663 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:454:0x0665  */
    /* JADX WARN: Code duplicated, block: B:456:0x066b  */
    /* JADX WARN: Code duplicated, block: B:459:0x0672  */
    /* JADX WARN: Code duplicated, block: B:460:0x0674 A[PHI: r80
  0x0674: PHI (r80v9 long) = (r80v8 long), (r80v25 long) binds: [B:448:0x0658, B:457:0x066f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:463:0x067b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:464:0x067d  */
    /* JADX WARN: Code duplicated, block: B:465:0x0680  */
    /* JADX WARN: Code duplicated, block: B:467:0x0684 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:468:0x0686  */
    /* JADX WARN: Code duplicated, block: B:470:0x068e  */
    /* JADX WARN: Code duplicated, block: B:471:0x0694  */
    /* JADX WARN: Code duplicated, block: B:474:0x069c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:475:0x069e  */
    /* JADX WARN: Code duplicated, block: B:476:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:478:0x06a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:479:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:481:0x06af  */
    /* JADX WARN: Code duplicated, block: B:482:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:485:0x06bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:487:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:489:0x06c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:490:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:492:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:493:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:496:0x06e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:497:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:499:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:502:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:505:0x0701  */
    /* JADX WARN: Code duplicated, block: B:507:0x070a  */
    /* JADX WARN: Code duplicated, block: B:510:0x0713 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:511:0x0715  */
    /* JADX WARN: Code duplicated, block: B:512:0x0718  */
    /* JADX WARN: Code duplicated, block: B:514:0x071c  */
    /* JADX WARN: Code duplicated, block: B:515:0x071f  */
    /* JADX WARN: Code duplicated, block: B:519:0x0729 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:520:0x072b  */
    /* JADX WARN: Code duplicated, block: B:521:0x072e  */
    /* JADX WARN: Code duplicated, block: B:523:0x0737  */
    /* JADX WARN: Code duplicated, block: B:526:0x0740 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:527:0x0742  */
    /* JADX WARN: Code duplicated, block: B:528:0x0745  */
    /* JADX WARN: Code duplicated, block: B:530:0x0749  */
    /* JADX WARN: Code duplicated, block: B:531:0x074c  */
    /* JADX WARN: Code duplicated, block: B:533:0x0750 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:534:0x0752  */
    /* JADX WARN: Code duplicated, block: B:536:0x0757  */
    /* JADX WARN: Code duplicated, block: B:539:0x0760 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:540:0x0762  */
    /* JADX WARN: Code duplicated, block: B:542:0x0769  */
    /* JADX WARN: Code duplicated, block: B:544:0x076e  */
    /* JADX WARN: Code duplicated, block: B:545:0x0771  */
    /* JADX WARN: Code duplicated, block: B:547:0x0775  */
    /* JADX WARN: Code duplicated, block: B:548:0x0778  */
    /* JADX WARN: Code duplicated, block: B:550:0x0787  */
    /* JADX WARN: Code duplicated, block: B:553:0x0793 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:555:0x0796  */
    /* JADX WARN: Code duplicated, block: B:557:0x079a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:558:0x079c  */
    /* JADX WARN: Code duplicated, block: B:560:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:562:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:563:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:565:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:568:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:569:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:572:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:574:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:577:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:580:0x080d  */
    /* JADX WARN: Code duplicated, block: B:585:0x0841  */
    /* JADX WARN: Code duplicated, block: B:587:0x0848  */
    /* JADX WARN: Code duplicated, block: B:590:0x0873  */
    /* JADX WARN: Code duplicated, block: B:593:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:596:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:599:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:602:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:605:0x0903  */
    /* JADX WARN: Code duplicated, block: B:608:0x090e  */
    /* JADX WARN: Code duplicated, block: B:611:0x0919  */
    /* JADX WARN: Code duplicated, block: B:614:0x0929  */
    /* JADX WARN: Code duplicated, block: B:617:0x093b  */
    /* JADX WARN: Code duplicated, block: B:620:0x0948  */
    /* JADX WARN: Code duplicated, block: B:623:0x0955  */
    /* JADX WARN: Code duplicated, block: B:626:0x0962  */
    /* JADX WARN: Code duplicated, block: B:629:0x0973  */
    /* JADX WARN: Code duplicated, block: B:630:0x0981  */
    /* JADX WARN: Code duplicated, block: B:633:0x0989  */
    /* JADX WARN: Code duplicated, block: B:636:0x0996  */
    /* JADX WARN: Code duplicated, block: B:638:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:641:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:644:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:647:0x09ca  */
    /* JADX WARN: Code duplicated, block: B:654:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x014c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:79:0x0158  */
    /* JADX WARN: Code duplicated, block: B:80:0x015b  */
    /* JADX WARN: Code duplicated, block: B:82:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0160  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0174  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:90:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0185  */
    /* JADX WARN: Code duplicated, block: B:92:0x0188  */
    /* JADX WARN: Code duplicated, block: B:95:0x0190  */
    /* JADX WARN: Code duplicated, block: B:96:0x0193  */
    /* JADX WARN: Code duplicated, block: B:98:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0198  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        long j4;
        long j5;
        String strB;
        h1 h1Var;
        Spanned spanned;
        String string;
        TextColor textColor;
        TextColor textColor2;
        TextStyleV2 textStyleV2;
        TextColor textColor3;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        String str;
        ObservableBoolean observableBoolean3;
        String str2;
        long j6;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        char c2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        ObservableBoolean observableBoolean4;
        String strTrim;
        ObservableBoolean observableBoolean5;
        boolean z10;
        boolean z11;
        String str3;
        int i5;
        boolean z12;
        boolean z13;
        boolean z14;
        long j7;
        boolean z15;
        boolean z16;
        h1 h1Var2;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        long j8;
        boolean z21;
        long j9;
        TextStyle textStyle;
        long j10;
        boolean z22;
        boolean z23;
        boolean z24;
        ObservableBoolean observableBoolean6;
        boolean z25;
        long j11;
        boolean z26;
        long j12;
        int i6;
        long j13;
        boolean z27;
        long j14;
        boolean z28;
        long j15;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        boolean z33;
        boolean z34;
        long j16;
        int i7;
        int i8;
        long j17;
        int i9;
        AppCompatImageView appCompatImageView;
        androidx.constraintlayout.widget.e eVar;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        int i10;
        long j18;
        boolean z35;
        boolean z36;
        int i11;
        int i12;
        long j19;
        long j20;
        boolean z37;
        ObservableBoolean observableBoolean7;
        long j21;
        long j22;
        long j23;
        boolean z38;
        long j24;
        long j25;
        ObservableBoolean observableBoolean8;
        long j26;
        boolean z39;
        long j27;
        ObservableBoolean observableBoolean9;
        ObservableBoolean observableBoolean10;
        ObservableBoolean observableBoolean11;
        boolean z40;
        long j28;
        long j29;
        ObservableBoolean observableBoolean12;
        long j30;
        long j31;
        long j32;
        boolean z41;
        long j33;
        long j34;
        char c3;
        int i13;
        TextStyleV2 textStyleV3;
        long j35;
        long j36;
        boolean z42;
        int iF;
        long j37;
        TextColor textColor4;
        long j38;
        boolean z43;
        TextColor textColor5;
        long j39;
        long j40;
        ObservableBoolean observableBoolean13;
        boolean z44;
        long j41;
        Spanned spanned2;
        Spanned spanned3;
        String str4;
        ObservableField observableField;
        ObservableField observableField2;
        boolean z45;
        long j42;
        long j43;
        ObservableBoolean observableBoolean14;
        boolean z46;
        TextColor textColor6;
        long j44;
        ObservableField observableField3;
        Integer num;
        ObservableBoolean observableBoolean15;
        boolean z47;
        ObservableField observableField4;
        ObservableBoolean observableBoolean16;
        boolean z48;
        long j45;
        ObservableBoolean observableBoolean17;
        boolean z49;
        long j46;
        long j47;
        ObservableBoolean observableBoolean18;
        boolean z50;
        long j48;
        String str5;
        String strY;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
            j3 = this.N;
            this.N = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.e eVar2 = this.J;
        if ((262143 & j2) != 0) {
            if ((j2 & 131075) == 0) {
                z4 = false;
            } else {
                ObservableBoolean observableBoolean19 = eVar2 != null ? eVar2.f43419k : null;
                R(1, observableBoolean19);
                if (observableBoolean19 != null) {
                    z4 = observableBoolean19.b;
                } else {
                    z4 = false;
                }
            }
            long j49 = j2 & 131073;
            if (j49 != 0) {
                j4 = FileUtils.ONE_PB;
                Addon addon = eVar2 != null ? eVar2.f43414f : null;
                i2 = 1;
                if (addon != null) {
                    str5 = addon.mName;
                    strY = in.swiggy.android.dish.dishviewmodels.s.y(addon.mPrice / 100.0d);
                    strB = addon.b();
                } else {
                    str5 = null;
                    strY = null;
                    strB = null;
                }
                strTrim = str5 != null ? str5.trim() : null;
                string = this.D.getResources().getString(in.swiggy.android.dish.j.menu_price_content_description, strY);
                z6 = strTrim == null;
                if (j49 != 0) {
                    j3 |= z6 ? 8L : 4L;
                }
            } else {
                i2 = 1;
                j4 = FileUtils.ONE_PB;
                string = null;
                strTrim = null;
                strB = null;
                z6 = false;
            }
            if ((j2 & 131077) == 0) {
                textColor3 = null;
            } else {
                ObservableField observableField5 = eVar2 != null ? eVar2.w : null;
                R(2, observableField5);
                if (observableField5 != null) {
                    textColor3 = (TextColor) observableField5.e();
                } else {
                    textColor3 = null;
                }
            }
            if ((j2 & 131081) == 0) {
                str2 = null;
            } else {
                ObservableField observableField6 = eVar2 != null ? eVar2.o : null;
                R(3, observableField6);
                if (observableField6 != null) {
                    str2 = (String) observableField6.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 199185) != 0) {
                if (eVar2 != null) {
                    h1Var = this.L;
                    if (h1Var == null) {
                        h1Var = new h1(28);
                        this.L = h1Var;
                    }
                    h1Var.b = eVar2;
                    observableBoolean12 = eVar2.v;
                } else {
                    observableBoolean12 = null;
                    h1Var = null;
                }
                R(9, observableBoolean12);
                z5 = observableBoolean12 != null ? observableBoolean12.b : false;
                j30 = j2 & 207633;
                if (j30 != 0) {
                    if (eVar2 != null) {
                        observableBoolean18 = eVar2.r;
                    } else {
                        observableBoolean18 = null;
                    }
                    R(4, observableBoolean18);
                    if (observableBoolean18 != null) {
                        z50 = observableBoolean18.b;
                    } else {
                        z50 = false;
                    }
                    if (j30 != 0) {
                        if (z50) {
                            j48 = 2199023255552L;
                        } else {
                            j48 = FileUtils.ONE_TB;
                        }
                        z = z50;
                        j2 |= j48;
                    } else {
                        z = z50;
                        j2 = j2;
                    }
                } else {
                    z = false;
                }
                j31 = j2 & 198689;
                j32 = j2;
                if (j31 != 0) {
                    if (eVar2 != null) {
                        observableBoolean17 = eVar2.q;
                    } else {
                        observableBoolean17 = null;
                    }
                    R(5, observableBoolean17);
                    if (observableBoolean17 != null) {
                        z49 = observableBoolean17.b;
                    } else {
                        z49 = false;
                    }
                    if (j31 != 0) {
                        if (z49) {
                            j47 = 144115188075855872L;
                        } else {
                            j47 = 72057594037927936L;
                        }
                        j46 = j32 | j47;
                    } else {
                        j46 = j32;
                    }
                    if ((j46 & 133153) != 0) {
                        if (z49) {
                            j46 |= 576460752303423488L;
                        } else {
                            j46 |= 288230376151711744L;
                        }
                    }
                    long j50 = j46;
                    z41 = z49;
                    j2 = j50;
                } else {
                    z41 = false;
                }
                j33 = j2 & 131137;
                j34 = j2;
                if (j33 != 0) {
                    if (eVar2 != null) {
                        observableBoolean16 = eVar2.p;
                    } else {
                        observableBoolean16 = null;
                    }
                    R(6, observableBoolean16);
                    if (observableBoolean16 != null) {
                        z48 = observableBoolean16.b;
                    } else {
                        z48 = false;
                    }
                    if (j33 != 0) {
                        if (z48) {
                            j45 = 544;
                        } else {
                            j45 = 272;
                        }
                        j3 |= j45;
                    }
                    if (z48) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if (z48) {
                        c3 = 0;
                    } else {
                        c3 = 0;
                    }
                } else {
                    c3 = 0;
                    i13 = 0;
                }
                if ((j34 & 131201) != 0) {
                    c2 = c3;
                    if (eVar2 != null) {
                        observableField4 = eVar2.x;
                    } else {
                        observableField4 = null;
                    }
                    i4 = i13;
                    R(7, observableField4);
                    if (observableField4 != null) {
                        textStyleV3 = (TextStyleV2) observableField4.e();
                    }
                    j35 = j34 & 133889;
                    TextStyleV2 textStyleV4 = textStyleV3;
                    if (j35 != 0) {
                        if (eVar2 != null) {
                            observableBoolean15 = eVar2.n;
                        } else {
                            observableBoolean15 = null;
                        }
                        R(8, observableBoolean15);
                        if (observableBoolean15 != null) {
                            z47 = observableBoolean15.b;
                        } else {
                            z47 = false;
                        }
                        if (j35 != 0) {
                            if (z47) {
                                j34 |= 33554432;
                            } else {
                                j34 |= 16777216;
                            }
                        }
                        if ((j34 & 131841) != 0) {
                            if (z47) {
                                j34 |= 8796093022208L;
                            } else {
                                j34 |= 4398046511104L;
                            }
                        }
                        long j51 = j34;
                        observableBoolean2 = observableBoolean15;
                        z42 = z47;
                        j36 = j51;
                    } else {
                        j36 = j34;
                        z42 = false;
                        observableBoolean2 = null;
                    }
                    if ((j36 & 132097) != 0) {
                        if (eVar2 != null) {
                            observableField3 = eVar2.f43421m;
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
                    j37 = j36 & 135169;
                    i3 = iF;
                    if (j37 != 0) {
                        if (eVar2 != null) {
                            observableBoolean14 = eVar2.f43416h;
                        } else {
                            observableBoolean14 = null;
                        }
                        R(12, observableBoolean14);
                        if (observableBoolean14 != null) {
                            z46 = observableBoolean14.b;
                        } else {
                            z46 = false;
                        }
                        if (j37 != 0) {
                            if (z46) {
                                j44 = 562950087639040L;
                            } else {
                                j44 = 281475043819520L;
                            }
                            j36 |= j44;
                        }
                        if (z46) {
                            textColor6 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        } else {
                            textColor6 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        }
                        if (z46) {
                            textColor4 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                        } else {
                            textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        }
                        long j52 = j36;
                        z43 = z46;
                        textColor5 = textColor6;
                        j38 = j52;
                    } else {
                        textColor4 = null;
                        j38 = j36;
                        z43 = false;
                        textColor5 = null;
                    }
                    j39 = j38 & 141825;
                    j40 = j38;
                    if (j39 != 0) {
                        if (eVar2 != null) {
                            observableBoolean13 = eVar2.f43420l;
                        } else {
                            observableBoolean13 = null;
                        }
                        R(13, observableBoolean13);
                        if (observableBoolean13 != null) {
                            z45 = observableBoolean13.b;
                        } else {
                            z45 = false;
                        }
                        if (j39 != 0) {
                            if (z45) {
                                j43 = j40 | 2251799813685248L;
                            } else {
                                j43 = j40 | j4;
                            }
                            j42 = j43;
                        } else {
                            j42 = j40;
                        }
                        z44 = z45;
                        j38 = j42;
                    } else {
                        observableBoolean13 = null;
                        z44 = false;
                    }
                    if ((j38 & 147457) != 0) {
                        j41 = j38;
                        if (eVar2 != null) {
                            observableField2 = eVar2.f43418j;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                            spanned2 = (Spanned) observableField2.e();
                        }
                        if ((j41 & 163841) != 0) {
                            if (eVar2 != null) {
                                observableField = eVar2.f43417i;
                            } else {
                                observableField = null;
                            }
                            spanned3 = spanned2;
                            R(15, observableField);
                            if (observableField != null) {
                                str4 = (String) observableField.e();
                            }
                            if ((j41 & 196609) != 0) {
                                if (eVar2 != null) {
                                    observableBoolean = eVar2.f43415g;
                                } else {
                                    observableBoolean = null;
                                }
                                R(16, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z51 = z43;
                                    z7 = observableBoolean.b;
                                    z3 = z51;
                                    textColor = textColor5;
                                } else {
                                    textColor = textColor5;
                                    z3 = z43;
                                    z7 = false;
                                }
                            } else {
                                str2 = str2;
                                strB = strB;
                                h1Var = h1Var;
                                i4 = i4;
                                textColor3 = textColor3;
                                string = string;
                                strTrim = strTrim;
                                z = z;
                                i3 = i3;
                                z4 = z4;
                                z5 = z5;
                                observableBoolean2 = observableBoolean2;
                                z3 = z43;
                                textColor = textColor5;
                                z7 = false;
                                observableBoolean = null;
                            }
                            textStyleV2 = textStyleV4;
                            boolean z52 = z41;
                            observableBoolean4 = observableBoolean12;
                            textColor2 = textColor4;
                            z8 = z42;
                            j6 = j41;
                            observableBoolean3 = observableBoolean13;
                            str = str4;
                            long j53 = j3;
                            z2 = z52;
                            spanned = spanned3;
                            z9 = z44;
                            j5 = j53;
                        } else {
                            spanned3 = spanned2;
                        }
                        str4 = null;
                        if ((j41 & 196609) != 0) {
                            if (eVar2 != null) {
                                observableBoolean = eVar2.f43415g;
                            } else {
                                observableBoolean = null;
                            }
                            R(16, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z53 = z43;
                                z7 = observableBoolean.b;
                                z3 = z53;
                                textColor = textColor5;
                            } else {
                                textColor = textColor5;
                                z3 = z43;
                                z7 = false;
                            }
                        } else {
                            str2 = str2;
                            strB = strB;
                            h1Var = h1Var;
                            i4 = i4;
                            textColor3 = textColor3;
                            string = string;
                            strTrim = strTrim;
                            z = z;
                            i3 = i3;
                            z4 = z4;
                            z5 = z5;
                            observableBoolean2 = observableBoolean2;
                            z3 = z43;
                            textColor = textColor5;
                            z7 = false;
                            observableBoolean = null;
                        }
                        textStyleV2 = textStyleV4;
                        boolean z54 = z41;
                        observableBoolean4 = observableBoolean12;
                        textColor2 = textColor4;
                        z8 = z42;
                        j6 = j41;
                        observableBoolean3 = observableBoolean13;
                        str = str4;
                        long j54 = j3;
                        z2 = z54;
                        spanned = spanned3;
                        z9 = z44;
                        j5 = j54;
                    } else {
                        j41 = j38;
                    }
                    spanned2 = null;
                    if ((j41 & 163841) != 0) {
                        if (eVar2 != null) {
                            observableField = eVar2.f43417i;
                        } else {
                            observableField = null;
                        }
                        spanned3 = spanned2;
                        R(15, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                        if ((j41 & 196609) != 0) {
                            if (eVar2 != null) {
                                observableBoolean = eVar2.f43415g;
                            } else {
                                observableBoolean = null;
                            }
                            R(16, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z55 = z43;
                                z7 = observableBoolean.b;
                                z3 = z55;
                                textColor = textColor5;
                            } else {
                                textColor = textColor5;
                                z3 = z43;
                                z7 = false;
                            }
                        } else {
                            str2 = str2;
                            strB = strB;
                            h1Var = h1Var;
                            i4 = i4;
                            textColor3 = textColor3;
                            string = string;
                            strTrim = strTrim;
                            z = z;
                            i3 = i3;
                            z4 = z4;
                            z5 = z5;
                            observableBoolean2 = observableBoolean2;
                            z3 = z43;
                            textColor = textColor5;
                            z7 = false;
                            observableBoolean = null;
                        }
                        textStyleV2 = textStyleV4;
                        boolean z56 = z41;
                        observableBoolean4 = observableBoolean12;
                        textColor2 = textColor4;
                        z8 = z42;
                        j6 = j41;
                        observableBoolean3 = observableBoolean13;
                        str = str4;
                        long j55 = j3;
                        z2 = z56;
                        spanned = spanned3;
                        z9 = z44;
                        j5 = j55;
                    } else {
                        spanned3 = spanned2;
                    }
                    str4 = null;
                    if ((j41 & 196609) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f43415g;
                        } else {
                            observableBoolean = null;
                        }
                        R(16, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z57 = z43;
                            z7 = observableBoolean.b;
                            z3 = z57;
                            textColor = textColor5;
                        } else {
                            textColor = textColor5;
                            z3 = z43;
                            z7 = false;
                        }
                    } else {
                        str2 = str2;
                        strB = strB;
                        h1Var = h1Var;
                        i4 = i4;
                        textColor3 = textColor3;
                        string = string;
                        strTrim = strTrim;
                        z = z;
                        i3 = i3;
                        z4 = z4;
                        z5 = z5;
                        observableBoolean2 = observableBoolean2;
                        z3 = z43;
                        textColor = textColor5;
                        z7 = false;
                        observableBoolean = null;
                    }
                    textStyleV2 = textStyleV4;
                    boolean z58 = z41;
                    observableBoolean4 = observableBoolean12;
                    textColor2 = textColor4;
                    z8 = z42;
                    j6 = j41;
                    observableBoolean3 = observableBoolean13;
                    str = str4;
                    long j56 = j3;
                    z2 = z58;
                    spanned = spanned3;
                    z9 = z44;
                    j5 = j56;
                } else {
                    c2 = c3;
                    i4 = i13;
                }
                textStyleV3 = null;
                j35 = j34 & 133889;
                TextStyleV2 textStyleV5 = textStyleV3;
                if (j35 != 0) {
                    if (eVar2 != null) {
                        observableBoolean15 = eVar2.n;
                    } else {
                        observableBoolean15 = null;
                    }
                    R(8, observableBoolean15);
                    if (observableBoolean15 != null) {
                        z47 = observableBoolean15.b;
                    } else {
                        z47 = false;
                    }
                    if (j35 != 0) {
                        if (z47) {
                            j34 |= 33554432;
                        } else {
                            j34 |= 16777216;
                        }
                    }
                    if ((j34 & 131841) != 0) {
                        if (z47) {
                            j34 |= 8796093022208L;
                        } else {
                            j34 |= 4398046511104L;
                        }
                    }
                    long j57 = j34;
                    observableBoolean2 = observableBoolean15;
                    z42 = z47;
                    j36 = j57;
                } else {
                    j36 = j34;
                    z42 = false;
                    observableBoolean2 = null;
                }
                if ((j36 & 132097) != 0) {
                    if (eVar2 != null) {
                        observableField3 = eVar2.f43421m;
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
                j37 = j36 & 135169;
                i3 = iF;
                if (j37 != 0) {
                    if (eVar2 != null) {
                        observableBoolean14 = eVar2.f43416h;
                    } else {
                        observableBoolean14 = null;
                    }
                    R(12, observableBoolean14);
                    if (observableBoolean14 != null) {
                        z46 = observableBoolean14.b;
                    } else {
                        z46 = false;
                    }
                    if (j37 != 0) {
                        if (z46) {
                            j44 = 562950087639040L;
                        } else {
                            j44 = 281475043819520L;
                        }
                        j36 |= j44;
                    }
                    if (z46) {
                        textColor6 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    } else {
                        textColor6 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    if (z46) {
                        textColor4 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    } else {
                        textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    long j58 = j36;
                    z43 = z46;
                    textColor5 = textColor6;
                    j38 = j58;
                } else {
                    textColor4 = null;
                    j38 = j36;
                    z43 = false;
                    textColor5 = null;
                }
                j39 = j38 & 141825;
                j40 = j38;
                if (j39 != 0) {
                    if (eVar2 != null) {
                        observableBoolean13 = eVar2.f43420l;
                    } else {
                        observableBoolean13 = null;
                    }
                    R(13, observableBoolean13);
                    if (observableBoolean13 != null) {
                        z45 = observableBoolean13.b;
                    } else {
                        z45 = false;
                    }
                    if (j39 != 0) {
                        if (z45) {
                            j43 = j40 | 2251799813685248L;
                        } else {
                            j43 = j40 | j4;
                        }
                        j42 = j43;
                    } else {
                        j42 = j40;
                    }
                    z44 = z45;
                    j38 = j42;
                } else {
                    observableBoolean13 = null;
                    z44 = false;
                }
                if ((j38 & 147457) != 0) {
                    j41 = j38;
                    if (eVar2 != null) {
                        observableField2 = eVar2.f43418j;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        spanned2 = (Spanned) observableField2.e();
                    }
                    if ((j41 & 163841) != 0) {
                        if (eVar2 != null) {
                            observableField = eVar2.f43417i;
                        } else {
                            observableField = null;
                        }
                        spanned3 = spanned2;
                        R(15, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                        if ((j41 & 196609) != 0) {
                            if (eVar2 != null) {
                                observableBoolean = eVar2.f43415g;
                            } else {
                                observableBoolean = null;
                            }
                            R(16, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z59 = z43;
                                z7 = observableBoolean.b;
                                z3 = z59;
                                textColor = textColor5;
                            } else {
                                textColor = textColor5;
                                z3 = z43;
                                z7 = false;
                            }
                        } else {
                            str2 = str2;
                            strB = strB;
                            h1Var = h1Var;
                            i4 = i4;
                            textColor3 = textColor3;
                            string = string;
                            strTrim = strTrim;
                            z = z;
                            i3 = i3;
                            z4 = z4;
                            z5 = z5;
                            observableBoolean2 = observableBoolean2;
                            z3 = z43;
                            textColor = textColor5;
                            z7 = false;
                            observableBoolean = null;
                        }
                        textStyleV2 = textStyleV5;
                        boolean z510 = z41;
                        observableBoolean4 = observableBoolean12;
                        textColor2 = textColor4;
                        z8 = z42;
                        j6 = j41;
                        observableBoolean3 = observableBoolean13;
                        str = str4;
                        long j59 = j3;
                        z2 = z510;
                        spanned = spanned3;
                        z9 = z44;
                        j5 = j59;
                    } else {
                        spanned3 = spanned2;
                    }
                    str4 = null;
                    if ((j41 & 196609) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f43415g;
                        } else {
                            observableBoolean = null;
                        }
                        R(16, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z511 = z43;
                            z7 = observableBoolean.b;
                            z3 = z511;
                            textColor = textColor5;
                        } else {
                            textColor = textColor5;
                            z3 = z43;
                            z7 = false;
                        }
                    } else {
                        str2 = str2;
                        strB = strB;
                        h1Var = h1Var;
                        i4 = i4;
                        textColor3 = textColor3;
                        string = string;
                        strTrim = strTrim;
                        z = z;
                        i3 = i3;
                        z4 = z4;
                        z5 = z5;
                        observableBoolean2 = observableBoolean2;
                        z3 = z43;
                        textColor = textColor5;
                        z7 = false;
                        observableBoolean = null;
                    }
                    textStyleV2 = textStyleV5;
                    boolean z512 = z41;
                    observableBoolean4 = observableBoolean12;
                    textColor2 = textColor4;
                    z8 = z42;
                    j6 = j41;
                    observableBoolean3 = observableBoolean13;
                    str = str4;
                    long j510 = j3;
                    z2 = z512;
                    spanned = spanned3;
                    z9 = z44;
                    j5 = j510;
                } else {
                    j41 = j38;
                }
                spanned2 = null;
                if ((j41 & 163841) != 0) {
                    if (eVar2 != null) {
                        observableField = eVar2.f43417i;
                    } else {
                        observableField = null;
                    }
                    spanned3 = spanned2;
                    R(15, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                    if ((j41 & 196609) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f43415g;
                        } else {
                            observableBoolean = null;
                        }
                        R(16, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z513 = z43;
                            z7 = observableBoolean.b;
                            z3 = z513;
                            textColor = textColor5;
                        } else {
                            textColor = textColor5;
                            z3 = z43;
                            z7 = false;
                        }
                    } else {
                        str2 = str2;
                        strB = strB;
                        h1Var = h1Var;
                        i4 = i4;
                        textColor3 = textColor3;
                        string = string;
                        strTrim = strTrim;
                        z = z;
                        i3 = i3;
                        z4 = z4;
                        z5 = z5;
                        observableBoolean2 = observableBoolean2;
                        z3 = z43;
                        textColor = textColor5;
                        z7 = false;
                        observableBoolean = null;
                    }
                    textStyleV2 = textStyleV5;
                    boolean z514 = z41;
                    observableBoolean4 = observableBoolean12;
                    textColor2 = textColor4;
                    z8 = z42;
                    j6 = j41;
                    observableBoolean3 = observableBoolean13;
                    str = str4;
                    long j511 = j3;
                    z2 = z514;
                    spanned = spanned3;
                    z9 = z44;
                    j5 = j511;
                } else {
                    spanned3 = spanned2;
                }
                str4 = null;
                if ((j41 & 196609) != 0) {
                    if (eVar2 != null) {
                        observableBoolean = eVar2.f43415g;
                    } else {
                        observableBoolean = null;
                    }
                    R(16, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z515 = z43;
                        z7 = observableBoolean.b;
                        z3 = z515;
                        textColor = textColor5;
                    } else {
                        textColor = textColor5;
                        z3 = z43;
                        z7 = false;
                    }
                } else {
                    str2 = str2;
                    strB = strB;
                    h1Var = h1Var;
                    i4 = i4;
                    textColor3 = textColor3;
                    string = string;
                    strTrim = strTrim;
                    z = z;
                    i3 = i3;
                    z4 = z4;
                    z5 = z5;
                    observableBoolean2 = observableBoolean2;
                    z3 = z43;
                    textColor = textColor5;
                    z7 = false;
                    observableBoolean = null;
                }
                textStyleV2 = textStyleV5;
                boolean z516 = z41;
                observableBoolean4 = observableBoolean12;
                textColor2 = textColor4;
                z8 = z42;
                j6 = j41;
                observableBoolean3 = observableBoolean13;
                str = str4;
                long j512 = j3;
                z2 = z516;
                spanned = spanned3;
                z9 = z44;
                j5 = j512;
            } else {
                observableBoolean12 = null;
                h1Var = null;
            }
            j30 = j2 & 207633;
            if (j30 != 0) {
                if (eVar2 != null) {
                    observableBoolean18 = eVar2.r;
                } else {
                    observableBoolean18 = null;
                }
                R(4, observableBoolean18);
                if (observableBoolean18 != null) {
                    z50 = observableBoolean18.b;
                } else {
                    z50 = false;
                }
                if (j30 != 0) {
                    if (z50) {
                        j48 = 2199023255552L;
                    } else {
                        j48 = FileUtils.ONE_TB;
                    }
                    z = z50;
                    j2 |= j48;
                } else {
                    z = z50;
                    j2 = j2;
                }
            } else {
                z = false;
            }
            j31 = j2 & 198689;
            j32 = j2;
            if (j31 != 0) {
                if (eVar2 != null) {
                    observableBoolean17 = eVar2.q;
                } else {
                    observableBoolean17 = null;
                }
                R(5, observableBoolean17);
                if (observableBoolean17 != null) {
                    z49 = observableBoolean17.b;
                } else {
                    z49 = false;
                }
                if (j31 != 0) {
                    if (z49) {
                        j47 = 144115188075855872L;
                    } else {
                        j47 = 72057594037927936L;
                    }
                    j46 = j32 | j47;
                } else {
                    j46 = j32;
                }
                if ((j46 & 133153) != 0) {
                    if (z49) {
                        j46 |= 576460752303423488L;
                    } else {
                        j46 |= 288230376151711744L;
                    }
                }
                long j513 = j46;
                z41 = z49;
                j2 = j513;
            } else {
                z41 = false;
            }
            j33 = j2 & 131137;
            j34 = j2;
            if (j33 != 0) {
                if (eVar2 != null) {
                    observableBoolean16 = eVar2.p;
                } else {
                    observableBoolean16 = null;
                }
                R(6, observableBoolean16);
                if (observableBoolean16 != null) {
                    z48 = observableBoolean16.b;
                } else {
                    z48 = false;
                }
                if (j33 != 0) {
                    if (z48) {
                        j45 = 544;
                    } else {
                        j45 = 272;
                    }
                    j3 |= j45;
                }
                if (z48) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                if (z48) {
                    c3 = 0;
                } else {
                    c3 = 0;
                }
            } else {
                c3 = 0;
                i13 = 0;
            }
            if ((j34 & 131201) != 0) {
                c2 = c3;
                if (eVar2 != null) {
                    observableField4 = eVar2.x;
                } else {
                    observableField4 = null;
                }
                i4 = i13;
                R(7, observableField4);
                if (observableField4 != null) {
                    textStyleV3 = (TextStyleV2) observableField4.e();
                }
                j35 = j34 & 133889;
                TextStyleV2 textStyleV6 = textStyleV3;
                if (j35 != 0) {
                    if (eVar2 != null) {
                        observableBoolean15 = eVar2.n;
                    } else {
                        observableBoolean15 = null;
                    }
                    R(8, observableBoolean15);
                    if (observableBoolean15 != null) {
                        z47 = observableBoolean15.b;
                    } else {
                        z47 = false;
                    }
                    if (j35 != 0) {
                        if (z47) {
                            j34 |= 33554432;
                        } else {
                            j34 |= 16777216;
                        }
                    }
                    if ((j34 & 131841) != 0) {
                        if (z47) {
                            j34 |= 8796093022208L;
                        } else {
                            j34 |= 4398046511104L;
                        }
                    }
                    long j514 = j34;
                    observableBoolean2 = observableBoolean15;
                    z42 = z47;
                    j36 = j514;
                } else {
                    j36 = j34;
                    z42 = false;
                    observableBoolean2 = null;
                }
                if ((j36 & 132097) != 0) {
                    if (eVar2 != null) {
                        observableField3 = eVar2.f43421m;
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
                j37 = j36 & 135169;
                i3 = iF;
                if (j37 != 0) {
                    if (eVar2 != null) {
                        observableBoolean14 = eVar2.f43416h;
                    } else {
                        observableBoolean14 = null;
                    }
                    R(12, observableBoolean14);
                    if (observableBoolean14 != null) {
                        z46 = observableBoolean14.b;
                    } else {
                        z46 = false;
                    }
                    if (j37 != 0) {
                        if (z46) {
                            j44 = 562950087639040L;
                        } else {
                            j44 = 281475043819520L;
                        }
                        j36 |= j44;
                    }
                    if (z46) {
                        textColor6 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    } else {
                        textColor6 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    if (z46) {
                        textColor4 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    } else {
                        textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    long j515 = j36;
                    z43 = z46;
                    textColor5 = textColor6;
                    j38 = j515;
                } else {
                    textColor4 = null;
                    j38 = j36;
                    z43 = false;
                    textColor5 = null;
                }
                j39 = j38 & 141825;
                j40 = j38;
                if (j39 != 0) {
                    if (eVar2 != null) {
                        observableBoolean13 = eVar2.f43420l;
                    } else {
                        observableBoolean13 = null;
                    }
                    R(13, observableBoolean13);
                    if (observableBoolean13 != null) {
                        z45 = observableBoolean13.b;
                    } else {
                        z45 = false;
                    }
                    if (j39 != 0) {
                        if (z45) {
                            j43 = j40 | 2251799813685248L;
                        } else {
                            j43 = j40 | j4;
                        }
                        j42 = j43;
                    } else {
                        j42 = j40;
                    }
                    z44 = z45;
                    j38 = j42;
                } else {
                    observableBoolean13 = null;
                    z44 = false;
                }
                if ((j38 & 147457) != 0) {
                    j41 = j38;
                    if (eVar2 != null) {
                        observableField2 = eVar2.f43418j;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                        spanned2 = (Spanned) observableField2.e();
                    }
                    if ((j41 & 163841) != 0) {
                        if (eVar2 != null) {
                            observableField = eVar2.f43417i;
                        } else {
                            observableField = null;
                        }
                        spanned3 = spanned2;
                        R(15, observableField);
                        if (observableField != null) {
                            str4 = (String) observableField.e();
                        }
                        if ((j41 & 196609) != 0) {
                            if (eVar2 != null) {
                                observableBoolean = eVar2.f43415g;
                            } else {
                                observableBoolean = null;
                            }
                            R(16, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z517 = z43;
                                z7 = observableBoolean.b;
                                z3 = z517;
                                textColor = textColor5;
                            } else {
                                textColor = textColor5;
                                z3 = z43;
                                z7 = false;
                            }
                        } else {
                            str2 = str2;
                            strB = strB;
                            h1Var = h1Var;
                            i4 = i4;
                            textColor3 = textColor3;
                            string = string;
                            strTrim = strTrim;
                            z = z;
                            i3 = i3;
                            z4 = z4;
                            z5 = z5;
                            observableBoolean2 = observableBoolean2;
                            z3 = z43;
                            textColor = textColor5;
                            z7 = false;
                            observableBoolean = null;
                        }
                        textStyleV2 = textStyleV6;
                        boolean z518 = z41;
                        observableBoolean4 = observableBoolean12;
                        textColor2 = textColor4;
                        z8 = z42;
                        j6 = j41;
                        observableBoolean3 = observableBoolean13;
                        str = str4;
                        long j516 = j3;
                        z2 = z518;
                        spanned = spanned3;
                        z9 = z44;
                        j5 = j516;
                    } else {
                        spanned3 = spanned2;
                    }
                    str4 = null;
                    if ((j41 & 196609) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f43415g;
                        } else {
                            observableBoolean = null;
                        }
                        R(16, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z519 = z43;
                            z7 = observableBoolean.b;
                            z3 = z519;
                            textColor = textColor5;
                        } else {
                            textColor = textColor5;
                            z3 = z43;
                            z7 = false;
                        }
                    } else {
                        str2 = str2;
                        strB = strB;
                        h1Var = h1Var;
                        i4 = i4;
                        textColor3 = textColor3;
                        string = string;
                        strTrim = strTrim;
                        z = z;
                        i3 = i3;
                        z4 = z4;
                        z5 = z5;
                        observableBoolean2 = observableBoolean2;
                        z3 = z43;
                        textColor = textColor5;
                        z7 = false;
                        observableBoolean = null;
                    }
                    textStyleV2 = textStyleV6;
                    boolean z5110 = z41;
                    observableBoolean4 = observableBoolean12;
                    textColor2 = textColor4;
                    z8 = z42;
                    j6 = j41;
                    observableBoolean3 = observableBoolean13;
                    str = str4;
                    long j517 = j3;
                    z2 = z5110;
                    spanned = spanned3;
                    z9 = z44;
                    j5 = j517;
                } else {
                    j41 = j38;
                }
                spanned2 = null;
                if ((j41 & 163841) != 0) {
                    if (eVar2 != null) {
                        observableField = eVar2.f43417i;
                    } else {
                        observableField = null;
                    }
                    spanned3 = spanned2;
                    R(15, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                    if ((j41 & 196609) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f43415g;
                        } else {
                            observableBoolean = null;
                        }
                        R(16, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z5111 = z43;
                            z7 = observableBoolean.b;
                            z3 = z5111;
                            textColor = textColor5;
                        } else {
                            textColor = textColor5;
                            z3 = z43;
                            z7 = false;
                        }
                    } else {
                        str2 = str2;
                        strB = strB;
                        h1Var = h1Var;
                        i4 = i4;
                        textColor3 = textColor3;
                        string = string;
                        strTrim = strTrim;
                        z = z;
                        i3 = i3;
                        z4 = z4;
                        z5 = z5;
                        observableBoolean2 = observableBoolean2;
                        z3 = z43;
                        textColor = textColor5;
                        z7 = false;
                        observableBoolean = null;
                    }
                    textStyleV2 = textStyleV6;
                    boolean z5112 = z41;
                    observableBoolean4 = observableBoolean12;
                    textColor2 = textColor4;
                    z8 = z42;
                    j6 = j41;
                    observableBoolean3 = observableBoolean13;
                    str = str4;
                    long j518 = j3;
                    z2 = z5112;
                    spanned = spanned3;
                    z9 = z44;
                    j5 = j518;
                } else {
                    spanned3 = spanned2;
                }
                str4 = null;
                if ((j41 & 196609) != 0) {
                    if (eVar2 != null) {
                        observableBoolean = eVar2.f43415g;
                    } else {
                        observableBoolean = null;
                    }
                    R(16, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z5113 = z43;
                        z7 = observableBoolean.b;
                        z3 = z5113;
                        textColor = textColor5;
                    } else {
                        textColor = textColor5;
                        z3 = z43;
                        z7 = false;
                    }
                } else {
                    str2 = str2;
                    strB = strB;
                    h1Var = h1Var;
                    i4 = i4;
                    textColor3 = textColor3;
                    string = string;
                    strTrim = strTrim;
                    z = z;
                    i3 = i3;
                    z4 = z4;
                    z5 = z5;
                    observableBoolean2 = observableBoolean2;
                    z3 = z43;
                    textColor = textColor5;
                    z7 = false;
                    observableBoolean = null;
                }
                textStyleV2 = textStyleV6;
                boolean z5114 = z41;
                observableBoolean4 = observableBoolean12;
                textColor2 = textColor4;
                z8 = z42;
                j6 = j41;
                observableBoolean3 = observableBoolean13;
                str = str4;
                long j519 = j3;
                z2 = z5114;
                spanned = spanned3;
                z9 = z44;
                j5 = j519;
            } else {
                c2 = c3;
                i4 = i13;
            }
            textStyleV3 = null;
            j35 = j34 & 133889;
            TextStyleV2 textStyleV7 = textStyleV3;
            if (j35 != 0) {
                if (eVar2 != null) {
                    observableBoolean15 = eVar2.n;
                } else {
                    observableBoolean15 = null;
                }
                R(8, observableBoolean15);
                if (observableBoolean15 != null) {
                    z47 = observableBoolean15.b;
                } else {
                    z47 = false;
                }
                if (j35 != 0) {
                    if (z47) {
                        j34 |= 33554432;
                    } else {
                        j34 |= 16777216;
                    }
                }
                if ((j34 & 131841) != 0) {
                    if (z47) {
                        j34 |= 8796093022208L;
                    } else {
                        j34 |= 4398046511104L;
                    }
                }
                long j5110 = j34;
                observableBoolean2 = observableBoolean15;
                z42 = z47;
                j36 = j5110;
            } else {
                j36 = j34;
                z42 = false;
                observableBoolean2 = null;
            }
            if ((j36 & 132097) != 0) {
                if (eVar2 != null) {
                    observableField3 = eVar2.f43421m;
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
            j37 = j36 & 135169;
            i3 = iF;
            if (j37 != 0) {
                if (eVar2 != null) {
                    observableBoolean14 = eVar2.f43416h;
                } else {
                    observableBoolean14 = null;
                }
                R(12, observableBoolean14);
                if (observableBoolean14 != null) {
                    z46 = observableBoolean14.b;
                } else {
                    z46 = false;
                }
                if (j37 != 0) {
                    if (z46) {
                        j44 = 562950087639040L;
                    } else {
                        j44 = 281475043819520L;
                    }
                    j36 |= j44;
                }
                if (z46) {
                    textColor6 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                } else {
                    textColor6 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                if (z46) {
                    textColor4 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                } else {
                    textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                long j5111 = j36;
                z43 = z46;
                textColor5 = textColor6;
                j38 = j5111;
            } else {
                textColor4 = null;
                j38 = j36;
                z43 = false;
                textColor5 = null;
            }
            j39 = j38 & 141825;
            j40 = j38;
            if (j39 != 0) {
                if (eVar2 != null) {
                    observableBoolean13 = eVar2.f43420l;
                } else {
                    observableBoolean13 = null;
                }
                R(13, observableBoolean13);
                if (observableBoolean13 != null) {
                    z45 = observableBoolean13.b;
                } else {
                    z45 = false;
                }
                if (j39 != 0) {
                    if (z45) {
                        j43 = j40 | 2251799813685248L;
                    } else {
                        j43 = j40 | j4;
                    }
                    j42 = j43;
                } else {
                    j42 = j40;
                }
                z44 = z45;
                j38 = j42;
            } else {
                observableBoolean13 = null;
                z44 = false;
            }
            if ((j38 & 147457) != 0) {
                j41 = j38;
                if (eVar2 != null) {
                    observableField2 = eVar2.f43418j;
                } else {
                    observableField2 = null;
                }
                R(14, observableField2);
                if (observableField2 != null) {
                    spanned2 = (Spanned) observableField2.e();
                }
                if ((j41 & 163841) != 0) {
                    if (eVar2 != null) {
                        observableField = eVar2.f43417i;
                    } else {
                        observableField = null;
                    }
                    spanned3 = spanned2;
                    R(15, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                    if ((j41 & 196609) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f43415g;
                        } else {
                            observableBoolean = null;
                        }
                        R(16, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z5115 = z43;
                            z7 = observableBoolean.b;
                            z3 = z5115;
                            textColor = textColor5;
                        } else {
                            textColor = textColor5;
                            z3 = z43;
                            z7 = false;
                        }
                    } else {
                        str2 = str2;
                        strB = strB;
                        h1Var = h1Var;
                        i4 = i4;
                        textColor3 = textColor3;
                        string = string;
                        strTrim = strTrim;
                        z = z;
                        i3 = i3;
                        z4 = z4;
                        z5 = z5;
                        observableBoolean2 = observableBoolean2;
                        z3 = z43;
                        textColor = textColor5;
                        z7 = false;
                        observableBoolean = null;
                    }
                    textStyleV2 = textStyleV7;
                    boolean z5116 = z41;
                    observableBoolean4 = observableBoolean12;
                    textColor2 = textColor4;
                    z8 = z42;
                    j6 = j41;
                    observableBoolean3 = observableBoolean13;
                    str = str4;
                    long j5112 = j3;
                    z2 = z5116;
                    spanned = spanned3;
                    z9 = z44;
                    j5 = j5112;
                } else {
                    spanned3 = spanned2;
                }
                str4 = null;
                if ((j41 & 196609) != 0) {
                    if (eVar2 != null) {
                        observableBoolean = eVar2.f43415g;
                    } else {
                        observableBoolean = null;
                    }
                    R(16, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z5117 = z43;
                        z7 = observableBoolean.b;
                        z3 = z5117;
                        textColor = textColor5;
                    } else {
                        textColor = textColor5;
                        z3 = z43;
                        z7 = false;
                    }
                } else {
                    str2 = str2;
                    strB = strB;
                    h1Var = h1Var;
                    i4 = i4;
                    textColor3 = textColor3;
                    string = string;
                    strTrim = strTrim;
                    z = z;
                    i3 = i3;
                    z4 = z4;
                    z5 = z5;
                    observableBoolean2 = observableBoolean2;
                    z3 = z43;
                    textColor = textColor5;
                    z7 = false;
                    observableBoolean = null;
                }
                textStyleV2 = textStyleV7;
                boolean z5118 = z41;
                observableBoolean4 = observableBoolean12;
                textColor2 = textColor4;
                z8 = z42;
                j6 = j41;
                observableBoolean3 = observableBoolean13;
                str = str4;
                long j5113 = j3;
                z2 = z5118;
                spanned = spanned3;
                z9 = z44;
                j5 = j5113;
            } else {
                j41 = j38;
            }
            spanned2 = null;
            if ((j41 & 163841) != 0) {
                if (eVar2 != null) {
                    observableField = eVar2.f43417i;
                } else {
                    observableField = null;
                }
                spanned3 = spanned2;
                R(15, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                }
                if ((j41 & 196609) != 0) {
                    if (eVar2 != null) {
                        observableBoolean = eVar2.f43415g;
                    } else {
                        observableBoolean = null;
                    }
                    R(16, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z5119 = z43;
                        z7 = observableBoolean.b;
                        z3 = z5119;
                        textColor = textColor5;
                    } else {
                        textColor = textColor5;
                        z3 = z43;
                        z7 = false;
                    }
                } else {
                    str2 = str2;
                    strB = strB;
                    h1Var = h1Var;
                    i4 = i4;
                    textColor3 = textColor3;
                    string = string;
                    strTrim = strTrim;
                    z = z;
                    i3 = i3;
                    z4 = z4;
                    z5 = z5;
                    observableBoolean2 = observableBoolean2;
                    z3 = z43;
                    textColor = textColor5;
                    z7 = false;
                    observableBoolean = null;
                }
                textStyleV2 = textStyleV7;
                boolean z51110 = z41;
                observableBoolean4 = observableBoolean12;
                textColor2 = textColor4;
                z8 = z42;
                j6 = j41;
                observableBoolean3 = observableBoolean13;
                str = str4;
                long j5114 = j3;
                z2 = z51110;
                spanned = spanned3;
                z9 = z44;
                j5 = j5114;
            } else {
                spanned3 = spanned2;
            }
            str4 = null;
            if ((j41 & 196609) != 0) {
                if (eVar2 != null) {
                    observableBoolean = eVar2.f43415g;
                } else {
                    observableBoolean = null;
                }
                R(16, observableBoolean);
                if (observableBoolean != null) {
                    boolean z51111 = z43;
                    z7 = observableBoolean.b;
                    z3 = z51111;
                    textColor = textColor5;
                } else {
                    textColor = textColor5;
                    z3 = z43;
                    z7 = false;
                }
            } else {
                str2 = str2;
                strB = strB;
                h1Var = h1Var;
                i4 = i4;
                textColor3 = textColor3;
                string = string;
                strTrim = strTrim;
                z = z;
                i3 = i3;
                z4 = z4;
                z5 = z5;
                observableBoolean2 = observableBoolean2;
                z3 = z43;
                textColor = textColor5;
                z7 = false;
                observableBoolean = null;
            }
            textStyleV2 = textStyleV7;
            boolean z51112 = z41;
            observableBoolean4 = observableBoolean12;
            textColor2 = textColor4;
            z8 = z42;
            j6 = j41;
            observableBoolean3 = observableBoolean13;
            str = str4;
            long j5115 = j3;
            z2 = z51112;
            spanned = spanned3;
            z9 = z44;
            j5 = j5115;
        } else {
            i2 = 1;
            j4 = FileUtils.ONE_PB;
            j5 = j3;
            strB = null;
            h1Var = null;
            spanned = null;
            string = null;
            textColor = null;
            textColor2 = null;
            textStyleV2 = null;
            textColor3 = null;
            observableBoolean = null;
            observableBoolean2 = null;
            str = null;
            observableBoolean3 = null;
            str2 = null;
            j6 = j2;
            z = false;
            i3 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            i4 = 0;
            c2 = 0;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            observableBoolean4 = null;
            strTrim = null;
        }
        TextStyleV2 textStyleV8 = textStyleV2;
        if ((j6 & 576460752303423488L) != 0) {
            observableBoolean5 = eVar2 != null ? eVar2.u : null;
            R(11, observableBoolean5);
            z10 = observableBoolean5 != null ? observableBoolean5.b : false;
            z11 = !z10;
        } else {
            observableBoolean5 = null;
            z10 = false;
            z11 = false;
        }
        if ((j6 & 131073) != 0) {
            if (z6) {
                strTrim = "";
            }
            str3 = strTrim;
        } else {
            str3 = null;
        }
        if ((j6 & 144117387099111424L) != 0) {
            z12 = z10;
            ObservableBoolean observableBoolean20 = eVar2 != null ? eVar2.f43415g : observableBoolean;
            i5 = i4;
            R(16, observableBoolean20);
            if (observableBoolean20 != null) {
                z13 = observableBoolean20.b;
            }
            if ((j6 & 207633) != 0) {
                if (z) {
                    z14 = z13;
                } else {
                    z14 = false;
                }
                if ((j6 & 199185) != 0) {
                    if (z14) {
                        j29 = 524288;
                    } else {
                        j29 = 262144;
                    }
                    j6 |= j29;
                }
                if ((j6 & 207377) != 0) {
                    if (z14) {
                        j6 |= 2097152;
                    } else {
                        j6 |= FileUtils.ONE_MB;
                    }
                }
                if ((j6 & 199441) != 0) {
                    if (z14) {
                        j5 |= 2;
                    } else {
                        j5 |= 1;
                    }
                }
            } else {
                z14 = false;
            }
            j7 = j6 & 198689;
            if (j7 != 0) {
                if (z2) {
                    z15 = z13;
                } else {
                    z15 = false;
                }
                if (j7 != 0) {
                    if (z15) {
                        j28 = 8589934592L;
                    } else {
                        j28 = 4294967296L;
                    }
                    j6 |= j28;
                }
            } else {
                z15 = false;
            }
            if ((j6 & 133153) != 0) {
                if (z2) {
                    z40 = z11;
                } else {
                    z40 = false;
                }
                z16 = z40;
            } else {
                z16 = false;
            }
            if ((j5 & 2) != 0) {
                h1Var2 = h1Var;
                if (eVar2 != null) {
                    observableBoolean11 = eVar2.n;
                } else {
                    observableBoolean11 = observableBoolean2;
                }
                z17 = z16;
                R(8, observableBoolean11);
                if (observableBoolean11 != null) {
                    z8 = observableBoolean11.b;
                }
                if ((j6 & 133889) != 0) {
                    if (z8) {
                        j6 |= 33554432;
                    } else {
                        j6 |= 16777216;
                    }
                }
                if ((j6 & 131841) != 0) {
                    if (z8) {
                        j6 |= 8796093022208L;
                    } else {
                        j6 |= 4398046511104L;
                    }
                }
            } else {
                h1Var2 = h1Var;
                z17 = z16;
            }
            if ((j6 & 8590458880L) != 0) {
                if (eVar2 != null) {
                    observableBoolean10 = eVar2.u;
                } else {
                    observableBoolean10 = observableBoolean5;
                }
                R(11, observableBoolean10);
                if (observableBoolean10 != null) {
                    z18 = observableBoolean10.b;
                } else {
                    z18 = z12;
                }
                z11 = !z18;
                observableBoolean5 = observableBoolean10;
            } else {
                z18 = z12;
            }
            if ((j6 & 2097152) != 0) {
                if (eVar2 != null) {
                    observableBoolean9 = eVar2.f43420l;
                } else {
                    observableBoolean9 = observableBoolean3;
                }
                z19 = z18;
                R(13, observableBoolean9);
                if (observableBoolean9 != null) {
                    z9 = observableBoolean9.b;
                }
                if ((j6 & 141825) != 0) {
                    if (z9) {
                        j6 |= 2251799813685248L;
                    } else {
                        j6 |= j4;
                    }
                }
            } else {
                z19 = z18;
            }
            if ((j6 & 199185) == 0 && z14) {
                z20 = z11;
            } else {
                z20 = false;
            }
            j8 = j6 & 207377;
            if (j8 != 0) {
                if (z14 != 0) {
                    z21 = z9;
                } else {
                    z21 = false;
                }
                if (j8 != 0) {
                    if (z21) {
                        j5 |= 128;
                    } else {
                        j5 |= 64;
                    }
                }
            } else {
                z21 = false;
            }
            j9 = j6 & 198689;
            if (j9 != 0) {
                if (z15) {
                    z39 = z11;
                } else {
                    z39 = false;
                }
                if (j9 != 0) {
                    if (z39) {
                        j27 = 34359738368L;
                    } else {
                        j27 = 17179869184L;
                    }
                    j6 |= j27;
                }
                if (z39) {
                    textStyle = TextStyle.BODY1_BOLD;
                } else {
                    textStyle = TextStyle.BODY1_REGULAR;
                }
            } else {
                textStyle = null;
            }
            j10 = j6 & 199441;
            if (j10 != 0) {
                if (z14 != 0) {
                    z22 = z8;
                } else {
                    z22 = false;
                }
                if (j10 != 0) {
                    if (z22) {
                        j26 = 140737488355328L;
                    } else {
                        j26 = 70368744177664L;
                    }
                    j6 |= j26;
                }
            } else {
                z22 = false;
            }
            if ((j6 & 8796093022208L) != 0) {
                z23 = z20;
                if (eVar2 != null) {
                    observableBoolean8 = eVar2.v;
                } else {
                    observableBoolean8 = observableBoolean4;
                }
                z24 = z;
                R(9, observableBoolean8);
                if (observableBoolean8 != null) {
                    observableBoolean4 = observableBoolean8;
                    z5 = observableBoolean8.b;
                } else {
                    observableBoolean4 = observableBoolean8;
                }
            } else {
                z23 = z20;
                z24 = z;
            }
            if ((j6 & 2392537335595008L) == 0 || (j5 & 128) != 0) {
                if (eVar2 != null) {
                    observableBoolean6 = eVar2.u;
                } else {
                    observableBoolean6 = observableBoolean5;
                }
                R(11, observableBoolean6);
                if (observableBoolean6 != null) {
                    z25 = observableBoolean6.b;
                } else {
                    z25 = z19;
                }
                z11 = !z25;
            }
            j11 = j6 & 133889;
            if (j11 != 0) {
                if (z8) {
                    z26 = z11;
                } else {
                    z26 = false;
                }
                if (j11 != 0) {
                    if (z26) {
                        j25 = 36028797018963968L;
                    } else {
                        j25 = 18014398509481984L;
                    }
                    j6 |= j25;
                }
            } else {
                z26 = false;
            }
            j12 = j6 & 131841;
            if (j12 == 0) {
                i6 = 0;
            } else {
                if (z8) {
                    z38 = z5;
                } else {
                    z38 = false;
                }
                if (j12 != 0) {
                    if (z38) {
                        j24 = 536870912;
                    } else {
                        j24 = 268435456;
                    }
                    j6 |= j24;
                }
                if (z38) {
                    i6 = 0;
                } else {
                    i6 = 4;
                }
            }
            j13 = j6 & 199441;
            if (j13 != 0) {
                if (z22) {
                    z27 = z11;
                } else {
                    z27 = false;
                }
                if (j13 != 0) {
                    if (z27) {
                        j23 = 549755813888L;
                    } else {
                        j23 = 274877906944L;
                    }
                    j6 |= j23;
                }
            } else {
                z27 = false;
            }
            j14 = j6 & 141825;
            if (j14 != 0) {
                if (z9) {
                    z28 = z11;
                } else {
                    z28 = false;
                }
                if (j14 != 0) {
                    if (z28) {
                        j22 = -9223336852482686976L;
                    } else {
                        j22 = 4611703610613432320L;
                    }
                    j6 |= j22;
                }
            } else {
                z28 = false;
            }
            j15 = j6 & 207377;
            if (j15 != 0) {
                if (!z21) {
                    z11 = false;
                }
                if (j15 != 0) {
                    if (z11) {
                        j21 = 137447342080L;
                    } else {
                        j21 = 68723671040L;
                    }
                    j6 |= j21;
                }
            } else {
                z11 = false;
            }
            if ((j6 & (-9187307368260567040L)) != 0) {
                if (eVar2 != null) {
                    observableBoolean7 = eVar2.v;
                } else {
                    observableBoolean7 = observableBoolean4;
                }
                z29 = z26;
                R(9, observableBoolean7);
                if (observableBoolean7 != null) {
                    z5 = observableBoolean7.b;
                }
                if ((j6 & 36064668585820160L) != 0) {
                    z31 = !z5;
                    z30 = z5;
                }
                if ((j6 & 207377) != 0) {
                    if (z11) {
                        z32 = z30;
                    } else {
                        z32 = false;
                    }
                    z33 = z11 ? z31 : false;
                    if ((j6 & 199441) != 0) {
                        if (z27) {
                            z37 = z31;
                        } else {
                            z37 = false;
                        }
                        z34 = z37;
                    } else {
                        z34 = false;
                    }
                    j16 = j6 & 141825;
                    if (j16 != 0) {
                        if (z28) {
                            z35 = z31;
                        } else {
                            z35 = false;
                        }
                        if (z28) {
                            z36 = z30;
                        } else {
                            z36 = false;
                        }
                        if (j16 != 0) {
                            if (z35) {
                                j20 = 9007199254740992L;
                            } else {
                                j20 = 4503599627370496L;
                            }
                            j6 |= j20;
                        }
                        if ((j6 & 141825) != 0) {
                            if (z36) {
                                j19 = 2305843009213693952L;
                            } else {
                                j19 = FileUtils.ONE_EB;
                            }
                            j6 |= j19;
                        }
                        if (z35) {
                            i11 = 0;
                        } else {
                            i11 = 4;
                        }
                        if (z36) {
                            i12 = 0;
                        } else {
                            i12 = 4;
                        }
                        i7 = i11;
                        i8 = i12;
                    } else {
                        i7 = 0;
                        i8 = 0;
                    }
                    j17 = j6 & 133889;
                    if (j17 != 0) {
                        if (!z29) {
                            z31 = false;
                        }
                        if (j17 != 0) {
                            if (z31) {
                                j18 = 2147483648L;
                            } else {
                                j18 = FileUtils.ONE_GB;
                            }
                            j6 |= j18;
                        }
                        if (z31) {
                            i10 = 0;
                        } else {
                            i10 = 4;
                        }
                        i9 = i10;
                    } else {
                        i9 = 0;
                    }
                    if ((j6 & 198689) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
                    }
                    if ((j6 & 131073) != 0) {
                        com.bumptech.glide.d.y0(this.w, str3);
                        in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
                        if (androidx.databinding.z.p >= 4) {
                            this.D.setContentDescription(string);
                            this.I.setContentDescription(strB);
                        }
                    }
                    if ((j6 & 135169) != 0) {
                        this.w.setTextColor(textColor);
                        this.B.setEnabled(z3);
                        this.C.setEnabled(z3);
                        this.D.setTextColor(textColor2);
                        this.E.setEnabled(z3);
                        this.F.setEnabled(z3);
                    }
                    if ((j6 & 132097) != 0 && androidx.databinding.z.p >= 16) {
                        this.w.setImportantForAccessibility(i3);
                        this.B.setImportantForAccessibility(i3);
                        this.C.setImportantForAccessibility(i3);
                        this.D.setImportantForAccessibility(i3);
                        this.E.setImportantForAccessibility(i3);
                        this.F.setImportantForAccessibility(i3);
                        this.G.setImportantForAccessibility(i3);
                        this.I.setImportantForAccessibility(i3);
                    }
                    if ((j6 & 207377) != 0) {
                        constraintLayout = this.z;
                        constraintLayout.getClass();
                        if (z33) {
                            AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                            View viewFindViewById = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                            animationLoadAnimation.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById, constraintLayout, 0));
                            appCompatCheckBox.startAnimation(animationLoadAnimation);
                        }
                        constraintLayout2 = this.A;
                        constraintLayout2.getClass();
                        if (z32) {
                            AppCompatCheckBox appCompatCheckBox2 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                            View viewFindViewById2 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                            animationLoadAnimation2.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById2, constraintLayout2, i2));
                            appCompatCheckBox2.startAnimation(animationLoadAnimation2);
                        }
                    }
                    if ((j6 & 131105) != 0) {
                        in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
                        in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
                        in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
                        in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
                    }
                    if ((j6 & 196609) != 0) {
                        in.swiggy.android.discovery.b.P(this.B, z13);
                        in.swiggy.android.discovery.b.P(this.C, z13);
                        in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
                        in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
                    }
                    if ((j6 & 141825) != 0) {
                        kotlin.jvm.internal.m.d(this.B, i7);
                        kotlin.jvm.internal.m.d(this.C, i8);
                    }
                    if ((j6 & 131072) != 0) {
                        com.facebook.appevents.c.Q(this.B, true);
                        com.facebook.appevents.c.Q(this.C, true);
                        com.facebook.appevents.c.Q(this.E, true);
                        com.facebook.appevents.c.Q(this.F, true);
                    }
                    if ((j6 & 199441) != 0) {
                        in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
                    }
                    if ((j6 & 147457) != 0) {
                        com.bumptech.glide.d.y0(this.D, spanned);
                    }
                    if ((j6 & 131075) != 0) {
                        com.facebook.appevents.c.z0(this.D, z4);
                    }
                    if ((j6 & 131089) != 0) {
                        boolean z60 = z24;
                        in.swiggy.android.feature.home.bookinghud.f.X(this.E, z60);
                        in.swiggy.android.feature.home.bookinghud.f.X(this.F, z60);
                    }
                    if ((j6 & 133889) != 0) {
                        kotlin.jvm.internal.m.d(this.E, i9);
                    }
                    if ((j6 & 131841) != 0) {
                        kotlin.jvm.internal.m.d(this.F, i6);
                    }
                    if ((j6 & 133153) != 0) {
                        in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
                    }
                    if ((j6 & 199185) != 0) {
                        in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
                    }
                    if ((j6 & 163841) != 0) {
                        com.facebook.appevents.c.W(this.G, str, null, null, null, null);
                    }
                    if ((j6 & 131081) != 0) {
                        com.bumptech.glide.d.y0(this.H, str2);
                    }
                    if ((j6 & 131137) != 0) {
                        kotlin.jvm.internal.m.d(this.H, i5);
                        appCompatImageView = this.I;
                        appCompatImageView.getClass();
                        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                        eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                        if (eVar != null) {
                            eVar.F = c2;
                            appCompatImageView.setLayoutParams(eVar);
                        }
                    }
                    if ((j6 & 131077) != 0) {
                        this.H.setTextColor(textColor3);
                    }
                    if ((j6 & 131201) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
                    }
                }
                z32 = false;
                if ((j6 & 199441) != 0) {
                    if (z27) {
                        z37 = z31;
                    } else {
                        z37 = false;
                    }
                    z34 = z37;
                } else {
                    z34 = false;
                }
                j16 = j6 & 141825;
                if (j16 != 0) {
                    if (z28) {
                        z35 = z31;
                    } else {
                        z35 = false;
                    }
                    if (z28) {
                        z36 = z30;
                    } else {
                        z36 = false;
                    }
                    if (j16 != 0) {
                        if (z35) {
                            j20 = 9007199254740992L;
                        } else {
                            j20 = 4503599627370496L;
                        }
                        j6 |= j20;
                    }
                    if ((j6 & 141825) != 0) {
                        if (z36) {
                            j19 = 2305843009213693952L;
                        } else {
                            j19 = FileUtils.ONE_EB;
                        }
                        j6 |= j19;
                    }
                    if (z35) {
                        i11 = 0;
                    } else {
                        i11 = 4;
                    }
                    if (z36) {
                        i12 = 0;
                    } else {
                        i12 = 4;
                    }
                    i7 = i11;
                    i8 = i12;
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                j17 = j6 & 133889;
                if (j17 != 0) {
                    if (!z29) {
                        z31 = false;
                    }
                    if (j17 != 0) {
                        if (z31) {
                            j18 = 2147483648L;
                        } else {
                            j18 = FileUtils.ONE_GB;
                        }
                        j6 |= j18;
                    }
                    if (z31) {
                        i10 = 0;
                    } else {
                        i10 = 4;
                    }
                    i9 = i10;
                } else {
                    i9 = 0;
                }
                if ((j6 & 198689) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
                }
                if ((j6 & 131073) != 0) {
                    com.bumptech.glide.d.y0(this.w, str3);
                    in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
                    if (androidx.databinding.z.p >= 4) {
                        this.D.setContentDescription(string);
                        this.I.setContentDescription(strB);
                    }
                }
                if ((j6 & 135169) != 0) {
                    this.w.setTextColor(textColor);
                    this.B.setEnabled(z3);
                    this.C.setEnabled(z3);
                    this.D.setTextColor(textColor2);
                    this.E.setEnabled(z3);
                    this.F.setEnabled(z3);
                }
                if ((j6 & 132097) != 0) {
                    this.w.setImportantForAccessibility(i3);
                    this.B.setImportantForAccessibility(i3);
                    this.C.setImportantForAccessibility(i3);
                    this.D.setImportantForAccessibility(i3);
                    this.E.setImportantForAccessibility(i3);
                    this.F.setImportantForAccessibility(i3);
                    this.G.setImportantForAccessibility(i3);
                    this.I.setImportantForAccessibility(i3);
                }
                if ((j6 & 207377) != 0) {
                    constraintLayout = this.z;
                    constraintLayout.getClass();
                    if (z33) {
                        AppCompatCheckBox appCompatCheckBox3 = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                        View viewFindViewById3 = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                        animationLoadAnimation3.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById3, constraintLayout, 0));
                        appCompatCheckBox3.startAnimation(animationLoadAnimation3);
                    }
                    constraintLayout2 = this.A;
                    constraintLayout2.getClass();
                    if (z32) {
                        AppCompatCheckBox appCompatCheckBox4 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                        View viewFindViewById4 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                        Animation animationLoadAnimation4 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                        animationLoadAnimation4.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById4, constraintLayout2, i2));
                        appCompatCheckBox4.startAnimation(animationLoadAnimation4);
                    }
                }
                if ((j6 & 131105) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
                }
                if ((j6 & 196609) != 0) {
                    in.swiggy.android.discovery.b.P(this.B, z13);
                    in.swiggy.android.discovery.b.P(this.C, z13);
                    in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
                    in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
                }
                if ((j6 & 141825) != 0) {
                    kotlin.jvm.internal.m.d(this.B, i7);
                    kotlin.jvm.internal.m.d(this.C, i8);
                }
                if ((j6 & 131072) != 0) {
                    com.facebook.appevents.c.Q(this.B, true);
                    com.facebook.appevents.c.Q(this.C, true);
                    com.facebook.appevents.c.Q(this.E, true);
                    com.facebook.appevents.c.Q(this.F, true);
                }
                if ((j6 & 199441) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
                }
                if ((j6 & 147457) != 0) {
                    com.bumptech.glide.d.y0(this.D, spanned);
                }
                if ((j6 & 131075) != 0) {
                    com.facebook.appevents.c.z0(this.D, z4);
                }
                if ((j6 & 131089) != 0) {
                    boolean z61 = z24;
                    in.swiggy.android.feature.home.bookinghud.f.X(this.E, z61);
                    in.swiggy.android.feature.home.bookinghud.f.X(this.F, z61);
                }
                if ((j6 & 133889) != 0) {
                    kotlin.jvm.internal.m.d(this.E, i9);
                }
                if ((j6 & 131841) != 0) {
                    kotlin.jvm.internal.m.d(this.F, i6);
                }
                if ((j6 & 133153) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
                }
                if ((j6 & 199185) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
                }
                if ((j6 & 163841) != 0) {
                    com.facebook.appevents.c.W(this.G, str, null, null, null, null);
                }
                if ((j6 & 131081) != 0) {
                    com.bumptech.glide.d.y0(this.H, str2);
                }
                if ((j6 & 131137) != 0) {
                    kotlin.jvm.internal.m.d(this.H, i5);
                    appCompatImageView = this.I;
                    appCompatImageView.getClass();
                    ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
                    eVar = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
                    if (eVar != null) {
                        eVar.F = c2;
                        appCompatImageView.setLayoutParams(eVar);
                    }
                }
                if ((j6 & 131077) != 0) {
                    this.H.setTextColor(textColor3);
                }
                if ((j6 & 131201) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
                }
            }
            z29 = z26;
            z30 = z5;
            z31 = false;
            if ((j6 & 207377) != 0) {
                if (z11) {
                    z32 = z30;
                } else {
                    z32 = false;
                }
                if (z11) {
                }
                if ((j6 & 199441) != 0) {
                    if (z27) {
                        z37 = z31;
                    } else {
                        z37 = false;
                    }
                    z34 = z37;
                } else {
                    z34 = false;
                }
                j16 = j6 & 141825;
                if (j16 != 0) {
                    if (z28) {
                        z35 = z31;
                    } else {
                        z35 = false;
                    }
                    if (z28) {
                        z36 = z30;
                    } else {
                        z36 = false;
                    }
                    if (j16 != 0) {
                        if (z35) {
                            j20 = 9007199254740992L;
                        } else {
                            j20 = 4503599627370496L;
                        }
                        j6 |= j20;
                    }
                    if ((j6 & 141825) != 0) {
                        if (z36) {
                            j19 = 2305843009213693952L;
                        } else {
                            j19 = FileUtils.ONE_EB;
                        }
                        j6 |= j19;
                    }
                    if (z35) {
                        i11 = 0;
                    } else {
                        i11 = 4;
                    }
                    if (z36) {
                        i12 = 0;
                    } else {
                        i12 = 4;
                    }
                    i7 = i11;
                    i8 = i12;
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                j17 = j6 & 133889;
                if (j17 != 0) {
                    if (!z29) {
                        z31 = false;
                    }
                    if (j17 != 0) {
                        if (z31) {
                            j18 = 2147483648L;
                        } else {
                            j18 = FileUtils.ONE_GB;
                        }
                        j6 |= j18;
                    }
                    if (z31) {
                        i10 = 0;
                    } else {
                        i10 = 4;
                    }
                    i9 = i10;
                } else {
                    i9 = 0;
                }
                if ((j6 & 198689) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
                }
                if ((j6 & 131073) != 0) {
                    com.bumptech.glide.d.y0(this.w, str3);
                    in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
                    if (androidx.databinding.z.p >= 4) {
                        this.D.setContentDescription(string);
                        this.I.setContentDescription(strB);
                    }
                }
                if ((j6 & 135169) != 0) {
                    this.w.setTextColor(textColor);
                    this.B.setEnabled(z3);
                    this.C.setEnabled(z3);
                    this.D.setTextColor(textColor2);
                    this.E.setEnabled(z3);
                    this.F.setEnabled(z3);
                }
                if ((j6 & 132097) != 0) {
                    this.w.setImportantForAccessibility(i3);
                    this.B.setImportantForAccessibility(i3);
                    this.C.setImportantForAccessibility(i3);
                    this.D.setImportantForAccessibility(i3);
                    this.E.setImportantForAccessibility(i3);
                    this.F.setImportantForAccessibility(i3);
                    this.G.setImportantForAccessibility(i3);
                    this.I.setImportantForAccessibility(i3);
                }
                if ((j6 & 207377) != 0) {
                    constraintLayout = this.z;
                    constraintLayout.getClass();
                    if (z33) {
                        AppCompatCheckBox appCompatCheckBox5 = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                        View viewFindViewById5 = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                        Animation animationLoadAnimation5 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                        animationLoadAnimation5.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById5, constraintLayout, 0));
                        appCompatCheckBox5.startAnimation(animationLoadAnimation5);
                    }
                    constraintLayout2 = this.A;
                    constraintLayout2.getClass();
                    if (z32) {
                        AppCompatCheckBox appCompatCheckBox6 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                        View viewFindViewById6 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                        Animation animationLoadAnimation6 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                        animationLoadAnimation6.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById6, constraintLayout2, i2));
                        appCompatCheckBox6.startAnimation(animationLoadAnimation6);
                    }
                }
                if ((j6 & 131105) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
                }
                if ((j6 & 196609) != 0) {
                    in.swiggy.android.discovery.b.P(this.B, z13);
                    in.swiggy.android.discovery.b.P(this.C, z13);
                    in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
                    in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
                }
                if ((j6 & 141825) != 0) {
                    kotlin.jvm.internal.m.d(this.B, i7);
                    kotlin.jvm.internal.m.d(this.C, i8);
                }
                if ((j6 & 131072) != 0) {
                    com.facebook.appevents.c.Q(this.B, true);
                    com.facebook.appevents.c.Q(this.C, true);
                    com.facebook.appevents.c.Q(this.E, true);
                    com.facebook.appevents.c.Q(this.F, true);
                }
                if ((j6 & 199441) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
                }
                if ((j6 & 147457) != 0) {
                    com.bumptech.glide.d.y0(this.D, spanned);
                }
                if ((j6 & 131075) != 0) {
                    com.facebook.appevents.c.z0(this.D, z4);
                }
                if ((j6 & 131089) != 0) {
                    boolean z62 = z24;
                    in.swiggy.android.feature.home.bookinghud.f.X(this.E, z62);
                    in.swiggy.android.feature.home.bookinghud.f.X(this.F, z62);
                }
                if ((j6 & 133889) != 0) {
                    kotlin.jvm.internal.m.d(this.E, i9);
                }
                if ((j6 & 131841) != 0) {
                    kotlin.jvm.internal.m.d(this.F, i6);
                }
                if ((j6 & 133153) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
                }
                if ((j6 & 199185) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
                }
                if ((j6 & 163841) != 0) {
                    com.facebook.appevents.c.W(this.G, str, null, null, null, null);
                }
                if ((j6 & 131081) != 0) {
                    com.bumptech.glide.d.y0(this.H, str2);
                }
                if ((j6 & 131137) != 0) {
                    kotlin.jvm.internal.m.d(this.H, i5);
                    appCompatImageView = this.I;
                    appCompatImageView.getClass();
                    ViewGroup.LayoutParams layoutParams3 = appCompatImageView.getLayoutParams();
                    eVar = layoutParams3 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams3 : null;
                    if (eVar != null) {
                        eVar.F = c2;
                        appCompatImageView.setLayoutParams(eVar);
                    }
                }
                if ((j6 & 131077) != 0) {
                    this.H.setTextColor(textColor3);
                }
                if ((j6 & 131201) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
                }
            }
            z32 = false;
            if ((j6 & 199441) != 0) {
                if (z27) {
                    z37 = z31;
                } else {
                    z37 = false;
                }
                z34 = z37;
            } else {
                z34 = false;
            }
            j16 = j6 & 141825;
            if (j16 != 0) {
                if (z28) {
                    z35 = z31;
                } else {
                    z35 = false;
                }
                if (z28) {
                    z36 = z30;
                } else {
                    z36 = false;
                }
                if (j16 != 0) {
                    if (z35) {
                        j20 = 9007199254740992L;
                    } else {
                        j20 = 4503599627370496L;
                    }
                    j6 |= j20;
                }
                if ((j6 & 141825) != 0) {
                    if (z36) {
                        j19 = 2305843009213693952L;
                    } else {
                        j19 = FileUtils.ONE_EB;
                    }
                    j6 |= j19;
                }
                if (z35) {
                    i11 = 0;
                } else {
                    i11 = 4;
                }
                if (z36) {
                    i12 = 0;
                } else {
                    i12 = 4;
                }
                i7 = i11;
                i8 = i12;
            } else {
                i7 = 0;
                i8 = 0;
            }
            j17 = j6 & 133889;
            if (j17 != 0) {
                if (!z29) {
                    z31 = false;
                }
                if (j17 != 0) {
                    if (z31) {
                        j18 = 2147483648L;
                    } else {
                        j18 = FileUtils.ONE_GB;
                    }
                    j6 |= j18;
                }
                if (z31) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                i9 = i10;
            } else {
                i9 = 0;
            }
            if ((j6 & 198689) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
            }
            if ((j6 & 131073) != 0) {
                com.bumptech.glide.d.y0(this.w, str3);
                in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
                if (androidx.databinding.z.p >= 4) {
                    this.D.setContentDescription(string);
                    this.I.setContentDescription(strB);
                }
            }
            if ((j6 & 135169) != 0) {
                this.w.setTextColor(textColor);
                this.B.setEnabled(z3);
                this.C.setEnabled(z3);
                this.D.setTextColor(textColor2);
                this.E.setEnabled(z3);
                this.F.setEnabled(z3);
            }
            if ((j6 & 132097) != 0) {
                this.w.setImportantForAccessibility(i3);
                this.B.setImportantForAccessibility(i3);
                this.C.setImportantForAccessibility(i3);
                this.D.setImportantForAccessibility(i3);
                this.E.setImportantForAccessibility(i3);
                this.F.setImportantForAccessibility(i3);
                this.G.setImportantForAccessibility(i3);
                this.I.setImportantForAccessibility(i3);
            }
            if ((j6 & 207377) != 0) {
                constraintLayout = this.z;
                constraintLayout.getClass();
                if (z33) {
                    AppCompatCheckBox appCompatCheckBox7 = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                    View viewFindViewById7 = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                    Animation animationLoadAnimation7 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                    animationLoadAnimation7.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById7, constraintLayout, 0));
                    appCompatCheckBox7.startAnimation(animationLoadAnimation7);
                }
                constraintLayout2 = this.A;
                constraintLayout2.getClass();
                if (z32) {
                    AppCompatCheckBox appCompatCheckBox8 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                    View viewFindViewById8 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                    Animation animationLoadAnimation8 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                    animationLoadAnimation8.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById8, constraintLayout2, i2));
                    appCompatCheckBox8.startAnimation(animationLoadAnimation8);
                }
            }
            if ((j6 & 131105) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
            }
            if ((j6 & 196609) != 0) {
                in.swiggy.android.discovery.b.P(this.B, z13);
                in.swiggy.android.discovery.b.P(this.C, z13);
                in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
                in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
            }
            if ((j6 & 141825) != 0) {
                kotlin.jvm.internal.m.d(this.B, i7);
                kotlin.jvm.internal.m.d(this.C, i8);
            }
            if ((j6 & 131072) != 0) {
                com.facebook.appevents.c.Q(this.B, true);
                com.facebook.appevents.c.Q(this.C, true);
                com.facebook.appevents.c.Q(this.E, true);
                com.facebook.appevents.c.Q(this.F, true);
            }
            if ((j6 & 199441) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
            }
            if ((j6 & 147457) != 0) {
                com.bumptech.glide.d.y0(this.D, spanned);
            }
            if ((j6 & 131075) != 0) {
                com.facebook.appevents.c.z0(this.D, z4);
            }
            if ((j6 & 131089) != 0) {
                boolean z63 = z24;
                in.swiggy.android.feature.home.bookinghud.f.X(this.E, z63);
                in.swiggy.android.feature.home.bookinghud.f.X(this.F, z63);
            }
            if ((j6 & 133889) != 0) {
                kotlin.jvm.internal.m.d(this.E, i9);
            }
            if ((j6 & 131841) != 0) {
                kotlin.jvm.internal.m.d(this.F, i6);
            }
            if ((j6 & 133153) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
            }
            if ((j6 & 199185) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
            }
            if ((j6 & 163841) != 0) {
                com.facebook.appevents.c.W(this.G, str, null, null, null, null);
            }
            if ((j6 & 131081) != 0) {
                com.bumptech.glide.d.y0(this.H, str2);
            }
            if ((j6 & 131137) != 0) {
                kotlin.jvm.internal.m.d(this.H, i5);
                appCompatImageView = this.I;
                appCompatImageView.getClass();
                ViewGroup.LayoutParams layoutParams4 = appCompatImageView.getLayoutParams();
                eVar = layoutParams4 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams4 : null;
                if (eVar != null) {
                    eVar.F = c2;
                    appCompatImageView.setLayoutParams(eVar);
                }
            }
            if ((j6 & 131077) != 0) {
                this.H.setTextColor(textColor3);
            }
            if ((j6 & 131201) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
            }
        }
        i5 = i4;
        z12 = z10;
        z13 = z7;
        if ((j6 & 207633) != 0) {
            if (z) {
                z14 = z13;
            } else {
                z14 = false;
            }
            if ((j6 & 199185) != 0) {
                if (z14) {
                    j29 = 524288;
                } else {
                    j29 = 262144;
                }
                j6 |= j29;
            }
            if ((j6 & 207377) != 0) {
                if (z14) {
                    j6 |= 2097152;
                } else {
                    j6 |= FileUtils.ONE_MB;
                }
            }
            if ((j6 & 199441) != 0) {
                if (z14) {
                    j5 |= 2;
                } else {
                    j5 |= 1;
                }
            }
        } else {
            z14 = false;
        }
        j7 = j6 & 198689;
        if (j7 != 0) {
            if (z2) {
                z15 = z13;
            } else {
                z15 = false;
            }
            if (j7 != 0) {
                if (z15) {
                    j28 = 8589934592L;
                } else {
                    j28 = 4294967296L;
                }
                j6 |= j28;
            }
        } else {
            z15 = false;
        }
        if ((j6 & 133153) != 0) {
            if (z2) {
                z40 = z11;
            } else {
                z40 = false;
            }
            z16 = z40;
        } else {
            z16 = false;
        }
        if ((j5 & 2) != 0) {
            h1Var2 = h1Var;
            if (eVar2 != null) {
                observableBoolean11 = eVar2.n;
            } else {
                observableBoolean11 = observableBoolean2;
            }
            z17 = z16;
            R(8, observableBoolean11);
            if (observableBoolean11 != null) {
                z8 = observableBoolean11.b;
            }
            if ((j6 & 133889) != 0) {
                if (z8) {
                    j6 |= 33554432;
                } else {
                    j6 |= 16777216;
                }
            }
            if ((j6 & 131841) != 0) {
                if (z8) {
                    j6 |= 8796093022208L;
                } else {
                    j6 |= 4398046511104L;
                }
            }
        } else {
            h1Var2 = h1Var;
            z17 = z16;
        }
        if ((j6 & 8590458880L) != 0) {
            if (eVar2 != null) {
                observableBoolean10 = eVar2.u;
            } else {
                observableBoolean10 = observableBoolean5;
            }
            R(11, observableBoolean10);
            if (observableBoolean10 != null) {
                z18 = observableBoolean10.b;
            } else {
                z18 = z12;
            }
            z11 = !z18;
            observableBoolean5 = observableBoolean10;
        } else {
            z18 = z12;
        }
        if ((j6 & 2097152) != 0) {
            if (eVar2 != null) {
                observableBoolean9 = eVar2.f43420l;
            } else {
                observableBoolean9 = observableBoolean3;
            }
            z19 = z18;
            R(13, observableBoolean9);
            if (observableBoolean9 != null) {
                z9 = observableBoolean9.b;
            }
            if ((j6 & 141825) != 0) {
                if (z9) {
                    j6 |= 2251799813685248L;
                } else {
                    j6 |= j4;
                }
            }
        } else {
            z19 = z18;
        }
        if ((j6 & 199185) == 0) {
            z20 = false;
        } else {
            z20 = false;
        }
        j8 = j6 & 207377;
        if (j8 != 0) {
            if (z14 != 0) {
                z21 = z9;
            } else {
                z21 = false;
            }
            if (j8 != 0) {
                if (z21) {
                    j5 |= 128;
                } else {
                    j5 |= 64;
                }
            }
        } else {
            z21 = false;
        }
        j9 = j6 & 198689;
        if (j9 != 0) {
            if (z15) {
                z39 = z11;
            } else {
                z39 = false;
            }
            if (j9 != 0) {
                if (z39) {
                    j27 = 34359738368L;
                } else {
                    j27 = 17179869184L;
                }
                j6 |= j27;
            }
            if (z39) {
                textStyle = TextStyle.BODY1_BOLD;
            } else {
                textStyle = TextStyle.BODY1_REGULAR;
            }
        } else {
            textStyle = null;
        }
        j10 = j6 & 199441;
        if (j10 != 0) {
            if (z14 != 0) {
                z22 = z8;
            } else {
                z22 = false;
            }
            if (j10 != 0) {
                if (z22) {
                    j26 = 140737488355328L;
                } else {
                    j26 = 70368744177664L;
                }
                j6 |= j26;
            }
        } else {
            z22 = false;
        }
        if ((j6 & 8796093022208L) != 0) {
            z23 = z20;
            if (eVar2 != null) {
                observableBoolean8 = eVar2.v;
            } else {
                observableBoolean8 = observableBoolean4;
            }
            z24 = z;
            R(9, observableBoolean8);
            if (observableBoolean8 != null) {
                observableBoolean4 = observableBoolean8;
                z5 = observableBoolean8.b;
            } else {
                observableBoolean4 = observableBoolean8;
            }
        } else {
            z23 = z20;
            z24 = z;
        }
        if ((j6 & 2392537335595008L) == 0) {
            if (eVar2 != null) {
                observableBoolean6 = eVar2.u;
            } else {
                observableBoolean6 = observableBoolean5;
            }
            R(11, observableBoolean6);
            if (observableBoolean6 != null) {
                z25 = observableBoolean6.b;
            } else {
                z25 = z19;
            }
            z11 = !z25;
        } else {
            if (eVar2 != null) {
                observableBoolean6 = eVar2.u;
            } else {
                observableBoolean6 = observableBoolean5;
            }
            R(11, observableBoolean6);
            if (observableBoolean6 != null) {
                z25 = observableBoolean6.b;
            } else {
                z25 = z19;
            }
            z11 = !z25;
        }
        j11 = j6 & 133889;
        if (j11 != 0) {
            if (z8) {
                z26 = z11;
            } else {
                z26 = false;
            }
            if (j11 != 0) {
                if (z26) {
                    j25 = 36028797018963968L;
                } else {
                    j25 = 18014398509481984L;
                }
                j6 |= j25;
            }
        } else {
            z26 = false;
        }
        j12 = j6 & 131841;
        if (j12 == 0) {
            i6 = 0;
        } else {
            if (z8) {
                z38 = z5;
            } else {
                z38 = false;
            }
            if (j12 != 0) {
                if (z38) {
                    j24 = 536870912;
                } else {
                    j24 = 268435456;
                }
                j6 |= j24;
            }
            if (z38) {
                i6 = 0;
            } else {
                i6 = 4;
            }
        }
        j13 = j6 & 199441;
        if (j13 != 0) {
            if (z22) {
                z27 = z11;
            } else {
                z27 = false;
            }
            if (j13 != 0) {
                if (z27) {
                    j23 = 549755813888L;
                } else {
                    j23 = 274877906944L;
                }
                j6 |= j23;
            }
        } else {
            z27 = false;
        }
        j14 = j6 & 141825;
        if (j14 != 0) {
            if (z9) {
                z28 = z11;
            } else {
                z28 = false;
            }
            if (j14 != 0) {
                if (z28) {
                    j22 = -9223336852482686976L;
                } else {
                    j22 = 4611703610613432320L;
                }
                j6 |= j22;
            }
        } else {
            z28 = false;
        }
        j15 = j6 & 207377;
        if (j15 != 0) {
            if (!z21) {
                z11 = false;
            }
            if (j15 != 0) {
                if (z11) {
                    j21 = 137447342080L;
                } else {
                    j21 = 68723671040L;
                }
                j6 |= j21;
            }
        } else {
            z11 = false;
        }
        if ((j6 & (-9187307368260567040L)) != 0) {
            if (eVar2 != null) {
                observableBoolean7 = eVar2.v;
            } else {
                observableBoolean7 = observableBoolean4;
            }
            z29 = z26;
            R(9, observableBoolean7);
            if (observableBoolean7 != null) {
                z5 = observableBoolean7.b;
            }
            if ((j6 & 36064668585820160L) != 0) {
                z31 = !z5;
                z30 = z5;
            }
            if ((j6 & 207377) != 0) {
                if (z11) {
                    z32 = z30;
                } else {
                    z32 = false;
                }
                if (z11) {
                }
                if ((j6 & 199441) != 0) {
                    if (z27) {
                        z37 = z31;
                    } else {
                        z37 = false;
                    }
                    z34 = z37;
                } else {
                    z34 = false;
                }
                j16 = j6 & 141825;
                if (j16 != 0) {
                    if (z28) {
                        z35 = z31;
                    } else {
                        z35 = false;
                    }
                    if (z28) {
                        z36 = z30;
                    } else {
                        z36 = false;
                    }
                    if (j16 != 0) {
                        if (z35) {
                            j20 = 9007199254740992L;
                        } else {
                            j20 = 4503599627370496L;
                        }
                        j6 |= j20;
                    }
                    if ((j6 & 141825) != 0) {
                        if (z36) {
                            j19 = 2305843009213693952L;
                        } else {
                            j19 = FileUtils.ONE_EB;
                        }
                        j6 |= j19;
                    }
                    if (z35) {
                        i11 = 0;
                    } else {
                        i11 = 4;
                    }
                    if (z36) {
                        i12 = 0;
                    } else {
                        i12 = 4;
                    }
                    i7 = i11;
                    i8 = i12;
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                j17 = j6 & 133889;
                if (j17 != 0) {
                    if (!z29) {
                        z31 = false;
                    }
                    if (j17 != 0) {
                        if (z31) {
                            j18 = 2147483648L;
                        } else {
                            j18 = FileUtils.ONE_GB;
                        }
                        j6 |= j18;
                    }
                    if (z31) {
                        i10 = 0;
                    } else {
                        i10 = 4;
                    }
                    i9 = i10;
                } else {
                    i9 = 0;
                }
                if ((j6 & 198689) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
                }
                if ((j6 & 131073) != 0) {
                    com.bumptech.glide.d.y0(this.w, str3);
                    in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
                    if (androidx.databinding.z.p >= 4) {
                        this.D.setContentDescription(string);
                        this.I.setContentDescription(strB);
                    }
                }
                if ((j6 & 135169) != 0) {
                    this.w.setTextColor(textColor);
                    this.B.setEnabled(z3);
                    this.C.setEnabled(z3);
                    this.D.setTextColor(textColor2);
                    this.E.setEnabled(z3);
                    this.F.setEnabled(z3);
                }
                if ((j6 & 132097) != 0) {
                    this.w.setImportantForAccessibility(i3);
                    this.B.setImportantForAccessibility(i3);
                    this.C.setImportantForAccessibility(i3);
                    this.D.setImportantForAccessibility(i3);
                    this.E.setImportantForAccessibility(i3);
                    this.F.setImportantForAccessibility(i3);
                    this.G.setImportantForAccessibility(i3);
                    this.I.setImportantForAccessibility(i3);
                }
                if ((j6 & 207377) != 0) {
                    constraintLayout = this.z;
                    constraintLayout.getClass();
                    if (z33) {
                        AppCompatCheckBox appCompatCheckBox9 = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                        View viewFindViewById9 = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                        Animation animationLoadAnimation9 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                        animationLoadAnimation9.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById9, constraintLayout, 0));
                        appCompatCheckBox9.startAnimation(animationLoadAnimation9);
                    }
                    constraintLayout2 = this.A;
                    constraintLayout2.getClass();
                    if (z32) {
                        AppCompatCheckBox appCompatCheckBox10 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                        View viewFindViewById10 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                        Animation animationLoadAnimation10 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                        animationLoadAnimation10.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById10, constraintLayout2, i2));
                        appCompatCheckBox10.startAnimation(animationLoadAnimation10);
                    }
                }
                if ((j6 & 131105) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
                    in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
                }
                if ((j6 & 196609) != 0) {
                    in.swiggy.android.discovery.b.P(this.B, z13);
                    in.swiggy.android.discovery.b.P(this.C, z13);
                    in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
                    in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
                }
                if ((j6 & 141825) != 0) {
                    kotlin.jvm.internal.m.d(this.B, i7);
                    kotlin.jvm.internal.m.d(this.C, i8);
                }
                if ((j6 & 131072) != 0) {
                    com.facebook.appevents.c.Q(this.B, true);
                    com.facebook.appevents.c.Q(this.C, true);
                    com.facebook.appevents.c.Q(this.E, true);
                    com.facebook.appevents.c.Q(this.F, true);
                }
                if ((j6 & 199441) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
                }
                if ((j6 & 147457) != 0) {
                    com.bumptech.glide.d.y0(this.D, spanned);
                }
                if ((j6 & 131075) != 0) {
                    com.facebook.appevents.c.z0(this.D, z4);
                }
                if ((j6 & 131089) != 0) {
                    boolean z64 = z24;
                    in.swiggy.android.feature.home.bookinghud.f.X(this.E, z64);
                    in.swiggy.android.feature.home.bookinghud.f.X(this.F, z64);
                }
                if ((j6 & 133889) != 0) {
                    kotlin.jvm.internal.m.d(this.E, i9);
                }
                if ((j6 & 131841) != 0) {
                    kotlin.jvm.internal.m.d(this.F, i6);
                }
                if ((j6 & 133153) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
                }
                if ((j6 & 199185) != 0) {
                    in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
                }
                if ((j6 & 163841) != 0) {
                    com.facebook.appevents.c.W(this.G, str, null, null, null, null);
                }
                if ((j6 & 131081) != 0) {
                    com.bumptech.glide.d.y0(this.H, str2);
                }
                if ((j6 & 131137) != 0) {
                    kotlin.jvm.internal.m.d(this.H, i5);
                    appCompatImageView = this.I;
                    appCompatImageView.getClass();
                    ViewGroup.LayoutParams layoutParams5 = appCompatImageView.getLayoutParams();
                    eVar = layoutParams5 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams5 : null;
                    if (eVar != null) {
                        eVar.F = c2;
                        appCompatImageView.setLayoutParams(eVar);
                    }
                }
                if ((j6 & 131077) != 0) {
                    this.H.setTextColor(textColor3);
                }
                if ((j6 & 131201) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
                }
            }
            z32 = false;
            if ((j6 & 199441) != 0) {
                if (z27) {
                    z37 = z31;
                } else {
                    z37 = false;
                }
                z34 = z37;
            } else {
                z34 = false;
            }
            j16 = j6 & 141825;
            if (j16 != 0) {
                if (z28) {
                    z35 = z31;
                } else {
                    z35 = false;
                }
                if (z28) {
                    z36 = z30;
                } else {
                    z36 = false;
                }
                if (j16 != 0) {
                    if (z35) {
                        j20 = 9007199254740992L;
                    } else {
                        j20 = 4503599627370496L;
                    }
                    j6 |= j20;
                }
                if ((j6 & 141825) != 0) {
                    if (z36) {
                        j19 = 2305843009213693952L;
                    } else {
                        j19 = FileUtils.ONE_EB;
                    }
                    j6 |= j19;
                }
                if (z35) {
                    i11 = 0;
                } else {
                    i11 = 4;
                }
                if (z36) {
                    i12 = 0;
                } else {
                    i12 = 4;
                }
                i7 = i11;
                i8 = i12;
            } else {
                i7 = 0;
                i8 = 0;
            }
            j17 = j6 & 133889;
            if (j17 != 0) {
                if (!z29) {
                    z31 = false;
                }
                if (j17 != 0) {
                    if (z31) {
                        j18 = 2147483648L;
                    } else {
                        j18 = FileUtils.ONE_GB;
                    }
                    j6 |= j18;
                }
                if (z31) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                i9 = i10;
            } else {
                i9 = 0;
            }
            if ((j6 & 198689) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
            }
            if ((j6 & 131073) != 0) {
                com.bumptech.glide.d.y0(this.w, str3);
                in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
                if (androidx.databinding.z.p >= 4) {
                    this.D.setContentDescription(string);
                    this.I.setContentDescription(strB);
                }
            }
            if ((j6 & 135169) != 0) {
                this.w.setTextColor(textColor);
                this.B.setEnabled(z3);
                this.C.setEnabled(z3);
                this.D.setTextColor(textColor2);
                this.E.setEnabled(z3);
                this.F.setEnabled(z3);
            }
            if ((j6 & 132097) != 0) {
                this.w.setImportantForAccessibility(i3);
                this.B.setImportantForAccessibility(i3);
                this.C.setImportantForAccessibility(i3);
                this.D.setImportantForAccessibility(i3);
                this.E.setImportantForAccessibility(i3);
                this.F.setImportantForAccessibility(i3);
                this.G.setImportantForAccessibility(i3);
                this.I.setImportantForAccessibility(i3);
            }
            if ((j6 & 207377) != 0) {
                constraintLayout = this.z;
                constraintLayout.getClass();
                if (z33) {
                    AppCompatCheckBox appCompatCheckBox11 = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                    View viewFindViewById11 = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                    Animation animationLoadAnimation11 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                    animationLoadAnimation11.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById11, constraintLayout, 0));
                    appCompatCheckBox11.startAnimation(animationLoadAnimation11);
                }
                constraintLayout2 = this.A;
                constraintLayout2.getClass();
                if (z32) {
                    AppCompatCheckBox appCompatCheckBox12 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                    View viewFindViewById12 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                    Animation animationLoadAnimation12 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                    animationLoadAnimation12.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById12, constraintLayout2, i2));
                    appCompatCheckBox12.startAnimation(animationLoadAnimation12);
                }
            }
            if ((j6 & 131105) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
            }
            if ((j6 & 196609) != 0) {
                in.swiggy.android.discovery.b.P(this.B, z13);
                in.swiggy.android.discovery.b.P(this.C, z13);
                in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
                in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
            }
            if ((j6 & 141825) != 0) {
                kotlin.jvm.internal.m.d(this.B, i7);
                kotlin.jvm.internal.m.d(this.C, i8);
            }
            if ((j6 & 131072) != 0) {
                com.facebook.appevents.c.Q(this.B, true);
                com.facebook.appevents.c.Q(this.C, true);
                com.facebook.appevents.c.Q(this.E, true);
                com.facebook.appevents.c.Q(this.F, true);
            }
            if ((j6 & 199441) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
            }
            if ((j6 & 147457) != 0) {
                com.bumptech.glide.d.y0(this.D, spanned);
            }
            if ((j6 & 131075) != 0) {
                com.facebook.appevents.c.z0(this.D, z4);
            }
            if ((j6 & 131089) != 0) {
                boolean z65 = z24;
                in.swiggy.android.feature.home.bookinghud.f.X(this.E, z65);
                in.swiggy.android.feature.home.bookinghud.f.X(this.F, z65);
            }
            if ((j6 & 133889) != 0) {
                kotlin.jvm.internal.m.d(this.E, i9);
            }
            if ((j6 & 131841) != 0) {
                kotlin.jvm.internal.m.d(this.F, i6);
            }
            if ((j6 & 133153) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
            }
            if ((j6 & 199185) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
            }
            if ((j6 & 163841) != 0) {
                com.facebook.appevents.c.W(this.G, str, null, null, null, null);
            }
            if ((j6 & 131081) != 0) {
                com.bumptech.glide.d.y0(this.H, str2);
            }
            if ((j6 & 131137) != 0) {
                kotlin.jvm.internal.m.d(this.H, i5);
                appCompatImageView = this.I;
                appCompatImageView.getClass();
                ViewGroup.LayoutParams layoutParams6 = appCompatImageView.getLayoutParams();
                eVar = layoutParams6 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams6 : null;
                if (eVar != null) {
                    eVar.F = c2;
                    appCompatImageView.setLayoutParams(eVar);
                }
            }
            if ((j6 & 131077) != 0) {
                this.H.setTextColor(textColor3);
            }
            if ((j6 & 131201) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
            }
        }
        z29 = z26;
        z30 = z5;
        z31 = false;
        if ((j6 & 207377) != 0) {
            if (z11) {
                z32 = z30;
            } else {
                z32 = false;
            }
            if (z11) {
            }
            if ((j6 & 199441) != 0) {
                if (z27) {
                    z37 = z31;
                } else {
                    z37 = false;
                }
                z34 = z37;
            } else {
                z34 = false;
            }
            j16 = j6 & 141825;
            if (j16 != 0) {
                if (z28) {
                    z35 = z31;
                } else {
                    z35 = false;
                }
                if (z28) {
                    z36 = z30;
                } else {
                    z36 = false;
                }
                if (j16 != 0) {
                    if (z35) {
                        j20 = 9007199254740992L;
                    } else {
                        j20 = 4503599627370496L;
                    }
                    j6 |= j20;
                }
                if ((j6 & 141825) != 0) {
                    if (z36) {
                        j19 = 2305843009213693952L;
                    } else {
                        j19 = FileUtils.ONE_EB;
                    }
                    j6 |= j19;
                }
                if (z35) {
                    i11 = 0;
                } else {
                    i11 = 4;
                }
                if (z36) {
                    i12 = 0;
                } else {
                    i12 = 4;
                }
                i7 = i11;
                i8 = i12;
            } else {
                i7 = 0;
                i8 = 0;
            }
            j17 = j6 & 133889;
            if (j17 != 0) {
                if (!z29) {
                    z31 = false;
                }
                if (j17 != 0) {
                    if (z31) {
                        j18 = 2147483648L;
                    } else {
                        j18 = FileUtils.ONE_GB;
                    }
                    j6 |= j18;
                }
                if (z31) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                i9 = i10;
            } else {
                i9 = 0;
            }
            if ((j6 & 198689) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
            }
            if ((j6 & 131073) != 0) {
                com.bumptech.glide.d.y0(this.w, str3);
                in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
                if (androidx.databinding.z.p >= 4) {
                    this.D.setContentDescription(string);
                    this.I.setContentDescription(strB);
                }
            }
            if ((j6 & 135169) != 0) {
                this.w.setTextColor(textColor);
                this.B.setEnabled(z3);
                this.C.setEnabled(z3);
                this.D.setTextColor(textColor2);
                this.E.setEnabled(z3);
                this.F.setEnabled(z3);
            }
            if ((j6 & 132097) != 0) {
                this.w.setImportantForAccessibility(i3);
                this.B.setImportantForAccessibility(i3);
                this.C.setImportantForAccessibility(i3);
                this.D.setImportantForAccessibility(i3);
                this.E.setImportantForAccessibility(i3);
                this.F.setImportantForAccessibility(i3);
                this.G.setImportantForAccessibility(i3);
                this.I.setImportantForAccessibility(i3);
            }
            if ((j6 & 207377) != 0) {
                constraintLayout = this.z;
                constraintLayout.getClass();
                if (z33) {
                    AppCompatCheckBox appCompatCheckBox13 = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                    View viewFindViewById13 = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                    Animation animationLoadAnimation13 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                    animationLoadAnimation13.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById13, constraintLayout, 0));
                    appCompatCheckBox13.startAnimation(animationLoadAnimation13);
                }
                constraintLayout2 = this.A;
                constraintLayout2.getClass();
                if (z32) {
                    AppCompatCheckBox appCompatCheckBox14 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                    View viewFindViewById14 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                    Animation animationLoadAnimation14 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                    animationLoadAnimation14.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById14, constraintLayout2, i2));
                    appCompatCheckBox14.startAnimation(animationLoadAnimation14);
                }
            }
            if ((j6 & 131105) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
                in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
            }
            if ((j6 & 196609) != 0) {
                in.swiggy.android.discovery.b.P(this.B, z13);
                in.swiggy.android.discovery.b.P(this.C, z13);
                in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
                in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
            }
            if ((j6 & 141825) != 0) {
                kotlin.jvm.internal.m.d(this.B, i7);
                kotlin.jvm.internal.m.d(this.C, i8);
            }
            if ((j6 & 131072) != 0) {
                com.facebook.appevents.c.Q(this.B, true);
                com.facebook.appevents.c.Q(this.C, true);
                com.facebook.appevents.c.Q(this.E, true);
                com.facebook.appevents.c.Q(this.F, true);
            }
            if ((j6 & 199441) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
            }
            if ((j6 & 147457) != 0) {
                com.bumptech.glide.d.y0(this.D, spanned);
            }
            if ((j6 & 131075) != 0) {
                com.facebook.appevents.c.z0(this.D, z4);
            }
            if ((j6 & 131089) != 0) {
                boolean z66 = z24;
                in.swiggy.android.feature.home.bookinghud.f.X(this.E, z66);
                in.swiggy.android.feature.home.bookinghud.f.X(this.F, z66);
            }
            if ((j6 & 133889) != 0) {
                kotlin.jvm.internal.m.d(this.E, i9);
            }
            if ((j6 & 131841) != 0) {
                kotlin.jvm.internal.m.d(this.F, i6);
            }
            if ((j6 & 133153) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
            }
            if ((j6 & 199185) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
            }
            if ((j6 & 163841) != 0) {
                com.facebook.appevents.c.W(this.G, str, null, null, null, null);
            }
            if ((j6 & 131081) != 0) {
                com.bumptech.glide.d.y0(this.H, str2);
            }
            if ((j6 & 131137) != 0) {
                kotlin.jvm.internal.m.d(this.H, i5);
                appCompatImageView = this.I;
                appCompatImageView.getClass();
                ViewGroup.LayoutParams layoutParams7 = appCompatImageView.getLayoutParams();
                eVar = layoutParams7 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams7 : null;
                if (eVar != null) {
                    eVar.F = c2;
                    appCompatImageView.setLayoutParams(eVar);
                }
            }
            if ((j6 & 131077) != 0) {
                this.H.setTextColor(textColor3);
            }
            if ((j6 & 131201) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
            }
        }
        z32 = false;
        if ((j6 & 199441) != 0) {
            if (z27) {
                z37 = z31;
            } else {
                z37 = false;
            }
            z34 = z37;
        } else {
            z34 = false;
        }
        j16 = j6 & 141825;
        if (j16 != 0) {
            if (z28) {
                z35 = z31;
            } else {
                z35 = false;
            }
            if (z28) {
                z36 = z30;
            } else {
                z36 = false;
            }
            if (j16 != 0) {
                if (z35) {
                    j20 = 9007199254740992L;
                } else {
                    j20 = 4503599627370496L;
                }
                j6 |= j20;
            }
            if ((j6 & 141825) != 0) {
                if (z36) {
                    j19 = 2305843009213693952L;
                } else {
                    j19 = FileUtils.ONE_EB;
                }
                j6 |= j19;
            }
            if (z35) {
                i11 = 0;
            } else {
                i11 = 4;
            }
            if (z36) {
                i12 = 0;
            } else {
                i12 = 4;
            }
            i7 = i11;
            i8 = i12;
        } else {
            i7 = 0;
            i8 = 0;
        }
        j17 = j6 & 133889;
        if (j17 != 0) {
            if (!z29) {
                z31 = false;
            }
            if (j17 != 0) {
                if (z31) {
                    j18 = 2147483648L;
                } else {
                    j18 = FileUtils.ONE_GB;
                }
                j6 |= j18;
            }
            if (z31) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            i9 = i10;
        } else {
            i9 = 0;
        }
        if ((j6 & 198689) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.o(this.w, textStyle);
        }
        if ((j6 & 131073) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
            in.swiggy.android.commonapp.bindingadapters.c.p0(this.I, strB);
            if (androidx.databinding.z.p >= 4) {
                this.D.setContentDescription(string);
                this.I.setContentDescription(strB);
            }
        }
        if ((j6 & 135169) != 0) {
            this.w.setTextColor(textColor);
            this.B.setEnabled(z3);
            this.C.setEnabled(z3);
            this.D.setTextColor(textColor2);
            this.E.setEnabled(z3);
            this.F.setEnabled(z3);
        }
        if ((j6 & 132097) != 0) {
            this.w.setImportantForAccessibility(i3);
            this.B.setImportantForAccessibility(i3);
            this.C.setImportantForAccessibility(i3);
            this.D.setImportantForAccessibility(i3);
            this.E.setImportantForAccessibility(i3);
            this.F.setImportantForAccessibility(i3);
            this.G.setImportantForAccessibility(i3);
            this.I.setImportantForAccessibility(i3);
        }
        if ((j6 & 207377) != 0) {
            constraintLayout = this.z;
            constraintLayout.getClass();
            if (z33) {
                AppCompatCheckBox appCompatCheckBox15 = (AppCompatCheckBox) constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_swiggy);
                View viewFindViewById15 = constraintLayout.findViewById(in.swiggy.android.dish.g.check_box_bg_view);
                Animation animationLoadAnimation15 = AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                animationLoadAnimation15.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById15, constraintLayout, 0));
                appCompatCheckBox15.startAnimation(animationLoadAnimation15);
            }
            constraintLayout2 = this.A;
            constraintLayout2.getClass();
            if (z32) {
                AppCompatCheckBox appCompatCheckBox16 = (AppCompatCheckBox) constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_toing);
                View viewFindViewById16 = constraintLayout2.findViewById(in.swiggy.android.dish.g.check_box_bg_view_toing);
                Animation animationLoadAnimation16 = AnimationUtils.loadAnimation(constraintLayout2.getContext(), in.swiggy.android.dish.b.checkbox_scale_animation);
                animationLoadAnimation16.setAnimationListener(new in.swiggy.android.dish.adapter.b(viewFindViewById16, constraintLayout2, i2));
                appCompatCheckBox16.startAnimation(animationLoadAnimation16);
            }
        }
        if ((j6 & 131105) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.O(this.B, z2);
            in.swiggy.android.feature.home.bookinghud.f.O(this.C, z2);
            in.swiggy.android.feature.home.bookinghud.f.O(this.E, z2);
            in.swiggy.android.feature.home.bookinghud.f.O(this.F, z2);
        }
        if ((j6 & 196609) != 0) {
            in.swiggy.android.discovery.b.P(this.B, z13);
            in.swiggy.android.discovery.b.P(this.C, z13);
            in.swiggy.android.utils.toolargetool.d.F(this.E, z13);
            in.swiggy.android.utils.toolargetool.d.F(this.F, z13);
        }
        if ((j6 & 141825) != 0) {
            kotlin.jvm.internal.m.d(this.B, i7);
            kotlin.jvm.internal.m.d(this.C, i8);
        }
        if ((j6 & 131072) != 0) {
            com.facebook.appevents.c.Q(this.B, true);
            com.facebook.appevents.c.Q(this.C, true);
            com.facebook.appevents.c.Q(this.E, true);
            com.facebook.appevents.c.Q(this.F, true);
        }
        if ((j6 & 199441) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.Y(this.K, z34);
        }
        if ((j6 & 147457) != 0) {
            com.bumptech.glide.d.y0(this.D, spanned);
        }
        if ((j6 & 131075) != 0) {
            com.facebook.appevents.c.z0(this.D, z4);
        }
        if ((j6 & 131089) != 0) {
            boolean z67 = z24;
            in.swiggy.android.feature.home.bookinghud.f.X(this.E, z67);
            in.swiggy.android.feature.home.bookinghud.f.X(this.F, z67);
        }
        if ((j6 & 133889) != 0) {
            kotlin.jvm.internal.m.d(this.E, i9);
        }
        if ((j6 & 131841) != 0) {
            kotlin.jvm.internal.m.d(this.F, i6);
        }
        if ((j6 & 133153) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.j(this.G, z17);
        }
        if ((j6 & 199185) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.b0(this.G, z23, h1Var2, z30);
        }
        if ((j6 & 163841) != 0) {
            com.facebook.appevents.c.W(this.G, str, null, null, null, null);
        }
        if ((j6 & 131081) != 0) {
            com.bumptech.glide.d.y0(this.H, str2);
        }
        if ((j6 & 131137) != 0) {
            kotlin.jvm.internal.m.d(this.H, i5);
            appCompatImageView = this.I;
            appCompatImageView.getClass();
            ViewGroup.LayoutParams layoutParams8 = appCompatImageView.getLayoutParams();
            eVar = layoutParams8 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams8 : null;
            if (eVar != null) {
                eVar.F = c2;
                appCompatImageView.setLayoutParams(eVar);
            }
        }
        if ((j6 & 131077) != 0) {
            this.H.setTextColor(textColor3);
        }
        if ((j6 & 131201) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.p(this.H, textStyleV8);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.M == 0 && this.N == 0) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 131072L;
            this.N = 0L;
        }
        C();
    }
}
