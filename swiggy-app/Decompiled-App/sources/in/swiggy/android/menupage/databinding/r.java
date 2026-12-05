package in.swiggy.android.menupage.databinding;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends p {
    public static final SparseIntArray M;
    public final MaterialCardView I;
    public final View J;
    public q K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.cart_fab, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, M);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        super(gVar, view, dlsTextView, (ConstraintLayout) objArrX[5], (DlsTextView) objArrX[8], (LinearLayout) objArrX[1], (DlsStrikethroughTextView) objArrX[11], (AppCompatImageView) objArrX[2], (DlsTextView) objArrX[12], (DlsTextView) objArrX[7], (DlsTextView) objArrX[3], (DlsTextView) objArrX[10], (View) objArrX[9]);
        this.L = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.I = materialCardView;
        materialCardView.setTag(null);
        View view2 = (View) objArrX[4];
        this.J = view2;
        view2.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_MB;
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
        Z((in.swiggy.android.mvvm.viewmodels.k) obj);
        return true;
    }

    @Override // in.swiggy.android.menupage.databinding.p
    public final void Z(in.swiggy.android.mvvm.viewmodels.k kVar) {
        R(2, kVar);
        this.H = kVar;
        synchronized (this) {
            this.L |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0206  */
    /* JADX WARN: Code duplicated, block: B:135:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x022f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0236  */
    /* JADX WARN: Code duplicated, block: B:141:0x0245  */
    /* JADX WARN: Code duplicated, block: B:142:0x0248  */
    /* JADX WARN: Code duplicated, block: B:144:0x024b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0254  */
    /* JADX WARN: Code duplicated, block: B:149:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0262  */
    /* JADX WARN: Code duplicated, block: B:152:0x0269  */
    /* JADX WARN: Code duplicated, block: B:155:0x0270  */
    /* JADX WARN: Code duplicated, block: B:156:0x0273  */
    /* JADX WARN: Code duplicated, block: B:158:0x0276 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0278  */
    /* JADX WARN: Code duplicated, block: B:160:0x027b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0283  */
    /* JADX WARN: Code duplicated, block: B:165:0x028a  */
    /* JADX WARN: Code duplicated, block: B:167:0x028f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0292  */
    /* JADX WARN: Code duplicated, block: B:16:0x0090  */
    /* JADX WARN: Code duplicated, block: B:170:0x0296  */
    /* JADX WARN: Code duplicated, block: B:171:0x0299  */
    /* JADX WARN: Code duplicated, block: B:173:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:178:0x02be  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:188:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:192:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:196:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x0301  */
    /* JADX WARN: Code duplicated, block: B:203:0x0306  */
    /* JADX WARN: Code duplicated, block: B:206:0x030f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0312  */
    /* JADX WARN: Code duplicated, block: B:209:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x0317  */
    /* JADX WARN: Code duplicated, block: B:212:0x031d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0323  */
    /* JADX WARN: Code duplicated, block: B:215:0x0325  */
    /* JADX WARN: Code duplicated, block: B:217:0x032e  */
    /* JADX WARN: Code duplicated, block: B:220:0x033a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x033c  */
    /* JADX WARN: Code duplicated, block: B:222:0x033f  */
    /* JADX WARN: Code duplicated, block: B:225:0x0347  */
    /* JADX WARN: Code duplicated, block: B:227:0x0381  */
    /* JADX WARN: Code duplicated, block: B:246:0x042b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x042d  */
    /* JADX WARN: Code duplicated, block: B:249:0x0433  */
    /* JADX WARN: Code duplicated, block: B:252:0x043b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0442  */
    /* JADX WARN: Code duplicated, block: B:255:0x0446  */
    /* JADX WARN: Code duplicated, block: B:256:0x044b  */
    /* JADX WARN: Code duplicated, block: B:258:0x044f  */
    /* JADX WARN: Code duplicated, block: B:261:0x045a  */
    /* JADX WARN: Code duplicated, block: B:263:0x045e  */
    /* JADX WARN: Code duplicated, block: B:265:0x0463  */
    /* JADX WARN: Code duplicated, block: B:268:0x046b  */
    /* JADX WARN: Code duplicated, block: B:269:0x0472  */
    /* JADX WARN: Code duplicated, block: B:273:0x047d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x047f  */
    /* JADX WARN: Code duplicated, block: B:276:0x0486  */
    /* JADX WARN: Code duplicated, block: B:279:0x048d  */
    /* JADX WARN: Code duplicated, block: B:280:0x0490  */
    /* JADX WARN: Code duplicated, block: B:284:0x0499 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x049b  */
    /* JADX WARN: Code duplicated, block: B:287:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:290:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:291:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:295:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:296:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x04db  */
    /* JADX WARN: Code duplicated, block: B:302:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:305:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:307:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:308:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:311:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:314:0x0509  */
    /* JADX WARN: Code duplicated, block: B:316:0x050d  */
    /* JADX WARN: Code duplicated, block: B:318:0x0512  */
    /* JADX WARN: Code duplicated, block: B:321:0x051b  */
    /* JADX WARN: Code duplicated, block: B:322:0x051e  */
    /* JADX WARN: Code duplicated, block: B:326:0x052d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:327:0x052f  */
    /* JADX WARN: Code duplicated, block: B:328:0x0532  */
    /* JADX WARN: Code duplicated, block: B:331:0x0538  */
    /* JADX WARN: Code duplicated, block: B:332:0x053b  */
    /* JADX WARN: Code duplicated, block: B:335:0x0542 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x0545  */
    /* JADX WARN: Code duplicated, block: B:339:0x054a  */
    /* JADX WARN: Code duplicated, block: B:342:0x0552 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:343:0x0554  */
    /* JADX WARN: Code duplicated, block: B:344:0x0565  */
    /* JADX WARN: Code duplicated, block: B:346:0x056a  */
    /* JADX WARN: Code duplicated, block: B:349:0x0573 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:351:0x0576  */
    /* JADX WARN: Code duplicated, block: B:353:0x057a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:354:0x057c  */
    /* JADX WARN: Code duplicated, block: B:356:0x0583  */
    /* JADX WARN: Code duplicated, block: B:357:0x0586  */
    /* JADX WARN: Code duplicated, block: B:360:0x0590 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:362:0x0593  */
    /* JADX WARN: Code duplicated, block: B:364:0x0597 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:365:0x0599  */
    /* JADX WARN: Code duplicated, block: B:366:0x059c  */
    /* JADX WARN: Code duplicated, block: B:367:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:370:0x05a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:371:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:372:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:373:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:376:0x05b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:377:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:379:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:382:0x05c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:383:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:384:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:387:0x05d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:389:0x05da  */
    /* JADX WARN: Code duplicated, block: B:391:0x05de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:392:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:394:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:395:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:398:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:400:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:402:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:405:0x0603  */
    /* JADX WARN: Code duplicated, block: B:406:0x0606  */
    /* JADX WARN: Code duplicated, block: B:410:0x0611 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x0613  */
    /* JADX WARN: Code duplicated, block: B:413:0x0618  */
    /* JADX WARN: Code duplicated, block: B:416:0x0620  */
    /* JADX WARN: Code duplicated, block: B:419:0x062a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:420:0x062c  */
    /* JADX WARN: Code duplicated, block: B:421:0x062f  */
    /* JADX WARN: Code duplicated, block: B:424:0x0637 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:426:0x063a  */
    /* JADX WARN: Code duplicated, block: B:428:0x063f  */
    /* JADX WARN: Code duplicated, block: B:431:0x0646 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:432:0x0648  */
    /* JADX WARN: Code duplicated, block: B:433:0x064b  */
    /* JADX WARN: Code duplicated, block: B:435:0x0654  */
    /* JADX WARN: Code duplicated, block: B:438:0x065d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:439:0x065f  */
    /* JADX WARN: Code duplicated, block: B:440:0x0662  */
    /* JADX WARN: Code duplicated, block: B:442:0x0667  */
    /* JADX WARN: Code duplicated, block: B:445:0x066e  */
    /* JADX WARN: Code duplicated, block: B:447:0x068f  */
    /* JADX WARN: Code duplicated, block: B:448:0x069a  */
    /* JADX WARN: Code duplicated, block: B:451:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:454:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:457:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:460:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:463:0x06da  */
    /* JADX WARN: Code duplicated, block: B:466:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:469:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:472:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:475:0x0706  */
    /* JADX WARN: Code duplicated, block: B:477:0x070f  */
    /* JADX WARN: Code duplicated, block: B:480:0x071a  */
    /* JADX WARN: Code duplicated, block: B:485:0x072c  */
    /* JADX WARN: Code duplicated, block: B:488:0x0739  */
    /* JADX WARN: Code duplicated, block: B:491:0x074b  */
    /* JADX WARN: Code duplicated, block: B:493:0x0760  */
    /* JADX WARN: Code duplicated, block: B:496:0x076b  */
    /* JADX WARN: Code duplicated, block: B:499:0x0778  */
    /* JADX WARN: Code duplicated, block: B:502:0x0787  */
    /* JADX WARN: Code duplicated, block: B:505:0x0797  */
    /* JADX WARN: Code duplicated, block: B:508:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:511:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:513:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:520:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int i3;
        String str;
        int i4;
        Boolean bool;
        int i5;
        Drawable drawable;
        String string;
        TextColor textColor;
        TextColor textColor2;
        boolean z;
        int i6;
        q qVar;
        boolean z2;
        boolean z3;
        String str2;
        ObservableField observableField;
        String str3;
        boolean z4;
        ObservableField observableField2;
        boolean z5;
        String str4;
        ObservableBoolean observableBoolean;
        String str5;
        ObservableField observableField3;
        String str6;
        int i7;
        float f2;
        String string2;
        String str7;
        boolean z6;
        String str8;
        boolean z7;
        String str9;
        String str10;
        int i8;
        q qVar2;
        String str11;
        float dimension;
        boolean z8;
        String str12;
        boolean z9;
        boolean z10;
        boolean z11;
        int i9;
        String str13;
        String str14;
        long j6;
        long j7;
        float f3;
        float f4;
        float f5;
        long j8;
        String str15;
        String str16;
        boolean z12;
        long j9;
        boolean z13;
        long j10;
        boolean z14;
        long j11;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        long j12;
        long j13;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean4;
        ObservableField observableField4;
        boolean zIsEmpty;
        ObservableField observableField5;
        ObservableInt observableInt2;
        ObservableField observableField6;
        ObservableField observableField7;
        boolean zIsEmpty2;
        boolean z19;
        boolean z20;
        long j14;
        Boolean bool2;
        int i10;
        long j15;
        long j16;
        boolean z21;
        TextColor textColor3;
        long j17;
        ObservableField observableField8;
        String str17;
        long j18;
        long j19;
        ObservableField observableField9;
        ObservableBoolean observableBoolean5;
        boolean z22;
        int i11;
        long j20;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean6;
        boolean z23;
        int i12;
        TextColor textColor4;
        ObservableInt observableInt4;
        ObservableField observableField10;
        ObservableField observableField11;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.k kVar = this.H;
        if ((4194303 & j2) != 0) {
            if ((j2 & 2097157) == 0) {
                str4 = null;
            } else {
                ObservableField observableField12 = kVar != null ? kVar.B : null;
                R(0, observableField12);
                if (observableField12 != null) {
                    str4 = (String) observableField12.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 2224606) != 0) {
                j3 = 2228228;
                ObservableBoolean observableBoolean7 = kVar != null ? kVar.H : null;
                R(1, observableBoolean7);
                z3 = observableBoolean7 != null ? observableBoolean7.b : false;
                if ((j2 & 2101318) != 0) {
                    j2 = z3 ? j2 | 8388608 : j2 | 4194304;
                }
                if ((j2 & 2097166) != 0) {
                    j2 = z3 ? j2 | 134217728 : j2 | 67108864;
                }
                if ((j2 & 2097158) != 0) {
                    j2 |= z3 ? 37520834297856L : 18760417148928L;
                }
                if ((j2 & 2097414) != 0) {
                    j2 = z3 ? j2 | 8796093022208L : j2 | 4398046511104L;
                }
                if ((j2 & 2162694) != 0) {
                    j2 = z3 ? j2 | 140737488355328L : j2 | 70368744177664L;
                }
                if ((j2 & 2097158) != 0) {
                    i2 = z3 ? 0 : 8;
                    i6 = z3 ? 8 : 0;
                } else {
                    i2 = 0;
                    i6 = 0;
                }
                if ((j2 & 2154646) != 0) {
                    z19 = !z3;
                    if ((j2 & 2113670) != 0) {
                        j2 = !z3 ? j2 | 536870912 : j2 | 268435456;
                    }
                    if ((j2 & 2138118) != 0) {
                        j2 = !z3 ? j2 | 8589934592L : j2 | 4294967296L;
                    }
                    if ((j2 & 2097302) != 0) {
                        j2 = !z3 ? j2 | 2251799813685248L : j2 | FileUtils.ONE_PB;
                    }
                } else {
                    z19 = false;
                }
            } else {
                j3 = 2228228;
                z3 = false;
                i2 = 0;
                i6 = 0;
                z19 = false;
            }
            if ((j2 & 2097156) == 0 || kVar == null) {
                qVar = null;
            } else {
                qVar = this.K;
                if (qVar == null) {
                    qVar = new q(0);
                    this.K = qVar;
                }
                qVar.b = kVar;
            }
            if ((j2 & 2101300) != 0) {
                if (kVar != null) {
                    observableField2 = kVar.z;
                    j4 = 2113540;
                    observableField11 = kVar.y;
                    observableField = kVar.x;
                } else {
                    j4 = 2113540;
                    observableField2 = null;
                    observableField11 = null;
                    observableField = null;
                }
                R(4, observableField2);
                R(5, observableField11);
                R(12, observableField);
                str3 = observableField2 != null ? (String) observableField2.e() : null;
                str5 = observableField11 != null ? (String) observableField11.e() : null;
                str2 = observableField != null ? (String) observableField.e() : null;
                if ((j2 & 2101252) != 0) {
                    z20 = !(str2 != null ? str2.isEmpty() : false);
                } else {
                    z20 = false;
                }
                string = this.I.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str2, str5, str3);
            } else {
                j4 = 2113540;
                string = null;
                str2 = null;
                str3 = null;
                observableField2 = null;
                str5 = null;
                observableField = null;
                z20 = false;
            }
            if ((j2 & 2097668) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean8 = kVar != null ? kVar.b2 : null;
                R(9, observableBoolean8);
                if (observableBoolean8 != null) {
                    z = observableBoolean8.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 2098180) != 0) {
                ObservableField observableField13 = kVar != null ? kVar.M : null;
                j14 = j2;
                R(10, observableField13);
                bool2 = observableField13 != null ? (Boolean) observableField13.e() : null;
                if ((j14 & 3147780) != 0) {
                    if (kVar != null) {
                        observableInt4 = kVar.f2;
                        observableField10 = kVar.g2;
                    } else {
                        observableInt4 = null;
                        observableField10 = null;
                    }
                    bool = bool2;
                    R(11, observableInt4);
                    R(20, observableField10);
                    if (observableInt4 != null) {
                        i10 = observableInt4.b;
                    } else {
                        i10 = 0;
                    }
                    drawable = observableField10 != null ? (Drawable) observableField10.e() : null;
                    j15 = j14 & 2105348;
                    i7 = i10;
                    if (j15 != 0) {
                        if (kVar != null) {
                            observableBoolean6 = kVar.c2;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(13, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z23 = observableBoolean6.b;
                        } else {
                            z23 = false;
                        }
                        if (j15 != 0) {
                            if (z23) {
                                j14 |= 586263035904L;
                            } else {
                                j14 |= 293131517952L;
                            }
                        }
                        View view = this.G;
                        observableBoolean = observableBoolean6;
                        if (z23) {
                            i12 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                        } else {
                            i12 = in.swiggy.android.commonsui.ui.f.white100;
                        }
                        int iN = androidx.databinding.z.n(view, i12);
                        if (z23) {
                            textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                        } else {
                            textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        }
                        if (z23) {
                            textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                        } else {
                            textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        }
                        TextColor textColor5 = textColor4;
                        i3 = iN;
                        long j21 = j14;
                        z21 = z23;
                        textColor2 = textColor5;
                        j16 = j21;
                    } else {
                        j16 = j14;
                        i3 = 0;
                        z21 = false;
                        textColor2 = null;
                        observableBoolean = null;
                        textColor3 = null;
                    }
                    if ((j16 & j4) != 0) {
                        j17 = j16;
                        if (kVar != null) {
                            observableField8 = kVar.A;
                        } else {
                            observableField8 = null;
                        }
                        R(14, observableField8);
                        str17 = observableField8 != null ? (String) observableField8.e() : null;
                        if ((j17 & j3) != 0) {
                            observableField3 = observableField8;
                            if (kVar != null) {
                                observableInt3 = kVar.L;
                            } else {
                                observableInt3 = null;
                            }
                            str6 = str17;
                            R(17, observableInt3);
                            int i13 = observableInt3 != null ? observableInt3.b : 0;
                            j18 = j17 & 2359300;
                            i4 = i13;
                            if (j18 != 0) {
                                if (kVar != null) {
                                    observableBoolean5 = kVar.Q;
                                } else {
                                    observableBoolean5 = null;
                                }
                                R(18, observableBoolean5);
                                if (observableBoolean5 != null) {
                                    z22 = observableBoolean5.b;
                                } else {
                                    z22 = false;
                                }
                                if (j18 != 0) {
                                    if (z22) {
                                        j20 = 33554432;
                                    } else {
                                        j20 = 16777216;
                                    }
                                    j17 |= j20;
                                }
                                if (z22) {
                                    i11 = 0;
                                } else {
                                    i11 = 8;
                                }
                                long j22 = j17;
                                i5 = i11;
                                j19 = j22;
                            } else {
                                j19 = j17;
                                i5 = 0;
                            }
                            long j23 = j19;
                            if ((j19 & 2621444) == 0) {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = null;
                            } else {
                                if (kVar != null) {
                                    observableField9 = kVar.F;
                                } else {
                                    observableField9 = null;
                                }
                                R(19, observableField9);
                                if (observableField9 != null) {
                                    z4 = z19;
                                    textColor = textColor3;
                                    z2 = z20;
                                    str = (String) observableField9.e();
                                } else {
                                    z4 = z19;
                                    textColor = textColor3;
                                    z2 = z20;
                                    str = null;
                                }
                            }
                            z5 = z21;
                            j5 = j23;
                        } else {
                            observableField3 = observableField8;
                            str6 = str17;
                        }
                        j18 = j17 & 2359300;
                        i4 = i13;
                        if (j18 != 0) {
                            if (kVar != null) {
                                observableBoolean5 = kVar.Q;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(18, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z22 = observableBoolean5.b;
                            } else {
                                z22 = false;
                            }
                            if (j18 != 0) {
                                if (z22) {
                                    j20 = 33554432;
                                } else {
                                    j20 = 16777216;
                                }
                                j17 |= j20;
                            }
                            if (z22) {
                                i11 = 0;
                            } else {
                                i11 = 8;
                            }
                            long j24 = j17;
                            i5 = i11;
                            j19 = j24;
                        } else {
                            j19 = j17;
                            i5 = 0;
                        }
                        long j25 = j19;
                        if ((j19 & 2621444) == 0) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField9 = kVar.F;
                            } else {
                                observableField9 = null;
                            }
                            R(19, observableField9);
                            if (observableField9 != null) {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = (String) observableField9.e();
                            } else {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = null;
                            }
                        }
                        z5 = z21;
                        j5 = j25;
                    } else {
                        j17 = j16;
                        observableField8 = null;
                    }
                    if ((j17 & j3) != 0) {
                        observableField3 = observableField8;
                        if (kVar != null) {
                            observableInt3 = kVar.L;
                        } else {
                            observableInt3 = null;
                        }
                        str6 = str17;
                        R(17, observableInt3);
                        if (observableInt3 != null) {
                        }
                        j18 = j17 & 2359300;
                        i4 = i13;
                        if (j18 != 0) {
                            if (kVar != null) {
                                observableBoolean5 = kVar.Q;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(18, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z22 = observableBoolean5.b;
                            } else {
                                z22 = false;
                            }
                            if (j18 != 0) {
                                if (z22) {
                                    j20 = 33554432;
                                } else {
                                    j20 = 16777216;
                                }
                                j17 |= j20;
                            }
                            if (z22) {
                                i11 = 0;
                            } else {
                                i11 = 8;
                            }
                            long j26 = j17;
                            i5 = i11;
                            j19 = j26;
                        } else {
                            j19 = j17;
                            i5 = 0;
                        }
                        long j27 = j19;
                        if ((j19 & 2621444) == 0) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField9 = kVar.F;
                            } else {
                                observableField9 = null;
                            }
                            R(19, observableField9);
                            if (observableField9 != null) {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = (String) observableField9.e();
                            } else {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = null;
                            }
                        }
                        z5 = z21;
                        j5 = j27;
                    } else {
                        observableField3 = observableField8;
                        str6 = str17;
                    }
                    j18 = j17 & 2359300;
                    i4 = i13;
                    if (j18 != 0) {
                        if (kVar != null) {
                            observableBoolean5 = kVar.Q;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(18, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z22 = observableBoolean5.b;
                        } else {
                            z22 = false;
                        }
                        if (j18 != 0) {
                            if (z22) {
                                j20 = 33554432;
                            } else {
                                j20 = 16777216;
                            }
                            j17 |= j20;
                        }
                        if (z22) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        long j28 = j17;
                        i5 = i11;
                        j19 = j28;
                    } else {
                        j19 = j17;
                        i5 = 0;
                    }
                    long j29 = j19;
                    if ((j19 & 2621444) == 0) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField9 = kVar.F;
                        } else {
                            observableField9 = null;
                        }
                        R(19, observableField9);
                        if (observableField9 != null) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = (String) observableField9.e();
                        } else {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        }
                    }
                    z5 = z21;
                    j5 = j29;
                } else {
                    bool = bool2;
                    i10 = 0;
                }
                j15 = j14 & 2105348;
                i7 = i10;
                if (j15 != 0) {
                    if (kVar != null) {
                        observableBoolean6 = kVar.c2;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(13, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z23 = observableBoolean6.b;
                    } else {
                        z23 = false;
                    }
                    if (j15 != 0) {
                        if (z23) {
                            j14 |= 586263035904L;
                        } else {
                            j14 |= 293131517952L;
                        }
                    }
                    View view2 = this.G;
                    observableBoolean = observableBoolean6;
                    if (z23) {
                        i12 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                    } else {
                        i12 = in.swiggy.android.commonsui.ui.f.white100;
                    }
                    int iN2 = androidx.databinding.z.n(view2, i12);
                    if (z23) {
                        textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                    } else {
                        textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    if (z23) {
                        textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                    } else {
                        textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    TextColor textColor6 = textColor4;
                    i3 = iN2;
                    long j210 = j14;
                    z21 = z23;
                    textColor2 = textColor6;
                    j16 = j210;
                } else {
                    j16 = j14;
                    i3 = 0;
                    z21 = false;
                    textColor2 = null;
                    observableBoolean = null;
                    textColor3 = null;
                }
                if ((j16 & j4) != 0) {
                    j17 = j16;
                    if (kVar != null) {
                        observableField8 = kVar.A;
                    } else {
                        observableField8 = null;
                    }
                    R(14, observableField8);
                    if (observableField8 != null) {
                    }
                    if ((j17 & j3) != 0) {
                        observableField3 = observableField8;
                        if (kVar != null) {
                            observableInt3 = kVar.L;
                        } else {
                            observableInt3 = null;
                        }
                        str6 = str17;
                        R(17, observableInt3);
                        if (observableInt3 != null) {
                        }
                        j18 = j17 & 2359300;
                        i4 = i13;
                        if (j18 != 0) {
                            if (kVar != null) {
                                observableBoolean5 = kVar.Q;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(18, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z22 = observableBoolean5.b;
                            } else {
                                z22 = false;
                            }
                            if (j18 != 0) {
                                if (z22) {
                                    j20 = 33554432;
                                } else {
                                    j20 = 16777216;
                                }
                                j17 |= j20;
                            }
                            if (z22) {
                                i11 = 0;
                            } else {
                                i11 = 8;
                            }
                            long j211 = j17;
                            i5 = i11;
                            j19 = j211;
                        } else {
                            j19 = j17;
                            i5 = 0;
                        }
                        long j212 = j19;
                        if ((j19 & 2621444) == 0) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField9 = kVar.F;
                            } else {
                                observableField9 = null;
                            }
                            R(19, observableField9);
                            if (observableField9 != null) {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = (String) observableField9.e();
                            } else {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = null;
                            }
                        }
                        z5 = z21;
                        j5 = j212;
                    } else {
                        observableField3 = observableField8;
                        str6 = str17;
                    }
                    j18 = j17 & 2359300;
                    i4 = i13;
                    if (j18 != 0) {
                        if (kVar != null) {
                            observableBoolean5 = kVar.Q;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(18, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z22 = observableBoolean5.b;
                        } else {
                            z22 = false;
                        }
                        if (j18 != 0) {
                            if (z22) {
                                j20 = 33554432;
                            } else {
                                j20 = 16777216;
                            }
                            j17 |= j20;
                        }
                        if (z22) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        long j213 = j17;
                        i5 = i11;
                        j19 = j213;
                    } else {
                        j19 = j17;
                        i5 = 0;
                    }
                    long j214 = j19;
                    if ((j19 & 2621444) == 0) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField9 = kVar.F;
                        } else {
                            observableField9 = null;
                        }
                        R(19, observableField9);
                        if (observableField9 != null) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = (String) observableField9.e();
                        } else {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        }
                    }
                    z5 = z21;
                    j5 = j214;
                } else {
                    j17 = j16;
                    observableField8 = null;
                }
                if ((j17 & j3) != 0) {
                    observableField3 = observableField8;
                    if (kVar != null) {
                        observableInt3 = kVar.L;
                    } else {
                        observableInt3 = null;
                    }
                    str6 = str17;
                    R(17, observableInt3);
                    if (observableInt3 != null) {
                    }
                    j18 = j17 & 2359300;
                    i4 = i13;
                    if (j18 != 0) {
                        if (kVar != null) {
                            observableBoolean5 = kVar.Q;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(18, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z22 = observableBoolean5.b;
                        } else {
                            z22 = false;
                        }
                        if (j18 != 0) {
                            if (z22) {
                                j20 = 33554432;
                            } else {
                                j20 = 16777216;
                            }
                            j17 |= j20;
                        }
                        if (z22) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        long j215 = j17;
                        i5 = i11;
                        j19 = j215;
                    } else {
                        j19 = j17;
                        i5 = 0;
                    }
                    long j216 = j19;
                    if ((j19 & 2621444) == 0) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField9 = kVar.F;
                        } else {
                            observableField9 = null;
                        }
                        R(19, observableField9);
                        if (observableField9 != null) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = (String) observableField9.e();
                        } else {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        }
                    }
                    z5 = z21;
                    j5 = j216;
                } else {
                    observableField3 = observableField8;
                    str6 = str17;
                }
                j18 = j17 & 2359300;
                i4 = i13;
                if (j18 != 0) {
                    if (kVar != null) {
                        observableBoolean5 = kVar.Q;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(18, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z22 = observableBoolean5.b;
                    } else {
                        z22 = false;
                    }
                    if (j18 != 0) {
                        if (z22) {
                            j20 = 33554432;
                        } else {
                            j20 = 16777216;
                        }
                        j17 |= j20;
                    }
                    if (z22) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    long j217 = j17;
                    i5 = i11;
                    j19 = j217;
                } else {
                    j19 = j17;
                    i5 = 0;
                }
                long j218 = j19;
                if ((j19 & 2621444) == 0) {
                    z4 = z19;
                    textColor = textColor3;
                    z2 = z20;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField9 = kVar.F;
                    } else {
                        observableField9 = null;
                    }
                    R(19, observableField9);
                    if (observableField9 != null) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = (String) observableField9.e();
                    } else {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    }
                }
                z5 = z21;
                j5 = j218;
            } else {
                j14 = j2;
            }
            if ((j14 & 3147780) != 0) {
                if (kVar != null) {
                    observableInt4 = kVar.f2;
                    observableField10 = kVar.g2;
                } else {
                    observableInt4 = null;
                    observableField10 = null;
                }
                bool = bool2;
                R(11, observableInt4);
                R(20, observableField10);
                if (observableInt4 != null) {
                    i10 = observableInt4.b;
                } else {
                    i10 = 0;
                }
                if (observableField10 != null) {
                }
                j15 = j14 & 2105348;
                i7 = i10;
                if (j15 != 0) {
                    if (kVar != null) {
                        observableBoolean6 = kVar.c2;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(13, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z23 = observableBoolean6.b;
                    } else {
                        z23 = false;
                    }
                    if (j15 != 0) {
                        if (z23) {
                            j14 |= 586263035904L;
                        } else {
                            j14 |= 293131517952L;
                        }
                    }
                    View view3 = this.G;
                    observableBoolean = observableBoolean6;
                    if (z23) {
                        i12 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                    } else {
                        i12 = in.swiggy.android.commonsui.ui.f.white100;
                    }
                    int iN3 = androidx.databinding.z.n(view3, i12);
                    if (z23) {
                        textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                    } else {
                        textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    if (z23) {
                        textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                    } else {
                        textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    TextColor textColor7 = textColor4;
                    i3 = iN3;
                    long j219 = j14;
                    z21 = z23;
                    textColor2 = textColor7;
                    j16 = j219;
                } else {
                    j16 = j14;
                    i3 = 0;
                    z21 = false;
                    textColor2 = null;
                    observableBoolean = null;
                    textColor3 = null;
                }
                if ((j16 & j4) != 0) {
                    j17 = j16;
                    if (kVar != null) {
                        observableField8 = kVar.A;
                    } else {
                        observableField8 = null;
                    }
                    R(14, observableField8);
                    if (observableField8 != null) {
                    }
                    if ((j17 & j3) != 0) {
                        observableField3 = observableField8;
                        if (kVar != null) {
                            observableInt3 = kVar.L;
                        } else {
                            observableInt3 = null;
                        }
                        str6 = str17;
                        R(17, observableInt3);
                        if (observableInt3 != null) {
                        }
                        j18 = j17 & 2359300;
                        i4 = i13;
                        if (j18 != 0) {
                            if (kVar != null) {
                                observableBoolean5 = kVar.Q;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(18, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z22 = observableBoolean5.b;
                            } else {
                                z22 = false;
                            }
                            if (j18 != 0) {
                                if (z22) {
                                    j20 = 33554432;
                                } else {
                                    j20 = 16777216;
                                }
                                j17 |= j20;
                            }
                            if (z22) {
                                i11 = 0;
                            } else {
                                i11 = 8;
                            }
                            long j2110 = j17;
                            i5 = i11;
                            j19 = j2110;
                        } else {
                            j19 = j17;
                            i5 = 0;
                        }
                        long j2111 = j19;
                        if ((j19 & 2621444) == 0) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField9 = kVar.F;
                            } else {
                                observableField9 = null;
                            }
                            R(19, observableField9);
                            if (observableField9 != null) {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = (String) observableField9.e();
                            } else {
                                z4 = z19;
                                textColor = textColor3;
                                z2 = z20;
                                str = null;
                            }
                        }
                        z5 = z21;
                        j5 = j2111;
                    } else {
                        observableField3 = observableField8;
                        str6 = str17;
                    }
                    j18 = j17 & 2359300;
                    i4 = i13;
                    if (j18 != 0) {
                        if (kVar != null) {
                            observableBoolean5 = kVar.Q;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(18, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z22 = observableBoolean5.b;
                        } else {
                            z22 = false;
                        }
                        if (j18 != 0) {
                            if (z22) {
                                j20 = 33554432;
                            } else {
                                j20 = 16777216;
                            }
                            j17 |= j20;
                        }
                        if (z22) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        long j2112 = j17;
                        i5 = i11;
                        j19 = j2112;
                    } else {
                        j19 = j17;
                        i5 = 0;
                    }
                    long j2113 = j19;
                    if ((j19 & 2621444) == 0) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField9 = kVar.F;
                        } else {
                            observableField9 = null;
                        }
                        R(19, observableField9);
                        if (observableField9 != null) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = (String) observableField9.e();
                        } else {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        }
                    }
                    z5 = z21;
                    j5 = j2113;
                } else {
                    j17 = j16;
                    observableField8 = null;
                }
                if ((j17 & j3) != 0) {
                    observableField3 = observableField8;
                    if (kVar != null) {
                        observableInt3 = kVar.L;
                    } else {
                        observableInt3 = null;
                    }
                    str6 = str17;
                    R(17, observableInt3);
                    if (observableInt3 != null) {
                    }
                    j18 = j17 & 2359300;
                    i4 = i13;
                    if (j18 != 0) {
                        if (kVar != null) {
                            observableBoolean5 = kVar.Q;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(18, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z22 = observableBoolean5.b;
                        } else {
                            z22 = false;
                        }
                        if (j18 != 0) {
                            if (z22) {
                                j20 = 33554432;
                            } else {
                                j20 = 16777216;
                            }
                            j17 |= j20;
                        }
                        if (z22) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        long j2114 = j17;
                        i5 = i11;
                        j19 = j2114;
                    } else {
                        j19 = j17;
                        i5 = 0;
                    }
                    long j2115 = j19;
                    if ((j19 & 2621444) == 0) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField9 = kVar.F;
                        } else {
                            observableField9 = null;
                        }
                        R(19, observableField9);
                        if (observableField9 != null) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = (String) observableField9.e();
                        } else {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        }
                    }
                    z5 = z21;
                    j5 = j2115;
                } else {
                    observableField3 = observableField8;
                    str6 = str17;
                }
                j18 = j17 & 2359300;
                i4 = i13;
                if (j18 != 0) {
                    if (kVar != null) {
                        observableBoolean5 = kVar.Q;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(18, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z22 = observableBoolean5.b;
                    } else {
                        z22 = false;
                    }
                    if (j18 != 0) {
                        if (z22) {
                            j20 = 33554432;
                        } else {
                            j20 = 16777216;
                        }
                        j17 |= j20;
                    }
                    if (z22) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    long j2116 = j17;
                    i5 = i11;
                    j19 = j2116;
                } else {
                    j19 = j17;
                    i5 = 0;
                }
                long j2117 = j19;
                if ((j19 & 2621444) == 0) {
                    z4 = z19;
                    textColor = textColor3;
                    z2 = z20;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField9 = kVar.F;
                    } else {
                        observableField9 = null;
                    }
                    R(19, observableField9);
                    if (observableField9 != null) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = (String) observableField9.e();
                    } else {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    }
                }
                z5 = z21;
                j5 = j2117;
            } else {
                bool = bool2;
                i10 = 0;
            }
            j15 = j14 & 2105348;
            i7 = i10;
            if (j15 != 0) {
                if (kVar != null) {
                    observableBoolean6 = kVar.c2;
                } else {
                    observableBoolean6 = null;
                }
                R(13, observableBoolean6);
                if (observableBoolean6 != null) {
                    z23 = observableBoolean6.b;
                } else {
                    z23 = false;
                }
                if (j15 != 0) {
                    if (z23) {
                        j14 |= 586263035904L;
                    } else {
                        j14 |= 293131517952L;
                    }
                }
                View view4 = this.G;
                observableBoolean = observableBoolean6;
                if (z23) {
                    i12 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                } else {
                    i12 = in.swiggy.android.commonsui.ui.f.white100;
                }
                int iN4 = androidx.databinding.z.n(view4, i12);
                if (z23) {
                    textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                } else {
                    textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
                if (z23) {
                    textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                } else {
                    textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
                TextColor textColor8 = textColor4;
                i3 = iN4;
                long j2118 = j14;
                z21 = z23;
                textColor2 = textColor8;
                j16 = j2118;
            } else {
                j16 = j14;
                i3 = 0;
                z21 = false;
                textColor2 = null;
                observableBoolean = null;
                textColor3 = null;
            }
            if ((j16 & j4) != 0) {
                j17 = j16;
                if (kVar != null) {
                    observableField8 = kVar.A;
                } else {
                    observableField8 = null;
                }
                R(14, observableField8);
                if (observableField8 != null) {
                }
                if ((j17 & j3) != 0) {
                    observableField3 = observableField8;
                    if (kVar != null) {
                        observableInt3 = kVar.L;
                    } else {
                        observableInt3 = null;
                    }
                    str6 = str17;
                    R(17, observableInt3);
                    if (observableInt3 != null) {
                    }
                    j18 = j17 & 2359300;
                    i4 = i13;
                    if (j18 != 0) {
                        if (kVar != null) {
                            observableBoolean5 = kVar.Q;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(18, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z22 = observableBoolean5.b;
                        } else {
                            z22 = false;
                        }
                        if (j18 != 0) {
                            if (z22) {
                                j20 = 33554432;
                            } else {
                                j20 = 16777216;
                            }
                            j17 |= j20;
                        }
                        if (z22) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        long j2119 = j17;
                        i5 = i11;
                        j19 = j2119;
                    } else {
                        j19 = j17;
                        i5 = 0;
                    }
                    long j21110 = j19;
                    if ((j19 & 2621444) == 0) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField9 = kVar.F;
                        } else {
                            observableField9 = null;
                        }
                        R(19, observableField9);
                        if (observableField9 != null) {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = (String) observableField9.e();
                        } else {
                            z4 = z19;
                            textColor = textColor3;
                            z2 = z20;
                            str = null;
                        }
                    }
                    z5 = z21;
                    j5 = j21110;
                } else {
                    observableField3 = observableField8;
                    str6 = str17;
                }
                j18 = j17 & 2359300;
                i4 = i13;
                if (j18 != 0) {
                    if (kVar != null) {
                        observableBoolean5 = kVar.Q;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(18, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z22 = observableBoolean5.b;
                    } else {
                        z22 = false;
                    }
                    if (j18 != 0) {
                        if (z22) {
                            j20 = 33554432;
                        } else {
                            j20 = 16777216;
                        }
                        j17 |= j20;
                    }
                    if (z22) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    long j21111 = j17;
                    i5 = i11;
                    j19 = j21111;
                } else {
                    j19 = j17;
                    i5 = 0;
                }
                long j21112 = j19;
                if ((j19 & 2621444) == 0) {
                    z4 = z19;
                    textColor = textColor3;
                    z2 = z20;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField9 = kVar.F;
                    } else {
                        observableField9 = null;
                    }
                    R(19, observableField9);
                    if (observableField9 != null) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = (String) observableField9.e();
                    } else {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    }
                }
                z5 = z21;
                j5 = j21112;
            } else {
                j17 = j16;
                observableField8 = null;
            }
            if ((j17 & j3) != 0) {
                observableField3 = observableField8;
                if (kVar != null) {
                    observableInt3 = kVar.L;
                } else {
                    observableInt3 = null;
                }
                str6 = str17;
                R(17, observableInt3);
                if (observableInt3 != null) {
                }
                j18 = j17 & 2359300;
                i4 = i13;
                if (j18 != 0) {
                    if (kVar != null) {
                        observableBoolean5 = kVar.Q;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(18, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z22 = observableBoolean5.b;
                    } else {
                        z22 = false;
                    }
                    if (j18 != 0) {
                        if (z22) {
                            j20 = 33554432;
                        } else {
                            j20 = 16777216;
                        }
                        j17 |= j20;
                    }
                    if (z22) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    long j21113 = j17;
                    i5 = i11;
                    j19 = j21113;
                } else {
                    j19 = j17;
                    i5 = 0;
                }
                long j21114 = j19;
                if ((j19 & 2621444) == 0) {
                    z4 = z19;
                    textColor = textColor3;
                    z2 = z20;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField9 = kVar.F;
                    } else {
                        observableField9 = null;
                    }
                    R(19, observableField9);
                    if (observableField9 != null) {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = (String) observableField9.e();
                    } else {
                        z4 = z19;
                        textColor = textColor3;
                        z2 = z20;
                        str = null;
                    }
                }
                z5 = z21;
                j5 = j21114;
            } else {
                observableField3 = observableField8;
                str6 = str17;
            }
            j18 = j17 & 2359300;
            i4 = i13;
            if (j18 != 0) {
                if (kVar != null) {
                    observableBoolean5 = kVar.Q;
                } else {
                    observableBoolean5 = null;
                }
                R(18, observableBoolean5);
                if (observableBoolean5 != null) {
                    z22 = observableBoolean5.b;
                } else {
                    z22 = false;
                }
                if (j18 != 0) {
                    if (z22) {
                        j20 = 33554432;
                    } else {
                        j20 = 16777216;
                    }
                    j17 |= j20;
                }
                if (z22) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                long j21115 = j17;
                i5 = i11;
                j19 = j21115;
            } else {
                j19 = j17;
                i5 = 0;
            }
            long j21116 = j19;
            if ((j19 & 2621444) == 0) {
                z4 = z19;
                textColor = textColor3;
                z2 = z20;
                str = null;
            } else {
                if (kVar != null) {
                    observableField9 = kVar.F;
                } else {
                    observableField9 = null;
                }
                R(19, observableField9);
                if (observableField9 != null) {
                    z4 = z19;
                    textColor = textColor3;
                    z2 = z20;
                    str = (String) observableField9.e();
                } else {
                    z4 = z19;
                    textColor = textColor3;
                    z2 = z20;
                    str = null;
                }
            }
            z5 = z21;
            j5 = j21116;
        } else {
            j3 = 2228228;
            j4 = 2113540;
            j5 = j2;
            i2 = 0;
            i3 = 0;
            str = null;
            i4 = 0;
            bool = null;
            i5 = 0;
            drawable = null;
            string = null;
            textColor = null;
            textColor2 = null;
            z = false;
            i6 = 0;
            qVar = null;
            z2 = false;
            z3 = false;
            str2 = null;
            observableField = null;
            str3 = null;
            z4 = false;
            observableField2 = null;
            z5 = false;
            str4 = null;
            observableBoolean = null;
            str5 = null;
            observableField3 = null;
            str6 = null;
            i7 = 0;
        }
        long j30 = j5 & 175921860444160L;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float dimension2 = j30 != 0 ? this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_10dp) : 0.0f;
        if ((j5 & 67108864) != 0) {
            ObservableField observableField14 = kVar != null ? kVar.I : null;
            f2 = dimension2;
            R(3, observableField14);
            string2 = observableField14 != null ? (String) observableField14.e() : null;
            if ((j5 & 2251799813685248L) != 0) {
                if (kVar != null) {
                    observableField7 = kVar.z;
                } else {
                    observableField7 = observableField2;
                }
                R(4, observableField7);
                if (observableField7 != null) {
                    str7 = (String) observableField7.e();
                } else {
                    str7 = str3;
                }
                if (str7 != null) {
                    zIsEmpty2 = str7.isEmpty();
                } else {
                    zIsEmpty2 = false;
                }
                z6 = !zIsEmpty2;
            } else {
                str7 = str3;
                z6 = false;
            }
            if ((j5 & 8388608) != 0) {
                z7 = z6;
                if (kVar != null) {
                    observableField6 = kVar.E;
                } else {
                    observableField6 = null;
                }
                str8 = str7;
                R(6, observableField6);
                str9 = observableField6 != null ? (String) observableField6.e() : null;
                if ((j5 & 4398046511104L) != 0) {
                    if (kVar != null) {
                        observableInt2 = kVar.N;
                    } else {
                        observableInt2 = null;
                    }
                    str10 = str9;
                    R(8, observableInt2);
                    i8 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j5 & 4194304) != 0) {
                        if (kVar != null) {
                            observableField5 = kVar.x;
                        } else {
                            observableField5 = observableField;
                        }
                        qVar2 = qVar;
                        R(12, observableField5);
                        if (observableField5 != null) {
                            str11 = (String) observableField5.e();
                        }
                        if ((j5 & 26388279066624L) != 0) {
                            dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        } else {
                            dimension = 0.0f;
                        }
                        if ((j5 & 536870912) != 0) {
                            if (kVar != null) {
                                observableField4 = kVar.A;
                            } else {
                                observableField4 = observableField3;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str6 = (String) observableField4.e();
                            }
                            if (str6 != null) {
                                zIsEmpty = str6.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z8 = !zIsEmpty;
                        } else {
                            z8 = false;
                        }
                        str12 = str6;
                        if ((j5 & 8589934592L) != 0) {
                            z9 = z8;
                            if (kVar != null) {
                                observableBoolean4 = kVar.J;
                            } else {
                                observableBoolean4 = null;
                            }
                            z10 = z;
                            R(15, observableBoolean4);
                            boolean z24 = observableBoolean4 != null ? observableBoolean4.b : false;
                            z11 = z24;
                            if ((j5 & 70368744177664L) == 0) {
                                i9 = 0;
                            } else {
                                if (kVar != null) {
                                    observableInt = kVar.O;
                                } else {
                                    observableInt = null;
                                }
                                R(16, observableInt);
                                if (observableInt != null) {
                                    i9 = observableInt.b;
                                } else {
                                    i9 = 0;
                                }
                            }
                            if ((j5 & 2101318) != 0) {
                                if (!z3) {
                                    str10 = str11;
                                }
                                str13 = str10;
                            } else {
                                str13 = null;
                            }
                            if ((j5 & 2097166) != 0) {
                                if (z3) {
                                    string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                                }
                                str14 = string2;
                            } else {
                                string = string;
                                str14 = null;
                            }
                            j6 = j5 & 2113670;
                            if (j6 != 0) {
                                if (!z4) {
                                    z9 = false;
                                }
                                if (j6 != 0) {
                                    if (z9) {
                                        j13 = 9007199254740992L;
                                    } else {
                                        j13 = 4503599627370496L;
                                    }
                                    j5 |= j13;
                                }
                            } else {
                                z9 = false;
                            }
                            j7 = j5 & 2138118;
                            if (j7 != 0) {
                                if (!z4) {
                                    z11 = false;
                                }
                                if (j7 != 0) {
                                    if (z11) {
                                        j5 |= 562949953421312L;
                                    } else {
                                        j5 |= 281474976710656L;
                                    }
                                }
                            } else {
                                z11 = false;
                            }
                            if ((j5 & 2097414) != 0) {
                                f3 = 0.0f;
                            } else if (z3) {
                                f3 = dimension;
                            } else {
                                f3 = i8;
                            }
                            if ((j5 & 2097158) != 0) {
                                if (z3) {
                                    dimension = f2;
                                }
                                f4 = dimension;
                            } else {
                                f4 = 0.0f;
                            }
                            if ((j5 & 2162694) != 0) {
                                if (z3) {
                                    f6 = f2;
                                } else {
                                    f6 = i9;
                                }
                            }
                            f5 = f6;
                            j8 = j5 & 2097302;
                            if (j8 != 0) {
                                if (!z4) {
                                    z7 = false;
                                }
                                if (j8 != 0) {
                                    if (z7) {
                                        j12 = 36028797018963968L;
                                    } else {
                                        j12 = 18014398509481984L;
                                    }
                                    j5 |= j12;
                                }
                            } else {
                                z7 = false;
                            }
                            if ((j5 & 45035996273704960L) != 0) {
                                str15 = str14;
                                if (kVar != null) {
                                    observableBoolean3 = kVar.A0;
                                } else {
                                    observableBoolean3 = null;
                                }
                                str16 = str12;
                                R(7, observableBoolean3);
                                z12 = observableBoolean3 != null ? observableBoolean3.b : false;
                                if ((j5 & 562949953421312L) != 0) {
                                    if (kVar != null) {
                                        observableBoolean2 = kVar.c2;
                                    } else {
                                        observableBoolean2 = observableBoolean;
                                    }
                                    R(13, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z5 = observableBoolean2.b;
                                    }
                                    if ((j5 & 2105348) != 0) {
                                        if (z5) {
                                            j5 |= 586263035904L;
                                        } else {
                                            j5 |= 293131517952L;
                                        }
                                    }
                                }
                                j9 = j5 & 2138118;
                                if (j9 != 0) {
                                    if (!z11) {
                                        z5 = false;
                                    }
                                    z13 = z5;
                                } else {
                                    z13 = false;
                                }
                                j10 = j5 & 2113670;
                                if (j10 != 0) {
                                    if (z9) {
                                        z18 = z12;
                                    } else {
                                        z18 = false;
                                    }
                                    z14 = z18;
                                } else {
                                    z14 = false;
                                }
                                j11 = j5 & 2097302;
                                if (j11 != 0) {
                                    if (z7) {
                                        z17 = z12;
                                    } else {
                                        z17 = false;
                                    }
                                    z15 = z17;
                                } else {
                                    z15 = false;
                                }
                                if ((j5 & 2105348) != 0) {
                                    z16 = z15;
                                    this.w.setTextColor(textColor2);
                                    this.A.setTextColor(textColor);
                                    this.C.setTextColor(textColor2);
                                    this.D.setTextColor(textColor2);
                                    this.F.setTextColor(textColor2);
                                    if (androidx.databinding.z.p >= 16) {
                                        this.G.setBackground(new ColorDrawable(i3));
                                    }
                                } else {
                                    z16 = z15;
                                }
                                if ((j5 & 2097414) != 0) {
                                    kotlin.jvm.internal.m.j0(this.w, f3);
                                }
                                if ((j5 & 2101318) != 0) {
                                    com.bumptech.glide.d.y0(this.w, str13);
                                }
                                if ((j5 & 2101252) != 0) {
                                    com.facebook.appevents.c.z0(this.w, z2);
                                }
                                if ((j5 & 2097158) != 0) {
                                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                                    kotlin.jvm.internal.m.d(this.y, i2);
                                    kotlin.jvm.internal.m.d(this.D, i6);
                                }
                                if ((j5 & 2162694) != 0) {
                                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                                }
                                if ((j5 & 2621444) != 0) {
                                    com.bumptech.glide.d.y0(this.y, str);
                                }
                                if ((j5 & 2359300) != 0) {
                                    kotlin.jvm.internal.m.d(this.z, i5);
                                }
                                if ((j5 & j3) != 0) {
                                    kotlin.jvm.internal.m.X(this.z, i4);
                                }
                                if ((j5 & j4) != 0) {
                                    com.bumptech.glide.d.y0(this.A, str16);
                                }
                                if (j10 != 0) {
                                    com.facebook.appevents.c.z0(this.A, z14);
                                }
                                if ((j5 & 2101300) != 0 && androidx.databinding.z.p >= 4) {
                                    this.I.setContentDescription(string);
                                }
                                if ((j5 & 2097668) != 0) {
                                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                                }
                                if ((j5 & 2097156) != 0) {
                                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                                }
                                if ((j5 & 2097152) != 0) {
                                    MaterialCardView materialCardView = this.I;
                                    com.facebook.appevents.c.W(materialCardView, materialCardView.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                                }
                                if (j9 != 0) {
                                    com.facebook.appevents.c.z0(this.J, z13);
                                }
                                if ((j5 & 2098180) != 0) {
                                    kotlin.jvm.internal.m.e(this.B, bool);
                                }
                                if ((j5 & 3147780) != 0) {
                                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                                }
                                if ((j5 & 2097166) != 0) {
                                    com.bumptech.glide.d.y0(this.C, str15);
                                }
                                if ((j5 & 2097188) != 0) {
                                    com.bumptech.glide.d.y0(this.D, str5);
                                }
                                if ((j5 & 2097157) != 0) {
                                    com.bumptech.glide.d.y0(this.E, str4);
                                }
                                if ((j5 & 2097172) != 0) {
                                    com.bumptech.glide.d.y0(this.F, str8);
                                }
                                if (j11 != 0) {
                                    boolean z25 = z16;
                                    com.facebook.appevents.c.z0(this.F, z25);
                                    com.facebook.appevents.c.z0(this.G, z25);
                                }
                            }
                            str15 = str14;
                            str16 = str12;
                            if ((j5 & 562949953421312L) != 0) {
                                if (kVar != null) {
                                    observableBoolean2 = kVar.c2;
                                } else {
                                    observableBoolean2 = observableBoolean;
                                }
                                R(13, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z5 = observableBoolean2.b;
                                }
                                if ((j5 & 2105348) != 0) {
                                    if (z5) {
                                        j5 |= 586263035904L;
                                    } else {
                                        j5 |= 293131517952L;
                                    }
                                }
                            }
                            j9 = j5 & 2138118;
                            if (j9 != 0) {
                                if (!z11) {
                                    z5 = false;
                                }
                                z13 = z5;
                            } else {
                                z13 = false;
                            }
                            j10 = j5 & 2113670;
                            if (j10 != 0) {
                                if (z9) {
                                    z18 = z12;
                                } else {
                                    z18 = false;
                                }
                                z14 = z18;
                            } else {
                                z14 = false;
                            }
                            j11 = j5 & 2097302;
                            if (j11 != 0) {
                                if (z7) {
                                    z17 = z12;
                                } else {
                                    z17 = false;
                                }
                                z15 = z17;
                            } else {
                                z15 = false;
                            }
                            if ((j5 & 2105348) != 0) {
                                z16 = z15;
                                this.w.setTextColor(textColor2);
                                this.A.setTextColor(textColor);
                                this.C.setTextColor(textColor2);
                                this.D.setTextColor(textColor2);
                                this.F.setTextColor(textColor2);
                                if (androidx.databinding.z.p >= 16) {
                                    this.G.setBackground(new ColorDrawable(i3));
                                }
                            } else {
                                z16 = z15;
                            }
                            if ((j5 & 2097414) != 0) {
                                kotlin.jvm.internal.m.j0(this.w, f3);
                            }
                            if ((j5 & 2101318) != 0) {
                                com.bumptech.glide.d.y0(this.w, str13);
                            }
                            if ((j5 & 2101252) != 0) {
                                com.facebook.appevents.c.z0(this.w, z2);
                            }
                            if ((j5 & 2097158) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                                kotlin.jvm.internal.m.d(this.y, i2);
                                kotlin.jvm.internal.m.d(this.D, i6);
                            }
                            if ((j5 & 2162694) != 0) {
                                in.swiggy.android.network.interceptors.v.A(this.x, f5);
                            }
                            if ((j5 & 2621444) != 0) {
                                com.bumptech.glide.d.y0(this.y, str);
                            }
                            if ((j5 & 2359300) != 0) {
                                kotlin.jvm.internal.m.d(this.z, i5);
                            }
                            if ((j5 & j3) != 0) {
                                kotlin.jvm.internal.m.X(this.z, i4);
                            }
                            if ((j5 & j4) != 0) {
                                com.bumptech.glide.d.y0(this.A, str16);
                            }
                            if (j10 != 0) {
                                com.facebook.appevents.c.z0(this.A, z14);
                            }
                            if ((j5 & 2101300) != 0) {
                                this.I.setContentDescription(string);
                            }
                            if ((j5 & 2097668) != 0) {
                                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                            }
                            if ((j5 & 2097156) != 0) {
                                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                            }
                            if ((j5 & 2097152) != 0) {
                                MaterialCardView materialCardView2 = this.I;
                                com.facebook.appevents.c.W(materialCardView2, materialCardView2.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                            }
                            if (j9 != 0) {
                                com.facebook.appevents.c.z0(this.J, z13);
                            }
                            if ((j5 & 2098180) != 0) {
                                kotlin.jvm.internal.m.e(this.B, bool);
                            }
                            if ((j5 & 3147780) != 0) {
                                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                            }
                            if ((j5 & 2097166) != 0) {
                                com.bumptech.glide.d.y0(this.C, str15);
                            }
                            if ((j5 & 2097188) != 0) {
                                com.bumptech.glide.d.y0(this.D, str5);
                            }
                            if ((j5 & 2097157) != 0) {
                                com.bumptech.glide.d.y0(this.E, str4);
                            }
                            if ((j5 & 2097172) != 0) {
                                com.bumptech.glide.d.y0(this.F, str8);
                            }
                            if (j11 != 0) {
                                boolean z26 = z16;
                                com.facebook.appevents.c.z0(this.F, z26);
                                com.facebook.appevents.c.z0(this.G, z26);
                            }
                        }
                        z9 = z8;
                        z10 = z;
                        z11 = z24;
                        if ((j5 & 70368744177664L) == 0) {
                            i9 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.O;
                            } else {
                                observableInt = null;
                            }
                            R(16, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        if ((j5 & 2101318) != 0) {
                            if (!z3) {
                                str10 = str11;
                            }
                            str13 = str10;
                        } else {
                            str13 = null;
                        }
                        if ((j5 & 2097166) != 0) {
                            if (z3) {
                                string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                            }
                            str14 = string2;
                        } else {
                            string = string;
                            str14 = null;
                        }
                        j6 = j5 & 2113670;
                        if (j6 != 0) {
                            if (!z4) {
                                z9 = false;
                            }
                            if (j6 != 0) {
                                if (z9) {
                                    j13 = 9007199254740992L;
                                } else {
                                    j13 = 4503599627370496L;
                                }
                                j5 |= j13;
                            }
                        } else {
                            z9 = false;
                        }
                        j7 = j5 & 2138118;
                        if (j7 != 0) {
                            if (!z4) {
                                z11 = false;
                            }
                            if (j7 != 0) {
                                if (z11) {
                                    j5 |= 562949953421312L;
                                } else {
                                    j5 |= 281474976710656L;
                                }
                            }
                        } else {
                            z11 = false;
                        }
                        if ((j5 & 2097414) != 0) {
                            f3 = 0.0f;
                        } else if (z3) {
                            f3 = dimension;
                        } else {
                            f3 = i8;
                        }
                        if ((j5 & 2097158) != 0) {
                            if (z3) {
                                dimension = f2;
                            }
                            f4 = dimension;
                        } else {
                            f4 = 0.0f;
                        }
                        if ((j5 & 2162694) != 0) {
                            if (z3) {
                                f6 = f2;
                            } else {
                                f6 = i9;
                            }
                        }
                        f5 = f6;
                        j8 = j5 & 2097302;
                        if (j8 != 0) {
                            if (!z4) {
                                z7 = false;
                            }
                            if (j8 != 0) {
                                if (z7) {
                                    j12 = 36028797018963968L;
                                } else {
                                    j12 = 18014398509481984L;
                                }
                                j5 |= j12;
                            }
                        } else {
                            z7 = false;
                        }
                        if ((j5 & 45035996273704960L) != 0) {
                            str15 = str14;
                            if (kVar != null) {
                                observableBoolean3 = kVar.A0;
                            } else {
                                observableBoolean3 = null;
                            }
                            str16 = str12;
                            R(7, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j5 & 562949953421312L) != 0) {
                                if (kVar != null) {
                                    observableBoolean2 = kVar.c2;
                                } else {
                                    observableBoolean2 = observableBoolean;
                                }
                                R(13, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z5 = observableBoolean2.b;
                                }
                                if ((j5 & 2105348) != 0) {
                                    if (z5) {
                                        j5 |= 586263035904L;
                                    } else {
                                        j5 |= 293131517952L;
                                    }
                                }
                            }
                            j9 = j5 & 2138118;
                            if (j9 != 0) {
                                if (!z11) {
                                    z5 = false;
                                }
                                z13 = z5;
                            } else {
                                z13 = false;
                            }
                            j10 = j5 & 2113670;
                            if (j10 != 0) {
                                if (z9) {
                                    z18 = z12;
                                } else {
                                    z18 = false;
                                }
                                z14 = z18;
                            } else {
                                z14 = false;
                            }
                            j11 = j5 & 2097302;
                            if (j11 != 0) {
                                if (z7) {
                                    z17 = z12;
                                } else {
                                    z17 = false;
                                }
                                z15 = z17;
                            } else {
                                z15 = false;
                            }
                            if ((j5 & 2105348) != 0) {
                                z16 = z15;
                                this.w.setTextColor(textColor2);
                                this.A.setTextColor(textColor);
                                this.C.setTextColor(textColor2);
                                this.D.setTextColor(textColor2);
                                this.F.setTextColor(textColor2);
                                if (androidx.databinding.z.p >= 16) {
                                    this.G.setBackground(new ColorDrawable(i3));
                                }
                            } else {
                                z16 = z15;
                            }
                            if ((j5 & 2097414) != 0) {
                                kotlin.jvm.internal.m.j0(this.w, f3);
                            }
                            if ((j5 & 2101318) != 0) {
                                com.bumptech.glide.d.y0(this.w, str13);
                            }
                            if ((j5 & 2101252) != 0) {
                                com.facebook.appevents.c.z0(this.w, z2);
                            }
                            if ((j5 & 2097158) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                                kotlin.jvm.internal.m.d(this.y, i2);
                                kotlin.jvm.internal.m.d(this.D, i6);
                            }
                            if ((j5 & 2162694) != 0) {
                                in.swiggy.android.network.interceptors.v.A(this.x, f5);
                            }
                            if ((j5 & 2621444) != 0) {
                                com.bumptech.glide.d.y0(this.y, str);
                            }
                            if ((j5 & 2359300) != 0) {
                                kotlin.jvm.internal.m.d(this.z, i5);
                            }
                            if ((j5 & j3) != 0) {
                                kotlin.jvm.internal.m.X(this.z, i4);
                            }
                            if ((j5 & j4) != 0) {
                                com.bumptech.glide.d.y0(this.A, str16);
                            }
                            if (j10 != 0) {
                                com.facebook.appevents.c.z0(this.A, z14);
                            }
                            if ((j5 & 2101300) != 0) {
                                this.I.setContentDescription(string);
                            }
                            if ((j5 & 2097668) != 0) {
                                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                            }
                            if ((j5 & 2097156) != 0) {
                                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                            }
                            if ((j5 & 2097152) != 0) {
                                MaterialCardView materialCardView3 = this.I;
                                com.facebook.appevents.c.W(materialCardView3, materialCardView3.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                            }
                            if (j9 != 0) {
                                com.facebook.appevents.c.z0(this.J, z13);
                            }
                            if ((j5 & 2098180) != 0) {
                                kotlin.jvm.internal.m.e(this.B, bool);
                            }
                            if ((j5 & 3147780) != 0) {
                                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                            }
                            if ((j5 & 2097166) != 0) {
                                com.bumptech.glide.d.y0(this.C, str15);
                            }
                            if ((j5 & 2097188) != 0) {
                                com.bumptech.glide.d.y0(this.D, str5);
                            }
                            if ((j5 & 2097157) != 0) {
                                com.bumptech.glide.d.y0(this.E, str4);
                            }
                            if ((j5 & 2097172) != 0) {
                                com.bumptech.glide.d.y0(this.F, str8);
                            }
                            if (j11 != 0) {
                                boolean z27 = z16;
                                com.facebook.appevents.c.z0(this.F, z27);
                                com.facebook.appevents.c.z0(this.G, z27);
                            }
                        }
                        str15 = str14;
                        str16 = str12;
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView4 = this.I;
                            com.facebook.appevents.c.W(materialCardView4, materialCardView4.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z28 = z16;
                            com.facebook.appevents.c.z0(this.F, z28);
                            com.facebook.appevents.c.z0(this.G, z28);
                        }
                    }
                    qVar2 = qVar;
                    str11 = str2;
                    if ((j5 & 26388279066624L) != 0) {
                        dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    } else {
                        dimension = 0.0f;
                    }
                    if ((j5 & 536870912) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.A;
                        } else {
                            observableField4 = observableField3;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str6 = (String) observableField4.e();
                        }
                        if (str6 != null) {
                            zIsEmpty = str6.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z8 = !zIsEmpty;
                    } else {
                        z8 = false;
                    }
                    str12 = str6;
                    if ((j5 & 8589934592L) != 0) {
                        z9 = z8;
                        if (kVar != null) {
                            observableBoolean4 = kVar.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        z10 = z;
                        R(15, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        z11 = z24;
                        if ((j5 & 70368744177664L) == 0) {
                            i9 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.O;
                            } else {
                                observableInt = null;
                            }
                            R(16, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        if ((j5 & 2101318) != 0) {
                            if (!z3) {
                                str10 = str11;
                            }
                            str13 = str10;
                        } else {
                            str13 = null;
                        }
                        if ((j5 & 2097166) != 0) {
                            if (z3) {
                                string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                            }
                            str14 = string2;
                        } else {
                            string = string;
                            str14 = null;
                        }
                        j6 = j5 & 2113670;
                        if (j6 != 0) {
                            if (!z4) {
                                z9 = false;
                            }
                            if (j6 != 0) {
                                if (z9) {
                                    j13 = 9007199254740992L;
                                } else {
                                    j13 = 4503599627370496L;
                                }
                                j5 |= j13;
                            }
                        } else {
                            z9 = false;
                        }
                        j7 = j5 & 2138118;
                        if (j7 != 0) {
                            if (!z4) {
                                z11 = false;
                            }
                            if (j7 != 0) {
                                if (z11) {
                                    j5 |= 562949953421312L;
                                } else {
                                    j5 |= 281474976710656L;
                                }
                            }
                        } else {
                            z11 = false;
                        }
                        if ((j5 & 2097414) != 0) {
                            f3 = 0.0f;
                        } else if (z3) {
                            f3 = dimension;
                        } else {
                            f3 = i8;
                        }
                        if ((j5 & 2097158) != 0) {
                            if (z3) {
                                dimension = f2;
                            }
                            f4 = dimension;
                        } else {
                            f4 = 0.0f;
                        }
                        if ((j5 & 2162694) != 0) {
                            if (z3) {
                                f6 = f2;
                            } else {
                                f6 = i9;
                            }
                        }
                        f5 = f6;
                        j8 = j5 & 2097302;
                        if (j8 != 0) {
                            if (!z4) {
                                z7 = false;
                            }
                            if (j8 != 0) {
                                if (z7) {
                                    j12 = 36028797018963968L;
                                } else {
                                    j12 = 18014398509481984L;
                                }
                                j5 |= j12;
                            }
                        } else {
                            z7 = false;
                        }
                        if ((j5 & 45035996273704960L) != 0) {
                            str15 = str14;
                            if (kVar != null) {
                                observableBoolean3 = kVar.A0;
                            } else {
                                observableBoolean3 = null;
                            }
                            str16 = str12;
                            R(7, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j5 & 562949953421312L) != 0) {
                                if (kVar != null) {
                                    observableBoolean2 = kVar.c2;
                                } else {
                                    observableBoolean2 = observableBoolean;
                                }
                                R(13, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z5 = observableBoolean2.b;
                                }
                                if ((j5 & 2105348) != 0) {
                                    if (z5) {
                                        j5 |= 586263035904L;
                                    } else {
                                        j5 |= 293131517952L;
                                    }
                                }
                            }
                            j9 = j5 & 2138118;
                            if (j9 != 0) {
                                if (!z11) {
                                    z5 = false;
                                }
                                z13 = z5;
                            } else {
                                z13 = false;
                            }
                            j10 = j5 & 2113670;
                            if (j10 != 0) {
                                if (z9) {
                                    z18 = z12;
                                } else {
                                    z18 = false;
                                }
                                z14 = z18;
                            } else {
                                z14 = false;
                            }
                            j11 = j5 & 2097302;
                            if (j11 != 0) {
                                if (z7) {
                                    z17 = z12;
                                } else {
                                    z17 = false;
                                }
                                z15 = z17;
                            } else {
                                z15 = false;
                            }
                            if ((j5 & 2105348) != 0) {
                                z16 = z15;
                                this.w.setTextColor(textColor2);
                                this.A.setTextColor(textColor);
                                this.C.setTextColor(textColor2);
                                this.D.setTextColor(textColor2);
                                this.F.setTextColor(textColor2);
                                if (androidx.databinding.z.p >= 16) {
                                    this.G.setBackground(new ColorDrawable(i3));
                                }
                            } else {
                                z16 = z15;
                            }
                            if ((j5 & 2097414) != 0) {
                                kotlin.jvm.internal.m.j0(this.w, f3);
                            }
                            if ((j5 & 2101318) != 0) {
                                com.bumptech.glide.d.y0(this.w, str13);
                            }
                            if ((j5 & 2101252) != 0) {
                                com.facebook.appevents.c.z0(this.w, z2);
                            }
                            if ((j5 & 2097158) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                                kotlin.jvm.internal.m.d(this.y, i2);
                                kotlin.jvm.internal.m.d(this.D, i6);
                            }
                            if ((j5 & 2162694) != 0) {
                                in.swiggy.android.network.interceptors.v.A(this.x, f5);
                            }
                            if ((j5 & 2621444) != 0) {
                                com.bumptech.glide.d.y0(this.y, str);
                            }
                            if ((j5 & 2359300) != 0) {
                                kotlin.jvm.internal.m.d(this.z, i5);
                            }
                            if ((j5 & j3) != 0) {
                                kotlin.jvm.internal.m.X(this.z, i4);
                            }
                            if ((j5 & j4) != 0) {
                                com.bumptech.glide.d.y0(this.A, str16);
                            }
                            if (j10 != 0) {
                                com.facebook.appevents.c.z0(this.A, z14);
                            }
                            if ((j5 & 2101300) != 0) {
                                this.I.setContentDescription(string);
                            }
                            if ((j5 & 2097668) != 0) {
                                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                            }
                            if ((j5 & 2097156) != 0) {
                                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                            }
                            if ((j5 & 2097152) != 0) {
                                MaterialCardView materialCardView5 = this.I;
                                com.facebook.appevents.c.W(materialCardView5, materialCardView5.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                            }
                            if (j9 != 0) {
                                com.facebook.appevents.c.z0(this.J, z13);
                            }
                            if ((j5 & 2098180) != 0) {
                                kotlin.jvm.internal.m.e(this.B, bool);
                            }
                            if ((j5 & 3147780) != 0) {
                                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                            }
                            if ((j5 & 2097166) != 0) {
                                com.bumptech.glide.d.y0(this.C, str15);
                            }
                            if ((j5 & 2097188) != 0) {
                                com.bumptech.glide.d.y0(this.D, str5);
                            }
                            if ((j5 & 2097157) != 0) {
                                com.bumptech.glide.d.y0(this.E, str4);
                            }
                            if ((j5 & 2097172) != 0) {
                                com.bumptech.glide.d.y0(this.F, str8);
                            }
                            if (j11 != 0) {
                                boolean z29 = z16;
                                com.facebook.appevents.c.z0(this.F, z29);
                                com.facebook.appevents.c.z0(this.G, z29);
                            }
                        }
                        str15 = str14;
                        str16 = str12;
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView6 = this.I;
                            com.facebook.appevents.c.W(materialCardView6, materialCardView6.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z210 = z16;
                            com.facebook.appevents.c.z0(this.F, z210);
                            com.facebook.appevents.c.z0(this.G, z210);
                        }
                    }
                    z9 = z8;
                    z10 = z;
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView7 = this.I;
                            com.facebook.appevents.c.W(materialCardView7, materialCardView7.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z211 = z16;
                            com.facebook.appevents.c.z0(this.F, z211);
                            com.facebook.appevents.c.z0(this.G, z211);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView8 = this.I;
                        com.facebook.appevents.c.W(materialCardView8, materialCardView8.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z212 = z16;
                        com.facebook.appevents.c.z0(this.F, z212);
                        com.facebook.appevents.c.z0(this.G, z212);
                    }
                }
                str10 = str9;
                if ((j5 & 4194304) != 0) {
                    if (kVar != null) {
                        observableField5 = kVar.x;
                    } else {
                        observableField5 = observableField;
                    }
                    qVar2 = qVar;
                    R(12, observableField5);
                    if (observableField5 != null) {
                        str11 = (String) observableField5.e();
                    }
                    if ((j5 & 26388279066624L) != 0) {
                        dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    } else {
                        dimension = 0.0f;
                    }
                    if ((j5 & 536870912) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.A;
                        } else {
                            observableField4 = observableField3;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str6 = (String) observableField4.e();
                        }
                        if (str6 != null) {
                            zIsEmpty = str6.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z8 = !zIsEmpty;
                    } else {
                        z8 = false;
                    }
                    str12 = str6;
                    if ((j5 & 8589934592L) != 0) {
                        z9 = z8;
                        if (kVar != null) {
                            observableBoolean4 = kVar.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        z10 = z;
                        R(15, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        z11 = z24;
                        if ((j5 & 70368744177664L) == 0) {
                            i9 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.O;
                            } else {
                                observableInt = null;
                            }
                            R(16, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        if ((j5 & 2101318) != 0) {
                            if (!z3) {
                                str10 = str11;
                            }
                            str13 = str10;
                        } else {
                            str13 = null;
                        }
                        if ((j5 & 2097166) != 0) {
                            if (z3) {
                                string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                            }
                            str14 = string2;
                        } else {
                            string = string;
                            str14 = null;
                        }
                        j6 = j5 & 2113670;
                        if (j6 != 0) {
                            if (!z4) {
                                z9 = false;
                            }
                            if (j6 != 0) {
                                if (z9) {
                                    j13 = 9007199254740992L;
                                } else {
                                    j13 = 4503599627370496L;
                                }
                                j5 |= j13;
                            }
                        } else {
                            z9 = false;
                        }
                        j7 = j5 & 2138118;
                        if (j7 != 0) {
                            if (!z4) {
                                z11 = false;
                            }
                            if (j7 != 0) {
                                if (z11) {
                                    j5 |= 562949953421312L;
                                } else {
                                    j5 |= 281474976710656L;
                                }
                            }
                        } else {
                            z11 = false;
                        }
                        if ((j5 & 2097414) != 0) {
                            f3 = 0.0f;
                        } else if (z3) {
                            f3 = dimension;
                        } else {
                            f3 = i8;
                        }
                        if ((j5 & 2097158) != 0) {
                            if (z3) {
                                dimension = f2;
                            }
                            f4 = dimension;
                        } else {
                            f4 = 0.0f;
                        }
                        if ((j5 & 2162694) != 0) {
                            if (z3) {
                                f6 = f2;
                            } else {
                                f6 = i9;
                            }
                        }
                        f5 = f6;
                        j8 = j5 & 2097302;
                        if (j8 != 0) {
                            if (!z4) {
                                z7 = false;
                            }
                            if (j8 != 0) {
                                if (z7) {
                                    j12 = 36028797018963968L;
                                } else {
                                    j12 = 18014398509481984L;
                                }
                                j5 |= j12;
                            }
                        } else {
                            z7 = false;
                        }
                        if ((j5 & 45035996273704960L) != 0) {
                            str15 = str14;
                            if (kVar != null) {
                                observableBoolean3 = kVar.A0;
                            } else {
                                observableBoolean3 = null;
                            }
                            str16 = str12;
                            R(7, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j5 & 562949953421312L) != 0) {
                                if (kVar != null) {
                                    observableBoolean2 = kVar.c2;
                                } else {
                                    observableBoolean2 = observableBoolean;
                                }
                                R(13, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z5 = observableBoolean2.b;
                                }
                                if ((j5 & 2105348) != 0) {
                                    if (z5) {
                                        j5 |= 586263035904L;
                                    } else {
                                        j5 |= 293131517952L;
                                    }
                                }
                            }
                            j9 = j5 & 2138118;
                            if (j9 != 0) {
                                if (!z11) {
                                    z5 = false;
                                }
                                z13 = z5;
                            } else {
                                z13 = false;
                            }
                            j10 = j5 & 2113670;
                            if (j10 != 0) {
                                if (z9) {
                                    z18 = z12;
                                } else {
                                    z18 = false;
                                }
                                z14 = z18;
                            } else {
                                z14 = false;
                            }
                            j11 = j5 & 2097302;
                            if (j11 != 0) {
                                if (z7) {
                                    z17 = z12;
                                } else {
                                    z17 = false;
                                }
                                z15 = z17;
                            } else {
                                z15 = false;
                            }
                            if ((j5 & 2105348) != 0) {
                                z16 = z15;
                                this.w.setTextColor(textColor2);
                                this.A.setTextColor(textColor);
                                this.C.setTextColor(textColor2);
                                this.D.setTextColor(textColor2);
                                this.F.setTextColor(textColor2);
                                if (androidx.databinding.z.p >= 16) {
                                    this.G.setBackground(new ColorDrawable(i3));
                                }
                            } else {
                                z16 = z15;
                            }
                            if ((j5 & 2097414) != 0) {
                                kotlin.jvm.internal.m.j0(this.w, f3);
                            }
                            if ((j5 & 2101318) != 0) {
                                com.bumptech.glide.d.y0(this.w, str13);
                            }
                            if ((j5 & 2101252) != 0) {
                                com.facebook.appevents.c.z0(this.w, z2);
                            }
                            if ((j5 & 2097158) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                                kotlin.jvm.internal.m.d(this.y, i2);
                                kotlin.jvm.internal.m.d(this.D, i6);
                            }
                            if ((j5 & 2162694) != 0) {
                                in.swiggy.android.network.interceptors.v.A(this.x, f5);
                            }
                            if ((j5 & 2621444) != 0) {
                                com.bumptech.glide.d.y0(this.y, str);
                            }
                            if ((j5 & 2359300) != 0) {
                                kotlin.jvm.internal.m.d(this.z, i5);
                            }
                            if ((j5 & j3) != 0) {
                                kotlin.jvm.internal.m.X(this.z, i4);
                            }
                            if ((j5 & j4) != 0) {
                                com.bumptech.glide.d.y0(this.A, str16);
                            }
                            if (j10 != 0) {
                                com.facebook.appevents.c.z0(this.A, z14);
                            }
                            if ((j5 & 2101300) != 0) {
                                this.I.setContentDescription(string);
                            }
                            if ((j5 & 2097668) != 0) {
                                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                            }
                            if ((j5 & 2097156) != 0) {
                                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                            }
                            if ((j5 & 2097152) != 0) {
                                MaterialCardView materialCardView9 = this.I;
                                com.facebook.appevents.c.W(materialCardView9, materialCardView9.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                            }
                            if (j9 != 0) {
                                com.facebook.appevents.c.z0(this.J, z13);
                            }
                            if ((j5 & 2098180) != 0) {
                                kotlin.jvm.internal.m.e(this.B, bool);
                            }
                            if ((j5 & 3147780) != 0) {
                                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                            }
                            if ((j5 & 2097166) != 0) {
                                com.bumptech.glide.d.y0(this.C, str15);
                            }
                            if ((j5 & 2097188) != 0) {
                                com.bumptech.glide.d.y0(this.D, str5);
                            }
                            if ((j5 & 2097157) != 0) {
                                com.bumptech.glide.d.y0(this.E, str4);
                            }
                            if ((j5 & 2097172) != 0) {
                                com.bumptech.glide.d.y0(this.F, str8);
                            }
                            if (j11 != 0) {
                                boolean z213 = z16;
                                com.facebook.appevents.c.z0(this.F, z213);
                                com.facebook.appevents.c.z0(this.G, z213);
                            }
                        }
                        str15 = str14;
                        str16 = str12;
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView10 = this.I;
                            com.facebook.appevents.c.W(materialCardView10, materialCardView10.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z214 = z16;
                            com.facebook.appevents.c.z0(this.F, z214);
                            com.facebook.appevents.c.z0(this.G, z214);
                        }
                    }
                    z9 = z8;
                    z10 = z;
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView11 = this.I;
                            com.facebook.appevents.c.W(materialCardView11, materialCardView11.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z215 = z16;
                            com.facebook.appevents.c.z0(this.F, z215);
                            com.facebook.appevents.c.z0(this.G, z215);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView12 = this.I;
                        com.facebook.appevents.c.W(materialCardView12, materialCardView12.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z216 = z16;
                        com.facebook.appevents.c.z0(this.F, z216);
                        com.facebook.appevents.c.z0(this.G, z216);
                    }
                }
                qVar2 = qVar;
                str11 = str2;
                if ((j5 & 26388279066624L) != 0) {
                    dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                } else {
                    dimension = 0.0f;
                }
                if ((j5 & 536870912) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.A;
                    } else {
                        observableField4 = observableField3;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    }
                    if (str6 != null) {
                        zIsEmpty = str6.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z8 = !zIsEmpty;
                } else {
                    z8 = false;
                }
                str12 = str6;
                if ((j5 & 8589934592L) != 0) {
                    z9 = z8;
                    if (kVar != null) {
                        observableBoolean4 = kVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    z10 = z;
                    R(15, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView13 = this.I;
                            com.facebook.appevents.c.W(materialCardView13, materialCardView13.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z217 = z16;
                            com.facebook.appevents.c.z0(this.F, z217);
                            com.facebook.appevents.c.z0(this.G, z217);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView14 = this.I;
                        com.facebook.appevents.c.W(materialCardView14, materialCardView14.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z218 = z16;
                        com.facebook.appevents.c.z0(this.F, z218);
                        com.facebook.appevents.c.z0(this.G, z218);
                    }
                }
                z9 = z8;
                z10 = z;
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView15 = this.I;
                        com.facebook.appevents.c.W(materialCardView15, materialCardView15.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z219 = z16;
                        com.facebook.appevents.c.z0(this.F, z219);
                        com.facebook.appevents.c.z0(this.G, z219);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView16 = this.I;
                    com.facebook.appevents.c.W(materialCardView16, materialCardView16.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z2110 = z16;
                    com.facebook.appevents.c.z0(this.F, z2110);
                    com.facebook.appevents.c.z0(this.G, z2110);
                }
            }
            str8 = str7;
            z7 = z6;
            if ((j5 & 4398046511104L) != 0) {
                if (kVar != null) {
                    observableInt2 = kVar.N;
                } else {
                    observableInt2 = null;
                }
                str10 = str9;
                R(8, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j5 & 4194304) != 0) {
                    if (kVar != null) {
                        observableField5 = kVar.x;
                    } else {
                        observableField5 = observableField;
                    }
                    qVar2 = qVar;
                    R(12, observableField5);
                    if (observableField5 != null) {
                        str11 = (String) observableField5.e();
                    }
                    if ((j5 & 26388279066624L) != 0) {
                        dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    } else {
                        dimension = 0.0f;
                    }
                    if ((j5 & 536870912) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.A;
                        } else {
                            observableField4 = observableField3;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str6 = (String) observableField4.e();
                        }
                        if (str6 != null) {
                            zIsEmpty = str6.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z8 = !zIsEmpty;
                    } else {
                        z8 = false;
                    }
                    str12 = str6;
                    if ((j5 & 8589934592L) != 0) {
                        z9 = z8;
                        if (kVar != null) {
                            observableBoolean4 = kVar.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        z10 = z;
                        R(15, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        z11 = z24;
                        if ((j5 & 70368744177664L) == 0) {
                            i9 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.O;
                            } else {
                                observableInt = null;
                            }
                            R(16, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        if ((j5 & 2101318) != 0) {
                            if (!z3) {
                                str10 = str11;
                            }
                            str13 = str10;
                        } else {
                            str13 = null;
                        }
                        if ((j5 & 2097166) != 0) {
                            if (z3) {
                                string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                            }
                            str14 = string2;
                        } else {
                            string = string;
                            str14 = null;
                        }
                        j6 = j5 & 2113670;
                        if (j6 != 0) {
                            if (!z4) {
                                z9 = false;
                            }
                            if (j6 != 0) {
                                if (z9) {
                                    j13 = 9007199254740992L;
                                } else {
                                    j13 = 4503599627370496L;
                                }
                                j5 |= j13;
                            }
                        } else {
                            z9 = false;
                        }
                        j7 = j5 & 2138118;
                        if (j7 != 0) {
                            if (!z4) {
                                z11 = false;
                            }
                            if (j7 != 0) {
                                if (z11) {
                                    j5 |= 562949953421312L;
                                } else {
                                    j5 |= 281474976710656L;
                                }
                            }
                        } else {
                            z11 = false;
                        }
                        if ((j5 & 2097414) != 0) {
                            f3 = 0.0f;
                        } else if (z3) {
                            f3 = dimension;
                        } else {
                            f3 = i8;
                        }
                        if ((j5 & 2097158) != 0) {
                            if (z3) {
                                dimension = f2;
                            }
                            f4 = dimension;
                        } else {
                            f4 = 0.0f;
                        }
                        if ((j5 & 2162694) != 0) {
                            if (z3) {
                                f6 = f2;
                            } else {
                                f6 = i9;
                            }
                        }
                        f5 = f6;
                        j8 = j5 & 2097302;
                        if (j8 != 0) {
                            if (!z4) {
                                z7 = false;
                            }
                            if (j8 != 0) {
                                if (z7) {
                                    j12 = 36028797018963968L;
                                } else {
                                    j12 = 18014398509481984L;
                                }
                                j5 |= j12;
                            }
                        } else {
                            z7 = false;
                        }
                        if ((j5 & 45035996273704960L) != 0) {
                            str15 = str14;
                            if (kVar != null) {
                                observableBoolean3 = kVar.A0;
                            } else {
                                observableBoolean3 = null;
                            }
                            str16 = str12;
                            R(7, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j5 & 562949953421312L) != 0) {
                                if (kVar != null) {
                                    observableBoolean2 = kVar.c2;
                                } else {
                                    observableBoolean2 = observableBoolean;
                                }
                                R(13, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z5 = observableBoolean2.b;
                                }
                                if ((j5 & 2105348) != 0) {
                                    if (z5) {
                                        j5 |= 586263035904L;
                                    } else {
                                        j5 |= 293131517952L;
                                    }
                                }
                            }
                            j9 = j5 & 2138118;
                            if (j9 != 0) {
                                if (!z11) {
                                    z5 = false;
                                }
                                z13 = z5;
                            } else {
                                z13 = false;
                            }
                            j10 = j5 & 2113670;
                            if (j10 != 0) {
                                if (z9) {
                                    z18 = z12;
                                } else {
                                    z18 = false;
                                }
                                z14 = z18;
                            } else {
                                z14 = false;
                            }
                            j11 = j5 & 2097302;
                            if (j11 != 0) {
                                if (z7) {
                                    z17 = z12;
                                } else {
                                    z17 = false;
                                }
                                z15 = z17;
                            } else {
                                z15 = false;
                            }
                            if ((j5 & 2105348) != 0) {
                                z16 = z15;
                                this.w.setTextColor(textColor2);
                                this.A.setTextColor(textColor);
                                this.C.setTextColor(textColor2);
                                this.D.setTextColor(textColor2);
                                this.F.setTextColor(textColor2);
                                if (androidx.databinding.z.p >= 16) {
                                    this.G.setBackground(new ColorDrawable(i3));
                                }
                            } else {
                                z16 = z15;
                            }
                            if ((j5 & 2097414) != 0) {
                                kotlin.jvm.internal.m.j0(this.w, f3);
                            }
                            if ((j5 & 2101318) != 0) {
                                com.bumptech.glide.d.y0(this.w, str13);
                            }
                            if ((j5 & 2101252) != 0) {
                                com.facebook.appevents.c.z0(this.w, z2);
                            }
                            if ((j5 & 2097158) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                                kotlin.jvm.internal.m.d(this.y, i2);
                                kotlin.jvm.internal.m.d(this.D, i6);
                            }
                            if ((j5 & 2162694) != 0) {
                                in.swiggy.android.network.interceptors.v.A(this.x, f5);
                            }
                            if ((j5 & 2621444) != 0) {
                                com.bumptech.glide.d.y0(this.y, str);
                            }
                            if ((j5 & 2359300) != 0) {
                                kotlin.jvm.internal.m.d(this.z, i5);
                            }
                            if ((j5 & j3) != 0) {
                                kotlin.jvm.internal.m.X(this.z, i4);
                            }
                            if ((j5 & j4) != 0) {
                                com.bumptech.glide.d.y0(this.A, str16);
                            }
                            if (j10 != 0) {
                                com.facebook.appevents.c.z0(this.A, z14);
                            }
                            if ((j5 & 2101300) != 0) {
                                this.I.setContentDescription(string);
                            }
                            if ((j5 & 2097668) != 0) {
                                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                            }
                            if ((j5 & 2097156) != 0) {
                                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                            }
                            if ((j5 & 2097152) != 0) {
                                MaterialCardView materialCardView17 = this.I;
                                com.facebook.appevents.c.W(materialCardView17, materialCardView17.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                            }
                            if (j9 != 0) {
                                com.facebook.appevents.c.z0(this.J, z13);
                            }
                            if ((j5 & 2098180) != 0) {
                                kotlin.jvm.internal.m.e(this.B, bool);
                            }
                            if ((j5 & 3147780) != 0) {
                                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                            }
                            if ((j5 & 2097166) != 0) {
                                com.bumptech.glide.d.y0(this.C, str15);
                            }
                            if ((j5 & 2097188) != 0) {
                                com.bumptech.glide.d.y0(this.D, str5);
                            }
                            if ((j5 & 2097157) != 0) {
                                com.bumptech.glide.d.y0(this.E, str4);
                            }
                            if ((j5 & 2097172) != 0) {
                                com.bumptech.glide.d.y0(this.F, str8);
                            }
                            if (j11 != 0) {
                                boolean z2111 = z16;
                                com.facebook.appevents.c.z0(this.F, z2111);
                                com.facebook.appevents.c.z0(this.G, z2111);
                            }
                        }
                        str15 = str14;
                        str16 = str12;
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView18 = this.I;
                            com.facebook.appevents.c.W(materialCardView18, materialCardView18.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z2112 = z16;
                            com.facebook.appevents.c.z0(this.F, z2112);
                            com.facebook.appevents.c.z0(this.G, z2112);
                        }
                    }
                    z9 = z8;
                    z10 = z;
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView19 = this.I;
                            com.facebook.appevents.c.W(materialCardView19, materialCardView19.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z2113 = z16;
                            com.facebook.appevents.c.z0(this.F, z2113);
                            com.facebook.appevents.c.z0(this.G, z2113);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView110 = this.I;
                        com.facebook.appevents.c.W(materialCardView110, materialCardView110.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z2114 = z16;
                        com.facebook.appevents.c.z0(this.F, z2114);
                        com.facebook.appevents.c.z0(this.G, z2114);
                    }
                }
                qVar2 = qVar;
                str11 = str2;
                if ((j5 & 26388279066624L) != 0) {
                    dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                } else {
                    dimension = 0.0f;
                }
                if ((j5 & 536870912) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.A;
                    } else {
                        observableField4 = observableField3;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    }
                    if (str6 != null) {
                        zIsEmpty = str6.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z8 = !zIsEmpty;
                } else {
                    z8 = false;
                }
                str12 = str6;
                if ((j5 & 8589934592L) != 0) {
                    z9 = z8;
                    if (kVar != null) {
                        observableBoolean4 = kVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    z10 = z;
                    R(15, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView111 = this.I;
                            com.facebook.appevents.c.W(materialCardView111, materialCardView111.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z2115 = z16;
                            com.facebook.appevents.c.z0(this.F, z2115);
                            com.facebook.appevents.c.z0(this.G, z2115);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView112 = this.I;
                        com.facebook.appevents.c.W(materialCardView112, materialCardView112.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z2116 = z16;
                        com.facebook.appevents.c.z0(this.F, z2116);
                        com.facebook.appevents.c.z0(this.G, z2116);
                    }
                }
                z9 = z8;
                z10 = z;
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView113 = this.I;
                        com.facebook.appevents.c.W(materialCardView113, materialCardView113.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z2117 = z16;
                        com.facebook.appevents.c.z0(this.F, z2117);
                        com.facebook.appevents.c.z0(this.G, z2117);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView114 = this.I;
                    com.facebook.appevents.c.W(materialCardView114, materialCardView114.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z2118 = z16;
                    com.facebook.appevents.c.z0(this.F, z2118);
                    com.facebook.appevents.c.z0(this.G, z2118);
                }
            }
            str10 = str9;
            if ((j5 & 4194304) != 0) {
                if (kVar != null) {
                    observableField5 = kVar.x;
                } else {
                    observableField5 = observableField;
                }
                qVar2 = qVar;
                R(12, observableField5);
                if (observableField5 != null) {
                    str11 = (String) observableField5.e();
                }
                if ((j5 & 26388279066624L) != 0) {
                    dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                } else {
                    dimension = 0.0f;
                }
                if ((j5 & 536870912) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.A;
                    } else {
                        observableField4 = observableField3;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    }
                    if (str6 != null) {
                        zIsEmpty = str6.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z8 = !zIsEmpty;
                } else {
                    z8 = false;
                }
                str12 = str6;
                if ((j5 & 8589934592L) != 0) {
                    z9 = z8;
                    if (kVar != null) {
                        observableBoolean4 = kVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    z10 = z;
                    R(15, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView115 = this.I;
                            com.facebook.appevents.c.W(materialCardView115, materialCardView115.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z2119 = z16;
                            com.facebook.appevents.c.z0(this.F, z2119);
                            com.facebook.appevents.c.z0(this.G, z2119);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView116 = this.I;
                        com.facebook.appevents.c.W(materialCardView116, materialCardView116.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z21110 = z16;
                        com.facebook.appevents.c.z0(this.F, z21110);
                        com.facebook.appevents.c.z0(this.G, z21110);
                    }
                }
                z9 = z8;
                z10 = z;
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView117 = this.I;
                        com.facebook.appevents.c.W(materialCardView117, materialCardView117.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z21111 = z16;
                        com.facebook.appevents.c.z0(this.F, z21111);
                        com.facebook.appevents.c.z0(this.G, z21111);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView118 = this.I;
                    com.facebook.appevents.c.W(materialCardView118, materialCardView118.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z21112 = z16;
                    com.facebook.appevents.c.z0(this.F, z21112);
                    com.facebook.appevents.c.z0(this.G, z21112);
                }
            }
            qVar2 = qVar;
            str11 = str2;
            if ((j5 & 26388279066624L) != 0) {
                dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else {
                dimension = 0.0f;
            }
            if ((j5 & 536870912) != 0) {
                if (kVar != null) {
                    observableField4 = kVar.A;
                } else {
                    observableField4 = observableField3;
                }
                R(14, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                }
                if (str6 != null) {
                    zIsEmpty = str6.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z8 = !zIsEmpty;
            } else {
                z8 = false;
            }
            str12 = str6;
            if ((j5 & 8589934592L) != 0) {
                z9 = z8;
                if (kVar != null) {
                    observableBoolean4 = kVar.J;
                } else {
                    observableBoolean4 = null;
                }
                z10 = z;
                R(15, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView119 = this.I;
                        com.facebook.appevents.c.W(materialCardView119, materialCardView119.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z21113 = z16;
                        com.facebook.appevents.c.z0(this.F, z21113);
                        com.facebook.appevents.c.z0(this.G, z21113);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView1110 = this.I;
                    com.facebook.appevents.c.W(materialCardView1110, materialCardView1110.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z21114 = z16;
                    com.facebook.appevents.c.z0(this.F, z21114);
                    com.facebook.appevents.c.z0(this.G, z21114);
                }
            }
            z9 = z8;
            z10 = z;
            z11 = z24;
            if ((j5 & 70368744177664L) == 0) {
                i9 = 0;
            } else {
                if (kVar != null) {
                    observableInt = kVar.O;
                } else {
                    observableInt = null;
                }
                R(16, observableInt);
                if (observableInt != null) {
                    i9 = observableInt.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j5 & 2101318) != 0) {
                if (!z3) {
                    str10 = str11;
                }
                str13 = str10;
            } else {
                str13 = null;
            }
            if ((j5 & 2097166) != 0) {
                if (z3) {
                    string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                }
                str14 = string2;
            } else {
                string = string;
                str14 = null;
            }
            j6 = j5 & 2113670;
            if (j6 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j6 != 0) {
                    if (z9) {
                        j13 = 9007199254740992L;
                    } else {
                        j13 = 4503599627370496L;
                    }
                    j5 |= j13;
                }
            } else {
                z9 = false;
            }
            j7 = j5 & 2138118;
            if (j7 != 0) {
                if (!z4) {
                    z11 = false;
                }
                if (j7 != 0) {
                    if (z11) {
                        j5 |= 562949953421312L;
                    } else {
                        j5 |= 281474976710656L;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j5 & 2097414) != 0) {
                f3 = 0.0f;
            } else if (z3) {
                f3 = dimension;
            } else {
                f3 = i8;
            }
            if ((j5 & 2097158) != 0) {
                if (z3) {
                    dimension = f2;
                }
                f4 = dimension;
            } else {
                f4 = 0.0f;
            }
            if ((j5 & 2162694) != 0) {
                if (z3) {
                    f6 = f2;
                } else {
                    f6 = i9;
                }
            }
            f5 = f6;
            j8 = j5 & 2097302;
            if (j8 != 0) {
                if (!z4) {
                    z7 = false;
                }
                if (j8 != 0) {
                    if (z7) {
                        j12 = 36028797018963968L;
                    } else {
                        j12 = 18014398509481984L;
                    }
                    j5 |= j12;
                }
            } else {
                z7 = false;
            }
            if ((j5 & 45035996273704960L) != 0) {
                str15 = str14;
                if (kVar != null) {
                    observableBoolean3 = kVar.A0;
                } else {
                    observableBoolean3 = null;
                }
                str16 = str12;
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView1111 = this.I;
                    com.facebook.appevents.c.W(materialCardView1111, materialCardView1111.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z21115 = z16;
                    com.facebook.appevents.c.z0(this.F, z21115);
                    com.facebook.appevents.c.z0(this.G, z21115);
                }
            }
            str15 = str14;
            str16 = str12;
            if ((j5 & 562949953421312L) != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.c2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(13, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                }
                if ((j5 & 2105348) != 0) {
                    if (z5) {
                        j5 |= 586263035904L;
                    } else {
                        j5 |= 293131517952L;
                    }
                }
            }
            j9 = j5 & 2138118;
            if (j9 != 0) {
                if (!z11) {
                    z5 = false;
                }
                z13 = z5;
            } else {
                z13 = false;
            }
            j10 = j5 & 2113670;
            if (j10 != 0) {
                if (z9) {
                    z18 = z12;
                } else {
                    z18 = false;
                }
                z14 = z18;
            } else {
                z14 = false;
            }
            j11 = j5 & 2097302;
            if (j11 != 0) {
                if (z7) {
                    z17 = z12;
                } else {
                    z17 = false;
                }
                z15 = z17;
            } else {
                z15 = false;
            }
            if ((j5 & 2105348) != 0) {
                z16 = z15;
                this.w.setTextColor(textColor2);
                this.A.setTextColor(textColor);
                this.C.setTextColor(textColor2);
                this.D.setTextColor(textColor2);
                this.F.setTextColor(textColor2);
                if (androidx.databinding.z.p >= 16) {
                    this.G.setBackground(new ColorDrawable(i3));
                }
            } else {
                z16 = z15;
            }
            if ((j5 & 2097414) != 0) {
                kotlin.jvm.internal.m.j0(this.w, f3);
            }
            if ((j5 & 2101318) != 0) {
                com.bumptech.glide.d.y0(this.w, str13);
            }
            if ((j5 & 2101252) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j5 & 2097158) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                kotlin.jvm.internal.m.d(this.y, i2);
                kotlin.jvm.internal.m.d(this.D, i6);
            }
            if ((j5 & 2162694) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, f5);
            }
            if ((j5 & 2621444) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j5 & 2359300) != 0) {
                kotlin.jvm.internal.m.d(this.z, i5);
            }
            if ((j5 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.z, i4);
            }
            if ((j5 & j4) != 0) {
                com.bumptech.glide.d.y0(this.A, str16);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.A, z14);
            }
            if ((j5 & 2101300) != 0) {
                this.I.setContentDescription(string);
            }
            if ((j5 & 2097668) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
            }
            if ((j5 & 2097156) != 0) {
                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
            }
            if ((j5 & 2097152) != 0) {
                MaterialCardView materialCardView1112 = this.I;
                com.facebook.appevents.c.W(materialCardView1112, materialCardView1112.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.J, z13);
            }
            if ((j5 & 2098180) != 0) {
                kotlin.jvm.internal.m.e(this.B, bool);
            }
            if ((j5 & 3147780) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
            }
            if ((j5 & 2097166) != 0) {
                com.bumptech.glide.d.y0(this.C, str15);
            }
            if ((j5 & 2097188) != 0) {
                com.bumptech.glide.d.y0(this.D, str5);
            }
            if ((j5 & 2097157) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if ((j5 & 2097172) != 0) {
                com.bumptech.glide.d.y0(this.F, str8);
            }
            if (j11 != 0) {
                boolean z21116 = z16;
                com.facebook.appevents.c.z0(this.F, z21116);
                com.facebook.appevents.c.z0(this.G, z21116);
            }
        }
        f2 = dimension2;
        if ((j5 & 2251799813685248L) != 0) {
            if (kVar != null) {
                observableField7 = kVar.z;
            } else {
                observableField7 = observableField2;
            }
            R(4, observableField7);
            if (observableField7 != null) {
                str7 = (String) observableField7.e();
            } else {
                str7 = str3;
            }
            if (str7 != null) {
                zIsEmpty2 = str7.isEmpty();
            } else {
                zIsEmpty2 = false;
            }
            z6 = !zIsEmpty2;
        } else {
            str7 = str3;
            z6 = false;
        }
        if ((j5 & 8388608) != 0) {
            z7 = z6;
            if (kVar != null) {
                observableField6 = kVar.E;
            } else {
                observableField6 = null;
            }
            str8 = str7;
            R(6, observableField6);
            if (observableField6 != null) {
            }
            if ((j5 & 4398046511104L) != 0) {
                if (kVar != null) {
                    observableInt2 = kVar.N;
                } else {
                    observableInt2 = null;
                }
                str10 = str9;
                R(8, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j5 & 4194304) != 0) {
                    if (kVar != null) {
                        observableField5 = kVar.x;
                    } else {
                        observableField5 = observableField;
                    }
                    qVar2 = qVar;
                    R(12, observableField5);
                    if (observableField5 != null) {
                        str11 = (String) observableField5.e();
                    }
                    if ((j5 & 26388279066624L) != 0) {
                        dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    } else {
                        dimension = 0.0f;
                    }
                    if ((j5 & 536870912) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.A;
                        } else {
                            observableField4 = observableField3;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str6 = (String) observableField4.e();
                        }
                        if (str6 != null) {
                            zIsEmpty = str6.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z8 = !zIsEmpty;
                    } else {
                        z8 = false;
                    }
                    str12 = str6;
                    if ((j5 & 8589934592L) != 0) {
                        z9 = z8;
                        if (kVar != null) {
                            observableBoolean4 = kVar.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        z10 = z;
                        R(15, observableBoolean4);
                        if (observableBoolean4 != null) {
                        }
                        z11 = z24;
                        if ((j5 & 70368744177664L) == 0) {
                            i9 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.O;
                            } else {
                                observableInt = null;
                            }
                            R(16, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        if ((j5 & 2101318) != 0) {
                            if (!z3) {
                                str10 = str11;
                            }
                            str13 = str10;
                        } else {
                            str13 = null;
                        }
                        if ((j5 & 2097166) != 0) {
                            if (z3) {
                                string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                            }
                            str14 = string2;
                        } else {
                            string = string;
                            str14 = null;
                        }
                        j6 = j5 & 2113670;
                        if (j6 != 0) {
                            if (!z4) {
                                z9 = false;
                            }
                            if (j6 != 0) {
                                if (z9) {
                                    j13 = 9007199254740992L;
                                } else {
                                    j13 = 4503599627370496L;
                                }
                                j5 |= j13;
                            }
                        } else {
                            z9 = false;
                        }
                        j7 = j5 & 2138118;
                        if (j7 != 0) {
                            if (!z4) {
                                z11 = false;
                            }
                            if (j7 != 0) {
                                if (z11) {
                                    j5 |= 562949953421312L;
                                } else {
                                    j5 |= 281474976710656L;
                                }
                            }
                        } else {
                            z11 = false;
                        }
                        if ((j5 & 2097414) != 0) {
                            f3 = 0.0f;
                        } else if (z3) {
                            f3 = dimension;
                        } else {
                            f3 = i8;
                        }
                        if ((j5 & 2097158) != 0) {
                            if (z3) {
                                dimension = f2;
                            }
                            f4 = dimension;
                        } else {
                            f4 = 0.0f;
                        }
                        if ((j5 & 2162694) != 0) {
                            if (z3) {
                                f6 = f2;
                            } else {
                                f6 = i9;
                            }
                        }
                        f5 = f6;
                        j8 = j5 & 2097302;
                        if (j8 != 0) {
                            if (!z4) {
                                z7 = false;
                            }
                            if (j8 != 0) {
                                if (z7) {
                                    j12 = 36028797018963968L;
                                } else {
                                    j12 = 18014398509481984L;
                                }
                                j5 |= j12;
                            }
                        } else {
                            z7 = false;
                        }
                        if ((j5 & 45035996273704960L) != 0) {
                            str15 = str14;
                            if (kVar != null) {
                                observableBoolean3 = kVar.A0;
                            } else {
                                observableBoolean3 = null;
                            }
                            str16 = str12;
                            R(7, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j5 & 562949953421312L) != 0) {
                                if (kVar != null) {
                                    observableBoolean2 = kVar.c2;
                                } else {
                                    observableBoolean2 = observableBoolean;
                                }
                                R(13, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z5 = observableBoolean2.b;
                                }
                                if ((j5 & 2105348) != 0) {
                                    if (z5) {
                                        j5 |= 586263035904L;
                                    } else {
                                        j5 |= 293131517952L;
                                    }
                                }
                            }
                            j9 = j5 & 2138118;
                            if (j9 != 0) {
                                if (!z11) {
                                    z5 = false;
                                }
                                z13 = z5;
                            } else {
                                z13 = false;
                            }
                            j10 = j5 & 2113670;
                            if (j10 != 0) {
                                if (z9) {
                                    z18 = z12;
                                } else {
                                    z18 = false;
                                }
                                z14 = z18;
                            } else {
                                z14 = false;
                            }
                            j11 = j5 & 2097302;
                            if (j11 != 0) {
                                if (z7) {
                                    z17 = z12;
                                } else {
                                    z17 = false;
                                }
                                z15 = z17;
                            } else {
                                z15 = false;
                            }
                            if ((j5 & 2105348) != 0) {
                                z16 = z15;
                                this.w.setTextColor(textColor2);
                                this.A.setTextColor(textColor);
                                this.C.setTextColor(textColor2);
                                this.D.setTextColor(textColor2);
                                this.F.setTextColor(textColor2);
                                if (androidx.databinding.z.p >= 16) {
                                    this.G.setBackground(new ColorDrawable(i3));
                                }
                            } else {
                                z16 = z15;
                            }
                            if ((j5 & 2097414) != 0) {
                                kotlin.jvm.internal.m.j0(this.w, f3);
                            }
                            if ((j5 & 2101318) != 0) {
                                com.bumptech.glide.d.y0(this.w, str13);
                            }
                            if ((j5 & 2101252) != 0) {
                                com.facebook.appevents.c.z0(this.w, z2);
                            }
                            if ((j5 & 2097158) != 0) {
                                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                                kotlin.jvm.internal.m.d(this.y, i2);
                                kotlin.jvm.internal.m.d(this.D, i6);
                            }
                            if ((j5 & 2162694) != 0) {
                                in.swiggy.android.network.interceptors.v.A(this.x, f5);
                            }
                            if ((j5 & 2621444) != 0) {
                                com.bumptech.glide.d.y0(this.y, str);
                            }
                            if ((j5 & 2359300) != 0) {
                                kotlin.jvm.internal.m.d(this.z, i5);
                            }
                            if ((j5 & j3) != 0) {
                                kotlin.jvm.internal.m.X(this.z, i4);
                            }
                            if ((j5 & j4) != 0) {
                                com.bumptech.glide.d.y0(this.A, str16);
                            }
                            if (j10 != 0) {
                                com.facebook.appevents.c.z0(this.A, z14);
                            }
                            if ((j5 & 2101300) != 0) {
                                this.I.setContentDescription(string);
                            }
                            if ((j5 & 2097668) != 0) {
                                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                            }
                            if ((j5 & 2097156) != 0) {
                                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                            }
                            if ((j5 & 2097152) != 0) {
                                MaterialCardView materialCardView1113 = this.I;
                                com.facebook.appevents.c.W(materialCardView1113, materialCardView1113.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                            }
                            if (j9 != 0) {
                                com.facebook.appevents.c.z0(this.J, z13);
                            }
                            if ((j5 & 2098180) != 0) {
                                kotlin.jvm.internal.m.e(this.B, bool);
                            }
                            if ((j5 & 3147780) != 0) {
                                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                            }
                            if ((j5 & 2097166) != 0) {
                                com.bumptech.glide.d.y0(this.C, str15);
                            }
                            if ((j5 & 2097188) != 0) {
                                com.bumptech.glide.d.y0(this.D, str5);
                            }
                            if ((j5 & 2097157) != 0) {
                                com.bumptech.glide.d.y0(this.E, str4);
                            }
                            if ((j5 & 2097172) != 0) {
                                com.bumptech.glide.d.y0(this.F, str8);
                            }
                            if (j11 != 0) {
                                boolean z21117 = z16;
                                com.facebook.appevents.c.z0(this.F, z21117);
                                com.facebook.appevents.c.z0(this.G, z21117);
                            }
                        }
                        str15 = str14;
                        str16 = str12;
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView1114 = this.I;
                            com.facebook.appevents.c.W(materialCardView1114, materialCardView1114.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z21118 = z16;
                            com.facebook.appevents.c.z0(this.F, z21118);
                            com.facebook.appevents.c.z0(this.G, z21118);
                        }
                    }
                    z9 = z8;
                    z10 = z;
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView1115 = this.I;
                            com.facebook.appevents.c.W(materialCardView1115, materialCardView1115.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z21119 = z16;
                            com.facebook.appevents.c.z0(this.F, z21119);
                            com.facebook.appevents.c.z0(this.G, z21119);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView1116 = this.I;
                        com.facebook.appevents.c.W(materialCardView1116, materialCardView1116.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z211110 = z16;
                        com.facebook.appevents.c.z0(this.F, z211110);
                        com.facebook.appevents.c.z0(this.G, z211110);
                    }
                }
                qVar2 = qVar;
                str11 = str2;
                if ((j5 & 26388279066624L) != 0) {
                    dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                } else {
                    dimension = 0.0f;
                }
                if ((j5 & 536870912) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.A;
                    } else {
                        observableField4 = observableField3;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    }
                    if (str6 != null) {
                        zIsEmpty = str6.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z8 = !zIsEmpty;
                } else {
                    z8 = false;
                }
                str12 = str6;
                if ((j5 & 8589934592L) != 0) {
                    z9 = z8;
                    if (kVar != null) {
                        observableBoolean4 = kVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    z10 = z;
                    R(15, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView1117 = this.I;
                            com.facebook.appevents.c.W(materialCardView1117, materialCardView1117.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z211111 = z16;
                            com.facebook.appevents.c.z0(this.F, z211111);
                            com.facebook.appevents.c.z0(this.G, z211111);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView1118 = this.I;
                        com.facebook.appevents.c.W(materialCardView1118, materialCardView1118.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z211112 = z16;
                        com.facebook.appevents.c.z0(this.F, z211112);
                        com.facebook.appevents.c.z0(this.G, z211112);
                    }
                }
                z9 = z8;
                z10 = z;
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView1119 = this.I;
                        com.facebook.appevents.c.W(materialCardView1119, materialCardView1119.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z211113 = z16;
                        com.facebook.appevents.c.z0(this.F, z211113);
                        com.facebook.appevents.c.z0(this.G, z211113);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView11110 = this.I;
                    com.facebook.appevents.c.W(materialCardView11110, materialCardView11110.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z211114 = z16;
                    com.facebook.appevents.c.z0(this.F, z211114);
                    com.facebook.appevents.c.z0(this.G, z211114);
                }
            }
            str10 = str9;
            if ((j5 & 4194304) != 0) {
                if (kVar != null) {
                    observableField5 = kVar.x;
                } else {
                    observableField5 = observableField;
                }
                qVar2 = qVar;
                R(12, observableField5);
                if (observableField5 != null) {
                    str11 = (String) observableField5.e();
                }
                if ((j5 & 26388279066624L) != 0) {
                    dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                } else {
                    dimension = 0.0f;
                }
                if ((j5 & 536870912) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.A;
                    } else {
                        observableField4 = observableField3;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    }
                    if (str6 != null) {
                        zIsEmpty = str6.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z8 = !zIsEmpty;
                } else {
                    z8 = false;
                }
                str12 = str6;
                if ((j5 & 8589934592L) != 0) {
                    z9 = z8;
                    if (kVar != null) {
                        observableBoolean4 = kVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    z10 = z;
                    R(15, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView11111 = this.I;
                            com.facebook.appevents.c.W(materialCardView11111, materialCardView11111.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z211115 = z16;
                            com.facebook.appevents.c.z0(this.F, z211115);
                            com.facebook.appevents.c.z0(this.G, z211115);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView11112 = this.I;
                        com.facebook.appevents.c.W(materialCardView11112, materialCardView11112.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z211116 = z16;
                        com.facebook.appevents.c.z0(this.F, z211116);
                        com.facebook.appevents.c.z0(this.G, z211116);
                    }
                }
                z9 = z8;
                z10 = z;
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView11113 = this.I;
                        com.facebook.appevents.c.W(materialCardView11113, materialCardView11113.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z211117 = z16;
                        com.facebook.appevents.c.z0(this.F, z211117);
                        com.facebook.appevents.c.z0(this.G, z211117);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView11114 = this.I;
                    com.facebook.appevents.c.W(materialCardView11114, materialCardView11114.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z211118 = z16;
                    com.facebook.appevents.c.z0(this.F, z211118);
                    com.facebook.appevents.c.z0(this.G, z211118);
                }
            }
            qVar2 = qVar;
            str11 = str2;
            if ((j5 & 26388279066624L) != 0) {
                dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else {
                dimension = 0.0f;
            }
            if ((j5 & 536870912) != 0) {
                if (kVar != null) {
                    observableField4 = kVar.A;
                } else {
                    observableField4 = observableField3;
                }
                R(14, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                }
                if (str6 != null) {
                    zIsEmpty = str6.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z8 = !zIsEmpty;
            } else {
                z8 = false;
            }
            str12 = str6;
            if ((j5 & 8589934592L) != 0) {
                z9 = z8;
                if (kVar != null) {
                    observableBoolean4 = kVar.J;
                } else {
                    observableBoolean4 = null;
                }
                z10 = z;
                R(15, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView11115 = this.I;
                        com.facebook.appevents.c.W(materialCardView11115, materialCardView11115.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z211119 = z16;
                        com.facebook.appevents.c.z0(this.F, z211119);
                        com.facebook.appevents.c.z0(this.G, z211119);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView11116 = this.I;
                    com.facebook.appevents.c.W(materialCardView11116, materialCardView11116.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z2111110 = z16;
                    com.facebook.appevents.c.z0(this.F, z2111110);
                    com.facebook.appevents.c.z0(this.G, z2111110);
                }
            }
            z9 = z8;
            z10 = z;
            z11 = z24;
            if ((j5 & 70368744177664L) == 0) {
                i9 = 0;
            } else {
                if (kVar != null) {
                    observableInt = kVar.O;
                } else {
                    observableInt = null;
                }
                R(16, observableInt);
                if (observableInt != null) {
                    i9 = observableInt.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j5 & 2101318) != 0) {
                if (!z3) {
                    str10 = str11;
                }
                str13 = str10;
            } else {
                str13 = null;
            }
            if ((j5 & 2097166) != 0) {
                if (z3) {
                    string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                }
                str14 = string2;
            } else {
                string = string;
                str14 = null;
            }
            j6 = j5 & 2113670;
            if (j6 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j6 != 0) {
                    if (z9) {
                        j13 = 9007199254740992L;
                    } else {
                        j13 = 4503599627370496L;
                    }
                    j5 |= j13;
                }
            } else {
                z9 = false;
            }
            j7 = j5 & 2138118;
            if (j7 != 0) {
                if (!z4) {
                    z11 = false;
                }
                if (j7 != 0) {
                    if (z11) {
                        j5 |= 562949953421312L;
                    } else {
                        j5 |= 281474976710656L;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j5 & 2097414) != 0) {
                f3 = 0.0f;
            } else if (z3) {
                f3 = dimension;
            } else {
                f3 = i8;
            }
            if ((j5 & 2097158) != 0) {
                if (z3) {
                    dimension = f2;
                }
                f4 = dimension;
            } else {
                f4 = 0.0f;
            }
            if ((j5 & 2162694) != 0) {
                if (z3) {
                    f6 = f2;
                } else {
                    f6 = i9;
                }
            }
            f5 = f6;
            j8 = j5 & 2097302;
            if (j8 != 0) {
                if (!z4) {
                    z7 = false;
                }
                if (j8 != 0) {
                    if (z7) {
                        j12 = 36028797018963968L;
                    } else {
                        j12 = 18014398509481984L;
                    }
                    j5 |= j12;
                }
            } else {
                z7 = false;
            }
            if ((j5 & 45035996273704960L) != 0) {
                str15 = str14;
                if (kVar != null) {
                    observableBoolean3 = kVar.A0;
                } else {
                    observableBoolean3 = null;
                }
                str16 = str12;
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView11117 = this.I;
                    com.facebook.appevents.c.W(materialCardView11117, materialCardView11117.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z2111111 = z16;
                    com.facebook.appevents.c.z0(this.F, z2111111);
                    com.facebook.appevents.c.z0(this.G, z2111111);
                }
            }
            str15 = str14;
            str16 = str12;
            if ((j5 & 562949953421312L) != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.c2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(13, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                }
                if ((j5 & 2105348) != 0) {
                    if (z5) {
                        j5 |= 586263035904L;
                    } else {
                        j5 |= 293131517952L;
                    }
                }
            }
            j9 = j5 & 2138118;
            if (j9 != 0) {
                if (!z11) {
                    z5 = false;
                }
                z13 = z5;
            } else {
                z13 = false;
            }
            j10 = j5 & 2113670;
            if (j10 != 0) {
                if (z9) {
                    z18 = z12;
                } else {
                    z18 = false;
                }
                z14 = z18;
            } else {
                z14 = false;
            }
            j11 = j5 & 2097302;
            if (j11 != 0) {
                if (z7) {
                    z17 = z12;
                } else {
                    z17 = false;
                }
                z15 = z17;
            } else {
                z15 = false;
            }
            if ((j5 & 2105348) != 0) {
                z16 = z15;
                this.w.setTextColor(textColor2);
                this.A.setTextColor(textColor);
                this.C.setTextColor(textColor2);
                this.D.setTextColor(textColor2);
                this.F.setTextColor(textColor2);
                if (androidx.databinding.z.p >= 16) {
                    this.G.setBackground(new ColorDrawable(i3));
                }
            } else {
                z16 = z15;
            }
            if ((j5 & 2097414) != 0) {
                kotlin.jvm.internal.m.j0(this.w, f3);
            }
            if ((j5 & 2101318) != 0) {
                com.bumptech.glide.d.y0(this.w, str13);
            }
            if ((j5 & 2101252) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j5 & 2097158) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                kotlin.jvm.internal.m.d(this.y, i2);
                kotlin.jvm.internal.m.d(this.D, i6);
            }
            if ((j5 & 2162694) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, f5);
            }
            if ((j5 & 2621444) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j5 & 2359300) != 0) {
                kotlin.jvm.internal.m.d(this.z, i5);
            }
            if ((j5 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.z, i4);
            }
            if ((j5 & j4) != 0) {
                com.bumptech.glide.d.y0(this.A, str16);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.A, z14);
            }
            if ((j5 & 2101300) != 0) {
                this.I.setContentDescription(string);
            }
            if ((j5 & 2097668) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
            }
            if ((j5 & 2097156) != 0) {
                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
            }
            if ((j5 & 2097152) != 0) {
                MaterialCardView materialCardView11118 = this.I;
                com.facebook.appevents.c.W(materialCardView11118, materialCardView11118.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.J, z13);
            }
            if ((j5 & 2098180) != 0) {
                kotlin.jvm.internal.m.e(this.B, bool);
            }
            if ((j5 & 3147780) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
            }
            if ((j5 & 2097166) != 0) {
                com.bumptech.glide.d.y0(this.C, str15);
            }
            if ((j5 & 2097188) != 0) {
                com.bumptech.glide.d.y0(this.D, str5);
            }
            if ((j5 & 2097157) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if ((j5 & 2097172) != 0) {
                com.bumptech.glide.d.y0(this.F, str8);
            }
            if (j11 != 0) {
                boolean z2111112 = z16;
                com.facebook.appevents.c.z0(this.F, z2111112);
                com.facebook.appevents.c.z0(this.G, z2111112);
            }
        }
        str8 = str7;
        z7 = z6;
        if ((j5 & 4398046511104L) != 0) {
            if (kVar != null) {
                observableInt2 = kVar.N;
            } else {
                observableInt2 = null;
            }
            str10 = str9;
            R(8, observableInt2);
            if (observableInt2 != null) {
            }
            if ((j5 & 4194304) != 0) {
                if (kVar != null) {
                    observableField5 = kVar.x;
                } else {
                    observableField5 = observableField;
                }
                qVar2 = qVar;
                R(12, observableField5);
                if (observableField5 != null) {
                    str11 = (String) observableField5.e();
                }
                if ((j5 & 26388279066624L) != 0) {
                    dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                } else {
                    dimension = 0.0f;
                }
                if ((j5 & 536870912) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.A;
                    } else {
                        observableField4 = observableField3;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    }
                    if (str6 != null) {
                        zIsEmpty = str6.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z8 = !zIsEmpty;
                } else {
                    z8 = false;
                }
                str12 = str6;
                if ((j5 & 8589934592L) != 0) {
                    z9 = z8;
                    if (kVar != null) {
                        observableBoolean4 = kVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    z10 = z;
                    R(15, observableBoolean4);
                    if (observableBoolean4 != null) {
                    }
                    z11 = z24;
                    if ((j5 & 70368744177664L) == 0) {
                        i9 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.O;
                        } else {
                            observableInt = null;
                        }
                        R(16, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j5 & 2101318) != 0) {
                        if (!z3) {
                            str10 = str11;
                        }
                        str13 = str10;
                    } else {
                        str13 = null;
                    }
                    if ((j5 & 2097166) != 0) {
                        if (z3) {
                            string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                        }
                        str14 = string2;
                    } else {
                        string = string;
                        str14 = null;
                    }
                    j6 = j5 & 2113670;
                    if (j6 != 0) {
                        if (!z4) {
                            z9 = false;
                        }
                        if (j6 != 0) {
                            if (z9) {
                                j13 = 9007199254740992L;
                            } else {
                                j13 = 4503599627370496L;
                            }
                            j5 |= j13;
                        }
                    } else {
                        z9 = false;
                    }
                    j7 = j5 & 2138118;
                    if (j7 != 0) {
                        if (!z4) {
                            z11 = false;
                        }
                        if (j7 != 0) {
                            if (z11) {
                                j5 |= 562949953421312L;
                            } else {
                                j5 |= 281474976710656L;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if ((j5 & 2097414) != 0) {
                        f3 = 0.0f;
                    } else if (z3) {
                        f3 = dimension;
                    } else {
                        f3 = i8;
                    }
                    if ((j5 & 2097158) != 0) {
                        if (z3) {
                            dimension = f2;
                        }
                        f4 = dimension;
                    } else {
                        f4 = 0.0f;
                    }
                    if ((j5 & 2162694) != 0) {
                        if (z3) {
                            f6 = f2;
                        } else {
                            f6 = i9;
                        }
                    }
                    f5 = f6;
                    j8 = j5 & 2097302;
                    if (j8 != 0) {
                        if (!z4) {
                            z7 = false;
                        }
                        if (j8 != 0) {
                            if (z7) {
                                j12 = 36028797018963968L;
                            } else {
                                j12 = 18014398509481984L;
                            }
                            j5 |= j12;
                        }
                    } else {
                        z7 = false;
                    }
                    if ((j5 & 45035996273704960L) != 0) {
                        str15 = str14;
                        if (kVar != null) {
                            observableBoolean3 = kVar.A0;
                        } else {
                            observableBoolean3 = null;
                        }
                        str16 = str12;
                        R(7, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j5 & 562949953421312L) != 0) {
                            if (kVar != null) {
                                observableBoolean2 = kVar.c2;
                            } else {
                                observableBoolean2 = observableBoolean;
                            }
                            R(13, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z5 = observableBoolean2.b;
                            }
                            if ((j5 & 2105348) != 0) {
                                if (z5) {
                                    j5 |= 586263035904L;
                                } else {
                                    j5 |= 293131517952L;
                                }
                            }
                        }
                        j9 = j5 & 2138118;
                        if (j9 != 0) {
                            if (!z11) {
                                z5 = false;
                            }
                            z13 = z5;
                        } else {
                            z13 = false;
                        }
                        j10 = j5 & 2113670;
                        if (j10 != 0) {
                            if (z9) {
                                z18 = z12;
                            } else {
                                z18 = false;
                            }
                            z14 = z18;
                        } else {
                            z14 = false;
                        }
                        j11 = j5 & 2097302;
                        if (j11 != 0) {
                            if (z7) {
                                z17 = z12;
                            } else {
                                z17 = false;
                            }
                            z15 = z17;
                        } else {
                            z15 = false;
                        }
                        if ((j5 & 2105348) != 0) {
                            z16 = z15;
                            this.w.setTextColor(textColor2);
                            this.A.setTextColor(textColor);
                            this.C.setTextColor(textColor2);
                            this.D.setTextColor(textColor2);
                            this.F.setTextColor(textColor2);
                            if (androidx.databinding.z.p >= 16) {
                                this.G.setBackground(new ColorDrawable(i3));
                            }
                        } else {
                            z16 = z15;
                        }
                        if ((j5 & 2097414) != 0) {
                            kotlin.jvm.internal.m.j0(this.w, f3);
                        }
                        if ((j5 & 2101318) != 0) {
                            com.bumptech.glide.d.y0(this.w, str13);
                        }
                        if ((j5 & 2101252) != 0) {
                            com.facebook.appevents.c.z0(this.w, z2);
                        }
                        if ((j5 & 2097158) != 0) {
                            in.swiggy.android.network.interceptors.v.F(this.x, f4);
                            kotlin.jvm.internal.m.d(this.y, i2);
                            kotlin.jvm.internal.m.d(this.D, i6);
                        }
                        if ((j5 & 2162694) != 0) {
                            in.swiggy.android.network.interceptors.v.A(this.x, f5);
                        }
                        if ((j5 & 2621444) != 0) {
                            com.bumptech.glide.d.y0(this.y, str);
                        }
                        if ((j5 & 2359300) != 0) {
                            kotlin.jvm.internal.m.d(this.z, i5);
                        }
                        if ((j5 & j3) != 0) {
                            kotlin.jvm.internal.m.X(this.z, i4);
                        }
                        if ((j5 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str16);
                        }
                        if (j10 != 0) {
                            com.facebook.appevents.c.z0(this.A, z14);
                        }
                        if ((j5 & 2101300) != 0) {
                            this.I.setContentDescription(string);
                        }
                        if ((j5 & 2097668) != 0) {
                            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                        }
                        if ((j5 & 2097156) != 0) {
                            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                        }
                        if ((j5 & 2097152) != 0) {
                            MaterialCardView materialCardView11119 = this.I;
                            com.facebook.appevents.c.W(materialCardView11119, materialCardView11119.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                        }
                        if (j9 != 0) {
                            com.facebook.appevents.c.z0(this.J, z13);
                        }
                        if ((j5 & 2098180) != 0) {
                            kotlin.jvm.internal.m.e(this.B, bool);
                        }
                        if ((j5 & 3147780) != 0) {
                            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                        }
                        if ((j5 & 2097166) != 0) {
                            com.bumptech.glide.d.y0(this.C, str15);
                        }
                        if ((j5 & 2097188) != 0) {
                            com.bumptech.glide.d.y0(this.D, str5);
                        }
                        if ((j5 & 2097157) != 0) {
                            com.bumptech.glide.d.y0(this.E, str4);
                        }
                        if ((j5 & 2097172) != 0) {
                            com.bumptech.glide.d.y0(this.F, str8);
                        }
                        if (j11 != 0) {
                            boolean z2111113 = z16;
                            com.facebook.appevents.c.z0(this.F, z2111113);
                            com.facebook.appevents.c.z0(this.G, z2111113);
                        }
                    }
                    str15 = str14;
                    str16 = str12;
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView111110 = this.I;
                        com.facebook.appevents.c.W(materialCardView111110, materialCardView111110.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z2111114 = z16;
                        com.facebook.appevents.c.z0(this.F, z2111114);
                        com.facebook.appevents.c.z0(this.G, z2111114);
                    }
                }
                z9 = z8;
                z10 = z;
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView111111 = this.I;
                        com.facebook.appevents.c.W(materialCardView111111, materialCardView111111.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z2111115 = z16;
                        com.facebook.appevents.c.z0(this.F, z2111115);
                        com.facebook.appevents.c.z0(this.G, z2111115);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView111112 = this.I;
                    com.facebook.appevents.c.W(materialCardView111112, materialCardView111112.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z2111116 = z16;
                    com.facebook.appevents.c.z0(this.F, z2111116);
                    com.facebook.appevents.c.z0(this.G, z2111116);
                }
            }
            qVar2 = qVar;
            str11 = str2;
            if ((j5 & 26388279066624L) != 0) {
                dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else {
                dimension = 0.0f;
            }
            if ((j5 & 536870912) != 0) {
                if (kVar != null) {
                    observableField4 = kVar.A;
                } else {
                    observableField4 = observableField3;
                }
                R(14, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                }
                if (str6 != null) {
                    zIsEmpty = str6.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z8 = !zIsEmpty;
            } else {
                z8 = false;
            }
            str12 = str6;
            if ((j5 & 8589934592L) != 0) {
                z9 = z8;
                if (kVar != null) {
                    observableBoolean4 = kVar.J;
                } else {
                    observableBoolean4 = null;
                }
                z10 = z;
                R(15, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView111113 = this.I;
                        com.facebook.appevents.c.W(materialCardView111113, materialCardView111113.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z2111117 = z16;
                        com.facebook.appevents.c.z0(this.F, z2111117);
                        com.facebook.appevents.c.z0(this.G, z2111117);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView111114 = this.I;
                    com.facebook.appevents.c.W(materialCardView111114, materialCardView111114.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z2111118 = z16;
                    com.facebook.appevents.c.z0(this.F, z2111118);
                    com.facebook.appevents.c.z0(this.G, z2111118);
                }
            }
            z9 = z8;
            z10 = z;
            z11 = z24;
            if ((j5 & 70368744177664L) == 0) {
                i9 = 0;
            } else {
                if (kVar != null) {
                    observableInt = kVar.O;
                } else {
                    observableInt = null;
                }
                R(16, observableInt);
                if (observableInt != null) {
                    i9 = observableInt.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j5 & 2101318) != 0) {
                if (!z3) {
                    str10 = str11;
                }
                str13 = str10;
            } else {
                str13 = null;
            }
            if ((j5 & 2097166) != 0) {
                if (z3) {
                    string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                }
                str14 = string2;
            } else {
                string = string;
                str14 = null;
            }
            j6 = j5 & 2113670;
            if (j6 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j6 != 0) {
                    if (z9) {
                        j13 = 9007199254740992L;
                    } else {
                        j13 = 4503599627370496L;
                    }
                    j5 |= j13;
                }
            } else {
                z9 = false;
            }
            j7 = j5 & 2138118;
            if (j7 != 0) {
                if (!z4) {
                    z11 = false;
                }
                if (j7 != 0) {
                    if (z11) {
                        j5 |= 562949953421312L;
                    } else {
                        j5 |= 281474976710656L;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j5 & 2097414) != 0) {
                f3 = 0.0f;
            } else if (z3) {
                f3 = dimension;
            } else {
                f3 = i8;
            }
            if ((j5 & 2097158) != 0) {
                if (z3) {
                    dimension = f2;
                }
                f4 = dimension;
            } else {
                f4 = 0.0f;
            }
            if ((j5 & 2162694) != 0) {
                if (z3) {
                    f6 = f2;
                } else {
                    f6 = i9;
                }
            }
            f5 = f6;
            j8 = j5 & 2097302;
            if (j8 != 0) {
                if (!z4) {
                    z7 = false;
                }
                if (j8 != 0) {
                    if (z7) {
                        j12 = 36028797018963968L;
                    } else {
                        j12 = 18014398509481984L;
                    }
                    j5 |= j12;
                }
            } else {
                z7 = false;
            }
            if ((j5 & 45035996273704960L) != 0) {
                str15 = str14;
                if (kVar != null) {
                    observableBoolean3 = kVar.A0;
                } else {
                    observableBoolean3 = null;
                }
                str16 = str12;
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView111115 = this.I;
                    com.facebook.appevents.c.W(materialCardView111115, materialCardView111115.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z2111119 = z16;
                    com.facebook.appevents.c.z0(this.F, z2111119);
                    com.facebook.appevents.c.z0(this.G, z2111119);
                }
            }
            str15 = str14;
            str16 = str12;
            if ((j5 & 562949953421312L) != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.c2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(13, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                }
                if ((j5 & 2105348) != 0) {
                    if (z5) {
                        j5 |= 586263035904L;
                    } else {
                        j5 |= 293131517952L;
                    }
                }
            }
            j9 = j5 & 2138118;
            if (j9 != 0) {
                if (!z11) {
                    z5 = false;
                }
                z13 = z5;
            } else {
                z13 = false;
            }
            j10 = j5 & 2113670;
            if (j10 != 0) {
                if (z9) {
                    z18 = z12;
                } else {
                    z18 = false;
                }
                z14 = z18;
            } else {
                z14 = false;
            }
            j11 = j5 & 2097302;
            if (j11 != 0) {
                if (z7) {
                    z17 = z12;
                } else {
                    z17 = false;
                }
                z15 = z17;
            } else {
                z15 = false;
            }
            if ((j5 & 2105348) != 0) {
                z16 = z15;
                this.w.setTextColor(textColor2);
                this.A.setTextColor(textColor);
                this.C.setTextColor(textColor2);
                this.D.setTextColor(textColor2);
                this.F.setTextColor(textColor2);
                if (androidx.databinding.z.p >= 16) {
                    this.G.setBackground(new ColorDrawable(i3));
                }
            } else {
                z16 = z15;
            }
            if ((j5 & 2097414) != 0) {
                kotlin.jvm.internal.m.j0(this.w, f3);
            }
            if ((j5 & 2101318) != 0) {
                com.bumptech.glide.d.y0(this.w, str13);
            }
            if ((j5 & 2101252) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j5 & 2097158) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                kotlin.jvm.internal.m.d(this.y, i2);
                kotlin.jvm.internal.m.d(this.D, i6);
            }
            if ((j5 & 2162694) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, f5);
            }
            if ((j5 & 2621444) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j5 & 2359300) != 0) {
                kotlin.jvm.internal.m.d(this.z, i5);
            }
            if ((j5 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.z, i4);
            }
            if ((j5 & j4) != 0) {
                com.bumptech.glide.d.y0(this.A, str16);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.A, z14);
            }
            if ((j5 & 2101300) != 0) {
                this.I.setContentDescription(string);
            }
            if ((j5 & 2097668) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
            }
            if ((j5 & 2097156) != 0) {
                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
            }
            if ((j5 & 2097152) != 0) {
                MaterialCardView materialCardView111116 = this.I;
                com.facebook.appevents.c.W(materialCardView111116, materialCardView111116.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.J, z13);
            }
            if ((j5 & 2098180) != 0) {
                kotlin.jvm.internal.m.e(this.B, bool);
            }
            if ((j5 & 3147780) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
            }
            if ((j5 & 2097166) != 0) {
                com.bumptech.glide.d.y0(this.C, str15);
            }
            if ((j5 & 2097188) != 0) {
                com.bumptech.glide.d.y0(this.D, str5);
            }
            if ((j5 & 2097157) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if ((j5 & 2097172) != 0) {
                com.bumptech.glide.d.y0(this.F, str8);
            }
            if (j11 != 0) {
                boolean z21111110 = z16;
                com.facebook.appevents.c.z0(this.F, z21111110);
                com.facebook.appevents.c.z0(this.G, z21111110);
            }
        }
        str10 = str9;
        if ((j5 & 4194304) != 0) {
            if (kVar != null) {
                observableField5 = kVar.x;
            } else {
                observableField5 = observableField;
            }
            qVar2 = qVar;
            R(12, observableField5);
            if (observableField5 != null) {
                str11 = (String) observableField5.e();
            }
            if ((j5 & 26388279066624L) != 0) {
                dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else {
                dimension = 0.0f;
            }
            if ((j5 & 536870912) != 0) {
                if (kVar != null) {
                    observableField4 = kVar.A;
                } else {
                    observableField4 = observableField3;
                }
                R(14, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                }
                if (str6 != null) {
                    zIsEmpty = str6.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z8 = !zIsEmpty;
            } else {
                z8 = false;
            }
            str12 = str6;
            if ((j5 & 8589934592L) != 0) {
                z9 = z8;
                if (kVar != null) {
                    observableBoolean4 = kVar.J;
                } else {
                    observableBoolean4 = null;
                }
                z10 = z;
                R(15, observableBoolean4);
                if (observableBoolean4 != null) {
                }
                z11 = z24;
                if ((j5 & 70368744177664L) == 0) {
                    i9 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.O;
                    } else {
                        observableInt = null;
                    }
                    R(16, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                if ((j5 & 2101318) != 0) {
                    if (!z3) {
                        str10 = str11;
                    }
                    str13 = str10;
                } else {
                    str13 = null;
                }
                if ((j5 & 2097166) != 0) {
                    if (z3) {
                        string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                    }
                    str14 = string2;
                } else {
                    string = string;
                    str14 = null;
                }
                j6 = j5 & 2113670;
                if (j6 != 0) {
                    if (!z4) {
                        z9 = false;
                    }
                    if (j6 != 0) {
                        if (z9) {
                            j13 = 9007199254740992L;
                        } else {
                            j13 = 4503599627370496L;
                        }
                        j5 |= j13;
                    }
                } else {
                    z9 = false;
                }
                j7 = j5 & 2138118;
                if (j7 != 0) {
                    if (!z4) {
                        z11 = false;
                    }
                    if (j7 != 0) {
                        if (z11) {
                            j5 |= 562949953421312L;
                        } else {
                            j5 |= 281474976710656L;
                        }
                    }
                } else {
                    z11 = false;
                }
                if ((j5 & 2097414) != 0) {
                    f3 = 0.0f;
                } else if (z3) {
                    f3 = dimension;
                } else {
                    f3 = i8;
                }
                if ((j5 & 2097158) != 0) {
                    if (z3) {
                        dimension = f2;
                    }
                    f4 = dimension;
                } else {
                    f4 = 0.0f;
                }
                if ((j5 & 2162694) != 0) {
                    if (z3) {
                        f6 = f2;
                    } else {
                        f6 = i9;
                    }
                }
                f5 = f6;
                j8 = j5 & 2097302;
                if (j8 != 0) {
                    if (!z4) {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j12 = 36028797018963968L;
                        } else {
                            j12 = 18014398509481984L;
                        }
                        j5 |= j12;
                    }
                } else {
                    z7 = false;
                }
                if ((j5 & 45035996273704960L) != 0) {
                    str15 = str14;
                    if (kVar != null) {
                        observableBoolean3 = kVar.A0;
                    } else {
                        observableBoolean3 = null;
                    }
                    str16 = str12;
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j5 & 562949953421312L) != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.c2;
                        } else {
                            observableBoolean2 = observableBoolean;
                        }
                        R(13, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z5 = observableBoolean2.b;
                        }
                        if ((j5 & 2105348) != 0) {
                            if (z5) {
                                j5 |= 586263035904L;
                            } else {
                                j5 |= 293131517952L;
                            }
                        }
                    }
                    j9 = j5 & 2138118;
                    if (j9 != 0) {
                        if (!z11) {
                            z5 = false;
                        }
                        z13 = z5;
                    } else {
                        z13 = false;
                    }
                    j10 = j5 & 2113670;
                    if (j10 != 0) {
                        if (z9) {
                            z18 = z12;
                        } else {
                            z18 = false;
                        }
                        z14 = z18;
                    } else {
                        z14 = false;
                    }
                    j11 = j5 & 2097302;
                    if (j11 != 0) {
                        if (z7) {
                            z17 = z12;
                        } else {
                            z17 = false;
                        }
                        z15 = z17;
                    } else {
                        z15 = false;
                    }
                    if ((j5 & 2105348) != 0) {
                        z16 = z15;
                        this.w.setTextColor(textColor2);
                        this.A.setTextColor(textColor);
                        this.C.setTextColor(textColor2);
                        this.D.setTextColor(textColor2);
                        this.F.setTextColor(textColor2);
                        if (androidx.databinding.z.p >= 16) {
                            this.G.setBackground(new ColorDrawable(i3));
                        }
                    } else {
                        z16 = z15;
                    }
                    if ((j5 & 2097414) != 0) {
                        kotlin.jvm.internal.m.j0(this.w, f3);
                    }
                    if ((j5 & 2101318) != 0) {
                        com.bumptech.glide.d.y0(this.w, str13);
                    }
                    if ((j5 & 2101252) != 0) {
                        com.facebook.appevents.c.z0(this.w, z2);
                    }
                    if ((j5 & 2097158) != 0) {
                        in.swiggy.android.network.interceptors.v.F(this.x, f4);
                        kotlin.jvm.internal.m.d(this.y, i2);
                        kotlin.jvm.internal.m.d(this.D, i6);
                    }
                    if ((j5 & 2162694) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.x, f5);
                    }
                    if ((j5 & 2621444) != 0) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                    if ((j5 & 2359300) != 0) {
                        kotlin.jvm.internal.m.d(this.z, i5);
                    }
                    if ((j5 & j3) != 0) {
                        kotlin.jvm.internal.m.X(this.z, i4);
                    }
                    if ((j5 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str16);
                    }
                    if (j10 != 0) {
                        com.facebook.appevents.c.z0(this.A, z14);
                    }
                    if ((j5 & 2101300) != 0) {
                        this.I.setContentDescription(string);
                    }
                    if ((j5 & 2097668) != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                    }
                    if ((j5 & 2097156) != 0) {
                        androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                    }
                    if ((j5 & 2097152) != 0) {
                        MaterialCardView materialCardView111117 = this.I;
                        com.facebook.appevents.c.W(materialCardView111117, materialCardView111117.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                    }
                    if (j9 != 0) {
                        com.facebook.appevents.c.z0(this.J, z13);
                    }
                    if ((j5 & 2098180) != 0) {
                        kotlin.jvm.internal.m.e(this.B, bool);
                    }
                    if ((j5 & 3147780) != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                    }
                    if ((j5 & 2097166) != 0) {
                        com.bumptech.glide.d.y0(this.C, str15);
                    }
                    if ((j5 & 2097188) != 0) {
                        com.bumptech.glide.d.y0(this.D, str5);
                    }
                    if ((j5 & 2097157) != 0) {
                        com.bumptech.glide.d.y0(this.E, str4);
                    }
                    if ((j5 & 2097172) != 0) {
                        com.bumptech.glide.d.y0(this.F, str8);
                    }
                    if (j11 != 0) {
                        boolean z21111111 = z16;
                        com.facebook.appevents.c.z0(this.F, z21111111);
                        com.facebook.appevents.c.z0(this.G, z21111111);
                    }
                }
                str15 = str14;
                str16 = str12;
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView111118 = this.I;
                    com.facebook.appevents.c.W(materialCardView111118, materialCardView111118.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z21111112 = z16;
                    com.facebook.appevents.c.z0(this.F, z21111112);
                    com.facebook.appevents.c.z0(this.G, z21111112);
                }
            }
            z9 = z8;
            z10 = z;
            z11 = z24;
            if ((j5 & 70368744177664L) == 0) {
                i9 = 0;
            } else {
                if (kVar != null) {
                    observableInt = kVar.O;
                } else {
                    observableInt = null;
                }
                R(16, observableInt);
                if (observableInt != null) {
                    i9 = observableInt.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j5 & 2101318) != 0) {
                if (!z3) {
                    str10 = str11;
                }
                str13 = str10;
            } else {
                str13 = null;
            }
            if ((j5 & 2097166) != 0) {
                if (z3) {
                    string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                }
                str14 = string2;
            } else {
                string = string;
                str14 = null;
            }
            j6 = j5 & 2113670;
            if (j6 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j6 != 0) {
                    if (z9) {
                        j13 = 9007199254740992L;
                    } else {
                        j13 = 4503599627370496L;
                    }
                    j5 |= j13;
                }
            } else {
                z9 = false;
            }
            j7 = j5 & 2138118;
            if (j7 != 0) {
                if (!z4) {
                    z11 = false;
                }
                if (j7 != 0) {
                    if (z11) {
                        j5 |= 562949953421312L;
                    } else {
                        j5 |= 281474976710656L;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j5 & 2097414) != 0) {
                f3 = 0.0f;
            } else if (z3) {
                f3 = dimension;
            } else {
                f3 = i8;
            }
            if ((j5 & 2097158) != 0) {
                if (z3) {
                    dimension = f2;
                }
                f4 = dimension;
            } else {
                f4 = 0.0f;
            }
            if ((j5 & 2162694) != 0) {
                if (z3) {
                    f6 = f2;
                } else {
                    f6 = i9;
                }
            }
            f5 = f6;
            j8 = j5 & 2097302;
            if (j8 != 0) {
                if (!z4) {
                    z7 = false;
                }
                if (j8 != 0) {
                    if (z7) {
                        j12 = 36028797018963968L;
                    } else {
                        j12 = 18014398509481984L;
                    }
                    j5 |= j12;
                }
            } else {
                z7 = false;
            }
            if ((j5 & 45035996273704960L) != 0) {
                str15 = str14;
                if (kVar != null) {
                    observableBoolean3 = kVar.A0;
                } else {
                    observableBoolean3 = null;
                }
                str16 = str12;
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView111119 = this.I;
                    com.facebook.appevents.c.W(materialCardView111119, materialCardView111119.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z21111113 = z16;
                    com.facebook.appevents.c.z0(this.F, z21111113);
                    com.facebook.appevents.c.z0(this.G, z21111113);
                }
            }
            str15 = str14;
            str16 = str12;
            if ((j5 & 562949953421312L) != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.c2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(13, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                }
                if ((j5 & 2105348) != 0) {
                    if (z5) {
                        j5 |= 586263035904L;
                    } else {
                        j5 |= 293131517952L;
                    }
                }
            }
            j9 = j5 & 2138118;
            if (j9 != 0) {
                if (!z11) {
                    z5 = false;
                }
                z13 = z5;
            } else {
                z13 = false;
            }
            j10 = j5 & 2113670;
            if (j10 != 0) {
                if (z9) {
                    z18 = z12;
                } else {
                    z18 = false;
                }
                z14 = z18;
            } else {
                z14 = false;
            }
            j11 = j5 & 2097302;
            if (j11 != 0) {
                if (z7) {
                    z17 = z12;
                } else {
                    z17 = false;
                }
                z15 = z17;
            } else {
                z15 = false;
            }
            if ((j5 & 2105348) != 0) {
                z16 = z15;
                this.w.setTextColor(textColor2);
                this.A.setTextColor(textColor);
                this.C.setTextColor(textColor2);
                this.D.setTextColor(textColor2);
                this.F.setTextColor(textColor2);
                if (androidx.databinding.z.p >= 16) {
                    this.G.setBackground(new ColorDrawable(i3));
                }
            } else {
                z16 = z15;
            }
            if ((j5 & 2097414) != 0) {
                kotlin.jvm.internal.m.j0(this.w, f3);
            }
            if ((j5 & 2101318) != 0) {
                com.bumptech.glide.d.y0(this.w, str13);
            }
            if ((j5 & 2101252) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j5 & 2097158) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                kotlin.jvm.internal.m.d(this.y, i2);
                kotlin.jvm.internal.m.d(this.D, i6);
            }
            if ((j5 & 2162694) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, f5);
            }
            if ((j5 & 2621444) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j5 & 2359300) != 0) {
                kotlin.jvm.internal.m.d(this.z, i5);
            }
            if ((j5 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.z, i4);
            }
            if ((j5 & j4) != 0) {
                com.bumptech.glide.d.y0(this.A, str16);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.A, z14);
            }
            if ((j5 & 2101300) != 0) {
                this.I.setContentDescription(string);
            }
            if ((j5 & 2097668) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
            }
            if ((j5 & 2097156) != 0) {
                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
            }
            if ((j5 & 2097152) != 0) {
                MaterialCardView materialCardView1111110 = this.I;
                com.facebook.appevents.c.W(materialCardView1111110, materialCardView1111110.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.J, z13);
            }
            if ((j5 & 2098180) != 0) {
                kotlin.jvm.internal.m.e(this.B, bool);
            }
            if ((j5 & 3147780) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
            }
            if ((j5 & 2097166) != 0) {
                com.bumptech.glide.d.y0(this.C, str15);
            }
            if ((j5 & 2097188) != 0) {
                com.bumptech.glide.d.y0(this.D, str5);
            }
            if ((j5 & 2097157) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if ((j5 & 2097172) != 0) {
                com.bumptech.glide.d.y0(this.F, str8);
            }
            if (j11 != 0) {
                boolean z21111114 = z16;
                com.facebook.appevents.c.z0(this.F, z21111114);
                com.facebook.appevents.c.z0(this.G, z21111114);
            }
        }
        qVar2 = qVar;
        str11 = str2;
        if ((j5 & 26388279066624L) != 0) {
            dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        } else {
            dimension = 0.0f;
        }
        if ((j5 & 536870912) != 0) {
            if (kVar != null) {
                observableField4 = kVar.A;
            } else {
                observableField4 = observableField3;
            }
            R(14, observableField4);
            if (observableField4 != null) {
                str6 = (String) observableField4.e();
            }
            if (str6 != null) {
                zIsEmpty = str6.isEmpty();
            } else {
                zIsEmpty = false;
            }
            z8 = !zIsEmpty;
        } else {
            z8 = false;
        }
        str12 = str6;
        if ((j5 & 8589934592L) != 0) {
            z9 = z8;
            if (kVar != null) {
                observableBoolean4 = kVar.J;
            } else {
                observableBoolean4 = null;
            }
            z10 = z;
            R(15, observableBoolean4);
            if (observableBoolean4 != null) {
            }
            z11 = z24;
            if ((j5 & 70368744177664L) == 0) {
                i9 = 0;
            } else {
                if (kVar != null) {
                    observableInt = kVar.O;
                } else {
                    observableInt = null;
                }
                R(16, observableInt);
                if (observableInt != null) {
                    i9 = observableInt.b;
                } else {
                    i9 = 0;
                }
            }
            if ((j5 & 2101318) != 0) {
                if (!z3) {
                    str10 = str11;
                }
                str13 = str10;
            } else {
                str13 = null;
            }
            if ((j5 & 2097166) != 0) {
                if (z3) {
                    string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
                }
                str14 = string2;
            } else {
                string = string;
                str14 = null;
            }
            j6 = j5 & 2113670;
            if (j6 != 0) {
                if (!z4) {
                    z9 = false;
                }
                if (j6 != 0) {
                    if (z9) {
                        j13 = 9007199254740992L;
                    } else {
                        j13 = 4503599627370496L;
                    }
                    j5 |= j13;
                }
            } else {
                z9 = false;
            }
            j7 = j5 & 2138118;
            if (j7 != 0) {
                if (!z4) {
                    z11 = false;
                }
                if (j7 != 0) {
                    if (z11) {
                        j5 |= 562949953421312L;
                    } else {
                        j5 |= 281474976710656L;
                    }
                }
            } else {
                z11 = false;
            }
            if ((j5 & 2097414) != 0) {
                f3 = 0.0f;
            } else if (z3) {
                f3 = dimension;
            } else {
                f3 = i8;
            }
            if ((j5 & 2097158) != 0) {
                if (z3) {
                    dimension = f2;
                }
                f4 = dimension;
            } else {
                f4 = 0.0f;
            }
            if ((j5 & 2162694) != 0) {
                if (z3) {
                    f6 = f2;
                } else {
                    f6 = i9;
                }
            }
            f5 = f6;
            j8 = j5 & 2097302;
            if (j8 != 0) {
                if (!z4) {
                    z7 = false;
                }
                if (j8 != 0) {
                    if (z7) {
                        j12 = 36028797018963968L;
                    } else {
                        j12 = 18014398509481984L;
                    }
                    j5 |= j12;
                }
            } else {
                z7 = false;
            }
            if ((j5 & 45035996273704960L) != 0) {
                str15 = str14;
                if (kVar != null) {
                    observableBoolean3 = kVar.A0;
                } else {
                    observableBoolean3 = null;
                }
                str16 = str12;
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j5 & 562949953421312L) != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.c2;
                    } else {
                        observableBoolean2 = observableBoolean;
                    }
                    R(13, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    }
                    if ((j5 & 2105348) != 0) {
                        if (z5) {
                            j5 |= 586263035904L;
                        } else {
                            j5 |= 293131517952L;
                        }
                    }
                }
                j9 = j5 & 2138118;
                if (j9 != 0) {
                    if (!z11) {
                        z5 = false;
                    }
                    z13 = z5;
                } else {
                    z13 = false;
                }
                j10 = j5 & 2113670;
                if (j10 != 0) {
                    if (z9) {
                        z18 = z12;
                    } else {
                        z18 = false;
                    }
                    z14 = z18;
                } else {
                    z14 = false;
                }
                j11 = j5 & 2097302;
                if (j11 != 0) {
                    if (z7) {
                        z17 = z12;
                    } else {
                        z17 = false;
                    }
                    z15 = z17;
                } else {
                    z15 = false;
                }
                if ((j5 & 2105348) != 0) {
                    z16 = z15;
                    this.w.setTextColor(textColor2);
                    this.A.setTextColor(textColor);
                    this.C.setTextColor(textColor2);
                    this.D.setTextColor(textColor2);
                    this.F.setTextColor(textColor2);
                    if (androidx.databinding.z.p >= 16) {
                        this.G.setBackground(new ColorDrawable(i3));
                    }
                } else {
                    z16 = z15;
                }
                if ((j5 & 2097414) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, f3);
                }
                if ((j5 & 2101318) != 0) {
                    com.bumptech.glide.d.y0(this.w, str13);
                }
                if ((j5 & 2101252) != 0) {
                    com.facebook.appevents.c.z0(this.w, z2);
                }
                if ((j5 & 2097158) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.x, f4);
                    kotlin.jvm.internal.m.d(this.y, i2);
                    kotlin.jvm.internal.m.d(this.D, i6);
                }
                if ((j5 & 2162694) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.x, f5);
                }
                if ((j5 & 2621444) != 0) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
                if ((j5 & 2359300) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i5);
                }
                if ((j5 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.z, i4);
                }
                if ((j5 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str16);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.A, z14);
                }
                if ((j5 & 2101300) != 0) {
                    this.I.setContentDescription(string);
                }
                if ((j5 & 2097668) != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
                }
                if ((j5 & 2097156) != 0) {
                    androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
                }
                if ((j5 & 2097152) != 0) {
                    MaterialCardView materialCardView1111111 = this.I;
                    com.facebook.appevents.c.W(materialCardView1111111, materialCardView1111111.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                }
                if (j9 != 0) {
                    com.facebook.appevents.c.z0(this.J, z13);
                }
                if ((j5 & 2098180) != 0) {
                    kotlin.jvm.internal.m.e(this.B, bool);
                }
                if ((j5 & 3147780) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
                }
                if ((j5 & 2097166) != 0) {
                    com.bumptech.glide.d.y0(this.C, str15);
                }
                if ((j5 & 2097188) != 0) {
                    com.bumptech.glide.d.y0(this.D, str5);
                }
                if ((j5 & 2097157) != 0) {
                    com.bumptech.glide.d.y0(this.E, str4);
                }
                if ((j5 & 2097172) != 0) {
                    com.bumptech.glide.d.y0(this.F, str8);
                }
                if (j11 != 0) {
                    boolean z21111115 = z16;
                    com.facebook.appevents.c.z0(this.F, z21111115);
                    com.facebook.appevents.c.z0(this.G, z21111115);
                }
            }
            str15 = str14;
            str16 = str12;
            if ((j5 & 562949953421312L) != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.c2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(13, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                }
                if ((j5 & 2105348) != 0) {
                    if (z5) {
                        j5 |= 586263035904L;
                    } else {
                        j5 |= 293131517952L;
                    }
                }
            }
            j9 = j5 & 2138118;
            if (j9 != 0) {
                if (!z11) {
                    z5 = false;
                }
                z13 = z5;
            } else {
                z13 = false;
            }
            j10 = j5 & 2113670;
            if (j10 != 0) {
                if (z9) {
                    z18 = z12;
                } else {
                    z18 = false;
                }
                z14 = z18;
            } else {
                z14 = false;
            }
            j11 = j5 & 2097302;
            if (j11 != 0) {
                if (z7) {
                    z17 = z12;
                } else {
                    z17 = false;
                }
                z15 = z17;
            } else {
                z15 = false;
            }
            if ((j5 & 2105348) != 0) {
                z16 = z15;
                this.w.setTextColor(textColor2);
                this.A.setTextColor(textColor);
                this.C.setTextColor(textColor2);
                this.D.setTextColor(textColor2);
                this.F.setTextColor(textColor2);
                if (androidx.databinding.z.p >= 16) {
                    this.G.setBackground(new ColorDrawable(i3));
                }
            } else {
                z16 = z15;
            }
            if ((j5 & 2097414) != 0) {
                kotlin.jvm.internal.m.j0(this.w, f3);
            }
            if ((j5 & 2101318) != 0) {
                com.bumptech.glide.d.y0(this.w, str13);
            }
            if ((j5 & 2101252) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j5 & 2097158) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                kotlin.jvm.internal.m.d(this.y, i2);
                kotlin.jvm.internal.m.d(this.D, i6);
            }
            if ((j5 & 2162694) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, f5);
            }
            if ((j5 & 2621444) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j5 & 2359300) != 0) {
                kotlin.jvm.internal.m.d(this.z, i5);
            }
            if ((j5 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.z, i4);
            }
            if ((j5 & j4) != 0) {
                com.bumptech.glide.d.y0(this.A, str16);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.A, z14);
            }
            if ((j5 & 2101300) != 0) {
                this.I.setContentDescription(string);
            }
            if ((j5 & 2097668) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
            }
            if ((j5 & 2097156) != 0) {
                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
            }
            if ((j5 & 2097152) != 0) {
                MaterialCardView materialCardView1111112 = this.I;
                com.facebook.appevents.c.W(materialCardView1111112, materialCardView1111112.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.J, z13);
            }
            if ((j5 & 2098180) != 0) {
                kotlin.jvm.internal.m.e(this.B, bool);
            }
            if ((j5 & 3147780) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
            }
            if ((j5 & 2097166) != 0) {
                com.bumptech.glide.d.y0(this.C, str15);
            }
            if ((j5 & 2097188) != 0) {
                com.bumptech.glide.d.y0(this.D, str5);
            }
            if ((j5 & 2097157) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if ((j5 & 2097172) != 0) {
                com.bumptech.glide.d.y0(this.F, str8);
            }
            if (j11 != 0) {
                boolean z21111116 = z16;
                com.facebook.appevents.c.z0(this.F, z21111116);
                com.facebook.appevents.c.z0(this.G, z21111116);
            }
        }
        z9 = z8;
        z10 = z;
        z11 = z24;
        if ((j5 & 70368744177664L) == 0) {
            i9 = 0;
        } else {
            if (kVar != null) {
                observableInt = kVar.O;
            } else {
                observableInt = null;
            }
            R(16, observableInt);
            if (observableInt != null) {
                i9 = observableInt.b;
            } else {
                i9 = 0;
            }
        }
        if ((j5 & 2101318) != 0) {
            if (!z3) {
                str10 = str11;
            }
            str13 = str10;
        } else {
            str13 = null;
        }
        if ((j5 & 2097166) != 0) {
            if (z3) {
                string2 = this.C.getResources().getString(in.swiggy.android.menupage.k.menu_cart_checkout);
            }
            str14 = string2;
        } else {
            string = string;
            str14 = null;
        }
        j6 = j5 & 2113670;
        if (j6 != 0) {
            if (!z4) {
                z9 = false;
            }
            if (j6 != 0) {
                if (z9) {
                    j13 = 9007199254740992L;
                } else {
                    j13 = 4503599627370496L;
                }
                j5 |= j13;
            }
        } else {
            z9 = false;
        }
        j7 = j5 & 2138118;
        if (j7 != 0) {
            if (!z4) {
                z11 = false;
            }
            if (j7 != 0) {
                if (z11) {
                    j5 |= 562949953421312L;
                } else {
                    j5 |= 281474976710656L;
                }
            }
        } else {
            z11 = false;
        }
        if ((j5 & 2097414) != 0) {
            f3 = 0.0f;
        } else if (z3) {
            f3 = dimension;
        } else {
            f3 = i8;
        }
        if ((j5 & 2097158) != 0) {
            if (z3) {
                dimension = f2;
            }
            f4 = dimension;
        } else {
            f4 = 0.0f;
        }
        if ((j5 & 2162694) != 0) {
            if (z3) {
                f6 = f2;
            } else {
                f6 = i9;
            }
        }
        f5 = f6;
        j8 = j5 & 2097302;
        if (j8 != 0) {
            if (!z4) {
                z7 = false;
            }
            if (j8 != 0) {
                if (z7) {
                    j12 = 36028797018963968L;
                } else {
                    j12 = 18014398509481984L;
                }
                j5 |= j12;
            }
        } else {
            z7 = false;
        }
        if ((j5 & 45035996273704960L) != 0) {
            str15 = str14;
            if (kVar != null) {
                observableBoolean3 = kVar.A0;
            } else {
                observableBoolean3 = null;
            }
            str16 = str12;
            R(7, observableBoolean3);
            if (observableBoolean3 != null) {
            }
            if ((j5 & 562949953421312L) != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.c2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(13, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                }
                if ((j5 & 2105348) != 0) {
                    if (z5) {
                        j5 |= 586263035904L;
                    } else {
                        j5 |= 293131517952L;
                    }
                }
            }
            j9 = j5 & 2138118;
            if (j9 != 0) {
                if (!z11) {
                    z5 = false;
                }
                z13 = z5;
            } else {
                z13 = false;
            }
            j10 = j5 & 2113670;
            if (j10 != 0) {
                if (z9) {
                    z18 = z12;
                } else {
                    z18 = false;
                }
                z14 = z18;
            } else {
                z14 = false;
            }
            j11 = j5 & 2097302;
            if (j11 != 0) {
                if (z7) {
                    z17 = z12;
                } else {
                    z17 = false;
                }
                z15 = z17;
            } else {
                z15 = false;
            }
            if ((j5 & 2105348) != 0) {
                z16 = z15;
                this.w.setTextColor(textColor2);
                this.A.setTextColor(textColor);
                this.C.setTextColor(textColor2);
                this.D.setTextColor(textColor2);
                this.F.setTextColor(textColor2);
                if (androidx.databinding.z.p >= 16) {
                    this.G.setBackground(new ColorDrawable(i3));
                }
            } else {
                z16 = z15;
            }
            if ((j5 & 2097414) != 0) {
                kotlin.jvm.internal.m.j0(this.w, f3);
            }
            if ((j5 & 2101318) != 0) {
                com.bumptech.glide.d.y0(this.w, str13);
            }
            if ((j5 & 2101252) != 0) {
                com.facebook.appevents.c.z0(this.w, z2);
            }
            if ((j5 & 2097158) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.x, f4);
                kotlin.jvm.internal.m.d(this.y, i2);
                kotlin.jvm.internal.m.d(this.D, i6);
            }
            if ((j5 & 2162694) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.x, f5);
            }
            if ((j5 & 2621444) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j5 & 2359300) != 0) {
                kotlin.jvm.internal.m.d(this.z, i5);
            }
            if ((j5 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.z, i4);
            }
            if ((j5 & j4) != 0) {
                com.bumptech.glide.d.y0(this.A, str16);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.A, z14);
            }
            if ((j5 & 2101300) != 0) {
                this.I.setContentDescription(string);
            }
            if ((j5 & 2097668) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
            }
            if ((j5 & 2097156) != 0) {
                androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
            }
            if ((j5 & 2097152) != 0) {
                MaterialCardView materialCardView1111113 = this.I;
                com.facebook.appevents.c.W(materialCardView1111113, materialCardView1111113.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.J, z13);
            }
            if ((j5 & 2098180) != 0) {
                kotlin.jvm.internal.m.e(this.B, bool);
            }
            if ((j5 & 3147780) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
            }
            if ((j5 & 2097166) != 0) {
                com.bumptech.glide.d.y0(this.C, str15);
            }
            if ((j5 & 2097188) != 0) {
                com.bumptech.glide.d.y0(this.D, str5);
            }
            if ((j5 & 2097157) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if ((j5 & 2097172) != 0) {
                com.bumptech.glide.d.y0(this.F, str8);
            }
            if (j11 != 0) {
                boolean z21111117 = z16;
                com.facebook.appevents.c.z0(this.F, z21111117);
                com.facebook.appevents.c.z0(this.G, z21111117);
            }
        }
        str15 = str14;
        str16 = str12;
        if ((j5 & 562949953421312L) != 0) {
            if (kVar != null) {
                observableBoolean2 = kVar.c2;
            } else {
                observableBoolean2 = observableBoolean;
            }
            R(13, observableBoolean2);
            if (observableBoolean2 != null) {
                z5 = observableBoolean2.b;
            }
            if ((j5 & 2105348) != 0) {
                if (z5) {
                    j5 |= 586263035904L;
                } else {
                    j5 |= 293131517952L;
                }
            }
        }
        j9 = j5 & 2138118;
        if (j9 != 0) {
            if (!z11) {
                z5 = false;
            }
            z13 = z5;
        } else {
            z13 = false;
        }
        j10 = j5 & 2113670;
        if (j10 != 0) {
            if (z9) {
                z18 = z12;
            } else {
                z18 = false;
            }
            z14 = z18;
        } else {
            z14 = false;
        }
        j11 = j5 & 2097302;
        if (j11 != 0) {
            if (z7) {
                z17 = z12;
            } else {
                z17 = false;
            }
            z15 = z17;
        } else {
            z15 = false;
        }
        if ((j5 & 2105348) != 0) {
            z16 = z15;
            this.w.setTextColor(textColor2);
            this.A.setTextColor(textColor);
            this.C.setTextColor(textColor2);
            this.D.setTextColor(textColor2);
            this.F.setTextColor(textColor2);
            if (androidx.databinding.z.p >= 16) {
                this.G.setBackground(new ColorDrawable(i3));
            }
        } else {
            z16 = z15;
        }
        if ((j5 & 2097414) != 0) {
            kotlin.jvm.internal.m.j0(this.w, f3);
        }
        if ((j5 & 2101318) != 0) {
            com.bumptech.glide.d.y0(this.w, str13);
        }
        if ((j5 & 2101252) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j5 & 2097158) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.x, f4);
            kotlin.jvm.internal.m.d(this.y, i2);
            kotlin.jvm.internal.m.d(this.D, i6);
        }
        if ((j5 & 2162694) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.x, f5);
        }
        if ((j5 & 2621444) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j5 & 2359300) != 0) {
            kotlin.jvm.internal.m.d(this.z, i5);
        }
        if ((j5 & j3) != 0) {
            kotlin.jvm.internal.m.X(this.z, i4);
        }
        if ((j5 & j4) != 0) {
            com.bumptech.glide.d.y0(this.A, str16);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.A, z14);
        }
        if ((j5 & 2101300) != 0) {
            this.I.setContentDescription(string);
        }
        if ((j5 & 2097668) != 0) {
            in.swiggy.android.menupage.bindingadapters.e.p0(this.I, z10);
        }
        if ((j5 & 2097156) != 0) {
            androidx.transition.h.S(this.I, Haptic.Weak, qVar2);
        }
        if ((j5 & 2097152) != 0) {
            MaterialCardView materialCardView1111114 = this.I;
            com.facebook.appevents.c.W(materialCardView1111114, materialCardView1111114.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.J, z13);
        }
        if ((j5 & 2098180) != 0) {
            kotlin.jvm.internal.m.e(this.B, bool);
        }
        if ((j5 & 3147780) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.P(this.B, drawable, i7);
        }
        if ((j5 & 2097166) != 0) {
            com.bumptech.glide.d.y0(this.C, str15);
        }
        if ((j5 & 2097188) != 0) {
            com.bumptech.glide.d.y0(this.D, str5);
        }
        if ((j5 & 2097157) != 0) {
            com.bumptech.glide.d.y0(this.E, str4);
        }
        if ((j5 & 2097172) != 0) {
            com.bumptech.glide.d.y0(this.F, str8);
        }
        if (j11 != 0) {
            boolean z21111118 = z16;
            com.facebook.appevents.c.z0(this.F, z21111118);
            com.facebook.appevents.c.z0(this.G, z21111118);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 2097152L;
        }
        C();
    }
}
