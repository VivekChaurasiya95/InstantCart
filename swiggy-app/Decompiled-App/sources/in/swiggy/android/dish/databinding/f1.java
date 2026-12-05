package in.swiggy.android.dish.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dish.views.CustomClockView;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final DlsTextView A;
    public final DlsStrikethroughTextView B;
    public final DlsTextView C;
    public final AppCompatImageView D;
    public in.swiggy.android.dish.customisation.viewmodels.i0 E;
    public final CustomClockView F;
    public w0 G;
    public long H;
    public final DlsTextView w;
    public final AppCompatRadioButton x;
    public final AppCompatRadioButton y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.radio_button, 9);
        sparseIntArray.put(in.swiggy.android.dish.g.variantNamee, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(androidx.databinding.g gVar, View view) {
        super(17, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, I);
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) objArrX[3];
        AppCompatRadioButton appCompatRadioButton2 = (AppCompatRadioButton) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.w = dlsTextView;
        this.x = appCompatRadioButton;
        this.y = appCompatRadioButton2;
        this.z = constraintLayout;
        this.A = dlsTextView2;
        this.B = dlsStrikethroughTextView;
        this.C = dlsTextView3;
        this.D = appCompatImageView;
        this.H = -1L;
        CustomClockView customClockView = (CustomClockView) objArrX[2];
        this.F = customClockView;
        customClockView.setTag(null);
        dlsTextView.setTag(null);
        appCompatRadioButton.setTag(null);
        appCompatRadioButton2.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
        dlsStrikethroughTextView.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 65536;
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
        in.swiggy.android.dish.customisation.viewmodels.i0 i0Var = (in.swiggy.android.dish.customisation.viewmodels.i0) obj;
        R(3, i0Var);
        this.E = i0Var;
        synchronized (this) {
            this.H |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:135:0x021b  */
    /* JADX WARN: Code duplicated, block: B:137:0x021f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0224  */
    /* JADX WARN: Code duplicated, block: B:142:0x022e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0235  */
    /* JADX WARN: Code duplicated, block: B:147:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0243  */
    /* JADX WARN: Code duplicated, block: B:150:0x0248  */
    /* JADX WARN: Code duplicated, block: B:153:0x0252  */
    /* JADX WARN: Code duplicated, block: B:154:0x0259  */
    /* JADX WARN: Code duplicated, block: B:158:0x0265 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0267  */
    /* JADX WARN: Code duplicated, block: B:161:0x026c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0276  */
    /* JADX WARN: Code duplicated, block: B:165:0x0279  */
    /* JADX WARN: Code duplicated, block: B:167:0x027c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x027e  */
    /* JADX WARN: Code duplicated, block: B:16:0x007a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0289  */
    /* JADX WARN: Code duplicated, block: B:172:0x028c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0298 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x029a  */
    /* JADX WARN: Code duplicated, block: B:177:0x029d  */
    /* JADX WARN: Code duplicated, block: B:180:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:194:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:196:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:199:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x02df  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:204:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:207:0x0301 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0303  */
    /* JADX WARN: Code duplicated, block: B:209:0x0306  */
    /* JADX WARN: Code duplicated, block: B:212:0x030f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0312  */
    /* JADX WARN: Code duplicated, block: B:215:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0317  */
    /* JADX WARN: Code duplicated, block: B:218:0x031f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0325  */
    /* JADX WARN: Code duplicated, block: B:221:0x0329  */
    /* JADX WARN: Code duplicated, block: B:222:0x032b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0330  */
    /* JADX WARN: Code duplicated, block: B:227:0x033b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0345  */
    /* JADX WARN: Code duplicated, block: B:232:0x0349  */
    /* JADX WARN: Code duplicated, block: B:234:0x034e  */
    /* JADX WARN: Code duplicated, block: B:237:0x0356  */
    /* JADX WARN: Code duplicated, block: B:239:0x038e  */
    /* JADX WARN: Code duplicated, block: B:240:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:276:0x0480  */
    /* JADX WARN: Code duplicated, block: B:279:0x0487 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:280:0x0489  */
    /* JADX WARN: Code duplicated, block: B:281:0x048c  */
    /* JADX WARN: Code duplicated, block: B:283:0x0490 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x0492  */
    /* JADX WARN: Code duplicated, block: B:286:0x0498  */
    /* JADX WARN: Code duplicated, block: B:287:0x049c  */
    /* JADX WARN: Code duplicated, block: B:290:0x04a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:292:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:294:0x04b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:296:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:299:0x04c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:302:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:303:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:306:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:308:0x04da  */
    /* JADX WARN: Code duplicated, block: B:310:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:313:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:316:0x04f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:317:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:318:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:321:0x04ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:322:0x0501  */
    /* JADX WARN: Code duplicated, block: B:323:0x0504  */
    /* JADX WARN: Code duplicated, block: B:324:0x0507  */
    /* JADX WARN: Code duplicated, block: B:327:0x0516 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x0518  */
    /* JADX WARN: Code duplicated, block: B:330:0x051d  */
    /* JADX WARN: Code duplicated, block: B:333:0x0525  */
    /* JADX WARN: Code duplicated, block: B:334:0x0528  */
    /* JADX WARN: Code duplicated, block: B:336:0x052d  */
    /* JADX WARN: Code duplicated, block: B:339:0x0537 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x0539  */
    /* JADX WARN: Code duplicated, block: B:341:0x053c  */
    /* JADX WARN: Code duplicated, block: B:343:0x0540 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:344:0x0542  */
    /* JADX WARN: Code duplicated, block: B:346:0x054a  */
    /* JADX WARN: Code duplicated, block: B:348:0x0552  */
    /* JADX WARN: Code duplicated, block: B:349:0x0555  */
    /* JADX WARN: Code duplicated, block: B:351:0x055e  */
    /* JADX WARN: Code duplicated, block: B:354:0x0568 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:355:0x056a  */
    /* JADX WARN: Code duplicated, block: B:356:0x056d  */
    /* JADX WARN: Code duplicated, block: B:358:0x0571 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:359:0x0573  */
    /* JADX WARN: Code duplicated, block: B:361:0x0578  */
    /* JADX WARN: Code duplicated, block: B:362:0x057b  */
    /* JADX WARN: Code duplicated, block: B:365:0x0583 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:366:0x0585  */
    /* JADX WARN: Code duplicated, block: B:367:0x0588  */
    /* JADX WARN: Code duplicated, block: B:369:0x0591  */
    /* JADX WARN: Code duplicated, block: B:372:0x059a  */
    /* JADX WARN: Code duplicated, block: B:374:0x059e  */
    /* JADX WARN: Code duplicated, block: B:376:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:379:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:380:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:381:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:384:0x05c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:385:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:387:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:390:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:392:0x05da  */
    /* JADX WARN: Code duplicated, block: B:396:0x05e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:397:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:398:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:400:0x05ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:401:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:403:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:404:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:407:0x0604 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:408:0x0606  */
    /* JADX WARN: Code duplicated, block: B:409:0x0609  */
    /* JADX WARN: Code duplicated, block: B:411:0x060d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:412:0x060f  */
    /* JADX WARN: Code duplicated, block: B:414:0x0615  */
    /* JADX WARN: Code duplicated, block: B:417:0x061c  */
    /* JADX WARN: Code duplicated, block: B:418:0x061e A[PHI: r71
  0x061e: PHI (r71v8 long) = (r71v7 long), (r71v15 long) binds: [B:406:0x0602, B:415:0x0619] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:421:0x0625 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:423:0x0628  */
    /* JADX WARN: Code duplicated, block: B:425:0x062c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:426:0x062e  */
    /* JADX WARN: Code duplicated, block: B:428:0x0636  */
    /* JADX WARN: Code duplicated, block: B:429:0x063a  */
    /* JADX WARN: Code duplicated, block: B:432:0x0647 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:433:0x0649  */
    /* JADX WARN: Code duplicated, block: B:435:0x0650  */
    /* JADX WARN: Code duplicated, block: B:438:0x0658  */
    /* JADX WARN: Code duplicated, block: B:441:0x0661  */
    /* JADX WARN: Code duplicated, block: B:444:0x066b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:445:0x066d  */
    /* JADX WARN: Code duplicated, block: B:446:0x0670  */
    /* JADX WARN: Code duplicated, block: B:448:0x0679  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:451:0x0682 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:453:0x0685  */
    /* JADX WARN: Code duplicated, block: B:455:0x0689 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:456:0x068b  */
    /* JADX WARN: Code duplicated, block: B:458:0x0691  */
    /* JADX WARN: Code duplicated, block: B:460:0x0697  */
    /* JADX WARN: Code duplicated, block: B:461:0x069a  */
    /* JADX WARN: Code duplicated, block: B:463:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:466:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:467:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:470:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:473:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:481:0x070e  */
    /* JADX WARN: Code duplicated, block: B:484:0x0719  */
    /* JADX WARN: Code duplicated, block: B:486:0x071e  */
    /* JADX WARN: Code duplicated, block: B:490:0x0740  */
    /* JADX WARN: Code duplicated, block: B:493:0x0753  */
    /* JADX WARN: Code duplicated, block: B:496:0x0763  */
    /* JADX WARN: Code duplicated, block: B:499:0x077a  */
    /* JADX WARN: Code duplicated, block: B:502:0x0788  */
    /* JADX WARN: Code duplicated, block: B:505:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:508:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:511:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:514:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:517:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:519:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:522:0x0800  */
    /* JADX WARN: Code duplicated, block: B:525:0x080d  */
    /* JADX WARN: Code duplicated, block: B:528:0x081a  */
    /* JADX WARN: Code duplicated, block: B:531:0x0827  */
    /* JADX WARN: Code duplicated, block: B:534:0x0834  */
    /* JADX WARN: Code duplicated, block: B:537:0x0841  */
    /* JADX WARN: Code duplicated, block: B:544:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        TextColor textColor;
        String str;
        TextColor textColor2;
        Spanned spanned;
        String str2;
        String strE;
        w0 w0Var;
        String str3;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        String str4;
        String str5;
        TextStyleV2 textStyleV2;
        TextColor textColor3;
        int iF;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        String str6;
        ObservableBoolean observableBoolean4;
        boolean z10;
        boolean z11;
        ObservableBoolean observableBoolean5;
        boolean z12;
        boolean z13;
        boolean z14;
        long j7;
        boolean z15;
        long j8;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        ObservableBoolean observableBoolean6;
        long j9;
        TextStyle textStyle;
        long j10;
        boolean z20;
        boolean z21;
        TextStyle textStyle2;
        boolean z22;
        long j11;
        boolean z23;
        long j12;
        int i3;
        long j13;
        boolean z24;
        boolean z25;
        boolean z26;
        long j14;
        int i4;
        AppCompatImageView appCompatImageView;
        androidx.constraintlayout.widget.e eVar;
        int i5;
        long j15;
        boolean z27;
        ObservableBoolean observableBoolean7;
        long j16;
        boolean z28;
        long j17;
        long j18;
        ObservableBoolean observableBoolean8;
        boolean z29;
        ObservableBoolean observableBoolean9;
        boolean z30;
        long j19;
        boolean z31;
        TextStyle textStyle3;
        long j20;
        ObservableBoolean observableBoolean10;
        long j21;
        long j22;
        TextStyleV2 textStyleV3;
        String str7;
        String str8;
        boolean z32;
        boolean z33;
        Spanned spanned2;
        ObservableBoolean observableBoolean11;
        boolean z34;
        TextColor textColor4;
        TextColor textColor5;
        String str9;
        long j23;
        String str10;
        long j24;
        long j25;
        boolean z35;
        long j26;
        boolean z36;
        long j27;
        long j28;
        float f3;
        ObservableBoolean observableBoolean12;
        boolean z37;
        long j29;
        int i6;
        long j30;
        ObservableBoolean observableBoolean13;
        boolean z38;
        long j31;
        ObservableBoolean observableBoolean14;
        ObservableBoolean observableBoolean15;
        boolean z39;
        long j32;
        ObservableField observableField;
        ObservableField observableField2;
        String str11;
        String strA;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.i0 i0Var = this.E;
        long j33 = 262143 & j2;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j33 != 0) {
            if ((j2 & 131081) == 0) {
                textStyleV3 = null;
            } else {
                ObservableField observableField3 = i0Var != null ? i0Var.v : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    textStyleV3 = (TextStyleV2) observableField3.e();
                } else {
                    textStyleV3 = null;
                }
            }
            long j34 = j2 & 132362;
            if (j34 != 0) {
                observableBoolean = i0Var != null ? i0Var.f43456m : null;
                R(1, observableBoolean);
                j3 = 34359738368L;
                z5 = observableBoolean != null ? observableBoolean.b : false;
                if (j34 != 0) {
                    j2 = z5 ? j2 | 8796093022208L : j2 | 4398046511104L;
                }
                if ((j2 & 131338) != 0) {
                    j2 = z5 ? j2 | 140737488355328L : j2 | 70368744177664L;
                }
            } else {
                j3 = 34359738368L;
                observableBoolean = null;
                z5 = false;
            }
            if ((j2 & 131084) == 0) {
                str7 = null;
            } else {
                ObservableField observableField4 = i0Var != null ? i0Var.f43454k : null;
                R(2, observableField4);
                if (observableField4 != null) {
                    str7 = (String) observableField4.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 131096) != 0) {
                ObservableField observableField5 = i0Var != null ? i0Var.p : null;
                R(4, observableField5);
                iF = androidx.databinding.z.F(observableField5 != null ? (Integer) observableField5.e() : null);
            } else {
                iF = 0;
            }
            long j35 = j2 & 131112;
            j4 = 139272;
            if (j35 != 0) {
                ObservableBoolean observableBoolean16 = i0Var != null ? i0Var.f43451h : null;
                R(5, observableBoolean16);
                z = observableBoolean16 != null ? observableBoolean16.b : false;
                if (j35 != 0) {
                    j2 |= z ? 136314880L : 68157440L;
                }
                textColor2 = z ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                textColor = z ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
            } else {
                textColor2 = null;
                textColor = null;
                z = false;
            }
            long j36 = j2 & 131080;
            if (j36 != 0) {
                j5 = 133128;
                Variation variation = i0Var != null ? i0Var.f43449f : null;
                if (variation != null) {
                    str11 = variation.mName;
                    strA = variation.a();
                    strE = variation.e();
                } else {
                    str11 = null;
                    strE = null;
                    strA = null;
                }
                String strTrim = str11 != null ? str11.trim() : null;
                String string = this.w.getResources().getString(in.swiggy.android.dish.j.menu_price_content_description, strA);
                long j37 = j2;
                String string2 = this.B.getResources().getString(in.swiggy.android.dish.j.menu_price_content_description, strA);
                boolean z40 = strTrim == null;
                if (j36 != 0) {
                    j37 |= z40 ? 524288L : 262144L;
                }
                z32 = z40;
                str8 = strTrim;
                str3 = string;
                str2 = string2;
                j2 = j37;
            } else {
                j5 = 133128;
                str2 = null;
                str3 = null;
                str8 = null;
                strE = null;
                z32 = false;
            }
            long j38 = j2;
            if ((j2 & 131144) == 0) {
                z33 = false;
            } else {
                ObservableBoolean observableBoolean17 = i0Var != null ? i0Var.f43452i : null;
                R(6, observableBoolean17);
                if (observableBoolean17 != null) {
                    z33 = observableBoolean17.b;
                } else {
                    z33 = false;
                }
            }
            boolean z41 = z33;
            if ((j38 & 131208) == 0) {
                spanned2 = null;
            } else {
                ObservableField observableField6 = i0Var != null ? i0Var.f43453j : null;
                R(7, observableField6);
                if (observableField6 != null) {
                    spanned2 = (Spanned) observableField6.e();
                } else {
                    spanned2 = null;
                }
            }
            if ((j38 & 201992) != 0) {
                if (i0Var != null) {
                    ObservableBoolean observableBoolean18 = i0Var.s;
                    w0 w0Var2 = this.G;
                    if (w0Var2 == null) {
                        w0Var2 = new w0(7);
                        this.G = w0Var2;
                    }
                    w0Var2.b = i0Var;
                    w0Var = w0Var2;
                    observableBoolean11 = observableBoolean18;
                } else {
                    spanned2 = spanned2;
                    observableBoolean11 = null;
                    w0Var = null;
                }
                R(8, observableBoolean11);
                z34 = observableBoolean11 != null ? observableBoolean11.b : false;
                if ((j38 & 131592) != 0) {
                    observableBoolean3 = observableBoolean11;
                    if (i0Var != null) {
                        observableField2 = i0Var.u;
                    } else {
                        observableField2 = null;
                    }
                    z8 = z34;
                    R(9, observableField2);
                    if (observableField2 != null) {
                        textColor4 = (TextColor) observableField2.e();
                    }
                    if ((j38 & j5) != 0) {
                        if (i0Var != null) {
                            observableField = i0Var.t;
                        } else {
                            observableField = null;
                        }
                        textColor5 = textColor4;
                        R(11, observableField);
                        if (observableField != null) {
                            str9 = (String) observableField.e();
                        }
                        j23 = j38 & 201994;
                        str10 = str9;
                        if (j23 != 0) {
                            if (i0Var != null) {
                                observableBoolean15 = i0Var.w;
                            } else {
                                observableBoolean15 = null;
                            }
                            R(12, observableBoolean15);
                            if (observableBoolean15 != null) {
                                z39 = observableBoolean15.b;
                            } else {
                                z39 = false;
                            }
                            if (j23 != 0) {
                                if (z39) {
                                    j32 = 562949953421312L;
                                } else {
                                    j32 = 281474976710656L;
                                }
                                j38 |= j32;
                            }
                            long j39 = j38;
                            z3 = z39;
                            j24 = j39;
                        } else {
                            j24 = j38;
                            z3 = false;
                        }
                        j25 = j24;
                        if ((j24 & 139272) == 0) {
                            z35 = false;
                        } else {
                            if (i0Var != null) {
                                observableBoolean14 = i0Var.f43455l;
                            } else {
                                observableBoolean14 = null;
                            }
                            R(13, observableBoolean14);
                            if (observableBoolean14 != null) {
                                z35 = observableBoolean14.b;
                            } else {
                                z35 = false;
                            }
                        }
                        if ((j25 & 214024) != 0) {
                            if (i0Var != null) {
                                observableBoolean13 = i0Var.x;
                            } else {
                                observableBoolean13 = null;
                            }
                            R(14, observableBoolean13);
                            if (observableBoolean13 != null) {
                                z38 = observableBoolean13.b;
                            } else {
                                z38 = false;
                            }
                            if ((j25 & 148488) != 0) {
                                if (z38) {
                                    j25 |= j3;
                                } else {
                                    j25 |= 17179869184L;
                                }
                            }
                            if ((j25 & 214024) != 0) {
                                if (z38) {
                                    j31 = 137438953472L;
                                } else {
                                    j31 = 68719476736L;
                                }
                                j25 |= j31;
                            }
                            long j40 = j25;
                            z36 = z38;
                            j26 = j40;
                        } else {
                            j26 = j25;
                            z36 = false;
                        }
                        j27 = j26 & 163848;
                        j28 = j26;
                        if (j27 != 0) {
                            if (i0Var != null) {
                                observableBoolean12 = i0Var.n;
                            } else {
                                observableBoolean12 = null;
                            }
                            R(15, observableBoolean12);
                            if (observableBoolean12 != null) {
                                z37 = observableBoolean12.b;
                            } else {
                                z37 = false;
                            }
                            if (j27 != 0) {
                                if (z37) {
                                    j30 = 2286984185774080L;
                                } else {
                                    j30 = 1143492092887040L;
                                }
                                j29 = j28 | j30;
                            } else {
                                j29 = j28;
                            }
                            if (z37) {
                                i6 = 0;
                            } else {
                                i6 = 8;
                            }
                            if (!z37) {
                                f4 = 0.5f;
                            }
                            float f5 = f4;
                            i2 = i6;
                            j26 = j29;
                            f3 = f5;
                        } else {
                            f3 = 0.0f;
                            i2 = 0;
                        }
                        if ((j26 & 196616) != 0) {
                            long j41 = j26;
                            if (i0Var != null) {
                                observableBoolean2 = i0Var.f43450g;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(16, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z6 = observableBoolean2.b;
                            } else {
                                z6 = false;
                            }
                            Spanned spanned3 = spanned2;
                            z7 = z32;
                            z2 = z41;
                            float f6 = f3;
                            textStyleV2 = textStyleV3;
                            str = str10;
                            z9 = z35;
                            j6 = j41;
                            textColor3 = textColor5;
                            f2 = f6;
                            str4 = str8;
                            z4 = z36;
                            str5 = str7;
                            spanned = spanned3;
                        } else {
                            long j42 = j26;
                            iF = iF;
                            strE = strE;
                            i2 = i2;
                            textColor = textColor;
                            observableBoolean = observableBoolean;
                            z5 = z5;
                            textColor2 = textColor2;
                            str2 = str2;
                            str3 = str3;
                            z = z;
                            w0Var = w0Var;
                            z3 = z3;
                            z6 = false;
                            Spanned spanned4 = spanned2;
                            z7 = z32;
                            z2 = z41;
                            observableBoolean2 = null;
                            float f7 = f3;
                            textStyleV2 = textStyleV3;
                            str = str10;
                            z9 = z35;
                            j6 = j42;
                            textColor3 = textColor5;
                            f2 = f7;
                            str4 = str8;
                            z4 = z36;
                            str5 = str7;
                            spanned = spanned4;
                        }
                    } else {
                        textColor5 = textColor4;
                    }
                    str9 = null;
                    j23 = j38 & 201994;
                    str10 = str9;
                    if (j23 != 0) {
                        if (i0Var != null) {
                            observableBoolean15 = i0Var.w;
                        } else {
                            observableBoolean15 = null;
                        }
                        R(12, observableBoolean15);
                        if (observableBoolean15 != null) {
                            z39 = observableBoolean15.b;
                        } else {
                            z39 = false;
                        }
                        if (j23 != 0) {
                            if (z39) {
                                j32 = 562949953421312L;
                            } else {
                                j32 = 281474976710656L;
                            }
                            j38 |= j32;
                        }
                        long j310 = j38;
                        z3 = z39;
                        j24 = j310;
                    } else {
                        j24 = j38;
                        z3 = false;
                    }
                    j25 = j24;
                    if ((j24 & 139272) == 0) {
                        z35 = false;
                    } else {
                        if (i0Var != null) {
                            observableBoolean14 = i0Var.f43455l;
                        } else {
                            observableBoolean14 = null;
                        }
                        R(13, observableBoolean14);
                        if (observableBoolean14 != null) {
                            z35 = observableBoolean14.b;
                        } else {
                            z35 = false;
                        }
                    }
                    if ((j25 & 214024) != 0) {
                        if (i0Var != null) {
                            observableBoolean13 = i0Var.x;
                        } else {
                            observableBoolean13 = null;
                        }
                        R(14, observableBoolean13);
                        if (observableBoolean13 != null) {
                            z38 = observableBoolean13.b;
                        } else {
                            z38 = false;
                        }
                        if ((j25 & 148488) != 0) {
                            if (z38) {
                                j25 |= j3;
                            } else {
                                j25 |= 17179869184L;
                            }
                        }
                        if ((j25 & 214024) != 0) {
                            if (z38) {
                                j31 = 137438953472L;
                            } else {
                                j31 = 68719476736L;
                            }
                            j25 |= j31;
                        }
                        long j43 = j25;
                        z36 = z38;
                        j26 = j43;
                    } else {
                        j26 = j25;
                        z36 = false;
                    }
                    j27 = j26 & 163848;
                    j28 = j26;
                    if (j27 != 0) {
                        if (i0Var != null) {
                            observableBoolean12 = i0Var.n;
                        } else {
                            observableBoolean12 = null;
                        }
                        R(15, observableBoolean12);
                        if (observableBoolean12 != null) {
                            z37 = observableBoolean12.b;
                        } else {
                            z37 = false;
                        }
                        if (j27 != 0) {
                            if (z37) {
                                j30 = 2286984185774080L;
                            } else {
                                j30 = 1143492092887040L;
                            }
                            j29 = j28 | j30;
                        } else {
                            j29 = j28;
                        }
                        if (z37) {
                            i6 = 0;
                        } else {
                            i6 = 8;
                        }
                        if (!z37) {
                            f4 = 0.5f;
                        }
                        float f8 = f4;
                        i2 = i6;
                        j26 = j29;
                        f3 = f8;
                    } else {
                        f3 = 0.0f;
                        i2 = 0;
                    }
                    if ((j26 & 196616) != 0) {
                        long j44 = j26;
                        if (i0Var != null) {
                            observableBoolean2 = i0Var.f43450g;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(16, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z6 = observableBoolean2.b;
                        } else {
                            z6 = false;
                        }
                        Spanned spanned5 = spanned2;
                        z7 = z32;
                        z2 = z41;
                        float f9 = f3;
                        textStyleV2 = textStyleV3;
                        str = str10;
                        z9 = z35;
                        j6 = j44;
                        textColor3 = textColor5;
                        f2 = f9;
                        str4 = str8;
                        z4 = z36;
                        str5 = str7;
                        spanned = spanned5;
                    } else {
                        long j45 = j26;
                        iF = iF;
                        strE = strE;
                        i2 = i2;
                        textColor = textColor;
                        observableBoolean = observableBoolean;
                        z5 = z5;
                        textColor2 = textColor2;
                        str2 = str2;
                        str3 = str3;
                        z = z;
                        w0Var = w0Var;
                        z3 = z3;
                        z6 = false;
                        Spanned spanned6 = spanned2;
                        z7 = z32;
                        z2 = z41;
                        observableBoolean2 = null;
                        float f10 = f3;
                        textStyleV2 = textStyleV3;
                        str = str10;
                        z9 = z35;
                        j6 = j45;
                        textColor3 = textColor5;
                        f2 = f10;
                        str4 = str8;
                        z4 = z36;
                        str5 = str7;
                        spanned = spanned6;
                    }
                } else {
                    observableBoolean3 = observableBoolean11;
                    z8 = z34;
                }
                textColor4 = null;
                if ((j38 & j5) != 0) {
                    if (i0Var != null) {
                        observableField = i0Var.t;
                    } else {
                        observableField = null;
                    }
                    textColor5 = textColor4;
                    R(11, observableField);
                    if (observableField != null) {
                        str9 = (String) observableField.e();
                    }
                    j23 = j38 & 201994;
                    str10 = str9;
                    if (j23 != 0) {
                        if (i0Var != null) {
                            observableBoolean15 = i0Var.w;
                        } else {
                            observableBoolean15 = null;
                        }
                        R(12, observableBoolean15);
                        if (observableBoolean15 != null) {
                            z39 = observableBoolean15.b;
                        } else {
                            z39 = false;
                        }
                        if (j23 != 0) {
                            if (z39) {
                                j32 = 562949953421312L;
                            } else {
                                j32 = 281474976710656L;
                            }
                            j38 |= j32;
                        }
                        long j311 = j38;
                        z3 = z39;
                        j24 = j311;
                    } else {
                        j24 = j38;
                        z3 = false;
                    }
                    j25 = j24;
                    if ((j24 & 139272) == 0) {
                        z35 = false;
                    } else {
                        if (i0Var != null) {
                            observableBoolean14 = i0Var.f43455l;
                        } else {
                            observableBoolean14 = null;
                        }
                        R(13, observableBoolean14);
                        if (observableBoolean14 != null) {
                            z35 = observableBoolean14.b;
                        } else {
                            z35 = false;
                        }
                    }
                    if ((j25 & 214024) != 0) {
                        if (i0Var != null) {
                            observableBoolean13 = i0Var.x;
                        } else {
                            observableBoolean13 = null;
                        }
                        R(14, observableBoolean13);
                        if (observableBoolean13 != null) {
                            z38 = observableBoolean13.b;
                        } else {
                            z38 = false;
                        }
                        if ((j25 & 148488) != 0) {
                            if (z38) {
                                j25 |= j3;
                            } else {
                                j25 |= 17179869184L;
                            }
                        }
                        if ((j25 & 214024) != 0) {
                            if (z38) {
                                j31 = 137438953472L;
                            } else {
                                j31 = 68719476736L;
                            }
                            j25 |= j31;
                        }
                        long j46 = j25;
                        z36 = z38;
                        j26 = j46;
                    } else {
                        j26 = j25;
                        z36 = false;
                    }
                    j27 = j26 & 163848;
                    j28 = j26;
                    if (j27 != 0) {
                        if (i0Var != null) {
                            observableBoolean12 = i0Var.n;
                        } else {
                            observableBoolean12 = null;
                        }
                        R(15, observableBoolean12);
                        if (observableBoolean12 != null) {
                            z37 = observableBoolean12.b;
                        } else {
                            z37 = false;
                        }
                        if (j27 != 0) {
                            if (z37) {
                                j30 = 2286984185774080L;
                            } else {
                                j30 = 1143492092887040L;
                            }
                            j29 = j28 | j30;
                        } else {
                            j29 = j28;
                        }
                        if (z37) {
                            i6 = 0;
                        } else {
                            i6 = 8;
                        }
                        if (!z37) {
                            f4 = 0.5f;
                        }
                        float f11 = f4;
                        i2 = i6;
                        j26 = j29;
                        f3 = f11;
                    } else {
                        f3 = 0.0f;
                        i2 = 0;
                    }
                    if ((j26 & 196616) != 0) {
                        long j47 = j26;
                        if (i0Var != null) {
                            observableBoolean2 = i0Var.f43450g;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(16, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z6 = observableBoolean2.b;
                        } else {
                            z6 = false;
                        }
                        Spanned spanned7 = spanned2;
                        z7 = z32;
                        z2 = z41;
                        float f12 = f3;
                        textStyleV2 = textStyleV3;
                        str = str10;
                        z9 = z35;
                        j6 = j47;
                        textColor3 = textColor5;
                        f2 = f12;
                        str4 = str8;
                        z4 = z36;
                        str5 = str7;
                        spanned = spanned7;
                    } else {
                        long j48 = j26;
                        iF = iF;
                        strE = strE;
                        i2 = i2;
                        textColor = textColor;
                        observableBoolean = observableBoolean;
                        z5 = z5;
                        textColor2 = textColor2;
                        str2 = str2;
                        str3 = str3;
                        z = z;
                        w0Var = w0Var;
                        z3 = z3;
                        z6 = false;
                        Spanned spanned8 = spanned2;
                        z7 = z32;
                        z2 = z41;
                        observableBoolean2 = null;
                        float f13 = f3;
                        textStyleV2 = textStyleV3;
                        str = str10;
                        z9 = z35;
                        j6 = j48;
                        textColor3 = textColor5;
                        f2 = f13;
                        str4 = str8;
                        z4 = z36;
                        str5 = str7;
                        spanned = spanned8;
                    }
                } else {
                    textColor5 = textColor4;
                }
                str9 = null;
                j23 = j38 & 201994;
                str10 = str9;
                if (j23 != 0) {
                    if (i0Var != null) {
                        observableBoolean15 = i0Var.w;
                    } else {
                        observableBoolean15 = null;
                    }
                    R(12, observableBoolean15);
                    if (observableBoolean15 != null) {
                        z39 = observableBoolean15.b;
                    } else {
                        z39 = false;
                    }
                    if (j23 != 0) {
                        if (z39) {
                            j32 = 562949953421312L;
                        } else {
                            j32 = 281474976710656L;
                        }
                        j38 |= j32;
                    }
                    long j312 = j38;
                    z3 = z39;
                    j24 = j312;
                } else {
                    j24 = j38;
                    z3 = false;
                }
                j25 = j24;
                if ((j24 & 139272) == 0) {
                    z35 = false;
                } else {
                    if (i0Var != null) {
                        observableBoolean14 = i0Var.f43455l;
                    } else {
                        observableBoolean14 = null;
                    }
                    R(13, observableBoolean14);
                    if (observableBoolean14 != null) {
                        z35 = observableBoolean14.b;
                    } else {
                        z35 = false;
                    }
                }
                if ((j25 & 214024) != 0) {
                    if (i0Var != null) {
                        observableBoolean13 = i0Var.x;
                    } else {
                        observableBoolean13 = null;
                    }
                    R(14, observableBoolean13);
                    if (observableBoolean13 != null) {
                        z38 = observableBoolean13.b;
                    } else {
                        z38 = false;
                    }
                    if ((j25 & 148488) != 0) {
                        if (z38) {
                            j25 |= j3;
                        } else {
                            j25 |= 17179869184L;
                        }
                    }
                    if ((j25 & 214024) != 0) {
                        if (z38) {
                            j31 = 137438953472L;
                        } else {
                            j31 = 68719476736L;
                        }
                        j25 |= j31;
                    }
                    long j49 = j25;
                    z36 = z38;
                    j26 = j49;
                } else {
                    j26 = j25;
                    z36 = false;
                }
                j27 = j26 & 163848;
                j28 = j26;
                if (j27 != 0) {
                    if (i0Var != null) {
                        observableBoolean12 = i0Var.n;
                    } else {
                        observableBoolean12 = null;
                    }
                    R(15, observableBoolean12);
                    if (observableBoolean12 != null) {
                        z37 = observableBoolean12.b;
                    } else {
                        z37 = false;
                    }
                    if (j27 != 0) {
                        if (z37) {
                            j30 = 2286984185774080L;
                        } else {
                            j30 = 1143492092887040L;
                        }
                        j29 = j28 | j30;
                    } else {
                        j29 = j28;
                    }
                    if (z37) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    if (!z37) {
                        f4 = 0.5f;
                    }
                    float f14 = f4;
                    i2 = i6;
                    j26 = j29;
                    f3 = f14;
                } else {
                    f3 = 0.0f;
                    i2 = 0;
                }
                if ((j26 & 196616) != 0) {
                    long j410 = j26;
                    if (i0Var != null) {
                        observableBoolean2 = i0Var.f43450g;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(16, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    Spanned spanned9 = spanned2;
                    z7 = z32;
                    z2 = z41;
                    float f15 = f3;
                    textStyleV2 = textStyleV3;
                    str = str10;
                    z9 = z35;
                    j6 = j410;
                    textColor3 = textColor5;
                    f2 = f15;
                    str4 = str8;
                    z4 = z36;
                    str5 = str7;
                    spanned = spanned9;
                } else {
                    long j411 = j26;
                    iF = iF;
                    strE = strE;
                    i2 = i2;
                    textColor = textColor;
                    observableBoolean = observableBoolean;
                    z5 = z5;
                    textColor2 = textColor2;
                    str2 = str2;
                    str3 = str3;
                    z = z;
                    w0Var = w0Var;
                    z3 = z3;
                    z6 = false;
                    Spanned spanned10 = spanned2;
                    z7 = z32;
                    z2 = z41;
                    observableBoolean2 = null;
                    float f16 = f3;
                    textStyleV2 = textStyleV3;
                    str = str10;
                    z9 = z35;
                    j6 = j411;
                    textColor3 = textColor5;
                    f2 = f16;
                    str4 = str8;
                    z4 = z36;
                    str5 = str7;
                    spanned = spanned10;
                }
            } else {
                spanned2 = spanned2;
                observableBoolean11 = null;
                w0Var = null;
            }
            if ((j38 & 131592) != 0) {
                observableBoolean3 = observableBoolean11;
                if (i0Var != null) {
                    observableField2 = i0Var.u;
                } else {
                    observableField2 = null;
                }
                z8 = z34;
                R(9, observableField2);
                if (observableField2 != null) {
                    textColor4 = (TextColor) observableField2.e();
                }
                if ((j38 & j5) != 0) {
                    if (i0Var != null) {
                        observableField = i0Var.t;
                    } else {
                        observableField = null;
                    }
                    textColor5 = textColor4;
                    R(11, observableField);
                    if (observableField != null) {
                        str9 = (String) observableField.e();
                    }
                    j23 = j38 & 201994;
                    str10 = str9;
                    if (j23 != 0) {
                        if (i0Var != null) {
                            observableBoolean15 = i0Var.w;
                        } else {
                            observableBoolean15 = null;
                        }
                        R(12, observableBoolean15);
                        if (observableBoolean15 != null) {
                            z39 = observableBoolean15.b;
                        } else {
                            z39 = false;
                        }
                        if (j23 != 0) {
                            if (z39) {
                                j32 = 562949953421312L;
                            } else {
                                j32 = 281474976710656L;
                            }
                            j38 |= j32;
                        }
                        long j313 = j38;
                        z3 = z39;
                        j24 = j313;
                    } else {
                        j24 = j38;
                        z3 = false;
                    }
                    j25 = j24;
                    if ((j24 & 139272) == 0) {
                        z35 = false;
                    } else {
                        if (i0Var != null) {
                            observableBoolean14 = i0Var.f43455l;
                        } else {
                            observableBoolean14 = null;
                        }
                        R(13, observableBoolean14);
                        if (observableBoolean14 != null) {
                            z35 = observableBoolean14.b;
                        } else {
                            z35 = false;
                        }
                    }
                    if ((j25 & 214024) != 0) {
                        if (i0Var != null) {
                            observableBoolean13 = i0Var.x;
                        } else {
                            observableBoolean13 = null;
                        }
                        R(14, observableBoolean13);
                        if (observableBoolean13 != null) {
                            z38 = observableBoolean13.b;
                        } else {
                            z38 = false;
                        }
                        if ((j25 & 148488) != 0) {
                            if (z38) {
                                j25 |= j3;
                            } else {
                                j25 |= 17179869184L;
                            }
                        }
                        if ((j25 & 214024) != 0) {
                            if (z38) {
                                j31 = 137438953472L;
                            } else {
                                j31 = 68719476736L;
                            }
                            j25 |= j31;
                        }
                        long j412 = j25;
                        z36 = z38;
                        j26 = j412;
                    } else {
                        j26 = j25;
                        z36 = false;
                    }
                    j27 = j26 & 163848;
                    j28 = j26;
                    if (j27 != 0) {
                        if (i0Var != null) {
                            observableBoolean12 = i0Var.n;
                        } else {
                            observableBoolean12 = null;
                        }
                        R(15, observableBoolean12);
                        if (observableBoolean12 != null) {
                            z37 = observableBoolean12.b;
                        } else {
                            z37 = false;
                        }
                        if (j27 != 0) {
                            if (z37) {
                                j30 = 2286984185774080L;
                            } else {
                                j30 = 1143492092887040L;
                            }
                            j29 = j28 | j30;
                        } else {
                            j29 = j28;
                        }
                        if (z37) {
                            i6 = 0;
                        } else {
                            i6 = 8;
                        }
                        if (!z37) {
                            f4 = 0.5f;
                        }
                        float f17 = f4;
                        i2 = i6;
                        j26 = j29;
                        f3 = f17;
                    } else {
                        f3 = 0.0f;
                        i2 = 0;
                    }
                    if ((j26 & 196616) != 0) {
                        long j413 = j26;
                        if (i0Var != null) {
                            observableBoolean2 = i0Var.f43450g;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(16, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z6 = observableBoolean2.b;
                        } else {
                            z6 = false;
                        }
                        Spanned spanned11 = spanned2;
                        z7 = z32;
                        z2 = z41;
                        float f18 = f3;
                        textStyleV2 = textStyleV3;
                        str = str10;
                        z9 = z35;
                        j6 = j413;
                        textColor3 = textColor5;
                        f2 = f18;
                        str4 = str8;
                        z4 = z36;
                        str5 = str7;
                        spanned = spanned11;
                    } else {
                        long j414 = j26;
                        iF = iF;
                        strE = strE;
                        i2 = i2;
                        textColor = textColor;
                        observableBoolean = observableBoolean;
                        z5 = z5;
                        textColor2 = textColor2;
                        str2 = str2;
                        str3 = str3;
                        z = z;
                        w0Var = w0Var;
                        z3 = z3;
                        z6 = false;
                        Spanned spanned12 = spanned2;
                        z7 = z32;
                        z2 = z41;
                        observableBoolean2 = null;
                        float f19 = f3;
                        textStyleV2 = textStyleV3;
                        str = str10;
                        z9 = z35;
                        j6 = j414;
                        textColor3 = textColor5;
                        f2 = f19;
                        str4 = str8;
                        z4 = z36;
                        str5 = str7;
                        spanned = spanned12;
                    }
                } else {
                    textColor5 = textColor4;
                }
                str9 = null;
                j23 = j38 & 201994;
                str10 = str9;
                if (j23 != 0) {
                    if (i0Var != null) {
                        observableBoolean15 = i0Var.w;
                    } else {
                        observableBoolean15 = null;
                    }
                    R(12, observableBoolean15);
                    if (observableBoolean15 != null) {
                        z39 = observableBoolean15.b;
                    } else {
                        z39 = false;
                    }
                    if (j23 != 0) {
                        if (z39) {
                            j32 = 562949953421312L;
                        } else {
                            j32 = 281474976710656L;
                        }
                        j38 |= j32;
                    }
                    long j314 = j38;
                    z3 = z39;
                    j24 = j314;
                } else {
                    j24 = j38;
                    z3 = false;
                }
                j25 = j24;
                if ((j24 & 139272) == 0) {
                    z35 = false;
                } else {
                    if (i0Var != null) {
                        observableBoolean14 = i0Var.f43455l;
                    } else {
                        observableBoolean14 = null;
                    }
                    R(13, observableBoolean14);
                    if (observableBoolean14 != null) {
                        z35 = observableBoolean14.b;
                    } else {
                        z35 = false;
                    }
                }
                if ((j25 & 214024) != 0) {
                    if (i0Var != null) {
                        observableBoolean13 = i0Var.x;
                    } else {
                        observableBoolean13 = null;
                    }
                    R(14, observableBoolean13);
                    if (observableBoolean13 != null) {
                        z38 = observableBoolean13.b;
                    } else {
                        z38 = false;
                    }
                    if ((j25 & 148488) != 0) {
                        if (z38) {
                            j25 |= j3;
                        } else {
                            j25 |= 17179869184L;
                        }
                    }
                    if ((j25 & 214024) != 0) {
                        if (z38) {
                            j31 = 137438953472L;
                        } else {
                            j31 = 68719476736L;
                        }
                        j25 |= j31;
                    }
                    long j415 = j25;
                    z36 = z38;
                    j26 = j415;
                } else {
                    j26 = j25;
                    z36 = false;
                }
                j27 = j26 & 163848;
                j28 = j26;
                if (j27 != 0) {
                    if (i0Var != null) {
                        observableBoolean12 = i0Var.n;
                    } else {
                        observableBoolean12 = null;
                    }
                    R(15, observableBoolean12);
                    if (observableBoolean12 != null) {
                        z37 = observableBoolean12.b;
                    } else {
                        z37 = false;
                    }
                    if (j27 != 0) {
                        if (z37) {
                            j30 = 2286984185774080L;
                        } else {
                            j30 = 1143492092887040L;
                        }
                        j29 = j28 | j30;
                    } else {
                        j29 = j28;
                    }
                    if (z37) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    if (!z37) {
                        f4 = 0.5f;
                    }
                    float f110 = f4;
                    i2 = i6;
                    j26 = j29;
                    f3 = f110;
                } else {
                    f3 = 0.0f;
                    i2 = 0;
                }
                if ((j26 & 196616) != 0) {
                    long j416 = j26;
                    if (i0Var != null) {
                        observableBoolean2 = i0Var.f43450g;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(16, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    Spanned spanned13 = spanned2;
                    z7 = z32;
                    z2 = z41;
                    float f111 = f3;
                    textStyleV2 = textStyleV3;
                    str = str10;
                    z9 = z35;
                    j6 = j416;
                    textColor3 = textColor5;
                    f2 = f111;
                    str4 = str8;
                    z4 = z36;
                    str5 = str7;
                    spanned = spanned13;
                } else {
                    long j417 = j26;
                    iF = iF;
                    strE = strE;
                    i2 = i2;
                    textColor = textColor;
                    observableBoolean = observableBoolean;
                    z5 = z5;
                    textColor2 = textColor2;
                    str2 = str2;
                    str3 = str3;
                    z = z;
                    w0Var = w0Var;
                    z3 = z3;
                    z6 = false;
                    Spanned spanned14 = spanned2;
                    z7 = z32;
                    z2 = z41;
                    observableBoolean2 = null;
                    float f112 = f3;
                    textStyleV2 = textStyleV3;
                    str = str10;
                    z9 = z35;
                    j6 = j417;
                    textColor3 = textColor5;
                    f2 = f112;
                    str4 = str8;
                    z4 = z36;
                    str5 = str7;
                    spanned = spanned14;
                }
            } else {
                observableBoolean3 = observableBoolean11;
                z8 = z34;
            }
            textColor4 = null;
            if ((j38 & j5) != 0) {
                if (i0Var != null) {
                    observableField = i0Var.t;
                } else {
                    observableField = null;
                }
                textColor5 = textColor4;
                R(11, observableField);
                if (observableField != null) {
                    str9 = (String) observableField.e();
                }
                j23 = j38 & 201994;
                str10 = str9;
                if (j23 != 0) {
                    if (i0Var != null) {
                        observableBoolean15 = i0Var.w;
                    } else {
                        observableBoolean15 = null;
                    }
                    R(12, observableBoolean15);
                    if (observableBoolean15 != null) {
                        z39 = observableBoolean15.b;
                    } else {
                        z39 = false;
                    }
                    if (j23 != 0) {
                        if (z39) {
                            j32 = 562949953421312L;
                        } else {
                            j32 = 281474976710656L;
                        }
                        j38 |= j32;
                    }
                    long j315 = j38;
                    z3 = z39;
                    j24 = j315;
                } else {
                    j24 = j38;
                    z3 = false;
                }
                j25 = j24;
                if ((j24 & 139272) == 0) {
                    z35 = false;
                } else {
                    if (i0Var != null) {
                        observableBoolean14 = i0Var.f43455l;
                    } else {
                        observableBoolean14 = null;
                    }
                    R(13, observableBoolean14);
                    if (observableBoolean14 != null) {
                        z35 = observableBoolean14.b;
                    } else {
                        z35 = false;
                    }
                }
                if ((j25 & 214024) != 0) {
                    if (i0Var != null) {
                        observableBoolean13 = i0Var.x;
                    } else {
                        observableBoolean13 = null;
                    }
                    R(14, observableBoolean13);
                    if (observableBoolean13 != null) {
                        z38 = observableBoolean13.b;
                    } else {
                        z38 = false;
                    }
                    if ((j25 & 148488) != 0) {
                        if (z38) {
                            j25 |= j3;
                        } else {
                            j25 |= 17179869184L;
                        }
                    }
                    if ((j25 & 214024) != 0) {
                        if (z38) {
                            j31 = 137438953472L;
                        } else {
                            j31 = 68719476736L;
                        }
                        j25 |= j31;
                    }
                    long j418 = j25;
                    z36 = z38;
                    j26 = j418;
                } else {
                    j26 = j25;
                    z36 = false;
                }
                j27 = j26 & 163848;
                j28 = j26;
                if (j27 != 0) {
                    if (i0Var != null) {
                        observableBoolean12 = i0Var.n;
                    } else {
                        observableBoolean12 = null;
                    }
                    R(15, observableBoolean12);
                    if (observableBoolean12 != null) {
                        z37 = observableBoolean12.b;
                    } else {
                        z37 = false;
                    }
                    if (j27 != 0) {
                        if (z37) {
                            j30 = 2286984185774080L;
                        } else {
                            j30 = 1143492092887040L;
                        }
                        j29 = j28 | j30;
                    } else {
                        j29 = j28;
                    }
                    if (z37) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    if (!z37) {
                        f4 = 0.5f;
                    }
                    float f113 = f4;
                    i2 = i6;
                    j26 = j29;
                    f3 = f113;
                } else {
                    f3 = 0.0f;
                    i2 = 0;
                }
                if ((j26 & 196616) != 0) {
                    long j419 = j26;
                    if (i0Var != null) {
                        observableBoolean2 = i0Var.f43450g;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(16, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z6 = observableBoolean2.b;
                    } else {
                        z6 = false;
                    }
                    Spanned spanned15 = spanned2;
                    z7 = z32;
                    z2 = z41;
                    float f114 = f3;
                    textStyleV2 = textStyleV3;
                    str = str10;
                    z9 = z35;
                    j6 = j419;
                    textColor3 = textColor5;
                    f2 = f114;
                    str4 = str8;
                    z4 = z36;
                    str5 = str7;
                    spanned = spanned15;
                } else {
                    long j4110 = j26;
                    iF = iF;
                    strE = strE;
                    i2 = i2;
                    textColor = textColor;
                    observableBoolean = observableBoolean;
                    z5 = z5;
                    textColor2 = textColor2;
                    str2 = str2;
                    str3 = str3;
                    z = z;
                    w0Var = w0Var;
                    z3 = z3;
                    z6 = false;
                    Spanned spanned16 = spanned2;
                    z7 = z32;
                    z2 = z41;
                    observableBoolean2 = null;
                    float f115 = f3;
                    textStyleV2 = textStyleV3;
                    str = str10;
                    z9 = z35;
                    j6 = j4110;
                    textColor3 = textColor5;
                    f2 = f115;
                    str4 = str8;
                    z4 = z36;
                    str5 = str7;
                    spanned = spanned16;
                }
            } else {
                textColor5 = textColor4;
            }
            str9 = null;
            j23 = j38 & 201994;
            str10 = str9;
            if (j23 != 0) {
                if (i0Var != null) {
                    observableBoolean15 = i0Var.w;
                } else {
                    observableBoolean15 = null;
                }
                R(12, observableBoolean15);
                if (observableBoolean15 != null) {
                    z39 = observableBoolean15.b;
                } else {
                    z39 = false;
                }
                if (j23 != 0) {
                    if (z39) {
                        j32 = 562949953421312L;
                    } else {
                        j32 = 281474976710656L;
                    }
                    j38 |= j32;
                }
                long j316 = j38;
                z3 = z39;
                j24 = j316;
            } else {
                j24 = j38;
                z3 = false;
            }
            j25 = j24;
            if ((j24 & 139272) == 0) {
                z35 = false;
            } else {
                if (i0Var != null) {
                    observableBoolean14 = i0Var.f43455l;
                } else {
                    observableBoolean14 = null;
                }
                R(13, observableBoolean14);
                if (observableBoolean14 != null) {
                    z35 = observableBoolean14.b;
                } else {
                    z35 = false;
                }
            }
            if ((j25 & 214024) != 0) {
                if (i0Var != null) {
                    observableBoolean13 = i0Var.x;
                } else {
                    observableBoolean13 = null;
                }
                R(14, observableBoolean13);
                if (observableBoolean13 != null) {
                    z38 = observableBoolean13.b;
                } else {
                    z38 = false;
                }
                if ((j25 & 148488) != 0) {
                    if (z38) {
                        j25 |= j3;
                    } else {
                        j25 |= 17179869184L;
                    }
                }
                if ((j25 & 214024) != 0) {
                    if (z38) {
                        j31 = 137438953472L;
                    } else {
                        j31 = 68719476736L;
                    }
                    j25 |= j31;
                }
                long j4111 = j25;
                z36 = z38;
                j26 = j4111;
            } else {
                j26 = j25;
                z36 = false;
            }
            j27 = j26 & 163848;
            j28 = j26;
            if (j27 != 0) {
                if (i0Var != null) {
                    observableBoolean12 = i0Var.n;
                } else {
                    observableBoolean12 = null;
                }
                R(15, observableBoolean12);
                if (observableBoolean12 != null) {
                    z37 = observableBoolean12.b;
                } else {
                    z37 = false;
                }
                if (j27 != 0) {
                    if (z37) {
                        j30 = 2286984185774080L;
                    } else {
                        j30 = 1143492092887040L;
                    }
                    j29 = j28 | j30;
                } else {
                    j29 = j28;
                }
                if (z37) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                if (!z37) {
                    f4 = 0.5f;
                }
                float f116 = f4;
                i2 = i6;
                j26 = j29;
                f3 = f116;
            } else {
                f3 = 0.0f;
                i2 = 0;
            }
            if ((j26 & 196616) != 0) {
                long j4112 = j26;
                if (i0Var != null) {
                    observableBoolean2 = i0Var.f43450g;
                } else {
                    observableBoolean2 = null;
                }
                R(16, observableBoolean2);
                if (observableBoolean2 != null) {
                    z6 = observableBoolean2.b;
                } else {
                    z6 = false;
                }
                Spanned spanned17 = spanned2;
                z7 = z32;
                z2 = z41;
                float f117 = f3;
                textStyleV2 = textStyleV3;
                str = str10;
                z9 = z35;
                j6 = j4112;
                textColor3 = textColor5;
                f2 = f117;
                str4 = str8;
                z4 = z36;
                str5 = str7;
                spanned = spanned17;
            } else {
                long j4113 = j26;
                iF = iF;
                strE = strE;
                i2 = i2;
                textColor = textColor;
                observableBoolean = observableBoolean;
                z5 = z5;
                textColor2 = textColor2;
                str2 = str2;
                str3 = str3;
                z = z;
                w0Var = w0Var;
                z3 = z3;
                z6 = false;
                Spanned spanned18 = spanned2;
                z7 = z32;
                z2 = z41;
                observableBoolean2 = null;
                float f118 = f3;
                textStyleV2 = textStyleV3;
                str = str10;
                z9 = z35;
                j6 = j4113;
                textColor3 = textColor5;
                f2 = f118;
                str4 = str8;
                z4 = z36;
                str5 = str7;
                spanned = spanned18;
            }
        } else {
            j3 = 34359738368L;
            j4 = 139272;
            j5 = 133128;
            j6 = j2;
            f2 = 0.0f;
            textColor = null;
            str = null;
            textColor2 = null;
            spanned = null;
            str2 = null;
            strE = null;
            w0Var = null;
            str3 = null;
            observableBoolean = null;
            observableBoolean2 = null;
            observableBoolean3 = null;
            str4 = null;
            str5 = null;
            textStyleV2 = null;
            textColor3 = null;
            iF = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i2 = 0;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
        }
        if ((j6 & 131080) != 0) {
            if (z7) {
                str4 = "";
            }
            str6 = str4;
        } else {
            str6 = null;
        }
        String str12 = str;
        if ((j6 & j3) != 0) {
            observableBoolean4 = i0Var != null ? i0Var.r : null;
            R(10, observableBoolean4);
            z10 = observableBoolean4 != null ? observableBoolean4.b : false;
            z11 = !z10;
        } else {
            observableBoolean4 = null;
            z10 = false;
            z11 = false;
        }
        if ((j6 & 563087392374784L) != 0) {
            observableBoolean5 = observableBoolean4;
            ObservableBoolean observableBoolean19 = i0Var != null ? i0Var.f43450g : observableBoolean2;
            z12 = z10;
            R(16, observableBoolean19);
            if (observableBoolean19 != null) {
                z13 = observableBoolean19.b;
            }
            if ((j6 & 148488) == 0 && z4) {
                z14 = z11;
            } else {
                z14 = false;
            }
            j7 = j6 & 214024;
            if (j7 != 0) {
                if (z4) {
                    z15 = z13;
                } else {
                    z15 = false;
                }
                if (j7 != 0) {
                    if (z15) {
                        j22 = 8388608;
                    } else {
                        j22 = 4194304;
                    }
                    j6 |= j22;
                }
            } else {
                z15 = false;
            }
            j8 = j6 & 201994;
            if (j8 != 0) {
                if (z3) {
                    z16 = z13;
                } else {
                    z16 = false;
                }
                if (j8 != 0) {
                    if (z16) {
                        j6 |= 2199023255552L;
                    } else {
                        j6 |= FileUtils.ONE_TB;
                    }
                }
                if ((j6 & 201992) != 0) {
                    if (z16) {
                        j21 = 36028797018963968L;
                    } else {
                        j21 = 18014398509481984L;
                    }
                    j6 |= j21;
                }
            } else {
                z16 = false;
            }
            if ((j6 & 2199023255552L) != 0) {
                z18 = z14;
                if (i0Var != null) {
                    observableBoolean10 = i0Var.f43456m;
                } else {
                    observableBoolean10 = observableBoolean;
                }
                z17 = z13;
                R(1, observableBoolean10);
                if (observableBoolean10 != null) {
                    z5 = observableBoolean10.b;
                }
                if ((j6 & 132362) != 0) {
                    if (z5) {
                        j6 |= 8796093022208L;
                    } else {
                        j6 |= 4398046511104L;
                    }
                }
                if ((j6 & 131338) != 0) {
                    if (z5) {
                        j6 |= 140737488355328L;
                    } else {
                        j6 |= 70368744177664L;
                    }
                }
            } else {
                z17 = z13;
                z18 = z14;
            }
            if ((j6 & 36028797027352576L) != 0) {
                if (i0Var != null) {
                    observableBoolean6 = i0Var.r;
                } else {
                    observableBoolean6 = observableBoolean5;
                }
                R(10, observableBoolean6);
                if (observableBoolean6 != null) {
                    z19 = observableBoolean6.b;
                } else {
                    z19 = z12;
                }
                z11 = !z19;
            } else {
                z19 = z12;
                observableBoolean6 = observableBoolean5;
            }
            j9 = j6 & 214024;
            if (j9 != 0) {
                if (z15) {
                    z31 = z11;
                } else {
                    z31 = false;
                }
                if (j9 != 0) {
                    if (z31) {
                        j20 = 549755813888L;
                    } else {
                        j20 = 274877906944L;
                    }
                    j6 |= j20;
                }
                if (z31) {
                    textStyle3 = TextStyle.BODY1_BOLD;
                } else {
                    textStyle3 = TextStyle.BODY1_REGULAR;
                }
                textStyle = textStyle3;
            } else {
                textStyle = null;
            }
            j10 = j6 & 201994;
            if (j10 != 0) {
                if (z16) {
                    z20 = z5;
                } else {
                    z20 = false;
                }
                if (j10 != 0) {
                    if (z20) {
                        j19 = 9007199254740992L;
                    } else {
                        j19 = 4503599627370496L;
                    }
                    j6 |= j19;
                }
            } else {
                z20 = false;
            }
            if ((j6 & 201992) != 0) {
                if (z16) {
                    z30 = z11;
                } else {
                    z30 = false;
                }
                z21 = z30;
            } else {
                z21 = false;
            }
            if ((j6 & 140737488355328L) != 0) {
                textStyle2 = textStyle;
                if (i0Var != null) {
                    observableBoolean9 = i0Var.s;
                } else {
                    observableBoolean9 = observableBoolean3;
                }
                z22 = z21;
                R(8, observableBoolean9);
                if (observableBoolean9 != null) {
                    observableBoolean3 = observableBoolean9;
                    z8 = observableBoolean9.b;
                } else {
                    observableBoolean3 = observableBoolean9;
                }
            } else {
                textStyle2 = textStyle;
                z22 = z21;
            }
            if ((j6 & 9015995347763200L) != 0) {
                if (i0Var != null) {
                    observableBoolean8 = i0Var.r;
                } else {
                    observableBoolean8 = observableBoolean6;
                }
                R(10, observableBoolean8);
                if (observableBoolean8 != null) {
                    z29 = observableBoolean8.b;
                } else {
                    z29 = z19;
                }
                z11 = !z29;
            }
            j11 = j6 & 132362;
            if (j11 != 0) {
                if (z5) {
                    z23 = z11;
                } else {
                    z23 = false;
                }
                if (j11 != 0) {
                    if (z23) {
                        j18 = 8589934592L;
                    } else {
                        j18 = 4294967296L;
                    }
                    j6 |= j18;
                }
            } else {
                z23 = false;
            }
            j12 = j6 & 131338;
            if (j12 == 0) {
                i3 = 0;
            } else {
                if (z5) {
                    z28 = z8;
                } else {
                    z28 = false;
                }
                if (j12 != 0) {
                    if (z28) {
                        j17 = 33554432;
                    } else {
                        j17 = 16777216;
                    }
                    j6 |= j17;
                }
                if (z28) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
            }
            j13 = j6 & 201994;
            if (j13 != 0) {
                if (!z20) {
                    z11 = false;
                }
                if (j13 != 0) {
                    if (z11) {
                        j16 = 2147483648L;
                    } else {
                        j16 = FileUtils.ONE_GB;
                    }
                    j6 |= j16;
                }
            } else {
                z11 = false;
            }
            if ((j6 & 10737418240L) != 0) {
                if (i0Var != null) {
                    observableBoolean7 = i0Var.s;
                } else {
                    observableBoolean7 = observableBoolean3;
                }
                R(8, observableBoolean7);
                if (observableBoolean7 != null) {
                    z8 = observableBoolean7.b;
                }
                z24 = !z8;
            } else {
                z24 = false;
            }
            z25 = z8;
            if ((j6 & 201994) != 0) {
                if (z11) {
                    z27 = z24;
                } else {
                    z27 = false;
                }
                z26 = z27;
            } else {
                z26 = false;
            }
            j14 = j6 & 132362;
            if (j14 != 0) {
                if (!z23) {
                    z24 = false;
                }
                if (j14 != 0) {
                    if (z24) {
                        j15 = 536870912;
                    } else {
                        j15 = 268435456;
                    }
                    j6 |= j15;
                }
                if (z24) {
                    i5 = 0;
                } else {
                    i5 = 4;
                }
                i4 = i5;
            } else {
                i4 = 0;
            }
            if ((j6 & 201994) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.Y(this.F, z26);
            }
            if ((j6 & 131208) != 0) {
                com.bumptech.glide.d.y0(this.w, spanned);
            }
            if ((j6 & 131112) != 0) {
                this.w.setTextColor(textColor2);
                this.x.setEnabled(z);
                this.y.setEnabled(z);
                this.C.setTextColor(textColor);
            }
            if ((j6 & 131096) != 0 && androidx.databinding.z.p >= 16) {
                this.w.setImportantForAccessibility(iF);
                this.x.setImportantForAccessibility(iF);
                this.y.setImportantForAccessibility(iF);
                this.z.setImportantForAccessibility(iF);
                this.B.setImportantForAccessibility(iF);
                this.C.setImportantForAccessibility(iF);
                this.D.setImportantForAccessibility(iF);
            }
            if ((j6 & 131144) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j6 & 131080) != 0) {
                if (androidx.databinding.z.p >= 4) {
                    this.w.setContentDescription(str3);
                    this.B.setContentDescription(str2);
                    this.D.setContentDescription(strE);
                }
                com.bumptech.glide.d.y0(this.C, str6);
                in.swiggy.android.commonapp.bindingadapters.c.p0(this.D, strE);
            }
            if ((j6 & 147464) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.O(this.x, z4);
                in.swiggy.android.feature.home.bookinghud.f.O(this.y, z4);
            }
            if ((j6 & 135176) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.X(this.x, z3);
                in.swiggy.android.feature.home.bookinghud.f.X(this.y, z3);
            }
            if ((j6 & 196616) != 0) {
                boolean z42 = z17;
                in.swiggy.android.utils.toolargetool.d.F(this.x, z42);
                in.swiggy.android.utils.toolargetool.d.F(this.y, z42);
                com.facebook.appevents.c.Q(this.z, z42);
            }
            if ((j6 & 132362) != 0) {
                kotlin.jvm.internal.m.d(this.x, i4);
            }
            if ((j6 & 131072) != 0) {
                com.facebook.appevents.c.Q(this.x, true);
                com.facebook.appevents.c.Q(this.y, true);
                ConstraintLayout constraintLayout = this.z;
                com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.mxn.n.action_select_content_description), null, null, null, null);
            }
            if ((j6 & 131338) != 0) {
                kotlin.jvm.internal.m.d(this.y, i3);
            }
            if ((j6 & 148488) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.j(this.z, z18);
            }
            if ((j6 & 201992) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.b0(this.z, z22, w0Var, z25);
            }
            if ((j6 & j5) != 0) {
                com.bumptech.glide.d.y0(this.A, str12);
            }
            if ((j6 & 163848) != 0) {
                kotlin.jvm.internal.m.d(this.A, i2);
                appCompatImageView = this.D;
                appCompatImageView.getClass();
                ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                if (eVar != null) {
                    eVar.F = f2;
                    appCompatImageView.setLayoutParams(eVar);
                }
            }
            if ((j6 & 131592) != 0) {
                this.A.setTextColor(textColor3);
            }
            if ((j6 & 131081) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV2);
            }
            if ((j6 & 131084) != 0) {
                com.bumptech.glide.d.y0(this.B, str5);
            }
            if ((j6 & j4) != 0) {
                com.facebook.appevents.c.z0(this.B, z9);
            }
            if ((j6 & 214024) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.o(this.C, textStyle2);
            }
        }
        observableBoolean5 = observableBoolean4;
        z12 = z10;
        z13 = z6;
        if ((j6 & 148488) == 0) {
            z14 = false;
        } else {
            z14 = false;
        }
        j7 = j6 & 214024;
        if (j7 != 0) {
            if (z4) {
                z15 = z13;
            } else {
                z15 = false;
            }
            if (j7 != 0) {
                if (z15) {
                    j22 = 8388608;
                } else {
                    j22 = 4194304;
                }
                j6 |= j22;
            }
        } else {
            z15 = false;
        }
        j8 = j6 & 201994;
        if (j8 != 0) {
            if (z3) {
                z16 = z13;
            } else {
                z16 = false;
            }
            if (j8 != 0) {
                if (z16) {
                    j6 |= 2199023255552L;
                } else {
                    j6 |= FileUtils.ONE_TB;
                }
            }
            if ((j6 & 201992) != 0) {
                if (z16) {
                    j21 = 36028797018963968L;
                } else {
                    j21 = 18014398509481984L;
                }
                j6 |= j21;
            }
        } else {
            z16 = false;
        }
        if ((j6 & 2199023255552L) != 0) {
            z18 = z14;
            if (i0Var != null) {
                observableBoolean10 = i0Var.f43456m;
            } else {
                observableBoolean10 = observableBoolean;
            }
            z17 = z13;
            R(1, observableBoolean10);
            if (observableBoolean10 != null) {
                z5 = observableBoolean10.b;
            }
            if ((j6 & 132362) != 0) {
                if (z5) {
                    j6 |= 8796093022208L;
                } else {
                    j6 |= 4398046511104L;
                }
            }
            if ((j6 & 131338) != 0) {
                if (z5) {
                    j6 |= 140737488355328L;
                } else {
                    j6 |= 70368744177664L;
                }
            }
        } else {
            z17 = z13;
            z18 = z14;
        }
        if ((j6 & 36028797027352576L) != 0) {
            if (i0Var != null) {
                observableBoolean6 = i0Var.r;
            } else {
                observableBoolean6 = observableBoolean5;
            }
            R(10, observableBoolean6);
            if (observableBoolean6 != null) {
                z19 = observableBoolean6.b;
            } else {
                z19 = z12;
            }
            z11 = !z19;
        } else {
            z19 = z12;
            observableBoolean6 = observableBoolean5;
        }
        j9 = j6 & 214024;
        if (j9 != 0) {
            if (z15) {
                z31 = z11;
            } else {
                z31 = false;
            }
            if (j9 != 0) {
                if (z31) {
                    j20 = 549755813888L;
                } else {
                    j20 = 274877906944L;
                }
                j6 |= j20;
            }
            if (z31) {
                textStyle3 = TextStyle.BODY1_BOLD;
            } else {
                textStyle3 = TextStyle.BODY1_REGULAR;
            }
            textStyle = textStyle3;
        } else {
            textStyle = null;
        }
        j10 = j6 & 201994;
        if (j10 != 0) {
            if (z16) {
                z20 = z5;
            } else {
                z20 = false;
            }
            if (j10 != 0) {
                if (z20) {
                    j19 = 9007199254740992L;
                } else {
                    j19 = 4503599627370496L;
                }
                j6 |= j19;
            }
        } else {
            z20 = false;
        }
        if ((j6 & 201992) != 0) {
            if (z16) {
                z30 = z11;
            } else {
                z30 = false;
            }
            z21 = z30;
        } else {
            z21 = false;
        }
        if ((j6 & 140737488355328L) != 0) {
            textStyle2 = textStyle;
            if (i0Var != null) {
                observableBoolean9 = i0Var.s;
            } else {
                observableBoolean9 = observableBoolean3;
            }
            z22 = z21;
            R(8, observableBoolean9);
            if (observableBoolean9 != null) {
                observableBoolean3 = observableBoolean9;
                z8 = observableBoolean9.b;
            } else {
                observableBoolean3 = observableBoolean9;
            }
        } else {
            textStyle2 = textStyle;
            z22 = z21;
        }
        if ((j6 & 9015995347763200L) != 0) {
            if (i0Var != null) {
                observableBoolean8 = i0Var.r;
            } else {
                observableBoolean8 = observableBoolean6;
            }
            R(10, observableBoolean8);
            if (observableBoolean8 != null) {
                z29 = observableBoolean8.b;
            } else {
                z29 = z19;
            }
            z11 = !z29;
        }
        j11 = j6 & 132362;
        if (j11 != 0) {
            if (z5) {
                z23 = z11;
            } else {
                z23 = false;
            }
            if (j11 != 0) {
                if (z23) {
                    j18 = 8589934592L;
                } else {
                    j18 = 4294967296L;
                }
                j6 |= j18;
            }
        } else {
            z23 = false;
        }
        j12 = j6 & 131338;
        if (j12 == 0) {
            i3 = 0;
        } else {
            if (z5) {
                z28 = z8;
            } else {
                z28 = false;
            }
            if (j12 != 0) {
                if (z28) {
                    j17 = 33554432;
                } else {
                    j17 = 16777216;
                }
                j6 |= j17;
            }
            if (z28) {
                i3 = 0;
            } else {
                i3 = 4;
            }
        }
        j13 = j6 & 201994;
        if (j13 != 0) {
            if (!z20) {
                z11 = false;
            }
            if (j13 != 0) {
                if (z11) {
                    j16 = 2147483648L;
                } else {
                    j16 = FileUtils.ONE_GB;
                }
                j6 |= j16;
            }
        } else {
            z11 = false;
        }
        if ((j6 & 10737418240L) != 0) {
            if (i0Var != null) {
                observableBoolean7 = i0Var.s;
            } else {
                observableBoolean7 = observableBoolean3;
            }
            R(8, observableBoolean7);
            if (observableBoolean7 != null) {
                z8 = observableBoolean7.b;
            }
            z24 = !z8;
        } else {
            z24 = false;
        }
        z25 = z8;
        if ((j6 & 201994) != 0) {
            if (z11) {
                z27 = z24;
            } else {
                z27 = false;
            }
            z26 = z27;
        } else {
            z26 = false;
        }
        j14 = j6 & 132362;
        if (j14 != 0) {
            if (!z23) {
                z24 = false;
            }
            if (j14 != 0) {
                if (z24) {
                    j15 = 536870912;
                } else {
                    j15 = 268435456;
                }
                j6 |= j15;
            }
            if (z24) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            i4 = i5;
        } else {
            i4 = 0;
        }
        if ((j6 & 201994) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.Y(this.F, z26);
        }
        if ((j6 & 131208) != 0) {
            com.bumptech.glide.d.y0(this.w, spanned);
        }
        if ((j6 & 131112) != 0) {
            this.w.setTextColor(textColor2);
            this.x.setEnabled(z);
            this.y.setEnabled(z);
            this.C.setTextColor(textColor);
        }
        if ((j6 & 131096) != 0) {
            this.w.setImportantForAccessibility(iF);
            this.x.setImportantForAccessibility(iF);
            this.y.setImportantForAccessibility(iF);
            this.z.setImportantForAccessibility(iF);
            this.B.setImportantForAccessibility(iF);
            this.C.setImportantForAccessibility(iF);
            this.D.setImportantForAccessibility(iF);
        }
        if ((j6 & 131144) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j6 & 131080) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(str3);
                this.B.setContentDescription(str2);
                this.D.setContentDescription(strE);
            }
            com.bumptech.glide.d.y0(this.C, str6);
            in.swiggy.android.commonapp.bindingadapters.c.p0(this.D, strE);
        }
        if ((j6 & 147464) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.O(this.x, z4);
            in.swiggy.android.feature.home.bookinghud.f.O(this.y, z4);
        }
        if ((j6 & 135176) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.X(this.x, z3);
            in.swiggy.android.feature.home.bookinghud.f.X(this.y, z3);
        }
        if ((j6 & 196616) != 0) {
            boolean z43 = z17;
            in.swiggy.android.utils.toolargetool.d.F(this.x, z43);
            in.swiggy.android.utils.toolargetool.d.F(this.y, z43);
            com.facebook.appevents.c.Q(this.z, z43);
        }
        if ((j6 & 132362) != 0) {
            kotlin.jvm.internal.m.d(this.x, i4);
        }
        if ((j6 & 131072) != 0) {
            com.facebook.appevents.c.Q(this.x, true);
            com.facebook.appevents.c.Q(this.y, true);
            ConstraintLayout constraintLayout2 = this.z;
            com.facebook.appevents.c.W(constraintLayout2, constraintLayout2.getResources().getString(in.swiggy.android.mxn.n.action_select_content_description), null, null, null, null);
        }
        if ((j6 & 131338) != 0) {
            kotlin.jvm.internal.m.d(this.y, i3);
        }
        if ((j6 & 148488) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.j(this.z, z18);
        }
        if ((j6 & 201992) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.b0(this.z, z22, w0Var, z25);
        }
        if ((j6 & j5) != 0) {
            com.bumptech.glide.d.y0(this.A, str12);
        }
        if ((j6 & 163848) != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
            appCompatImageView = this.D;
            appCompatImageView.getClass();
            ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
            eVar = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
            if (eVar != null) {
                eVar.F = f2;
                appCompatImageView.setLayoutParams(eVar);
            }
        }
        if ((j6 & 131592) != 0) {
            this.A.setTextColor(textColor3);
        }
        if ((j6 & 131081) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV2);
        }
        if ((j6 & 131084) != 0) {
            com.bumptech.glide.d.y0(this.B, str5);
        }
        if ((j6 & j4) != 0) {
            com.facebook.appevents.c.z0(this.B, z9);
        }
        if ((j6 & 214024) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.o(this.C, textStyle2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 131072L;
        }
        C();
    }
}
